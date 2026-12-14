package com.kiyo.mobile.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.MessageQueue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.l;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.model.InitModel;
import com.kiyo.mobile.presenter.home.MainPresenter;
import com.kiyo.mobile.room.avroom.other.o;
import com.kiyo.mobile.service.DaemonService;
import com.kiyo.mobile.ui.find.fragment.FindInfomationFragment;
import com.kiyo.mobile.ui.home.dialog.AppUpdateDetailDialog;
import com.kiyo.mobile.ui.home.dialog.SignInMissionDialog;
import com.kiyo.mobile.ui.home.dialog.SignInRewardDialog;
import com.kiyo.mobile.ui.home.fragment.live.LivePagerFragment;
import com.kiyo.mobile.ui.login.activity.LoginActivity;
import com.kiyo.mobile.ui.me.wallet.fragment.MineFragment;
import com.kiyo.mobile.ui.message.fragment.MessageListFragment;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.luck.picture.lib.permissions.PermissionConfig;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.session.constant.Extras;
import com.netease.nim.uikit.session.module.IShareFansCoreClient;
import com.netease.nimlib.sdk.NimIntent;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.tongdaxing.erban.databinding.ActivityMainBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.permission.PermissionActivity;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.AccountInfo;
import com.tongdaxing.xchat_core.auth.IAuthClient;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.home.mission.CheckInMissionInfo;
import com.tongdaxing.xchat_core.bean.home.view.IMainView;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkHelper;
import com.tongdaxing.xchat_core.bean.user.CheckUpdataBean;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.im.login.INetEaseLoginClient;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.manager.log.LogEvent;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.manager.socket.ReUsedSocketFactory;
import com.tongdaxing.xchat_core.nim.uinfo.UserInfoHelper;
import com.tongdaxing.xchat_core.room.face.IFaceCoreClient;
import com.tongdaxing.xchat_core.setting.ILanguageClient;
import com.tongdaxing.xchat_core.user.VersionsCore;
import com.tongdaxing.xchat_core.user.VersionsCoreClient;
import com.tongdaxing.xchat_core.utils.ConfigUitls;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IAppInfoCore;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.JavaUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.u;
import kotlin.f;
import kotlin.jvm.internal.r;
import ta.a0;
import ta.d0;

@lf.b(MainPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: getCurrentUserId, wallet, logout
 * Key Role Branches:
 *   - L451 [Self vs Other]: if (!DemoCache.hasCheckAdBanner(String.valueOf(getMvpPresenter().getCurrentUserId()))) {
 */
public final class MainActivity extends Hilt_MainActivity<IMainView, MainPresenter> implements IMainView, a0, d0, xc.e, ta.e {
    public static final a j = new a(null);
    private int e;
    private boolean f;
    private boolean g;
    private final ArrayList h = new ArrayList();
    private final f i = kotlin.g.b(new c(this));

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final Intent a(Context context) {
            Intent intent = new Intent(context, MainActivity.class);
            intent.addFlags(603979776);
            return intent;
        }

        public final void b(Context context) {
            r.h(context, "context");
            Intent intent = new Intent(context, MainActivity.class);
            intent.addFlags(603979776);
            context.startActivity(intent);
        }

        public final void c(Context context, int i) {
            r.h(context, "context");
            Intent intent = new Intent(context, MainActivity.class);
            intent.putExtra("index", i);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SessionTypeEnum.values().length];
            try {
                iArr[SessionTypeEnum.P2P.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SessionTypeEnum.Team.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public static final class c implements vh.a {
        final /* synthetic */ ComponentActivity a;

        public c(ComponentActivity componentActivity) {
            this.a = componentActivity;
        }

        public final g2.a invoke() throws NullPointerException {
            LayoutInflater layoutInflater = this.a.getLayoutInflater();
            r.g(layoutInflater, "getLayoutInflater(...)");
            Object objInvoke = ActivityMainBinding.class.getMethod("inflate", new Class[]{LayoutInflater.class}).invoke((Object) null, new Object[]{layoutInflater});
            if (objInvoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.ActivityMainBinding");
            }
            ActivityMainBinding activityMainBinding = (ActivityMainBinding) objInvoke;
            this.a.setContentView(activityMainBinding.getRoot());
            return activityMainBinding;
        }
    }

    public static final void H1(MainActivity mainActivity) {
        mainActivity.l2();
    }

    private final void J1() {
        VersionsCore core = CoreManager.getCore(VersionsCore.class);
        core.checkVersion();
        core.requestSensitiveWord();
        CoreManager.getCore(IAppInfoCore.class).checkBanned();
    }

    private final ActivityMainBinding O1() {
        return (ActivityMainBinding) this.i.getValue();
    }

    private final void Q1() {
        LivePagerFragment livePagerFragmentC = l.c(getSupportFragmentManager(), LivePagerFragment.class);
        if (livePagerFragmentC == null) {
            livePagerFragmentC = LivePagerFragment.l.a();
        }
        FindInfomationFragment findInfomationFragmentC = l.c(getSupportFragmentManager(), FindInfomationFragment.class);
        if (findInfomationFragmentC == null) {
            findInfomationFragmentC = FindInfomationFragment.a.b(FindInfomationFragment.g, false, 1, null);
        }
        MessageListFragment messageListFragmentC = l.c(getSupportFragmentManager(), MessageListFragment.class);
        if (messageListFragmentC == null) {
            messageListFragmentC = MessageListFragment.a.b(MessageListFragment.j, false, 1, null);
        }
        MineFragment mineFragmentC = l.c(getSupportFragmentManager(), MineFragment.class);
        if (mineFragmentC == null) {
            mineFragmentC = MineFragment.a.b(MineFragment.h, false, 1, null);
        }
        this.h.addAll(u.q(new Fragment[]{livePagerFragmentC, findInfomationFragmentC, messageListFragmentC, mineFragmentC}));
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            l.a(getSupportFragmentManager(), (Fragment) it.next(), R.id.main_fragment);
        }
    }

    public static final void Y1() {
    }

    public static final void b2(MainActivity mainActivity, LogEvent logEvent) {
        mainActivity.s2(logEvent);
    }

    private final void c2() {
        String stringExtra;
        ab.a.a.b(this);
        Intent intent = getIntent();
        if (intent.hasExtra(NimIntent.EXTRA_NOTIFY_CONTENT)) {
            IMMessage serializableExtra = intent.getSerializableExtra(NimIntent.EXTRA_NOTIFY_CONTENT);
            if (serializableExtra == null) {
                return;
            }
            SessionTypeEnum sessionType = serializableExtra.getSessionType();
            int i = sessionType == null ? -1 : b.a[sessionType.ordinal()];
            if (i == 1) {
                com.kiyo.mobile.utils.g.b(this, serializableExtra.getSessionId());
                return;
            } else {
                if (i != 2) {
                    return;
                }
                com.kiyo.mobile.utils.g.e(this, serializableExtra.getSessionId());
                return;
            }
        }
        if (intent.hasExtra("APP_QUIT")) {
            LogUtil.i("room_log ---> IM", "MainActivity EXTRA_APP_QUIT -> exitRoom");
            IMNetEaseManager.get().exitRoom((qf.a) null);
            onLogout();
            return;
        }
        if (intent.hasExtra("EXTRA_JUMP_P2P")) {
            Intent parcelableExtra = intent.getParcelableExtra("data");
            if (parcelableExtra == null || (stringExtra = parcelableExtra.getStringExtra(Extras.EXTRA_ACCOUNT)) == null) {
                return;
            }
            com.kiyo.mobile.utils.g.b(this, stringExtra);
            return;
        }
        if (!intent.hasExtra("url") || !intent.hasExtra("type")) {
            if (intent.hasExtra("index")) {
                O1().mainTabLayout.w(intent.getIntExtra("index", 0));
                return;
            }
            return;
        }
        LogUtil.d(((AbstractMvpActivity) this).TAG, "hasExtra url " + intent.hasExtra("url"));
        if (!this.g && intent.hasExtra("url") && intent.hasExtra("type")) {
            this.g = true;
            int intExtra = intent.getIntExtra("type", 0);
            String stringExtra2 = intent.getStringExtra("url");
            if (intExtra == 2) {
                o.m(this, JavaUtil.str2long(stringExtra2), 3, null, 0, false, 56, null);
            } else {
                if (intExtra != 3) {
                    return;
                }
                Intent intent2 = new Intent(this, CommonWebViewActivity.class);
                intent2.putExtra("url", stringExtra2);
                startActivity(intent2);
            }
        }
    }

    private final void d2(int i) {
        l.e(getSupportFragmentManager());
        l.j((Fragment) this.h.get(i));
        this.e = i;
        if (this.h.get(i) instanceof FindInfomationFragment) {
            FirebaseStatisticManager.onFirebaseEvent("view_discovery_page");
        }
    }

    private final void e2(RoomEvent roomEvent) {
        if (roomEvent == null || roomEvent.getEvent() == 0) {
            return;
        }
        int event = roomEvent.getEvent();
        if (event == 1) {
            getMainLooper().getQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.kiyo.mobile.ui.c
                public final boolean queueIdle() {
                    return MainActivity.h2(this.a);
                }
            });
            return;
        }
        if (event != 2) {
            if (event != 32) {
                if (event != 33) {
                    if (event != 119) {
                        if (event != 124) {
                            return;
                        }
                    }
                }
                DaemonService.c.c(this);
                return;
            }
            DaemonService.c.c(this);
            return;
        }
        if (event == 2 && roomEvent.getReason_no() == 5 && roomEvent.getBlockInfo() == null) {
            toast(roomEvent.getReason_no() + ":" + roomEvent.getReason_msg());
        }
        DaemonService.c.c(this);
    }

    public static final boolean h2(MainActivity mainActivity) {
        if (AvRoomDataManager.get().getCurrentRoomInfo() == null) {
            return false;
        }
        DaemonService.c.b(mainActivity);
        return false;
    }

    private final void initiate() {
        k2();
    }

    private final void k2() {
        O1().mainTabLayout.w(this.e);
    }

    private final void l2() {
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo == null || !currentRoomInfo.isAudioLiveRoom()) {
            o.m(this, getMvpPresenter().getCurrentUserId(), 6, null, 0, false, 56, null);
        } else if (AudioPkHelper.hasInitiatePk()) {
            ToastUtils.r(R.string.audio_room_pk_in_pk_leave_hint);
        } else {
            getDialogManager().z(getString(R.string.audio_minimize_open_live_preview_tips), true, new vf.g.c() { // from class: com.kiyo.mobile.ui.e
                public final void a() {
                    MainActivity.n2(this.a);
                }
            });
        }
    }

    public static final void n2(MainActivity mainActivity) {
        IMNetEaseManager.get().exitRoom((qf.a) null);
        mainActivity.onRoomExit();
        o.m(mainActivity, mainActivity.getMvpPresenter().getCurrentUserId(), 6, null, 0, false, 56, null);
    }

    public static final void r2(Context context, int i) {
        j.c(context, i);
    }

    private final void s2(LogEvent logEvent) {
        int day = logEvent != null ? logEvent.getDay() : -1;
        MainPresenter mvpPresenter = getMvpPresenter();
        if (logEvent == null) {
            logEvent = new LogEvent().setDay(day);
        }
        r.e(logEvent);
        mvpPresenter.uploadLogFile(logEvent);
    }

    @Override // ta.d0
    public void A() {
        FirebaseStatisticManager.onFirebaseEvent("signin_success_popup_click_more");
        CommonWebViewActivity.C.b(this, BaseUrl.getMissionCenterUrl());
    }

    public final void C1() {
        if (com.tongdaxing.erban.libcommon.permission.a.g(this, new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"})) {
            l2();
        } else {
            checkPermission(new PermissionActivity.a() { // from class: com.kiyo.mobile.ui.d
                public final void a() {
                    MainActivity.H1(this.a);
                }
            }, R.string.ask_again, new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"});
        }
    }

    @Override // ta.a0
    public void S() {
        a0.a.a(this);
    }

    public void V() {
        LogUtil.i(((AbstractMvpActivity) this).TAG, "appUpdateDetailDialogDelegateOnUpgradeDismiss --> MainActivity finish");
        finish();
    }

    @Override // xc.e
    public void c(int i) {
        d2(i);
    }

    public void j(String str) {
        r.h(str, "downloadUrl");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        startActivity(intent);
        LogUtil.i(((AbstractMvpActivity) this).TAG, "appUpdateDetailDialogDelegateOnUpgradeSelected --> MainActivity finish");
        finish();
    }

    @Override // ta.a0
    public void k0() {
        FirebaseStatisticManager.onFirebaseEvent("signin_popup_click_signin");
        getDialogManager().D();
        getMvpPresenter().postSignInMission();
    }

    @Override // ta.d0
    public void l() {
        d0.a.a(this);
    }

    @CoreEvent(coreClientClass = ILanguageClient.class)
    public final void languageModify() {
        IMNetEaseManager.get().exitRoom((qf.a) null);
        onRoomExit();
        LogUtil.i(((AbstractMvpActivity) this).TAG, "languageModify --> MainActivity finish");
        finish();
    }

    protected boolean onBackPressedHandled() {
        moveTaskToBack(true);
        return true;
    }

    @Override // com.kiyo.mobile.ui.Hilt_MainActivity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BranchTrackManager.createLoginEvent();
        Q1();
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 33) {
            arrayList.add("android.permission.POST_NOTIFICATIONS");
        } else {
            arrayList.add(PermissionConfig.READ_EXTERNAL_STORAGE);
            arrayList.add(PermissionConfig.WRITE_EXTERNAL_STORAGE);
        }
        PermissionActivity.a aVar = new PermissionActivity.a() { // from class: com.kiyo.mobile.ui.a
            public final void a() {
                MainActivity.Y1();
            }
        };
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        checkPermission(aVar, R.string.ask_again, (String[]) Arrays.copyOf(strArr, strArr.length));
        c2();
        O1().mainTabLayout.set_delegate(this);
        com.kiyo.mobile.utils.b.a();
        IMNetEaseManager.get().subscribeLogEventObservable(new ih.g() { // from class: com.kiyo.mobile.ui.b
            public final void accept(Object obj) {
                MainActivity.b2(this.a, (LogEvent) obj);
            }
        }, this);
        J1();
        getMvpPresenter().getClientLogQuery();
        if (!DemoCache.hasCheckAdBanner(String.valueOf(getMvpPresenter().getCurrentUserId()))) { // [ROLE: Self vs Other]
            getMvpPresenter().getPopUpBanner();
        }
        ConfigUitls.refreshTuringShield();
        getMvpPresenter().getResourceAllConfig();
        getMvpPresenter().getLetterList();
    }

    @Override // com.kiyo.mobile.ui.Hilt_MainActivity
    protected void onDestroy() {
        UserInfoHelper.clearAllObserver();
        super.onDestroy();
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        moveTaskToBack(true);
        return true;
    }

    @CoreEvent(coreClientClass = INetEaseLoginClient.class)
    public final void onKickedOut(StatusCode statusCode) {
        CoreManager.getCore(IAuthCore.class).logout();
        toast(R.string.kick_off_the_line);
    }

    @CoreEvent(coreClientClass = IAuthClient.class)
    public final void onLogin(AccountInfo accountInfo) {
        initiate();
    }

    @CoreEvent(coreClientClass = IAuthClient.class)
    public final void onLogout() {
        onRoomExit();
        ReUsedSocketFactory.destroy();
        this.f = false;
        this.e = 0;
        DemoCache.releaseCurrentAccountInfo();
        LogUtil.i(((AbstractMvpActivity) this).TAG, "onLogout --> MainActivity finish");
        finish();
        LoginActivity.d.a(this);
    }

    protected void onNewIntent(Intent intent) {
        super/*androidx.activity.ComponentActivity*/.onNewIntent(intent);
        setIntent(intent);
        c2();
    }

    protected void onReceiveChatRoomEvent(RoomEvent roomEvent) {
        e2(roomEvent);
    }

    protected void onRestoreInstanceState(Bundle bundle) {
        r.h(bundle, "savedInstanceState");
        super/*android.app.Activity*/.onRestoreInstanceState(bundle);
        this.e = bundle.getInt("key_main_position");
    }

    protected void onResume() {
        super.onResume();
        LogUtil.d("launch", "mainActivity onResume");
        if (this.f) {
            return;
        }
        this.f = true;
        initiate();
        LogUtil.d("launch", "mainActivity initiate end");
    }

    public void onRoomExit() {
        DaemonService.c.c(this);
    }

    protected void onSaveInstanceState(Bundle bundle) {
        r.h(bundle, "outState");
        super/*com.tongdaxing.erban.libcommon.base.AbstractMvpActivity*/.onSaveInstanceState(bundle);
        bundle.putInt("key_main_position", this.e);
    }

    @CoreEvent(coreClientClass = IShareFansCoreClient.class)
    public final void onShareFansJoin(long j2, int i, String str) {
        if (getMvpPresenter().checkRoomParamsValid(j2, i)) {
            return;
        }
        o.m(this, j2, i, null, 0, false, 56, null);
    }

    @CoreEvent(coreClientClass = VersionsCoreClient.class)
    public final void onVersionUpdateDialog(CheckUpdataBean checkUpdataBean) {
        AppUpdateDetailDialog appUpdateDetailDialogA = AppUpdateDetailDialog.e.a(checkUpdataBean);
        if (appUpdateDetailDialogA != null) {
            appUpdateDetailDialogA.V5(this);
            showDialogFragment(appUpdateDetailDialogA);
        }
    }

    @CoreEvent(coreClientClass = IFaceCoreClient.class)
    public final void shouldFaceReload() {
        InitModel.n().v();
    }

    @Override // com.kiyo.mobile.ui.Hilt_MainActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    public void showMissionRewardDialog(CheckInMissionInfo checkInMissionInfo) {
        FirebaseStatisticManager.onFirebaseEvent("signin_success_popup");
        SignInRewardDialog signInRewardDialogA = SignInRewardDialog.f.a(checkInMissionInfo);
        signInRewardDialogA.S5(this);
        showDialogFragment(signInRewardDialogA);
    }

    public void showSignInMissionDialog(List list) {
        FirebaseStatisticManager.onFirebaseEvent("signin_popup");
        SignInMissionDialog signInMissionDialogA = SignInMissionDialog.f.a(list);
        signInMissionDialogA.T5(this);
        showDialogFragment(signInMissionDialogA);
    }
}