package org.bson.util;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

// Source file: SourceFile
public class b {
    private final java.util.Map a;
    private final java.util.Map b;

    public b() {
        super();
        d v0 = d.j();
        this.a = v0;
        b$b v0 = new b$b(this, 0);
        Map v0 = c.b(v0);
        this.b = v0;
    }

    static java.util.Map a(org.bson.util.b p0) {
        return p0.a;
    }

    public static java.util.List c(Class p0) {
        List p0 = a.c(p0);
        return p0;
    }

    public Object b(Object p0) {
        Object p0 = this.b.get(p0);
        return p0;
    }

    public int d() {
        int v0 = this.a.size();
        return v0;
    }

    // === Inner / Anonymous Class: b$a ===
    // Source file: SourceFile
    abstract class b$a {
    }

    // === Inner / Anonymous Class: b$b ===
    // Source file: SourceFile
    final class b$b implements org.bson.util.e {
        final org.bson.util.b a;

        private b$b(org.bson.util.b p0) {
            this.a = p0;
            super();
        }

        b$b(org.bson.util.b p0, org.bson.util.b$a p1) {
            super(p0);
        }

        public Object a(Class p0) {
            List p0 = b.c(p0);
            Iterator p0 = p0.iterator();
            boolean v0 = p0.hasNext();
            if (v0 != 0) {
                Object v0 = p0.next();
                Map v1 = b.a(this.a);
                Object v0 = v1.get(((Class) v0));
                if (v0 == 0) { /* -> :cond_8 */ }
                return v0;
            }
            return 0;
        }

        public Object apply(Object p0) {
            Object p0 = this.a(((Class) p0));
            return p0;
        }

    }
}
