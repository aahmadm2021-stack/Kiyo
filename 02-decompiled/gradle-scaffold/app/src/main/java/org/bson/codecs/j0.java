package org.bson.codecs;

import org.bson.a0;
import org.bson.h0;
import org.bson.types.Code;

// Source file: SourceFile
public class j0 implements org.bson.codecs.l0 {
    public j0() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((Code) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        Code p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return Code.class;
    }

    public org.bson.types.Code d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        String p0 = p0.p0();
        Code p1 = new Code(p0);
        return p1;
    }

    public void e(org.bson.h0 p0, org.bson.types.Code p1, org.bson.codecs.u0 p2) {
        String p1 = p1.getCode();
        p0.j0(p1);
    }

}