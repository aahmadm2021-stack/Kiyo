package org.bson.codecs;

import org.bson.a0;
import org.bson.h0;
import org.bson.m;
import org.bson.types.Decimal128;

// Source file: SourceFile
public class l implements org.bson.codecs.l0 {
    public l() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((m) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        m p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return m.class;
    }

    public org.bson.m d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        Decimal128 p0 = p0.k();
        m p1 = new m(p0);
        return p1;
    }

    public void e(org.bson.h0 p0, org.bson.m p1, org.bson.codecs.u0 p2) {
        Decimal128 p1 = p1.e();
        p0.V0(p1);
    }

}