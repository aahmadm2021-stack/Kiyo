package org.bson.codecs;

import org.bson.h0;

// Source file: SourceFile
public class y0 implements org.bson.codecs.l0 {
    public y0() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((Long) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        Long p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return Long.class;
    }

    public Long d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        long p0 = b1.c(p0);
        Long p0 = Long.valueOf(p0, p1);
        return p0;
    }

    public void e(org.bson.h0 p0, Long p1, org.bson.codecs.u0 p2) {
        long p1 = p1.longValue();
        p0.writeInt64(p1, p2);
    }

}