package org.bson.codecs;

import org.bson.a0;
import org.bson.h0;
import org.bson.types.Decimal128;

// Source file: SourceFile
public final class n0 implements org.bson.codecs.l0 {
    public n0() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((Decimal128) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        Decimal128 p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return Decimal128.class;
    }

    public org.bson.types.Decimal128 d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        Decimal128 p0 = p0.k();
        return p0;
    }

    public void e(org.bson.h0 p0, org.bson.types.Decimal128 p1, org.bson.codecs.u0 p2) {
        p0.V0(p1);
    }

}