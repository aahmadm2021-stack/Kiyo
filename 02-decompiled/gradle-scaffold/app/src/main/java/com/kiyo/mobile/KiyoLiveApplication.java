package com.kiyo.mobile;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.http.HttpResponseCache;
import android.os.Build;
import android.webkit.WebView;
import com.blankj.utilcode.util.h0;
import com.facebook.FacebookSdk;
import com.google.firebase.FirebaseApp;
import com.google.firebase.appcheck.FirebaseAppCheck;
import com.google.firebase.appcheck.playintegrity.PlayIntegrityAppCheckProviderFactory;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.hl.cocos.manager.CocosResManager;
import com.juxiao.androidx.international.utils.LanguageUtils;
import com.juxiao.library_utils.SystemUtil;
import com.juxiao.library_utils.log.LogLevel;
import com.juxiao.library_utils.log.LogUtil;
import com.juxiao.library_utils.storage.StorageType;
import com.juxiao.library_utils.storage.StorageUtil;
import com.kiyo.mobile.ui.launch.activity.NimMiddleProcessActivity;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.SDKOptions;
import com.netease.nimlib.sdk.StatusBarNotificationConfig;
import com.netease.nimlib.sdk.auth.LoginInfo;
import com.netease.nimlib.sdk.mixpush.MixPushConfig;
import com.netease.nimlib.sdk.msg.MessageNotifierCustomization;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.tencent.mmkv.MMKVLogLevel;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.CoreRegisterCenter;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.gift.IGiftCore;
import com.tongdaxing.xchat_core.bean.im.CustomAttachment;
import com.tongdaxing.xchat_core.constant.Env;
import com.tongdaxing.xchat_core.faceu.utils.nama.FURenderer;
import com.tongdaxing.xchat_core.im.login.INetEaseLoginCore;
import com.tongdaxing.xchat_core.im.message.IIMMessageCore;
import com.tongdaxing.xchat_core.im.notification.INotificationCore;
import com.tongdaxing.xchat_core.im.sysmsg.ISysMsgCore;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.manager.svg.SvgaUrlDecoder;
import com.tongdaxing.xchat_core.pay.IPayCore;
import com.tongdaxing.xchat_core.realm.IRealmCore;
import com.tongdaxing.xchat_core.room.face.IFaceCore;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import java.io.File;
import kotlin.jvm.internal.r;
import kotlin.text.q;
import vh.l;
import x3.k;

public class KiyoLiveApplication extends Hilt_KiyoLiveApplication {

    private com.kiyo.mobile.ui.widget.minimize.a f٤٧١٣c = new com.kiyo.mobile.ui.widget.minimize.a();

    private final KiyoLiveApplication$messageNotifierCustomization$1 f٤٧١٤d = new MessageNotifierCustomization() { // from class: com.kiyo.mobile.KiyoLiveApplication$messageNotifierCustomization$1
        @Override // com.netease.nimlib.sdk.msg.MessageNotifierCustomization
        public String makeCategory(IMMessage iMMessage) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }

        @Override // com.netease.nimlib.sdk.msg.MessageNotifierCustomization
        public String makeNotifyContent(String str, IMMessage iMMessage) {
            if ((iMMessage != null ? iMMessage.getMsgType() : null) == MsgTypeEnum.custom) {
                MsgAttachment attachment = iMMessage.getAttachment();
                CustomAttachment customAttachment = attachment instanceof CustomAttachment ? (CustomAttachment) attachment : null;
                if (customAttachment != null && customAttachment.getFirst() == 6) {
                    String fromNick = iMMessage.getFromNick();
                    r.g(fromNick, "getFromNick(...)");
                    return fromNick;
                }
            }
            String string = this.this$0.getString(R.string.receive_a_msg);
            r.g(string, "getString(...)");
            return string;
        }

        @Override // com.netease.nimlib.sdk.msg.MessageNotifierCustomization
        public String makeRevokeMsgTip(String str, IMMessage iMMessage) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }

        @Override // com.netease.nimlib.sdk.msg.MessageNotifierCustomization
        public String makeTicker(String str, IMMessage iMMessage) {
            if ((iMMessage != null ? iMMessage.getMsgType() : null) == MsgTypeEnum.custom) {
                MsgAttachment attachment = iMMessage.getAttachment();
                CustomAttachment customAttachment = attachment instanceof CustomAttachment ? (CustomAttachment) attachment : null;
                if (customAttachment != null && customAttachment.getFirst() == 6) {
                    String fromNick = iMMessage.getFromNick();
                    r.g(fromNick, "getFromNick(...)");
                    return fromNick;
                }
            }
            String string = this.this$0.getString(R.string.receive_a_msg);
            r.g(string, "getString(...)");
            return string;
        }
    };

    private final void e() {
        NimUIKit.init$default(null, null, 3, null);
        if (q.E("google", "huawei", true)) {
            BasicConfig.INSTANCE.setChannel("huawei");
        } else {
            BasicConfig.INSTANCE.setChannel("google_play");
        }
        Env.Companion.getInstance().init();
        try {
            HttpResponseCache.install(new File(getCacheDir(), "http"), 268435456L);
        } catch (Exception e) {
            e.printStackTrace();
        }
        CoreRegisterCenter.registerCore();
        CoreManager.getCore(IRealmCore.class);
        CoreManager.getCore(IUserCore.class);
        CoreManager.getCore(INetEaseLoginCore.class);
        CoreManager.getCore(IGiftCore.class);
        CoreManager.getCore(IFaceCore.class);
        CoreManager.getCore(IPayCore.class);
        CoreManager.getCore(IIMMessageCore.class);
        CoreManager.getCore(ISysMsgCore.class).registSystemMessageObserver(true);
        CoreManager.getCore(INetEaseLoginCore.class).registerAuthServiceObserver(true);
        CoreManager.getCore(INotificationCore.class).observeCustomNotification(true);
        FURenderer.getInstance().setup(this);
        AppGlobalVariable.INSTANCE.initOnlineAssets();
    }

    private final void f() {
        FirebaseApp.initializeApp(this);
        FirebaseAppCheck firebaseAppCheck = FirebaseAppCheck.getInstance();
        r.g(firebaseAppCheck, "getInstance(...)");
        firebaseAppCheck.installAppCheckProviderFactory(PlayIntegrityAppCheckProviderFactory.getInstance());
    }

    private final void g() {
        File externalFilesDir = getExternalFilesDir((String) null);
        StorageUtil.init(this, externalFilesDir != null ? externalFilesDir.getAbsolutePath() : null);
        LogUtil.init(this);
        LogUtil.setLevelForConsole(LogLevel.LEVEL_NONE);
    }

    private final LoginInfo h() {
        return DemoCache.getNIMLoginInfo();
    }

    private final void i(Context context) {
        String processName = SystemUtil.getProcessName(context);
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                WebView.setDataDirectorySuffix(processName);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static final kotlin.q j(Throwable th) {
        th.printStackTrace();
        LogUtil.e("KiyoLiveApplication", "rxjava error ", th);
        LogUtil.flushToDisk();
        return kotlin.q.a;
    }

    public static final void k(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final SDKOptions l() {
        String str;
        SDKOptions sDKOptions = new SDKOptions();
        sDKOptions.sessionReadAck = true;
        sDKOptions.asyncInitSDK = true;
        sDKOptions.disableAwake = true;
        MixPushConfig mixPushConfig = new MixPushConfig();
        mixPushConfig.fcmCertificateName = "gcm_wooya";
        sDKOptions.mixPushConfig = mixPushConfig;
        StatusBarNotificationConfig statusBarNotificationConfig = new StatusBarNotificationConfig();
        statusBarNotificationConfig.notificationEntrance = NimMiddleProcessActivity.class;
        statusBarNotificationConfig.ledARGB = -16711936;
        statusBarNotificationConfig.ledOnMs = 1000;
        statusBarNotificationConfig.ledOffMs = 1500;
        statusBarNotificationConfig.notificationSound = "android.resource://com.netease.nim.demo/raw/msg";
        sDKOptions.statusBarNotificationConfig = statusBarNotificationConfig;
        sDKOptions.messageNotifierCustomization = this.f٤٧١٤d;
        sDKOptions.appKey = "6114172ddaaf1e8aea7513942ec9ef85";
        try {
            str = StorageUtil.getDirectoryByDirType(StorageType.TYPE_FILE) + "/nim";
        } catch (ArrayIndexOutOfBoundsException e) {
            LogUtil.w("KiyoLiveApplication", "NIMClient init options exception : " + e.getMessage());
            str = null;
        }
        sDKOptions.sdkStorageRootPath = str;
        sDKOptions.preloadAttach = true;
        sDKOptions.thumbnailSize = com.juxiao.androidx.widget.f.e(this) >> 1;
        return sDKOptions;
    }

    protected void attachBaseContext(Context context) throws RuntimeException {
        r.h(context, "base");
        super/*android.content.ContextWrapper*/.attachBaseContext(context);
        i(context);
        androidx.multidex.a.l(context);
    }

    @Override // com.kiyo.mobile.Hilt_KiyoLiveApplication
    public void onCreate() throws IllegalArgumentException {
        super.onCreate();
        try {
            new WebView(this).destroy();
        } catch (Exception e) {
            e.printStackTrace();
        }
        f();
        BaseApplication.INSTANCE.onCreate(this);
        if (SystemUtil.inMainProcess(this)) {
            g();
            BranchTrackManager.initiate(this);
            registerActivityLifecycleCallbacks(this.f٤٧١٣c);
            FacebookSdk.U(getString(R.string.facebook_app_id));
            FacebookSdk.L(this);
            db.a.d();
            FirebaseStatisticManager.init(this);
            m6.a.k(this);
            m6.a.u(MMKVLogLevel.LevelNone);
            m6.a.t(true, "HgpAOU9KMy");
            LanguageUtils.b(this);
            Resources resources = h0.a().getResources();
            r.g(resources, "getResources(...)");
            Configuration configuration = resources.getConfiguration();
            r.g(configuration, "getConfiguration(...)");
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
            NIMClient.init(this, h(), l());
            j6.a.a(this);
            final l lVar = new l() { // from class: com.kiyo.mobile.d
                public final Object invoke(Object obj) {
                    return KiyoLiveApplication.j((Throwable) obj);
                }
            };
            mh.a.z(new ih.g() { // from class: com.kiyo.mobile.e
                public final void accept(Object obj) {
                    KiyoLiveApplication.k(lVar, obj);
                }
            });
            k.g(R.id.tag_glide);
            e();
            if (!r.c(DemoCache.getTuringDevice(), com.blankj.utilcode.util.i.c())) {
                wf.c.a.d(this);
            }
            com.opensource.svgaplayer.l.b(this, 0, 0L, false, null, new SvgaUrlDecoder(), null, 94, null);
            CocosResManager.b.z(this);
        }
    }

    public void onLowMemory() {
        super.onLowMemory();
        of.b.a(this).onLowMemory();
        com.opensource.svgaplayer.l.c();
    }

    public void onTrimMemory(int i2) {
        super.onTrimMemory(i2);
        of.b.a(this).s(i2);
    }
}