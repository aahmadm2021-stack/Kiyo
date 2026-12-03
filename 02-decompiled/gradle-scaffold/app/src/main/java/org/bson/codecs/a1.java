package org.bson.codecs;

import org.bson.a0;
import org.bson.h0;
import org.bson.types.MinKey;

// Source file: SourceFile
public class a1 implements org.bson.codecs.l0 {
    public a1() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((MinKey) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        MinKey p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return MinKey.class;
    }

    public org.bson.types.MinKey d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        p0.x();
        MinKey p0 = new MinKey();
        return p0;
    }

    public void e(org.bson.h0 p0, org.bson.types.MinKey p1, org.bson.codecs.u0 p2) {
        p0.W();
    }

}