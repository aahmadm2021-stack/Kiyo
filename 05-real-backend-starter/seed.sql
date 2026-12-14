INSERT OR IGNORE INTO gifts (gift_id, name, price_coins, icon_url, svga_url, gift_type) VALUES
(1, 'Rose', 10, '/assets/gifts/rose.png', '/assets/svga/gift_rose.svga', 'normal'),
(2, 'Sports Car', 500, '/assets/gifts/car.png', '/assets/svga/gift_car.svga', 'normal'),
(3, 'Blind Box', 200, '/assets/gifts/blindbox.png', '/assets/svga/blind_box.svga', 'blind_box');

INSERT OR IGNORE INTO mall_items (item_id, category, name, price_coins, duration_days, preview_url, svga_url) VALUES
(101, 'frame', 'Golden Dragon Frame', 300, 30, '/assets/frames/gold_dragon.png', '/assets/svga/avatar_frame_gold.svga'),
(102, 'entrance', 'Royal Phoenix Mount', 1200, 30, '/assets/mounts/phoenix.png', '/assets/svga/entrance_phoenix.svga'),
(103, 'bubble', 'Neon Voice Bubble', 250, 30, '/assets/bubbles/neon.png', ''),
(104, 'vip', 'VIP 3 Privilege', 2000, 30, '/assets/vip/vip3.png', '/assets/svga/vip3_enter.svga');

INSERT OR IGNORE INTO rooms (room_id, owner_uid, title, notice, room_type, room_level, free_mic, max_mics, created_at)
VALUES (10001, 1, 'Kiyo Party Room', 'Welcome to Voice Room!', 'audio', 3, 1, 8, strftime('%s','now'));
