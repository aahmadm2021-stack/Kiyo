package com.kiyo.mobile.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.os.storage.StorageManager;
import android.text.TextUtils;
import android.text.format.Formatter;
import java.io.File;
import java.lang.reflect.Method;

// Source file: SourceFile
public abstract class h {
    public static String a(android.content.Context p0) {
        Object v0 = p0.getSystemService("activity");
        ActivityManager$MemoryInfo v1 = new ActivityManager$MemoryInfo();
        ((ActivityManager) v0).getMemoryInfo(v1);
        StringBuilder v4 = new StringBuilder();
        v4.append("可用/总共：");
        String v0 = Formatter.formatFileSize(p0, v1.availMem, v1);
        v4.append(v0);
        v4.append("/");
        String p0 = Formatter.formatFileSize(p0, v1.totalMem, v3);
        v4.append(p0);
        String p0 = v4.toString();
        return p0;
    }

    public static String b(android.content.Context p0, int p1) {
        String p1 = h.c(p0, p1);
        boolean v0 = h.d();
        if (v0 != 0) {
            boolean v0 = TextUtils.isEmpty(p1);
            if (v0 == 0) {
                if (p1 == 0) {
                } else {
                    try {
                        File v0 = new File(p1);
                        String v0 = v0.getPath();
                        StatFs p1 = new StatFs(v0);
                        long v2 = p1.getBlockCountLong();
                        long v4 = p1.getBlockSizeLong();
                        long v6 = p1.getAvailableBlocksLong();
                        StringBuilder p1 = new StringBuilder();
                        p1.append("可用/总共：");
                        String v0 = Formatter.formatFileSize(p0, (v6 * v4), v7);
                        p1.append(v0);
                        p1.append("/");
                        String p0 = Formatter.formatFileSize(p0, (v2 * v4), v3);
                        p1.append(p0);
                        String p0 = p1.toString();
                    }
                    return p0;
                }
            }
        }
        catch (Exception e) {
            return "无外置SD卡";
        }
    }

    public static String c(android.content.Context p0, int p1) {
        Object p0 = p0.getSystemService("storage");
        try {
            Class v1 = ((StorageManager) p0).getClass();
            Method v1 = v1.getMethod("getVolumePaths", new Class[][0]);
            Object p0 = v1.invoke(((StorageManager) p0), new Object[][0]);
            if (p1 != 0) {
                if (p1 != 1) {
                } else {
                    if (((String[]) p0).length > 1) {
                        return ((String[]) p0)[p1];
                    }
                    return 0;
                }
                return ((String[]) p0)[p1][p1];
                catch (Exception e) {
                    e.printStackTrace();
                    return 0;
                }
            }
        }
    }

    public static boolean d() {
        try {
            String v0 = Environment.getExternalStorageState();
            boolean v0 = v0.equals("mounted");
        }
        return v0;
        catch (Exception e) {
            return 0;
        }
    }

}