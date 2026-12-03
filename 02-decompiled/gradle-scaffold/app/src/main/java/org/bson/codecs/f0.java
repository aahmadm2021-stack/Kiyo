package org.bson.codecs;

import hc.c;
import java.util.HashMap;
import java.util.Map;
import org.bson.BsonDocument;
import org.bson.BsonDocumentWrapper;
import org.bson.BsonType;
import org.bson.RawBsonDocument;
import org.bson.b0;
import org.bson.c0;
import org.bson.d0;
import org.bson.e;
import org.bson.e0;
import org.bson.f;
import org.bson.f0;
import org.bson.g0;
import org.bson.j;
import org.bson.k;
import org.bson.l;
import org.bson.m;
import org.bson.p;
import org.bson.r;
import org.bson.s;
import org.bson.t;
import org.bson.u;
import org.bson.v;
import org.bson.w;
import org.bson.x;
import org.bson.z;

// Source file: SourceFile
public class f0 implements hc.a {
    private static final org.bson.codecs.b0 b;
    private final java.util.Map a;

    static {
        HashMap v0 = new HashMap();
        v0.put(BsonType.NULL, x.class);
        v0.put(BsonType.ARRAY, e.class);
        v0.put(BsonType.BINARY, f.class);
        v0.put(BsonType.BOOLEAN, j.class);
        v0.put(BsonType.DATE_TIME, k.class);
        v0.put(BsonType.DB_POINTER, l.class);
        v0.put(BsonType.DOCUMENT, BsonDocument.class);
        v0.put(BsonType.DOUBLE, p.class);
        v0.put(BsonType.INT32, r.class);
        v0.put(BsonType.INT64, s.class);
        v0.put(BsonType.DECIMAL128, m.class);
        v0.put(BsonType.MAX_KEY, v.class);
        v0.put(BsonType.MIN_KEY, w.class);
        v0.put(BsonType.JAVASCRIPT, t.class);
        v0.put(BsonType.JAVASCRIPT_WITH_SCOPE, u.class);
        v0.put(BsonType.OBJECT_ID, z.class);
        v0.put(BsonType.REGULAR_EXPRESSION, b0.class);
        v0.put(BsonType.STRING, c0.class);
        v0.put(BsonType.SYMBOL, d0.class);
        v0.put(BsonType.TIMESTAMP, e0.class);
        v0.put(BsonType.UNDEFINED, f0.class);
        b0 v1 = new b0(v0);
        f0.b = v1;
    }

    public f0() {
        super();
        HashMap v0 = new HashMap();
        this.a = v0;
        this.c();
    }

    private void b(org.bson.codecs.l0 p0) {
        Class v1 = p0.c();
        this.a.put(v1, p0);
    }

    private void c() {
        v v0 = new v();
        this.b(v0);
        h v0 = new h();
        this.b(v0);
        i v0 = new i();
        this.b(v0);
        k v0 = new k();
        this.b(v0);
        j v0 = new j();
        this.b(v0);
        o v0 = new o();
        this.b(v0);
        p v0 = new p();
        this.b(v0);
        q v0 = new q();
        this.b(v0);
        l v0 = new l();
        this.b(v0);
        u v0 = new u();
        this.b(v0);
        t v0 = new t();
        this.b(v0);
        r v0 = new r();
        this.b(v0);
        w v0 = new w();
        this.b(v0);
        x v0 = new x();
        this.b(v0);
        y v0 = new y();
        this.b(v0);
        z v0 = new z();
        this.b(v0);
        a0 v0 = new a0();
        this.b(v0);
        d0 v0 = new d0();
        this.b(v0);
    }

    public static org.bson.codecs.b0 d() {
        return f0.b;
    }

    public static Class e(org.bson.BsonType p0) {
        Class p0 = f0.b.b(p0);
        return p0;
    }

    public org.bson.codecs.l0 a(Class p0, hc.c p1) {
        boolean v0 = this.a.containsKey(p0);
        if (v0 != 0) {
            Object p0 = this.a.get(p0);
            return ((l0) p0);
        }
        if (((l0) p0) == u.class) {
            l0 p1 = this.a.get(BsonDocument.class);
            s p0 = new s(p1);
            return p0;
        }
        if (p0 == g0.class) {
            e0 p0 = new e0(p1);
            return p0;
        }
        if (p0 == BsonDocumentWrapper.class) {
            l0 p1 = p1.get(BsonDocument.class);
            n p0 = new n(p1);
            return p0;
        }
        if (p0 == RawBsonDocument.class) {
            f1 p0 = new f1();
            return p0;
        }
        boolean v0 = BsonDocument.class.isAssignableFrom(p0);
        if (v0 != 0) {
            m p0 = new m(p1);
            return p0;
        }
        boolean p0 = e.class.isAssignableFrom(p0);
        if (p0 != 0) {
            g p0 = new g(p1);
            return p0;
        }
        return 0;
    }

}