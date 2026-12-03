package com.kiyo.mobile.ui.web.activity;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.c;
import com.juxiao.androidx.international.utils.LanguageUtils;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.me.wallet.activity.BaseMvpBillingActivity;
import com.kiyo.mobile.ui.web.js.JSInterface;
import com.luck.picture.lib.entity.LocalMedia;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.bean.redpacket.WebViewInfo;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.pay.bean.ChargeItemInfo;
import com.tongdaxing.xchat_core.photo.IPhotoCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.keyboard.AndroidBug5497Workaround;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import f9.a;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.s;
import kotlin.jvm.internal.t;
import kotlin.text.k;
import kotlin.v;
import n9.a;
import v7.a;
import v7.b;
import v7.c;
import v7.d;
import v7.e;
import v7.f;
import v7.g;
import v7.h;
import v7.i;
import v7.j;

// Source file: SourceFile
// Generic Signature: <V::Lt7/d;P:Lcom/kiyo/mobile/ui/me/wallet/presenter/PayPresenter<TV;>;>Lcom/kiyo/mobile/ui/me/wallet/activity/BaseMvpBillingActivity<TV;TP;>;
public abstract class BaseWebViewActivity extends com.kiyo.mobile.ui.me.wallet.activity.BaseMvpBillingActivity {
    public static final com.kiyo.mobile.ui.web.activity.BaseWebViewActivity$a r;
    private static final java.util.List s;
    private String k;
    private final android.os.Handler l;
    private android.webkit.WebChromeClient m;
    private com.tongdaxing.xchat_core.bean.redpacket.WebViewInfo n;
    protected com.kiyo.mobile.ui.web.js.JSInterface o;
    private boolean p;
    private boolean q;

    static {
        BaseWebViewActivity$a v0 = new BaseWebViewActivity$a(0);
        BaseWebViewActivity.r = v0;
        String[] v0 = new String[]{"http", "https"};
        List v0 = s.m(v0);
        BaseWebViewActivity.s = v0;
    }

    public BaseWebViewActivity() {
        super();
        Looper v1 = Looper.getMainLooper();
        Handler v0 = new Handler(v1);
        this.l = v0;
    }

    private static final void B2(String p0) {
        return;
    }

    private final void M2(android.webkit.WebView p0, android.webkit.SslErrorHandler p1, android.net.http.SslError p2) {
        c$a p2 = new c$a(this);
        p2.setMessage(R.string.notification_error_ssl_cert_invalid);
        Context v0 = p0.getContext();
        Resources v0 = v0.getResources();
        String v0 = v0.getString(R.string.continue_to);
        d v1 = new d(p1);
        p2.setPositiveButton(v0, v1);
        Context p0 = p0.getContext();
        Resources p0 = p0.getResources();
        String p0 = p0.getString(R.string.cancel);
        e v0 = new e(p1);
        p2.setNegativeButton(p0, v0);
        c p0 = p2.create();
        t.e(p0, "create(...)");
        boolean p1 = this.checkActivityValid();
        if (p1 != 0) {
            p0.show();
        }
    }

    public static void Q1(com.kiyo.mobile.ui.web.activity.BaseWebViewActivity p0) {
        BaseWebViewActivity.v3(p0);
    }

    private static final void R2(android.webkit.SslErrorHandler p0, android.content.DialogInterface p1, int p2) {
        t.f(p0, "$handler");
        p0.proceed();
    }

    public static void U1(String p0) {
        BaseWebViewActivity.B2(p0);
    }

    public static void V1(com.kiyo.mobile.ui.web.activity.BaseWebViewActivity p0) {
        BaseWebViewActivity.f3(p0);
    }

    public static void W1(com.kiyo.mobile.ui.web.activity.BaseWebViewActivity p0) {
        BaseWebViewActivity.w2(p0);
    }

    public static void Y1(String p0) {
        BaseWebViewActivity.h3(p0);
    }

    private static final void Y2(android.webkit.SslErrorHandler p0, android.content.DialogInterface p1, int p2) {
        t.f(p0, "$handler");
        p0.cancel();
    }

    public static void a2(android.webkit.SslErrorHandler p0, android.content.DialogInterface p1, int p2) {
        BaseWebViewActivity.Y2(p0, p1, p2);
    }

    public static void d2(com.kiyo.mobile.ui.web.activity.BaseWebViewActivity p0) {
        BaseWebViewActivity.t3(p0);
    }

    public static void f2(com.kiyo.mobile.ui.web.activity.BaseWebViewActivity p0) {
        BaseWebViewActivity.q3(p0);
    }

    private static final void f3(com.kiyo.mobile.ui.web.activity.BaseWebViewActivity p0) {
        t.f(p0, "this$0");
        WebView p0 = p0.v2();
        c v0 = new c();
        p0.evaluateJavascript("onStart()", v0);
    }

    public static void h2(android.webkit.SslErrorHandler p0, android.content.DialogInterface p1, int p2) {
        BaseWebViewActivity.R2(p0, p1, p2);
    }

    private static final void h3(String p0) {
        return;
    }

    public static final void k2(com.kiyo.mobile.ui.web.activity.BaseWebViewActivity p0, android.webkit.WebView p1, android.webkit.SslErrorHandler p2, android.net.http.SslError p3) {
        p0.M2(p1, p2, p3);
    }

    public static final boolean l2(com.kiyo.mobile.ui.web.activity.BaseWebViewActivity p0, android.webkit.WebView p1, String p2) {
        boolean p0 = p0.o3(p1, p2);
        return p0;
    }

    private final boolean o3(android.webkit.WebView p0, String p1) {
        boolean v0 = TextUtils.isEmpty(p1);
        if (v0 == 0) {
            Uri v0 = Uri.parse(p1);
            if (v0 != 0) {
                String v3 = v0.getScheme();
                boolean v2 = t.a("intent", v3);
                if (v2 != 0) {
                    try {
                        String v2 = v0.toString();
                        Intent v2 = Intent.parseUri(v2, 1);
                        if (v2 != 0) {
                            PackageManager v4 = this.getPackageManager();
                            ResolveInfo v4 = v4.resolveActivity(v2, 65536);
                            if (v4 != 0) {
                                String p0 = v0.toString();
                                Intent p0 = Intent.parseUri(p0, 1);
                                this.startActivity(p0);
                                return 1;
                            }
                            String v2 = v2.getStringExtra("browser_fallback_url");
                            if (v2 != 0) {
                                int v4 = v2.length();
                                if (v4 == 0) {
                                } else {
                                } else {
                                }
                                if (1 == 0) {
                                boolean v4 = k.D(v2, "market://", 0, 2, 0);
                                if (v4 != 0) {
                                this.z3(this, v2, 0);
                                } else {
                                p0.loadUrl(v2);
                                }
                                }
                                return 1;
                                catch (Exception e) {
                                e.printStackTrace();
                                String v0 = v0.getScheme();
                                boolean p0 = s.E(((Iterable) BaseWebViewActivity.s), v0);
                                if (p0 == 0) {
                                this.C3(this, p1, 1);
                                return 1;
                                }
                                return 0;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static final void q3(com.kiyo.mobile.ui.web.activity.BaseWebViewActivity p0) {
        t.f(p0, "this$0");
        String v1 = p0.getString(R.string.take_pic_upload);
        h v2 = new h(p0);
        a v0 = new a(v1, v2);
        String v2 = p0.getString(R.string.local_album);
        i v3 = new i(p0);
        a v1 = new a(v2, v3);
        ArrayList v2 = new ArrayList();
        v2.add(v0);
        v2.add(v1);
        i v0 = p0.getDialogManager();
        String p0 = p0.getString(R.string.cancel);
        v0.q(v2, p0, 0);
    }

    private static final void t3(com.kiyo.mobile.ui.web.activity.BaseWebViewActivity p0) {
        t.f(p0, "this$0");
        IBaseCore v0 = CoreManager.getCore(IPhotoCore.class);
        if (((IPhotoCore) v0) != 0) {
            p0.p = 1;
            ((IPhotoCore) v0).pickFromGallery(p0, p0.TAG);
        }
    }

    private static final void v3(com.kiyo.mobile.ui.web.activity.BaseWebViewActivity p0) {
        t.f(p0, "this$0");
        IBaseCore v0 = CoreManager.getCore(IPhotoCore.class);
        if (((IPhotoCore) v0) != 0) {
            p0.p = 1;
            ((IPhotoCore) v0).pickFromCamera(p0, p0.TAG);
        }
    }

    private static final void w2(com.kiyo.mobile.ui.web.activity.BaseWebViewActivity p0) {
        t.f(p0, "this$0");
        WebView p0 = p0.v2();
        g v0 = new g();
        p0.evaluateJavascript("getStatus()", v0);
    }

    public void A3(String p0) {
        ChargeItemInfo v0 = new ChargeItemInfo();
        v0.setChargeProdId(p0);
        this.M1(v0);
        this.O1();
    }

    public void C3(android.content.Context p0, String p1, boolean p2) {
        if (p0 != 0) {
            boolean v0 = TextUtils.isEmpty(p1);
            if (v0 == 0) {
                try {
                    Uri p1 = Uri.parse(p1);
                    Intent v0 = new Intent("android.intent.action.VIEW", p1);
                    if (p2 != 0) {
                        v0.addFlags(268435456);
                    }
                    p0.startActivity(v0);
                }
                catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    protected final com.kiyo.mobile.ui.web.js.JSInterface D2() {
        if (this.o != 0) {
            return this.o;
        }
        t.x("jsInterface");
        return 0;
    }

    protected final android.os.Handler E2() {
        return this.l;
    }

    protected void I2(android.content.Intent p0) {
        t.f(p0, "intent");
        String p0 = p0.getStringExtra("url");
        this.k = p0;
    }

    public abstract com.juxiao.androidx.widget.AppToolBar J2();

    protected final com.tongdaxing.xchat_core.bean.redpacket.WebViewInfo L2() {
        return this.n;
    }

    public boolean a3(android.content.Context p0, android.content.Intent p1, String p2) {
        t.f(p0, "context");
        t.f(p1, "intent");
        t.f(p2, "packageName");
        PackageManager p0 = p0.getPackageManager();
        List p0 = p0.queryIntentActivities(p1, 65536);
        t.e(p0, "queryIntentActivities(...)");
        Iterator p0 = p0.iterator();
        boolean p1 = p0.hasNext();
        if (p1 != 0) {
            Object p1 = p0.next();
            boolean p1 = t.a(((ResolveInfo) p1).activityInfo.packageName, p2);
            if (p1 == 0) { /* -> :cond_22 */ }
            return 1;
        }
        return 0;
    }

    protected void b3(android.webkit.WebView p0, int p1) {
        t.f(p0, "view");
    }

    protected void c3(android.webkit.WebView p0, android.webkit.WebResourceRequest p1, android.webkit.WebResourceError p2) {
        t.f(p0, "view");
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/count/IChargeClient;")
    public void chargeAction(String p0) {
        try {
            a v0 = new a(this);
            this.l.post(v0);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void e3(android.webkit.WebView p0, String p1) {
        t.f(p0, "view");
    }

    protected void i3(com.kiyo.mobile.ui.web.js.JSInterface p0) {
        t.f(p0, "jsInterface");
    }

    public void initData() {
        WebView v0 = this.v2();
        WebSettings v1 = v0.getSettings();
        v1.setJavaScriptEnabled(1);
        WebSettings v1 = v0.getSettings();
        v1.setUseWideViewPort(1);
        WebSettings v1 = v0.getSettings();
        v1.setTextZoom(100);
        JSInterface v1 = new JSInterface(v0, this);
        this.k3(v1);
        JSInterface v1 = this.D2();
        this.i3(v1);
        JSInterface v1 = this.D2();
        v0.addJavascriptInterface(v1, "androidJsObj");
        BaseWebViewActivity$b v1 = new BaseWebViewActivity$b(this, v0);
        v0.setWebViewClient(v1);
        BaseWebViewActivity$c v1 = new BaseWebViewActivity$c(this);
        this.m = v1;
        v0.setWebChromeClient(v1);
        WebSettings v1 = v0.getSettings();
        WebSettings v0 = v0.getSettings();
        String v0 = v0.getUserAgentString();
        StringBuilder v2 = new StringBuilder();
        v2.append(v0);
        v2.append("yumengAppAndroid");
        String v0 = v2.toString();
        v1.setUserAgentString(v0);
    }

    public abstract void initiate();

    protected final void k3(com.kiyo.mobile.ui.web.js.JSInterface p0) {
        t.f(p0, "<set-?>");
        this.o = p0;
    }

    protected final void m3(com.tongdaxing.xchat_core.bean.redpacket.WebViewInfo p0) {
        this.n = p0;
    }

    public abstract android.view.View n2();

    protected void onCreate(android.os.Bundle p0) {
        LanguageUtils.a(this);
        this.onCreate(p0);
        View p0 = this.n2();
        this.setContentView(p0);
        AndroidBug5497Workaround.assistActivity(this);
        Intent p0 = this.getIntent();
        t.e(p0, "getIntent(...)");
        this.I2(p0);
        this.initiate();
        this.w3(this.k);
    }

    protected void onDestroy() {
        JSInterface v0 = this.D2();
        v0.closeWin();
        LanguageUtils.a(this);
        this.l.removeCallbacksAndMessages(0);
        this.onDestroy();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/photo/IPhotoCoreClient;")
    public final void onPhotoCancel(String p0) {
        t.f(p0, "requestTag");
        boolean p0 = t.a(p0, this.TAG);
        if (p0 != 0) {
            if (this.p != 0) {
                this.p = 0;
            }
        }
    }

    // Signature: (Ljava/lang/String;Ljava/util/ArrayList<Lcom/luck/picture/lib/entity/LocalMedia;>;)V
    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/photo/IPhotoCoreClient;")
    public final void onPhotoResult(String p0, java.util.ArrayList p1) {
        t.f(p0, "requestTag");
        boolean p0 = t.a(p0, this.TAG);
        if (p0 == 0) {
            if (this.p == 0) {
                return;
            }
        }
        this.p = 0;
        if (p1 != 0) {
            boolean v1 = p1.isEmpty();
            if (v1 != 0) {
            } else {
            } else {
            }
            if (1 == 0) {
                Object v1 = p1.get(0);
                if (v1 == 0) {
                } else {
                    Object p1 = p1.get(0);
                    if (((LocalMedia) p1) != 0) {
                        String v1 = ((LocalMedia) p1).getAvailablePath();
                        String v4 = ((LocalMedia) p1).getPath();
                        boolean v4 = v1.equals(v4);
                        if (v4 != 0) {
                            String v1 = ((LocalMedia) p1).getRealPath();
                            if (v1 != 0) {
                                int v1 = v1.length();
                                if (v1 == 0) {
                                }
                                if (1 != 0) {
                                String p0 = ((LocalMedia) p1).getPath();
                                } else {
                                String p0 = "getPath(...)".getRealPath();
                                }
                                t.e(p0, "getRealPath(...)");
                                t.c(p0);
                                i p0 = this.getDialogManager();
                                p0.y();
                                this.q = 1;
                                IBaseCore p0 = CoreManager.getCore(IFileCore.class);
                                File p1 = new File(p0);
                                t.e(this.TAG, "TAG");
                                ((IFileCore) p0).upload(p1, this.TAG);
                                if (0 == 0) {
                                String p0 = this.getString(R.string.picker_image_error);
                                this.toast(p0);
                                JSInterface p0 = this.D2();
                                p0.u("");
                                String p0 = this.getString(R.string.picker_image_error);
                                this.toast(p0);
                                JSInterface p0 = this.D2();
                                p0.u("");
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    protected void onStart() {
        this.onStart();
        try {
            b v1 = new b(this);
            this.l.post(v1);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/file/IFileCoreClient;")
    public void onUpload(String p0, String p1) {
        t.f(p0, "requestTag");
        boolean p0 = t.a(p0, this.TAG);
        if (p0 == 0) {
            if (this.q == 0) {
                return;
            }
        }
        this.q = 0;
        i p0 = this.getDialogManager();
        p0.e();
        JSInterface p0 = this.D2();
        p0.u(p1);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/file/IFileCoreClient;")
    public void onUploadFail(String p0) {
        t.f(p0, "requestTag");
        boolean p0 = t.a(p0, this.TAG);
        if (p0 == 0) {
            if (this.q == 0) {
                return;
            }
        }
        this.q = 0;
        i p0 = this.getDialogManager();
        p0.e();
        JSInterface p0 = this.D2();
        p0.u("");
        String p0 = this.getString(R.string.upload_failed);
        this.toast(p0);
    }

    public void p3() {
        f v0 = new f(this);
        this.runOnUiThread(v0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    public abstract android.webkit.WebView v2();

    public void w3(String p0) {
        this.initData();
        WebView v0 = this.v2();
        if (p0 == 0) {
        }
        v0.loadUrl("");
    }

    public void z3(android.content.Context p0, String p1, boolean p2) {
        t.f(p0, "context");
        try {
            Uri v2 = Uri.parse(p1);
            Intent v0 = new Intent("android.intent.action.VIEW", v2);
        }
        if (p2 == 0) {
            try {
                boolean p2 = this.a3(p0, v0, "com.android.vending");
                if (p2 != 0) {
                    v0.setPackage("com.android.vending");
                }
                v0.addFlags(268435456);
                p0.startActivity(v0);
            }
            catch (Exception e) {
                catch (Exception e) {
                    try {
                        this.C3(p0, p1, 1);
                    }
                    catch (Exception e) {
                    }
                }
            }
        }
    }

    // === Inner / Anonymous Class: BaseWebViewActivity$a ===
    // Source file: SourceFile
    public final class BaseWebViewActivity$a {
        private BaseWebViewActivity$a() {
            super();
        }

        public BaseWebViewActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }

    // === Inner / Anonymous Class: BaseWebViewActivity$b ===
    // Source file: SourceFile
    public final class BaseWebViewActivity$b extends android.webkit.WebViewClient {
        final com.kiyo.mobile.ui.web.activity.BaseWebViewActivity a;
        final android.webkit.WebView b;

        BaseWebViewActivity$b(com.kiyo.mobile.ui.web.activity.BaseWebViewActivity p0, android.webkit.WebView p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public static void a(com.kiyo.mobile.ui.web.activity.BaseWebViewActivity p0, String p1) {
            BaseWebViewActivity$b.b(p0, p1);
        }

        private static final void b(com.kiyo.mobile.ui.web.activity.BaseWebViewActivity p0, String p1) {
            t.f(p0, "this$0");
            t.f(p1, "value");
            boolean v0 = StringUtils.isNotEmpty(p1);
            if (v0 == 0) {
                boolean v0 = t.a(p1, "null");
                if (v0 == 0) {
                    String p1 = k.z(p1, "\\", "", 0, 4, 0);
                    int v0 = k.T(p1, "\"", 0, 0, 6, 0);
                    if (v0 == 0) {
                        int v0 = p1.length();
                        String p1 = p1.substring(1, v0);
                        t.e(p1, "this as java.lang.String…ing(startIndex, endIndex)");
                    }
                    int v0 = k.Z(p1, "\"", 0, 0, 6, 0);
                    int v3 = p1.length();
                    if (v0 == (v3 - 1)) {
                        int v0 = p1.length();
                        String p1 = p1.substring(0, (v0 - 1));
                        t.e(p1, "this as java.lang.String…ing(startIndex, endIndex)");
                    }
                    try {
                        Object p1 = JsonParser.parseJsonObject(p1, WebViewInfo.class);
                        p0.m3(((WebViewInfo) p1));
                    }
                    catch (JsonSyntaxException e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        public void onPageFinished(android.webkit.WebView p0, String p1) {
            t.f(p0, "view");
            t.f(p1, "url");
            try {
                j v1 = new j(this.a);
                this.b.evaluateJavascript("shareInfo()", v1);
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }

        public void onPageStarted(android.webkit.WebView p0, String p1, android.graphics.Bitmap p2) {
            t.f(p0, "view");
            t.f(p1, "url");
            this.onPageStarted(p0, p1, p2);
            AppToolBar p0 = this.a.J2();
            boolean p1 = k.I(p1, "hideNav", 0, 2, 0);
            if (p1 != 0) {
            }
            p0.setVisibility(8);
        }

        public void onReceivedError(android.webkit.WebView p0, android.webkit.WebResourceRequest p1, android.webkit.WebResourceError p2) {
            t.f(p0, "view");
            t.f(p1, "request");
            t.f(p2, "error");
            this.onReceivedError(p0, p1, p2);
            this.a.c3(p0, p1, p2);
        }

        public void onReceivedSslError(android.webkit.WebView p0, android.webkit.SslErrorHandler p1, android.net.http.SslError p2) {
            t.f(p0, "view");
            t.f(p1, "handler");
            t.f(p2, "error");
            BaseWebViewActivity.k2(this.a, p0, p1, p2);
        }

        public boolean onRenderProcessGone(android.webkit.WebView p0, android.webkit.RenderProcessGoneDetail p1) {
            t.f(p0, "view");
            if (Build$VERSION.SDK_INT >= 26) {
                WebView p1 = this.a.v2();
                if (p1 != 0) {
                    WebView p1 = this.a.v2();
                    boolean p0 = t.a(p1, p0);
                    if (p0 != 0) {
                        WebView p0 = this.a.v2();
                        t.c(p0);
                        ViewParent p0 = p0.getParent();
                        if (((ViewGroup) p0) != 0) {
                            WebView p1 = this.a.v2();
                            ((ViewGroup) p0).removeView(p1);
                        }
                        WebView p0 = this.a.v2();
                        if (p0 != 0) {
                            p0.destroy();
                        }
                        return 1;
                    }
                }
            }
            return 0;
        }

        public boolean shouldOverrideUrlLoading(android.webkit.WebView p0, android.webkit.WebResourceRequest p1) {
            t.f(p0, "view");
            t.f(p1, "request");
            Uri v0 = p1.getUrl();
            if (v0 != 0) {
                Uri v0 = p1.getUrl();
                String v0 = v0.toString();
            } else {
            }
            t.c("");
            boolean v0 = BaseWebViewActivity.l2(this.a, p0, "");
            if (v0 != 0) {
            } else {
                boolean p0 = this.shouldOverrideUrlLoading(1, p1);
            }
            return p0;
        }

        public boolean shouldOverrideUrlLoading(android.webkit.WebView p0, String p1) {
            t.f(p0, "view");
            t.f(p1, "url");
            boolean v0 = BaseWebViewActivity.l2(this.a, p0, p1);
            if (v0 != 0) {
            } else {
                boolean p0 = this.shouldOverrideUrlLoading(1, p1);
            }
            return p0;
        }

    }

    // === Inner / Anonymous Class: BaseWebViewActivity$c ===
    // Source file: SourceFile
    public final class BaseWebViewActivity$c extends android.webkit.WebChromeClient {
        final com.kiyo.mobile.ui.web.activity.BaseWebViewActivity a;

        BaseWebViewActivity$c(com.kiyo.mobile.ui.web.activity.BaseWebViewActivity p0) {
            this.a = p0;
            super();
        }

        public void onProgressChanged(android.webkit.WebView p0, int p1) {
            t.f(p0, "view");
            this.onProgressChanged(p0, p1);
            if (p1 == 100) {
                this.a.b3(p0, p1);
            }
        }

        public void onReceivedTitle(android.webkit.WebView p0, String p1) {
            t.f(p0, "view");
            t.f(p1, "title");
            this.a.e3(p0, p1);
        }

    }
}
