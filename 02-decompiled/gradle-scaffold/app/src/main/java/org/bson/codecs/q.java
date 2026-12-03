package org.bson.codecs;

import org.bson.a0;
import org.bson.h0;
import org.bson.s;

// Source file: SourceFile
public class q implements org.bson.codecs.l0 {
    public q() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((s) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        s p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return s.class;
    }

    public org.bson.s d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        long v0 = p0.h();
        s p1 = new s(v0, v1);
        return p1;
    }

    public void e(org.bson.h0 p0, org.bson.s p1, org.bson.codecs.u0 p2) {
        long p1 = p1.g();
        p0.writeInt64(p1, p2);
    }

}