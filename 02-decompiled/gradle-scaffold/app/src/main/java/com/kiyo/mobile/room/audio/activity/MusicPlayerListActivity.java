package com.kiyo.mobile.room.audio.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.room.audio.activity.MusicPlayerListActivity;
import com.kiyo.mobile.room.audio.adapter.MusicPlayerListAdapter;
import com.kiyo.mobile.room.audio.widget.VoiceSeekView;
import com.kiyo.mobile.room.presenter.audio.AudioRoomDetailPresenter;
import com.netease.nim.uikit.R;
import com.netease.nimlib.report.extension.DualStackEventExtension;
import com.netease.nimlib.sdk.StatusCode;
import com.tongdaxing.xchat_core.im.login.INetEaseLoginClient;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.player.IPlayerCore;
import com.tongdaxing.xchat_core.player.IPlayerCoreClient;
import com.tongdaxing.xchat_core.player.bean.LocalMusicInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.thread.ThreadUtil;
import eh.s;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.q;
import vh.l;

@lf.b(AudioRoomDetailPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: isOwner
 * Key Role Branches:
 *   - L603 [Self vs Other]: if (roomEvent == null || roomEvent.getEvent() == 0 || !AvRoomDataManager.get().isOwner(roomEvent
 */
public final class MusicPlayerListActivity extends BaseMvpListActivity<MusicPlayerListAdapter, com.kiyo.mobile.room.presenter.audio.b, AudioRoomDetailPresenter> implements com.kiyo.mobile.room.presenter.audio.b {
    public static final a x = new a(null);
    private Group h;
    private Group i;
    private ImageView j;
    private ImageView k;
    private ImageView l;
    private TextView m;
    private EditText n;
    private ImageView o;
    private AppCompatImageView p;
    private AppCompatTextView q;
    private AppCompatTextView r;
    private VoiceSeekView s;
    private LocalMusicInfo t;
    private List u;
    private String v = "";
    private final f w = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: g7.r
        public final Object invoke() {
            return MusicPlayerListActivity.u3(this.a);
        }
    });

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            context.startActivity(new Intent(context, MusicPlayerListActivity.class));
        }

        private a() {
        }
    }

    public static final class b extends Handler {
        private final WeakReference a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(MusicPlayerListActivity musicPlayerListActivity) {
            super(Looper.getMainLooper());
            r.h(musicPlayerListActivity, "view");
            this.a = new WeakReference(musicPlayerListActivity);
        }

        public void handleMessage(Message message) {
            MusicPlayerListActivity musicPlayerListActivity;
            r.h(message, "msg");
            super.handleMessage(message);
            if (message.what != 0 || (musicPlayerListActivity = (MusicPlayerListActivity) this.a.get()) == null) {
                return;
            }
            musicPlayerListActivity.m3();
        }
    }

    public static final class c implements TextWatcher {
        public c() {
        }

        public void afterTextChanged(Editable editable) {
        }

        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (charSequence == null || charSequence.length() == 0) {
                MusicPlayerListActivity.this.k4("");
            } else {
                MusicPlayerListActivity.this.k4(charSequence.toString());
            }
        }
    }

    public static final q C3(MusicPlayerListActivity musicPlayerListActivity, View view) {
        EditText editText = musicPlayerListActivity.n;
        if (editText != null) {
            editText.setText("");
        }
        musicPlayerListActivity.v = "";
        return q.a;
    }

    public static final boolean E3(MusicPlayerListActivity musicPlayerListActivity, View view, int i, KeyEvent keyEvent) {
        if (i != 66 || keyEvent.getAction() != 0) {
            return false;
        }
        musicPlayerListActivity.showKeyboard(false);
        return true;
    }

    public static final q I3(final MusicPlayerListActivity musicPlayerListActivity, com.tongdaxing.erban.libcommon.ext.r rVar) {
        r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: g7.f
            public final Object invoke(Object obj) {
                return MusicPlayerListActivity.J3(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q J3(MusicPlayerListActivity musicPlayerListActivity, View view) {
        musicPlayerListActivity.getOnBackPressedDispatcher().l();
        return q.a;
    }

    public static final q L3(final MusicPlayerListActivity musicPlayerListActivity, com.tongdaxing.erban.libcommon.ext.r rVar) {
        r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: g7.h
            public final Object invoke(Object obj) {
                return MusicPlayerListActivity.O3(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q O3(MusicPlayerListActivity musicPlayerListActivity, View view) {
        musicPlayerListActivity.onReloadData();
        return q.a;
    }

    public static final q P3(final MusicPlayerListActivity musicPlayerListActivity, com.tongdaxing.erban.libcommon.ext.r rVar) {
        r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: g7.g
            public final Object invoke(Object obj) {
                return MusicPlayerListActivity.R3(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q R3(MusicPlayerListActivity musicPlayerListActivity, View view) {
        com.tongdaxing.erban.libcommon.ext.b.l(musicPlayerListActivity.i);
        com.tongdaxing.erban.libcommon.ext.b.i(musicPlayerListActivity.h);
        musicPlayerListActivity.showKeyboard(true);
        return q.a;
    }

    public static final void T3(MusicPlayerListActivity musicPlayerListActivity, View view) {
        musicPlayerListActivity.p3();
    }

    public static final void V3(MusicPlayerListActivity musicPlayerListActivity, View view) {
        musicPlayerListActivity.o3();
    }

    public static final q W3(MusicPlayerListActivity musicPlayerListActivity, List list) {
        musicPlayerListActivity.u = list;
        musicPlayerListActivity.m3();
        musicPlayerListActivity.t = CoreManager.getCore(IPlayerCore.class).getCurrent();
        musicPlayerListActivity.l4();
        return q.a;
    }

    public static final void X3(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public static final q d4(Throwable th) {
        return q.a;
    }

    public static final void f4(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public static final void g4(MusicPlayerListActivity musicPlayerListActivity, List list) {
        musicPlayerListActivity.u = list;
        if (musicPlayerListActivity.g.isComputingLayout()) {
            musicPlayerListActivity.s3().sendEmptyMessage(0);
        } else {
            musicPlayerListActivity.m3();
        }
    }

    public final void k4(String str) {
        this.v = str;
        j4();
    }

    private final void l4() {
        LocalMusicInfo localMusicInfo = this.t;
        if (localMusicInfo == null) {
            AppCompatTextView appCompatTextView = this.q;
            if (appCompatTextView != null) {
                appCompatTextView.setText(getString(R.string.music_no_play));
            }
            AppCompatTextView appCompatTextView2 = this.r;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setText("");
            }
            AppCompatImageView appCompatImageView = this.p;
            if (appCompatImageView != null) {
                appCompatImageView.setImageResource(R.drawable.icon_music_pause);
                return;
            }
            return;
        }
        AppCompatTextView appCompatTextView3 = this.q;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(localMusicInfo.getSongName());
        }
        int state = CoreManager.getCore(IPlayerCore.class).getState();
        AppCompatImageView appCompatImageView2 = this.p;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageResource(state == 1 ? R.drawable.icon_music_play_big : R.drawable.icon_music_pause);
        }
        AppCompatTextView appCompatTextView4 = this.r;
        if (appCompatTextView4 != null) {
            appCompatTextView4.setText(localMusicInfo.getArtistNames());
        }
    }

    private final void o3() {
        com.tongdaxing.erban.libcommon.ext.b.m(this.s, true);
    }

    private final void p3() {
        int state = CoreManager.getCore(IPlayerCore.class).getState();
        if (state == 1) {
            CoreManager.getCore(IPlayerCore.class).pause();
            return;
        }
        if (state == 2) {
            Integer numValueOf = Integer.valueOf(CoreManager.getCore(IPlayerCore.class).play((LocalMusicInfo) null));
            if ((numValueOf.intValue() < 0 ? numValueOf : null) != null) {
                toast(getString(R.string.music_play_failed_text));
                return;
            }
            return;
        }
        int iPlayNext = CoreManager.getCore(IPlayerCore.class).playNext();
        if (iPlayNext < 0) {
            if (iPlayNext == -3) {
                toast(getString(R.string.music_play_list_empty));
            } else {
                toast(getString(R.string.music_play_failed_text));
            }
        }
    }

    private final b s3() {
        return (b) this.w.getValue();
    }

    public static final b u3(MusicPlayerListActivity musicPlayerListActivity) {
        return new b(musicPlayerListActivity);
    }

    public static final q x3(final MusicPlayerListActivity musicPlayerListActivity, com.tongdaxing.erban.libcommon.ext.r rVar) {
        r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: g7.j
            public final Object invoke(Object obj) {
                return MusicPlayerListActivity.y3(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q y3(MusicPlayerListActivity musicPlayerListActivity, View view) {
        com.tongdaxing.erban.libcommon.ext.b.h(musicPlayerListActivity.i);
        com.tongdaxing.erban.libcommon.ext.b.l(musicPlayerListActivity.h);
        EditText editText = musicPlayerListActivity.n;
        if (editText != null) {
            editText.setText("");
        }
        musicPlayerListActivity.v = "";
        musicPlayerListActivity.showKeyboard(false);
        return q.a;
    }

    public static final q z3(final MusicPlayerListActivity musicPlayerListActivity, com.tongdaxing.erban.libcommon.ext.r rVar) {
        r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: g7.i
            public final Object invoke(Object obj) {
                return MusicPlayerListActivity.C3(this.a, (View) obj);
            }
        });
        return q.a;
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected int H1() {
        return R.layout.activity_music_player_list;
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void Q1() {
        com.tongdaxing.erban.libcommon.ext.b.k(this.j, new l() { // from class: g7.a
            public final Object invoke(Object obj) {
                return MusicPlayerListActivity.I3(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
        com.tongdaxing.erban.libcommon.ext.b.k(this.k, new l() { // from class: g7.k
            public final Object invoke(Object obj) {
                return MusicPlayerListActivity.L3(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
        com.tongdaxing.erban.libcommon.ext.b.k(this.l, new l() { // from class: g7.l
            public final Object invoke(Object obj) {
                return MusicPlayerListActivity.P3(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
        com.tongdaxing.erban.libcommon.ext.b.k(this.m, new l() { // from class: g7.m
            public final Object invoke(Object obj) {
                return MusicPlayerListActivity.x3(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
        com.tongdaxing.erban.libcommon.ext.b.k(this.o, new l() { // from class: g7.n
            public final Object invoke(Object obj) {
                return MusicPlayerListActivity.z3(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
        EditText editText = this.n;
        if (editText != null) {
            editText.setOnKeyListener(new View.OnKeyListener() { // from class: g7.o
                public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                    return MusicPlayerListActivity.E3(this.a, view, i, keyEvent);
                }
            });
        }
        EditText editText2 = this.n;
        if (editText2 != null) {
            editText2.addTextChangedListener(new c());
        }
        ((MusicPlayerListAdapter) this.a).setOnItemClickListener(this);
        ((MusicPlayerListAdapter) this.a).setOnItemChildClickListener(this);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void Y1() {
        this.h = findViewById(R.id.g_toolbar);
        this.i = findViewById(R.id.g_search);
        this.j = findViewById(R.id.btn_back);
        this.k = findViewById(R.id.btn_add);
        this.l = findViewById(R.id.btn_search);
        this.m = findViewById(R.id.btn_cancel_search);
        this.n = findViewById(R.id.et_search);
        this.o = findViewById(R.id.btn_edit_clear);
        this.p = findViewById(R.id.iv_music_play_pause_btn);
        this.q = findViewById(R.id.tv_song_name);
        this.r = findViewById(R.id.tv_artist_name);
        this.s = findViewById(R.id.music_seek_view);
        AppCompatImageView appCompatImageView = this.p;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: g7.p
                public final void onClick(View view) {
                    MusicPlayerListActivity.T3(this.a, view);
                }
            });
        }
        findViewById(R.id.iv_music_adjust_voice).setOnClickListener(new View.OnClickListener() { // from class: g7.q
            public final void onClick(View view) {
                MusicPlayerListActivity.V3(this.a, view);
            }
        });
    }

    public boolean blackStatusBar() {
        return false;
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void e2() {
        s sVarI = CoreManager.getCore(IPlayerCore.class).requestPlayerListLocalMusicInfos().i(gh.a.c());
        final l lVar = new l() { // from class: g7.s
            public final Object invoke(Object obj) {
                return MusicPlayerListActivity.W3(this.a, (List) obj);
            }
        };
        ih.g gVar = new ih.g() { // from class: g7.b
            public final void accept(Object obj) {
                MusicPlayerListActivity.X3(lVar, obj);
            }
        };
        final l lVar2 = new l() { // from class: g7.c
            public final Object invoke(Object obj) {
                return MusicPlayerListActivity.d4((Throwable) obj);
            }
        };
        sVarI.k(gVar, new ih.g() { // from class: g7.d
            public final void accept(Object obj) {
                MusicPlayerListActivity.f4(lVar2, obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0053 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x005e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x006d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x001a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x001a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x001a A[SYNTHETIC] */
    public final void j4() {
        String artistNames;
        Locale locale;
        String lowerCase;
        String lowerCase2;
        String str = this.v;
        if (str == null || str.length() == 0) {
            m3();
            return;
        }
        List list = this.u;
        List list2 = null;
        if (list != null) {
            List arrayList = new ArrayList();
            for (Object obj : list) {
                LocalMusicInfo localMusicInfo = (LocalMusicInfo) obj;
                String songName = localMusicInfo.getSongName();
                if (songName != null) {
                    Locale locale2 = Locale.ROOT;
                    String lowerCase3 = songName.toLowerCase(locale2);
                    r.g(lowerCase3, "toLowerCase(...)");
                    if (lowerCase3 != null) {
                        String lowerCase4 = this.v.toLowerCase(locale2);
                        r.g(lowerCase4, "toLowerCase(...)");
                        if (!kotlin.text.q.W(lowerCase3, lowerCase4, false, 2, (Object) null)) {
                            artistNames = localMusicInfo.getArtistNames();
                            if (artistNames != null) {
                                locale = Locale.ROOT;
                                lowerCase = artistNames.toLowerCase(locale);
                                r.g(lowerCase, "toLowerCase(...)");
                                if (lowerCase != null) {
                                    lowerCase2 = this.v.toLowerCase(locale);
                                    r.g(lowerCase2, "toLowerCase(...)");
                                    if (kotlin.text.q.W(lowerCase, lowerCase2, false, 2, (Object) null)) {
                                    }
                                }
                            }
                        }
                        arrayList.add(obj);
                    } else {
                        artistNames = localMusicInfo.getArtistNames();
                        if (artistNames != null) {
                            locale = Locale.ROOT;
                            lowerCase = artistNames.toLowerCase(locale);
                            r.g(lowerCase, "toLowerCase(...)");
                            if (lowerCase != null) {
                                lowerCase2 = this.v.toLowerCase(locale);
                                r.g(lowerCase2, "toLowerCase(...)");
                                if (kotlin.text.q.W(lowerCase, lowerCase2, false, 2, (Object) null)) {
                                    arrayList.add(obj);
                                }
                            }
                        }
                    }
                } else {
                    artistNames = localMusicInfo.getArtistNames();
                    if (artistNames != null) {
                        locale = Locale.ROOT;
                        lowerCase = artistNames.toLowerCase(locale);
                        r.g(lowerCase, "toLowerCase(...)");
                        if (lowerCase != null) {
                            lowerCase2 = this.v.toLowerCase(locale);
                            r.g(lowerCase2, "toLowerCase(...)");
                            if (kotlin.text.q.W(lowerCase, lowerCase2, false, 2, (Object) null)) {
                                arrayList.add(obj);
                            }
                        }
                    }
                }
            }
            list2 = arrayList;
        }
        s1(list2, getString(R.string.music_must_mp3), R.drawable.icon_music_empty);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected String l2() {
        String string = getString(R.string.my_music_play);
        r.g(string, "getString(...)");
        return string;
    }

    public final void m3() {
        s1(this.u, getString(R.string.music_must_mp3), R.drawable.icon_music_empty);
    }

    @CoreEvent(coreClientClass = IPlayerCoreClient.class)
    public final void onCurrentMusicUpdate(LocalMusicInfo localMusicInfo) {
        this.t = localMusicInfo;
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void onDestroy() {
        s3().removeCallbacksAndMessages((Object) null);
        super.onDestroy();
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LocalMusicInfo localMusicInfo;
        List data = ((MusicPlayerListAdapter) this.a).getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (localMusicInfo = (LocalMusicInfo) data.get(i)) == null) {
            return;
        }
        CoreManager.getCore(IPlayerCore.class).deleteMusicFromPlayerList(localMusicInfo);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LocalMusicInfo localMusicInfo;
        List data = ((MusicPlayerListAdapter) this.a).getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (localMusicInfo = (LocalMusicInfo) data.get(i)) == null) {
            return;
        }
        CoreManager.getCore(IPlayerCore.class).play(localMusicInfo);
    }

    @CoreEvent(coreClientClass = INetEaseLoginClient.class)
    public final void onKickedOut(StatusCode statusCode) {
        r.h(statusCode, DualStackEventExtension.KEY_CODE);
        finish();
    }

    @CoreEvent(coreClientClass = IPlayerCoreClient.class)
    public final void onMusicPause(LocalMusicInfo localMusicInfo) {
        this.t = localMusicInfo;
        l4();
    }

    @CoreEvent(coreClientClass = IPlayerCoreClient.class)
    public final void onMusicPlaying(LocalMusicInfo localMusicInfo) {
        this.t = localMusicInfo;
        l4();
        BaseQuickAdapter baseQuickAdapter = this.a;
        ((MusicPlayerListAdapter) baseQuickAdapter).notifyItemRangeChanged(0, ((MusicPlayerListAdapter) baseQuickAdapter).getItemCount());
    }

    @CoreEvent(coreClientClass = IPlayerCoreClient.class)
    public final void onMusicStop() {
        this.t = null;
        CoreManager.getCore(IPlayerCore.class).setCurrent((LocalMusicInfo) null);
        l4();
        BaseQuickAdapter baseQuickAdapter = this.a;
        ((MusicPlayerListAdapter) baseQuickAdapter).notifyItemRangeChanged(0, ((MusicPlayerListAdapter) baseQuickAdapter).getItemCount());
    }

    protected void onReceiveChatRoomEvent(RoomEvent roomEvent) {
        if (roomEvent == null || roomEvent.getEvent() == 0 || !AvRoomDataManager.get().isOwner(roomEvent.getAccount()) || roomEvent.getEvent() != 12) { // [ROLE: Self vs Other]
            return;
        }
        finish();
    }

    @CoreEvent(coreClientClass = IPlayerCoreClient.class)
    public final void onRefreshPlayerList(final List<? extends LocalMusicInfo> list) {
        ThreadUtil.runOnUiThread(new Runnable() { // from class: g7.e
            public final void run() {
                MusicPlayerListActivity.g4(this.a, list);
            }
        });
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public void onReloadData() {
        startActivity(new Intent(this, ScanLocalMusicListActivity.class));
    }

    protected void showKeyboard(boolean z) {
        Object systemService = getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (z) {
            EditText editText = this.n;
            if (editText != null) {
                editText.requestFocus();
            }
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(this.n, 1);
                return;
            }
            return;
        }
        if (inputMethodManager != null) {
            EditText editText2 = this.n;
            inputMethodManager.hideSoftInputFromWindow(editText2 != null ? editText2.getWindowToken() : null, 2);
        }
        EditText editText3 = this.n;
        if (editText3 != null) {
            editText3.clearFocus();
        }
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected boolean w1() {
        return false;
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public MusicPlayerListAdapter J1() {
        return new MusicPlayerListAdapter();
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected boolean y1() {
        return false;
    }
}