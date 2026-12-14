package com.turingfd.sdk.pri_mini;

import android.text.TextUtils;
import com.tongdaxing.xchat_framework.coremanager.CoreError;
import java.util.HashMap;
import java.util.Locale;

public abstract class q {

    public static class a {
        public int a;
        public int b;
        public int c;
        public String d;
        public int e;

        public a(int i, int i2, String str, int i3, String str2, int i4) {
            this.a = i;
            this.b = i2;
            this.d = str;
            this.c = i3;
            this.e = i4;
        }

        public String toString() {
            return "" + String.format("% 6d", new Object[]{Integer.valueOf(this.a)}) + "    " + String.format("% 6d", new Object[]{Integer.valueOf(this.b)}) + "    " + String.format("% 6d", new Object[]{Integer.valueOf(this.c)}) + "    " + this.d;
        }
    }

    public static int a(byte[] bArr, int i, char c) {
        int i2 = i - 1;
        while (true) {
            int i3 = i2 + 1;
            if (i2 >= bArr.length) {
                return 0;
            }
            if (i3 == bArr.length || bArr[i3] == c) {
                return i3;
            }
            i2 = i3;
        }
    }

    public static String b(int i) {
        byte[] bArrD;
        try {
            Locale locale = Locale.SIMPLIFIED_CHINESE;
            byte[] bArrD2 = f.d(String.format(locale, "/proc/%d/cmdline", new Object[]{Integer.valueOf(i)}), 100);
            String str = bArrD2 != null ? new String(bArrD2, 0, a(bArrD2, 0, (char) 0)) : "";
            if (!TextUtils.isEmpty(str) || (bArrD = f.d(String.format(locale, "/proc/%d/status", new Object[]{Integer.valueOf(i)}), CoreError.INVALID_IDENTIFYING_CODE)) == null) {
                return str;
            }
            int iA = a(bArrD, 7, '\n');
            return iA == 0 ? "" : new String(bArrD, 6, iA - 6);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return "";
        }
    }

    public static a c(int i) {
        String strB;
        int i2;
        int i3;
        int i4;
        String str;
        try {
            strB = b(i);
            try {
                String str2 = i != -1 ? new String(f.c(String.format(Locale.SIMPLIFIED_CHINESE, "/proc/%d/status", new Object[]{Integer.valueOf(i)}))) : new String(f.c(String.format(Locale.SIMPLIFIED_CHINESE, "/proc/self/status", new Object[0])));
                HashMap map = new HashMap();
                for (String str3 : str2.split("\n")) {
                    String[] strArrSplit = str3.split(":");
                    if (strArrSplit.length >= 2) {
                        map.put(strArrSplit[0].trim(), strArrSplit[1].trim());
                    }
                }
                i3 = Integer.parseInt((String) map.get("PPid"));
                try {
                    i2 = Integer.parseInt(((String) map.get("Uid")).split("\\s+")[0]);
                    try {
                        i4 = Integer.parseInt((String) map.get("TracerPid"));
                    } catch (Throwable unused) {
                        i4 = -1;
                    }
                } catch (Throwable unused2) {
                    i2 = -1;
                }
            } catch (Throwable unused3) {
                i2 = -1;
                i3 = -1;
                i4 = -1;
                str = strB;
                int i5 = i2;
                int i6 = i3;
                if (str != null) {
                }
                return null;
            }
        } catch (Throwable unused4) {
            strB = null;
        }
        str = strB;
        int i7 = i2;
        int i8 = i3;
        if (str != null || i8 == -1 || i7 == -1) {
            return null;
        }
        return new a(i, i8, str, i7, null, i4);
    }
}