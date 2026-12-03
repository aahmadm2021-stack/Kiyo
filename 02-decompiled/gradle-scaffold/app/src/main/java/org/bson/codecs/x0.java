package org.bson.codecs;

import org.bson.h0;

// Source file: SourceFile
public class x0 implements org.bson.codecs.l0 {
    public x0() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((Integer) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        Integer p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return Integer.class;
    }

    public Integer d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        int p0 = b1.b(p0);
        Integer p0 = Integer.valueOf(p0);
        return p0;
    }

    public void e(org.bson.h0 p0, Integer p1, org.bson.codecs.u0 p2) {
        int p1 = p1.intValue();
        p0.writeInt32(p1);
    }

}