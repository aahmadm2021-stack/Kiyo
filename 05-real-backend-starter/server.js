require('dotenv').config();
const fs = require('fs');
const path = require('path');
const http = require('http');
const crypto = require('crypto');
const express = require('express');
const cors = require('cors');
const jwt = require('jsonwebtoken');
const Database = require('better-sqlite3');
const { WebSocketServer } = require('ws');

const PORT = process.env.PORT || 8080;
const JWT_SECRET = process.env.JWT_SECRET || 'dev_secret_change_me';
const DB_PATH = process.env.DB_PATH || './app_database.sqlite';

const db = new Database(DB_PATH);
db.pragma('journal_mode = WAL');
db.exec(fs.readFileSync(path.join(__dirname, 'schema.sql'), 'utf8'));
db.exec(fs.readFileSync(path.join(__dirname, 'seed.sql'), 'utf8'));

// Ensure demo owner user exists
const nowSec = () => Math.floor(Date.now() / 1000);
const hashPwd = (p) => crypto.createHash('sha256').update(p).digest('hex');
db.prepare(`INSERT OR IGNORE INTO users (uid, username, password_hash, nickname, gender, age, coins, wealth_level, charm_level, vip_grade, created_at)
            VALUES (1, 'demo_host', ?, 'Host Demo', 1, 24, 50000, 5, 3, 2, ?)`).run(hashPwd('123456'), nowSec());
for (let seat = 0; seat < 8; seat++) {
  db.prepare('INSERT OR IGNORE INTO room_mics (room_id, seat_index, uid, is_locked, is_muted) VALUES (10001, ?, ?, 0, 0)')
    .run(seat, seat === 0 ? 1 : null);
}

const app = express();
app.use(cors());
app.use(express.json());
app.use('/h5', express.static(path.join(__dirname, 'public/h5')));

const server = http.createServer(app);
const wss = new WebSocketServer({ server, path: '/ws' });
const roomClients = new Map(); // roomId -> Set<WebSocket>

function broadcastRoom(roomId, eventType, payload) {
  const clients = roomClients.get(String(roomId));
  if (!clients) return;
  const msg = JSON.stringify({ type: eventType, roomId, data: payload, ts: Date.now() });
  for (const ws of clients) {
    if (ws.readyState === 1) ws.send(msg);
  }
}

wss.on('connection', (ws, req) => {
  const url = new URL(req.url, 'http://localhost');
  const roomId = url.searchParams.get('roomId') || '10001';
  if (!roomClients.has(roomId)) roomClients.set(roomId, new Set());
  roomClients.get(roomId).add(ws);
  ws.send(JSON.stringify({ type: 'ROOM_SYNC', roomId, mics: db.prepare('SELECT * FROM room_mics WHERE room_id = ?').all(roomId) }));
  ws.on('close', () => roomClients.get(roomId)?.delete(ws));
});

function authRequired(req, res, next) {
  const header = req.headers.authorization || '';
  const token = header.startsWith('Bearer ') ? header.slice(7) : (req.headers.token || req.query.token);
  if (!token) {
    req.uid = 1; // Dev convenience fallback; remove fallback for strict production auth
    return next();
  }
  try {
    req.uid = jwt.verify(token, JWT_SECRET).uid;
    next();
  } catch {
    res.status(401).json({ code: 401, message: 'Invalid token' });
  }
}

// 1. Auth (Register / Login -> JWT)
app.post(['/api/auth/login', '/login', '/user/login'], (req, res) => {
  const { username = 'demo_host', password = '123456', gender = 1, age = 22 } = req.body || {};
  let user = db.prepare('SELECT * FROM users WHERE username = ?').get(username);
  if (!user) {
    const info = db.prepare('INSERT INTO users (username, password_hash, nickname, gender, age, created_at) VALUES (?, ?, ?, ?, ?, ?)')
      .run(username, hashPwd(password), username, gender, age, nowSec());
    user = db.prepare('SELECT * FROM users WHERE uid = ?').get(info.lastInsertRowid);
  }
  const token = jwt.sign({ uid: user.uid }, JWT_SECRET, { expiresIn: '30d' });
  res.json({ code: 200, data: { token, user } });
});

// 2. Profile & Separated 7-Badge Identity
app.get(['/api/user/profile', '/user/info'], authRequired, (req, res) => {
  const targetUid = Number(req.query.uid || req.uid);
  const user = db.prepare('SELECT uid, username, nickname, avatar_url, gender, age, coins, diamonds, wealth_level, charm_level, dynamic_level, vip_grade, is_agent, equipped_frame_id, equipped_mount_id, equipped_bubble_id FROM users WHERE uid = ?').get(targetUid);
  res.json({ code: 200, data: user });
});

// 3. Rooms & Mic Seats (Audio vs Video separated)
app.get(['/api/rooms', '/room/list'], (req, res) => {
  const type = req.query.room_type;
  const rows = type
    ? db.prepare('SELECT * FROM rooms WHERE room_type = ? AND is_live = 1').all(type)
    : db.prepare('SELECT * FROM rooms WHERE is_live = 1').all();
  res.json({ code: 200, data: rows });
});

app.post(['/api/room/mic/join', '/room/connectMic/apply'], authRequired, (req, res) => {
  const { roomId = 10001, seatIndex = 1 } = req.body || {};
  const seat = db.prepare('SELECT * FROM room_mics WHERE room_id = ? AND seat_index = ?').get(roomId, seatIndex);
  if (!seat || seat.is_locked) return res.status(400).json({ code: 400, message: 'Seat locked or invalid' });
  db.prepare('UPDATE room_mics SET uid = NULL WHERE room_id = ? AND uid = ?').run(roomId, req.uid);
  db.prepare('UPDATE room_mics SET uid = ? WHERE room_id = ? AND seat_index = ?').run(req.uid, roomId, seatIndex);
  const mics = db.prepare('SELECT * FROM room_mics WHERE room_id = ?').all(roomId);
  broadcastRoom(roomId, 'MIC_UPDATE', mics);
  res.json({ code: 200, data: mics });
});

// 4. Gifts (Real DB transaction + Wealth/Charm/Room Level upgrade + WS SVGA Broadcast)
app.post(['/api/gift/send', '/gift/send'], authRequired, (req, res) => {
  const { roomId = 10001, toUid = 1, giftId = 1, count = 1 } = req.body || {};
  const gift = db.prepare('SELECT * FROM gifts WHERE gift_id = ?').get(giftId);
  const sender = db.prepare('SELECT * FROM users WHERE uid = ?').get(req.uid);
  if (!gift || !sender) return res.status(404).json({ code: 404, message: 'Gift or user not found' });
  const totalCost = gift.price_coins * count;
  if (sender.coins < totalCost) return res.status(400).json({ code: 400, message: 'Insufficient coins' });

  const tx = db.transaction(() => {
    db.prepare('UPDATE users SET coins = coins - ?, wealth_level = wealth_level + ? WHERE uid = ?').run(totalCost, Math.floor(totalCost / 100), req.uid);
    db.prepare('UPDATE users SET diamonds = diamonds + ?, charm_level = charm_level + ? WHERE uid = ?').run(totalCost, Math.floor(totalCost / 100), toUid);
    db.prepare('UPDATE rooms SET room_level = room_level + ? WHERE room_id = ?').run(Math.floor(totalCost / 200), roomId);
    db.prepare('INSERT INTO coin_transactions (from_uid, to_uid, room_id, tx_type, amount, created_at) VALUES (?, ?, ?, ?, ?, ?)')
      .run(req.uid, toUid, roomId, 'gift', totalCost, nowSec());
  });
  tx();
  broadcastRoom(roomId, 'GIFT_BROADCAST', { fromUid: req.uid, toUid, gift, count, svgaUrl: gift.svga_url });
  res.json({ code: 200, message: 'Gift sent', totalCost });
});

// 5. Bombs / LuckyBox / BlindBox
app.post(['/api/bomb/launch', '/room/bomb/send'], authRequired, (req, res) => {
  const { roomId = 10001, totalCoins = 500, slots = 5, countdownSec = 30 } = req.body || {};
  const sender = db.prepare('SELECT coins FROM users WHERE uid = ?').get(req.uid);
  if (!sender || sender.coins < totalCoins) return res.status(400).json({ code: 400, message: 'Insufficient coins' });
  const explodeAt = nowSec() + countdownSec;
  let bombId;
  db.transaction(() => {
    db.prepare('UPDATE users SET coins = coins - ? WHERE uid = ?').run(totalCoins, req.uid);
    const info = db.prepare('INSERT INTO room_bombs (room_id, launcher_uid, total_coins, remaining_coins, remaining_slots, explode_at) VALUES (?, ?, ?, ?, ?, ?)')
      .run(roomId, req.uid, totalCoins, totalCoins, slots, explodeAt);
    bombId = info.lastInsertRowid;
  })();
  broadcastRoom(roomId, 'BOMB_LAUNCHED', { bombId, launcherUid: req.uid, totalCoins, explodeAt });
  res.json({ code: 200, data: { bombId, explodeAt } });
});

app.post(['/api/bomb/grab', '/room/bomb/grab'], authRequired, (req, res) => {
  const { bombId } = req.body || {};
  const bomb = db.prepare('SELECT * FROM room_bombs WHERE bomb_id = ?').get(bombId);
  if (!bomb || bomb.remaining_slots <= 0) return res.status(400).json({ code: 400, message: 'Bomb already claimed' });
  const share = Math.max(1, Math.floor(bomb.remaining_coins / bomb.remaining_slots));
  try {
    db.transaction(() => {
      db.prepare('INSERT INTO room_bomb_claims (bomb_id, uid, coins_won, claimed_at) VALUES (?, ?, ?, ?)').run(bombId, req.uid, share, nowSec());
      db.prepare('UPDATE room_bombs SET remaining_coins = remaining_coins - ?, remaining_slots = remaining_slots - 1 WHERE bomb_id = ?').run(share, bombId);
      db.prepare('UPDATE users SET coins = coins + ? WHERE uid = ?').run(share, req.uid);
    })();
    res.json({ code: 200, data: { coinsWon: share } });
  } catch {
    res.status(400).json({ code: 400, message: 'Already claimed by this user' });
  }
});

// 6. Store (Frames / Entrances / VIP) & Equip
app.get(['/api/mall/items', '/mall/list'], (req, res) => {
  res.json({ code: 200, data: db.prepare('SELECT * FROM mall_items').all() });
});

app.post(['/api/mall/buy', '/api/vip/buy', '/mall/buyProp'], authRequired, (req, res) => {
  const { itemId = 101, grade } = req.body || {};
  const item = grade
    ? db.prepare("SELECT * FROM mall_items WHERE category = 'vip' LIMIT 1").get()
    : db.prepare('SELECT * FROM mall_items WHERE item_id = ?').get(itemId);
  const user = db.prepare('SELECT coins FROM users WHERE uid = ?').get(req.uid);
  if (!item || !user || user.coins < item.price_coins) return res.status(400).json({ code: 400, message: 'Cannot purchase' });
  const expireAt = nowSec() + item.duration_days * 86400;
  db.transaction(() => {
    db.prepare('UPDATE users SET coins = coins - ? WHERE uid = ?').run(item.price_coins, req.uid);
    if (item.category === 'vip') {
      db.prepare('UPDATE users SET vip_grade = ?, vip_expire_at = ? WHERE uid = ?').run(grade || 3, expireAt, req.uid);
    } else {
      db.prepare('INSERT INTO user_bag (uid, item_id, category, is_equipped, expire_at) VALUES (?, ?, ?, 1, ?)').run(req.uid, item.item_id, item.category, expireAt);
      if (item.category === 'frame') db.prepare('UPDATE users SET equipped_frame_id = ? WHERE uid = ?').run(item.item_id, req.uid);
      if (item.category === 'entrance') db.prepare('UPDATE users SET equipped_mount_id = ? WHERE uid = ?').run(item.item_id, req.uid);
      if (item.category === 'bubble') db.prepare('UPDATE users SET equipped_bubble_id = ? WHERE uid = ?').run(item.item_id, req.uid);
    }
  })();
  res.json({ code: 200, message: 'Purchased and equipped', item });
});

app.get(['/api/rank/rooms', '/allrank/geth5'], (req, res) => {
  const rooms = db.prepare('SELECT room_id, title, room_level, room_type FROM rooms ORDER BY room_level DESC LIMIT 20').all();
  res.json({ code: 200, data: rooms });
});

// 7. Auto-mount all remaining APK-extracted routes from routes_extracted.json
const extracted = JSON.parse(fs.readFileSync(path.join(__dirname, 'routes_extracted.json'), 'utf8'));
for (const ep of (extracted.endpoints || [])) {
  if (!ep.path || ep.path.startsWith('/ws')) continue;
  const method = (ep.method || '').startsWith('POST') ? 'post' : 'get';
  app[method](ep.path, (req, res) => {
    if (ep.harSample) {
      try { return res.json(JSON.parse(ep.harSample)); } catch {}
    }
    res.json({ code: 200, message: 'OK', route: ep.path, data: ep.dtoSample || {} });
  });
}

server.listen(PORT, () => {
  console.log('Professor Real Backend running on http://localhost:' + PORT + ' (WS: ws://localhost:' + PORT + '/ws)');
});
