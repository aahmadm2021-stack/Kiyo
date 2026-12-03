package org.bson.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;

// Source file: SourceFile
abstract class a {
    private static final java.util.concurrent.ConcurrentMap a;

    static {
        d v0 = d.j();
        a.a = v0;
    }

    private static java.util.List a(Class p0) {
        ArrayList v0 = new ArrayList();
        v0.add(Object.class);
        a.b(p0, v0);
        Collections.reverse(v0);
        ArrayList p0 = new ArrayList(v0);
        List p0 = Collections.unmodifiableList(p0);
        return p0;
    }

    private static void b(Class p0, java.util.List p1) {
        if (p0 != 0) {
            if (p0 == Object.class) {
            } else {
                Class[] v0 = p0.getInterfaces();
                if ((v0.length + -1) >= 0) {
                    a.b(v0[(v0.length + -1)], p1);
                    // loop back -> :goto_e
                }
                Class v0 = p0.getSuperclass();
                a.b(v0, p1);
                boolean v0 = p1.contains(p0);
                if (v0 == 0) {
                    p1.add(p0);
                }
            }
        }
    }

    public static java.util.List c(Class p0) {
        ConcurrentMap v0 = a.d();
        Object v1 = v0.get(p0);
        if (((List) v1) != 0) {
            return ((List) v1);
        }
        List v1 = a.a(p0);
        v0.putIfAbsent(p0, v1);
        // loop back -> :goto_4
    }

    private static java.util.concurrent.ConcurrentMap d() {
        return a.a;
    }

}