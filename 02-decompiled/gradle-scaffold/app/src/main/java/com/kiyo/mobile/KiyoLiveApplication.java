package com.kiyo.mobile;

import android.app.Application;
import android.content.Context;
import android.net.http.HttpResponseCache;
import android.webkit.WebView;
import androidx.multidex.a;
import c5.a;
import com.bumptech.glide.c;
import com.google.firebase.FirebaseApp;
import com.google.firebase.appcheck.FirebaseAppCheck;
import com.google.firebase.appcheck.playintegrity.PlayIntegrityAppCheckProviderFactory;
import com.juxiao.androidx.international.utils.LanguageUtils;
import com.juxiao.library_utils.DisplayUtils;
import com.juxiao.library_utils.SystemUtil;
import com.juxiao.library_utils.log.LogLevel;
import com.juxiao.library_utils.log.LogUtil;
import com.juxiao.library_utils.storage.StorageType;
import com.juxiao.library_utils.storage.StorageUtil;
import com.kiyo.mobile.ui.launch.activity.NimMiddleProcessActivity;
import com.kiyo.mobile.ui.widget.minimize.MiniViewActivityLifecycleCallbacks;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.SDKOptions;
import com.netease.nimlib.sdk.StatusBarNotificationConfig;
import com.netease.nimlib.sdk.auth.LoginInfo;
import com.netease.nimlib.sdk.mixpush.MixPushConfig;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.tencent.mmkv.MMKVLogLevel;
import com.tongdaxing.erban.libcommon.net.rxnet.client.RxNetHelper;
import com.tongdaxing.erban.libcommon.net.rxnet.model.HttpParams;
import com.tongdaxing.xchat_core.CoreRegisterCenter;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.bean.gift.IGiftCore;
import com.tongdaxing.xchat_core.bean.im.CustomAttachment;
import com.tongdaxing.xchat_core.constant.Env;
import com.tongdaxing.xchat_core.im.login.INetEaseLoginCore;
import com.tongdaxing.xchat_core.im.message.IIMMessageCore;
import com.tongdaxing.xchat_core.im.notification.INotificationCore;
import com.tongdaxing.xchat_core.im.sysmsg.ISysMsgCore;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.pay.IPayCore;
import com.tongdaxing.xchat_core.realm.IRealmCore;
import com.tongdaxing.xchat_core.room.face.IFaceCore;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.VersionUtil;
import eb.a;
import h9.b;
import java.io.File;
import java.io.InputStream;
import k8.a;
import k9.b;
import kotlin.jvm.internal.t;
import kotlin.text.k;
import m2.k;
import mb.l;
import z4.a;
import z4.b;

// Source file: SourceFile
public class KiyoLiveApplication extends com.kiyo.mobile.Hilt_KiyoLiveApplication {
    private com.kiyo.mobile.ui.widget.minimize.MiniViewActivityLifecycleCallbacks c;
    private final com.kiyo.mobile.KiyoLiveApplication$messageNotifierCustomization$1 d;

    public KiyoLiveApplication() {
        super();
        MiniViewActivityLifecycleCallbacks v0 = new MiniViewActivityLifecycleCallbacks();
        this.c = v0;
        KiyoLiveApplication$messageNotifierCustomization$1 v0 = new KiyoLiveApplication$messageNotifierCustomization$1(this);
        this.d = v0;
    }

    public static void c(mb.l p0, Object p1) {
        KiyoLiveApplication.l(p0, p1);
    }

    private final void d() {
        NimUIKit.init$default(0, 0, 3, 0);
        boolean v0 = k.s("google", "huawei", 1);
        if (v0 != 0) {
            BasicConfig.INSTANCE.setChannel("huawei");
        } else {
            BasicConfig.INSTANCE.setChannel("google_play");
        }
        Env v0 = Env.instance();
        v0.init();
        try {
            File v1 = this.getCacheDir();
            File v0 = new File(v1, "http");
            HttpResponseCache.install(v0, 268435456, v4);
        }
        catch (Exception e) {
            e.printStackTrace();
            t.e(UriProvider.JAVA_WEB_URL, "JAVA_WEB_URL");
            this.i(UriProvider.JAVA_WEB_URL);
            CoreRegisterCenter.registerCore();
            CoreManager.getCore(IRealmCore.class);
            CoreManager.getCore(IUserCore.class);
            CoreManager.getCore(INetEaseLoginCore.class);
            CoreManager.getCore(IGiftCore.class);
            CoreManager.getCore(IFaceCore.class);
            CoreManager.getCore(IPayCore.class);
            CoreManager.getCore(IIMMessageCore.class);
            IBaseCore v1 = CoreManager.getCore(ISysMsgCore.class);
            ((ISysMsgCore) v1).registSystemMessageObserver(1);
            IBaseCore v0 = CoreManager.getCore(INetEaseLoginCore.class);
            ((INetEaseLoginCore) v0).registerAuthServiceObserver(1);
            IBaseCore v0 = CoreManager.getCore(INotificationCore.class);
            ((INotificationCore) v0).observeCustomNotification(1);
        }
    }

    private final void f() {
        FirebaseApp.initializeApp(this);
        FirebaseAppCheck v0 = FirebaseAppCheck.getInstance();
        t.e(v0, "getInstance(...)");
        PlayIntegrityAppCheckProviderFactory v1 = PlayIntegrityAppCheckProviderFactory.getInstance();
        v0.installAppCheckProviderFactory(v1);
    }

    private final void g() {
        String v0 = VersionUtil.getManufacturer();
        boolean v0 = t.a(v0, VersionUtil.HUAWEI);
        if (v0 != 0) {
            String v0 = VersionUtil.getSystemVersion();
            boolean v1 = t.a(VersionUtil.VERSION_5_1, v0);
            if (v1 == 0) {
                boolean v0 = t.a(VersionUtil.VERSION_5_1_1, v0);
                if (v0 != 0) {
                    a.a(this);
                }
            }
        }
    }

    private final void h() {
        File v1 = this.getExternalFilesDir(0);
        if (v1 != 0) {
            String v0 = v1.getAbsolutePath();
        }
        StorageUtil.init(this, v0);
        LogUtil.init(this);
        LogUtil.setLevelForConsole(LogLevel.LEVEL_NONE);
    }

    private final void i(String p0) {
        HttpParams v0 = new HttpParams();
        RxNetHelper.Companion.setBaseUrl(p0);
        RxNetHelper.Companion.setMHttpParams(v0);
        b p0 = new b();
        RxNetHelper.Companion.setHostnameVerifier(p0);
        RxNetHelper$Companion.certificates$default(RxNetHelper.Companion, 0, 0, new InputStream[][0], 3, 0);
    }

    private final com.netease.nimlib.sdk.auth.LoginInfo j() {
        LoginInfo v0 = DemoCache.getNIMLoginInfo();
        return v0;
    }

    private final void k(android.content.Context p0) {
        String p0 = SystemUtil.getProcessName(p0);
        if (Build$VERSION.SDK_INT >= 28) {
            try {
                j.a(p0);
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static final void l(mb.l p0, Object p1) {
        t.f(p0, "$tmp0");
        p0.invoke(p1);
    }

    private final com.netease.nimlib.sdk.SDKOptions m() {
        SDKOptions v0 = new SDKOptions();
        v0.sessionReadAck = 1;
        v0.asyncInitSDK = 1;
        v0.disableAwake = 1;
        MixPushConfig v2 = new MixPushConfig();
        v2.fcmCertificateName = "gcm_wooya";
        v0.mixPushConfig = v2;
        StatusBarNotificationConfig v2 = new StatusBarNotificationConfig();
        v2.notificationEntrance = NimMiddleProcessActivity.class;
        v2.ledARGB = -16711936;
        v2.ledOnMs = 1000;
        v2.ledOffMs = 1500;
        v2.notificationSound = "android.resource://com.netease.nim.demo/raw/msg";
        v0.statusBarNotificationConfig = v2;
        v0.messageNotifierCustomization = this.d;
        v0.appKey = "6114172ddaaf1e8aea7513942ec9ef85";
        try {
            String v2 = StorageUtil.getDirectoryByDirType(StorageType.TYPE_FILE);
            StringBuilder v3 = new StringBuilder();
            v3.append(v2);
            v3.append("/nim");
            String v2 = v3.toString();
        }
        catch (ArrayIndexOutOfBoundsException e) {
            String v2 = e.getMessage();
            StringBuilder v3 = new StringBuilder();
            v3.append("NIMClient init options exception : ");
            v3.append(v2);
            String v2 = v3.toString();
            LogUtil.w("KiyoLiveApplication", v2);
            v0.sdkStorageRootPath = 0;
            v0.preloadAttach = 1;
            int v2 = DisplayUtils.getScreenWidth(this);
            v0.thumbnailSize = (v2 >> 1);
            return v0;
        }
    }

    protected void attachBaseContext(android.content.Context p0) {
        t.f(p0, "base");
        this.attachBaseContext(p0);
        this.k(p0);
        a.l(p0);
    }

    public void onCreate() {
        this.onCreate();
        try {
            WebView v0 = new WebView(this);
            v0.destroy();
        }
        catch (Exception e) {
            e.printStackTrace();
            boolean v0 = SystemUtil.inMainProcess(this);
            if (v0 != 0) {
                this.h();
                this.f();
                BranchTrackManager.initiate(this);
                this.registerActivityLifecycleCallbacks(this.c);
                b.b(this);
                a.k(this);
                a.u(MMKVLogLevel.LevelNone);
                a.t(1, "HgpAOU9KMy");
                LanguageUtils.b(this);
                LoginInfo v0 = this.j();
                SDKOptions v1 = this.m();
                NIMClient.init(this, v0, v1);
                a.a(this);
                k v1 = new k(KiyoLiveApplication$onCreate$1.INSTANCE);
                a.z(v1);
                k.o(R.id.tag_glide);
                this.d();
                this.g();
            }
        }
    }

    public void onLowMemory() {
        this.onLowMemory();
        c v0 = b.a(this);
        v0.onLowMemory();
    }

    public void onTrimMemory(int p0) {
        this.onTrimMemory(p0);
        c v0 = b.a(this);
        v0.s(p0);
    }

    // === Inner / Anonymous Class: KiyoLiveApplication$messageNotifierCustomization$1 ===
    // Source file: SourceFile
    public final class KiyoLiveApplication$messageNotifierCustomization$1 implements com.netease.nimlib.sdk.msg.MessageNotifierCustomization {
        final com.kiyo.mobile.KiyoLiveApplication this$0;

        KiyoLiveApplication$messageNotifierCustomization$1(com.kiyo.mobile.KiyoLiveApplication p0) {
            this.this$0 = p0;
            super();
        }

        public String makeNotifyContent(String p0, com.netease.nimlib.sdk.msg.model.IMMessage p1) {
            if (p1 != 0) {
                MsgTypeEnum v0 = p1.getMsgType();
            } else {
            }
            if (0 == MsgTypeEnum.custom) {
                MsgAttachment v0 = p1.getAttachment();
                if ((v0 instanceof CustomAttachment) != 0) {
                }
                if (((CustomAttachment) v0) != 0) {
                    int p0 = ((CustomAttachment) v0).getFirst();
                    if (p0 == 6) {
                    }
                }
                if (1 != 0) {
                    String p0 = p1.getFromNick();
                    t.e(p0, "getFromNick(...)");
                    return p0;
                }
            }
            String p0 = this.this$0.getString(R.string.receive_a_msg);
            t.e(p0, "getString(...)");
            return p0;
        }

        public String makeRevokeMsgTip(String p0, com.netease.nimlib.sdk.msg.model.IMMessage p1) {
            return "";
        }

        public String makeTicker(String p0, com.netease.nimlib.sdk.msg.model.IMMessage p1) {
            if (p1 != 0) {
                MsgTypeEnum v0 = p1.getMsgType();
            } else {
            }
            if (0 == MsgTypeEnum.custom) {
                MsgAttachment v0 = p1.getAttachment();
                if ((v0 instanceof CustomAttachment) != 0) {
                }
                if (((CustomAttachment) v0) != 0) {
                    int p0 = ((CustomAttachment) v0).getFirst();
                    if (p0 == 6) {
                    }
                }
                if (1 != 0) {
                    String p0 = p1.getFromNick();
                    t.e(p0, "getFromNick(...)");
                    return p0;
                }
            }
            String p0 = this.this$0.getString(R.string.receive_a_msg);
            t.e(p0, "getString(...)");
            return p0;
        }

    }
}
