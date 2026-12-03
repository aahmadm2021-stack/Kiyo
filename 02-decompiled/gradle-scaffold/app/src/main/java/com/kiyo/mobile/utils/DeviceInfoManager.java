package com.kiyo.mobile.utils;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import com.tongdaxing.erban.libcommon.ext.CoroutineScopeExtKt;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.CoroutineContext;
import kotlin.f;
import kotlin.g;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.j0;

// Source file: SourceFile
public final class DeviceInfoManager implements kotlinx.coroutines.i0 {
    public static final com.kiyo.mobile.utils.DeviceInfoManager$a b;
    private static final kotlin.f c;
    private final kotlinx.coroutines.i0 a;

    static {
        DeviceInfoManager$a v0 = new DeviceInfoManager$a(0);
        DeviceInfoManager.b = v0;
        f v0 = g.a(LazyThreadSafetyMode.SYNCHRONIZED, DeviceInfoManager$Companion$instance$2.INSTANCE);
        DeviceInfoManager.c = v0;
    }

    private DeviceInfoManager() {
        super();
        i0 v0 = j0.b();
        this.a = v0;
    }

    public DeviceInfoManager(kotlin.jvm.internal.o p0) {
        super();
    }

    private final String A() {
        return Build.MANUFACTURER;
    }

    private final String B() {
        return Build.MODEL;
    }

    private final String C() {
        return Build.PRODUCT;
    }

    private final int D() {
        return Build$VERSION.SDK_INT;
    }

    private final String E() {
        return Build.SERIAL;
    }

    private final String G() {
        return Build.USER;
    }

    private final int H(android.content.Context p0) {
        Resources p0 = p0.getResources();
        DisplayMetrics p0 = p0.getDisplayMetrics();
        return p0.widthPixels;
    }

    public static final com.kiyo.mobile.utils.DeviceInfoManager I() {
        DeviceInfoManager v0 = DeviceInfoManager.b.a();
        return v0;
    }

    public static final String a(com.kiyo.mobile.utils.DeviceInfoManager p0) {
        String p0 = p0.r();
        return p0;
    }

    public static final String b(com.kiyo.mobile.utils.DeviceInfoManager p0) {
        String p0 = p0.s();
        return p0;
    }

    public static final String c(com.kiyo.mobile.utils.DeviceInfoManager p0) {
        String p0 = p0.t();
        return p0;
    }

    public static final String d(com.kiyo.mobile.utils.DeviceInfoManager p0) {
        String p0 = p0.u();
        return p0;
    }

    public static final String e(com.kiyo.mobile.utils.DeviceInfoManager p0) {
        String p0 = p0.v();
        return p0;
    }

    public static final String f(com.kiyo.mobile.utils.DeviceInfoManager p0) {
        String p0 = p0.w();
        return p0;
    }

    public static final String g(com.kiyo.mobile.utils.DeviceInfoManager p0) {
        String p0 = p0.x();
        return p0;
    }

    public static final int h(com.kiyo.mobile.utils.DeviceInfoManager p0, android.content.Context p1) {
        int p0 = p0.y(p1);
        return p0;
    }

    public static final String i(com.kiyo.mobile.utils.DeviceInfoManager p0) {
        String p0 = p0.z();
        return p0;
    }

    public static final String j(com.kiyo.mobile.utils.DeviceInfoManager p0) {
        String p0 = p0.A();
        return p0;
    }

    public static final String k(com.kiyo.mobile.utils.DeviceInfoManager p0) {
        String p0 = p0.B();
        return p0;
    }

    public static final String l(com.kiyo.mobile.utils.DeviceInfoManager p0) {
        String p0 = p0.C();
        return p0;
    }

    public static final int m(com.kiyo.mobile.utils.DeviceInfoManager p0) {
        int p0 = p0.D();
        return p0;
    }

    public static final String n(com.kiyo.mobile.utils.DeviceInfoManager p0) {
        String p0 = p0.E();
        return p0;
    }

    public static final String o(com.kiyo.mobile.utils.DeviceInfoManager p0) {
        String p0 = p0.G();
        return p0;
    }

    public static final int p(com.kiyo.mobile.utils.DeviceInfoManager p0, android.content.Context p1) {
        int p0 = p0.H(p1);
        return p0;
    }

    public static final kotlin.f q() {
        return DeviceInfoManager.c;
    }

    private final String r() {
        return Build$VERSION.RELEASE;
    }

    private final String s() {
        return Build.BOARD;
    }

    private final String t() {
        Locale v0 = Locale.getDefault();
        String v0 = v0.getLanguage();
        return v0;
    }

    private final String u() {
        return Build.DEVICE;
    }

    private final String v() {
        return Build.DISPLAY;
    }

    private final String w() {
        return Build.FINGERPRINT;
    }

    private final String x() {
        return Build.HARDWARE;
    }

    private final int y(android.content.Context p0) {
        Resources p0 = p0.getResources();
        DisplayMetrics p0 = p0.getDisplayMetrics();
        return p0.heightPixels;
    }

    private final String z() {
        return Build.ID;
    }

    public final void J() {
        DeviceInfoManager$printDeviceBasicInfo$1 v0 = new DeviceInfoManager$printDeviceBasicInfo$1(this, 0);
        CoroutineScopeExtKt.c(this, 0, v0, 1, 0);
    }

    public kotlin.coroutines.CoroutineContext getCoroutineContext() {
        CoroutineContext v0 = this.a.getCoroutineContext();
        return v0;
    }

    // === Inner / Anonymous Class: DeviceInfoManager$a ===
    // Source file: SourceFile
    public final class DeviceInfoManager$a {
        private DeviceInfoManager$a() {
            super();
        }

        public DeviceInfoManager$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.utils.DeviceInfoManager a() {
            f v0 = DeviceInfoManager.q();
            Object v0 = v0.getValue();
            return ((DeviceInfoManager) v0);
        }

    }
}
