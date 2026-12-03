package org.bson;

import java.util.Iterator;
import java.util.List;
import org.bson.util.b;

// Source file: SourceFile
public abstract class a {
    private static final int[] a;
    private static volatile boolean b;
    private static final org.bson.util.b c;
    private static final org.bson.util.b d;

    static {
        a.a = new int[][65535];
        new int[][65535][103] = 256;
        new int[][65535][105] = 2;
        new int[][65535][109] = 8;
        new int[][65535][115] = 32;
        new int[][65535][99] = 128;
        new int[][65535][120] = 4;
        new int[][65535][100] = 1;
        new int[][65535][116] = 16;
        new int[][65535][117] = 64;
        b v0 = new b();
        a.c = v0;
        b v0 = new b();
        a.d = v0;
    }

    public static Object a(Object p0) {
        boolean v0 = a.b();
        if (v0 != 0) {
            if (p0 != 0) {
                int v1 = a.c.d();
                if (v1 == 0) {
                } else {
                    Class v1 = p0.getClass();
                    Object v0 = a.c.b(v1);
                    if (((List) v0) != 0) {
                        Iterator v0 = ((List) v0).iterator();
                        boolean v2 = v0.hasNext();
                        if (v2 != 0) {
                            Object v1 = v0.next();
                            Object v1 = ((p0) v1).transform(p0);
                            // loop back -> :goto_22
                        }
                    }
                }
            }
        }
        return v1;
    }

    public static boolean b() {
        return a.b;
    }

    public static String c(int p0) {
        StringBuilder v0 = new StringBuilder();
        if (0 < a.a.length) {
            if ((a.a[0] & p0) > 0) {
                v0.append(((char) 0));
            }
            // loop back -> :goto_6
        }
        if ((p0 - a.a[0]) <= 0) {
            String p0 = v0.toString();
            return p0;
        }
        IllegalArgumentException p0 = new IllegalArgumentException("Some flags could not be recognized.");
        throw p0;
    }

}