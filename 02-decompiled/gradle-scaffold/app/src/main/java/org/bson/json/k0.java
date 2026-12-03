package org.bson.json;

// Source file: SourceFile
class k0 implements org.bson.json.a {
    k0() {
        super();
    }

    public void a(Object p0, org.bson.json.s0 p1) {
        this.b(((Long) p0), p1);
    }

    public void b(Long p0, org.bson.json.s0 p1) {
        long v0 = p0.longValue();
        if (Double.compare(v0, -2147483648) >= 0) {
            long v3 = p0.longValue();
            if (Double.compare(v3, 2147483647) <= 0) {
                new Object[][1][0] = p0;
                String p0 = String.format("NumberLong(%d)", new Object[][1]);
                p1.e(p0);
            } else {
                new Object[][1][0] = p0;
                String p0 = String.format("NumberLong(\"%d\")", new Object[][1]);
                p1.e(p0);
            }
        }
    }

}