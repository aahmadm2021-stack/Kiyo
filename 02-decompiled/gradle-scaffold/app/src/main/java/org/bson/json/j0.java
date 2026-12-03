package org.bson.json;

import org.bson.types.Decimal128;

// Source file: SourceFile
class j0 implements org.bson.json.a {
    j0() {
        super();
    }

    public void a(Object p0, org.bson.json.s0 p1) {
        this.b(((Decimal128) p0), p1);
    }

    public void b(org.bson.types.Decimal128 p0, org.bson.json.s0 p1) {
        String p0 = p0.toString();
        new Object[][1][0] = p0;
        String p0 = String.format("NumberDecimal(\"%s\")", new Object[][1]);
        p1.e(p0);
    }

}