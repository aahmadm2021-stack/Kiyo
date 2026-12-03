package org.bson.codecs;

import org.bson.BsonType;
import org.bson.a0;
import org.bson.h0;

// Source file: SourceFile
public class h1 implements org.bson.codecs.l0 {
    public h1() {
        super();
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((String) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        String p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return String.class;
    }

    public String d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        BsonType p1 = p0.X0();
        if (p1 == BsonType.SYMBOL) {
            String p0 = p0.C();
            return p0;
        }
        String p0 = p0.readString();
        return p0;
    }

    public void e(org.bson.h0 p0, String p1, org.bson.codecs.u0 p2) {
        p0.writeString(p1);
    }

}