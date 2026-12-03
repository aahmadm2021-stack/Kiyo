package com.kiyo.mobile.room.avroom.widget.game;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.c;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;

// Source file: SourceFile
public final class LudoGameView extends androidx.constraintlayout.widget.ConstraintLayout {
    static final kotlin.reflect.j[] i;
    private boolean a;
    private final kotlin.f b;
    private final kotlin.f c;
    private final kotlin.f d;
    private String e;
    private final kotlin.f f;
    private boolean g;
    private final com.tongdaxing.erban.libcommon.ext.n h;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(LudoGameView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/game/LudoGameViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        LudoGameView.i = new j[][1];
    }

    public LudoGameView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public LudoGameView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LudoGameView$root$2 p2 = new LudoGameView$root$2(this);
        f p2 = g.a(LazyThreadSafetyMode.NONE, p2);
        this.b = p2;
        LudoGameView$webView$2 p2 = new LudoGameView$webView$2(this, p0);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p2);
        this.c = p0;
        LudoGameView$rootView$2 p0 = new LudoGameView$rootView$2(this);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p0);
        this.d = p0;
        f p0 = g.a(LazyThreadSafetyMode.NONE, LudoGameView$mainHandler$2.INSTANCE);
        this.f = p0;
        n p0 = new n();
        this.h = p0;
    }

    public LudoGameView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    private final android.os.Handler getMainHandler() {
        Object v0 = this.f.getValue();
        return ((Handler) v0);
    }

    private final android.view.View getRoot() {
        Object v0 = this.b.getValue();
        return ((View) v0);
    }

    private final androidx.constraintlayout.widget.ConstraintLayout getRootView() {
        Object v0 = this.d.getValue();
        return ((ConstraintLayout) v0);
    }

    private final android.webkit.WebView getWebView() {
        Object v0 = this.c.getValue();
        return ((WebView) v0);
    }

    private final com.kiyo.mobile.room.avroom.widget.game.h get_delegate() {
        Object v0 = this.h.a(this, LudoGameView.i[0]);
        return ((h) v0);
    }

    public static void k(String p0, com.kiyo.mobile.room.avroom.widget.game.LudoGameView p1) {
        LudoGameView.y(p0, p1);
    }

    public static void l(boolean p0, com.kiyo.mobile.room.avroom.widget.game.LudoGameView p1) {
        LudoGameView.v(p0, p1);
    }

    public static void m(boolean p0, com.kiyo.mobile.room.avroom.widget.game.LudoGameView p1) {
        LudoGameView.t(p0, p1);
    }

    public static final android.view.View n(com.kiyo.mobile.room.avroom.widget.game.LudoGameView p0) {
        View p0 = p0.getRoot();
        return p0;
    }

    public static final android.webkit.WebView o(com.kiyo.mobile.room.avroom.widget.game.LudoGameView p0) {
        WebView p0 = p0.getWebView();
        return p0;
    }

    public static final com.kiyo.mobile.room.avroom.widget.game.h p(com.kiyo.mobile.room.avroom.widget.game.LudoGameView p0) {
        h p0 = p0.get_delegate();
        return p0;
    }

    public static final void q(com.kiyo.mobile.room.avroom.widget.game.LudoGameView p0, boolean p1) {
        p0.a = p1;
    }

    private final void set_delegate(com.kiyo.mobile.room.avroom.widget.game.h p0) {
        this.h.b(this, LudoGameView.i[0], p0);
    }

    private static final void t(boolean p0, com.kiyo.mobile.room.avroom.widget.game.LudoGameView p1) {
        t.f(p1, "this$0");
        if (p0 != 0) {
            p1.z();
        } else {
            p1.g = 1;
            p1.w();
        }
    }

    private static final void v(boolean p0, com.kiyo.mobile.room.avroom.widget.game.LudoGameView p1) {
        t.f(p1, "this$0");
        if (p0 == 0) {
            WebView p0 = p1.getWebView();
            if (p0 != 0) {
                p0.loadUrl("about:blank");
            }
        }
        p1.g = 0;
        p1.w();
    }

    private final void w() {
        WebView v0 = this.getWebView();
        if (v0 != 0) {
            Context v1 = v0.getContext();
            Animation v1 = AnimationUtils.loadAnimation(v1, R.anim.anim_bottom_out);
            LudoGameView$a v2 = new LudoGameView$a(this, v0);
            v1.setAnimationListener(v2);
            v0.startAnimation(v1);
        }
    }

    private static final void y(String p0, com.kiyo.mobile.room.avroom.widget.game.LudoGameView p1) {
        t.f(p1, "this$0");
        boolean v0 = t.a(p0, p1.e);
        if (v0 == 0) {
            WebView v0 = p1.getWebView();
            if (v0 != 0) {
                v0.loadUrl(p0);
            }
        }
        p1.z();
        p1.e = p0;
    }

    private final void z() {
        WebView v0 = this.getWebView();
        if (v0 != 0) {
            Context v1 = v0.getContext();
            Animation v1 = AnimationUtils.loadAnimation(v1, R.anim.anim_bottom_in);
            LudoGameView$b v2 = new LudoGameView$b(this, v0);
            v1.setAnimationListener(v2);
            v0.startAnimation(v1);
        }
    }

    public final String getLudoGameUrl() {
        return this.e;
    }

    protected void onDetachedFromWindow() {
        if (this.a != 0) {
            try {
                WebView v0 = this.getWebView();
                if (v0 != 0) {
                    v0.clearAnimation();
                }
                this.u(1);
                WebView v0 = this.getWebView();
                if (v0 != 0) {
                    v0.destroy();
                }
                catch (Exception e) {
                    e.printStackTrace();
                    LogUtil.d("LudoGameView", "onDetachedFromWindow do not clear.");
                    this.onDetachedFromWindow();
                }
            }
        }
    }

    public final void r(com.kiyo.mobile.room.avroom.widget.game.h p0) {
        this.set_delegate(p0);
    }

    public final void s(boolean p0) {
        ConstraintLayout v0 = this.getRootView();
        if (v0 == 0) {
        } else {
            v0.setClickable(p0);
        }
        Handler v0 = this.getMainHandler();
        c v1 = new c(p0, this);
        v0.post(v1);
    }

    public final void setupLudoGameView(String p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 != 0) {
            boolean v1 = StringUtils.isNotEmpty(p0);
            if (v1 != 0) {
            } else {
            }
            if (0 != 0) {
                IBaseCore v1 = CoreManager.getCore(IAuthCore.class);
                long v1 = ((IAuthCore) v1).getCurrentUid();
                String v1 = String.valueOf(v1, v2);
                long v2 = 0.getRoomId();
                String p0 = BaseUrl.buildLudoGameUrl(p0, v1, v2, v3);
                boolean v0 = StringUtils.isEmpty(p0);
                if (v0 != 0) {
                    this.u(0);
                } else {
                    ConstraintLayout v0 = this.getRootView();
                    if (v0 == 0) {
                    } else {
                        v0.setClickable(1);
                    }
                    Handler v0 = this.getMainHandler();
                    b v1 = new b(0, this);
                    v0.post(v1);
                }
            }
        }
    }

    public final void u(boolean p0) {
        ConstraintLayout v0 = this.getRootView();
        if (v0 == 0) {
        } else {
            v0.setClickable(0);
        }
        this.e = 0;
        Handler v0 = this.getMainHandler();
        d v1 = new d(p0, this);
        v0.post(v1);
    }

    public final boolean x() {
        return this.g;
    }

    // === Inner / Anonymous Class: LudoGameView$a ===
    // Source file: SourceFile
    public final class LudoGameView$a implements android.view.animation.Animation$AnimationListener {
        final com.kiyo.mobile.room.avroom.widget.game.LudoGameView a;
        final android.webkit.WebView b;

        LudoGameView$a(com.kiyo.mobile.room.avroom.widget.game.LudoGameView p0, android.webkit.WebView p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public void onAnimationEnd(android.view.animation.Animation p0) {
            h p0 = LudoGameView.p(this.a);
            if (p0 != 0) {
                p0.P1();
            }
            this.b.setVisibility(8);
        }

        public void onAnimationRepeat(android.view.animation.Animation p0) {
            return;
        }

        public void onAnimationStart(android.view.animation.Animation p0) {
            return;
        }

    }

    // === Inner / Anonymous Class: LudoGameView$b ===
    // Source file: SourceFile
    public final class LudoGameView$b implements android.view.animation.Animation$AnimationListener {
        final com.kiyo.mobile.room.avroom.widget.game.LudoGameView a;
        final android.webkit.WebView b;

        LudoGameView$b(com.kiyo.mobile.room.avroom.widget.game.LudoGameView p0, android.webkit.WebView p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public void onAnimationEnd(android.view.animation.Animation p0) {
            h p0 = LudoGameView.p(this.a);
            if (p0 != 0) {
                p0.w3();
            }
            this.b.setVisibility(0);
        }

        public void onAnimationRepeat(android.view.animation.Animation p0) {
            return;
        }

        public void onAnimationStart(android.view.animation.Animation p0) {
            return;
        }

    }

    // === Inner / Anonymous Class: LudoGameView$webView$2$a ===
    // Source file: SourceFile
    public final class LudoGameView$webView$2$a extends android.webkit.WebViewClient {
        final android.content.Context a;
        final com.kiyo.mobile.room.avroom.widget.game.LudoGameView b;

        LudoGameView$webView$2$a(android.content.Context p0, com.kiyo.mobile.room.avroom.widget.game.LudoGameView p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public static void a(android.webkit.SslErrorHandler p0, android.content.DialogInterface p1, int p2) {
            LudoGameView$webView$2$a.d(p0, p1, p2);
        }

        public static void b(android.webkit.SslErrorHandler p0, android.content.DialogInterface p1, int p2) {
            LudoGameView$webView$2$a.c(p0, p1, p2);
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
            c$a p0 = new c$a(this.a);
            c$a p0 = p0.setMessage(R.string.notification_error_ssl_cert_invalid);
            Resources p2 = this.a.getResources();
            String p2 = p2.getString(R.string.continue_to);
            f v0 = new f(p1);
            c$a p0 = p0.setPositiveButton(p2, v0);
            Resources p2 = this.a.getResources();
            String p2 = p2.getString(R.string.cancel);
            g v0 = new g(p1);
            c$a p0 = p0.setNegativeButton(p2, v0);
            p0.show();
        }

        public boolean onRenderProcessGone(android.webkit.WebView p0, android.webkit.RenderProcessGoneDetail p1) {
            t.f(p0, "view");
            if (Build$VERSION.SDK_INT >= 26) {
                WebView p1 = LudoGameView.o(this.b);
                if (p1 != 0) {
                    WebView p1 = LudoGameView.o(this.b);
                    boolean p0 = t.a(p1, p0);
                    if (p0 != 0) {
                        WebView p0 = LudoGameView.o(this.b);
                        t.c(p0);
                        ViewParent p0 = p0.getParent();
                        if (((ViewGroup) p0) != 0) {
                            WebView p1 = LudoGameView.o(this.b);
                            ((ViewGroup) p0).removeView(p1);
                        }
                        WebView p0 = LudoGameView.o(this.b);
                        t.c(p0);
                        p0.destroy();
                        return 1;
                    }
                }
            }
            return 0;
        }

    }
}
