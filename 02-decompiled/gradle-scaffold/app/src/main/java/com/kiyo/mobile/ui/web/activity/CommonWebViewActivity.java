package com.kiyo.mobile.ui.web.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ProgressBar;
import androidx.core.content.a;
import androidx.databinding.ViewDataBinding;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.web.js.JSInterface;
import com.kiyo.mobile.ui.widget.dialog.j;
import com.kiyo.mobile.ui.widget.dialog.k;
import com.tongdaxing.erban.databinding.ActivityCommonWebViewBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.bean.redpacket.WebViewInfo;
import com.tongdaxing.xchat_core.share.IShareCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import e9.b;
import f9.a;
import kotlin.jvm.internal.t;
import v7.k;
import v7.l;
import v7.m;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/web/activity/BaseWebViewActivity<Lt7/b;Lcom/kiyo/mobile/ui/me/wallet/presenter/ChargePresenter;>;Lcom/kiyo/mobile/ui/widget/dialog/l;
@b("Lcom/kiyo/mobile/ui/me/wallet/presenter/ChargePresenter;")
public final class CommonWebViewActivity extends com.kiyo.mobile.ui.web.activity.BaseWebViewActivity implements com.kiyo.mobile.ui.widget.dialog.l {
    public static final com.kiyo.mobile.ui.web.activity.CommonWebViewActivity$a x;
    private int t;
    private int u;
    private com.tongdaxing.erban.databinding.ActivityCommonWebViewBinding v;
    private final Runnable w;

    static {
        CommonWebViewActivity$a v0 = new CommonWebViewActivity$a(0);
        CommonWebViewActivity.x = v0;
    }

    public CommonWebViewActivity() {
        super();
        CommonWebViewActivity$b v0 = new CommonWebViewActivity$b(this);
        this.w = v0;
    }

    public static void F3(String p0) {
        CommonWebViewActivity.L3(p0);
    }

    public static void G3(com.kiyo.mobile.ui.web.activity.CommonWebViewActivity p0, android.view.View p1) {
        CommonWebViewActivity.N3(p0, p1);
    }

    public static void H3(com.kiyo.mobile.ui.web.activity.CommonWebViewActivity p0, android.view.View p1) {
        CommonWebViewActivity.M3(p0, p1);
    }

    public static final int I3(com.kiyo.mobile.ui.web.activity.CommonWebViewActivity p0) {
        return p0.u;
    }

    public static final com.tongdaxing.erban.databinding.ActivityCommonWebViewBinding J3(com.kiyo.mobile.ui.web.activity.CommonWebViewActivity p0) {
        return p0.v;
    }

    public static final void K3(com.kiyo.mobile.ui.web.activity.CommonWebViewActivity p0, int p1) {
        p0.u = p1;
    }

    private static final void L3(String p0) {
        return;
    }

    private static final void M3(com.kiyo.mobile.ui.web.activity.CommonWebViewActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.v == 0) {
            t.x("_binding");
        }
        boolean p1 = 0.webview.canGoBack();
        if (p1 != 0) {
            if (p0.v == 0) {
                t.x("_binding");
            } else {
            }
            p0.v.webview.goBack();
        } else {
            p0.v.webview.finish();
        }
    }

    private static final void N3(com.kiyo.mobile.ui.web.activity.CommonWebViewActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        j p1 = new j(p0, 0, 2, 0);
        p1.i(p0);
        p1.show();
    }

    public static final void start(android.content.Context p0, String p1) {
        CommonWebViewActivity.x.b(p0, p1);
    }

    public void C2() {
        k.a(this);
    }

    protected void I2(android.content.Intent p0) {
        t.f(p0, "intent");
        this.I2(p0);
        int p0 = p0.getIntExtra("position", 0);
        this.t = (p0 + 1);
    }

    public void J() {
        k.b(this);
    }

    public com.juxiao.androidx.widget.AppToolBar J2() {
        if (this.v == 0) {
            t.x("_binding");
        }
        t.e(0.toolbar, "toolbar");
        return 0.toolbar;
    }

    protected void b3(android.webkit.WebView p0, int p1) {
        t.f(p0, "view");
        if (this.v == 0) {
            t.x("_binding");
        }
        0.progressBar.setProgress(100);
        if (this.v == 0) {
            t.x("_binding");
        } else {
        }
        c.i(this.v.progressBar);
    }

    protected void e3(android.webkit.WebView p0, String p1) {
        t.f(p0, "view");
        if (this.v == 0) {
            t.x("_binding");
        }
        0.toolbar.setTitle(p1);
    }

    public void i2() {
        k.c(this);
    }

    protected void i3(com.kiyo.mobile.ui.web.js.JSInterface p0) {
        t.f(p0, "jsInterface");
        p0.w(this.t);
    }

    public void initData() {
        Handler v0 = this.E2();
        v0.post(this.w);
        this.initData();
    }

    public void initiate() {
        if (this.v == 0) {
            t.x("_binding");
        }
        WebSettings v3 = 0.webview.getSettings();
        v3.setDomStorageEnabled(1);
        WebSettings v0 = 0.webview.getSettings();
        v0.setAllowFileAccess(1);
        Intent v0 = this.getIntent();
        int v0 = v0.getIntExtra("titleType", 0);
        if (v0 == 1) {
            if (this.v == 0) {
                t.x("_binding");
            }
            0.toolbar.setBackgroundColor(-8435720);
            0.toolbar.setLeftImgRes(R.drawable.arrow_left_white);
            int v4 = a.getColor(this, R.color.white);
            0.toolbar.setTitleColor(v4);
            0.toolbar.setRightBtnImage(R.drawable.ic_share_white);
            0.toolbar.setLineBackgroundColor(-8435720);
        }
        if (this.v == 0) {
            t.x("_binding");
        }
        k v3 = new k(this);
        0.toolbar.setOnBackBtnListener(v3);
        if (this.v == 0) {
            t.x("_binding");
        } else {
        }
        l v1 = new l(this);
        this.v.toolbar.setOnRightBtnClickListener(v1);
    }

    public android.view.View n2() {
        LayoutInflater v0 = this.getLayoutInflater();
        ActivityCommonWebViewBinding v0 = ActivityCommonWebViewBinding.inflate(v0);
        t.c(v0);
        this.v = v0;
        View v0 = v0.getRoot();
        t.e(v0, "getRoot(...)");
        return v0;
    }

    public void n3(com.tongdaxing.xchat_core.share.PlatformName p0) {
        t.f(p0, "platform");
        WebViewInfo v0 = this.L2();
        if (v0 == 0) {
            return;
        }
        IBaseCore v0 = CoreManager.getCore(IShareCore.class);
        WebViewInfo v1 = this.L2();
        ((IShareCore) v0).shareH5(this, v1, p0);
    }

    public boolean onKeyDown(int p0, android.view.KeyEvent p1) {
        if (p0 == 4) {
            if (this.v == 0) {
                t.x("_binding");
            }
            boolean v0 = 0.webview.canGoBack();
            if (v0 != 0) {
                if (this.v == 0) {
                    t.x("_binding");
                } else {
                }
                this.v.webview.goBack();
            } else {
                boolean p0 = this.onKeyDown(this.v.webview, p1);
                return p0;
            }
        }
        return 1;
    }

    protected void onResume() {
        this.onResume();
        JSInterface v0 = this.D2();
        v0.v();
    }

    public void q1(String p0) {
        t.f(p0, "result");
        if (this.v == 0) {
            t.x("_binding");
        }
        StringBuilder v1 = new StringBuilder();
        v1.append("openChargePageResult(");
        v1.append(p0);
        v1.append(")");
        String p0 = v1.toString();
        m v1 = new m();
        0.webview.evaluateJavascript(p0, v1);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    protected String t1() {
        return "inapp";
    }

    public android.webkit.WebView v2() {
        if (this.v == 0) {
            t.x("_binding");
        }
        t.e(0.webview, "webview");
        return 0.webview;
    }

    // === Inner / Anonymous Class: CommonWebViewActivity$a ===
    // Source file: SourceFile
    public final class CommonWebViewActivity$a {
        private CommonWebViewActivity$a() {
            super();
        }

        public CommonWebViewActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0, int p1, String p2) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, CommonWebViewActivity.class);
            v0.putExtra("url", p2);
            v0.putExtra("titleType", p1);
            p0.startActivity(v0);
        }

        public final void b(android.content.Context p0, String p1) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, CommonWebViewActivity.class);
            v0.putExtra("url", p1);
            p0.startActivity(v0);
        }

    }

    // === Inner / Anonymous Class: CommonWebViewActivity$b ===
    // Source file: SourceFile
    public final class CommonWebViewActivity$b implements Runnable {
        final com.kiyo.mobile.ui.web.activity.CommonWebViewActivity a;

        CommonWebViewActivity$b(com.kiyo.mobile.ui.web.activity.CommonWebViewActivity p0) {
            this.a = p0;
            super();
        }

        public void run() {
            int v0 = CommonWebViewActivity.I3(this.a);
            if (v0 < 96) {
                int v1 = CommonWebViewActivity.I3(this.a);
                CommonWebViewActivity.K3(this.a, (v1 + 3));
                ActivityCommonWebViewBinding v0 = CommonWebViewActivity.J3(this.a);
                if (v0 == 0) {
                    t.x("_binding");
                }
                int v1 = CommonWebViewActivity.I3(this.a);
                0.progressBar.setProgress(v1);
                Handler v0 = this.a.E2();
                v0.postDelayed(this, 10, v2);
            }
        }

    }
}
