package com.juxiao.library_utils;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;

// Source file: SourceFile
public class SystemUtil {
    static final boolean $assertionsDisabled;

    static {
        return;
    }

    public SystemUtil() {
        super();
    }

    public static int getAppAliveStatus(android.content.Context p0, String p1) {
        Object p0 = p0.getSystemService("activity");
        List p0 = ((ActivityManager) p0).getRunningTasks(20);
        if (p0 != 0) {
            boolean v1 = p0.isEmpty();
            if (v1 == 0) {
                Object v1 = p0.get(0);
                ComponentName v1 = a.a(((ActivityManager$RunningTaskInfo) v1));
                String v1 = v1.getPackageName();
                boolean v1 = v1.equals(p1);
                if (v1 != 0) {
                    return 1;
                }
                Iterator p0 = 1.iterator();
                boolean v1 = p0.hasNext();
                if (v1 != 0) {
                    Object v1 = p0.next();
                    ComponentName v1 = a.a(((ActivityManager$RunningTaskInfo) v1));
                    String v1 = v1.getPackageName();
                    boolean v1 = v1.equals(p1);
                    if (v1 == 0) { /* -> :cond_31 */ }
                    return 2;
                }
            }
        }
        return 0;
    }

    public static String getProcessName(android.content.Context p0) {
        Object v0 = p0.getSystemService("activity");
        if ((0 + 1) < 5) {
            List v3 = ((ActivityManager) v0).getRunningAppProcesses();
            Iterator v3 = v3.iterator();
            boolean v4 = v3.hasNext();
            if (v4 != 0) {
                Object v4 = v3.next();
                int v6 = Process.myPid();
                if (((ActivityManager$RunningAppProcessInfo) v4).pid != v6) { /* -> :cond_17 */ }
            }
            boolean v3 = TextUtils.isEmpty(((ActivityManager$RunningAppProcessInfo) v4).processName);
            if (v3 == 0) {
                return ((ActivityManager$RunningAppProcessInfo) v4).processName;
            }
            try {
                Thread.sleep(100, ((ActivityManager$RunningAppProcessInfo) v4));
            }
            // loop back -> :goto_a
            catch (InterruptedException e) {
                e.printStackTrace();
                // loop back -> :goto_a
                String p0 = p0.getPackageName();
                return p0;
            }
        }
    }

    public static boolean inMainProcess(android.content.Context p0) {
        String v0 = SystemUtil.getProcessName(p0);
        boolean p0 = SystemUtil.isMainProcess(p0, v0);
        return p0;
    }

    public static boolean inMainThread() {
        Looper v0 = Looper.myLooper();
        Looper v1 = Looper.getMainLooper();
        if (v0 == v1) {
        } else {
        }
        return 0;
    }

    public static boolean isMainProcess(android.content.Context p0, String p1) {
        String p0 = p0.getPackageName();
        boolean p0 = p0.equals(p1);
        return p0;
    }

}