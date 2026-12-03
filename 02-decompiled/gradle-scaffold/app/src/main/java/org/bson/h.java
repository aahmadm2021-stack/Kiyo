package org.bson;

import gc.a;
import java.util.Stack;
import jc.b;
import jc.d;
import org.bson.types.Decimal128;
import org.bson.types.ObjectId;

// Source file: SourceFile
public class h extends org.bson.AbstractBsonWriter {
    private final org.bson.i g;
    private final jc.d h;
    private final java.util.Stack i;

    public h(jc.d p0) {
        i0 v0 = new i0();
        i v1 = new i();
        super(v0, v1, p0);
    }

    public h(org.bson.i0 p0, org.bson.i p1, jc.d p2) {
        m0 v0 = new m0();
        super(p0, p1, p2, v0);
    }

    public h(org.bson.i0 p0, org.bson.i p1, jc.d p2, org.bson.l0 p3) {
        super(p0, p3);
        Stack p0 = new Stack();
        this.i = p0;
        this.g = p1;
        this.h = p2;
        int p1 = p1.a();
        Integer p1 = Integer.valueOf(p1);
        p0.push(p1);
    }

    private void I1(org.bson.a0 p0, java.util.List p1) {
        if ((p0 instanceof g) != 0) {
            AbstractBsonWriter$State v0 = this.D1();
            if (v0 == AbstractBsonWriter$State.VALUE) {
                int v1 = BsonType.DOCUMENT.getValue();
                this.h.c(v1);
                this.W1();
            }
            b v0 = ((g) p0).B1();
            int v1 = v0.g();
            if (v1 >= 5) {
                int v2 = this.h.getPosition();
                this.h.writeInt32(v1);
                v0.S(new byte[][(v1 + -4)]);
                this.h.writeBytes(new byte[][(v1 + -4)]);
                ((g) p0).t1(AbstractBsonReader$State.TYPE);
                if (p1 != 0) {
                    int v0 = this.h.getPosition();
                    this.h.K((v0 + -1));
                    h$a v0 = this.U1();
                    h$a p0 = new h$a(this, v0, BsonContextType.DOCUMENT, v2);
                    this.O1(p0);
                    this.P1(AbstractBsonWriter$State.NAME);
                    this.J1(p1);
                    this.h.c(0);
                    int p1 = this.h.getPosition();
                    this.h.t0(v2, (p1 - v2));
                    h$a p0 = this.U1();
                    h$a p0 = p0.g();
                    this.O1(p0);
                }
                h$a p0 = this.U1();
                if (p0 == 0) {
                    this.P1(AbstractBsonWriter$State.DONE);
                } else {
                    h$a p0 = this.U1();
                    BsonContextType p0 = p0.c();
                    if (p0 == BsonContextType.JAVASCRIPT_WITH_SCOPE) {
                        this.T1();
                        h$a p0 = this.U1();
                        h$a p0 = p0.g();
                        this.O1(p0);
                    }
                    AbstractBsonWriter$State p0 = this.C1();
                    this.P1(p0);
                }
                int p0 = this.h.getPosition();
                this.V1((p0 - v2));
            } else {
                BsonSerializationException p0 = new BsonSerializationException("Document size must be at least 5");
                throw p0;
                if ("Document size must be at least 5" != 0) {
                    this.E1(p0, "Document size must be at least 5");
                } else {
                    this.s0(p0);
                }
            }
        }
    }

    private void T1() {
        int v0 = this.h.getPosition();
        h$a v1 = this.U1();
        int v1 = h$a.f(v1);
        this.V1((v0 - v1));
        int v2 = this.h.getPosition();
        this.h.t0((v2 - (v0 - v1)), (v0 - v1));
    }

    private void V1(int p0) {
        Object v0 = this.i.peek();
        int v0 = ((Integer) v0).intValue();
        if (p0 <= v0) {
            return;
        }
        Integer p0 = Integer.valueOf(p0);
        new Object[][2][0] = p0;
        Object p0 = this.i.peek();
        new Object[][2][1] = p0;
        String p0 = String.format("Document size of %d is larger than maximum of %d.", new Object[][2]);
        BsonMaximumSizeExceededException v0 = new BsonMaximumSizeExceededException(p0);
        throw v0;
    }

    private void W1() {
        h$a v0 = this.U1();
        BsonContextType v0 = v0.c();
        if (v0 == BsonContextType.ARRAY) {
            h$a v1 = this.U1();
            int v1 = h$a.e(v1);
            String v1 = Integer.toString(v1);
            this.h.d0(v1);
        } else {
            String v1 = this.B1();
            this.h.d0(v1);
        }
    }

    protected org.bson.AbstractBsonWriter$b A1() {
        h$a v0 = this.U1();
        return v0;
    }

    protected org.bson.h$a U1() {
        AbstractBsonWriter$b v0 = this.A1();
        return ((h$a) v0);
    }

    protected void c1(org.bson.f p0) {
        int v1 = BsonType.BINARY.getValue();
        this.h.c(v1);
        this.W1();
        byte[] v0 = p0.g();
        byte v1 = p0.h();
        byte v3 = BsonBinarySubType.OLD_BINARY.getValue();
        if (v1 == v3) {
        }
        this.h.writeInt32((v0.length + 4));
        byte v3 = p0.h();
        this.h.c(v3);
        byte v1 = p0.h();
        byte v2 = BsonBinarySubType.OLD_BINARY.getValue();
        if (v1 == v2) {
            this.h.writeInt32(((v0.length + 4) + -4));
        }
        byte[] p0 = p0.g();
        this.h.writeBytes(p0);
    }

    public void close() {
        this.close();
    }

    public void d1(boolean p0) {
        int v1 = BsonType.BOOLEAN.getValue();
        this.h.c(v1);
        this.W1();
        this.h.c(p0);
    }

    protected void e1(org.bson.l p0) {
        int v1 = BsonType.DB_POINTER.getValue();
        this.h.c(v1);
        this.W1();
        String v1 = p0.g();
        this.h.writeString(v1);
        ObjectId p0 = p0.e();
        byte[] p0 = p0.toByteArray();
        this.h.writeBytes(p0);
    }

    protected void f1(long p0) {
        int v1 = BsonType.DATE_TIME.getValue();
        this.h.c(v1);
        this.W1();
        this.h.writeInt64(p0, p1);
    }

    protected void g1(org.bson.types.Decimal128 p0) {
        int v1 = BsonType.DECIMAL128.getValue();
        this.h.c(v1);
        this.W1();
        long v1 = p0.getLow();
        this.h.writeInt64(v1, v2);
        long v1 = p0.getHigh();
        this.h.writeInt64(v1, v2);
    }

    protected void h1(double p0) {
        int v1 = BsonType.DOUBLE.getValue();
        this.h.c(v1);
        this.W1();
        this.h.writeDouble(p0, p1);
    }

    protected void i1() {
        this.h.c(0);
        this.T1();
        h$a v0 = this.U1();
        h$a v0 = v0.g();
        this.O1(v0);
    }

    protected void j1() {
        this.h.c(0);
        this.T1();
        h$a v0 = this.U1();
        h$a v0 = v0.g();
        this.O1(v0);
        h$a v0 = this.U1();
        if (v0 != 0) {
            h$a v0 = this.U1();
            BsonContextType v0 = v0.c();
            if (v0 == BsonContextType.JAVASCRIPT_WITH_SCOPE) {
                this.T1();
                h$a v0 = this.U1();
                h$a v0 = v0.g();
                this.O1(v0);
            }
        }
    }

    protected void k1(int p0) {
        int v1 = BsonType.INT32.getValue();
        this.h.c(v1);
        this.W1();
        this.h.writeInt32(p0);
    }

    protected void l1(long p0) {
        int v1 = BsonType.INT64.getValue();
        this.h.c(v1);
        this.W1();
        this.h.writeInt64(p0, p1);
    }

    protected void m1(String p0) {
        int v1 = BsonType.JAVASCRIPT.getValue();
        this.h.c(v1);
        this.W1();
        this.h.writeString(p0);
    }

    protected void n1(String p0) {
        int v1 = BsonType.JAVASCRIPT_WITH_SCOPE.getValue();
        this.h.c(v1);
        this.W1();
        h$a v1 = this.U1();
        int v3 = this.h.getPosition();
        h$a v0 = new h$a(this, v1, BsonContextType.JAVASCRIPT_WITH_SCOPE, v3);
        this.O1(v0);
        this.h.writeInt32(0);
        this.h.writeString(p0);
    }

    protected void o1() {
        int v1 = BsonType.MAX_KEY.getValue();
        this.h.c(v1);
        this.W1();
    }

    protected void p1() {
        int v1 = BsonType.MIN_KEY.getValue();
        this.h.c(v1);
        this.W1();
    }

    public void r1() {
        int v1 = BsonType.NULL.getValue();
        this.h.c(v1);
        this.W1();
    }

    public void s0(org.bson.a0 p0) {
        a.d("reader", p0);
        this.I1(p0, 0);
    }

    public void s1(org.bson.types.ObjectId p0) {
        int v1 = BsonType.OBJECT_ID.getValue();
        this.h.c(v1);
        this.W1();
        byte[] p0 = p0.toByteArray();
        this.h.writeBytes(p0);
    }

    public void t1(org.bson.b0 p0) {
        int v1 = BsonType.REGULAR_EXPRESSION.getValue();
        this.h.c(v1);
        this.W1();
        String v1 = p0.g();
        this.h.d0(v1);
        String p0 = p0.e();
        this.h.d0(p0);
    }

    protected void u1() {
        int v1 = BsonType.ARRAY.getValue();
        this.h.c(v1);
        this.W1();
        h$a v1 = this.U1();
        int v3 = this.h.getPosition();
        h$a v0 = new h$a(this, v1, BsonContextType.ARRAY, v3);
        this.O1(v0);
        this.h.writeInt32(0);
    }

    protected void v1() {
        AbstractBsonWriter$State v0 = this.D1();
        if (v0 == AbstractBsonWriter$State.VALUE) {
            int v1 = BsonType.DOCUMENT.getValue();
            this.h.c(v1);
            this.W1();
        }
        h$a v1 = this.U1();
        int v3 = this.h.getPosition();
        h$a v0 = new h$a(this, v1, BsonContextType.DOCUMENT, v3);
        this.O1(v0);
        this.h.writeInt32(0);
    }

    public void w1(String p0) {
        int v1 = BsonType.STRING.getValue();
        this.h.c(v1);
        this.W1();
        this.h.writeString(p0);
    }

    public void x1(String p0) {
        int v1 = BsonType.SYMBOL.getValue();
        this.h.c(v1);
        this.W1();
        this.h.writeString(p0);
    }

    public void y1(org.bson.e0 p0) {
        int v1 = BsonType.TIMESTAMP.getValue();
        this.h.c(v1);
        this.W1();
        long v1 = p0.j();
        this.h.writeInt64(v1, v2);
    }

    public void z1() {
        int v1 = BsonType.UNDEFINED.getValue();
        this.h.c(v1);
        this.W1();
    }

    // === Inner / Anonymous Class: h$a ===
    // Source file: SourceFile
    public class h$a extends org.bson.AbstractBsonWriter$b {
        private final int e;
        private int f;
        final org.bson.h g;

        public h$a(org.bson.h p0, org.bson.h$a p1, org.bson.BsonContextType p2, int p3) {
            this.g = p0;
            super(p0, p1, p2);
            this.e = p3;
        }

        static int e(org.bson.h$a p0) {
            p0.f = (p0.f + 1);
            return p0.f;
        }

        static int f(org.bson.h$a p0) {
            return p0.e;
        }

        public org.bson.AbstractBsonWriter$b d() {
            h$a v0 = this.g();
            return v0;
        }

        public org.bson.h$a g() {
            AbstractBsonWriter$b v0 = this.d();
            return ((h$a) v0);
        }

    }
}
