package org.bson.codecs;

import org.bson.BsonDocument;
import org.bson.a0;
import org.bson.h0;
import org.bson.u;

// Source file: SourceFile
public class s implements org.bson.codecs.l0 {
    private final org.bson.codecs.l0 a;

    public s(org.bson.codecs.l0 p0) {
        super();
        this.a = p0;
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((u) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        u p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return u.class;
    }

    public org.bson.u d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        String v0 = p0.Z();
        Object p0 = this.a.b(p0, p1);
        u p1 = new u(v0, ((BsonDocument) p0));
        return p1;
    }

    public void e(org.bson.h0 p0, org.bson.u p1, org.bson.codecs.u0 p2) {
        String v0 = p1.g();
        p0.I0(v0);
        BsonDocument p1 = p1.h();
        this.a.a(p0, p1, p2);
    }

}