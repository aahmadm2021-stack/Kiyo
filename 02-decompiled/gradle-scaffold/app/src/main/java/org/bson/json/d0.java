package org.bson.json;

import org.bson.b0;

// Source file: SourceFile
class d0 implements org.bson.json.a {
    d0() {
        super();
    }

    public void a(Object p0, org.bson.json.s0 p1) {
        this.b(((b0) p0), p1);
    }

    public void b(org.bson.b0 p0, org.bson.json.s0 p1) {
        p1.j();
        String v0 = p0.g();
        p1.a("$regex", v0);
        String p0 = p0.e();
        p1.a("$options", p0);
        p1.c();
    }

}