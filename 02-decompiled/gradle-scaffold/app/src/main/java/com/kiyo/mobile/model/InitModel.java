package com.kiyo.mobile.model;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.blankj.utilcode.util.d0;
import com.bumptech.glide.request.c;
import com.juxiao.library_utils.SystemUtil;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.utils.CrashUncaughtHandler;
import com.kiyo.mobile.utils.DeviceInfoManager;
import com.kiyo.mobile.utils.a;
import com.kiyo.mobile.utils.g;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.CrashReport;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.ApiCallback;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.net.rxnet.client.RxNetHelper;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.api.OtherService;
import com.tongdaxing.xchat_core.bean.VideoRoomTagInfo;
import com.tongdaxing.xchat_core.bean.initial.ClientConfigure;
import com.tongdaxing.xchat_core.bean.initial.FaceComponent;
import com.tongdaxing.xchat_core.bean.initial.InitCoreClient;
import com.tongdaxing.xchat_core.bean.initial.InitInfo;
import com.tongdaxing.xchat_core.bean.initial.SplashComponent;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_core.manager.sticker.StickerFileManager;
import com.tongdaxing.xchat_core.manager.svg.SVGAParserManager;
import com.tongdaxing.xchat_core.model.BaseMvpModel;
import com.tongdaxing.xchat_core.ninepatch.NinePatchBitmapLoader;
import com.tongdaxing.xchat_core.room.face.IFaceCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import com.tongdaxing.xchat_framework.util.avd.SimulatorCheckUtil;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import fb.a;
import h9.h;
import io.reactivex.disposables.b;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Future;
import m9.a;
import r4.a;
import retrofit2.b;
import wa.r;
import wa.s;
import wa.t;
import z4.b;

// Source file: SourceFile
public class InitModel extends com.tongdaxing.xchat_core.model.BaseMvpModel {
    private static com.kiyo.mobile.model.InitModel e;
    private boolean a;
    private int b;
    private android.content.BroadcastReceiver c;
    private int d;

    private InitModel() {
        super();
        this.d = 0;
        IntentFilter v0 = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        InitModel$a v1 = new InitModel$a(this);
        this.c = v1;
        Application v1 = d0.a();
        v1.registerReceiver(this.c, v0);
    }

    public static void a(Boolean p0) {
        InitModel.v(p0);
    }

    public static void b(Throwable p0) {
        InitModel.w(p0);
    }

    public static void c(String p0, wa.t p1) {
        InitModel.u(p0, p1);
    }

    static android.content.BroadcastReceiver d(com.kiyo.mobile.model.InitModel p0) {
        return p0.c;
    }

    static boolean e(com.kiyo.mobile.model.InitModel p0) {
        return p0.a;
    }

    static int f(com.kiyo.mobile.model.InitModel p0) {
        return p0.d;
    }

    static void g(com.kiyo.mobile.model.InitModel p0, int p1) {
        p0.b = p1;
    }

    static void h(com.kiyo.mobile.model.InitModel p0, android.content.BroadcastReceiver p1) {
        p0.c = p1;
    }

    static void i(com.kiyo.mobile.model.InitModel p0, boolean p1) {
        p0.a = p1;
    }

    static void j(com.kiyo.mobile.model.InitModel p0, String p1) {
        p0.m(p1);
    }

    static void k(com.kiyo.mobile.model.InitModel p0) {
        p0.p();
    }

    static void l(com.kiyo.mobile.model.InitModel p0, java.util.List p1) {
        p0.x(p1);
    }

    private void m(String p0) {
        boolean v0 = TextUtils.isEmpty(p0);
        if (v0 != 0) {
            return;
        }
        String v0 = DemoCache.readSplashPicture();
        boolean v0 = p0.equals(v0);
        if (v0 != 0) {
            File v0 = new File(p0);
            boolean v0 = v0.exists();
            if (v0 != 0) {
                return;
            }
        }
        a v0 = new a(p0);
        s p0 = s.b(v0);
        r v0 = a.b();
        s p0 = p0.i(v0);
        r v0 = a.b();
        s p0 = p0.e(v0);
        b v0 = new b();
        c v1 = new c();
        p0.g(v0, v1);
    }

    public static com.kiyo.mobile.model.InitModel n() {
        if (InitModel.e == 0) {
            synchronized (InitModel.class) {
                try {
                    if (InitModel.e == 0) {
                        InitModel v1 = new InitModel();
                        InitModel.e = v1;
                    }
                }
                catch (Throwable e) {
                }
            }
            throw e;
        }
        return InitModel.e;
    }

    private void p() {
        RxNetHelper v0 = RxNetHelper.get();
        Object v0 = v0.create(OtherService.class);
        Map v1 = this.getDefaultParams();
        b v0 = ((OtherService) v0).getCountryList(v1);
        InitModel$c v1 = new InitModel$c(this);
        v0.i(v1);
    }

    private static void u(String p0, wa.t p1) {
        c p0 = h.c(p0);
        try {
            Object p0 = p0.get();
            if (((File) p0) != 0) {
                String p0 = ((File) p0).getAbsolutePath();
                DemoCache.saveSplashPicture(p0);
            }
            p1.onSuccess(Boolean.TRUE);
        }
        catch (Exception e) {
            DemoCache.saveSplashPicture("");
            p1.onError(e);
        }
    }

    private static void v(Boolean p0) {
        LogUtil.d("downloadSplashPicture", p0);
    }

    private static void w(Throwable p0) {
        String p0 = p0.getMessage();
        LogUtil.d("downloadSplashPicture", p0);
    }

    private void x(java.util.List p0) {
        List v0 = DemoCache.getHomeRoomTagList();
        StringBuilder v1 = new StringBuilder();
        v1.append("parseRoomTagContentChanged -- homeRoomTagList size : ");
        int v3 = v0.size();
        v1.append(v3);
        String v1 = v1.toString();
        LogUtil.d("InitModel", v1);
        boolean v1 = a.a(v0);
        if (v1 != 0) {
            boolean v1 = a.b(p0);
            if (v1 != 0) {
                StringBuilder v1 = new StringBuilder();
                v1.append("parseRoomTagContentChanged -- homeRoomTagList size : ");
                int v0 = v0.size();
                v1.append(v0);
                v1.append(" ; response size : ");
                int v0 = p0.size();
                v1.append(v0);
                String v0 = v1.toString();
                LogUtil.d("InitModel", v0);
                DemoCache.putHomeRoomTagList(p0);
                CoreManager.notifyClients(InitCoreClient.class, "onInitHomeTabsResult", new Object[][0]);
                return;
            }
        }
        boolean v1 = a.b(new Object[][0]);
        if (v1 != 0) {
            LogUtil.d("InitModel", "parseRoomTagContentChanged -- response is not null.");
            boolean v1 = a.a(v0);
            if (v1 != 0) {
                LogUtil.d("InitModel", "parseRoomTagContentChanged -- homeRoomTagList is null or empty.");
                DemoCache.putHomeRoomTagList(new Object[][0]);
                CoreManager.notifyClients(InitCoreClient.class, "onInitHomeTabsResult", new Object[][0]);
            } else {
                int v1 = new Object[][0].size();
                int v2 = "parseRoomTagContentChanged -- homeRoomTagList is null or empty.".size();
                if (v1 == v2) {
                    LogUtil.d("InitModel", "parseRoomTagContentChanged -- response.size == homeRoomTagList.size.");
                    int v2 = new Object[][0].size();
                    if (0 < v2) {
                        Object v2 = new Object[][0].get(0);
                        String v2 = ((VideoRoomTagInfo) v2).getOnlyStr();
                        Object v7 = "parseRoomTagContentChanged -- homeRoomTagList is null or empty.".get(0);
                        String v7 = ((VideoRoomTagInfo) v7).getOnlyStr();
                        boolean v2 = Objects.equals(v2, v7);
                        if (v2 == 0) {
                            LogUtil.d("InitModel", "parseRoomTagContentChanged -- changed tab index.");
                            DemoCache.putHomeRoomTagList(new Object[][0]);
                            CoreManager.notifyClients(InitCoreClient.class, "onInitHomeTabsResult", new Object[][0]);
                        } else {
                            // loop back -> :goto_8a
                        }
                    }
                    LogUtil.d("InitModel", "parseRoomTagContentChanged -- response equal local cache.");
                } else {
                    LogUtil.d("InitModel", "parseRoomTagContentChanged -- response not equal local cache.");
                    DemoCache.putHomeRoomTagList("parseRoomTagContentChanged -- response equal local cache.");
                    CoreManager.notifyClients(InitCoreClient.class, "onInitHomeTabsResult", new Object[][0]);
                    LogUtil.d("InitModel", "parseRoomTagContentChanged -- response is null or empty, load local cache.");
                    boolean p0 = a.b("parseRoomTagContentChanged -- response not equal local cache.");
                    if (p0 != 0) {
                        LogUtil.d("InitModel", "parseRoomTagContentChanged -- local cache is valid.");
                        return;
                    }
                    LogUtil.d("InitModel", "parseRoomTagContentChanged -- request error, do not put local cache.");
                    CoreManager.notifyClients(InitCoreClient.class, "onInitHomeTabsResult", new Object[][0]);
                }
            }
        }
    }

    public com.tongdaxing.xchat_core.bean.initial.SplashComponent o() {
        long v0 = System.currentTimeMillis();
        Long v2 = DemoCache.readInitInfoSavingTime();
        long v2 = v2.longValue();
        if (Double.compare((v0 - v2), 86400000) > 0) {
            return 0;
        }
        InitInfo v0 = DemoCache.readInitInfo();
        if (v0 == 0) {
            return 0;
        }
        SplashComponent v2 = v0.getSplashVo(this.d);
        if (v2 == 0) {
            return 0;
        }
        List v2 = v0.getSplashVoListList();
        int v4 = v2.size();
        if (0 < v4) {
            // loop back -> :goto_2b
        }
        SplashComponent v0 = v0.getSplashVo(this.d);
        String v2 = v0.getVggUrl();
        boolean v2 = StringUtils.isEmpty(v2);
        if (v2 != 0) {
            String v2 = DemoCache.readSplashPicture();
            boolean v3 = TextUtils.isEmpty(v2);
            if (v3 != 0) {
                return 0;
            }
            File v3 = new File(v2);
            boolean v3 = v3.exists();
            if (v3 == 0) {
                this.m(v2);
                return 0;
            }
        }
        return v0;
    }

    public void q() {
        if (this.b == 1) {
            return;
        }
        String v0 = UriProvider.getHomeRoomTagList();
        ArrayMap v1 = CommonParamUtil.getDefaultParam();
        InitModel$5 v2 = new InitModel$5(this);
        this.getRequest(v0, v1, v2);
    }

    public int r() {
        return this.b;
    }

    public void s() {
        Application v0 = d0.a();
        RtcEngineManager v1 = RtcEngineManager.get();
        v1.initRtcEngine();
        DeviceInfoManager v1 = DeviceInfoManager.I();
        v1.J();
        NinePatchBitmapLoader v1 = NinePatchBitmapLoader.getInstance();
        v1.init(v0);
        CrashUncaughtHandler v1 = CrashUncaughtHandler.b();
        v1.c();
        SimulatorCheckUtil.checkSimulatorEnv(v0);
        CrashReport$UserStrategy v1 = new CrashReport$UserStrategy(v0);
        v1.setAppChannel("google_play");
        String v2 = SystemUtil.getProcessName(v0);
        boolean v3 = "null_name".equals(v2);
        if (v3 == 0) {
            String v3 = v0.getPackageName();
            boolean v2 = v2.equals(v3);
            if (v2 != 0) {
            } else {
            } else {
            }
            v1.setUploadProcess(1);
            InitModel$b v2 = new InitModel$b(this);
            v1.setCrashHandleCallback(v2);
            CrashReport.initCrashReport(v0, "12adb514c5", 0, v1);
            String v1 = SimulatorCheckUtil.getCurrSimulatorEnv();
            boolean v1 = StringUtils.isNotEmpty(v1);
            if (v1 != 0) {
                String v2 = SimulatorCheckUtil.getSimulatorEnvCrashReportValue();
                CrashReport.putUserData(v0, "runtime_environment", v2);
            }
            g.j(v0);
            this.t();
            SVGAParserManager.init(v0);
            a.c(1);
            a v0 = a.a();
            a.b(v0);
        }
    }

    public void t() {
        if (this.a != 0) {
            return;
        }
        this.a = 1;
        String v0 = UriProvider.getInit();
        ArrayMap v1 = CommonParamUtil.getDefaultParam();
        InitModel$3 v2 = new InitModel$3(this);
        this.getRequest(v0, v1, v2);
        String v0 = UriProvider.getConfigUrl();
        Map v1 = this.getDefaultParams();
        InitModel$4 v2 = new InitModel$4(this);
        this.getRequest(v0, v1, v2);
        this.q();
    }

    public void y() {
        this.b = 0;
    }

    public void z() {
        int v0 = DemoCache.getSplashImageCount();
        this.d = v0;
    }

    // === Inner / Anonymous Class: InitModel$3 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/initial/InitInfo;>;
    class InitModel$3 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.model.InitModel a;

        InitModel$3(com.kiyo.mobile.model.InitModel p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.initial.InitInfo p1) {
            InitModel.i(this.a, 0);
            BroadcastReceiver p0 = InitModel.d(this.a);
            if (p0 != 0) {
                Application p0 = d0.a();
                BroadcastReceiver v0 = InitModel.d(this.a);
                p0.unregisterReceiver(v0);
                InitModel.h(this.a, 0);
            }
            if (p1 == 0) {
                return;
            }
            DemoCache.saveInitInfo(p1);
            long v0 = System.currentTimeMillis();
            DemoCache.saveInitInfoSavingTime(v0, v1);
            int p0 = InitModel.f(this.a);
            SplashComponent p0 = p1.getSplashVo(p0);
            if (p0 != 0) {
                String v0 = p0.getVggUrl();
                boolean v0 = StringUtils.isEmpty(v0);
                if (v0 != 0) {
                    String p0 = p0.getPict();
                    InitModel.j(this.a, p0);
                }
            }
            FaceComponent p0 = p1.getFaceJson();
            if (p0 != 0) {
                IBaseCore p0 = CoreManager.getCore(IFaceCore.class);
                FaceComponent p1 = p1.getFaceJson();
                String p1 = p1.getJson();
                ((IFaceCore) p0).onReceiveOnlineFaceJson(p1);
            }
        }

        public void onFailure(int p0, String p1) {
            InitModel.i(this.a, 0);
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((InitInfo) p1));
        }

    }

    // === Inner / Anonymous Class: InitModel$4 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/initial/ClientConfigure;>;
    class InitModel$4 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.model.InitModel a;

        InitModel$4(com.kiyo.mobile.model.InitModel p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.initial.ClientConfigure p1) {
            if (p1 == 0) {
                return;
            }
            DemoCache.saveClientConfigure(p1);
            boolean p0 = p1.getNewDeviceStatus();
            String p0 = String.valueOf(p0);
            b.e("newDeviceStatus", p0);
            Integer p0 = DemoCache.readCountryVersionInfo();
            int p0 = p0.intValue();
            int v0 = p1.getCountryVersion();
            if (p0 == v0) {
                boolean p0 = DemoCache.isReLoadCountryInfo();
                if (p0 != 0) {
                    int p0 = p1.getCountryVersion();
                    DemoCache.saveCountryVersionInfo(p0);
                    InitModel.k(this.a);
                }
                int p0 = DemoCache.readRoomStickerVersion();
                int v0 = p1.getRoomBeautyVersion();
                if (p0 != v0) {
                    int p0 = p1.getRoomBeautyVersion();
                    DemoCache.saveRoomStickerVersion(p0);
                    StickerFileManager.doRequestStickers();
                }
            }
        }

        public void onFailure(int p0, String p1) {
            LogUtil.i(p1);
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((ClientConfigure) p1));
        }

    }

    // === Inner / Anonymous Class: InitModel$5 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/VideoRoomTagInfo;>;>;
    class InitModel$5 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.model.InitModel a;

        InitModel$5(com.kiyo.mobile.model.InitModel p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            InitModel.g(this.a, 2);
            InitModel.l(this.a, 0);
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        public void onSuccess(String p0, java.util.List p1) {
            InitModel.g(this.a, 1);
            InitModel.l(this.a, p1);
        }

    }

    // === Inner / Anonymous Class: InitModel$a ===
    // Source file: SourceFile
    class InitModel$a extends android.content.BroadcastReceiver {
        final com.kiyo.mobile.model.InitModel a;

        InitModel$a(com.kiyo.mobile.model.InitModel p0) {
            this.a = p0;
            super();
        }

        public void onReceive(android.content.Context p0, android.content.Intent p1) {
            boolean p0 = NetworkUtils.isNetworkAvailable(p0);
            boolean p1 = InitModel.e(this.a);
            if (p1 == 0) {
                if (p0 != 0) {
                    this.a.t();
                }
            }
        }

    }

    // === Inner / Anonymous Class: InitModel$b ===
    // Source file: SourceFile
    class InitModel$b extends com.tencent.bugly.crashreport.CrashReport$CrashHandleCallback {
        final com.kiyo.mobile.model.InitModel a;

        InitModel$b(com.kiyo.mobile.model.InitModel p0) {
            this.a = p0;
            super();
        }

        public java.util.Map onCrashHandleStart(int p0, String p1, String p2, String p3) {
            if (2 == p0) {
                LogUtil.i("InitModel", "native crash occur");
            } else {
                LogUtil.i("InitModel", "crash occur");
            }
            new Object[][2][0] = p2;
            new Object[][2][1] = p3;
            String p0 = String.format("%s \n %s", new Object[][2]);
            LogUtil.e("InitModel", p0);
            LogUtil.flushToDisk();
            return 0;
        }

        public byte[] onCrashHandleStart2GetExtraDatas(int p0, String p1, String p2, String p3) {
            return 0;
        }

    }

    // === Inner / Anonymous Class: InitModel$c ===
    // Source file: SourceFile
    class InitModel$c extends com.tongdaxing.erban.libcommon.net.rxnet.callback.ApiCallback {
        final com.kiyo.mobile.model.InitModel a;

        InitModel$c(com.kiyo.mobile.model.InitModel p0) {
            this.a = p0;
            super();
        }

        public void onFailure(com.tongdaxing.erban.libcommon.net.ApiException p0) {
            this.a.saveUserDefaultCountry();
        }

        public void onSuccess(Object p0) {
            this.onSuccess(((List) p0));
        }

        public void onSuccess(java.util.List p0) {
            boolean v0 = a.b(p0);
            if (v0 != 0) {
                DemoCache.saveCountryInfo(p0);
                this.a.saveUserDefaultCountry();
            }
        }

    }
}
