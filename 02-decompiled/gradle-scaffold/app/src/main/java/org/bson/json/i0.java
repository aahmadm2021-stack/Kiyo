package org.bson.json;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

// Source file: SourceFile
class i0 implements org.bson.json.a {
    i0() {
        super();
    }

    public void a(Object p0, org.bson.json.s0 p1) {
        this.b(((Long) p0), p1);
    }

    public void b(Long p0, org.bson.json.s0 p1) {
        SimpleDateFormat v0 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        TimeZone v1 = TimeZone.getTimeZone("UTC");
        v0.setTimeZone(v1);
        long v1 = p0.longValue();
        if (Double.compare(v1, 0xffffca53a3d79400L) >= 0) {
            long v4 = p0.longValue();
            if (Double.compare(v4, 0x0000e6772d545c00L) <= 0) {
                long v4 = p0.longValue();
                Date v3 = new Date(v4, v5);
                String p0 = v0.format(v3);
                new Object[][1][0] = p0;
                String p0 = String.format("ISODate(\"%s\")", new Object[][1]);
                p1.e(p0);
            } else {
                new Object[][v3][0] = p0;
                String p0 = String.format("new Date(%d)", new Object[][v3]);
                p1.e(p0);
            }
        }
    }

}