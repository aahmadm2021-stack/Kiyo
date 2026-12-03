package com.jph.takephoto.uitl;

import android.content.Context;
import android.util.Log;
import java.io.File;

// Source file: SourceFile
public class TFileUtils {
    private static String DEFAULT_DISK_CACHE_DIR;
    private static final String TAG;

    static {
        return;
    }

    public TFileUtils() {
        super();
    }

    public static void delete(String p0) {
        if (p0 == 0) {
            return;
        }
        try {
            File v0 = new File(p0);
            boolean p0 = v0.delete();
            if (p0 == 0) {
                v0.deleteOnExit();
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static java.io.File getPhotoCacheDir(android.content.Context p0, java.io.File p1) {
        File p0 = p0.getCacheDir();
        if (p0 != 0) {
            File v0 = new File(p0, TFileUtils.DEFAULT_DISK_CACHE_DIR);
            boolean p0 = v0.mkdirs();
            if (p0 == 0) {
                boolean p0 = v0.exists();
                if (p0 != 0) {
                    boolean p0 = v0.isDirectory();
                    if (p0 == 0) {
                        return p1;
                    }
                    String p1 = p1.getName();
                    File p0 = new File(v0, p1);
                    return p0;
                    Log.isLoggable("TFileUtils", 6);
                    return p1;
                }
            }
        }
    }

}