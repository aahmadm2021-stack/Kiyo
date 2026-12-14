package com.kiyo.mobile.ui.launch.activity;

import com.kiyo.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.lifecycle.d0;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.juxiao.androidx.international.utils.LanguageUtils;
import com.kiyo.mobile.presenter.init.IInitView;
import com.kiyo.mobile.presenter.init.InitPresenter;
import com.kiyo.mobile.ui.MainActivity;
import com.kiyo.mobile.ui.login.activity.BaseCertMvpActivity;
import com.kiyo.mobile.ui.login.activity.CompleteInfoActivity;
import com.kiyo.mobile.ui.login.activity.LoginActivity;
import com.tongdaxing.erban.databinding.ActivityMainSplashBinding;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.auth.IAuthClient;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import java.util.Arrays;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.x;
import kotlin.text.q;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.z0;
import of.h;

@lf.b(InitPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Domain Role Signals: BaseCertMvpActivity
 */
public final class SplashActivity extends BaseCertMvpActivity<IInitView, InitPresenter> implements IInitView, View.OnClickListener {
    public static final a m = new a(null);

    private long f٤٧٣٧b;

    private int f٤٧٣٨c;

    private int f٤٧٣٩d;
    private boolean e;

    private Intent f٤٧٤٠f;
    private boolean g;

    private boolean f٤٧٤١h;

    private boolean f٤٧٤٢i;
    private CountDownTimer j;
    private final f k = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: com.kiyo.mobile.ui.launch.activity.d
        public final Object invoke() {
            return SplashActivity.N2();
        }
    });
    private ActivityMainSplashBinding l;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            Intent intent = new Intent(context, SplashActivity.class);
            intent.setFlags(268468224);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    public static final class b extends x3.d {
        b(RecycledImageView recycledImageView) {
            super(recycledImageView);
        }

        @Override // x3.d
        protected void d(Drawable drawable) {
            ActivityMainSplashBinding activityMainSplashBinding = SplashActivity.this.l;
            if (activityMainSplashBinding == null) {
                r.z("_binding");
                activityMainSplashBinding = null;
            }
            activityMainSplashBinding.ivActivity.setImageDrawable(drawable);
        }

        @Override // x3.j
        public void onResourceReady(Drawable drawable, y3.d dVar) {
            r.h(drawable, "resource");
            SplashActivity.this.h2(true);
            ActivityMainSplashBinding activityMainSplashBinding = SplashActivity.this.l;
            if (activityMainSplashBinding == null) {
                r.z("_binding");
                activityMainSplashBinding = null;
            }
            activityMainSplashBinding.ivActivity.setImageDrawable(drawable);
        }

        @Override // x3.j
        public void onLoadFailed(Drawable drawable) {
            SplashActivity.this.h2(false);
        }
    }

    private final void B2() {
        c cVar = new c(this);
        this.j = cVar;
        cVar.start();
    }

    private final void J2(final Intent intent, long j) {
        Handler handlerN2 = n2();
        Runnable runnable = new Runnable() { // from class: com.kiyo.mobile.ui.launch.activity.e
            public final void run() {
                SplashActivity.L2(this.a, intent);
            }
        };
        if (j <= 0) {
            j = 0;
        }
        handlerN2.postDelayed(runnable, j);
    }

    public static final void L2(SplashActivity splashActivity, Intent intent) {
        splashActivity.startActivity(intent);
        splashActivity.finish();
    }

    private final void M2() {
        CountDownTimer countDownTimer = this.j;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.j = null;
    }

    public static final Handler N2() {
        return new Handler(Looper.getMainLooper());
    }

    private final Intent d2() {
        if (this.f٤٧٤٢i) {
            return new Intent(this, CompleteInfoActivity.class);
        }
        Intent intent = this.f٤٧٤٠f;
        return intent != null ? intent : new Intent(this, MainActivity.class);
    }

    public final void e2(String str) {
        ActivityMainSplashBinding activityMainSplashBinding = this.l;
        ActivityMainSplashBinding activityMainSplashBinding2 = null;
        if (activityMainSplashBinding == null) {
            r.z("_binding");
            activityMainSplashBinding = null;
        }
        RecycledImageView recycledImageView = activityMainSplashBinding.ivActivity;
        ActivityMainSplashBinding activityMainSplashBinding3 = this.l;
        if (activityMainSplashBinding3 == null) {
            r.z("_binding");
        } else {
            activityMainSplashBinding2 = activityMainSplashBinding3;
        }
        h.c(recycledImageView, str, new b(activityMainSplashBinding2.ivActivity));
    }

    public final void h2(boolean z2) {
        ActivityMainSplashBinding activityMainSplashBinding = null;
        if (z2) {
            A2("5s");
        } else {
            ActivityMainSplashBinding activityMainSplashBinding2 = this.l;
            if (activityMainSplashBinding2 == null) {
                r.z("_binding");
                activityMainSplashBinding2 = null;
            }
            activityMainSplashBinding2.tvSkip.setText(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        }
        this.f٤٧٣٨c = z2 ? 5000 : 1500;
        if (z2) {
            B2();
        } else {
            M2();
        }
        this.f٤٧٣٧b = System.currentTimeMillis();
        ActivityMainSplashBinding activityMainSplashBinding3 = this.l;
        if (activityMainSplashBinding3 == null) {
            r.z("_binding");
        } else {
            activityMainSplashBinding = activityMainSplashBinding3;
        }
        com.tongdaxing.erban.libcommon.ext.b.m(activityMainSplashBinding.tvSkip, z2);
        if (this.f٤٧٤١h) {
            J2(d2(), this.e ? 0L : (this.f٤٧٣٧b + ((long) this.f٤٧٣٨c)) - System.currentTimeMillis());
        } else if (this.g) {
            w2();
        }
    }

    public final void initiate() {
        if (this.f٤٧٣٩d == 0) {
            this.f٤٧٣٩d = 1;
            getMvpPresenter().init();
            ab.a.a.a(getIntent());
            CoreManager.getCore(IAuthCore.class).autoLogin();
            this.f٤٧٣٩d = 2;
        }
    }

    public final void k2(String str) {
        if (this.f٤٧٤١h) {
            n2().removeCallbacksAndMessages((Object) null);
            M2();
            this.e = true;
            startActivity(d2());
            finish();
            return;
        }
        if (this.g) {
            n2().removeCallbacksAndMessages((Object) null);
            M2();
            this.e = true;
            w2();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void l2() {
        kotlinx.coroutines.h.d(d0.a(this), z0.b(), (CoroutineStart) null, new doSkipActivityDetailInfo.1(this, (kotlin.coroutines.e) null), 2, (Object) null);
    }

    private final Handler n2() {
        return (Handler) this.k.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void r2() {
        kotlinx.coroutines.h.d(d0.a(this), z0.b(), (CoroutineStart) null, new SplashActivity$initSplashDrawable$1(this, null), 2, (Object) null);
    }

    public static final void s2(SplashActivity splashActivity, View view) {
        splashActivity.l2();
    }

    public static final void t2(SplashActivity splashActivity, View view) {
        splashActivity.l2();
    }

    public static final void u2(SplashActivity splashActivity, View view) {
        splashActivity.k2("doSkipActivityDelayDuration");
    }

    public final void w2() {
        J2(new Intent(this, LoginActivity.class), this.e ? 0L : (this.f٤٧٣٧b + ((long) this.f٤٧٣٨c)) - System.currentTimeMillis());
    }

    public final void A2(String str) {
        r.h(str, "timeStr");
        x xVar = x.a;
        Locale locale = Locale.US;
        String string = getString(R.string.splash_skip_content);
        r.g(string, "getString(...)");
        String str2 = String.format(locale, string, Arrays.copyOf(new Object[]{str}, 1));
        r.g(str2, "format(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(getColor(R.color.color_FFFA5E70));
        int iI0 = q.i0(str2, str, 0, false, 6, (Object) null);
        int length = str.length() + iI0;
        ActivityMainSplashBinding activityMainSplashBinding = null;
        if (iI0 < 0 || length > str2.length() || iI0 >= length) {
            ActivityMainSplashBinding activityMainSplashBinding2 = this.l;
            if (activityMainSplashBinding2 == null) {
                r.z("_binding");
            } else {
                activityMainSplashBinding = activityMainSplashBinding2;
            }
            activityMainSplashBinding.tvSkip.setText(spannableStringBuilder);
            return;
        }
        spannableStringBuilder.setSpan(foregroundColorSpan, iI0, length, 33);
        ActivityMainSplashBinding activityMainSplashBinding3 = this.l;
        if (activityMainSplashBinding3 == null) {
            r.z("_binding");
        } else {
            activityMainSplashBinding = activityMainSplashBinding3;
        }
        activityMainSplashBinding.tvSkip.setText(spannableStringBuilder);
    }

    @Override // com.kiyo.mobile.ui.login.activity.BaseCertMvpActivity
    protected int j1() {
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kiyo.mobile.base.activity.BaseMvpActivity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!isTaskRoot()) {
            Intent intent = getIntent();
            String action = intent.getAction();
            if (intent.hasCategory("android.intent.category.LAUNCHER") && r.c("android.intent.action.MAIN", action)) {
                finish();
                return;
            }
        }
        getMvpPresenter().updateSplashImageIndex();
        FirebaseStatisticManager.onFirebaseEvent("start_app");
        if (bundle != null) {
            setIntent(new Intent());
        }
        LanguageUtils.a(this);
        ActivityMainSplashBinding activityMainSplashBindingInflate = ActivityMainSplashBinding.inflate(getLayoutInflater());
        this.l = activityMainSplashBindingInflate;
        setContentView(activityMainSplashBindingInflate.getRoot());
        ActivityMainSplashBinding activityMainSplashBinding = this.l;
        ActivityMainSplashBinding activityMainSplashBinding2 = null;
        if (activityMainSplashBinding == null) {
            r.z("_binding");
            activityMainSplashBinding = null;
        }
        activityMainSplashBinding.ivActivity.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.launch.activity.a
            public final void onClick(View view) {
                SplashActivity.s2(this.a, view);
            }
        });
        ActivityMainSplashBinding activityMainSplashBinding3 = this.l;
        if (activityMainSplashBinding3 == null) {
            r.z("_binding");
            activityMainSplashBinding3 = null;
        }
        activityMainSplashBinding3.svgaActivity.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.launch.activity.b
            public final void onClick(View view) {
                SplashActivity.t2(this.a, view);
            }
        });
        ActivityMainSplashBinding activityMainSplashBinding4 = this.l;
        if (activityMainSplashBinding4 == null) {
            r.z("_binding");
        } else {
            activityMainSplashBinding2 = activityMainSplashBinding4;
        }
        activityMainSplashBinding2.tvSkip.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.launch.activity.c
            public final void onClick(View view) {
                SplashActivity.u2(this.a, view);
            }
        });
        r2();
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpActivity
    protected void onDestroy() {
        n2().removeCallbacksAndMessages((Object) null);
        M2();
        super.onDestroy();
    }

    @Override // com.kiyo.mobile.ui.login.activity.BaseCertMvpActivity, com.kiyo.mobile.presenter.login.IBaseCertMvpView
    public void onInitCheckUserInfoSuccess(boolean z2) {
        dismissDialog();
        this.f٤٧٤١h = true;
        this.f٤٧٤٢i = z2;
        long j = this.f٤٧٣٧b;
        if (j <= 0) {
            return;
        }
        J2(d2(), this.e ? 0L : (j + ((long) this.f٤٧٣٨c)) - System.currentTimeMillis());
    }

    @CoreEvent(coreClientClass = IAuthClient.class)
    public final void onNeedLogin() {
        this.g = true;
        if (this.f٤٧٣٧b <= 0) {
            return;
        }
        w2();
    }

    @Override // com.kiyo.mobile.ui.login.activity.BaseCertMvpActivity, com.kiyo.mobile.base.activity.BaseMvpActivity
    protected void onResume() {
        super.onResume();
        initiate();
    }

    @Override // com.kiyo.mobile.ui.login.activity.BaseCertMvpActivity, com.kiyo.mobile.base.activity.BaseMvpActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super.showLoading(view);
    }
}