package com.kiyo.mobile.ui.wrapper;

import android.os.CountDownTimer;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.e;
import com.blankj.utilcode.util.b0;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.auth.FirebaseAuthManager;
import j7.a;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;

// Source file: SourceFile
public abstract class BaseAuthVerifyCodeWrapper {
    static final kotlin.reflect.j[] d;
    private j7.a a;
    private final String b;
    private final com.tongdaxing.erban.libcommon.ext.n c;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(BaseAuthVerifyCodeWrapper.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/ui/wrapper/AuthVerifyCodeWrapperDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        BaseAuthVerifyCodeWrapper.d = new j[][1];
    }

    public BaseAuthVerifyCodeWrapper(androidx.lifecycle.Lifecycle p0) {
        t.f(p0, "lifecycle");
        super();
        String v0 = b0.b(R.string.get_sms);
        t.e(v0, "getString(...)");
        this.b = v0;
        n v0 = new n();
        this.c = v0;
        BaseAuthVerifyCodeWrapper$observer$1 v0 = new BaseAuthVerifyCodeWrapper$observer$1(this);
        p0.a(v0);
    }

    public static void i(com.kiyo.mobile.ui.wrapper.BaseAuthVerifyCodeWrapper p0, androidx.appcompat.widget.AppCompatTextView p1, long p2, long p3, int p4, Object p5) {
        if (p7 == 0) {
            if ((p6 & 2) != 0) {
            }
            if ((p6 & 4) != 0) {
            }
            p0.h(p1, 120000, v3, 1000, v5);
            return;
        }
        UnsupportedOperationException p0 = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showCodeDownTimer");
        throw p0;
    }

    public final void a() {
        if (this.a != 0) {
            this.a.cancel();
            this.a.onFinish();
        }
        this.a = 0;
    }

    public abstract void b(androidx.appcompat.app.AppCompatActivity p0, String p1, String p2);

    public abstract void c(String p0, String p1, String p2);

    public final String d() {
        return this.b;
    }

    public final com.kiyo.mobile.ui.wrapper.b e() {
        Object v0 = this.c.a(this, BaseAuthVerifyCodeWrapper.d[0]);
        return ((b) v0);
    }

    public void f() {
        if (this.a != 0) {
            this.a.cancel();
        }
        FirebaseAuthManager.doClear();
        this.a = 0;
    }

    public final void g(com.kiyo.mobile.ui.wrapper.b p0) {
        this.c.b(this, BaseAuthVerifyCodeWrapper.d[0], p0);
    }

    public final void h(androidx.appcompat.widget.AppCompatTextView p0, long p1, long p2) {
        BaseAuthVerifyCodeWrapper$a v6 = new BaseAuthVerifyCodeWrapper$a(this);
        new a().<init>(p0, p1, v3, p3, v5, v6);
        this.a = new a();
        new a().start();
    }

    // === Inner / Anonymous Class: BaseAuthVerifyCodeWrapper$a ===
    // Source file: SourceFile
    public final class BaseAuthVerifyCodeWrapper$a implements j7.a$a {
        final com.kiyo.mobile.ui.wrapper.BaseAuthVerifyCodeWrapper a;

        BaseAuthVerifyCodeWrapper$a(com.kiyo.mobile.ui.wrapper.BaseAuthVerifyCodeWrapper p0) {
            this.a = p0;
            super();
        }

        public void a(android.widget.TextView p0) {
            if (p0 == 0) {
            } else {
                p0.setClickable(1);
            }
            if (p0 == 0) {
            } else {
                String v0 = this.a.d();
                p0.setText(v0);
            }
        }

        public void b(android.widget.TextView p0, long p1) {
            if (p0 == 0) {
            } else {
                p0.setClickable(0);
            }
            if (p0 == 0) {
            } else {
                StringBuilder v0 = new StringBuilder();
                v0.append((p1 / 1000), p2);
                v0.append("s");
                String p1 = v0.toString();
                p0.setText(p1);
            }
        }

    }

    // === Inner / Anonymous Class: BaseAuthVerifyCodeWrapper$observer$1 ===
    // Source file: SourceFile
    public final class BaseAuthVerifyCodeWrapper$observer$1 implements androidx.lifecycle.f {
        final com.kiyo.mobile.ui.wrapper.BaseAuthVerifyCodeWrapper a;

        BaseAuthVerifyCodeWrapper$observer$1(com.kiyo.mobile.ui.wrapper.BaseAuthVerifyCodeWrapper p0) {
            this.a = p0;
            super();
        }

        public void onCreate(androidx.lifecycle.t p0) {
            e.a(this, p0);
        }

        public void onDestroy(androidx.lifecycle.t p0) {
            t.f(p0, "owner");
            this.a.f();
        }

        public void onPause(androidx.lifecycle.t p0) {
            e.c(this, p0);
        }

        public void onResume(androidx.lifecycle.t p0) {
            e.d(this, p0);
        }

        public void onStart(androidx.lifecycle.t p0) {
            e.e(this, p0);
        }

        public void onStop(androidx.lifecycle.t p0) {
            e.f(this, p0);
        }

    }
}
