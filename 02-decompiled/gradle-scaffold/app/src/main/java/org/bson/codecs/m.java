package org.bson.codecs;

import hc.a;
import hc.b;
import hc.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.bson.BsonDocument;
import org.bson.BsonType;
import org.bson.a0;
import org.bson.g0;
import org.bson.h0;
import org.bson.q;

// Source file: SourceFile
public class m implements org.bson.codecs.l0 {
    private static final hc.c c;
    private final hc.c a;
    private final org.bson.codecs.c0 b;

    static {
        f0 v1 = new f0();
        new a[][1][0] = v1;
        c v0 = b.b(new a[][1]);
        m.c = v0;
    }

    public m() {
        super(m.c);
    }

    public m(hc.c p0) {
        super();
        if (p0 != 0) {
            this.a = p0;
            b0 v1 = f0.d();
            c0 v0 = new c0(v1, p0);
            this.b = v0;
            return;
        }
        IllegalArgumentException p0 = new IllegalArgumentException("Codec registry can not be null");
        throw p0;
    }

    private void d(org.bson.h0 p0, org.bson.codecs.u0 p1, org.bson.BsonDocument p2) {
        boolean v0 = p1.d();
        if (v0 != 0) {
            boolean v1 = p2.containsKey("_id");
            if (v1 != 0) {
                p0.b("_id");
                g0 p2 = p2.get("_id");
                this.i(p0, p1, p2);
            }
        }
    }

    private boolean h(org.bson.codecs.u0 p0, String p1) {
        boolean p0 = p0.d();
        if (p0 != 0) {
            boolean p0 = p1.equals("_id");
            if (p0 != 0) {
            } else {
            }
            return 0;
        }
    }

    private void i(org.bson.h0 p0, org.bson.codecs.u0 p1, org.bson.g0 p2) {
        Class v1 = p2.getClass();
        l0 v0 = this.a.get(v1);
        p1.b(v0, p0, p2);
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.f(p0, ((BsonDocument) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        BsonDocument p0 = this.e(p0, p1);
        return p0;
    }

    public Class c() {
        return BsonDocument.class;
    }

    public org.bson.BsonDocument e(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        ArrayList v0 = new ArrayList();
        p0.w0();
        BsonType v1 = p0.O0();
        if (v1 != BsonType.END_OF_DOCUMENT) {
            String v1 = p0.F0();
            g0 v3 = this.g(p0, p1);
            q v2 = new q(v1, v3);
            v0.add(v2);
            // loop back -> :goto_8
        }
        p0.r0();
        BsonDocument p0 = new BsonDocument(v0);
        return p0;
    }

    public void f(org.bson.h0 p0, org.bson.BsonDocument p1, org.bson.codecs.u0 p2) {
        p0.c0();
        this.d(p0, p2, p1);
        Set p1 = p1.entrySet();
        Iterator p1 = p1.iterator();
        boolean v0 = p1.hasNext();
        if (v0 != 0) {
            Object v0 = p1.next();
            Object v1 = ((Map$Entry) v0).getKey();
            boolean v1 = this.h(p2, ((String) v1));
            if (v1 != 0) {
                // loop back -> :goto_e
            }
            Object v1 = ((Map$Entry) v0).getKey();
            p0.b(((String) v1));
            Object v0 = ((Map$Entry) v0).getValue();
            this.i(p0, p2, ((g0) v0));
            // loop back -> :goto_e
        }
        p0.z0();
    }

    protected org.bson.g0 g(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        BsonType v1 = p0.X0();
        l0 v0 = this.b.a(v1);
        Object p0 = v0.b(p0, p1);
        return ((g0) p0);
    }

}