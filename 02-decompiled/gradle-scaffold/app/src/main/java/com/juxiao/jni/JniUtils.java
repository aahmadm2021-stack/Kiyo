package com.juxiao.jni;

import android.content.Context;

public abstract class JniUtils {
    static {
        System.loadLibrary("kiyoandroid");
    }

    public static String a(Context context, String str) {
        return a.a(str, getAk(context), getAkIv(context));
    }

    public static String b(Context context, String str) {
        return a.b(str, getAk(context), getAkIv(context));
    }

    public static native String getAk(Object obj);

    public static native String getAkIv(Object obj);

    public static native String getDk(Object obj);
}