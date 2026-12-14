package com.turingfd.sdk.pri_mini;

import android.content.Context;
import android.content.pm.Signature;

public abstract class y {
    public static Signature[] a(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 64).signatures;
        } catch (Throwable unused) {
            return null;
        }
    }
}