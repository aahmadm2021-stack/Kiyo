package com.juxiao.library_utils.log;

import android.annotation.SuppressLint;
import android.os.Handler;
import com.tencent.mars.xlog.Xlog;
import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

// Source file: SourceFile
class XLogProxy {
    private static final java.util.Calendar CALENDAR;
    private static final java.text.SimpleDateFormat FORMAT;
    static final String LOG_NAME;
    static final String UE_LOG_NAME;
    private static final String XLOG_SUFFIX;
    static com.juxiao.library_utils.log.LogLevel levelForConsole;
    static com.juxiao.library_utils.log.LogLevel levelForFile;
    @SuppressLint({"SdCardPath"})
    static String logCacheFileDir;
    static String logPath;
    private static volatile String mCurrentLog;
    static android.os.Handler mHandler;
    private static final long msMaxWait;
    private static final com.tencent.mars.xlog.Xlog xlog;

    static {
        XLogProxy.levelForConsole = LogLevel.LEVEL_NONE;
        XLogProxy.levelForFile = LogLevel.LEVEL_INFO;
        Calendar v0 = Calendar.getInstance();
        XLogProxy.CALENDAR = v0;
        SimpleDateFormat v0 = new SimpleDateFormat("yyyyMMdd", Locale.US);
        XLogProxy.FORMAT = v0;
        Xlog v0 = new Xlog();
        XLogProxy.xlog = v0;
        try {
            System.loadLibrary("c++_shared");
            System.loadLibrary("marsxlog");
        }
        catch (Exception e) {
            Xlog.setConsoleLogOpen(0);
        }
    }

    XLogProxy() {
        super();
    }

    public static void a(String p0, int p1, StackTraceElement p2, int p3, long p4, long p5, String p6, String p7) {
        XLogProxy.lambda$logByLevel$0(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public static void b(java.util.concurrent.CountDownLatch p0) {
        XLogProxy.lambda$close$2(p0);
    }

    private static java.util.Date buildDayDate(int p0) {
        long v1 = System.currentTimeMillis();
        XLogProxy.CALENDAR.setTimeInMillis(v1, v2);
        XLogProxy.CALENDAR.add(5, (-p0));
        Date p0 = XLogProxy.CALENDAR.getTime();
        return p0;
    }

    public static void c(java.util.concurrent.CountDownLatch p0) {
        XLogProxy.lambda$flushToDisk$1(p0);
    }

    static void close() {
        CountDownLatch v0 = new CountDownLatch(1);
        c v2 = new c(v0);
        XLogProxy.mHandler.post(v2);
        try {
            v0.await(3000, v3, TimeUnit.MILLISECONDS);
        }
        catch (InterruptedException e) {
        }
    }

    private static void closeIfNeed() {
        if (XLogProxy.mCurrentLog != 0) {
            XLogProxy.xlog.appenderClose();
            XLogProxy.mCurrentLog = 0;
        }
    }

    static void flushToDisk() {
        CountDownLatch v0 = new CountDownLatch(1);
        b v2 = new b(v0);
        XLogProxy.mHandler.post(v2);
        try {
            v0.await(3000, v3, TimeUnit.MILLISECONDS);
        }
        catch (InterruptedException e) {
        }
    }

    static com.juxiao.library_utils.log.LogLevel getLevelForConsole() {
        return XLogProxy.levelForConsole;
    }

    static com.juxiao.library_utils.log.LogLevel getLevelForFile() {
        return XLogProxy.levelForFile;
    }

    static String getLogFileSuffix() {
        return ".xlog";
    }

    static String getLogName(int p0) {
        new Object[][3][0] = "logs";
        Date p0 = XLogProxy.buildDayDate(p0);
        String p0 = XLogProxy.FORMAT.format(p0);
        new Object[][3][1] = p0;
        new Object[][3][2] = ".xlog";
        String p0 = String.format("%s_%s%s", new Object[][3]);
        return p0;
    }

    static String getUEHLogName(int p0) {
        new Object[][3][0] = "uncaught_exception";
        Date p0 = XLogProxy.buildDayDate(p0);
        String p0 = XLogProxy.FORMAT.format(p0);
        new Object[][3][1] = p0;
        new Object[][3][2] = ".xlog";
        String p0 = String.format("%s_%s%s", new Object[][3]);
        return p0;
    }

    private static boolean isConsoleLog(int p0) {
        if (p0 >= XLogProxy.levelForConsole.levelInt) {
        } else {
        }
        return 0;
    }

    private static boolean isLogToFile(int p0) {
        if (p0 >= XLogProxy.levelForFile.levelInt) {
        } else {
        }
        return 0;
    }

    private static void lambda$close$2(java.util.concurrent.CountDownLatch p0) {
        XLogProxy.closeIfNeed();
        p0.countDown();
    }

    private static void lambda$flushToDisk$1(java.util.concurrent.CountDownLatch p0) {
        if (XLogProxy.mCurrentLog != 0) {
            XLogProxy.xlog.appenderFlush(1);
        }
        p0.countDown();
    }

    private static void lambda$logByLevel$0(String p0, int p1, StackTraceElement p2, int p3, long p4, long p5, String p6, String p7) {
        boolean v1 = p0.equals(XLogProxy.mCurrentLog);
        if (v1 == 0) {
            XLogProxy.switchOutputFile(p0);
        }
        boolean v1 = XLogProxy.isConsoleLog(p1);
        boolean v2 = XLogProxy.isLogToFile(p1);
        if (p2 != 0) {
            String v3 = p2.getClassName();
            String v4 = p2.getFileName();
            String v5 = p2.getMethodName();
            int v6 = p2.getLineNumber();
        } else {
        }
        if (v1 != 0) {
            XLogProxy.msgForConsoleLog("", "", "", 0, p3, p4, v13, p6, v15, p8);
        }
        if (p1 != 2) {
            if (p1 != 3) {
                if (p1 != 4) {
                    if (p1 != 5) {
                        if (p1 != 6) {
                        } else {
                            if (v2 != 0) {
                                Xlog.logWrite2(4, p9, "", "", 0, p3, p4, p8, p6, v18, p8);
                                if (v2 != 0) {
                                Xlog.logWrite2(3, p9, "", "", 0, p3, p4, p8, p6, v18, p8);
                                if (v2 != 0) {
                                Xlog.logWrite2(2, p9, "", "", 0, p3, p4, p8, p6, v18, p8);
                                if (v2 == 0) { /* -> :cond_a1 */ }
                                Xlog.logWrite2(1, p9, "", "", 0, p3, p4, p8, p6, v18, p8);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    static void logByLevel(int p0, String p1, String p2, StackTraceElement p3, int p4, long p5, long p6, String p7) {
        new a().<init>(p2, p0, p3, p4, p5, v7, p7, v9, p9, p1);
        XLogProxy.mHandler.post(new a());
    }

    private static String msgForConsoleLog(String p0, String p1, String p2, int p3, int p4, long p5, long p6, String p7) {
        StringBuilder v0 = new StringBuilder();
        v0.append("[P:");
        v0.append(p4);
        v0.append("][T:");
        v0.append(p5, p6);
        v0.append("][MT:");
        v0.append(p7, p8);
        v0.append("]at ");
        v0.append(p1);
        v0.append(".");
        v0.append(p2);
        v0.append("(");
        v0.append(p0);
        v0.append(":");
        v0.append(p3);
        v0.append(")");
        v0.append(10);
        v0.append(p9);
        String p0 = v0.toString();
        return p0;
    }

    private static void switchOutputFile(String p0) {
        XLogProxy.closeIfNeed();
        File v0 = new File(XLogProxy.logPath);
        boolean v1 = v0.exists();
        if (v1 == 0) {
            boolean v0 = v0.mkdirs();
            if (v0 == 0) {
                StringBuilder v0 = new StringBuilder();
                v0.append("make dir failed !!! dir ");
                v0.append(XLogProxy.logPath);
            }
        }
        Xlog.appenderOpen(1, 0, XLogProxy.logCacheFileDir, XLogProxy.logPath, p0, 0, "fd6532c842af643d17c13a486c97e7ca2e0830dd9a0e61e4df010ea06e0c0e9322a4624b56f6658cd647d37fe67d007584bd53064b1e3b696a2e1b6733819dd9");
        XLogProxy.mCurrentLog = p0;
    }

}