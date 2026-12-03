package com.kiyo.mobile.room.audio.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.presenter.redpackage.a;
import com.kiyo.mobile.room.audio.adapter.LocalMusicListAdapter;
import com.kiyo.mobile.room.presenter.base.a;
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
import m9.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpListActivity<Lcom/kiyo/mobile/room/audio/adapter/LocalMusicListAdapter;Lcom/kiyo/mobile/room/presenter/audio/a;Lcom/kiyo/mobile/room/presenter/audio/AudioRoomDetailPresenter;>;Lcom/kiyo/mobile/room/presenter/audio/a;
@b("Lcom/kiyo/mobile/room/presenter/audio/AudioRoomDetailPresenter;")
public final class ScanLocalMusicListActivity extends com.kiyo.mobile.base.activity.BaseMvpListActivity implements com.kiyo.mobile.room.presenter.audio.a {
    private androidx.appcompat.widget.AppCompatImageView h;
    private java.util.List i;
    private final kotlin.f j;
    private final com.tongdaxing.erban.libcommon.permission.PermissionActivity$a k;

    public ScanLocalMusicListActivity() {
        super();
        ScanLocalMusicListActivity$handler$2 v0 = new ScanLocalMusicListActivity$handler$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.j = v0;
        e v0 = new e(this);
        this.k = v0;
    }

    private static final void B2(com.kiyo.mobile.room.audio.activity.ScanLocalMusicListActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.h2();
    }

    private final void D2() {
        Animation v0 = AnimationUtils.loadAnimation(this, R.anim.rotate_fast_anim);
        LinearInterpolator v1 = new LinearInterpolator();
        v0.setInterpolator(v1);
        if (this.h != 0) {
            this.h.startAnimation(v0);
        }
    }

    private final void E2() {
        if (this.h != 0) {
            this.h.clearAnimation();
        }
    }

    public static void d2(com.kiyo.mobile.room.audio.activity.ScanLocalMusicListActivity p0, android.view.View p1) {
        ScanLocalMusicListActivity.B2(p0, p1);
    }

    public static void f2(com.kiyo.mobile.room.audio.activity.ScanLocalMusicListActivity p0) {
        ScanLocalMusicListActivity.k2(p0);
    }

    private final void h2() {
        if (Build$VERSION.SDK_INT >= 33) {
        } else {
        }
        new String[][1][0] = "android.permission.READ_EXTERNAL_STORAGE";
        this.checkPermission(this.k, R.string.ask_again, new String[][1]);
    }

    private static final void k2(com.kiyo.mobile.room.audio.activity.ScanLocalMusicListActivity p0) {
        t.f(p0, "this$0");
        p0.n2();
    }

    private final void n2() {
        IBaseCore v1 = CoreManager.getCore(IPlayerCore.class);
        boolean v1 = ((IPlayerCore) v1).isRefresh();
        if (v1 != 0) {
            String v0 = this.getString(R.string.music_scanning_waiting);
            this.toast(v0);
        } else {
            this.D2();
            String v1 = this.getString(R.string.music_begain_scan);
            this.toast(v1);
            IBaseCore v0 = CoreManager.getCore(v0);
            ((IPlayerCore) v0).refreshLocalMusic(0);
        }
    }

    private final com.kiyo.mobile.room.audio.activity.ScanLocalMusicListActivity$a v2() {
        Object v0 = this.j.getValue();
        return ((ScanLocalMusicListActivity$a) v0);
    }

    public void C0() {
        a.q(this);
    }

    protected int C1() {
        return R.layout.activity_scan_local_music_list;
    }

    public com.chad.library.adapter.base.BaseQuickAdapter E1() {
        LocalMusicListAdapter v0 = this.w2();
        return v0;
    }

    protected void H1() {
        ((LocalMusicListAdapter) this.a).setOnItemChildClickListener(this);
    }

    protected void I1() {
        View v0 = this.findViewById(R.id.iv_refresh_btn);
        this.h = ((AppCompatImageView) v0);
        if (((AppCompatImageView) v0) != 0) {
            d v1 = new d(this);
            ((AppCompatImageView) v0).setOnClickListener(v1);
        }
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
        boolean v1 = ((IPlayerCore) v1).isRefresh();
        if (v1 != 0) {
            this.D2();
        }
        IBaseCore v0 = CoreManager.getCore(IPlayerCore.class);
        List v0 = ((IPlayerCore) v0).requestLocalMusicInfos();
        this.i = v0;
        this.l2();
    }

    public void O0() {
        a.c(this);
    }

    protected String Q1() {
        String v0 = this.getString(R.string.music_my_local);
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

    public final void l2() {
        String v1 = this.getString(R.string.music_only_support_mp3);
        this.s1(this.i, v1, R.drawable.icon_music_refresh_big);
    }

    public void o2(com.tongdaxing.xchat_core.bean.room.turntable.TurntableCreateInfo p0) {
        a.l(this, p0);
    }

    protected void onDestroy() {
        if (this.h != 0) {
            this.h.clearAnimation();
        }
        ScanLocalMusicListActivity$a v0 = this.v2();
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
        List p0 = ((LocalMusicListAdapter) this.a).getData();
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
                        ((IPlayerCore) p1).addMusicToPlayerList(((LocalMusicInfo) p0));
                    }
                }
            }
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/im/login/INetEaseLoginClient;")
    public final void onKickedOut(com.netease.nimlib.sdk.StatusCode p0) {
        this.finish();
    }

    // Signature: (Ljava/util/List<+Lcom/tongdaxing/xchat_core/player/bean/LocalMusicInfo;>;)V
    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/player/IPlayerCoreClient;")
    public final void onRefreshLocalMusic(java.util.List p0) {
        this.E2();
        this.i = p0;
        boolean p0 = a.a(p0);
        if (p0 != 0) {
        } else {
        }
        this.toast(R.string.music_scan_finish);
        boolean p0 = this.g.isComputingLayout();
        if (p0 != 0) {
            ScanLocalMusicListActivity$a p0 = this.v2();
            p0.sendEmptyMessage(0);
        } else {
            this.l2();
        }
    }

    public void onReloadData() {
        this.h2();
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

    protected com.kiyo.mobile.room.audio.adapter.LocalMusicListAdapter w2() {
        LocalMusicListAdapter v0 = new LocalMusicListAdapter();
        return v0;
    }

    public void x2() {
        a.n(this);
    }

    public void y3(int p0, String p1, int p2) {
        a.i(this, p0, p1, p2);
    }

    // === Inner / Anonymous Class: ScanLocalMusicListActivity$a ===
    // Source file: SourceFile
    final class ScanLocalMusicListActivity$a extends android.os.Handler {
        private final java.lang.ref.WeakReference a;

        public ScanLocalMusicListActivity$a(com.kiyo.mobile.room.audio.activity.ScanLocalMusicListActivity p0) {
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
                if (((ScanLocalMusicListActivity) p0) == 0) {
                    return;
                }
                ((ScanLocalMusicListActivity) p0).l2();
            }
        }

    }
}
