package org.bson.codecs;

import gc.a;
import hc.a;
import hc.b;
import hc.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.bson.BsonType;
import org.bson.a0;
import org.bson.e;
import org.bson.g0;
import org.bson.h0;

// Source file: SourceFile
public class g implements org.bson.codecs.l0 {
    private static final hc.c b;
    private final hc.c a;

    static {
        f0 v1 = new f0();
        new a[][1][0] = v1;
        c v0 = b.b(new a[][1]);
        g.b = v0;
    }

    public g() {
        super(g.b);
    }

    public g(hc.c p0) {
        super();
        Object p0 = a.d("codecRegistry", p0);
        this.a = ((c) p0);
    }

    public void a(org.bson.h0 p0, Object p1, org.bson.codecs.u0 p2) {
        this.e(p0, ((e) p1), p2);
    }

    public Object b(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        e p0 = this.d(p0, p1);
        return p0;
    }

    public Class c() {
        return e.class;
    }

    public org.bson.e d(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        p0.R();
        ArrayList v0 = new ArrayList();
        BsonType v1 = p0.O0();
        if (v1 != BsonType.END_OF_DOCUMENT) {
            g0 v1 = this.f(p0, p1);
            v0.add(v1);
            // loop back -> :goto_8
        }
        p0.e0();
        e p0 = new e(v0);
        return p0;
    }

    public void e(org.bson.h0 p0, org.bson.e p1, org.bson.codecs.u0 p2) {
        p0.N0();
        Iterator p1 = p1.iterator();
        boolean v0 = p1.hasNext();
        if (v0 != 0) {
            Object v0 = p1.next();
            Class v2 = ((g0) v0).getClass();
            l0 v1 = this.a.get(v2);
            p2.b(v1, p0, ((g0) v0));
            // loop back -> :goto_7
        }
        p0.F();
    }

    protected org.bson.g0 f(org.bson.a0 p0, org.bson.codecs.p0 p1) {
        BsonType v1 = p0.X0();
        Class v1 = f0.e(v1);
        l0 v0 = this.a.get(v1);
        Object p0 = v0.b(p0, p1);
        return ((g0) p0);
    }

}