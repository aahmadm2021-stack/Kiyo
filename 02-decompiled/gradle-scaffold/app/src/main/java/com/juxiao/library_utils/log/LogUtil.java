package com.juxiao.library_utils.log;

import android.os.Environment;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.juxiao.library_utils.SystemUtil;
import com.juxiao.library_utils.storage.StorageType;
import com.juxiao.library_utils.storage.StorageUtil;
import java.io.PrintWriter;
import java.io.StringWriter;

// Source file: SourceFile
public class LogUtil {
    private static String TAG;
    private static boolean isInitSuccess;
    private static boolean isStoreExist;

    static {
        String v0 = Environment.getExternalStorageState();
        boolean v0 = v0.equalsIgnoreCase("mounted");
        LogUtil.isStoreExist = v0;
    }

    public LogUtil() {
        super();
    }

    public static void close() {
        LogProxy.close();
    }

    public static void d(Object p0) {
        LogUtil.doLog(3, LogUtil.TAG, p0, 0);
    }

    public static void d(String p0, Object p1) {
        LogUtil.doLog(3, p0, p1, 0);
    }

    public static void d(String p0, Object p1, Throwable p2) {
        LogUtil.doLog(3, p0, p1, p2);
    }

    private static void doLog(int p0, Object p1, Object p2, Throwable p3) {
        StackTraceElement v4 = LogUtil.getLogStackTraceElement(5);
        if (p1 != 0) {
            String p1 = p1.toString();
        } else {
        }
        String v10 = LogUtil.msgForTextLog(p2, p3);
        String v3 = LogProxy.getLogName();
        int v5 = Process.myPid();
        Thread p1 = Thread.currentThread();
        long v6 = p1.getId();
        Looper p1 = Looper.getMainLooper();
        Thread p1 = p1.getThread();
        long v8 = p1.getId();
        LogProxy.logByLevel(p0, LogUtil.TAG, v3, v4, v5, v6, v7, v8, v9, v10);
    }

    public static void e(Object p0) {
        LogUtil.doLog(6, LogUtil.TAG, p0, 0);
    }

    public static void e(String p0, Object p1) {
        LogUtil.doLog(6, p0, p1, 0);
    }

    public static void e(String p0, Object p1, Throwable p2) {
        LogUtil.doLog(6, p0, p1, p2);
    }

    public static void flushToDisk() {
        try {
            LogProxy.flushToDisk();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static com.juxiao.library_utils.log.LogLevel getLevelForConsole() {
        LogLevel v0 = LogProxy.getLevelForConsole();
        return v0;
    }

    public static com.juxiao.library_utils.log.LogLevel getLevelForFile() {
        LogLevel v0 = LogProxy.getLevelForFile();
        return v0;
    }

    private static StackTraceElement getLogStackTraceElement(int p0) {
        Thread v0 = Thread.currentThread();
        StackTraceElement[] v0 = v0.getStackTrace();
        if (v0 != 0) {
            if (v0.length > p0) {
            } else {
            }
            return 0;
        }
    }

    public static void i(Object p0) {
        LogUtil.doLog(4, LogUtil.TAG, p0, 0);
    }

    public static void i(String p0, Object p1) {
        LogUtil.doLog(4, p0, p1, 0);
    }

    public static void i(String p0, Object p1, Throwable p2) {
        LogUtil.doLog(4, p0, p1, p2);
    }

    public static void init(android.content.Context p0) {
        LogUtil.init(p0, 0);
    }

    private static void init(android.content.Context p0, String p1) {
        if (p0 != 0) {
            boolean v0 = StorageUtil.isIsInitSuccess();
            if (v0 == 0) {
                StorageUtil.init(p0, 0);
            }
        }
        boolean v0 = StorageUtil.isIsInitSuccess();
        if (v0 != 0) {
            StringBuilder v0 = new StringBuilder();
            String v1 = StorageUtil.getDirectoryByDirType(StorageType.TYPE_APPLICATION_FILES);
            v0.append(v1);
            v0.append("/logs");
            String v0 = v0.toString();
            boolean v1 = StorageUtil.isExternalStorageExist();
            LogUtil.isStoreExist = v1;
            boolean v1 = TextUtils.isEmpty(p1);
            if (v1 != 0) {
                String p1 = StorageUtil.getDirectoryByDirType(StorageType.TYPE_LOG);
            }
            if (p0 != 0) {
                String v2 = SystemUtil.getProcessName(p0);
                boolean p0 = SystemUtil.isMainProcess(p0, v2);
                if (p0 == 0) {
                    new Object[][2][0] = p1;
                    new Object[][2][1] = v2;
                    String v3 = String.format("%s/%s", new Object[][2]);
                    new Object[][2][0] = v0;
                    new Object[][2][1] = v2;
                    String v0 = String.format("%s/%s", new Object[][2]);
                }
            }
            LogProxy.setLogPath(v3);
            LogProxy.setLogCacheFilePath(v0);
            LogUtil.isInitSuccess = 1;
        }
    }

    @Deprecated
    public static void init(String p0, int p1) {
        LogUtil.init(0, p0);
        if (p1 != 2) {
            if (p1 != 3) {
                if (p1 != 4) {
                    if (p1 != 5) {
                        if (p1 != 6) {
                        } else {
                            LogUtil.setLevelForConsole(LogLevel.LEVEL_ERROR);
                            LogUtil.setLevelForFile(LogLevel.LEVEL_ERROR);
                            LogUtil.setLevelForConsole(LogLevel.LEVEL_WARNING);
                            LogUtil.setLevelForFile(LogLevel.LEVEL_WARNING);
                            LogUtil.setLevelForConsole(LogLevel.LEVEL_INFO);
                            LogUtil.setLevelForFile(LogLevel.LEVEL_INFO);
                            LogUtil.setLevelForConsole(LogLevel.LEVEL_DEBUG);
                            LogUtil.setLevelForFile(LogLevel.LEVEL_DEBUG);
                            LogUtil.setLevelForConsole(LogLevel.LEVEL_VERBOSE);
                            LogUtil.setLevelForFile(LogLevel.LEVEL_VERBOSE);
                        }
                    }
                }
            }
        }
    }

    @Deprecated
    public static boolean isConsoleFileLog() {
        LogLevel v0 = LogProxy.getLevelForFile();
        if (v0.levelInt != LogLevel.LEVEL_NONE.levelInt) {
        } else {
        }
        return 0;
    }

    @Deprecated
    public static boolean isConsoleLog() {
        LogLevel v0 = LogProxy.getLevelForConsole();
        if (v0.levelInt != LogLevel.LEVEL_NONE.levelInt) {
        } else {
        }
        return 0;
    }

    private static String msgForTextLog(Object p0, Throwable p1) {
        StringBuilder v0 = new StringBuilder();
        if (p0 != 0) {
            v0.append(p0);
        }
        if (p1 != 0) {
            String p0 = v0.toString();
            boolean p0 = TextUtils.isEmpty(p0);
            if (p0 == 0) {
                v0.append(10);
            }
            String p0 = Log.getStackTraceString(p1);
            v0.append(p0);
        }
        String p0 = v0.toString();
        return p0;
    }

    @Deprecated
    public static void setConsoleFileLog(boolean p0) {
        if (LogUtil.isInitSuccess == 0) {
            return;
        }
        if (p0 != 0) {
        } else {
        }
        LogProxy.setLevelForFile(LogLevel.LEVEL_NONE);
    }

    @Deprecated
    public static void setConsoleLog(boolean p0) {
        if (p0 != 0) {
        } else {
        }
        LogProxy.setLevelForConsole(LogLevel.LEVEL_NONE);
    }

    public static void setLevelForConsole(com.juxiao.library_utils.log.LogLevel p0) {
        LogProxy.setLevelForConsole(p0);
    }

    public static void setLevelForFile(com.juxiao.library_utils.log.LogLevel p0) {
        if (LogUtil.isInitSuccess == 0) {
            return;
        }
        LogProxy.setLevelForFile(p0);
    }

    public static void setTag(String p0) {
        LogUtil.TAG = p0;
    }

    public static void uncaughtException(Throwable p0) {
        if (LogUtil.isStoreExist != 0) {
            if (p0 == 0) {
            } else {
                StackTraceElement v4 = LogUtil.getLogStackTraceElement(4);
                StringWriter v0 = new StringWriter();
                PrintWriter v1 = new PrintWriter(v0);
                p0.printStackTrace(v1);
                String v10 = v0.toString();
                try {
                    String v3 = LogProxy.getUELogName();
                    int v5 = Process.myPid();
                    Thread p0 = Thread.currentThread();
                    long v6 = p0.getId();
                    Looper p0 = Looper.getMainLooper();
                    Thread p0 = p0.getThread();
                    long v8 = p0.getId();
                    LogProxy.logByLevel(6, LogUtil.TAG, v3, v4, v5, v6, v7, v8, v9, v10);
                    LogProxy.flushToDisk();
                }
                catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void v(Object p0) {
        LogUtil.doLog(2, LogUtil.TAG, p0, 0);
    }

    public static void v(String p0, Object p1) {
        LogUtil.doLog(2, p0, p1, 0);
    }

    public static void v(String p0, Object p1, Throwable p2) {
        LogUtil.doLog(2, p0, p1, p2);
    }

    public static void w(Object p0) {
        LogUtil.doLog(5, LogUtil.TAG, p0, 0);
    }

    public static void w(String p0, Object p1) {
        LogUtil.doLog(5, p0, p1, 0);
    }

    public static void w(String p0, Object p1, Throwable p2) {
        LogUtil.doLog(5, p0, p1, p2);
    }

}