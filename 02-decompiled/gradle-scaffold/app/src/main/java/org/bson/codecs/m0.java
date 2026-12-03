package org.bson.codecs;

import java.util.Date;
import org.bson.a0;
import org.bson.h0;

// Source file: SourceFile
public class m0 implements org.bson.codecs.l0 {
    public m0() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((Date) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        Date p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return Date.class;
    }

    public java.util.Date d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        long v0 = p0.O();
        Date p1 = new Date(v0, v1);
        return p1;
    }

    public void e(org.bson.h0 p0, java.util.Date p1, org.bson.codecs.u0 p2) {
        long p1 = p1.getTime();
        p0.q0(p1, p2);
    }

}