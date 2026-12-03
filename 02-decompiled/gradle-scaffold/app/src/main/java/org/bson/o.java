package org.bson;

// Source file: SourceFile
public class o extends org.bson.AbstractBsonWriter {
    private final org.bson.BsonDocument g;

    public o(org.bson.BsonDocument p0) {
        i0 v0 = new i0();
        super(v0);
        this.g = p0;
        o$b p0 = new o$b(this);
        this.O1(p0);
    }

    private void U1(org.bson.g0 p0) {
        o$b v0 = this.T1();
        v0.f(p0);
    }

    protected org.bson.AbstractBsonWriter$b A1() {
        o$b v0 = this.T1();
        return v0;
    }

    protected org.bson.o$b T1() {
        AbstractBsonWriter$b v0 = this.A1();
        return ((o$b) v0);
    }

    protected void c1(org.bson.f p0) {
        this.U1(p0);
    }

    public void d1(boolean p0) {
        j p0 = j.h(p0);
        this.U1(p0);
    }

    protected void e1(org.bson.l p0) {
        this.U1(p0);
    }

    protected void f1(long p0) {
        k v0 = new k(p0, p1);
        this.U1(v0);
    }

    protected void g1(org.bson.types.Decimal128 p0) {
        m v0 = new m(p0);
        this.U1(v0);
    }

    protected void h1(double p0) {
        p v0 = new p(p0, p1);
        this.U1(v0);
    }

    protected void i1() {
        o$b v0 = this.T1();
        g0 v0 = o$b.e(v0);
        o$b v1 = this.T1();
        AbstractBsonWriter$b v1 = v1.d();
        this.O1(v1);
        this.U1(v0);
    }

    protected void j1() {
        o$b v0 = this.T1();
        g0 v0 = o$b.e(v0);
        o$b v1 = this.T1();
        AbstractBsonWriter$b v1 = v1.d();
        this.O1(v1);
        o$b v1 = this.T1();
        BsonContextType v1 = v1.c();
        if (v1 == BsonContextType.JAVASCRIPT_WITH_SCOPE) {
            o$b v1 = this.T1();
            g0 v1 = o$b.e(v1);
            o$b v2 = this.T1();
            AbstractBsonWriter$b v2 = v2.d();
            this.O1(v2);
            String v1 = ((c0) v1).g();
            u v2 = new u(v1, ((BsonDocument) v0));
            this.U1(v2);
        } else {
            o$b v1 = this.T1();
            BsonContextType v1 = v1.c();
            if (v1 != BsonContextType.TOP_LEVEL) {
                this.U1(((BsonDocument) v0));
            }
        }
    }

    protected void k1(int p0) {
        r v0 = new r(p0);
        this.U1(v0);
    }

    protected void l1(long p0) {
        s v0 = new s(p0, p1);
        this.U1(v0);
    }

    protected void m1(String p0) {
        t v0 = new t(p0);
        this.U1(v0);
    }

    protected void n1(String p0) {
        c0 v1 = new c0(p0);
        o$b v2 = this.T1();
        o$b v0 = new o$b(this, v1, BsonContextType.JAVASCRIPT_WITH_SCOPE, v2);
        this.O1(v0);
    }

    protected void o1() {
        v v0 = new v();
        this.U1(v0);
    }

    protected void p1() {
        w v0 = new w();
        this.U1(v0);
    }

    public void r1() {
        this.U1(x.a);
    }

    public void s1(org.bson.types.ObjectId p0) {
        z v0 = new z(p0);
        this.U1(v0);
    }

    public void t1(org.bson.b0 p0) {
        this.U1(p0);
    }

    protected void u1() {
        e v1 = new e();
        o$b v3 = this.T1();
        o$b v0 = new o$b(this, v1, BsonContextType.ARRAY, v3);
        this.O1(v0);
    }

    protected void v1() {
        AbstractBsonWriter$State v1 = this.D1();
        int v1 = v1.ordinal();
        if (o$a.a[v1] != 1) {
            if (o$a.a[v1] != 2) {
                if (o$a.a[v1] == 3) {
                    BsonDocument v1 = new BsonDocument();
                    o$b v3 = this.T1();
                    o$b v0 = new o$b(this, v1, BsonContextType.SCOPE_DOCUMENT, v3);
                    this.O1(v0);
                } else {
                    StringBuilder v1 = new StringBuilder();
                    v1.append("Unexpected state ");
                    AbstractBsonWriter$State v2 = this.D1();
                    v1.append(v2);
                    String v1 = v1.toString();
                    BsonInvalidOperationException v0 = new BsonInvalidOperationException(v1);
                    throw v0;
                    BsonDocument v1 = new BsonDocument();
                    o$b v3 = this.T1();
                    o$b v0 = new o$b(this, v1, BsonContextType.DOCUMENT, v3);
                    this.O1(v0);
                    o$b v3 = this.T1();
                    o$b v0 = new o$b(this, this.g, BsonContextType.DOCUMENT, v3);
                    this.O1(v0);
                }
            }
        }
    }

    public void w1(String p0) {
        c0 v0 = new c0(p0);
        this.U1(v0);
    }

    public void x1(String p0) {
        d0 v0 = new d0(p0);
        this.U1(v0);
    }

    public void y1(org.bson.e0 p0) {
        this.U1(p0);
    }

    public void z1() {
        f0 v0 = new f0();
        this.U1(v0);
    }

    // === Inner / Anonymous Class: o$a ===
    // Source file: SourceFile
    abstract class o$a {
        static final int[] a;

        static {
            AbstractBsonWriter$State[] v0 = AbstractBsonWriter$State.values();
            o$a.a = new int[][v0.length];
            try {
                int v1 = AbstractBsonWriter$State.INITIAL.ordinal();
                new int[][v0.length][v1] = 1;
            }
            catch (NoSuchFieldError e) {
                try {
                    int v1 = AbstractBsonWriter$State.VALUE.ordinal();
                    o$a.a[v1] = 2;
                }
                catch (NoSuchFieldError e) {
                    try {
                        int v1 = AbstractBsonWriter$State.SCOPE_DOCUMENT.ordinal();
                        o$a.a[v1] = 3;
                    }
                    catch (NoSuchFieldError e) {
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: o$b ===
    // Source file: SourceFile
    class o$b extends org.bson.AbstractBsonWriter$b {
        private org.bson.g0 e;
        final org.bson.o f;

        o$b(org.bson.o p0) {
            this.f = p0;
            super(p0, 0, BsonContextType.TOP_LEVEL);
        }

        o$b(org.bson.o p0, org.bson.g0 p1, org.bson.BsonContextType p2, org.bson.o$b p3) {
            this.f = p0;
            super(p0, p3, p2);
            this.e = p1;
        }

        static org.bson.g0 e(org.bson.o$b p0) {
            return p0.e;
        }

        void f(org.bson.g0 p0) {
            if ((this.e instanceof e) != 0) {
                ((e) this.e).add(p0);
            } else {
                String v1 = this.f.B1();
                ((BsonDocument) ((e) this.e)).put(v1, p0);
            }
        }

    }
}
