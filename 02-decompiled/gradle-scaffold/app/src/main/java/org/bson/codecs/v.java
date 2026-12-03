package org.bson.codecs;

import org.bson.a0;
import org.bson.h0;
import org.bson.x;

// Source file: SourceFile
public class v implements org.bson.codecs.l0 {
    public v() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((x) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        x p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return x.class;
    }

    public org.bson.x d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        p0.readNull();
        return x.a;
    }

    public void e(org.bson.h0 p0, org.bson.x p1, org.bson.codecs.u0 p2) {
        p0.i();
    }

}