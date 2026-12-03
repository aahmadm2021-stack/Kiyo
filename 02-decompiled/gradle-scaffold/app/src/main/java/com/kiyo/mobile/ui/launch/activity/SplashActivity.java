package com.kiyo.mobile.ui.launch.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ViewDataBinding;
import com.juxiao.androidx.international.utils.LanguageUtils;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.presenter.init.InitPresenter;
import com.kiyo.mobile.ui.MainActivity;
import com.kiyo.mobile.ui.login.activity.BaseCertMvpActivity;
import com.kiyo.mobile.ui.login.activity.CompleteInfoActivity;
import com.kiyo.mobile.ui.login.activity.LoginActivity;
import com.tongdaxing.erban.databinding.ActivityMainSplashBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.CoroutineScopeExtKt;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.initial.SplashComponent;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import e9.b;
import f9.a;
import h9.h;
import i7.a;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.z;
import kotlin.v;
import m2.d;
import ua.a;
import z4.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/login/activity/BaseCertMvpActivity<Lcom/kiyo/mobile/presenter/init/IInitView;Lcom/kiyo/mobile/presenter/init/InitPresenter;>;Lcom/kiyo/mobile/presenter/init/IInitView;
@b("Lcom/kiyo/mobile/presenter/init/InitPresenter;")
public final class SplashActivity extends com.kiyo.mobile.ui.login.activity.BaseCertMvpActivity implements com.kiyo.mobile.presenter.init.IInitView {
    public static final com.kiyo.mobile.ui.launch.activity.SplashActivity$a m;
    private long b;
    private int c;
    private int d;
    private boolean e;
    private android.content.Intent f;
    private boolean g;
    private boolean h;
    private boolean i;
    private ua.a j;
    private final kotlin.f k;
    private com.tongdaxing.erban.databinding.ActivityMainSplashBinding l;

    static {
        SplashActivity$a v0 = new SplashActivity$a(0);
        SplashActivity.m = v0;
    }

    public SplashActivity() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, SplashActivity$timer$2.INSTANCE);
        this.k = v0;
    }

    public static final boolean C1(com.kiyo.mobile.ui.launch.activity.SplashActivity p0) {
        return p0.h;
    }

    public static final boolean E1(com.kiyo.mobile.ui.launch.activity.SplashActivity p0) {
        return p0.g;
    }

    public static final void F1(com.kiyo.mobile.ui.launch.activity.SplashActivity p0) {
        p0.V1();
    }

    private final android.content.Intent H1() {
        if (this.i != 0) {
            Intent v0 = new Intent(this, CompleteInfoActivity.class);
            return v0;
        }
        if (this.f != 0) {
        } else {
            Intent v0 = new Intent(this, MainActivity.class);
        }
        return v0;
    }

    private final void I1(String p0) {
        if (this.l == 0) {
            t.x("_binding");
        }
        if (this.l == 0) {
            t.x("_binding");
        } else {
        }
        SplashActivity$b v2 = new SplashActivity$b(this, this.l.ivActivity);
        h.b(0.ivActivity, p0, v2);
    }

    private final void K1(boolean p0) {
        if (this.l == 0) {
            t.x("_binding");
        }
        if (p0 != 0) {
            String v4 = this.getString(R.string.splash_skip_content);
            t.e(v4, "getString(...)");
            new Object[][1][0] = "5";
            Object[] v5 = Arrays.copyOf(new Object[][1], 1);
            String v3 = String.format(Locale.US, v4, v5);
            t.e(v3, "format(locale, format, *args)");
            Spanned v3 = Html.fromHtml(v3);
        } else {
        }
        0.tvSkip.setText("");
        if (p0 != 0) {
        } else {
        }
        this.c = 1500;
        if (p0 != 0) {
            this.Y1();
        } else {
            this.f2();
        }
        long v3 = System.currentTimeMillis();
        this.b = v3;
        if (this.l == 0) {
            t.x("_binding");
        } else {
        }
        c.o(this.l.tvSkip, p0);
        if (this.h != 0) {
            Intent p0 = this.H1();
            if (this.e != 0) {
            } else {
                long v2 = System.currentTimeMillis();
            }
            this.a2(p0, ((this.b + ((long) this.c)) - v2), this.l);
        } else {
            if (this.g != 0) {
                this.V1();
            }
        }
    }

    private final void L1(String p0) {
        if (this.h != 0) {
            Handler p0 = this.N1();
            p0.removeCallbacksAndMessages(0);
            this.f2();
            this.e = 1;
            Intent p0 = this.H1();
            this.startActivity(p0);
            this.finish();
        } else {
            if (this.g != 0) {
                Handler p0 = this.N1();
                p0.removeCallbacksAndMessages(0);
                this.f2();
                this.e = 1;
                this.V1();
            }
        }
    }

    private final void M1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        SplashComponent v0 = ((InitPresenter) v0).getLocalSplashVo();
        if (v0 != 0) {
            String v1 = v0.getLink();
            boolean v1 = StringUtils.isEmpty(v1);
            if (v1 == 0) {
                String v2 = v0.getLink();
                boolean v1 = t.a("#", v2);
                if (v1 == 0) {
                    int v1 = v0.getType();
                    if (v1 == 0) {
                    } else {
                        Intent v1 = MainActivity.i.a(this);
                        String v3 = v0.getLink();
                        v1.putExtra("url", v3);
                        int v0 = v0.getType();
                        v1.putExtra("type", v0);
                        this.f = v1;
                        this.L1("doSkipActivityDetailInfo");
                    }
                }
            }
        }
    }

    private final android.os.Handler N1() {
        Object v0 = this.k.getValue();
        return ((Handler) v0);
    }

    private final void O1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        SplashComponent v0 = ((InitPresenter) v0).getLocalSplashVo();
        if (v0 != 0) {
            String v4 = v0.getVggUrl();
            boolean v4 = StringUtils.isNotEmpty(v4);
            if (v4 != 0) {
                if (this.l == 0) {
                    t.x("_binding");
                }
                c.i(0.ivActivity);
                if (this.l == 0) {
                    t.x("_binding");
                }
                List v5 = v0.getSplashCustomize();
                String v0 = v0.getVggUrl();
                SplashActivity$c v6 = new SplashActivity$c(this);
                SVGAExtKt.loadValueWithDynamic(0.svgaActivity, v5, v0, 1, v6);
            } else {
                if (this.l == 0) {
                    t.x("_binding");
                }
                c.n(0.ivActivity);
                if (this.l == 0) {
                    t.x("_binding");
                }
                c.i(0.svgaActivity);
                String v4 = v0.getPict();
                boolean v4 = StringUtils.isNotEmpty(v4);
                if (v4 != 0) {
                    String v0 = v0.getPict();
                    t.e(v0, "getPict(...)");
                    this.I1(v0);
                    this.initiate();
                } else {
                    this.K1(0);
                }
            }
            DemoCache.updateSplashImageCount();
        } else {
        }
        if (0 == 0) {
            if (this.l == 0) {
                t.x("_binding");
            }
            c.n(0.ivActivity);
            if (this.l == 0) {
                t.x("_binding");
            } else {
            }
            c.i(this.l.svgaActivity);
            this.K1(0);
        }
    }

    private static final void P1(com.kiyo.mobile.ui.launch.activity.SplashActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.M1();
    }

    private static final void Q1(com.kiyo.mobile.ui.launch.activity.SplashActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.M1();
    }

    private static final void U1(com.kiyo.mobile.ui.launch.activity.SplashActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.L1("doSkipActivityDelayDuration");
    }

    private final void V1() {
        Intent v0 = new Intent(this, LoginActivity.class);
        if (this.e != 0) {
        } else {
            long v3 = System.currentTimeMillis();
        }
        this.a2(v0, ((this.b + ((long) this.c)) - v3), v2);
    }

    private final void W1() {
        SplashActivity$safetyCheck$1 v0 = new SplashActivity$safetyCheck$1(this, 0);
        CoroutineScopeExtKt.a(this, v0);
    }

    private final void Y1() {
        a v0 = new a(5000, v2, 1000, v4);
        SplashActivity$d v1 = new SplashActivity$d(this);
        v0.m(v1);
        v0.n();
        this.j = v0;
    }

    private final void a2(android.content.Intent p0, long p1) {
        Handler v0 = this.N1();
        d v1 = new d(this, p0);
        if (Double.compare(p1, 0) > 0) {
        } else {
        }
        v0.postDelayed(v1, 0, p2);
    }

    private static final void d2(com.kiyo.mobile.ui.launch.activity.SplashActivity p0, android.content.Intent p1) {
        t.f(p0, "this$0");
        t.f(p1, "$intent");
        p0.startActivity(p1);
        p0.finish();
    }

    private final void f2() {
        if (this.j != 0) {
            this.j.o();
        }
        this.j = 0;
    }

    private final void initiate() {
        if (this.d == 0) {
            this.d = 1;
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            ((InitPresenter) v0).init();
            Intent v1 = this.getIntent();
            a.a.a(v1);
            IBaseCore v0 = CoreManager.getCore(IAuthCore.class);
            ((IAuthCore) v0).autoLogin();
            this.W1();
            this.d = 2;
        }
    }

    public static void q1(com.kiyo.mobile.ui.launch.activity.SplashActivity p0, android.view.View p1) {
        SplashActivity.P1(p0, p1);
    }

    public static void r1(com.kiyo.mobile.ui.launch.activity.SplashActivity p0, android.view.View p1) {
        SplashActivity.U1(p0, p1);
    }

    public static void s1(com.kiyo.mobile.ui.launch.activity.SplashActivity p0, android.view.View p1) {
        SplashActivity.Q1(p0, p1);
    }

    public static void t1(com.kiyo.mobile.ui.launch.activity.SplashActivity p0, android.content.Intent p1) {
        SplashActivity.d2(p0, p1);
    }

    public static final void u1(com.kiyo.mobile.ui.launch.activity.SplashActivity p0, boolean p1) {
        p0.K1(p1);
    }

    public static final com.tongdaxing.erban.databinding.ActivityMainSplashBinding w1(com.kiyo.mobile.ui.launch.activity.SplashActivity p0) {
        return p0.l;
    }

    protected int l1() {
        return 1;
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        boolean v0 = this.isTaskRoot();
        if (v0 == 0) {
            Intent v0 = this.getIntent();
            String v1 = v0.getAction();
            boolean v0 = v0.hasCategory("android.intent.category.LAUNCHER");
            if (v0 != 0) {
                boolean v0 = t.a("android.intent.action.MAIN", v1);
                if (v0 != 0) {
                    this.finish();
                }
            }
        }
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((InitPresenter) v0).updateSplashImageIndex();
        b.c("start_app");
        if (p0 != 0) {
            Intent p0 = new Intent();
            this.setIntent(p0);
        }
        LanguageUtils.a(this);
        LayoutInflater p0 = this.getLayoutInflater();
        ActivityMainSplashBinding p0 = ActivityMainSplashBinding.inflate(p0);
        t.c(p0);
        this.l = p0;
        View p0 = p0.getRoot();
        this.setContentView(p0);
        if (this.l == 0) {
            t.x("_binding");
        }
        a v2 = new a(this);
        0.ivActivity.setOnClickListener(v2);
        if (this.l == 0) {
            t.x("_binding");
        }
        b v2 = new b(this);
        0.svgaActivity.setOnClickListener(v2);
        if (this.l == 0) {
            t.x("_binding");
        } else {
        }
        c v0 = new c(this);
        this.l.tvSkip.setOnClickListener(v0);
        this.O1();
    }

    protected void onDestroy() {
        Handler v0 = this.N1();
        v0.removeCallbacksAndMessages(0);
        this.f2();
        this.onDestroy();
    }

    public void onInitCheckUserInfoSuccess(boolean p0) {
        this.dismissDialog();
        this.h = 1;
        this.i = p0;
        if (Double.compare(this.b, 0) <= 0) {
            return;
        }
        if (this.e != 0) {
        } else {
            long v2 = System.currentTimeMillis();
        }
        Intent p0 = this.H1();
        this.a2(p0, ((this.b + ((long) this.c)) - v2), v3);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/auth/IAuthClient;")
    public final void onNeedLogin() {
        this.g = 1;
        if (Double.compare(this.b, 0) <= 0) {
            return;
        }
        this.V1();
    }

    protected void onResume() {
        this.onResume();
        this.initiate();
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    // === Inner / Anonymous Class: SplashActivity$a ===
    // Source file: SourceFile
    public final class SplashActivity$a {
        private SplashActivity$a() {
            super();
        }

        public SplashActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, SplashActivity.class);
            v0.setFlags(268468224);
            p0.startActivity(v0);
        }

    }

    // === Inner / Anonymous Class: SplashActivity$b ===
    // Source file: SourceFile
    public final class SplashActivity$b extends m2.d {
        final com.kiyo.mobile.ui.launch.activity.SplashActivity g;

        SplashActivity$b(com.kiyo.mobile.ui.launch.activity.SplashActivity p0, com.tongdaxing.erban.libcommon.widget.image.RecycledImageView p1) {
            this.g = p0;
            super(p1);
        }

        public void f(android.graphics.drawable.Drawable p0) {
            SplashActivity.u1(this.g, 0);
        }

        public void g(Object p0, n2.d p1) {
            this.o(((Drawable) p0), p1);
        }

        protected void l(android.graphics.drawable.Drawable p0) {
            ActivityMainSplashBinding v0 = SplashActivity.w1(this.g);
            if (v0 == 0) {
                t.x("_binding");
            }
            0.ivActivity.setImageDrawable(p0);
        }

        public void o(android.graphics.drawable.Drawable p0, n2.d p1) {
            t.f(p0, "resource");
            SplashActivity.u1(this.g, 1);
            ActivityMainSplashBinding p1 = SplashActivity.w1(this.g);
            if (p1 == 0) {
                t.x("_binding");
            }
            0.ivActivity.setImageDrawable(p0);
        }

    }

    // === Inner / Anonymous Class: SplashActivity$c ===
    // Source file: SourceFile
    public final class SplashActivity$c implements com.tongdaxing.xchat_core.manager.svg.SVGAParserManager$SVGAParserManagerCallback {
        final com.kiyo.mobile.ui.launch.activity.SplashActivity a;

        SplashActivity$c(com.kiyo.mobile.ui.launch.activity.SplashActivity p0) {
            this.a = p0;
            super();
        }

        public void onComplete(com.opensource.svgaplayer.SVGAVideoEntity p0) {
            t.f(p0, "videoItem");
            SplashActivity.u1(this.a, 1);
        }

        public void onError() {
            SplashActivity.u1(this.a, 0);
        }

    }

    // === Inner / Anonymous Class: SplashActivity$d ===
    // Source file: SourceFile
    public final class SplashActivity$d implements ua.b {
        final com.kiyo.mobile.ui.launch.activity.SplashActivity a;

        SplashActivity$d(com.kiyo.mobile.ui.launch.activity.SplashActivity p0) {
            this.a = p0;
            super();
        }

        public void L2(long p0) {
            ActivityMainSplashBinding v0 = SplashActivity.w1(this.a);
            if (v0 == 0) {
                t.x("_binding");
            }
            String v2 = this.a.getString(R.string.splash_skip_content);
            t.e(v2, "getString(...)");
            String p0 = TimeUtils.getDateTimeString(p0, p1, "s");
            new Object[][1][0] = p0;
            Object[] p0 = Arrays.copyOf(new Object[][1], 1);
            String p0 = String.format(Locale.US, v2, p0);
            t.e(p0, "format(locale, format, *args)");
            Spanned p0 = Html.fromHtml(p0);
            0.tvSkip.setText(p0);
        }

        public void onCancel() {
            return;
        }

        public void u() {
            ActivityMainSplashBinding v0 = SplashActivity.w1(this.a);
            if (v0 == 0) {
                t.x("_binding");
            }
            String v2 = this.a.getString(R.string.splash_skip_content);
            t.e(v2, "getString(...)");
            String v5 = TimeUtils.getDateTimeString(0, v6, "s");
            new Object[][1][0] = v5;
            Object[] v3 = Arrays.copyOf(new Object[][1], 1);
            String v1 = String.format(Locale.US, v2, v3);
            t.e(v1, "format(locale, format, *args)");
            Spanned v1 = Html.fromHtml(v1);
            0.tvSkip.setText(v1);
            boolean v0 = SplashActivity.C1(this.a);
            if (v0 == 0) {
                boolean v0 = SplashActivity.E1(this.a);
                if (v0 == 0) {
                    SplashActivity.F1(this.a);
                }
            }
        }

    }
}
