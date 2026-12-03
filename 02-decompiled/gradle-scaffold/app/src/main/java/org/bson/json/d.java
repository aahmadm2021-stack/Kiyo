package org.bson.json;

// Source file: SourceFile
class d implements org.bson.json.a {
    d() {
        super();
    }

    public void a(Object p0, org.bson.json.s0 p1) {
        this.b(((Long) p0), p1);
    }

    public void b(Long p0, org.bson.json.s0 p1) {
        p1.j();
        p1.d("$date");
        long v0 = p0.longValue();
        String p0 = Long.toString(v0, v1);
        p1.a("$numberLong", p0);
        p1.c();
        p1.c();
    }

}