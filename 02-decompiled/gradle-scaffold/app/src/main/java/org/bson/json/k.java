package org.bson.json;

import org.bson.types.ObjectId;

// Source file: SourceFile
class k implements org.bson.json.a {
    k() {
        super();
    }

    public void a(Object p0, org.bson.json.s0 p1) {
        this.b(((ObjectId) p0), p1);
    }

    public void b(org.bson.types.ObjectId p0, org.bson.json.s0 p1) {
        p1.j();
        String p0 = p0.toHexString();
        p1.a("$oid", p0);
        p1.c();
    }

}