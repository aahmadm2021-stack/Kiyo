package org.bson.codecs;

import org.bson.a0;
import org.bson.h0;
import org.bson.types.MaxKey;

// Source file: SourceFile
public class z0 implements org.bson.codecs.l0 {
    public z0() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((MaxKey) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        MaxKey p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return MaxKey.class;
    }

    public org.bson.types.MaxKey d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        p0.b0();
        MaxKey p0 = new MaxKey();
        return p0;
    }

    public void e(org.bson.h0 p0, org.bson.types.MaxKey p1, org.bson.codecs.u0 p2) {
        p0.l();
    }

}