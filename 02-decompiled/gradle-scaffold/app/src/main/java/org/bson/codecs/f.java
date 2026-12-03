package org.bson.codecs;

import org.bson.a0;
import org.bson.h0;

// Source file: SourceFile
public class f implements org.bson.codecs.l0 {
    public f() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((Boolean) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        Boolean p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return Boolean.class;
    }

    public Boolean d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        boolean p0 = p0.readBoolean();
        Boolean p0 = Boolean.valueOf(p0);
        return p0;
    }

    public void e(org.bson.h0 p0, Boolean p1, org.bson.codecs.u0 p2) {
        boolean p1 = p1.booleanValue();
        p0.f(p1);
    }

}