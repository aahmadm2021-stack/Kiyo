package com.kiyo.mobile.ui.web.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.net.http.SslError;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.c;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.juxiao.androidx.international.utils.LanguageUtils;
import com.juxiao.library_utils.DisplayUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseStatusDialogFragment;
import com.kiyo.mobile.ui.web.js.b;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import w7.a;
import w7.b;

// Source file: SourceFile
public class WebViewStatusDialog extends com.kiyo.mobile.base.fragment.BaseStatusDialogFragment {
    private android.webkit.WebView b;
    private String c;
    private boolean d;

    public WebViewStatusDialog() {
        super();
    }

    public static void Y3(android.webkit.SslErrorHandler p0, android.content.DialogInterface p1, int p2) {
        WebViewStatusDialog.f4(p0, p1, p2);
    }

    public static void Z3(android.webkit.SslErrorHandler p0, android.content.DialogInterface p1, int p2) {
        WebViewStatusDialog.e4(p0, p1, p2);
    }

    static boolean a4(com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog p0) {
        return p0.d;
    }

    static android.webkit.WebView b4(com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog p0) {
        return p0.b;
    }

    static void c4(com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog p0, android.webkit.WebView p1, android.webkit.SslErrorHandler p2, android.net.http.SslError p3) {
        p0.d4(p1, p2, p3);
    }

    private void d4(android.webkit.WebView p0, android.webkit.SslErrorHandler p1, android.net.http.SslError p2) {
        String p2 = p2.toString();
        LogUtil.d("WebViewStatusDialog", p2);
        c$a p2 = new c$a(this.a);
        p2.setMessage(R.string.notification_error_ssl_cert_invalid);
        Context v0 = p0.getContext();
        Resources v0 = v0.getResources();
        String v0 = v0.getString(R.string.continue_to);
        a v1 = new a(p1);
        p2.setPositiveButton(v0, v1);
        Context p0 = p0.getContext();
        Resources p0 = p0.getResources();
        String p0 = p0.getString(R.string.cancel);
        b v0 = new b(p1);
        p2.setNegativeButton(p0, v0);
        c p0 = p2.create();
        boolean p1 = this.checkActivityValid();
        if (p1 != 0) {
            p0.show();
        }
    }

    private static void e4(android.webkit.SslErrorHandler p0, android.content.DialogInterface p1, int p2) {
        p0.proceed();
    }

    private static void f4(android.webkit.SslErrorHandler p0, android.content.DialogInterface p1, int p2) {
        p0.cancel();
    }

    public static com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog g4(String p0) {
        WebViewStatusDialog p0 = WebViewStatusDialog.h4(p0, 0);
        return p0;
    }

    public static com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog h4(String p0, boolean p1) {
        Bundle v0 = new Bundle();
        v0.putString("webUrl", p0);
        v0.putBoolean("showLoading", p1);
        WebViewStatusDialog p0 = new WebViewStatusDialog();
        p0.setArguments(v0);
        return p0;
    }

    protected void P3(android.os.Bundle p0) {
        String v0 = p0.getString("webUrl", "");
        this.c = v0;
        boolean p0 = p0.getBoolean("showLoading", 0);
        this.d = p0;
    }

    protected void Q3(android.view.View p0, android.os.Bundle p1) {
        LanguageUtils.a(this.a);
        View p0 = p0.findViewById(R.id.webview);
        this.b = ((WebView) p0);
        ((WebView) p0).setBackgroundColor(0);
    }

    protected int S3() {
        return R.layout.layout_webview_bottom_sheet;
    }

    protected int T3() {
        return 80;
    }

    protected void U3() {
        boolean v0 = StringUtils.isEmpty(this.c);
        if (v0 != 0) {
            return;
        }
        this.b.loadUrl(this.c);
        WebSettings v0 = this.b.getSettings();
        v0.setJavaScriptEnabled(1);
        WebSettings v0 = this.b.getSettings();
        v0.setUseWideViewPort(1);
        WebSettings v0 = this.b.getSettings();
        v0.setTextZoom(100);
        b v0 = new b(this);
        this.b.addJavascriptInterface(v0, "androidJsObj");
        WebViewStatusDialog$a v1 = new WebViewStatusDialog$a(this);
        this.b.setWebViewClient(v1);
        WebChromeClient v1 = new WebChromeClient();
        this.b.setWebChromeClient(v1);
        WebSettings v0 = this.b.getSettings();
        StringBuilder v1 = new StringBuilder();
        WebSettings v2 = this.b.getSettings();
        String v2 = v2.getUserAgentString();
        v1.append(v2);
        v1.append("yumengAppAndroid");
        String v1 = v1.toString();
        v0.setUserAgentString(v1);
    }

    protected boolean V3() {
        return 1;
    }

    protected void X3(android.view.Window p0) {
        WindowManager$LayoutParams v0 = p0.getAttributes();
        v0.dimAmount = 0;
        int v0 = DisplayUtils.getScreenHeight(this.a);
        p0.setLayout(-1, v0);
    }

    public void onDestroyView() {
        this.onDestroyView();
        LanguageUtils.a(this.a);
    }

    // === Inner / Anonymous Class: WebViewStatusDialog$a ===
    // Source file: SourceFile
    class WebViewStatusDialog$a extends android.webkit.WebViewClient {
        final com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog a;

        WebViewStatusDialog$a(com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog p0) {
            this.a = p0;
            super();
        }

        public void onPageFinished(android.webkit.WebView p0, String p1) {
            this.onPageFinished(p0, p1);
            boolean p0 = WebViewStatusDialog.a4(this.a);
            if (p0 != 0) {
                this.a.hideStatus();
            }
        }

        public void onPageStarted(android.webkit.WebView p0, String p1, android.graphics.Bitmap p2) {
            this.onPageStarted(p0, p1, p2);
            boolean p0 = WebViewStatusDialog.a4(this.a);
            if (p0 != 0) {
                this.a.showLoading();
            }
        }

        public void onReceivedSslError(android.webkit.WebView p0, android.webkit.SslErrorHandler p1, android.net.http.SslError p2) {
            WebViewStatusDialog.c4(this.a, p0, p1, p2);
        }

        public boolean onRenderProcessGone(android.webkit.WebView p0, android.webkit.RenderProcessGoneDetail p1) {
            if (Build$VERSION.SDK_INT >= 26) {
                WebView p1 = WebViewStatusDialog.b4(this.a);
                if (p1 != 0) {
                    WebView p1 = WebViewStatusDialog.b4(this.a);
                    boolean p0 = p1.equals(p0);
                    if (p0 != 0) {
                        WebView p0 = WebViewStatusDialog.b4(this.a);
                        ViewParent p0 = p0.getParent();
                        if (((ViewGroup) p0) != 0) {
                            WebView p1 = WebViewStatusDialog.b4(this.a);
                            ((ViewGroup) p0).removeView(p1);
                        }
                        WebView p0 = WebViewStatusDialog.b4(this.a);
                        p0.destroy();
                        return 1;
                    }
                }
            }
            return 0;
        }

    }
}
