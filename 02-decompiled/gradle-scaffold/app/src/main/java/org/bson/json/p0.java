package org.bson.json;

import org.bson.e0;

// Source file: SourceFile
class p0 implements org.bson.json.a {
    p0() {
        super();
    }

    public void a(Object p0, org.bson.json.s0 p1) {
        this.b(((e0) p0), p1);
    }

    public void b(org.bson.e0 p0, org.bson.json.s0 p1) {
        int v1 = p0.h();
        Integer v1 = Integer.valueOf(v1);
        new Object[][2][0] = v1;
        int p0 = p0.g();
        Integer p0 = Integer.valueOf(p0);
        new Object[][2][1] = p0;
        String p0 = String.format("Timestamp(%d, %d)", new Object[][2]);
        p1.e(p0);
    }

}