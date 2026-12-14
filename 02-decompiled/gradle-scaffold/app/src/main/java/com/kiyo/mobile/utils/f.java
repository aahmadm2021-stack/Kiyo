package com.kiyo.mobile.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.os.storage.StorageManager;
import android.text.TextUtils;
import android.text.format.Formatter;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.File;

public abstract class f {
    public static String a(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        long j = memoryInfo.totalMem;
        return "可用/总共：" + Formatter.formatFileSize(context, memoryInfo.availMem) + RemoteSettings.FORWARD_SLASH_STRING + Formatter.formatFileSize(context, j);
    }

    public static String b(Context context, int i2) {
        String strC = c(context, i2);
        if (d() && !TextUtils.isEmpty(strC) && strC != null) {
            try {
                StatFs statFs = new StatFs(new File(strC).getPath());
                long blockCountLong = statFs.getBlockCountLong();
                long blockSizeLong = statFs.getBlockSizeLong();
                return "可用/总共：" + Formatter.formatFileSize(context, statFs.getAvailableBlocksLong() * blockSizeLong) + RemoteSettings.FORWARD_SLASH_STRING + Formatter.formatFileSize(context, blockCountLong * blockSizeLong);
            } catch (Exception unused) {
            }
        }
        return "无外置SD卡";
    }

    public static String c(Context context, int i2) {
        StorageManager storageManager = (StorageManager) context.getSystemService("storage");
        try {
            String[] strArr = (String[]) storageManager.getClass().getMethod("getVolumePaths", new Class[0]).invoke(storageManager, new Object[0]);
            if (i2 == 0) {
                return strArr[i2];
            }
            if (i2 == 1 && strArr.length > 1) {
                return strArr[i2];
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static boolean d() {
        try {
            return Environment.getExternalStorageState().equals("mounted");
        } catch (Exception unused) {
            return false;
        }
    }
}