package org.bson.json;

import ic.a;
import org.bson.f;

// Source file: SourceFile
class c implements org.bson.json.a {
    c() {
        super();
    }

    public void a(Object p0, org.bson.json.s0 p1) {
        this.b(((f) p0), p1);
    }

    public void b(org.bson.f p0, org.bson.json.s0 p1) {
        p1.j();
        p1.d("$binary");
        byte[] v0 = p0.g();
        String v0 = a.c(v0);
        p1.a("base64", v0);
        byte p0 = p0.h();
        Byte p0 = Byte.valueOf(p0);
        new Object[][1][0] = p0;
        String p0 = String.format("%02X", new Object[][1]);
        p1.a("subType", p0);
        p1.c();
        p1.c();
    }

}