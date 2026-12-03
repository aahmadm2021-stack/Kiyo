package org.bson.json;

// Source file: SourceFile
class q implements org.bson.json.a {
    q() {
        super();
    }

    public void a(Object p0, org.bson.json.s0 p1) {
        this.b(((Double) p0), p1);
    }

    public void b(Double p0, org.bson.json.s0 p1) {
        double v0 = p0.doubleValue();
        String p0 = Double.toString(v0, v1);
        p1.k(p0);
    }

}