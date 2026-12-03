package com.kiyo.mobile.room.audio.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.presenter.redpackage.a;
import com.kiyo.mobile.room.audio.adapter.MusicPlayerListAdapter;
import com.kiyo.mobile.room.audio.widget.VoiceSeekView;
import com.kiyo.mobile.room.presenter.base.a;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.player.IPlayerCore;
import com.tongdaxing.xchat_core.player.bean.LocalMusicInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import e9.b;
import f9.a;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpListActivity<Lcom/kiyo/mobile/room/audio/adapter/MusicPlayerListAdapter;Lcom/kiyo/mobile/room/presenter/audio/a;Lcom/kiyo/mobile/room/presenter/audio/AudioRoomDetailPresenter;>;Lcom/kiyo/mobile/room/presenter/audio/a;
@b("Lcom/kiyo/mobile/room/presenter/audio/AudioRoomDetailPresenter;")
public final class MusicPlayerListActivity extends com.kiyo.mobile.base.activity.BaseMvpListActivity implements com.kiyo.mobile.room.presenter.audio.a {
    public static final com.kiyo.mobile.room.audio.activity.MusicPlayerListActivity$a o;
    private androidx.appcompat.widget.AppCompatImageView h;
    private androidx.appcompat.widget.AppCompatTextView i;
    private androidx.appcompat.widget.AppCompatTextView j;
    private com.kiyo.mobile.room.audio.widget.VoiceSeekView k;
    private com.tongdaxing.xchat_core.player.bean.LocalMusicInfo l;
    private java.util.List m;
    private final kotlin.f n;

    static {
        MusicPlayerListActivity$a v0 = new MusicPlayerListActivity$a(0);
        MusicPlayerListActivity.o = v0;
    }

    public MusicPlayerListActivity() {
        super();
        MusicPlayerListActivity$handler$2 v0 = new MusicPlayerListActivity$handler$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.n = v0;
    }

    private static final void B2(com.kiyo.mobile.room.audio.activity.MusicPlayerListActivity p0) {
        t.f(p0, "this$0");
        p0.onReloadData();
    }

    private static final void D2(com.kiyo.mobile.room.audio.activity.MusicPlayerListActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.n2();
    }

    private static final void E2(com.kiyo.mobile.room.audio.activity.MusicPlayerListActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.l2();
    }

    private final void I2() {
        if (this.l != 0) {
            if (this.i == 0) {
            } else {
                String v3 = this.l.getSongName();
                this.i.setText(v3);
            }
            IBaseCore v2 = CoreManager.getCore(IPlayerCore.class);
            int v2 = ((IPlayerCore) v2).getState();
            if (this.h != 0) {
                if (v2 == 1) {
                }
                this.h.setImageResource(R.drawable.icon_music_play_big);
            }
            if (this.j == 0) {
            } else {
                String v0 = this.l.getArtistNames();
                this.j.setText(v0);
                if (this.i == 0) {
                } else {
                    String v2 = this.getString(R.string.music_no_play);
                    this.i.setText(v2);
                }
                if (this.j == 0) {
                } else {
                    this.j.setText("");
                }
                if (this.h != 0) {
                    this.h.setImageResource(this.j);
                }
            }
        }
    }

    public static void d2(com.kiyo.mobile.room.audio.activity.MusicPlayerListActivity p0) {
        MusicPlayerListActivity.B2(p0);
    }

    public static void f2(com.kiyo.mobile.room.audio.activity.MusicPlayerListActivity p0, android.view.View p1) {
        MusicPlayerListActivity.D2(p0, p1);
    }

    public static void h2(com.kiyo.mobile.room.audio.activity.MusicPlayerListActivity p0, android.view.View p1) {
        MusicPlayerListActivity.E2(p0, p1);
    }

    private final void l2() {
        c.o(this.k, 1);
    }

    private final void n2() {
        IBaseCore v1 = CoreManager.getCore(IPlayerCore.class);
        int v1 = ((IPlayerCore) v1).getState();
        if (v1 != 1) {
            if (v1 != 2) {
                IBaseCore v0 = CoreManager.getCore(IPlayerCore.class);
                int v0 = ((IPlayerCore) v0).playNext();
                if (v0 < 0) {
                    if (v0 == -3) {
                        String v0 = this.getString(R.string.music_play_list_empty);
                        this.toast(v0);
                    } else {
                        String v0 = this.getString(R.string.music_play_failed_text);
                        this.toast(v0);
                        IBaseCore v0 = CoreManager.getCore(v0);
                        int v0 = ((IPlayerCore) v0).play(0);
                        Integer v0 = Integer.valueOf(v0);
                        int v3 = v0.intValue();
                        if (v3 < 0) {
                        } else {
                        }
                        if (0 != 0) {
                        }
                        if (v0 != 0) {
                            v0.intValue();
                            String v0 = this.getString(R.string.music_play_failed_text);
                            this.toast(v0);
                            IBaseCore v0 = CoreManager.getCore(v0);
                            ((IPlayerCore) v0).pause();
                        }
                    }
                }
            }
        }
    }

    private final com.kiyo.mobile.room.audio.activity.MusicPlayerListActivity$b v2() {
        Object v0 = this.n.getValue();
        return ((MusicPlayerListActivity$b) v0);
    }

    public void C0() {
        a.q(this);
    }

    protected int C1() {
        return R.layout.activity_music_player_list;
    }

    public com.chad.library.adapter.base.BaseQuickAdapter E1() {
        MusicPlayerListAdapter v0 = this.w2();
        return v0;
    }

    protected void H1() {
        ((MusicPlayerListAdapter) this.a).setOnItemClickListener(this);
        ((MusicPlayerListAdapter) this.a).setOnItemChildClickListener(this);
        a v1 = new a(this);
        this.f.setOnRightImgBtnClickListener(v1);
    }

    protected void I1() {
        View v0 = this.findViewById(R.id.iv_music_play_pause_btn);
        this.h = ((AppCompatImageView) v0);
        View v0 = this.findViewById(R.id.tv_song_name);
        this.i = ((AppCompatTextView) v0);
        View v0 = this.findViewById(R.id.tv_artist_name);
        this.j = ((AppCompatTextView) v0);
        View v0 = this.findViewById(R.id.music_seek_view);
        this.k = ((VoiceSeekView) v0);
        if (this.h != 0) {
            b v1 = new b(this);
            this.h.setOnClickListener(v1);
        }
        View v0 = this.findViewById(R.id.iv_music_adjust_voice);
        c v1 = new c(this);
        ((AppCompatImageView) v0).setOnClickListener(v1);
    }

    public void L0(java.util.List p0) {
        a.k(this, p0);
    }

    public void M0(com.tongdaxing.xchat_core.bean.room.level.RoomLevelTaskInfo p0) {
        a.h(this, p0);
    }

    public void N(com.tongdaxing.xchat_core.bean.room.level.RoomLevelRewardInfo p0) {
        a.g(this, p0);
    }

    protected void N1() {
        IBaseCore v1 = CoreManager.getCore(IPlayerCore.class);
        List v1 = ((IPlayerCore) v1).requestPlayerListLocalMusicInfos();
        this.m = v1;
        this.k2();
        IBaseCore v0 = CoreManager.getCore(IPlayerCore.class);
        LocalMusicInfo v0 = ((IPlayerCore) v0).getCurrent();
        this.l = v0;
        this.I2();
    }

    public void O0() {
        a.c(this);
    }

    protected String Q1() {
        String v0 = this.getString(R.string.my_music_play);
        t.e(v0, "getString(...)");
        return v0;
    }

    public void S1() {
        a.p(this);
    }

    public void U(com.tongdaxing.xchat_core.bean.room.level.RoomLevelInfo p0) {
        a.f(this, p0);
    }

    public void W2(long p0, boolean p1) {
        a.s(this, p0, p1, p2);
    }

    public void Z1(com.tongdaxing.xchat_core.bean.room.LuckyPoundGiftInfo p0) {
        a.e(this, p0);
    }

    public boolean blackStatusBar() {
        return 0;
    }

    public void c1(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0) {
        a.t(this, p0);
    }

    public void checkImagesResult(String p0, com.tongdaxing.xchat_core.bean.CheckImageInfo p1) {
        a.b(this, p0, p1);
    }

    public void d3() {
        a.m(this);
    }

    public void f0() {
        a.j(this);
    }

    public void h() {
        a.d(this);
    }

    public void h0() {
        a.r(this);
    }

    public final void k2() {
        String v1 = this.getString(R.string.music_must_mp3);
        this.s1(this.m, v1, R.drawable.icon_music_empty);
    }

    public void o2(com.tongdaxing.xchat_core.bean.room.turntable.TurntableCreateInfo p0) {
        a.l(this, p0);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/player/IPlayerCoreClient;")
    public final void onCurrentMusicUpdate(com.tongdaxing.xchat_core.player.bean.LocalMusicInfo p0) {
        this.l = p0;
    }

    protected void onDestroy() {
        MusicPlayerListActivity$b v0 = this.v2();
        v0.removeCallbacksAndMessages(0);
        this.onDestroy();
    }

    public void onGetRoomLuckyDetailListResult(java.util.List p0) {
        a.a(this, p0);
    }

    public void onGrabRoomLuckyBagAlreadyReceived() {
        a.b(this);
    }

    public void onGrabRoomLuckyBagReset() {
        a.c(this);
    }

    public void onGrabRoomLuckyBagResult(int p0) {
        a.d(this, p0);
    }

    public void onInitRoomLuckyBagResult(com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p0) {
        a.e(this, p0);
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        List p0 = ((MusicPlayerListAdapter) this.a).getData();
        t.c(p0);
        boolean p1 = ((Collection) p0).isEmpty();
        if ((p1 ^ 1) != 0) {
            if (p2 >= 0) {
                int p1 = p0.size();
                if (p2 < p1) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p0 = 0.get(p2);
                    if (((LocalMusicInfo) p0) != 0) {
                        IBaseCore p1 = CoreManager.getCore(IPlayerCore.class);
                        ((IPlayerCore) p1).deleteMusicFromPlayerList(((LocalMusicInfo) p0));
                    }
                }
            }
        }
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        List p0 = ((MusicPlayerListAdapter) this.a).getData();
        t.c(p0);
        boolean p1 = ((Collection) p0).isEmpty();
        if ((p1 ^ 1) != 0) {
            if (p2 >= 0) {
                int p1 = p0.size();
                if (p2 < p1) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p0 = 0.get(p2);
                    if (((LocalMusicInfo) p0) != 0) {
                        IBaseCore p1 = CoreManager.getCore(IPlayerCore.class);
                        ((IPlayerCore) p1).play(((LocalMusicInfo) p0));
                    }
                }
            }
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/im/login/INetEaseLoginClient;")
    public final void onKickedOut(com.netease.nimlib.sdk.StatusCode p0) {
        t.f(p0, "code");
        this.finish();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/player/IPlayerCoreClient;")
    public final void onMusicPause(com.tongdaxing.xchat_core.player.bean.LocalMusicInfo p0) {
        this.l = p0;
        this.I2();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/player/IPlayerCoreClient;")
    public final void onMusicPlaying(com.tongdaxing.xchat_core.player.bean.LocalMusicInfo p0) {
        this.l = p0;
        this.I2();
        int p0 = ((MusicPlayerListAdapter) this.a).getItemCount();
        ((MusicPlayerListAdapter) this.a).notifyItemRangeChanged(0, p0);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/player/IPlayerCoreClient;")
    public final void onMusicStop() {
        this.l = 0;
        this.I2();
    }

    // Signature: (Ljava/util/List<+Lcom/tongdaxing/xchat_core/player/bean/LocalMusicInfo;>;)V
    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/player/IPlayerCoreClient;")
    public final void onRefreshPlayerList(java.util.List p0) {
        this.m = p0;
        boolean p0 = this.g.isComputingLayout();
        if (p0 != 0) {
            MusicPlayerListActivity$b p0 = this.v2();
            p0.sendEmptyMessage(0);
        } else {
            this.k2();
        }
    }

    public void onReloadData() {
        Intent v0 = new Intent(this, ScanLocalMusicListActivity.class);
        this.startActivity(v0);
    }

    public void s2(long p0, boolean p1, com.tongdaxing.xchat_core.bean.user.UserInfo p2) {
        a.o(this, p0, p1, p2, p3);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    protected boolean t1() {
        return 0;
    }

    protected boolean u1() {
        return 0;
    }

    public void u2(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0) {
        a.a(this, p0);
    }

    protected com.kiyo.mobile.room.audio.adapter.MusicPlayerListAdapter w2() {
        MusicPlayerListAdapter v0 = new MusicPlayerListAdapter();
        return v0;
    }

    public void x2() {
        a.n(this);
    }

    public void y3(int p0, String p1, int p2) {
        a.i(this, p0, p1, p2);
    }

    // === Inner / Anonymous Class: MusicPlayerListActivity$a ===
    // Source file: SourceFile
    public final class MusicPlayerListActivity$a {
        private MusicPlayerListActivity$a() {
            super();
        }

        public MusicPlayerListActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, MusicPlayerListActivity.class);
            p0.startActivity(v0);
        }

    }

    // === Inner / Anonymous Class: MusicPlayerListActivity$b ===
    // Source file: SourceFile
    final class MusicPlayerListActivity$b extends android.os.Handler {
        private final java.lang.ref.WeakReference a;

        public MusicPlayerListActivity$b(com.kiyo.mobile.room.audio.activity.MusicPlayerListActivity p0) {
            t.f(p0, "view");
            Looper v0 = Looper.getMainLooper();
            super(v0);
            WeakReference v0 = new WeakReference(p0);
            this.a = v0;
        }

        public void handleMessage(android.os.Message p0) {
            t.f(p0, "msg");
            this.handleMessage(p0);
            if (p0.what == 0) {
                Object p0 = this.a.get();
                if (((MusicPlayerListActivity) p0) == 0) {
                    return;
                }
                ((MusicPlayerListActivity) p0).k2();
            }
        }

    }
}
