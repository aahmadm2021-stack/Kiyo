package org.bson.json;

// Source file: SourceFile
class h implements org.bson.json.a {
    h() {
        super();
    }

    public void a(Object p0, org.bson.json.s0 p1) {
        this.b(((Long) p0), p1);
    }

    public void b(Long p0, org.bson.json.s0 p1) {
        p1.j();
        p1.b("$numberLong");
        long v0 = p0.longValue();
        String p0 = Long.toString(v0, v1);
        p1.writeString(p0);
        p1.c();
    }

}