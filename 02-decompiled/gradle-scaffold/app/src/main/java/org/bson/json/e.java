package org.bson.json;

import org.bson.types.Decimal128;

// Source file: SourceFile
class e implements org.bson.json.a {
    e() {
        super();
    }

    public void a(Object p0, org.bson.json.s0 p1) {
        this.b(((Decimal128) p0), p1);
    }

    public void b(org.bson.types.Decimal128 p0, org.bson.json.s0 p1) {
        p1.j();
        p1.b("$numberDecimal");
        String p0 = p0.toString();
        p1.writeString(p0);
        p1.c();
    }

}