package org.bson.json;

import org.bson.types.ObjectId;

// Source file: SourceFile
class n0 implements org.bson.json.a {
    n0() {
        super();
    }

    public void a(Object p0, org.bson.json.s0 p1) {
        this.b(((ObjectId) p0), p1);
    }

    public void b(org.bson.types.ObjectId p0, org.bson.json.s0 p1) {
        String p0 = p0.toHexString();
        new Object[][1][0] = p0;
        String p0 = String.format("ObjectId(\"%s\")", new Object[][1]);
        p1.e(p0);
    }

}