package com.kiyo.mobile.utils;

import android.os.Process;
import android.util.Log;
import com.juxiao.library_utils.log.LogUtil;
import com.netease.nimlib.sdk.SDKOptions;
import java.util.concurrent.TimeoutException;
import kotlin.LazyThreadSafetyMode;
import kotlin.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;

public final class d implements Thread.UncaughtExceptionHandler {

    public static final a f٤٧٦٦b = new a(null);

    private static final kotlin.f f٤٧٦٧c = g.a(LazyThreadSafetyMode.SYNCHRONIZED, new vh.a() { // from class: com.kiyo.mobile.utils.c
        public final Object invoke() {
            return d.e();
        }
    });
    private Thread.UncaughtExceptionHandler a = Thread.getDefaultUncaughtExceptionHandler();

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final d a() {
            return (d) d.f٤٧٦٧c.getValue();
        }

        private a() {
        }
    }

    private d() {
    }

    public static final d c() {
        return f٤٧٦٦b.a();
    }

    public static final d e() {
        return new d();
    }

    public final void d() {
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public void uncaughtException(Thread thread, Throwable th) throws RuntimeException {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        r.h(thread, "thread");
        r.h(th, "ex");
        LogUtil.e("uncaughtException", th.getMessage());
        LogUtil.uncaughtException(th);
        if (this.a != null) {
            if ((r.c(thread.getName(), "FinalizerWatchdogDaemon") && (th instanceof TimeoutException)) || (uncaughtExceptionHandler = this.a) == null) {
                return;
            }
            uncaughtExceptionHandler.uncaughtException(thread, th);
            return;
        }
        try {
            Thread.sleep(SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
        } catch (InterruptedException e) {
            Log.e("CrashUncaughtHandler", "error : ", e);
        }
        Process.killProcess(Process.myPid());
        System.exit(1);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }
}