package org.bson.json;

import org.bson.b0;

// Source file: SourceFile
class o0 implements org.bson.json.a {
    o0() {
        super();
    }

    public void a(Object p0, org.bson.json.s0 p1) {
        this.b(((b0) p0), p1);
    }

    public void b(org.bson.b0 p0, org.bson.json.s0 p1) {
        String v0 = p0.g();
        boolean v0 = v0.equals("");
        if (v0 != 0) {
        } else {
            String v0 = p0.g();
            String v0 = v0.replace("/", "\\/");
        }
        StringBuilder v2 = new StringBuilder();
        v2.append("/");
        v2.append(v0);
        v2.append("/");
        String p0 = p0.e();
        v2.append(p0);
        String p0 = v2.toString();
        p1.e(p0);
    }

}