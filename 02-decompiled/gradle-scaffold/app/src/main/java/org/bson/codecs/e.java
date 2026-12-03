package org.bson.codecs;

import org.bson.a0;
import org.bson.f;
import org.bson.h0;
import org.bson.types.Binary;

// Source file: SourceFile
public class e implements org.bson.codecs.l0 {
    public e() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((Binary) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        Binary p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return Binary.class;
    }

    public org.bson.types.Binary d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        f p0 = p0.j();
        byte v0 = p0.h();
        byte[] p0 = p0.g();
        Binary p1 = new Binary(v0, p0);
        return p1;
    }

    public void e(org.bson.h0 p0, org.bson.types.Binary p1, org.bson.codecs.u0 p2) {
        byte v0 = p1.getType();
        byte[] p1 = p1.getData();
        f p2 = new f(v0, p1);
        p0.n(p2);
    }

}