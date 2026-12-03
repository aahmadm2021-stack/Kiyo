package org.bson.codecs;

import org.bson.a0;
import org.bson.c0;
import org.bson.h0;

// Source file: SourceFile
public class y implements org.bson.codecs.l0 {
    public y() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((c0) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        c0 p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return c0.class;
    }

    public org.bson.c0 d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        String p0 = p0.readString();
        c0 p1 = new c0(p0);
        return p1;
    }

    public void e(org.bson.h0 p0, org.bson.c0 p1, org.bson.codecs.u0 p2) {
        String p1 = p1.g();
        p0.writeString(p1);
    }

}