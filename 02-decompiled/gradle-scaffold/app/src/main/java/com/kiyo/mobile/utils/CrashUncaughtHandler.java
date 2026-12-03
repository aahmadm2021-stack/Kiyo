package com.kiyo.mobile.utils;

import android.os.Process;
import com.juxiao.library_utils.log.LogUtil;
import java.util.concurrent.TimeoutException;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class CrashUncaughtHandler implements Thread$UncaughtExceptionHandler {
    public static final com.kiyo.mobile.utils.CrashUncaughtHandler$a b;
    private static final kotlin.f c;
    private Thread$UncaughtExceptionHandler a;

    static {
        CrashUncaughtHandler$a v0 = new CrashUncaughtHandler$a(0);
        CrashUncaughtHandler.b = v0;
        f v0 = g.a(LazyThreadSafetyMode.SYNCHRONIZED, CrashUncaughtHandler$Companion$instance$2.INSTANCE);
        CrashUncaughtHandler.c = v0;
    }

    private CrashUncaughtHandler() {
        super();
        Thread$UncaughtExceptionHandler v0 = Thread.getDefaultUncaughtExceptionHandler();
        this.a = v0;
    }

    public CrashUncaughtHandler(kotlin.jvm.internal.o p0) {
        super();
    }

    public static final kotlin.f a() {
        return CrashUncaughtHandler.c;
    }

    public static final com.kiyo.mobile.utils.CrashUncaughtHandler b() {
        CrashUncaughtHandler v0 = CrashUncaughtHandler.b.a();
        return v0;
    }

    public final void c() {
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public void uncaughtException(Thread p0, Throwable p1) {
        t.f(p0, "thread");
        t.f(p1, "ex");
        String v0 = p1.getMessage();
        LogUtil.e("uncaughtException", v0);
        LogUtil.uncaughtException(p1);
        if (this.a != 0) {
            String v0 = p0.getName();
            boolean v0 = t.a(v0, "FinalizerWatchdogDaemon");
            if (v0 != 0) {
                if ((p1 instanceof TimeoutException) != 0) {
                    return;
                }
            }
            if (this.a != 0) {
                this.a.uncaughtException(p0, p1);
            }
            return;
        }
        try {
            Thread.sleep(3000, p1);
        }
        catch (InterruptedException e) {
            int p0 = Process.myPid();
            Process.killProcess(p0);
            System.exit(1);
            RuntimeException p0 = new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            throw p0;
        }
    }

    // === Inner / Anonymous Class: CrashUncaughtHandler$a ===
    // Source file: SourceFile
    public final class CrashUncaughtHandler$a {
        private CrashUncaughtHandler$a() {
            super();
        }

        public CrashUncaughtHandler$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.utils.CrashUncaughtHandler a() {
            f v0 = CrashUncaughtHandler.a();
            Object v0 = v0.getValue();
            return ((CrashUncaughtHandler) v0);
        }

    }
}
