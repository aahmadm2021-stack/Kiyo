package com.kiyo.mobile.room.avroom.widget.game;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.c;
import androidx.core.content.a;
import com.juxiao.androidx.international.utils.LanguageUtils;
import com.kiyo.mobile.R;
import com.kiyo.mobile.ui.wallet.activity.WalletActivity;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import java.io.File;
import kotlin.jvm.internal.t;
import kotlin.v;
import w4.a;

// Source file: SourceFile
public final class WebGameView extends android.webkit.WebView {
    private boolean a;

    public WebGameView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public WebGameView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        int p1 = a.getColor(p0, R.color.transparent);
        this.setBackgroundColor(p1);
        LanguageUtils.a(p0);
        this.a = 0;
    }

    public WebGameView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    private final String a(com.tongdaxing.xchat_core.bean.room.RoomInfo p0, String p1) {
        int v0 = p0.getGameType();
        if (v0 > 0) {
            int v0 = p0.getGameType();
            if (v0 > 6) {
            } else {
                int v0 = p0.getGameType();
                switch (v0) {
                    case 1: /* branch -> @0x54 */ break;
                    case 2: /* branch -> @0x46 */ break;
                    case 3: /* branch -> @0x38 */ break;
                    case 4: /* branch -> @0x2a */ break;
                    case 5: /* branch -> @0x22 */ break;
                    case 6: /* branch -> @0x1a */ break;
                }
                t.e(BaseUrl.SEAT, "SEAT");
                t.e(BaseUrl.LUCK_FRUIT, "LUCK_FRUIT");
                long v3 = "LUCK_FRUIT".getRoomId();
                String v1 = BaseUrl.buildLudoGameUrl(BaseUrl.BEJEWELED_HALF, p1, v3, v4);
                t.e(v1, "buildLudoGameUrl(...)");
                long v3 = "LUCK_FRUIT".getRoomId();
                String v1 = BaseUrl.buildLudoGameUrl(BaseUrl.AIRCRAFT_HALF, p1, v3, v4);
                t.e(v1, "buildLudoGameUrl(...)");
                long v3 = "LUCK_FRUIT".getRoomId();
                String v1 = BaseUrl.buildLudoGameUrl(BaseUrl.SLOT_HALF, p1, v3, v4);
                t.e(v1, "buildLudoGameUrl(...)");
                long v3 = "LUCK_FRUIT".getRoomId();
                String v1 = BaseUrl.buildLudoGameUrl(BaseUrl.FISH_HALF, p1, v3, v4);
                t.e(v1, "buildLudoGameUrl(...)");
            }
        }
        return v1;
    }

    private final String b(int p0) {
        if (p0 != 5) {
            if (p0 != 6) {
            } else {
            }
            return "androidJsObj";
        }
    }

    private final void c(String p0) {
        WebSettings v0 = this.getSettings();
        if (v0 != 0) {
            v0.setJavaScriptEnabled(1);
            v0.setUseWideViewPort(1);
            v0.setCacheMode(-1);
            v0.setDomStorageEnabled(1);
            v0.setDatabaseEnabled(1);
            Context v1 = this.getContext();
            Context v1 = v1.getApplicationContext();
            File v1 = v1.getFilesDir();
            String v1 = v1.getAbsolutePath();
            v0.setDatabasePath(v1);
            v0.setTextZoom(100);
            String v1 = v0.getUserAgentString();
            StringBuilder v2 = new StringBuilder();
            v2.append(v1);
            v2.append("yumengAppAndroid");
            String v1 = v2.toString();
            v0.setUserAgentString(v1);
        }
        WebGameView$a v0 = new WebGameView$a(this, this);
        this.addJavascriptInterface(v0, p0);
        WebChromeClient p0 = new WebChromeClient();
        this.setWebChromeClient(p0);
        WebGameView$b p0 = new WebGameView$b(this);
        this.setWebViewClient(p0);
    }

    public final void d(com.tongdaxing.xchat_core.bean.room.RoomInfo p0, String p1) {
        t.f(p0, "roomInfo");
        t.f(p1, "currentUid");
        if (this.a == 0) {
            int v0 = p0.getGameType();
            String v0 = this.b(v0);
            this.c(v0);
        }
        String p0 = this.a(p0, p1);
        boolean p1 = StringUtils.isEmpty(p0);
        if (p1 != 0) {
            return;
        }
        this.loadUrl(p0);
    }

    protected void onDetachedFromWindow() {
        try {
            Context v0 = this.getContext();
            t.e(v0, "getContext(...)");
            LanguageUtils.a(v0);
            this.a = 0;
            this.destroy();
        }
        catch (Exception e) {
            e.printStackTrace();
            this.onDetachedFromWindow();
        }
    }

    // === Inner / Anonymous Class: WebGameView$a ===
    // Source file: SourceFile
    public final class WebGameView$a {
        private final com.kiyo.mobile.room.avroom.widget.game.WebGameView a;
        final com.kiyo.mobile.room.avroom.widget.game.WebGameView b;

        public WebGameView$a(com.kiyo.mobile.room.avroom.widget.game.WebGameView p0, com.kiyo.mobile.room.avroom.widget.game.WebGameView p1) {
            this.b = p0;
            super();
            this.a = p1;
        }

        @JavascriptInterface
        public final String canClose() {
            return "1";
        }

        @JavascriptInterface
        public final String canPlayMusic() {
            return "1";
        }

        @JavascriptInterface
        public final void closeLudoGamePage() {
            return;
        }

        @JavascriptInterface
        public final String getLanguage() {
            String v0 = a.a.a();
            return v0;
        }

        @JavascriptInterface
        public final String getTicket() {
            IBaseCore v0 = CoreManager.getCore(IAuthCore.class);
            String v0 = ((IAuthCore) v0).getTicket();
            t.e(v0, "getTicket(...)");
            return v0;
        }

        @JavascriptInterface
        public final String getUid() {
            IBaseCore v0 = CoreManager.getCore(IAuthCore.class);
            long v0 = ((IAuthCore) v0).getCurrentUid();
            String v0 = String.valueOf(v0, v1);
            return v0;
        }

        @JavascriptInterface
        public final kotlin.v openChargePage() {
            if (this.a != 0) {
                Context v0 = this.a.getContext();
                t.e(v0, "getContext(...)");
                WalletActivity.n.a(v0);
            } else {
            }
            return 0;
        }

        @JavascriptInterface
        public final kotlin.v openPaymentPage() {
            if (this.a != 0) {
                Context v0 = this.a.getContext();
                t.e(v0, "getContext(...)");
                WalletActivity.n.a(v0);
            } else {
            }
            return 0;
        }

    }

    // === Inner / Anonymous Class: WebGameView$b ===
    // Source file: SourceFile
    public final class WebGameView$b extends android.webkit.WebViewClient {
        final com.kiyo.mobile.room.avroom.widget.game.WebGameView a;

        WebGameView$b(com.kiyo.mobile.room.avroom.widget.game.WebGameView p0) {
            this.a = p0;
            super();
        }

        public static void a(android.webkit.SslErrorHandler p0, android.content.DialogInterface p1, int p2) {
            WebGameView$b.d(p0, p1, p2);
        }

        public static void b(android.webkit.SslErrorHandler p0, android.content.DialogInterface p1, int p2) {
            WebGameView$b.c(p0, p1, p2);
        }

        private static final void c(android.webkit.SslErrorHandler p0, android.content.DialogInterface p1, int p2) {
            if (p0 != 0) {
                p0.proceed();
            }
        }

        private static final void d(android.webkit.SslErrorHandler p0, android.content.DialogInterface p1, int p2) {
            if (p0 != 0) {
                p0.cancel();
            }
        }

        public void onReceivedSslError(android.webkit.WebView p0, android.webkit.SslErrorHandler p1, android.net.http.SslError p2) {
            Context p2 = this.a.getContext();
            c$a p0 = new c$a(p2);
            c$a p0 = p0.setMessage(R.string.notification_error_ssl_cert_invalid);
            Context p2 = this.a.getContext();
            Resources p2 = p2.getResources();
            String p2 = p2.getString(R.string.continue_to);
            i v0 = new i(p1);
            c$a p0 = p0.setPositiveButton(p2, v0);
            Context p2 = this.a.getContext();
            Resources p2 = p2.getResources();
            String p2 = p2.getString(R.string.cancel);
            j v0 = new j(p1);
            c$a p0 = p0.setNegativeButton(p2, v0);
            p0.show();
        }

        public boolean onRenderProcessGone(android.webkit.WebView p0, android.webkit.RenderProcessGoneDetail p1) {
            t.f(p0, "view");
            if (Build$VERSION.SDK_INT >= 26) {
                boolean p0 = t.a(this.a, p0);
                if (p0 != 0) {
                    ViewParent p0 = this.a.getParent();
                    if (((ViewGroup) p0) != 0) {
                        ((ViewGroup) p0).removeView(this.a);
                    }
                    t.c(this.a);
                    this.a.destroy();
                    return 1;
                }
            }
            return 0;
        }

    }
}
