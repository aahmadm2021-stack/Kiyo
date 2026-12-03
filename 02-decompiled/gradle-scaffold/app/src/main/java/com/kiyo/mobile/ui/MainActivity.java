package com.kiyo.mobile.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.Parcelable;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.blankj.utilcode.util.k;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.model.InitModel;
import com.kiyo.mobile.presenter.home.MainPresenter;
import com.kiyo.mobile.room.avroom.other.p;
import com.kiyo.mobile.service.DaemonService;
import com.kiyo.mobile.ui.home.dialog.AppUpdateDetailDialog;
import com.kiyo.mobile.ui.home.dialog.SignInMissionDialog;
import com.kiyo.mobile.ui.home.dialog.SignInRewardDialog;
import com.kiyo.mobile.ui.home.fragment.live.LivePagerAttentionStreamFragment;
import com.kiyo.mobile.ui.home.fragment.live.LivePagerFragment;
import com.kiyo.mobile.ui.login.activity.LoginActivity;
import com.kiyo.mobile.ui.me.wallet.fragment.MineFragment;
import com.kiyo.mobile.ui.message.fragment.MessageListFragment;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.ui.widget.tab.TabView;
import com.kiyo.mobile.utils.b;
import com.kiyo.mobile.utils.g;
import com.kiyo.mobile.utils.i;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.tongdaxing.erban.databinding.ActivityMainBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.permission.a;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.manager.log.LogEvent;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.manager.socket.ReUsedSocketFactory;
import com.tongdaxing.xchat_core.nim.uinfo.UserInfoHelper;
import com.tongdaxing.xchat_core.user.VersionsCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IAppInfoCore;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.JavaUtil;
import e9.b;
import f9.a;
import i7.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.s;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import z4.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/Hilt_MainActivity<Lcom/tongdaxing/xchat_core/bean/home/view/IMainView;Lcom/kiyo/mobile/presenter/home/MainPresenter;>;Lcom/tongdaxing/xchat_core/bean/home/view/IMainView;Lcom/kiyo/mobile/ui/home/dialog/h;Lcom/kiyo/mobile/ui/home/dialog/j;Li8/e;Lcom/kiyo/mobile/ui/home/dialog/c;
@b("Lcom/kiyo/mobile/presenter/home/MainPresenter;")
public final class MainActivity extends com.kiyo.mobile.ui.Hilt_MainActivity implements com.tongdaxing.xchat_core.bean.home.view.IMainView, com.kiyo.mobile.ui.home.dialog.h, com.kiyo.mobile.ui.home.dialog.j, i8.e, com.kiyo.mobile.ui.home.dialog.c {
    public static final com.kiyo.mobile.ui.MainActivity$a i;
    private int d;
    private boolean e;
    private boolean f;
    private final java.util.ArrayList g;
    private final kotlin.f h;

    static {
        MainActivity$a v0 = new MainActivity$a(0);
        MainActivity.i = v0;
    }

    public MainActivity() {
        super();
        ArrayList v0 = new ArrayList();
        this.g = v0;
        MainActivity$special$$inlined$binding$1 v0 = new MainActivity$special$$inlined$binding$1(this);
        f v0 = g.b(v0);
        this.h = v0;
    }

    private static final void C1(com.kiyo.mobile.ui.MainActivity p0) {
        t.f(p0, "this$0");
        p0.Q1();
    }

    private final void E1() {
        IBaseCore v0 = CoreManager.getCore(VersionsCore.class);
        ((VersionsCore) v0).checkVersion();
        ((VersionsCore) v0).requestSensitiveWord();
        IBaseCore v0 = CoreManager.getCore(IAppInfoCore.class);
        ((IAppInfoCore) v0).checkBanned();
    }

    private final com.tongdaxing.erban.databinding.ActivityMainBinding F1() {
        Object v0 = this.h.getValue();
        return ((ActivityMainBinding) v0);
    }

    private final void H1() {
        FragmentManager v0 = this.getSupportFragmentManager();
        Fragment v0 = k.c(v0, LivePagerFragment.class);
        if (v0 == 0) {
            LivePagerFragment v0 = LivePagerFragment.i.a();
        }
        FragmentManager v1 = this.getSupportFragmentManager();
        Fragment v1 = k.c(v1, LivePagerAttentionStreamFragment.class);
        if (v1 == 0) {
            LivePagerAttentionStreamFragment v1 = LivePagerAttentionStreamFragment.g.a();
        }
        FragmentManager v2 = this.getSupportFragmentManager();
        Fragment v2 = k.c(v2, MessageListFragment.class);
        if (v2 == 0) {
            MessageListFragment v2 = MessageListFragment.i.a();
        }
        FragmentManager v3 = this.getSupportFragmentManager();
        Fragment v3 = k.c(v3, MineFragment.class);
        if (v3 == 0) {
            MineFragment v3 = MineFragment.e.a();
        }
        new Fragment[][4][0] = v0;
        new Fragment[][4][1] = v1;
        new Fragment[][4][2] = v2;
        new Fragment[][4][3] = v3;
        List v0 = s.m(new Fragment[][4]);
        this.g.addAll(((Collection) v0));
        Iterator v0 = this.g.iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            FragmentManager v2 = this.getSupportFragmentManager();
            k.a(v2, ((Fragment) v1), R.id.main_fragment);
            // loop back -> :goto_68
        }
    }

    private static final void I1() {
        return;
    }

    private static final void K1(com.kiyo.mobile.ui.MainActivity p0, com.tongdaxing.xchat_core.manager.log.LogEvent p1) {
        t.f(p0, "this$0");
        p0.W1(p1);
    }

    private final void L1() {
        a.a.b(this);
        Intent v0 = this.getIntent();
        boolean v2 = v0.hasExtra("com.netease.nim.EXTRA.NOTIFY_CONTENT");
        if (v2 != 0) {
            Serializable v0 = v0.getSerializableExtra("com.netease.nim.EXTRA.NOTIFY_CONTENT");
            if (((IMMessage) v0) == 0) {
                return;
            }
            SessionTypeEnum v1 = ((IMMessage) v0).getSessionType();
            if (v1 == 0) {
            } else {
                int v1 = -1.ordinal();
            }
            if (MainActivity$b.a[v1] != 1) {
                if (MainActivity$b.a[v1] != 2) {
                } else {
                    String v0 = ((IMMessage) v0).getSessionId();
                    i.e(this, v0);
                    String v0 = v0.getSessionId();
                    i.b(this, v0);
                    boolean v1 = v0.hasExtra("APP_QUIT");
                    if (v1 != 0) {
                        IMNetEaseManager v0 = IMNetEaseManager.get();
                        v0.exitRoom(0);
                        this.onLogout();
                    } else {
                        boolean v1 = v0.hasExtra("EXTRA_JUMP_P2P");
                        if (v1 != 0) {
                            Parcelable v0 = v0.getParcelableExtra("data");
                            if (((Intent) v0) == 0) {
                                return;
                            }
                            String v0 = ((Intent) v0).getStringExtra("account");
                            if (v0 == 0) {
                                return;
                            }
                            i.b(this, v0);
                        } else {
                            boolean v2 = v0.hasExtra("url");
                            if (v2 != 0) {
                                boolean v6 = v0.hasExtra("type");
                                if (v6 != 0) {
                                boolean v7 = v0.hasExtra("url");
                                StringBuilder v8 = new StringBuilder();
                                v8.append("hasExtra url ");
                                v8.append(v7);
                                String v7 = v8.toString();
                                LogUtil.d(this.TAG, v7);
                                if (this.f == 0) {
                                boolean v6 = v0.hasExtra("url");
                                if (v6 == 0) { /* -> :cond_f8 */ }
                                boolean v6 = v0.hasExtra("type");
                                if (v6 == 0) { /* -> :cond_f8 */ }
                                this.f = 1;
                                int v2 = v0.getIntExtra("type", 0);
                                String v0 = v0.getStringExtra("url");
                                if (v2 == 2) { /* -> :cond_d3 */ }
                                if (v2 == 3) { /* -> :cond_c5 */ }
                                Intent v2 = new Intent(this, CommonWebViewActivity.class);
                                v2.putExtra("url", v0);
                                this.startActivity(v2);
                                long v5 = JavaUtil.str2long(v0);
                                p.n(this, v5, v6, 3, 0, 0, 0, 56, 0);
                                boolean v2 = v0.hasExtra("index");
                                if (v2 == 0) { /* -> :cond_f8 */ }
                                int v0 = v0.getIntExtra("index", v5);
                                ActivityMainBinding v1 = this.F1();
                                v1.mainTabLayout.t(v0);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private final void M1(int p0) {
        FragmentManager v0 = this.getSupportFragmentManager();
        k.e(v0);
        Object v0 = this.g.get(p0);
        k.j(((Fragment) v0));
        this.d = p0;
    }

    private final void N1(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getEvent();
            if (v0 == 0) {
            } else {
                int v0 = p0.getEvent();
                if (v0 != 1) {
                    if (v0 != 2) {
                        if (v0 != 32) {
                            if (v0 != 33) {
                                if (v0 != 119) {
                                if (v0 != 124) {
                                } else {
                                DaemonService.b.c(this);
                                if (v0 != 2) { /* -> :cond_52 */ }
                                int v0 = DaemonService.b.getReason_no();
                                if (v0 != 5) { /* -> :cond_52 */ }
                                int v0 = DaemonService.b.getReason_no();
                                String p0 = DaemonService.b.getReason_msg();
                                StringBuilder v1 = new StringBuilder();
                                v1.append(v0);
                                v1.append(":");
                                v1.append(p0);
                                String p0 = v1.toString();
                                this.toast(p0);
                                DaemonService.b.c(this);
                                Looper p0 = this.getMainLooper();
                                MessageQueue p0 = p0.getQueue();
                                c v0 = new c(this);
                                p0.addIdleHandler(v0);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static final boolean O1(com.kiyo.mobile.ui.MainActivity p0) {
        t.f(p0, "this$0");
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 != 0) {
            DaemonService.b.b(p0);
        }
        return 0;
    }

    private final void P1() {
        ActivityMainBinding v0 = this.F1();
        v0.mainTabLayout.t(this.d);
    }

    private final void Q1() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 != 0) {
            boolean v0 = v0.isAudioLiveRoom();
            if (v0 != 0) {
                i v0 = this.getDialogManager();
                String v1 = this.getString(R.string.audio_minimize_open_live_preview_tips);
                e v2 = new e(this);
                v0.x(v1, 1, v2);
            } else {
                AbstractMvpPresenter v0 = this.getMvpPresenter();
                long v2 = ((MainPresenter) v0).getCurrentUserId();
                p.n(this, v2, 1, 6, 0, 0, 0, 56, 0);
            }
        }
    }

    private static final void U1(com.kiyo.mobile.ui.MainActivity p0) {
        t.f(p0, "this$0");
        IMNetEaseManager v0 = IMNetEaseManager.get();
        v0.exitRoom(0);
        p0.onRoomExit();
        AbstractMvpPresenter v0 = p0.getMvpPresenter();
        long v2 = ((MainPresenter) v0).getCurrentUserId();
        p.n(p0, v2, v3, 6, 0, 0, 0, 56, 0);
    }

    public static final void V1(android.content.Context p0, int p1) {
        MainActivity.i.c(p0, p1);
    }

    private final void W1(com.tongdaxing.xchat_core.manager.log.LogEvent p0) {
        if (p0 != 0) {
            int p0 = p0.getDay();
        } else {
        }
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((MainPresenter) v0).uploadLogFile(-1);
    }

    private final void initiate() {
        this.P1();
    }

    public static void q1() {
        MainActivity.I1();
    }

    public static void r1(com.kiyo.mobile.ui.MainActivity p0) {
        MainActivity.C1(p0);
    }

    public static boolean s1(com.kiyo.mobile.ui.MainActivity p0) {
        boolean p0 = MainActivity.O1(p0);
        return p0;
    }

    public static void t1(com.kiyo.mobile.ui.MainActivity p0, com.tongdaxing.xchat_core.manager.log.LogEvent p1) {
        MainActivity.K1(p0, p1);
    }

    public static void u1(com.kiyo.mobile.ui.MainActivity p0) {
        MainActivity.U1(p0);
    }

    public void A(String p0) {
        t.f(p0, "downloadUrl");
        Intent v0 = new Intent("android.intent.action.VIEW");
        Uri p0 = Uri.parse(p0);
        v0.setData(p0);
        this.startActivity(v0);
        this.finish();
    }

    public void M() {
        j$a.a(this);
    }

    public void W() {
        b.c("signin_success_popup_click_more");
        CommonWebViewActivity.x.b(this, BaseUrl.MISSION_CENTER);
    }

    public void X() {
        b.c("signin_popup_click_signin");
        i v0 = this.getDialogManager();
        v0.y();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((MainPresenter) v0).postSignInMission();
    }

    public void b(int p0) {
        this.M1(p0);
    }

    public void d() {
        h$a.a(this);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/setting/ILanguageClient;")
    public final void languageModify() {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        v0.exitRoom(0);
        this.onRoomExit();
        this.finish();
    }

    public void onBackPressed() {
        this.moveTaskToBack(1);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        BranchTrackManager.createLoginEvent(this);
        this.H1();
        ArrayList p0 = new ArrayList();
        if (Build$VERSION.SDK_INT >= 33) {
            p0.add("android.permission.POST_NOTIFICATIONS");
        } else {
            p0.add("android.permission.READ_EXTERNAL_STORAGE");
            p0.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        a v0 = new a();
        Object[] p0 = p0.toArray(new String[][0]);
        Object[] p0 = Arrays.copyOf(((String[]) p0), ((String[]) p0).length);
        this.checkPermission(v0, R.string.ask_again, ((String[]) p0));
        this.L1();
        ActivityMainBinding p0 = this.F1();
        p0.mainTabLayout.set_delegate(this);
        b.a();
        IMNetEaseManager p0 = IMNetEaseManager.get();
        b v0 = new b(this);
        p0.subscribeLogEventObservable(v0, this);
        this.E1();
    }

    protected void onDestroy() {
        g.a.i();
        UserInfoHelper.clearAllObserver();
        this.onDestroy();
    }

    public boolean onKeyDown(int p0, android.view.KeyEvent p1) {
        if (p0 == 4) {
            this.moveTaskToBack(1);
            return 1;
        }
        boolean p0 = this.onKeyDown(1, p1);
        return p0;
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/im/login/INetEaseLoginClient;")
    public final void onKickedOut(com.netease.nimlib.sdk.StatusCode p0) {
        IBaseCore p0 = CoreManager.getCore(IAuthCore.class);
        ((IAuthCore) p0).logout();
        this.toast(R.string.kick_off_the_line);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/auth/IAuthClient;")
    public final void onLogin(com.tongdaxing.xchat_core.auth.AccountInfo p0) {
        this.initiate();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/auth/IAuthClient;")
    public final void onLogout() {
        this.onRoomExit();
        ReUsedSocketFactory.destroy();
        this.e = 0;
        this.d = 0;
        this.finish();
        LoginActivity.c.a(this);
    }

    protected void onNewIntent(android.content.Intent p0) {
        this.onNewIntent(p0);
        this.setIntent(p0);
        this.L1();
    }

    protected void onReceiveChatRoomEvent(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        this.N1(p0);
    }

    protected void onRestoreInstanceState(android.os.Bundle p0) {
        t.f(p0, "savedInstanceState");
        this.onRestoreInstanceState(p0);
        int p0 = p0.getInt("key_main_position");
        this.d = p0;
    }

    protected void onResume() {
        this.onResume();
        LogUtil.d("launch", "mainActivity onResume");
        if (this.e == 0) {
            this.e = 1;
            this.initiate();
            LogUtil.d("launch", "mainActivity initiate end");
        }
    }

    public void onRoomExit() {
        DaemonService.b.c(this);
    }

    protected void onSaveInstanceState(android.os.Bundle p0) {
        t.f(p0, "outState");
        this.onSaveInstanceState(p0);
        p0.putInt("key_main_position", this.d);
    }

    @CoreEvent(coreClientClass = "Lcom/netease/nim/uikit/session/module/IShareFansCoreClient;")
    public final void onShareFansJoin(long p0, int p1, String p2) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        boolean v0 = ((MainPresenter) v0).checkRoomParamsValid(p0, p1, p2);
        if (v0 != 0) {
            return;
        }
        p.n(this, p0, v3, p2, p3, 0, 0, 48, 0);
        StringBuilder p0 = new StringBuilder();
        p0.append("onShareFansJoin: roomType :");
        p0.append(p2);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/VersionsCoreClient;")
    public final void onVersionUpdateDialog(com.tongdaxing.xchat_core.bean.user.CheckUpdataBean p0) {
        AppUpdateDetailDialog p0 = AppUpdateDetailDialog.e.a(p0);
        if (p0 != 0) {
            p0.g4(this);
            this.showDialogFragment(p0);
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/room/face/IFaceCoreClient;")
    public final void shouldFaceReload() {
        InitModel v0 = InitModel.n();
        v0.t();
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    public void showMissionRewardDialog(com.tongdaxing.xchat_core.bean.home.mission.CheckInMissionInfo p0) {
        b.c("signin_success_popup");
        SignInRewardDialog p0 = SignInRewardDialog.f.a(p0);
        p0.Y3(this);
        this.showDialogFragment(p0);
    }

    public void showSignInMissionDialog(java.util.List p0) {
        b.c("signin_popup");
        SignInMissionDialog p0 = SignInMissionDialog.f.a(p0);
        p0.Z3(this);
        this.showDialogFragment(p0);
    }

    public void u() {
        this.finish();
    }

    public final void w1() {
        String[] v2 = new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
        boolean v2 = a.g(this, v2);
        if (v2 != 0) {
            this.Q1();
        } else {
            d v2 = new d(this);
            String[] v0 = new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
            this.checkPermission(v2, R.string.ask_again, v0);
        }
    }

    // === Inner / Anonymous Class: MainActivity$a ===
    // Source file: SourceFile
    public final class MainActivity$a {
        private MainActivity$a() {
            super();
        }

        public MainActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final android.content.Intent a(android.content.Context p0) {
            Intent v0 = new Intent(p0, MainActivity.class);
            v0.addFlags(603979776);
            return v0;
        }

        public final void b(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, MainActivity.class);
            v0.addFlags(603979776);
            p0.startActivity(v0);
        }

        public final void c(android.content.Context p0, int p1) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, MainActivity.class);
            v0.putExtra("index", p1);
            p0.startActivity(v0);
        }

    }

    // === Inner / Anonymous Class: MainActivity$b ===
    // Source file: SourceFile
    public abstract class MainActivity$b {
        public static final int[] a;

        static {
            SessionTypeEnum[] v0 = SessionTypeEnum.values();
            try {
                int v1 = SessionTypeEnum.P2P.ordinal();
                new int[][v0.length][v1] = 1;
            }
            catch (NoSuchFieldError e) {
                try {
                    int v1 = SessionTypeEnum.Team.ordinal();
                    new int[][v0.length][v1] = 2;
                }
                catch (NoSuchFieldError e) {
                    MainActivity$b.a = new int[][v0.length];
                }
            }
        }

    }
}
