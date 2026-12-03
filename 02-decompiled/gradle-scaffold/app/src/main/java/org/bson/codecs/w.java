package org.bson.codecs;

import org.bson.a0;
import org.bson.h0;
import org.bson.types.ObjectId;
import org.bson.z;

// Source file: SourceFile
public class w implements org.bson.codecs.l0 {
    public w() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((z) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        z p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return z.class;
    }

    public org.bson.z d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        ObjectId p0 = p0.d();
        z p1 = new z(p0);
        return p1;
    }

    public void e(org.bson.h0 p0, org.bson.z p1, org.bson.codecs.u0 p2) {
        ObjectId p1 = p1.g();
        p0.I(p1);
    }

}