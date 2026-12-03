package org.bson.json;

// Source file: SourceFile
class g0 implements org.bson.json.a {
    g0() {
        super();
    }

    public void a(Object p0, org.bson.json.s0 p1) {
        this.b(((Long) p0), p1);
    }

    public void b(Long p0, org.bson.json.s0 p1) {
        long v0 = p0.longValue();
        String p0 = Long.toString(v0, v1);
        p1.k(p0);
    }

}