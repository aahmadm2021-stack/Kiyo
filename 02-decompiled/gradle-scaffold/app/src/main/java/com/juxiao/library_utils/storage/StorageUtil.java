package com.juxiao.library_utils.storage;

import android.os.Environment;
import android.text.TextUtils;
import java.io.File;

// Source file: SourceFile
public class StorageUtil {
    public static final long K;
    public static final long M;
    public static final long THRESHOLD_MIN_SPCAE;
    private static final long THRESHOLD_WARNING_SPACE;
    private static boolean isInitSuccess;

    public StorageUtil() {
        super();
    }

    public static void checkValid() {
        ExternalStorage v0 = ExternalStorage.getInstance();
        v0.checkStorageValid();
    }

    public static String getDirectoryByDirType(com.juxiao.library_utils.storage.StorageType p0) {
        ExternalStorage v0 = ExternalStorage.getInstance();
        String p0 = v0.getDirectoryByDirType(p0);
        return p0;
    }

    public static String getReadPath(String p0, com.juxiao.library_utils.storage.StorageType p1) {
        ExternalStorage v0 = ExternalStorage.getInstance();
        String p0 = v0.getReadPath(p0, p1);
        return p0;
    }

    public static String getSystemImagePath() {
        File v0 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        String v0 = v0.getAbsolutePath();
        StringBuilder v1 = new StringBuilder();
        v1.append(v0);
        v1.append("/nim/");
        String v0 = v1.toString();
        return v0;
    }

    public static String getWritePath(android.content.Context p0, String p1, com.juxiao.library_utils.storage.StorageType p2) {
        String p0 = StorageUtil.getWritePath(p0, p1, p2, 1);
        return p0;
    }

    private static String getWritePath(android.content.Context p0, String p1, com.juxiao.library_utils.storage.StorageType p2, boolean p3) {
        ExternalStorage p0 = ExternalStorage.getInstance();
        String p0 = p0.getWritePath(p1, p2);
        boolean p1 = TextUtils.isEmpty(p0);
        if (p1 != 0) {
            return 0;
        }
        File p1 = new File(0);
        File p1 = p1.getParentFile();
        if (p1 != 0) {
            boolean p2 = p1.exists();
            if (p2 == 0) {
                p1.mkdirs();
            }
        }
        return 0;
    }

    public static String getWritePath(String p0, com.juxiao.library_utils.storage.StorageType p1) {
        String p0 = StorageUtil.getWritePath(0, p0, p1, 0);
        return p0;
    }

    public static boolean hasEnoughSpaceForWrite(android.content.Context p0, com.juxiao.library_utils.storage.StorageType p1, boolean p2) {
        ExternalStorage p0 = ExternalStorage.getInstance();
        boolean p0 = p0.isSdkStorageReady();
        if (p0 == 0) {
            return 0;
        }
        ExternalStorage p0 = ExternalStorage.getInstance();
        long v0 = p0.getAvailableExternalSize();
        long p0 = p1.getStorageMinSize();
        if (Double.compare(v0, p0) < 0) {
            return 0;
        }
        return 1;
    }

    public static void init(android.content.Context p0, String p1) {
        ExternalStorage v0 = ExternalStorage.getInstance();
        v0.init(p0, p1);
        StorageUtil.isInitSuccess = 1;
    }

    public static boolean isExternalStorageExist() {
        ExternalStorage v0 = ExternalStorage.getInstance();
        boolean v0 = v0.isSdkStorageReady();
        return v0;
    }

    public static boolean isInvalidVideoFile(String p0) {
        String v0 = p0.toLowerCase();
        boolean v0 = v0.endsWith(".3gp");
        if (v0 == 0) {
            String p0 = p0.toLowerCase();
            boolean p0 = p0.endsWith(".mp4");
            if (p0 != 0) {
            } else {
            } else {
            }
            return 1;
        }
    }

    public static boolean isIsInitSuccess() {
        return StorageUtil.isInitSuccess;
    }

}