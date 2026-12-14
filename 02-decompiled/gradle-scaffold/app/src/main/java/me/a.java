package me;

import android.util.Log;

public final class a implements c {
    private String a(String str) {
        return str == null ? "" : str;
    }

    private void b(int i, String str, String str2, Throwable th) {
        int iMin;
        String strA = a(str);
        if (str2 == null) {
            str2 = "";
        }
        if (th != null) {
            str2 = str2 + "\n" + Log.getStackTraceString(th);
        }
        if (4000 >= str2.length()) {
            Log.println(i, strA, str2);
            return;
        }
        int length = str2.length();
        int i6 = 0;
        while (i6 < length) {
            int iIndexOf = str2.indexOf(10, i6);
            if (-1 == iIndexOf) {
                iIndexOf = length;
            }
            while (true) {
                iMin = Math.min(iIndexOf, i6 + 4000);
                Log.println(i, strA, str2.substring(i6, iMin));
                if (iMin >= iIndexOf) {
                    break;
                } else {
                    i6 = iMin;
                }
            }
            i6 = iMin + 1;
        }
    }

    @Override // me.c
    public void println(int i, String str, String str2, Throwable th) {
        if (i == 2 || i == 3 || i == 4 || i == 5 || i == 6) {
            b(i, str, str2, th);
        }
    }
}