package com.juxiao.kiyo;

// Source file: SourceFile
public abstract class JniUtils {
    static {
        System.loadLibrary("ndklib-kiyo");
    }

    public static String a(android.content.Context p0, String p1) {
        String v0 = JniUtils.getAk(p0);
        String p0 = JniUtils.getAkIv(p0);
        String p0 = a.a(p1, v0, p0);
        return p0;
    }

    public static String b(android.content.Context p0, String p1) {
        String v0 = JniUtils.getAk(p0);
        String p0 = JniUtils.getAkIv(p0);
        String p0 = a.b(p1, v0, p0);
        return p0;
    }

    public static native String getAk(Object p0);

    public static native String getAkIv(Object p0);

    public static native String getDk(Object p0);

}