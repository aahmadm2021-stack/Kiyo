package org.bson.codecs;

import org.bson.a0;
import org.bson.h0;
import org.bson.p;

// Source file: SourceFile
public class o implements org.bson.codecs.l0 {
    public o() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((p) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        p p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return p.class;
    }

    public org.bson.p d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        double v0 = p0.readDouble();
        p p1 = new p(v0, v1);
        return p1;
    }

    public void e(org.bson.h0 p0, org.bson.p p1, org.bson.codecs.u0 p2) {
        double p1 = p1.h();
        p0.writeDouble(p1, p2);
    }

}