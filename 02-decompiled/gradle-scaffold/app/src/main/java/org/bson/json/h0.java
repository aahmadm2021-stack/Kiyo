package org.bson.json;

import ic.a;
import org.bson.f;

// Source file: SourceFile
class h0 implements org.bson.json.a {
    h0() {
        super();
    }

    public void a(Object p0, org.bson.json.s0 p1) {
        this.b(((f) p0), p1);
    }

    public void b(org.bson.f p0, org.bson.json.s0 p1) {
        byte v1 = p0.h();
        String v1 = Integer.toString((v1 & 255));
        new Object[][2][0] = v1;
        byte[] p0 = p0.g();
        String p0 = a.c(p0);
        new Object[][2][1] = p0;
        String p0 = String.format("new BinData(%s, \"%s\")", new Object[][2]);
        p1.e(p0);
    }

}