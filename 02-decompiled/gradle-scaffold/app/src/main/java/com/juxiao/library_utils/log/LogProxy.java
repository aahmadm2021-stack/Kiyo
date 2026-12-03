package com.juxiao.library_utils.log;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

// Source file: SourceFile
class LogProxy {
    static {
        HandlerThread v0 = new HandlerThread("LogThread");
        v0.setPriority(1);
        v0.start();
        Looper v0 = v0.getLooper();
        Handler v1 = new Handler(v0);
        XLogProxy.mHandler = v1;
    }

    LogProxy() {
        super();
    }

    static void close() {
        XLogProxy.close();
    }

    static void flushToDisk() {
        XLogProxy.flushToDisk();
    }

    static com.juxiao.library_utils.log.LogLevel getLevelForConsole() {
        return XLogProxy.levelForConsole;
    }

    static com.juxiao.library_utils.log.LogLevel getLevelForFile() {
        return XLogProxy.levelForFile;
    }

    static String getLogCacheFilePath() {
        return XLogProxy.logCacheFileDir;
    }

    static String getLogFileSuffix() {
        String v0 = XLogProxy.getLogFileSuffix();
        return v0;
    }

    static String getLogName() {
        return "logs";
    }

    static String getLogName(int p0) {
        String p0 = XLogProxy.getLogName(p0);
        return p0;
    }

    static String getLogPath() {
        return XLogProxy.logPath;
    }

    static String getUEHLogName(int p0) {
        String p0 = XLogProxy.getUEHLogName(p0);
        return p0;
    }

    static String getUELogName() {
        return "uncaught_exception";
    }

    static void logByLevel(int p0, String p1, String p2, StackTraceElement p3, int p4, long p5, long p6, String p7) {
        XLogProxy.logByLevel(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    static void setLevelForConsole(com.juxiao.library_utils.log.LogLevel p0) {
        XLogProxy.levelForConsole = p0;
    }

    static void setLevelForFile(com.juxiao.library_utils.log.LogLevel p0) {
        XLogProxy.levelForFile = p0;
    }

    static void setLogCacheFilePath(String p0) {
        XLogProxy.logCacheFileDir = p0;
    }

    static void setLogPath(String p0) {
        XLogProxy.logPath = p0;
    }

}