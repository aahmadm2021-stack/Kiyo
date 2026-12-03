package com.kiyo.mobile.utils;

import com.juxiao.library_utils.log.LogUtil;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class a implements t4.b {
    public static final com.kiyo.mobile.utils.a$a a;

    static {
        a$a v0 = new a$a(0);
        a.a = v0;
    }

    public a() {
        super();
    }

    public static final com.kiyo.mobile.utils.a a() {
        a v0 = a.a.a();
        return v0;
    }

    public void debug(String p0, String p1) {
        t.f(p0, "tag");
        t.f(p1, "msg");
        LogUtil.d("BillingLoggerImpl", p1);
    }

    public void info(String p0, String p1) {
        t.f(p0, "tag");
        t.f(p1, "msg");
        LogUtil.i("BillingLoggerImpl", p1);
    }

    public void warn(String p0, String p1) {
        t.f(p0, "tag");
        t.f(p1, "msg");
        LogUtil.w("BillingLoggerImpl", p1);
    }

    // === Inner / Anonymous Class: a$a ===
    // Source file: SourceFile
    public final class a$a {
        private a$a() {
            super();
        }

        public a$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.utils.a a() {
            a v0 = new a();
            return v0;
        }

    }
}
