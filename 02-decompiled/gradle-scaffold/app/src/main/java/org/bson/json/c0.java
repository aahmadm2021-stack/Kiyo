package org.bson.json;

// Source file: SourceFile
class c0 implements org.bson.json.a {
    c0() {
        super();
    }

    public void a(Object p0, org.bson.json.s0 p1) {
        this.b(((Long) p0), p1);
    }

    public void b(Long p0, org.bson.json.s0 p1) {
        p1.j();
        long v0 = p0.longValue();
        String p0 = Long.toString(v0, v1);
        p1.g("$date", p0);
        p1.c();
    }

}