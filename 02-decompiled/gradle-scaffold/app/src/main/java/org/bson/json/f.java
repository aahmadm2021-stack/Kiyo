package org.bson.json;

// Source file: SourceFile
class f implements org.bson.json.a {
    f() {
        super();
    }

    public void a(Object p0, org.bson.json.s0 p1) {
        this.b(((Double) p0), p1);
    }

    public void b(Double p0, org.bson.json.s0 p1) {
        p1.j();
        p1.b("$numberDouble");
        double v0 = p0.doubleValue();
        String p0 = Double.toString(v0, v1);
        p1.writeString(p0);
        p1.c();
    }

}