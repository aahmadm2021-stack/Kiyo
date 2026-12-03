package org.bson.codecs;

import org.bson.a0;
import org.bson.f;
import org.bson.h0;

// Source file: SourceFile
public class g0 implements org.bson.codecs.l0 {
    public g0() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((byte[]) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        byte[] p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return byte[].class;
    }

    public byte[] d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        f p0 = p0.j();
        byte[] p0 = p0.g();
        return p0;
    }

    public void e(org.bson.h0 p0, byte[] p1, org.bson.codecs.u0 p2) {
        f p2 = new f(p1);
        p0.n(p2);
    }

}