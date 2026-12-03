package org.bson;

import gc.a;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Stack;
import org.bson.types.Decimal128;
import org.bson.types.ObjectId;

// Source file: SourceFile
public abstract class AbstractBsonWriter implements org.bson.h0, java.io.Closeable {
    private final org.bson.i0 a;
    private final java.util.Stack b;
    private org.bson.AbstractBsonWriter$State c;
    private org.bson.AbstractBsonWriter$b d;
    private int e;
    private boolean f;

    protected AbstractBsonWriter(org.bson.i0 p0) {
        m0 v0 = new m0();
        super(p0, v0);
    }

    protected AbstractBsonWriter(org.bson.i0 p0, org.bson.l0 p1) {
        super();
        Stack v0 = new Stack();
        this.b = v0;
        if (p1 != 0) {
            this.a = p0;
            v0.push(p1);
            this.c = AbstractBsonWriter$State.INITIAL;
            return;
        }
        IllegalArgumentException p0 = new IllegalArgumentException("Validator can not be null");
        throw p0;
    }

    private void F1(org.bson.e p0) {
        this.N0();
        Iterator p0 = p0.iterator();
        boolean v0 = p0.hasNext();
        if (v0 != 0) {
            Object v0 = p0.next();
            this.N1(((g0) v0));
            // loop back -> :goto_7
        }
        this.F();
    }

    private void G1(org.bson.a0 p0) {
        p0.R();
        this.N0();
        BsonType v0 = p0.O0();
        if (v0 != BsonType.END_OF_DOCUMENT) {
            this.M1(p0);
            boolean v0 = this.Z0();
            if (v0 == 0) { /* -> :cond_6 */ }
            return;
        }
        p0.e0();
        this.F();
    }

    private void H1(org.bson.BsonDocument p0) {
        this.c0();
        Set p0 = p0.entrySet();
        Iterator p0 = p0.iterator();
        boolean v0 = p0.hasNext();
        if (v0 != 0) {
            Object v0 = p0.next();
            Object v1 = ((Map$Entry) v0).getKey();
            this.b(((String) v1));
            Object v0 = ((Map$Entry) v0).getValue();
            this.N1(((g0) v0));
            // loop back -> :goto_b
        }
        this.z0();
    }

    private void I1(org.bson.a0 p0, java.util.List p1) {
        p0.w0();
        this.c0();
        BsonType v0 = p0.O0();
        if (v0 != BsonType.END_OF_DOCUMENT) {
            String v0 = p0.F0();
            this.b(v0);
            this.M1(p0);
            boolean v0 = this.Z0();
            if (v0 == 0) { /* -> :cond_6 */ }
            return;
        }
        p0.r0();
        if (p1 != 0) {
            this.J1(p1);
        }
        this.z0();
    }

    private void K1(org.bson.u p0) {
        String v0 = p0.g();
        this.I0(v0);
        BsonDocument p0 = p0.h();
        this.H1(p0);
    }

    private void L1(org.bson.a0 p0) {
        String v0 = p0.Z();
        this.I0(v0);
        this.I1(p0, 0);
    }

    private void M1(org.bson.a0 p0) {
        BsonType v1 = p0.X0();
        int v1 = v1.ordinal();
        switch (AbstractBsonWriter$a.a[v1]) {
            case 1: /* branch -> @0xc4 */ break;
            case 2: /* branch -> @0xc0 */ break;
            case 3: /* branch -> @0xb8 */ break;
            case 4: /* branch -> @0xb0 */ break;
            case 5: /* branch -> @0xa8 */ break;
            case 6: /* branch -> @0xa1 */ break;
            case 7: /* branch -> @0x99 */ break;
            case 8: /* branch -> @0x91 */ break;
            case 9: /* branch -> @0x89 */ break;
            case 10: /* branch -> @0x82 */ break;
            case 11: /* branch -> @0x7a */ break;
            case 12: /* branch -> @0x72 */ break;
            case 13: /* branch -> @0x6a */ break;
            case 14: /* branch -> @0x66 */ break;
            case 15: /* branch -> @0x5e */ break;
            case 16: /* branch -> @0x55 */ break;
            case 17: /* branch -> @0x4c */ break;
            case 18: /* branch -> @0x43 */ break;
            case 19: /* branch -> @0x3b */ break;
            case 20: /* branch -> @0x32 */ break;
            case 21: /* branch -> @0x2a */ break;
        }
        StringBuilder v1 = new StringBuilder();
        v1.append("unhandled BSON type: ");
        BsonType p0 = p0.X0();
        v1.append(p0);
        String p0 = v1.toString();
        IllegalArgumentException v0 = new IllegalArgumentException(p0);
        throw v0;
        p0.b0();
        this.l();
        l p0 = p0.t();
        this.P(p0);
        p0.x();
        this.W();
        Decimal128 p0 = p0.k();
        this.V0(p0);
        long v0 = p0.h();
        this.writeInt64(v0, v1);
        e0 p0 = p0.v();
        this.Y(p0);
        int p0 = p0.g();
        this.writeInt32(p0);
        this.L1(p0);
        String p0 = p0.C();
        this.G(p0);
        String p0 = p0.p0();
        this.j0(p0);
        b0 p0 = p0.E0();
        this.p(p0);
        p0.readNull();
        this.i();
        long v0 = p0.O();
        this.q0(v0, v1);
        boolean p0 = p0.readBoolean();
        this.f(p0);
        ObjectId p0 = p0.d();
        this.I(p0);
        p0.u0();
        this.T0();
        f p0 = p0.j();
        this.n(p0);
        String p0 = p0.readString();
        this.writeString(p0);
        double v0 = p0.readDouble();
        this.writeDouble(v0, v1);
        this.G1(p0);
        this.I1(p0, 0);
        return;
    }

    private void N1(org.bson.g0 p0) {
        BsonType v1 = p0.getBsonType();
        int v1 = v1.ordinal();
        switch (AbstractBsonWriter$a.a[v1]) {
            case 1: /* branch -> @0xeb */ break;
            case 2: /* branch -> @0xe3 */ break;
            case 3: /* branch -> @0xd7 */ break;
            case 4: /* branch -> @0xcb */ break;
            case 5: /* branch -> @0xc3 */ break;
            case 6: /* branch -> @0xbf */ break;
            case 7: /* branch -> @0xb3 */ break;
            case 8: /* branch -> @0xa7 */ break;
            case 9: /* branch -> @0x9b */ break;
            case 10: /* branch -> @0x97 */ break;
            case 11: /* branch -> @0x8f */ break;
            case 12: /* branch -> @0x83 */ break;
            case 13: /* branch -> @0x76 */ break;
            case 14: /* branch -> @0x6d */ break;
            case 15: /* branch -> @0x60 */ break;
            case 16: /* branch -> @0x57 */ break;
            case 17: /* branch -> @0x4a */ break;
            case 18: /* branch -> @0x3d */ break;
            case 19: /* branch -> @0x38 */ break;
            case 20: /* branch -> @0x2f */ break;
            case 21: /* branch -> @0x2a */ break;
        }
        StringBuilder v1 = new StringBuilder();
        v1.append("unhandled BSON type: ");
        BsonType p0 = p0.getBsonType();
        v1.append(p0);
        String p0 = v1.toString();
        IllegalArgumentException v0 = new IllegalArgumentException(p0);
        throw v0;
        this.l();
        l p0 = p0.asDBPointer();
        this.P(p0);
        this.W();
        m p0 = p0.asDecimal128();
        Decimal128 p0 = p0.e();
        this.V0(p0);
        s p0 = p0.asInt64();
        long v0 = p0.g();
        this.writeInt64(v0, v1);
        e0 p0 = p0.asTimestamp();
        this.Y(p0);
        r p0 = p0.asInt32();
        int p0 = p0.g();
        this.writeInt32(p0);
        u p0 = p0.asJavaScriptWithScope();
        this.K1(p0);
        d0 p0 = p0.asSymbol();
        String p0 = p0.e();
        this.G(p0);
        t p0 = p0.asJavaScript();
        String p0 = p0.e();
        this.j0(p0);
        b0 p0 = p0.asRegularExpression();
        this.p(p0);
        this.i();
        k p0 = p0.asDateTime();
        long v0 = p0.g();
        this.q0(v0, v1);
        j p0 = p0.asBoolean();
        boolean p0 = p0.g();
        this.f(p0);
        z p0 = p0.asObjectId();
        ObjectId p0 = p0.g();
        this.I(p0);
        this.T0();
        f p0 = p0.asBinary();
        this.n(p0);
        c0 p0 = p0.asString();
        String p0 = p0.g();
        this.writeString(p0);
        p p0 = p0.asDouble();
        double v0 = p0.h();
        this.writeDouble(v0, v1);
        e p0 = p0.asArray();
        this.F1(p0);
        BsonDocument p0 = p0.asDocument();
        this.H1(p0);
        return;
    }

    protected org.bson.AbstractBsonWriter$b A1() {
        return this.d;
    }

    protected String B1() {
        String v0 = AbstractBsonWriter$b.a(this.d);
        return v0;
    }

    protected org.bson.AbstractBsonWriter$State C1() {
        AbstractBsonWriter$b v0 = this.A1();
        BsonContextType v0 = v0.c();
        if (v0 == BsonContextType.ARRAY) {
            return AbstractBsonWriter$State.VALUE;
        }
        return AbstractBsonWriter$State.NAME;
    }

    protected org.bson.AbstractBsonWriter$State D1() {
        return this.c;
    }

    public void E1(org.bson.a0 p0, java.util.List p1) {
        a.d("reader", p0);
        a.d("extraElements", p1);
        this.I1(p0, p1);
    }

    public void F() {
        new AbstractBsonWriter$State[][1][0] = AbstractBsonWriter$State.VALUE;
        this.a1("writeEndArray", new AbstractBsonWriter$State[][1]);
        AbstractBsonWriter$b v1 = this.A1();
        BsonContextType v1 = v1.c();
        if (v1 != BsonContextType.ARRAY) {
            AbstractBsonWriter$b v1 = this.A1();
            BsonContextType v1 = v1.c();
            new BsonContextType[][1][0] = BsonContextType.ARRAY;
            this.Q1("WriteEndArray", v1, new BsonContextType[][1]);
        }
        AbstractBsonWriter$b v1 = this.d.d();
        if (v1 != 0) {
            AbstractBsonWriter$b v1 = this.d.d();
            String v1 = AbstractBsonWriter$b.a(v1);
            if (v1 != 0) {
                this.b.pop();
            }
        }
        this.e = (this.e - 1);
        this.i1();
        AbstractBsonWriter$State v0 = this.C1();
        this.P1(v0);
    }

    public void G(String p0) {
        a.d("value", p0);
        new AbstractBsonWriter$State[][1][0] = AbstractBsonWriter$State.VALUE;
        this.a1("writeSymbol", new AbstractBsonWriter$State[][1]);
        this.x1(p0);
        AbstractBsonWriter$State p0 = this.C1();
        this.P1(p0);
    }

    public void I(org.bson.types.ObjectId p0) {
        a.d("value", p0);
        new AbstractBsonWriter$State[][1][0] = AbstractBsonWriter$State.VALUE;
        this.a1("writeObjectId", new AbstractBsonWriter$State[][1]);
        this.s1(p0);
        AbstractBsonWriter$State p0 = this.C1();
        this.P1(p0);
    }

    public void I0(String p0) {
        a.d("value", p0);
        new AbstractBsonWriter$State[][1][0] = AbstractBsonWriter$State.VALUE;
        this.a1("writeJavaScriptWithScope", new AbstractBsonWriter$State[][1]);
        this.n1(p0);
        this.P1(AbstractBsonWriter$State.SCOPE_DOCUMENT);
    }

    protected void J1(java.util.List p0) {
        a.d("extraElements", p0);
        Iterator p0 = p0.iterator();
        boolean v0 = p0.hasNext();
        if (v0 != 0) {
            Object v0 = p0.next();
            String v1 = ((q) v0).a();
            this.b(v1);
            g0 v0 = ((q) v0).b();
            this.N1(v0);
            // loop back -> :goto_9
        }
    }

    public void N0() {
        new AbstractBsonWriter$State[][1][0] = AbstractBsonWriter$State.VALUE;
        this.a1("writeStartArray", new AbstractBsonWriter$State[][1]);
        if (this.d != 0) {
            String v1 = AbstractBsonWriter$b.a(this.d);
            if (v1 != 0) {
                Object v3 = this.b.peek();
                String v4 = this.B1();
                l0 v3 = ((l0) v3).a(v4);
                this.b.push(v3);
            }
        }
        this.e = (this.e + 1);
        int v0 = this.a.a();
        if ((this.e + 1) <= v0) {
            this.u1();
            this.P1(AbstractBsonWriter$State.VALUE);
            return;
        }
        BsonSerializationException v0 = new BsonSerializationException("Maximum serialization depth exceeded (does the object being serialized have a circular reference?).");
        throw v0;
    }

    protected void O1(org.bson.AbstractBsonWriter$b p0) {
        this.d = p0;
    }

    public void P(org.bson.l p0) {
        a.d("value", p0);
        new AbstractBsonWriter$State[][2][0] = AbstractBsonWriter$State.VALUE;
        new AbstractBsonWriter$State[][2][1] = AbstractBsonWriter$State.INITIAL;
        this.a1("writeDBPointer", new AbstractBsonWriter$State[][2]);
        this.e1(p0);
        AbstractBsonWriter$State p0 = this.C1();
        this.P1(p0);
    }

    protected void P1(org.bson.AbstractBsonWriter$State p0) {
        this.c = p0;
    }

    protected void Q1(String p0, org.bson.BsonContextType p1, org.bson.BsonContextType[] p2) {
        List p2 = Arrays.asList(p2);
        String p2 = o0.a(" or ", p2);
        new Object[][3][0] = p0;
        new Object[][3][1] = p2;
        new Object[][3][2] = p1;
        String p0 = String.format("%s can only be called when ContextType is %s, not when ContextType is %s.", new Object[][3]);
        BsonInvalidOperationException v0 = new BsonInvalidOperationException(p0);
        throw v0;
    }

    protected void R1(String p0, org.bson.AbstractBsonWriter$State[] p1) {
        if (this.c != AbstractBsonWriter$State.INITIAL) {
            if (this.c != AbstractBsonWriter$State.SCOPE_DOCUMENT) {
                if (this.c == AbstractBsonWriter$State.DONE) {
                    boolean v0 = p0.startsWith("end");
                    if (v0 == 0) {
                        boolean v0 = p0.equals("writeName");
                        if (v0 == 0) {
                            String p0 = p0.substring(5);
                            boolean v0 = p0.startsWith("start");
                            if (v0 != 0) {
                                String p0 = p0.substring(5);
                            }
                            Character v0 = Character.valueOf(65);
                            new Character[][5][0] = v0;
                            Character v0 = Character.valueOf(69);
                            new Character[][5][1] = v0;
                            Character v0 = Character.valueOf(73);
                            new Character[][5][2] = v0;
                            Character v0 = Character.valueOf(79);
                            new Character[][5][3] = v0;
                            Character v0 = Character.valueOf(85);
                            new Character[][5][4] = v0;
                            List p1 = Arrays.asList(new Character[][5]);
                            char v0 = p0.charAt(0);
                            Character v0 = Character.valueOf(v0);
                            boolean p1 = p1.contains(v0);
                            if (p1 != 0) {
                            } else {
                            }
                            new Object[][2][0] = "A";
                            new Object[][2][1] = p0;
                            String p0 = String.format("%s %s value cannot be written to the root level of a BSON document.", new Object[][2]);
                            BsonInvalidOperationException v0 = new BsonInvalidOperationException(p0);
                            throw v0;
                        }
                    }
                }
                List p1 = Arrays.asList("A");
                String p1 = o0.a(" or ", p1);
                new Object[][3][0] = p0;
                new Object[][3][1] = p1;
                new Object[][3][2] = this.c;
                String p0 = String.format("%s can only be called when State is %s, not when State is %s", new Object[][3]);
                BsonInvalidOperationException v0 = new BsonInvalidOperationException(p0);
                throw v0;
            }
        }
    }

    public void S1(String p0, String p1) {
        a.d("name", p0);
        a.d("value", p1);
        this.b(p0);
        this.writeString(p1);
    }

    public void T0() {
        new AbstractBsonWriter$State[][1][0] = AbstractBsonWriter$State.VALUE;
        this.a1("writeUndefined", new AbstractBsonWriter$State[][1]);
        this.z1();
        AbstractBsonWriter$State v0 = this.C1();
        this.P1(v0);
    }

    public void V0(org.bson.types.Decimal128 p0) {
        a.d("value", p0);
        new AbstractBsonWriter$State[][1][0] = AbstractBsonWriter$State.VALUE;
        this.a1("writeInt64", new AbstractBsonWriter$State[][1]);
        this.g1(p0);
        AbstractBsonWriter$State p0 = this.C1();
        this.P1(p0);
    }

    public void W() {
        new AbstractBsonWriter$State[][1][0] = AbstractBsonWriter$State.VALUE;
        this.a1("writeMinKey", new AbstractBsonWriter$State[][1]);
        this.p1();
        AbstractBsonWriter$State v0 = this.C1();
        this.P1(v0);
    }

    public void Y(org.bson.e0 p0) {
        a.d("value", p0);
        new AbstractBsonWriter$State[][1][0] = AbstractBsonWriter$State.VALUE;
        this.a1("writeTimestamp", new AbstractBsonWriter$State[][1]);
        this.y1(p0);
        AbstractBsonWriter$State p0 = this.C1();
        this.P1(p0);
    }

    protected boolean Z0() {
        return 0;
    }

    protected void a1(String p0, org.bson.AbstractBsonWriter$State[] p1) {
        boolean v0 = this.isClosed();
        if (v0 == 0) {
            boolean v0 = this.b1(p1);
            if (v0 == 0) {
                this.R1(p0, p1);
            }
            return;
        }
        IllegalStateException p0 = new IllegalStateException("BsonWriter is closed");
        throw p0;
    }

    public void b(String p0) {
        a.d("name", p0);
        if (this.c != AbstractBsonWriter$State.NAME) {
            new AbstractBsonWriter$State[][1][0] = AbstractBsonWriter$State.NAME;
            this.R1("WriteName", new AbstractBsonWriter$State[][1]);
        }
        Object v0 = this.b.peek();
        boolean v0 = ((l0) v0).b(p0);
        if (v0 != 0) {
            this.q1(p0);
            AbstractBsonWriter$b.b(this.d, p0);
            this.c = AbstractBsonWriter$State.VALUE;
            return;
        }
        new Object[][1][0] = AbstractBsonWriter$State.VALUE;
        String p0 = String.format("Invalid BSON field name %s", new Object[][1]);
        IllegalArgumentException v0 = new IllegalArgumentException(p0);
        throw v0;
    }

    protected boolean b1(org.bson.AbstractBsonWriter$State[] p0) {
        if (0 < p0.length) {
            AbstractBsonWriter$State v4 = this.D1();
            if (p0[0] == v4) {
                return 1;
            }
            // loop back -> :goto_3
        }
        return 0;
    }

    public void c0() {
        new AbstractBsonWriter$State[][4][0] = AbstractBsonWriter$State.INITIAL;
        new AbstractBsonWriter$State[][4][1] = AbstractBsonWriter$State.VALUE;
        new AbstractBsonWriter$State[][4][2] = AbstractBsonWriter$State.SCOPE_DOCUMENT;
        new AbstractBsonWriter$State[][4][3] = AbstractBsonWriter$State.DONE;
        this.a1("writeStartDocument", new AbstractBsonWriter$State[][4]);
        if (this.d != 0) {
            String v0 = AbstractBsonWriter$b.a(this.d);
            if (v0 != 0) {
                Object v1 = this.b.peek();
                String v3 = this.B1();
                l0 v1 = ((l0) v1).a(v3);
                this.b.push(v1);
            }
        }
        this.e = (this.e + 1);
        int v1 = this.a.a();
        if ((this.e + 1) <= v1) {
            this.v1();
            this.P1(AbstractBsonWriter$State.NAME);
            return;
        }
        BsonSerializationException v0 = new BsonSerializationException("Maximum serialization depth exceeded (does the object being serialized have a circular reference?).");
        throw v0;
    }

    protected abstract void c1(org.bson.f p0);

    public void close() {
        this.f = 1;
    }

    protected abstract void d1(boolean p0);

    protected abstract void e1(org.bson.l p0);

    public void f(boolean p0) {
        new AbstractBsonWriter$State[][2][0] = AbstractBsonWriter$State.VALUE;
        new AbstractBsonWriter$State[][2][1] = AbstractBsonWriter$State.INITIAL;
        this.a1("writeBoolean", new AbstractBsonWriter$State[][2]);
        this.d1(p0);
        AbstractBsonWriter$State p0 = this.C1();
        this.P1(p0);
    }

    protected abstract void f1(long p0);

    protected abstract void g1(org.bson.types.Decimal128 p0);

    protected abstract void h1(double p0);

    public void i() {
        new AbstractBsonWriter$State[][1][0] = AbstractBsonWriter$State.VALUE;
        this.a1("writeNull", new AbstractBsonWriter$State[][1]);
        this.r1();
        AbstractBsonWriter$State v0 = this.C1();
        this.P1(v0);
    }

    protected abstract void i1();

    protected boolean isClosed() {
        return this.f;
    }

    public void j0(String p0) {
        a.d("value", p0);
        new AbstractBsonWriter$State[][1][0] = AbstractBsonWriter$State.VALUE;
        this.a1("writeJavaScript", new AbstractBsonWriter$State[][1]);
        this.m1(p0);
        AbstractBsonWriter$State p0 = this.C1();
        this.P1(p0);
    }

    protected abstract void j1();

    protected abstract void k1(int p0);

    public void l() {
        new AbstractBsonWriter$State[][1][0] = AbstractBsonWriter$State.VALUE;
        this.a1("writeMaxKey", new AbstractBsonWriter$State[][1]);
        this.o1();
        AbstractBsonWriter$State v0 = this.C1();
        this.P1(v0);
    }

    protected abstract void l1(long p0);

    protected abstract void m1(String p0);

    public void n(org.bson.f p0) {
        a.d("value", p0);
        new AbstractBsonWriter$State[][2][0] = AbstractBsonWriter$State.VALUE;
        new AbstractBsonWriter$State[][2][1] = AbstractBsonWriter$State.INITIAL;
        this.a1("writeBinaryData", new AbstractBsonWriter$State[][2]);
        this.c1(p0);
        AbstractBsonWriter$State p0 = this.C1();
        this.P1(p0);
    }

    protected abstract void n1(String p0);

    protected abstract void o1();

    public void p(org.bson.b0 p0) {
        a.d("value", p0);
        new AbstractBsonWriter$State[][1][0] = AbstractBsonWriter$State.VALUE;
        this.a1("writeRegularExpression", new AbstractBsonWriter$State[][1]);
        this.t1(p0);
        AbstractBsonWriter$State p0 = this.C1();
        this.P1(p0);
    }

    protected abstract void p1();

    public void q0(long p0) {
        new AbstractBsonWriter$State[][2][0] = AbstractBsonWriter$State.VALUE;
        new AbstractBsonWriter$State[][2][1] = AbstractBsonWriter$State.INITIAL;
        this.a1("writeDateTime", new AbstractBsonWriter$State[][2]);
        this.f1(p0, p1);
        AbstractBsonWriter$State p0 = this.C1();
        this.P1(p0);
    }

    protected void q1(String p0) {
        return;
    }

    protected abstract void r1();

    public void s0(org.bson.a0 p0) {
        a.d("reader", p0);
        this.I1(p0, 0);
    }

    protected abstract void s1(org.bson.types.ObjectId p0);

    protected abstract void t1(org.bson.b0 p0);

    protected abstract void u1();

    protected abstract void v1();

    protected abstract void w1(String p0);

    public void writeDouble(double p0) {
        new AbstractBsonWriter$State[][2][0] = AbstractBsonWriter$State.VALUE;
        new AbstractBsonWriter$State[][2][1] = AbstractBsonWriter$State.INITIAL;
        this.a1("writeDBPointer", new AbstractBsonWriter$State[][2]);
        this.h1(p0, p1);
        AbstractBsonWriter$State p0 = this.C1();
        this.P1(p0);
    }

    public void writeInt32(int p0) {
        new AbstractBsonWriter$State[][1][0] = AbstractBsonWriter$State.VALUE;
        this.a1("writeInt32", new AbstractBsonWriter$State[][1]);
        this.k1(p0);
        AbstractBsonWriter$State p0 = this.C1();
        this.P1(p0);
    }

    public void writeInt64(long p0) {
        new AbstractBsonWriter$State[][1][0] = AbstractBsonWriter$State.VALUE;
        this.a1("writeInt64", new AbstractBsonWriter$State[][1]);
        this.l1(p0, p1);
        AbstractBsonWriter$State p0 = this.C1();
        this.P1(p0);
    }

    public void writeString(String p0) {
        a.d("value", p0);
        new AbstractBsonWriter$State[][1][0] = AbstractBsonWriter$State.VALUE;
        this.a1("writeString", new AbstractBsonWriter$State[][1]);
        this.w1(p0);
        AbstractBsonWriter$State p0 = this.C1();
        this.P1(p0);
    }

    protected abstract void x1(String p0);

    protected abstract void y1(org.bson.e0 p0);

    public void z0() {
        new AbstractBsonWriter$State[][1][0] = AbstractBsonWriter$State.NAME;
        this.a1("writeEndDocument", new AbstractBsonWriter$State[][1]);
        AbstractBsonWriter$b v1 = this.A1();
        BsonContextType v1 = v1.c();
        if (v1 != BsonContextType.DOCUMENT) {
            if (v1 != BsonContextType.SCOPE_DOCUMENT) {
                new BsonContextType[][2][0] = BsonContextType.DOCUMENT;
                new BsonContextType[][2][1] = BsonContextType.SCOPE_DOCUMENT;
                this.Q1("WriteEndDocument", v1, new BsonContextType[][2]);
            }
        }
        AbstractBsonWriter$b v1 = this.d.d();
        if (v1 != 0) {
            AbstractBsonWriter$b v1 = this.d.d();
            String v1 = AbstractBsonWriter$b.a(v1);
            if (v1 != 0) {
                this.b.pop();
            }
        }
        this.e = (this.e - 1);
        this.j1();
        AbstractBsonWriter$b v0 = this.A1();
        if (v0 != 0) {
            AbstractBsonWriter$b v0 = this.A1();
            BsonContextType v0 = v0.c();
            if (v0 == BsonContextType.TOP_LEVEL) {
            } else {
                AbstractBsonWriter$State v0 = this.C1();
                this.P1(v0);
            } else {
                this.P1(AbstractBsonWriter$State.DONE);
            }
        }
    }

    protected abstract void z1();

    // === Inner / Anonymous Class: AbstractBsonWriter$a ===
    // Source file: SourceFile
    abstract class AbstractBsonWriter$a {
        static final int[] a;

        static {
            BsonType[] v0 = BsonType.values();
            AbstractBsonWriter$a.a = new int[][v0.length];
            try {
                int v1 = BsonType.DOCUMENT.ordinal();
                new int[][v0.length][v1] = 1;
            }
            catch (NoSuchFieldError e) {
                try {
                    int v1 = BsonType.ARRAY.ordinal();
                    AbstractBsonWriter$a.a[v1] = 2;
                }
                catch (NoSuchFieldError e) {
                    try {
                        int v1 = BsonType.DOUBLE.ordinal();
                        AbstractBsonWriter$a.a[v1] = 3;
                    }
                    catch (NoSuchFieldError e) {
                        try {
                            int v1 = BsonType.STRING.ordinal();
                            AbstractBsonWriter$a.a[v1] = 4;
                        }
                        catch (NoSuchFieldError e) {
                            try {
                                int v1 = BsonType.BINARY.ordinal();
                                AbstractBsonWriter$a.a[v1] = 5;
                            }
                            catch (NoSuchFieldError e) {
                                try {
                                    int v1 = BsonType.UNDEFINED.ordinal();
                                    AbstractBsonWriter$a.a[v1] = 6;
                                }
                                catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = BsonType.OBJECT_ID.ordinal();
                                    AbstractBsonWriter$a.a[v1] = 7;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = BsonType.BOOLEAN.ordinal();
                                    AbstractBsonWriter$a.a[v1] = 8;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = BsonType.DATE_TIME.ordinal();
                                    AbstractBsonWriter$a.a[v1] = 9;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = BsonType.NULL.ordinal();
                                    AbstractBsonWriter$a.a[v1] = 10;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = BsonType.REGULAR_EXPRESSION.ordinal();
                                    AbstractBsonWriter$a.a[v1] = 11;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = BsonType.JAVASCRIPT.ordinal();
                                    AbstractBsonWriter$a.a[v1] = 12;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = BsonType.SYMBOL.ordinal();
                                    AbstractBsonWriter$a.a[v1] = 13;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = BsonType.JAVASCRIPT_WITH_SCOPE.ordinal();
                                    AbstractBsonWriter$a.a[v1] = 14;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = BsonType.INT32.ordinal();
                                    AbstractBsonWriter$a.a[v1] = 15;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = BsonType.TIMESTAMP.ordinal();
                                    AbstractBsonWriter$a.a[v1] = 16;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = BsonType.INT64.ordinal();
                                    AbstractBsonWriter$a.a[v1] = 17;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = BsonType.DECIMAL128.ordinal();
                                    AbstractBsonWriter$a.a[v1] = 18;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = BsonType.MIN_KEY.ordinal();
                                    AbstractBsonWriter$a.a[v1] = 19;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = BsonType.DB_POINTER.ordinal();
                                    AbstractBsonWriter$a.a[v1] = 20;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = BsonType.MAX_KEY.ordinal();
                                    AbstractBsonWriter$a.a[v1] = 21;
                                    }
                                    catch (NoSuchFieldError e) {
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: AbstractBsonWriter$b ===
    // Source file: SourceFile
    public abstract class AbstractBsonWriter$b {
        private final org.bson.AbstractBsonWriter$b a;
        private final org.bson.BsonContextType b;
        private String c;
        final org.bson.AbstractBsonWriter d;

        public AbstractBsonWriter$b(org.bson.AbstractBsonWriter p0, org.bson.AbstractBsonWriter$b p1, org.bson.BsonContextType p2) {
            this.d = p0;
            super();
            this.a = p1;
            this.b = p2;
        }

        static String a(org.bson.AbstractBsonWriter$b p0) {
            return p0.c;
        }

        static String b(org.bson.AbstractBsonWriter$b p0, String p1) {
            p0.c = p1;
            return p1;
        }

        public org.bson.BsonContextType c() {
            return this.b;
        }

        public org.bson.AbstractBsonWriter$b d() {
            return this.a;
        }

    }

    // === Inner / Anonymous Class: AbstractBsonWriter$State ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lorg/bson/AbstractBsonWriter$State;>;
    public final enum AbstractBsonWriter$State {
        private static final org.bson.AbstractBsonWriter$State[] $VALUES;
        public static final org.bson.AbstractBsonWriter$State CLOSED;
        public static final org.bson.AbstractBsonWriter$State DONE;
        public static final org.bson.AbstractBsonWriter$State INITIAL;
        public static final org.bson.AbstractBsonWriter$State NAME;
        public static final org.bson.AbstractBsonWriter$State SCOPE_DOCUMENT;
        public static final org.bson.AbstractBsonWriter$State VALUE;

        static {
            AbstractBsonWriter$State v0 = new AbstractBsonWriter$State("INITIAL", 0);
            AbstractBsonWriter$State.INITIAL = v0;
            AbstractBsonWriter$State v1 = new AbstractBsonWriter$State("NAME", 1);
            AbstractBsonWriter$State.NAME = v1;
            AbstractBsonWriter$State v3 = new AbstractBsonWriter$State("VALUE", 2);
            AbstractBsonWriter$State.VALUE = v3;
            AbstractBsonWriter$State v5 = new AbstractBsonWriter$State("SCOPE_DOCUMENT", 3);
            AbstractBsonWriter$State.SCOPE_DOCUMENT = v5;
            AbstractBsonWriter$State v7 = new AbstractBsonWriter$State("DONE", 4);
            AbstractBsonWriter$State.DONE = v7;
            AbstractBsonWriter$State v9 = new AbstractBsonWriter$State("CLOSED", 5);
            AbstractBsonWriter$State.CLOSED = v9;
            new AbstractBsonWriter$State[][6][0] = v0;
            new AbstractBsonWriter$State[][6][1] = v1;
            new AbstractBsonWriter$State[][6][2] = v3;
            new AbstractBsonWriter$State[][6][3] = v5;
            new AbstractBsonWriter$State[][6][4] = v7;
            new AbstractBsonWriter$State[][6][5] = v9;
            AbstractBsonWriter$State.$VALUES = new AbstractBsonWriter$State[][6];
        }

        // Signature: ()V
        private AbstractBsonWriter$State(String p0, int p1) {
            super(p0, p1);
        }

        public static org.bson.AbstractBsonWriter$State valueOf(String p0) {
            Enum p0 = Enum.valueOf(AbstractBsonWriter$State.class, p0);
            return ((AbstractBsonWriter$State) p0);
        }

        public static org.bson.AbstractBsonWriter$State[] values() {
            Object v0 = AbstractBsonWriter$State.$VALUES.clone();
            return ((AbstractBsonWriter$State[]) v0);
        }

    }
}
