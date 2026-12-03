package org.bson.codecs;

import org.bson.a0;
import org.bson.h0;
import org.bson.types.ObjectId;

// Source file: SourceFile
public class c1 implements org.bson.codecs.l0 {
    public c1() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((ObjectId) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        ObjectId p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return ObjectId.class;
    }

    public org.bson.types.ObjectId d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        ObjectId p0 = p0.d();
        return p0;
    }

    public void e(org.bson.h0 p0, org.bson.types.ObjectId p1, org.bson.codecs.u0 p2) {
        p0.I(p1);
    }

}