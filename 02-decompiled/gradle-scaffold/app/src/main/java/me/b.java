package me;

import android.util.Log;
import java.util.Locale;

public abstract class b {

    private static int f٧٠١٠a;

    static {
        int i;
        int i6 = 7;
        int i7 = 6;
        while (true) {
            int i8 = i7;
            i = i6;
            i6 = i8;
            if (i6 < 2 || !Log.isLoggable("HTTPDNS", i6)) {
                break;
            } else {
                i7 = i6 - 1;
            }
        }
        f٧٠١٠a = i;
    }

    public static void a(c cVar) {
        d.a(cVar);
    }

    public static boolean b(int i) {
        return i >= f٧٠١٠a;
    }

    public static void c(String str, Object... objArr) {
        d(null, str, objArr);
    }

    public static void d(Throwable th, String str, Object... objArr) {
        h(3, th, str, objArr);
    }

    public static void e(String str, Object... objArr) {
        f(null, str, objArr);
    }

    public static void f(Throwable th, String str, Object... objArr) {
        h(6, th, str, objArr);
    }

    public static void g(int i) {
        f٧٠١٠a = Math.min(i, f٧٠١٠a);
    }

    private static void h(int i, Throwable th, String str, Object... objArr) {
        try {
            if (i >= f٧٠١٠a) {
                d.b(i, "HTTPDNS", String.format(Locale.US, str, objArr), th);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void i(String str, Object... objArr) {
        j(null, str, objArr);
    }

    public static void j(Throwable th, String str, Object... objArr) {
        h(2, th, str, objArr);
    }

    public static void k(String str, Object... objArr) {
        l(null, str, objArr);
    }

    public static void l(Throwable th, String str, Object... objArr) {
        h(5, th, str, objArr);
    }
}