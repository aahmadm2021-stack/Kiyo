package org.bson.json;

// Source file: SourceFile
class e0 implements org.bson.json.a {
    private static final org.bson.json.a a;

    static {
        d v0 = new d();
        e0.a = v0;
    }

    e0() {
        super();
    }

    public void a(Object p0, org.bson.json.s0 p1) {
        this.b(((Long) p0), p1);
    }

    public void b(Long p0, org.bson.json.s0 p1) {
        long v0 = p0.longValue();
        if (Double.compare(v0, 0) >= 0) {
            long v0 = p0.longValue();
            if (Double.compare(v0, 0x0000e677d21fdbffL) > 0) {
            } else {
                p1.j();
                long v0 = p0.longValue();
                String p0 = b.a(v0, v1);
                p1.a("$date", p0);
                p1.c();
            } else {
                e0.a.a(p0, p1);
            }
        }
    }

}