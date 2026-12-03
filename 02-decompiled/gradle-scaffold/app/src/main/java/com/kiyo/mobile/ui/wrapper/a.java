package com.kiyo.mobile.ui.wrapper;

import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.auth.SmsFilterInfo;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;

// Source file: SourceFile
public final class a {
    static final kotlin.reflect.j[] c;
    private com.tongdaxing.xchat_core.auth.SmsFilterInfo a;
    private final com.tongdaxing.erban.libcommon.ext.n b;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(a.class, "_wrapper", "get_wrapper()Lcom/kiyo/mobile/ui/wrapper/BaseAuthVerifyCodeWrapper;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        a.c = new j[][1];
    }

    public a() {
        super();
        n v0 = new n();
        this.b = v0;
    }

    private final com.kiyo.mobile.ui.wrapper.BaseAuthVerifyCodeWrapper g() {
        Object v0 = this.b.a(this, a.c[0]);
        return ((BaseAuthVerifyCodeWrapper) v0);
    }

    private final void h(com.kiyo.mobile.ui.wrapper.BaseAuthVerifyCodeWrapper p0) {
        this.b.b(this, a.c[0], p0);
    }

    public final void a() {
        BaseAuthVerifyCodeWrapper v0 = this.g();
        if (v0 != 0) {
            v0.f();
        }
        this.a = 0;
    }

    public final void b() {
        BaseAuthVerifyCodeWrapper v0 = this.g();
        if (v0 != 0) {
            v0.a();
        }
    }

    public final void c(com.kiyo.mobile.ui.wrapper.b p0, androidx.lifecycle.Lifecycle p1, androidx.appcompat.widget.AppCompatTextView p2, com.tongdaxing.erban.libcommon.widget.dialog.i p3, com.tongdaxing.xchat_core.auth.SmsFilterInfo p4) {
        t.f(p1, "lifecycle");
        this.a = p4;
        BaseAuthVerifyCodeWrapper v0 = this.g();
        if (v0 != 0) {
            return;
        }
        if (p4 != 0) {
            boolean p4 = p4.isGoogleSms();
            if (p4 != 0) {
            } else {
                NetEaseAuthVerifyCodeWrapper p4 = new NetEaseAuthVerifyCodeWrapper(p1, p2, p3);
                p4.g(p0);
            } else {
                FirebaseAuthVerifyCodeWrapper p4 = new FirebaseAuthVerifyCodeWrapper(p1, p2, p3);
                p4.g(p0);
            }
            this.h(p4);
        }
    }

    public final void d(androidx.appcompat.app.AppCompatActivity p0, String p1, String p2) {
        t.f(p0, "activity");
        t.f(p1, "areaCode");
        t.f(p2, "phoneNumber");
        BaseAuthVerifyCodeWrapper v0 = this.g();
        if (v0 != 0) {
            v0.b(p0, p1, p2);
        }
    }

    public final void e(String p0, String p1, String p2) {
        t.f(p0, "areaCode");
        t.f(p1, "phoneNumber");
        BaseAuthVerifyCodeWrapper v0 = this.g();
        if (v0 != 0) {
            v0.c(p0, p1, p2);
        }
    }

    public final com.tongdaxing.xchat_core.auth.SmsFilterInfo f() {
        return this.a;
    }

}