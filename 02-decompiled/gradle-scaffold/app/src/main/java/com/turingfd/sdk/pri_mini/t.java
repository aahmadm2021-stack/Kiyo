package com.turingfd.sdk.pri_mini;

import java.lang.reflect.Field;

public abstract class t {
    public static Object a(Class cls, String str, Object obj) {
        Field declaredField;
        try {
            declaredField = cls.getDeclaredField(str);
            if (declaredField == null) {
                declaredField = null;
            } else {
                declaredField.setAccessible(true);
            }
        } catch (Throwable unused) {
        }
        if (declaredField == null) {
            return null;
        }
        try {
            return declaredField.get(obj);
        } catch (Throwable unused2) {
            return null;
        }
    }
}