package org.bson.json;

// Source file: SourceFile
class g implements org.bson.json.a {
    g() {
        super();
    }

    public void a(Object p0, org.bson.json.s0 p1) {
        this.b(((Integer) p0), p1);
    }

    public void b(Integer p0, org.bson.json.s0 p1) {
        p1.j();
        p1.b("$numberInt");
        int p0 = p0.intValue();
        String p0 = Integer.toString(p0);
        p1.writeString(p0);
        p1.c();
    }

}