package com.kiyo.mobile.room.audio.activity;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.room.audio.activity.ScanLocalMusicListActivity;
import com.kiyo.mobile.room.audio.adapter.LocalMusicListAdapter;
import com.kiyo.mobile.room.presenter.audio.AudioRoomDetailPresenter;
import com.luck.picture.lib.permissions.PermissionConfig;
import com.netease.nim.uikit.R;
import com.netease.nimlib.sdk.StatusCode;
import com.tongdaxing.erban.libcommon.permission.PermissionActivity;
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
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.r;
import kotlin.q;
import lf.b;
import vh.l;

@b(AudioRoomDetailPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: isOwner
 * Key Role Branches:
 *   - L253 [Self vs Other]: if (roomEvent == null || roomEvent.getEvent() == 0 || !AvRoomDataManager.get().isOwner(roomEvent
 */
public final class ScanLocalMusicListActivity extends BaseMvpListActivity<LocalMusicListAdapter, com.kiyo.mobile.room.presenter.audio.b, AudioRoomDetailPresenter> implements com.kiyo.mobile.room.presenter.audio.b {
    private AppCompatImageView h;
    private List i;
    private final f j = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: g7.t
        public final Object invoke() {
            return ScanLocalMusicListActivity.X2(this.a);
        }
    });
    private final PermissionActivity.a k = new PermissionActivity.a() { // from class: g7.u
        public final void a() {
            ScanLocalMusicListActivity.P2(this.a);
        }
    };

    public static final class a extends Handler {
        private final WeakReference a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ScanLocalMusicListActivity scanLocalMusicListActivity) {
            super(Looper.getMainLooper());
            r.h(scanLocalMusicListActivity, "view");
            this.a = new WeakReference(scanLocalMusicListActivity);
        }

        public void handleMessage(Message message) {
            ScanLocalMusicListActivity scanLocalMusicListActivity;
            r.h(message, "msg");
            super.handleMessage(message);
            if (message.what != 0 || (scanLocalMusicListActivity = (ScanLocalMusicListActivity) this.a.get()) == null) {
                return;
            }
            scanLocalMusicListActivity.Q2();
        }
    }

    private final void O2() {
        checkPermission(this.k, R.string.ask_again, new String[]{Build.VERSION.SDK_INT >= 33 ? PermissionConfig.READ_MEDIA_AUDIO : PermissionConfig.READ_EXTERNAL_STORAGE});
    }

    public static final void P2(ScanLocalMusicListActivity scanLocalMusicListActivity) {
        scanLocalMusicListActivity.R2();
    }

    private final void R2() {
        if (CoreManager.getCore(IPlayerCore.class).isRefresh()) {
            toast(getString(R.string.music_scanning_waiting));
            return;
        }
        o3();
        toast(getString(R.string.music_begain_scan));
        CoreManager.getCore(IPlayerCore.class).refreshLocalMusic((List) null);
    }

    private final a V2() {
        return (a) this.j.getValue();
    }

    public static final a X2(ScanLocalMusicListActivity scanLocalMusicListActivity) {
        return new a(scanLocalMusicListActivity);
    }

    public static final void c3(ScanLocalMusicListActivity scanLocalMusicListActivity, View view) {
        scanLocalMusicListActivity.O2();
    }

    public static final q d3(ScanLocalMusicListActivity scanLocalMusicListActivity, List list) {
        scanLocalMusicListActivity.i = list;
        scanLocalMusicListActivity.Q2();
        return q.a;
    }

    public static final void g3(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public static final q k3(Throwable th) {
        return q.a;
    }

    public static final void l3(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public static final void m3(ScanLocalMusicListActivity scanLocalMusicListActivity, List list) {
        scanLocalMusicListActivity.p3();
        scanLocalMusicListActivity.i = list;
        scanLocalMusicListActivity.toast(tf.a.a(list) ? R.string.music_scan_no_result : R.string.music_scan_finish);
        if (scanLocalMusicListActivity.g.isComputingLayout()) {
            scanLocalMusicListActivity.V2().sendEmptyMessage(0);
        } else {
            scanLocalMusicListActivity.Q2();
        }
    }

    private final void o3() {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.rotate_fast_anim);
        animationLoadAnimation.setInterpolator(new LinearInterpolator());
        AppCompatImageView appCompatImageView = this.h;
        if (appCompatImageView != null) {
            appCompatImageView.startAnimation(animationLoadAnimation);
        }
    }

    private final void p3() {
        AppCompatImageView appCompatImageView = this.h;
        if (appCompatImageView != null) {
            appCompatImageView.clearAnimation();
        }
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected int H1() {
        return R.layout.activity_scan_local_music_list;
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void Q1() {
        ((LocalMusicListAdapter) this.a).setOnItemChildClickListener(this);
    }

    public final void Q2() {
        s1(this.i, getString(R.string.music_only_support_mp3), R.drawable.icon_music_refresh_big);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void Y1() {
        AppCompatImageView appCompatImageViewFindViewById = findViewById(R.id.iv_refresh_btn);
        this.h = appCompatImageViewFindViewById;
        if (appCompatImageViewFindViewById != null) {
            appCompatImageViewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: g7.a0
                public final void onClick(View view) {
                    ScanLocalMusicListActivity.c3(this.a, view);
                }
            });
        }
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public LocalMusicListAdapter J1() {
        return new LocalMusicListAdapter();
    }

    public boolean blackStatusBar() {
        return false;
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void e2() {
        if (CoreManager.getCore(IPlayerCore.class).isRefresh()) {
            o3();
        }
        s sVarI = CoreManager.getCore(IPlayerCore.class).requestLocalMusicInfos().i(gh.a.c());
        final l lVar = new l() { // from class: g7.v
            public final Object invoke(Object obj) {
                return ScanLocalMusicListActivity.d3(this.a, (List) obj);
            }
        };
        ih.g gVar = new ih.g() { // from class: g7.w
            public final void accept(Object obj) {
                ScanLocalMusicListActivity.g3(lVar, obj);
            }
        };
        final l lVar2 = new l() { // from class: g7.x
            public final Object invoke(Object obj) {
                return ScanLocalMusicListActivity.k3((Throwable) obj);
            }
        };
        sVarI.k(gVar, new ih.g() { // from class: g7.y
            public final void accept(Object obj) {
                ScanLocalMusicListActivity.l3(lVar2, obj);
            }
        });
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected String l2() {
        String string = getString(R.string.music_my_local);
        r.g(string, "getString(...)");
        return string;
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void onDestroy() {
        AppCompatImageView appCompatImageView = this.h;
        if (appCompatImageView != null) {
            appCompatImageView.clearAnimation();
        }
        V2().removeCallbacksAndMessages((Object) null);
        super.onDestroy();
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LocalMusicInfo localMusicInfo;
        List data = ((LocalMusicListAdapter) this.a).getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (localMusicInfo = (LocalMusicInfo) data.get(i)) == null) {
            return;
        }
        CoreManager.getCore(IPlayerCore.class).addMusicToPlayerList(localMusicInfo);
    }

    @CoreEvent(coreClientClass = INetEaseLoginClient.class)
    public final void onKickedOut(StatusCode statusCode) {
        finish();
    }

    protected void onReceiveChatRoomEvent(RoomEvent roomEvent) {
        if (roomEvent == null || roomEvent.getEvent() == 0 || !AvRoomDataManager.get().isOwner(roomEvent.getAccount()) || roomEvent.getEvent() != 12) { // [ROLE: Self vs Other]
            return;
        }
        finish();
    }

    @CoreEvent(coreClientClass = IPlayerCoreClient.class)
    public final void onRefreshLocalMusic(final List<? extends LocalMusicInfo> list) {
        ThreadUtil.runOnUiThread(new Runnable() { // from class: g7.z
            public final void run() {
                ScanLocalMusicListActivity.m3(this.a, list);
            }
        });
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public void onReloadData() {
        O2();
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
    protected boolean y1() {
        return false;
    }
}