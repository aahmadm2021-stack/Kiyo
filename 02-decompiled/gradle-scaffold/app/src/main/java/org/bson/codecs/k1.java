package org.bson.codecs;

import java.util.HashMap;
import java.util.Map;

// Source file: SourceFile
public class k1 implements hc.a {
    private final java.util.Map a;

    public k1() {
        super();
        HashMap v0 = new HashMap();
        this.a = v0;
        this.c();
    }

    private void b(org.bson.codecs.l0 p0) {
        Class v1 = p0.c();
        this.a.put(v1, p0);
    }

    private void c() {
        e v0 = new e();
        this.b(v0);
        f v0 = new f();
        this.b(v0);
        m0 v0 = new m0();
        this.b(v0);
        s0 v0 = new s0();
        this.b(v0);
        x0 v0 = new x0();
        this.b(v0);
        y0 v0 = new y0();
        this.b(v0);
        a1 v0 = new a1();
        this.b(v0);
        z0 v0 = new z0();
        this.b(v0);
        j0 v0 = new j0();
        this.b(v0);
        n0 v0 = new n0();
        this.b(v0);
        d v0 = new d();
        this.b(v0);
        c1 v0 = new c1();
        this.b(v0);
        i0 v0 = new i0();
        this.b(v0);
        h1 v0 = new h1();
        this.b(v0);
        i1 v0 = new i1();
        this.b(v0);
        e1 v0 = new e1();
        this.b(v0);
        h0 v0 = new h0();
        this.b(v0);
        PatternCodec v0 = new PatternCodec();
        this.b(v0);
        g1 v0 = new g1();
        this.b(v0);
        g0 v0 = new g0();
        this.b(v0);
        v0 v0 = new v0();
        this.b(v0);
        a v0 = new a();
        this.b(v0);
        b v0 = new b();
        this.b(v0);
        c v0 = new c();
        this.b(v0);
    }

    public org.bson.codecs.l0 a(Class p0, hc.c p1) {
        Object p0 = this.a.get(p0);
        return ((l0) p0);
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return 1;
        }
        if (p0 != 0) {
            Class v1 = this.getClass();
            Class p0 = p0.getClass();
            if (v1 != p0) {
            } else {
                return 1;
            }
        }
        return 0;
    }

    public int hashCode() {
        return 0;
    }

}