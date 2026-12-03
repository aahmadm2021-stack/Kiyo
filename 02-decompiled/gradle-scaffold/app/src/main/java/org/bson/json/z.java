package org.bson.json;

import java.io.Writer;
import org.bson.AbstractBsonWriter;
import org.bson.BsonContextType;
import org.bson.l;
import org.bson.types.ObjectId;

// Source file: SourceFile
public class z extends org.bson.AbstractBsonWriter {
    private final org.bson.json.a0 g;
    private final org.bson.json.StrictCharacterStreamJsonWriter h;

    public z(java.io.Writer p0, org.bson.json.a0 p1) {
        super(p1);
        this.g = p1;
        z$c v0 = new z$c(this, 0, BsonContextType.TOP_LEVEL);
        this.O1(v0);
        r0$b v1 = r0.a();
        boolean v2 = p1.x();
        r0$b v1 = v1.f(v2);
        String v2 = p1.o();
        r0$b v1 = v1.i(v2);
        String v2 = p1.h();
        r0$b v1 = v1.g(v2);
        int p1 = p1.m();
        r0$b p1 = v1.h(p1);
        r0 p1 = p1.e();
        StrictCharacterStreamJsonWriter v0 = new StrictCharacterStreamJsonWriter(p0, p1);
        this.h = v0;
    }

    protected org.bson.AbstractBsonWriter$b A1() {
        z$c v0 = this.T1();
        return v0;
    }

    protected org.bson.json.z$c T1() {
        AbstractBsonWriter$b v0 = this.A1();
        return ((z$c) v0);
    }

    public java.io.Writer U1() {
        Writer v0 = this.h.m();
        return v0;
    }

    protected boolean Z0() {
        boolean v0 = this.h.n();
        return v0;
    }

    protected void c1(org.bson.f p0) {
        a v0 = this.g.c();
        v0.a(p0, this.h);
    }

    public void d1(boolean p0) {
        a v0 = this.g.d();
        Boolean p0 = Boolean.valueOf(p0);
        v0.a(p0, this.h);
    }

    protected void e1(org.bson.l p0) {
        JsonMode v0 = this.g.r();
        if (v0 == JsonMode.EXTENDED) {
            z$a v0 = new z$a(this);
            v0.b(p0, this.h);
        } else {
            z$b v0 = new z$b(this);
            v0.b(p0, this.h);
        }
    }

    protected void f1(long p0) {
        a v0 = this.g.e();
        Long p0 = Long.valueOf(p0, p1);
        v0.a(p0, this.h);
    }

    protected void g1(org.bson.types.Decimal128 p0) {
        a v0 = this.g.f();
        v0.a(p0, this.h);
    }

    protected void h1(double p0) {
        a v0 = this.g.g();
        Double p0 = Double.valueOf(p0, p1);
        v0.a(p0, this.h);
    }

    protected void i1() {
        this.h.t();
        z$c v0 = this.T1();
        z$c v0 = v0.e();
        this.O1(v0);
    }

    protected void j1() {
        this.h.c();
        z$c v0 = this.T1();
        BsonContextType v0 = v0.c();
        if (v0 == BsonContextType.SCOPE_DOCUMENT) {
            z$c v0 = this.T1();
            z$c v0 = v0.e();
            this.O1(v0);
            this.z0();
        } else {
            z$c v0 = this.T1();
            z$c v0 = v0.e();
            this.O1(v0);
        }
    }

    protected void k1(int p0) {
        a v0 = this.g.i();
        Integer p0 = Integer.valueOf(p0);
        v0.a(p0, this.h);
    }

    protected void l1(long p0) {
        a v0 = this.g.j();
        Long p0 = Long.valueOf(p0, p1);
        v0.a(p0, this.h);
    }

    protected void m1(String p0) {
        a v0 = this.g.k();
        v0.a(p0, this.h);
    }

    protected void n1(String p0) {
        this.c0();
        this.S1("$code", p0);
        this.b("$scope");
    }

    protected void o1() {
        a v0 = this.g.l();
        v0.a(0, this.h);
    }

    protected void p1() {
        a v0 = this.g.n();
        v0.a(0, this.h);
    }

    protected void q1(String p0) {
        this.h.b(p0);
    }

    public void r1() {
        a v0 = this.g.p();
        v0.a(0, this.h);
    }

    public void s1(org.bson.types.ObjectId p0) {
        a v0 = this.g.q();
        v0.a(p0, this.h);
    }

    public void t1(org.bson.b0 p0) {
        a v0 = this.g.s();
        v0.a(p0, this.h);
    }

    protected void u1() {
        this.h.u();
        z$c v1 = this.T1();
        z$c v0 = new z$c(this, v1, BsonContextType.ARRAY);
        this.O1(v0);
    }

    protected void v1() {
        this.h.j();
        AbstractBsonWriter$State v0 = this.D1();
        if (v0 == AbstractBsonWriter$State.SCOPE_DOCUMENT) {
        } else {
        }
        z$c v2 = this.T1();
        z$c v1 = new z$c(this, v2, BsonContextType.DOCUMENT);
        this.O1(v1);
    }

    public void w1(String p0) {
        a v0 = this.g.t();
        v0.a(p0, this.h);
    }

    public void x1(String p0) {
        a v0 = this.g.u();
        v0.a(p0, this.h);
    }

    public void y1(org.bson.e0 p0) {
        a v0 = this.g.v();
        v0.a(p0, this.h);
    }

    public void z1() {
        a v0 = this.g.w();
        v0.a(0, this.h);
    }

    // === Inner / Anonymous Class: z$a ===
    // Source file: SourceFile
    class z$a implements org.bson.json.a {
        final org.bson.json.z a;

        z$a(org.bson.json.z p0) {
            this.a = p0;
            super();
        }

        public void a(Object p0, org.bson.json.s0 p1) {
            this.b(((l) p0), p1);
        }

        public void b(org.bson.l p0, org.bson.json.s0 p1) {
            p1.j();
            p1.d("$dbPointer");
            String v0 = p0.g();
            p1.a("$ref", v0);
            p1.b("$id");
            ObjectId p0 = p0.e();
            this.a.s1(p0);
            p1.c();
            p1.c();
        }

    }

    // === Inner / Anonymous Class: z$b ===
    // Source file: SourceFile
    class z$b implements org.bson.json.a {
        final org.bson.json.z a;

        z$b(org.bson.json.z p0) {
            this.a = p0;
            super();
        }

        public void a(Object p0, org.bson.json.s0 p1) {
            this.b(((l) p0), p1);
        }

        public void b(org.bson.l p0, org.bson.json.s0 p1) {
            p1.j();
            String v0 = p0.g();
            p1.a("$ref", v0);
            p1.b("$id");
            ObjectId p0 = p0.e();
            this.a.s1(p0);
            p1.c();
        }

    }

    // === Inner / Anonymous Class: z$c ===
    // Source file: SourceFile
    public class z$c extends org.bson.AbstractBsonWriter$b {
        final org.bson.json.z e;

        public z$c(org.bson.json.z p0, org.bson.json.z$c p1, org.bson.BsonContextType p2) {
            this.e = p0;
            super(p0, p1, p2);
        }

        public org.bson.AbstractBsonWriter$b d() {
            z$c v0 = this.e();
            return v0;
        }

        public org.bson.json.z$c e() {
            AbstractBsonWriter$b v0 = this.d();
            return ((z$c) v0);
        }

    }
}
