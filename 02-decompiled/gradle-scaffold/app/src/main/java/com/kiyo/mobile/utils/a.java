package com.kiyo.mobile.utils;

import com.juxiao.library_utils.log.LogUtil;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import z5.b;

public final class a implements b {
    public static final C٠٠٩٩a a = new C٠٠٩٩a(null);

    public static final class C٠٠٩٩a {
        public /* synthetic */ C٠٠٩٩a(k kVar) {
            this();
        }

        public final a a() {
            return new a();
        }

        private C٠٠٩٩a() {
        }
    }

    public static final a b() {
        return a.a();
    }

    @Override // z5.b
    public void a(String str, String str2) {
        r.h(str, "tag");
        r.h(str2, "msg");
        LogUtil.w("BillingLoggerImpl", str2);
    }

    @Override // z5.b
    public void info(String str, String str2) {
        r.h(str, "tag");
        r.h(str2, "msg");
        LogUtil.i("BillingLoggerImpl", str2);
    }
}