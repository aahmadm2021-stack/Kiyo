package org.bson.codecs;

import hc.c;
import org.bson.BsonType;
import org.bson.a0;
import org.bson.g0;

// Source file: SourceFile
public class e0 implements org.bson.codecs.l0 {
    private final hc.c a;

    public e0(hc.c p0) {
        super();
        this.a = p0;
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((g0) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        g0 p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return g0.class;
    }

    public org.bson.g0 d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        BsonType v1 = p0.X0();
        Class v1 = f0.e(v1);
        l0 v0 = this.a.get(v1);
        Object p0 = v0.b(p0, p1);
        return ((g0) p0);
    }

    public void e(org.bson.h0 p0, org.bson.g0 p1, org.bson.codecs.u0 p2) {
        Class v1 = p1.getClass();
        l0 v0 = this.a.get(v1);
        p2.b(v0, p0, p1);
    }

}