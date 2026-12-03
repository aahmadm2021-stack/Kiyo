package org.bson.codecs;

import org.bson.a0;
import org.bson.h0;
import org.bson.k;

// Source file: SourceFile
public class k implements org.bson.codecs.l0 {
    public k() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((k) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        k p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return k.class;
    }

    public org.bson.k d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        long v0 = p0.O();
        k p1 = new k(v0, v1);
        return p1;
    }

    public void e(org.bson.h0 p0, org.bson.k p1, org.bson.codecs.u0 p2) {
        long p1 = p1.g();
        p0.q0(p1, p2);
    }

}