package com.hl.cocos.container;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.net.http.SslError;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.hl.cocos.bean.ModularInfo;
import kotlin.coroutines.e;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.text.q;

public final class CocosWebViewGameDialog extends AppCompatDialogFragment {
    public static final Companion i = new Companion(null);

    private String f٥٧٩٨a = "";

    private WebView f٥٧٩٩b;

    private String f٥٨٠٠c;
    private String d;

    private boolean f٥٨٠١e;
    private boolean f;

    private String f٥٨٠٢g;

    private boolean f٥٨٠٣h;

    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object a(ModularInfo modularInfo, d dVar, String str, e eVar) throws Throwable {
            CocosWebViewGameDialog$Companion$startGame$1 cocosWebViewGameDialog$Companion$startGame$1;
            if (eVar instanceof CocosWebViewGameDialog$Companion$startGame$1) {
                cocosWebViewGameDialog$Companion$startGame$1 = (CocosWebViewGameDialog$Companion$startGame$1) eVar;
                int i = cocosWebViewGameDialog$Companion$startGame$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    cocosWebViewGameDialog$Companion$startGame$1.label = i - Integer.MIN_VALUE;
                } else {
                    cocosWebViewGameDialog$Companion$startGame$1 = new CocosWebViewGameDialog$Companion$startGame$1(this, eVar);
                }
            } else {
                cocosWebViewGameDialog$Companion$startGame$1 = new CocosWebViewGameDialog$Companion$startGame$1(this, eVar);
            }
            Object obj = cocosWebViewGameDialog$Companion$startGame$1.result;
            kotlin.coroutines.intrinsics.a.f();
            int i6 = cocosWebViewGameDialog$Companion$startGame$1.label;
            if (i6 == 0) {
                kotlin.k.b(obj);
                modularInfo.getConf();
                throw null;
            }
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            CocosWebViewGameDialog cocosWebViewGameDialog = (CocosWebViewGameDialog) cocosWebViewGameDialog$Companion$startGame$1.L$0;
            kotlin.k.b(obj);
            return cocosWebViewGameDialog;
        }

        private Companion() {
        }
    }

    public static final class a extends WebViewClient {
        a() {
        }

        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
        }

        public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) throws NullPointerException {
            r.h(view, "view");
            r.h(handler, "handler");
            r.h(error, "error");
            CocosWebViewGameDialog.this.Q5(view, handler, error);
        }
    }

    private final d O5() {
        return null;
    }

    public final void Q5(WebView webView, final SslErrorHandler sslErrorHandler, SslError sslError) throws NullPointerException {
        if (this.f٥٨٠٣h) {
            sslErrorHandler.cancel();
            return;
        }
        try {
            this.f٥٨٠٣h = true;
            androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(webView.getContext());
            aVar.setMessage("warning error ssl cert invalid");
            aVar.setPositiveButton("ok", new DialogInterface.OnClickListener() { // from class: com.hl.cocos.container.b
                public final void onClick(DialogInterface dialogInterface, int i6) throws NullPointerException {
                    CocosWebViewGameDialog.R5(sslErrorHandler, dialogInterface, i6);
                }
            });
            aVar.setNegativeButton((CharSequence) webView.getContext().getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() { // from class: com.hl.cocos.container.c
                public final void onClick(DialogInterface dialogInterface, int i6) throws NullPointerException {
                    CocosWebViewGameDialog.S5(sslErrorHandler, dialogInterface, i6);
                }
            });
            androidx.appcompat.app.c cVarCreate = aVar.create();
            r.g(cVarCreate, "create(...)");
            cVarCreate.show();
        } catch (Exception unused) {
            sslErrorHandler.cancel();
        }
    }

    public static final void R5(SslErrorHandler handler, DialogInterface dialogInterface, int i6) throws NullPointerException {
        r.h(handler, "$handler");
        handler.proceed();
    }

    public static final void S5(SslErrorHandler handler, DialogInterface dialogInterface, int i6) throws NullPointerException {
        r.h(handler, "$handler");
        handler.cancel();
    }

    private final void T5(View view) throws NullPointerException {
        WebView webViewFindViewById = view.findViewById(v5.a.f٨٢٤٧a);
        this.f٥٧٩٩b = webViewFindViewById;
        r.e(webViewFindViewById);
        webViewFindViewById.setBackgroundColor(0);
        view.findViewById(v5.a.cl_bg_web).setOnClickListener(new View.OnClickListener() { // from class: com.hl.cocos.container.a
            public final void onClick(View view2) throws NullPointerException {
                CocosWebViewGameDialog.U5(this.f٥٨٠٥a, view2);
            }
        });
        String str = this.f٥٨٠٠c;
        WebView webView = this.f٥٧٩٩b;
        r.e(webView);
        a6(str, webView);
        WebView webView2 = this.f٥٧٩٩b;
        r.e(webView2);
        V5(webView2);
        WebView webView3 = this.f٥٧٩٩b;
        if (webView3 != null) {
            webView3.setWebChromeClient(new WebChromeClient());
        }
        WebView webView4 = this.f٥٧٩٩b;
        if (webView4 != null) {
            String str2 = this.d;
            if (str2 == null) {
                str2 = "";
            }
            webView4.loadUrl(str2);
        }
    }

    public static final void U5(CocosWebViewGameDialog this$0, View view) throws NullPointerException {
        r.h(this$0, "this$0");
        this$0.dismissAllowingStateLoss();
    }

    private final void V5(WebView webView) throws NullPointerException {
        WebSettings settings = webView.getSettings();
        r.g(settings, "getSettings(...)");
        settings.setJavaScriptEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setTextZoom(100);
        settings.setDomStorageEnabled(false);
        settings.setCacheMode(2);
        settings.setAllowFileAccess(true);
        try {
            settings.setUserAgentString(settings.getUserAgentString() + this.f٥٧٩٨a);
        } catch (Exception unused) {
        }
        webView.setBackgroundColor(0);
        settings.setAllowFileAccessFromFileURLs(this.f);
        settings.setAllowUniversalAccessFromFileURLs(this.f);
        O5();
        webView.setWebViewClient(new a());
    }

    private final void W5(Window window) {
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setGravity(Y5());
        b6(window);
    }

    private final int X5() {
        return v5.b.f٨٢٤٨a;
    }

    private final int Y5() {
        return 80;
    }

    private final void a6(String str, WebView webView) throws NullPointerException {
        webView.setBackgroundColor(0);
        Log.d("CocosWebViewGameDialog", "setRatio: ratio=" + str);
        if (str != null && !q.k0(str)) {
            ConstraintLayout.b layoutParams = webView.getLayoutParams();
            r.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.b bVar = layoutParams;
            bVar.I = str;
            webView.setLayoutParams(bVar);
            return;
        }
        ConstraintLayout.b layoutParams2 = webView.getLayoutParams();
        r.f(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar2 = layoutParams2;
        ((ViewGroup.MarginLayoutParams) bVar2).height = -1;
        ((ViewGroup.MarginLayoutParams) bVar2).width = -1;
        webView.setLayoutParams(bVar2);
    }

    private final void b6(Window window) {
        window.getAttributes().dimAmount = 0.0f;
        window.setLayout(-1, P5(requireContext()));
    }

    public final int P5(Context context) {
        if (context == null) {
            return 0;
        }
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    public final boolean Z5() {
        return true;
    }

    public void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws NullPointerException {
        View viewInflate;
        r.h(inflater, "inflater");
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null) {
            viewInflate = inflater.inflate(X5(), window.findViewById(R.id.content), false);
        } else {
            viewInflate = inflater.inflate(X5(), viewGroup, false);
        }
        if (window != null) {
            W5(window);
        }
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(Z5());
        }
        return viewInflate;
    }

    public void onDestroyView() {
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
        this.f٥٨٠٣h = true;
    }

    public void onDismiss(DialogInterface dialog) throws NullPointerException {
        r.h(dialog, "dialog");
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialog);
    }

    public void onViewCreated(View view, Bundle bundle) throws NullPointerException {
        r.h(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        T5(view);
    }
}