package org.bson.codecs;

import org.bson.a0;
import org.bson.h0;
import org.bson.j;

// Source file: SourceFile
public class i implements org.bson.codecs.l0 {
    public i() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((j) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        j p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return j.class;
    }

    public org.bson.j d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        boolean p0 = p0.readBoolean();
        j p0 = j.h(p0);
        return p0;
    }

    public void e(org.bson.h0 p0, org.bson.j p1, org.bson.codecs.u0 p2) {
        boolean p1 = p1.g();
        p0.f(p1);
    }

}