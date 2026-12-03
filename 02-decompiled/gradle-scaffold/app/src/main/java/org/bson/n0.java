package org.bson;

import hc.a;
import hc.b;
import hc.c;
import jc.b;
import jc.c;
import org.bson.codecs.f0;
import org.bson.codecs.l0;
import org.bson.codecs.o0;
import org.bson.codecs.p0;

// Source file: SourceFile
abstract class n0 {
    private static final hc.c a;

    static {
        f0 v1 = new f0();
        new a[][1][0] = v1;
        c v0 = b.b(new a[][1]);
        n0.a = v0;
    }

    static org.bson.g0 a(byte[] p0, org.bson.g p1) {
        BsonType v0 = p1.X0();
        if (v0 != BsonType.DOCUMENT) {
            BsonType v0 = p1.X0();
            if (v0 == BsonType.ARRAY) {
            } else {
                BsonType v0 = p1.X0();
                Class v0 = f0.e(v0);
                l0 p0 = n0.a.get(v0);
                p0$b v0 = p0.a();
                p0 v0 = v0.a();
                Object p0 = p0.b(p1, v0);
                return ((g0) p0);
            }
        }
        b v0 = p1.B1();
        int v0 = v0.getPosition();
        b v2 = p1.B1();
        c v2 = v2.B0(4);
        b v3 = p1.B1();
        int v3 = v3.g();
        v2.reset();
        p1.w1();
        BsonType p1 = p1.X0();
        if (p1 == BsonType.DOCUMENT) {
            RawBsonDocument p1 = new RawBsonDocument(((g0) p0), v0, v3);
            return p1;
        }
        RawBsonArray p1 = new RawBsonArray(((g0) p0), v0, v3);
        return p1;
    }

}