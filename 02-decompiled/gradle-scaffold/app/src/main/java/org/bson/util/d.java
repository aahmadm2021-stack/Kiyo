package org.bson.util;

import java.util.HashMap;

// Source file: SourceFile
abstract class d extends org.bson.util.AbstractCopyOnWriteMap {
    protected d(java.util.Map p0, org.bson.util.AbstractCopyOnWriteMap$View$Type p1) {
        super(p0, p1);
    }

    public static org.bson.util.d$a i() {
        d$a v0 = new d$a();
        return v0;
    }

    public static org.bson.util.d j() {
        d$a v0 = d.i();
        d v0 = v0.a();
        return v0;
    }

    // === Inner / Anonymous Class: d$a ===
    // Source file: SourceFile
    public class d$a {
        private org.bson.util.AbstractCopyOnWriteMap$View$Type a;
        private final java.util.Map b;

        d$a() {
            super();
            this.a = AbstractCopyOnWriteMap$View$Type.STABLE;
            HashMap v0 = new HashMap();
            this.b = v0;
        }

        public org.bson.util.d a() {
            d$b v0 = new d$b(this.b, this.a);
            return v0;
        }

    }

    // === Inner / Anonymous Class: d$b ===
    // Source file: SourceFile
    class d$b extends org.bson.util.d {
        d$b(java.util.Map p0, org.bson.util.AbstractCopyOnWriteMap$View$Type p1) {
            super(p0, p1);
        }

        public java.util.Map f(java.util.Map p0) {
            HashMap v0 = new HashMap(p0);
            return v0;
        }

    }
}
