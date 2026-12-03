package org.bson.codecs;

import java.math.BigDecimal;
import org.bson.a0;
import org.bson.h0;
import org.bson.types.Decimal128;

// Source file: SourceFile
public final class d implements org.bson.codecs.l0 {
    public d() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((BigDecimal) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        BigDecimal p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return BigDecimal.class;
    }

    public java.math.BigDecimal d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        Decimal128 p0 = p0.k();
        BigDecimal p0 = p0.bigDecimalValue();
        return p0;
    }

    public void e(org.bson.h0 p0, java.math.BigDecimal p1, org.bson.codecs.u0 p2) {
        Decimal128 p2 = new Decimal128(p1);
        p0.V0(p2);
    }

}