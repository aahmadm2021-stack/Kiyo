package com.coloros.ocs.base.internal.safeparcel;

import android.os.Parcel;

// Source file: SourceFile
public abstract class a {
    public static int a(android.os.Parcel p0, int p1) {
        a.c(p0, p1);
        int p0 = p0.readInt();
        return p0;
    }

    public static int b(android.os.Parcel p0, int p1) {
        if ((p1 & -65536) != -65536) {
            return ((p1 >> 16) & 65535);
        }
        int p0 = ((p1 >> 16) & 65535).readInt();
        return p0;
    }

    private static void c(android.os.Parcel p0, int p1) {
        int p0 = a.b(p0, p1);
        if (p0 == 4) {
            return;
        }
        StringBuilder v0 = new StringBuilder("Expected size 4 got ");
        v0.append(p0);
        v0.append(" (0x");
        String p0 = Integer.toHexString(p0);
        v0.append(p0);
        v0.append(")");
        String p0 = v0.toString();
        a$a p1 = new a$a(p0);
        throw p1;
    }

    // === Inner / Anonymous Class: a$a ===
    // Source file: SourceFile
    public final class a$a extends RuntimeException {
        public a$a(String p0) {
            super(p0);
        }

    }
}
