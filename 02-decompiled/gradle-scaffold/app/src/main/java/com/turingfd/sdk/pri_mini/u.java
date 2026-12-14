package com.turingfd.sdk.pri_mini;

import android.text.TextUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.slf4j.Marker;

public abstract class u {
    public static HashMap a = new HashMap();
    public static HashMap b = new HashMap();
    public static HashMap c = new HashMap();

    public static Object a(Class cls, String str, Object obj) {
        Field declaredField;
        if (cls == null) {
            declaredField = null;
        } else {
            try {
                try {
                    HashMap map = (HashMap) b.get(cls);
                    if (map == null) {
                        map = new HashMap();
                        b.put(cls, map);
                    }
                    declaredField = (Field) map.get(str);
                    if (declaredField == null) {
                        declaredField = cls.getDeclaredField(str);
                    }
                    if (declaredField == null) {
                        declaredField = null;
                    } else {
                        declaredField.setAccessible(true);
                        map.put(str, declaredField);
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            } catch (Throwable th3) {
                th3.printStackTrace();
                return null;
            }
        }
        if (declaredField == null) {
            return null;
        }
        return declaredField.get(obj);
    }

    public static Object b(String str, String str2) {
        Class cls;
        try {
            try {
                cls = (Class) a.get(str);
                if (cls == null) {
                    cls = Class.forName(str);
                }
                a.put(str, cls);
            } catch (Throwable th2) {
                th2.printStackTrace();
                cls = null;
            }
            return a(cls, str2, null);
        } catch (Throwable th3) {
            th3.printStackTrace();
            return null;
        }
    }

    public static Method c(Class cls, String str, Class... clsArr) {
        if (cls != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    StringBuffer stringBuffer = new StringBuffer(str);
                    if (clsArr != null) {
                        for (Class cls2 : clsArr) {
                            stringBuffer.append(Marker.ANY_NON_NULL_MARKER);
                            stringBuffer.append(cls2.getName());
                        }
                    }
                    String string = stringBuffer.toString();
                    HashMap map = (HashMap) c.get(cls);
                    if (map == null) {
                        map = new HashMap();
                        c.put(cls, map);
                    }
                    Method declaredMethod = (Method) map.get(string);
                    if (declaredMethod == null) {
                        declaredMethod = cls.getDeclaredMethod(str, clsArr);
                    }
                    if (declaredMethod == null) {
                        return null;
                    }
                    declaredMethod.setAccessible(true);
                    map.put(string, declaredMethod);
                    return declaredMethod;
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return null;
    }
}