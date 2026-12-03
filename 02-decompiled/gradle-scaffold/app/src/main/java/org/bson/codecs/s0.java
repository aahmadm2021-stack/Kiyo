package org.bson.codecs;

import org.bson.h0;

// Source file: SourceFile
public class s0 implements org.bson.codecs.l0 {
    public s0() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((Double) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        Double p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return Double.class;
    }

    public Double d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        double p0 = b1.a(p0);
        Double p0 = Double.valueOf(p0, p1);
        return p0;
    }

    public void e(org.bson.h0 p0, Double p1, org.bson.codecs.u0 p2) {
        double p1 = p1.doubleValue();
        p0.writeDouble(p1, p2);
    }

}