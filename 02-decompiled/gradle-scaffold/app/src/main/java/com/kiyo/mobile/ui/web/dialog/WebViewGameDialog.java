package com.kiyo.mobile.ui.web.dialog;

import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.c;
import com.blankj.utilcode.util.ThreadUtils;
import com.juxiao.androidx.international.utils.LanguageUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.base.fragment.BaseStatusDialogFragment;
import com.kiyo.mobile.room.avroom.dialog.game.RoomGameExitDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.net.DomainManager;
import com.tongdaxing.erban.libcommon.net.d;
import com.tongdaxing.xchat_framework.EnvCache;
import com.tongdaxing.xchat_framework.UriConfig;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import java.util.List;

public class WebViewGameDialog extends BaseStatusDialogFragment {
    private View c;
    private View d;
    public WebView e;
    public String f;
    private String g;
    private long h;
    private float i;
    private String j;
    protected boolean k = false;
    protected String l = "";

    class a extends WebViewClient {

        class C٠٠٢١a implements d {

            class RunnableC٠٠٢٢a implements Runnable {
                final /* synthetic */ boolean a;

                RunnableC٠٠٢٢a(boolean z) {
                    this.a = z;
                }

                public void run() {
                    if (this.a) {
                        WebViewGameDialog.this.f = UriConfig.JAVA_WEB_CDN_URL + WebViewGameDialog.this.l;
                        WebViewGameDialog webViewGameDialog = WebViewGameDialog.this;
                        webViewGameDialog.e.loadUrl(webViewGameDialog.f);
                    }
                }
            }

            C٠٠٢١a() {
            }

            public void refreshResult(boolean z) {
                ThreadUtils.f(new RunnableC٠٠٢٢a(z));
            }
        }

        a() {
        }

        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            WebViewGameDialog.this.hideStatus();
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            WebViewGameDialog.this.showLoading();
        }

        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceError.getErrorCode() == -2 && WebViewGameDialog.this.k) {
                DomainManager.c.a().j(3, new C٠٠٢١a());
            }
        }

        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            WebViewGameDialog.this.P5(webView, sslErrorHandler, sslError);
        }

        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            WebView webView2;
            if (Build.VERSION.SDK_INT < 26 || (webView2 = WebViewGameDialog.this.e) == null || !webView2.equals(webView)) {
                return false;
            }
            ViewGroup parent = WebViewGameDialog.this.e.getParent();
            if (parent != null) {
                parent.removeView(WebViewGameDialog.this.e);
            }
            WebViewGameDialog.this.e.destroy();
            return true;
        }
    }

    class b implements View.OnClickListener {

        class a implements com.kiyo.mobile.room.avroom.dialog.game.a {
            a() {
            }

            @Override // com.kiyo.mobile.room.avroom.dialog.game.a
            public void a() {
                WebViewGameDialog.this.dismiss();
            }
        }

        b() {
        }

        public void onClick(View view) {
            if (UIUtils.checkActivityValid(WebViewGameDialog.this.getActivity())) {
                RoomGameExitDialog roomGameExitDialogS5 = RoomGameExitDialog.S5();
                roomGameExitDialogS5.R5(new a());
                roomGameExitDialogS5.show(WebViewGameDialog.this.getChildFragmentManager(), "RoomGameExitDialog");
            }
        }
    }

    public void P5(WebView webView, final SslErrorHandler sslErrorHandler, SslError sslError) {
        LogUtil.d("WebViewStatusDialog", sslError.toString());
        c.a aVar = new c.a(this.a);
        aVar.setMessage(R.string.notification_error_ssl_cert_invalid);
        aVar.setPositiveButton(webView.getContext().getResources().getString(R.string.continue_to), new DialogInterface.OnClickListener() { // from class: jc.a
            public final void onClick(DialogInterface dialogInterface, int i) {
                sslErrorHandler.proceed();
            }
        });
        aVar.setNegativeButton(webView.getContext().getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() { // from class: jc.b
            public final void onClick(DialogInterface dialogInterface, int i) {
                sslErrorHandler.cancel();
            }
        });
        c cVarCreate = aVar.create();
        if (checkActivityValid()) {
            cVarCreate.show();
        }
    }

    public static WebViewGameDialog Q5(String str, long j, float f, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putString("webUrl", str);
        bundle.putLong("roomId", j);
        bundle.putFloat("dimAmount", f);
        bundle.putString("ratio", str2);
        bundle.putString("gameConfig", str3);
        WebViewGameDialog webViewGameDialog = new WebViewGameDialog();
        webViewGameDialog.setArguments(bundle);
        return webViewGameDialog;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseStatusDialogFragment
    protected void D5(Bundle bundle) {
        String string = bundle.getString("webUrl", "");
        this.f = string;
        if (string.contains(UriConfig.JAVA_WEB_CDN_URL)) {
            this.k = true;
            this.l = this.f.replace(UriConfig.JAVA_WEB_CDN_URL, "");
        } else {
            List releaseResDomain = EnvCache.readReleaseResDomain();
            if (!releaseResDomain.isEmpty()) {
                for (int i = 0; i < releaseResDomain.size(); i++) {
                    String str = (String) releaseResDomain.get(i);
                    if (this.f.contains(str)) {
                        this.k = true;
                        this.l = this.f.replace(str, "");
                        this.f = UriConfig.JAVA_WEB_CDN_URL + this.l;
                        break;
                    }
                }
            }
        }
        this.g = bundle.getString("ratio", "");
        this.h = bundle.getLong("roomId", -1L);
        this.i = bundle.getFloat("dimAmount", 0.0f);
        this.j = bundle.getString("gameConfig", "");
    }

    @Override // com.kiyo.mobile.base.fragment.BaseStatusDialogFragment
    protected void E5(View view, Bundle bundle) {
        LanguageUtils.a(this.a);
        this.e = view.findViewById(R.id.webview);
        this.c = view.findViewById(R.id.v_back);
        View viewFindViewById = view.findViewById(R.id.blank_game);
        this.d = viewFindViewById;
        viewFindViewById.setVisibility(0);
        this.e.setBackgroundColor(0);
        if (!this.g.isEmpty()) {
            this.e.getLayoutParams().I = this.g;
            this.e.requestLayout();
        }
        setCancelable(false);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseStatusDialogFragment
    protected int G5() {
        return R.layout.layout_webview_bottom_sheet;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseStatusDialogFragment
    protected int H5() {
        return 80;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseStatusDialogFragment
    protected void I5() {
        if (StringUtils.isEmpty(this.f)) {
            return;
        }
        this.e.loadUrl(this.f);
        this.e.getSettings().setJavaScriptEnabled(true);
        this.e.getSettings().setDomStorageEnabled(true);
        this.e.getSettings().setUseWideViewPort(true);
        this.e.getSettings().setTextZoom(100);
        if (this.f.startsWith("/") || this.f.startsWith("file:")) {
            this.e.getSettings().setAllowFileAccess(true);
            this.e.getSettings().setAllowContentAccess(true);
            this.e.getSettings().setAllowFileAccessFromFileURLs(true);
            this.e.getSettings().setAllowUniversalAccessFromFileURLs(true);
        }
        com.kiyo.mobile.ui.web.js.b bVar = new com.kiyo.mobile.ui.web.js.b(this.e, this);
        this.e.addJavascriptInterface(bVar, "androidJsObj");
        bVar.c(this.h);
        bVar.b(this.j);
        this.e.setWebViewClient(new a());
        this.e.setWebChromeClient(new WebChromeClient());
        this.e.getSettings().setUserAgentString(this.e.getSettings().getUserAgentString() + "yumengAppAndroid");
        this.c.setOnClickListener(new b());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseStatusDialogFragment
    protected boolean J5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseStatusDialogFragment
    protected void L5(Window window) {
        window.getAttributes().dimAmount = this.i;
        window.setLayout(-1, -1);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseStatusDialogFragment
    public void onDestroyView() {
        super.onDestroyView();
        LanguageUtils.a(this.a);
    }
}