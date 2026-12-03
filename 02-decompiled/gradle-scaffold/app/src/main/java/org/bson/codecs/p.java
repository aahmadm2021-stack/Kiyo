package org.bson.codecs;

import org.bson.a0;
import org.bson.h0;
import org.bson.r;

// Source file: SourceFile
public class p implements org.bson.codecs.l0 {
    public p() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((r) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        r p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return r.class;
    }

    public org.bson.r d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        int p0 = p0.g();
        r p1 = new r(p0);
        return p1;
    }

    public void e(org.bson.h0 p0, org.bson.r p1, org.bson.codecs.u0 p2) {
        int p1 = p1.g();
        p0.writeInt32(p1);
    }

}