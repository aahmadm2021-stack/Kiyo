package org.bson.json;

import ic.h;
import org.bson.e0;

// Source file: SourceFile
class m implements org.bson.json.a {
    m() {
        super();
    }

    private long c(int p0) {
        return (((long) p0) & 0x00000000ffffffffL);
    }

    public void a(Object p0, org.bson.json.s0 p1) {
        this.b(((e0) p0), p1);
    }

    public void b(org.bson.e0 p0, org.bson.json.s0 p1) {
        p1.j();
        p1.d("$timestamp");
        int v0 = p0.h();
        long v0 = this.c(v0);
        String v0 = h.e(v0, v1);
        p1.g("t", v0);
        int p0 = p0.g();
        long v0 = this.c(p0);
        String p0 = h.e(v0, "t");
        p1.g("i", p0);
        p1.c();
        p1.c();
    }

}