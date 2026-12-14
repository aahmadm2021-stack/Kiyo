package com.kiyo.mobile.ui.web.activity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.blankj.utilcode.util.ThreadUtils;
import com.google.gson.JsonSyntaxException;
import com.juxiao.androidx.international.utils.LanguageUtils;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.ui.me.wallet.activity.BaseMvpBillingActivity;
import com.kiyo.mobile.ui.me.wallet.presenter.PayPresenter;
import com.kiyo.mobile.ui.web.activity.BaseWebViewActivity;
import com.kiyo.mobile.ui.web.js.JSInterface;
import com.luck.picture.lib.entity.LocalMedia;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.team.helper.AnnouncementHelper;
import com.netease.nimlib.amazonaws.services.s3.internal.Constants;
import com.qiniu.android.collect.ReportItem;
import com.soundcloud.android.crop.Crop;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.net.DomainManager;
import com.tongdaxing.erban.libcommon.net.d;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.redpacket.WebViewInfo;
import com.tongdaxing.xchat_core.count.IChargeClient;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.pay.bean.ChargeItemInfo;
import com.tongdaxing.xchat_core.photo.IPhotoCore;
import com.tongdaxing.xchat_core.photo.IPhotoCoreClient;
import com.tongdaxing.xchat_framework.EnvCache;
import com.tongdaxing.xchat_framework.UriConfig;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import ic.l;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.u;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.text.q;
import yb.b;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Bomb / LuckyBox Trigger & Claim
 * Detected Roles: Bomb / LuckyBox / Red-Packet Mechanics
 * Self / Owner View Signals: wallet
 * Domain Role Signals: redpacket
 */

public abstract class BaseWebViewActivity<V extends yb.b, P extends PayPresenter<V>> extends BaseMvpBillingActivity<V, P> {
    public static final a w = new a(null);
    private static final List x = u.q(new String[]{"http", "https"});
    private String m;
    private WebChromeClient o;
    private WebViewInfo p;
    protected JSInterface q;
    private boolean r;
    private boolean s;
    private boolean t;
    private final Handler n = new Handler(Looper.getMainLooper());
    private String u = "";
    private String v = "";

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends WebViewClient {
        final /* synthetic */ WebView b;

        public static final class a implements d {
            final /* synthetic */ WeakReference a;
            final /* synthetic */ BaseWebViewActivity b;

            a(WeakReference weakReference, BaseWebViewActivity baseWebViewActivity) {
                this.a = weakReference;
                this.b = baseWebViewActivity;
            }

            public static final void b(WeakReference weakReference, boolean z, BaseWebViewActivity baseWebViewActivity) {
                Context context = (BaseWebViewActivity) weakReference.get();
                if (!z || context == null || context.isDestroyed() || r.c(baseWebViewActivity.R2(), UriConfig.JAVA_WEB_CDN_URL)) {
                    return;
                }
                context.I3(UriConfig.JAVA_WEB_CDN_URL + baseWebViewActivity.k3());
                CommonWebViewActivity.C.b(context, context.d3());
                context.finish();
            }

            public void refreshResult(final boolean z) {
                final WeakReference weakReference = this.a;
                final BaseWebViewActivity baseWebViewActivity = this.b;
                ThreadUtils.f(new Runnable() { // from class: ic.k
                    public final void run() {
                        BaseWebViewActivity.b.a.b(weakReference, z, baseWebViewActivity);
                    }
                });
            }
        }

        b(WebView webView) {
            this.b = webView;
        }

        public static final void b(BaseWebViewActivity baseWebViewActivity, String str) {
            r.h(str, "value");
            if (StringUtils.isNotEmpty(str) || !r.c(str, Constants.NULL_VERSION_ID)) {
                String strM = q.M(str, "\\", "", false, 4, (Object) null);
                if (q.i0(strM, "\"", 0, false, 6, (Object) null) == 0) {
                    strM = strM.substring(1, strM.length());
                    r.g(strM, "substring(...)");
                }
                String strSubstring = strM;
                if (q.o0(strSubstring, "\"", 0, false, 6, (Object) null) == strSubstring.length() - 1) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                    r.g(strSubstring, "substring(...)");
                }
                try {
                    baseWebViewActivity.J3((WebViewInfo) JsonParser.parseJsonObject(strSubstring, WebViewInfo.class));
                } catch (JsonSyntaxException e) {
                    e.printStackTrace();
                }
            }
        }

        public void onPageFinished(WebView webView, String str) {
            r.h(webView, "view");
            r.h(str, "url");
            try {
                WebView webView2 = this.b;
                final BaseWebViewActivity baseWebViewActivity = BaseWebViewActivity.this;
                webView2.evaluateJavascript("shareInfo()", new ValueCallback() { // from class: ic.j
                    public final void onReceiveValue(Object obj) {
                        BaseWebViewActivity.b.b(baseWebViewActivity, (String) obj);
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            r.h(webView, "view");
            r.h(str, "url");
            super.onPageStarted(webView, str, bitmap);
            BaseWebViewActivity.this.c3().setVisibility(q.W(str, "hideNav", false, 2, (Object) null) ? 8 : 0);
        }

        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            r.h(webView, "view");
            r.h(webResourceRequest, ReportItem.LogTypeRequest);
            r.h(webResourceError, Crop.Extra.ERROR);
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            Log.d("测试网页重复打开问题", "onReceivedError：" + webResourceError.getErrorCode() + ",request:" + webResourceRequest.getUrl());
            boolean zIsNetworkStrictlyAvailable = NetworkUtils.isNetworkStrictlyAvailable(BaseWebViewActivity.this);
            if (zIsNetworkStrictlyAvailable) {
                Log.d("测试网页重复打开问题", "onReceivedError：" + webResourceError.getErrorCode() + " 有网");
                if (l.a(webResourceError.getErrorCode(), webResourceRequest.isForMainFrame(), BaseWebViewActivity.this.s3(), zIsNetworkStrictlyAvailable)) {
                    DomainManager.c.a().j(3, new a(new WeakReference(BaseWebViewActivity.this), BaseWebViewActivity.this));
                }
            } else {
                Log.d("测试网页重复打开问题", "onReceivedError：" + webResourceError.getErrorCode() + " 没网");
            }
            BaseWebViewActivity.this.w3(webView, webResourceRequest, webResourceError);
        }

        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            r.h(webView, "view");
            r.h(sslErrorHandler, "handler");
            r.h(sslError, Crop.Extra.ERROR);
            BaseWebViewActivity.this.l3(webView, sslErrorHandler, sslError);
        }

        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            r.h(webView, "view");
            if (Build.VERSION.SDK_INT < 26 || BaseWebViewActivity.this.O2() == null || !r.c(BaseWebViewActivity.this.O2(), webView)) {
                return false;
            }
            WebView webViewO2 = BaseWebViewActivity.this.O2();
            r.e(webViewO2);
            ViewGroup parent = webViewO2.getParent();
            if (parent != null) {
                parent.removeView(BaseWebViewActivity.this.O2());
            }
            WebView webViewO3 = BaseWebViewActivity.this.O2();
            if (webViewO3 == null) {
                return true;
            }
            webViewO3.destroy();
            return true;
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            r.h(webView, "view");
            r.h(str, "url");
            if (BaseWebViewActivity.this.L3(webView, str)) {
                return true;
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }

        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            r.h(webView, "view");
            r.h(webResourceRequest, ReportItem.LogTypeRequest);
            String string = webResourceRequest.getUrl() != null ? webResourceRequest.getUrl().toString() : "";
            r.e(string);
            if (BaseWebViewActivity.this.L3(webView, string)) {
                return true;
            }
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }

    public static final class c extends WebChromeClient {
        c() {
        }

        public void onProgressChanged(WebView webView, int i) {
            r.h(webView, "view");
            super.onProgressChanged(webView, i);
            if (i == 100) {
                BaseWebViewActivity.this.u3(webView, i);
            }
        }

        public void onReceivedTitle(WebView webView, String str) {
            r.h(webView, "view");
            r.h(str, AnnouncementHelper.JSON_KEY_TITLE);
            BaseWebViewActivity.this.x3(webView, str);
        }
    }

    public final boolean L3(WebView webView, String str) {
        Uri uri;
        if (!TextUtils.isEmpty(str) && (uri = Uri.parse(str)) != null) {
            if (r.c("intent", uri.getScheme())) {
                try {
                    Intent uri2 = Intent.parseUri(uri.toString(), 1);
                    if (uri2 != null) {
                        if (getPackageManager().resolveActivity(uri2, 65536) != null) {
                            startActivity(Intent.parseUri(uri.toString(), 1));
                            return true;
                        }
                        String stringExtra = uri2.getStringExtra("browser_fallback_url");
                        if (stringExtra != null && stringExtra.length() != 0) {
                            if (q.Q(stringExtra, "market://", false, 2, (Object) null)) {
                                X3(this, stringExtra, false);
                            } else {
                                webView.loadUrl(stringExtra);
                            }
                            return true;
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (!u.Q(x, uri.getScheme())) {
                f4(this, str, true);
                return true;
            }
        }
        return false;
    }

    public static final void P2(BaseWebViewActivity baseWebViewActivity) {
        baseWebViewActivity.O2().evaluateJavascript("getStatus()", new ValueCallback() { // from class: ic.g
            public final void onReceiveValue(Object obj) {
                BaseWebViewActivity.Q2((String) obj);
            }
        });
    }

    public static final void P3(final int i, final int i2, final BaseWebViewActivity baseWebViewActivity, int i3) {
        final boolean z = i > 0 && i2 > 0;
        uf.a aVar = new uf.a(baseWebViewActivity.getString(R.string.take_pic_upload), new uf.a.a() { // from class: ic.h
            public final void onClick() {
                BaseWebViewActivity.R3(this.a, z, i, i2);
            }
        });
        uf.a aVar2 = new uf.a(baseWebViewActivity.getString(R.string.local_album), new uf.a.a() { // from class: ic.i
            public final void onClick() {
                BaseWebViewActivity.T3(this.a, z, i, i2);
            }
        });
        ArrayList arrayList = new ArrayList();
        if (i3 == 0) {
            arrayList.add(aVar);
            arrayList.add(aVar2);
        } else if (i3 == 1) {
            arrayList.add(aVar);
        } else if (i3 == 2) {
            arrayList.add(aVar2);
        }
        baseWebViewActivity.getDialogManager().s(arrayList, baseWebViewActivity.getString(R.string.cancel), false);
    }

    public static final void Q2(String str) {
    }

    public static final void R3(BaseWebViewActivity baseWebViewActivity, boolean z, int i, int i2) {
        IPhotoCore core = CoreManager.getCore(IPhotoCore.class);
        if (core != null) {
            baseWebViewActivity.r = true;
            if (z) {
                core.pickFromCameraWithCrop(baseWebViewActivity, i, i2, ((AbstractMvpActivity) baseWebViewActivity).TAG);
            } else {
                core.pickFromCamera(baseWebViewActivity, ((AbstractMvpActivity) baseWebViewActivity).TAG);
            }
        }
    }

    public static final void T3(BaseWebViewActivity baseWebViewActivity, boolean z, int i, int i2) {
        IPhotoCore core = CoreManager.getCore(IPhotoCore.class);
        if (core != null) {
            baseWebViewActivity.r = true;
            if (z) {
                core.pickFromGalleryWithCrop(baseWebViewActivity, i, i2, ((AbstractMvpActivity) baseWebViewActivity).TAG);
            } else {
                core.pickFromGallery(baseWebViewActivity, ((AbstractMvpActivity) baseWebViewActivity).TAG);
            }
        }
    }

    public final void l3(WebView webView, final SslErrorHandler sslErrorHandler, SslError sslError) {
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(this);
        aVar.setMessage(R.string.notification_error_ssl_cert_invalid);
        aVar.setPositiveButton(webView.getContext().getResources().getString(R.string.continue_to), new DialogInterface.OnClickListener() { // from class: ic.e
            public final void onClick(DialogInterface dialogInterface, int i) {
                BaseWebViewActivity.m3(sslErrorHandler, dialogInterface, i);
            }
        });
        aVar.setNegativeButton(webView.getContext().getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() { // from class: ic.f
            public final void onClick(DialogInterface dialogInterface, int i) {
                BaseWebViewActivity.o3(sslErrorHandler, dialogInterface, i);
            }
        });
        androidx.appcompat.app.c cVarCreate = aVar.create();
        r.g(cVarCreate, "create(...)");
        if (checkActivityValid()) {
            cVarCreate.show();
        }
    }

    public static final void m3(SslErrorHandler sslErrorHandler, DialogInterface dialogInterface, int i) {
        sslErrorHandler.proceed();
    }

    public static final void o3(SslErrorHandler sslErrorHandler, DialogInterface dialogInterface, int i) {
        sslErrorHandler.cancel();
    }

    public static final void y3(BaseWebViewActivity baseWebViewActivity) {
        baseWebViewActivity.O2().evaluateJavascript("onStart()", new ValueCallback() { // from class: ic.c
            public final void onReceiveValue(Object obj) {
                BaseWebViewActivity.z3((String) obj);
            }
        });
    }

    public static final void z3(String str) {
    }

    protected void C3(JSInterface jSInterface) {
        r.h(jSInterface, "jsInterface");
    }

    protected final void E3(JSInterface jSInterface) {
        r.h(jSInterface, "<set-?>");
        this.q = jSInterface;
    }

    protected final void I3(String str) {
        this.m = str;
    }

    protected final void J3(WebViewInfo webViewInfo) {
        this.p = webViewInfo;
    }

    public abstract View N2();

    public abstract WebView O2();

    public void O3(final int i, final int i2, final int i3) {
        runOnUiThread(new Runnable() { // from class: ic.d
            public final void run() {
                BaseWebViewActivity.P3(i2, i3, this, i);
            }
        });
    }

    protected final String R2() {
        return this.v;
    }

    protected final JSInterface V2() {
        JSInterface jSInterface = this.q;
        if (jSInterface != null) {
            return jSInterface;
        }
        r.z("jsInterface");
        return null;
    }

    public void V3() {
        IPhotoCore core = CoreManager.getCore(IPhotoCore.class);
        if (core != null) {
            core.pickVideoFromCamera(this, 15, ((AbstractMvpActivity) this).TAG);
        }
    }

    public void W3(String str) {
        initData();
        WebView webViewO2 = O2();
        if (str == null) {
            str = "";
        }
        webViewO2.loadUrl(str);
    }

    protected final Handler X2() {
        return this.n;
    }

    public void X3(Context context, String str, boolean z) {
        r.h(context, "context");
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            if (z || p3(context, intent, "com.android.vending")) {
                intent.setPackage("com.android.vending");
            }
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Exception unused) {
            try {
                f4(context, str, true);
            } catch (Exception unused2) {
            }
        }
    }

    protected void Y2(Intent intent) {
        r.h(intent, "intent");
        String stringExtra = intent.getStringExtra("url");
        this.m = stringExtra;
        String str = "";
        if (stringExtra != null) {
            String str2 = UriConfig.JAVA_WEB_CDN_URL;
            r.g(str2, "JAVA_WEB_CDN_URL");
            if (q.W(stringExtra, str2, false, 2, (Object) null)) {
                this.t = true;
                String str3 = this.m;
                if (str3 != null) {
                    String str4 = UriConfig.JAVA_WEB_CDN_URL;
                    r.g(str4, "JAVA_WEB_CDN_URL");
                    String strM = q.M(str3, str4, "", false, 4, (Object) null);
                    if (strM != null) {
                        str = strM;
                    }
                }
                this.u = str;
                String str5 = UriConfig.JAVA_WEB_CDN_URL;
                r.g(str5, "JAVA_WEB_CDN_URL");
                this.v = str5;
                return;
            }
        }
        Iterable<String> releaseResDomain = EnvCache.readReleaseResDomain();
        if (releaseResDomain != null) {
            if (releaseResDomain.isEmpty()) {
                releaseResDomain = null;
            }
            if (releaseResDomain != null) {
                for (String str6 : releaseResDomain) {
                    String str7 = this.m;
                    if (str7 != null) {
                        r.e(str6);
                        if (q.W(str7, str6, false, 2, (Object) null)) {
                            this.t = true;
                            String str8 = this.m;
                            if (str8 != null) {
                                r.e(str6);
                                String strM2 = q.M(str8, str6, "", false, 4, (Object) null);
                                if (strM2 != null) {
                                    str = strM2;
                                }
                            }
                            this.u = str;
                            this.m = UriConfig.JAVA_WEB_CDN_URL + str;
                            String str9 = UriConfig.JAVA_WEB_CDN_URL;
                            r.g(str9, "JAVA_WEB_CDN_URL");
                            this.v = str9;
                            return;
                        }
                    }
                }
            }
        }
    }

    public abstract AppToolBar c3();

    @CoreEvent(coreClientClass = IChargeClient.class)
    public void chargeAction(String str) {
        try {
            this.n.post(new Runnable() { // from class: ic.b
                public final void run() {
                    BaseWebViewActivity.P2(this.a);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected final String d3() {
        return this.m;
    }

    public void d4(String str) {
        ChargeItemInfo chargeItemInfo = new ChargeItemInfo();
        chargeItemInfo.setChargeProdId(str);
        e2(chargeItemInfo);
        k2();
    }

    public void f4(Context context, String str, boolean z) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            if (z) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected final WebViewInfo g3() {
        return this.p;
    }

    public void initData() {
        WebView webViewO2 = O2();
        webViewO2.getSettings().setJavaScriptEnabled(true);
        webViewO2.getSettings().setUseWideViewPort(true);
        webViewO2.getSettings().setTextZoom(100);
        E3(new JSInterface(webViewO2, this));
        C3(V2());
        webViewO2.addJavascriptInterface(V2(), "androidJsObj");
        webViewO2.setWebViewClient(new b(webViewO2));
        c cVar = new c();
        this.o = cVar;
        webViewO2.setWebChromeClient(cVar);
        webViewO2.getSettings().setUserAgentString(webViewO2.getSettings().getUserAgentString() + "yumengAppAndroid");
    }

    public abstract void initiate();

    protected final String k3() {
        return this.u;
    }

    @Override // com.kiyo.mobile.ui.me.wallet.activity.BaseMvpBillingActivity
    protected void onCreate(Bundle bundle) {
        LanguageUtils.a(this);
        super.onCreate(bundle);
        setContentView(N2());
        Intent intent = getIntent();
        r.g(intent, "getIntent(...)");
        Y2(intent);
        initiate();
        W3(this.m);
    }

    protected void onDestroy() {
        O2().destroy();
        V2().closeWin();
        LanguageUtils.a(this);
        this.n.removeCallbacksAndMessages((Object) null);
        super.onDestroy();
    }

    @CoreEvent(coreClientClass = IPhotoCoreClient.class)
    public final void onPhotoCancel(String str) {
        r.h(str, "requestTag");
        if (r.c(str, ((AbstractMvpActivity) this).TAG) && this.r) {
            this.r = false;
            V2().y();
        }
    }

    @CoreEvent(coreClientClass = IPhotoCoreClient.class)
    public final void onPhotoResult(String str, ArrayList<LocalMedia> arrayList) {
        r.h(str, "requestTag");
        if (r.c(str, ((AbstractMvpActivity) this).TAG) || this.r) {
            this.r = false;
            if (arrayList == null || arrayList.isEmpty() || arrayList.get(0) == null) {
                toast(getString(R.string.picker_image_error));
                V2().z("");
                return;
            }
            LocalMedia localMedia = (LocalMedia) arrayList.get(0);
            if (localMedia == null) {
                toast(getString(R.string.picker_image_error));
                V2().z("");
                return;
            }
            String availablePath = localMedia.getAvailablePath();
            if (availablePath.equals(localMedia.getPath())) {
                String realPath = localMedia.getRealPath();
                availablePath = (realPath == null || realPath.length() == 0) ? localMedia.getPath() : localMedia.getRealPath();
                r.e(availablePath);
            } else {
                r.e(availablePath);
            }
            getDialogManager().D();
            this.s = true;
            IFileCore core = CoreManager.getCore(IFileCore.class);
            File file = new File(availablePath);
            String str2 = ((AbstractMvpActivity) this).TAG;
            r.g(str2, "TAG");
            core.upload(file, (String) null, str2, 1);
        }
    }

    protected void onStart() {
        super.onStart();
        try {
            this.n.post(new Runnable() { // from class: ic.a
                public final void run() {
                    BaseWebViewActivity.y3(this.a);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @CoreEvent(coreClientClass = IFileCoreClient.class)
    public void onUpload(String str, String str2, int i) {
        r.h(str, "requestTag");
        if (r.c(str, ((AbstractMvpActivity) this).TAG) || this.s) {
            this.s = false;
            getDialogManager().f();
            if (i == 1) {
                V2().z(str2);
            } else {
                if (i != 2) {
                    return;
                }
                V2().B(str2);
            }
        }
    }

    @CoreEvent(coreClientClass = IFileCoreClient.class)
    public void onUploadFail(String str, int i) {
        r.h(str, "requestTag");
        if (r.c(str, ((AbstractMvpActivity) this).TAG) || this.s) {
            this.s = false;
            getDialogManager().f();
            if (i == 1) {
                V2().z("");
            } else if (i == 2) {
                V2().B("");
            }
            toast(getString(R.string.upload_failed));
        }
    }

    @CoreEvent(coreClientClass = IPhotoCoreClient.class)
    public final void onVideoCancel(String str) {
        r.h(str, "requestTag");
        if (r.c(str, ((AbstractMvpActivity) this).TAG) && this.r) {
            this.r = false;
            V2().A();
        }
    }

    @CoreEvent(coreClientClass = IPhotoCoreClient.class)
    public final void onVideoResult(String str, ArrayList<LocalMedia> arrayList) {
        r.h(str, "requestTag");
        if (r.c(str, ((AbstractMvpActivity) this).TAG) || this.r) {
            this.r = false;
            if (arrayList == null || arrayList.isEmpty() || arrayList.get(0) == null) {
                toast(getString(R.string.picker_video_error));
                V2().B("");
                return;
            }
            LocalMedia localMedia = (LocalMedia) arrayList.get(0);
            if (localMedia == null) {
                toast(getString(R.string.picker_video_error));
                V2().B("");
                return;
            }
            Log.d("测试上传video", "onVideoResult -> duration:" + localMedia.getDuration());
            long duration = localMedia.getDuration();
            if (duration < 10000) {
                toast(R.string.picker_video_min_tip);
                V2().B("");
                return;
            }
            if (duration >= 16000) {
                toast(R.string.picker_video_max_tip);
                V2().B("");
                return;
            }
            String availablePath = localMedia.getAvailablePath();
            if (availablePath.equals(localMedia.getPath())) {
                String realPath = localMedia.getRealPath();
                availablePath = (realPath == null || realPath.length() == 0) ? localMedia.getPath() : localMedia.getRealPath();
                r.e(availablePath);
            } else {
                r.e(availablePath);
            }
            getDialogManager().D();
            this.s = true;
            String str2 = "videoRoomAuthVideo/" + CoreManager.getCore(IAuthCore.class).getCurrentUid() + "-" + System.currentTimeMillis();
            IFileCore core = CoreManager.getCore(IFileCore.class);
            File file = new File(availablePath);
            String str3 = ((AbstractMvpActivity) this).TAG;
            r.g(str3, "TAG");
            core.upload(file, str2, str3, 2);
        }
    }

    public boolean p3(Context context, Intent intent, String str) {
        r.h(context, "context");
        r.h(intent, "intent");
        r.h(str, "packageName");
        List listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
        r.g(listQueryIntentActivities, "queryIntentActivities(...)");
        Iterator it = listQueryIntentActivities.iterator();
        while (it.hasNext()) {
            if (r.c(((ResolveInfo) it.next()).activityInfo.packageName, str)) {
                return true;
            }
        }
        return false;
    }

    protected final boolean s3() {
        return this.t;
    }

    @Override // com.kiyo.mobile.ui.me.wallet.activity.BaseMvpBillingActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    protected void u3(WebView webView, int i) {
        r.h(webView, "view");
    }

    protected void w3(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        r.h(webView, "view");
    }

    protected void x3(WebView webView, String str) {
        r.h(webView, "view");
    }
}