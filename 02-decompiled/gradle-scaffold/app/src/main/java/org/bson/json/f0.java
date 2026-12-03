package org.bson.json;

// Source file: SourceFile
class f0 implements org.bson.json.a {
    private static final org.bson.json.a a;

    static {
        f v0 = new f();
        f0.a = v0;
    }

    f0() {
        super();
    }

    public void a(Object p0, org.bson.json.s0 p1) {
        this.b(((Double) p0), p1);
    }

    public void b(Double p0, org.bson.json.s0 p1) {
        boolean v0 = p0.isNaN();
        if (v0 == 0) {
            boolean v0 = p0.isInfinite();
            if (v0 != 0) {
            } else {
                double v0 = p0.doubleValue();
                String p0 = Double.toString(v0, v1);
                p1.k(p0);
            } else {
                f0.a.a(p0, p1);
            }
        }
    }

}