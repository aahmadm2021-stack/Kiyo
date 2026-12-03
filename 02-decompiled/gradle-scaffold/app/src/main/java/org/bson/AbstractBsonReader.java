package org.bson;

import java.util.Arrays;
import java.util.List;
import org.bson.types.Decimal128;
import org.bson.types.ObjectId;

// Source file: SourceFile
public abstract class AbstractBsonReader implements org.bson.a0 {
    private org.bson.AbstractBsonReader$State a;
    private org.bson.AbstractBsonReader$b b;
    private org.bson.BsonType c;
    private String d;
    private boolean e;

    protected AbstractBsonReader() {
        super();
        this.a = AbstractBsonReader$State.INITIAL;
    }

    static String F(org.bson.AbstractBsonReader p0, String p1) {
        p0.d = p1;
        return p1;
    }

    static org.bson.AbstractBsonReader$State b(org.bson.AbstractBsonReader p0) {
        return p0.a;
    }

    static org.bson.AbstractBsonReader$State f(org.bson.AbstractBsonReader p0, org.bson.AbstractBsonReader$State p1) {
        p0.a = p1;
        return p1;
    }

    static org.bson.AbstractBsonReader$b i(org.bson.AbstractBsonReader p0) {
        return p0.b;
    }

    static org.bson.BsonType l(org.bson.AbstractBsonReader p0) {
        return p0.c;
    }

    static org.bson.BsonType n(org.bson.AbstractBsonReader p0, org.bson.BsonType p1) {
        p0.c = p1;
        return p1;
    }

    static String p(org.bson.AbstractBsonReader p0) {
        return p0.d;
    }

    private void u1() {
        AbstractBsonReader$b v1 = this.n1();
        BsonContextType v1 = v1.c();
        int v1 = v1.ordinal();
        if (AbstractBsonReader$a.a[v1] != 1) {
            if (AbstractBsonReader$a.a[v1] != 2) {
                if (AbstractBsonReader$a.a[v1] == 4) {
                    this.t1(AbstractBsonReader$State.DONE);
                } else {
                    AbstractBsonReader$b v2 = this.n1();
                    BsonContextType v2 = v2.c();
                    new Object[][1][0] = v2;
                    String v1 = String.format("Unexpected ContextType %s.", new Object[][1]);
                    BSONException v0 = new BSONException(v1);
                    throw v0;
                    this.t1(AbstractBsonReader$State.TYPE);
                }
            }
        }
    }

    public String C() {
        this.G("readSymbol", BsonType.SYMBOL);
        AbstractBsonReader$State v0 = this.o1();
        this.t1(v0);
        String v0 = this.i1();
        return v0;
    }

    public org.bson.b0 E0() {
        this.G("readRegularExpression", BsonType.REGULAR_EXPRESSION);
        AbstractBsonReader$State v0 = this.o1();
        this.t1(v0);
        b0 v0 = this.e1();
        return v0;
    }

    public String F0() {
        if (this.a == AbstractBsonReader$State.TYPE) {
            this.O0();
        }
        if (this.a != AbstractBsonReader$State.NAME) {
            new AbstractBsonReader$State[][1][0] = AbstractBsonReader$State.NAME;
            this.y1("readName", new AbstractBsonReader$State[][1]);
        }
        this.a = AbstractBsonReader$State.VALUE;
        return this.d;
    }

    protected void G(String p0, org.bson.BsonType p1) {
        boolean v0 = this.isClosed();
        if (v0 == 0) {
            this.z1(p0, p1);
            return;
        }
        IllegalStateException p0 = new IllegalStateException("BsonWriter is closed");
        throw p0;
    }

    protected abstract int I();

    protected abstract void I0();

    protected abstract int N0();

    public long O() {
        this.G("readDateTime", BsonType.DATE_TIME);
        AbstractBsonReader$State v0 = this.o1();
        this.t1(v0);
        long v0 = this.j0();
        return v0;
    }

    public abstract org.bson.BsonType O0();

    protected abstract byte P();

    public void R() {
        this.G("readStartArray", BsonType.ARRAY);
        this.f1();
        this.t1(AbstractBsonReader$State.TYPE);
    }

    public int S0() {
        this.G("readBinaryData", BsonType.BINARY);
        int v0 = this.I();
        return v0;
    }

    protected abstract long T0();

    protected abstract String V0();

    protected abstract org.bson.f W();

    public org.bson.BsonType X0() {
        return this.c;
    }

    protected abstract boolean Y();

    public String Z() {
        this.G("readJavaScriptWithScope", BsonType.JAVASCRIPT_WITH_SCOPE);
        this.t1(AbstractBsonReader$State.SCOPE_DOCUMENT);
        String v0 = this.Z0();
        return v0;
    }

    protected abstract String Z0();

    protected abstract void a1();

    public void b0() {
        this.G("readMaxKey", BsonType.MAX_KEY);
        AbstractBsonReader$State v0 = this.o1();
        this.t1(v0);
        this.a1();
    }

    protected abstract void b1();

    protected abstract org.bson.l c0();

    protected abstract void c1();

    public void close() {
        this.e = 1;
    }

    public org.bson.types.ObjectId d() {
        this.G("readObjectId", BsonType.OBJECT_ID);
        AbstractBsonReader$State v0 = this.o1();
        this.t1(v0);
        ObjectId v0 = this.d1();
        return v0;
    }

    protected abstract org.bson.types.ObjectId d1();

    public void e0() {
        boolean v0 = this.isClosed();
        if (v0 == 0) {
            AbstractBsonReader$b v0 = this.n1();
            BsonContextType v0 = v0.c();
            if (v0 != BsonContextType.ARRAY) {
                AbstractBsonReader$b v0 = this.n1();
                BsonContextType v0 = v0.c();
                new BsonContextType[][1][0] = BsonContextType.ARRAY;
                this.x1("readEndArray", v0, new BsonContextType[][1]);
            }
            AbstractBsonReader$State v0 = this.p1();
            if (v0 == AbstractBsonReader$State.TYPE) {
                this.O0();
            }
            AbstractBsonReader$State v0 = this.p1();
            if (v0 != AbstractBsonReader$State.END_OF_ARRAY) {
                new AbstractBsonReader$State[][1][0] = AbstractBsonReader$State.END_OF_ARRAY;
                this.y1("ReadEndArray", new AbstractBsonReader$State[][1]);
            }
            this.z0();
            this.u1();
            return;
        }
        IllegalStateException v0 = new IllegalStateException("BSONBinaryWriter");
        throw v0;
    }

    protected abstract org.bson.b0 e1();

    protected abstract void f1();

    public int g() {
        this.G("readInt32", BsonType.INT32);
        AbstractBsonReader$State v0 = this.o1();
        this.t1(v0);
        int v0 = this.N0();
        return v0;
    }

    protected abstract void g1();

    public long h() {
        this.G("readInt64", BsonType.INT64);
        AbstractBsonReader$State v0 = this.o1();
        this.t1(v0);
        long v0 = this.T0();
        return v0;
    }

    protected abstract String h1();

    protected abstract String i1();

    protected boolean isClosed() {
        return this.e;
    }

    public org.bson.f j() {
        this.G("readBinaryData", BsonType.BINARY);
        AbstractBsonReader$State v0 = this.o1();
        this.t1(v0);
        f v0 = this.W();
        return v0;
    }

    protected abstract long j0();

    protected abstract org.bson.e0 j1();

    public org.bson.types.Decimal128 k() {
        this.G("readDecimal", BsonType.DECIMAL128);
        AbstractBsonReader$State v0 = this.o1();
        this.t1(v0);
        Decimal128 v0 = this.q0();
        return v0;
    }

    protected abstract void k1();

    protected abstract void l1();

    protected abstract void m1();

    protected org.bson.AbstractBsonReader$b n1() {
        return this.b;
    }

    protected org.bson.AbstractBsonReader$State o1() {
        BsonContextType v1 = this.b.c();
        int v1 = v1.ordinal();
        if (AbstractBsonReader$a.a[v1] != 1) {
            if (AbstractBsonReader$a.a[v1] != 2) {
                if (AbstractBsonReader$a.a[v1] != 3) {
                    if (AbstractBsonReader$a.a[v1] == 4) {
                        return AbstractBsonReader$State.DONE;
                    }
                    BsonContextType v2 = this.b.c();
                    new Object[][1][0] = v2;
                    String v1 = String.format("Unexpected ContextType %s.", new Object[][1]);
                    BSONException v0 = new BSONException(v1);
                    throw v0;
                }
            }
        }
        return AbstractBsonReader$State.TYPE;
    }

    public String p0() {
        this.G("readJavaScript", BsonType.JAVASCRIPT);
        AbstractBsonReader$State v0 = this.o1();
        this.t1(v0);
        String v0 = this.V0();
        return v0;
    }

    public org.bson.AbstractBsonReader$State p1() {
        return this.a;
    }

    protected abstract org.bson.types.Decimal128 q0();

    protected void q1(org.bson.AbstractBsonReader$b p0) {
        this.b = p0;
    }

    public void r0() {
        boolean v0 = this.isClosed();
        if (v0 == 0) {
            AbstractBsonReader$b v0 = this.n1();
            BsonContextType v0 = v0.c();
            if (v0 != BsonContextType.DOCUMENT) {
                AbstractBsonReader$b v0 = this.n1();
                BsonContextType v0 = v0.c();
                if (v0 != BsonContextType.SCOPE_DOCUMENT) {
                    AbstractBsonReader$b v0 = this.n1();
                    BsonContextType v0 = v0.c();
                    new BsonContextType[][2][0] = BsonContextType.DOCUMENT;
                    new BsonContextType[][2][1] = BsonContextType.SCOPE_DOCUMENT;
                    this.x1("readEndDocument", v0, new BsonContextType[][2]);
                }
            }
            AbstractBsonReader$State v0 = this.p1();
            if (v0 == AbstractBsonReader$State.TYPE) {
                this.O0();
            }
            AbstractBsonReader$State v0 = this.p1();
            if (v0 != AbstractBsonReader$State.END_OF_DOCUMENT) {
                new AbstractBsonReader$State[][1][0] = AbstractBsonReader$State.END_OF_DOCUMENT;
                this.y1("readEndDocument", new AbstractBsonReader$State[][1]);
            }
            this.I0();
            this.u1();
            return;
        }
        IllegalStateException v0 = new IllegalStateException("BSONBinaryWriter");
        throw v0;
    }

    protected void r1(org.bson.BsonType p0) {
        this.c = p0;
    }

    public boolean readBoolean() {
        this.G("readBoolean", BsonType.BOOLEAN);
        AbstractBsonReader$State v0 = this.o1();
        this.t1(v0);
        boolean v0 = this.Y();
        return v0;
    }

    public double readDouble() {
        this.G("readDouble", BsonType.DOUBLE);
        AbstractBsonReader$State v0 = this.o1();
        this.t1(v0);
        double v0 = this.s0();
        return v0;
    }

    public void readNull() {
        this.G("readNull", BsonType.NULL);
        AbstractBsonReader$State v0 = this.o1();
        this.t1(v0);
        this.c1();
    }

    public String readString() {
        this.G("readString", BsonType.STRING);
        AbstractBsonReader$State v0 = this.o1();
        this.t1(v0);
        String v0 = this.h1();
        return v0;
    }

    protected abstract double s0();

    protected void s1(String p0) {
        this.d = p0;
    }

    public org.bson.l t() {
        this.G("readDBPointer", BsonType.DB_POINTER);
        AbstractBsonReader$State v0 = this.o1();
        this.t1(v0);
        l v0 = this.c0();
        return v0;
    }

    protected void t1(org.bson.AbstractBsonReader$State p0) {
        this.a = p0;
    }

    public void u0() {
        this.G("readUndefined", BsonType.UNDEFINED);
        AbstractBsonReader$State v0 = this.o1();
        this.t1(v0);
        this.k1();
    }

    public org.bson.e0 v() {
        this.G("readTimestamp", BsonType.TIMESTAMP);
        AbstractBsonReader$State v0 = this.o1();
        this.t1(v0);
        e0 v0 = this.j1();
        return v0;
    }

    public byte v0() {
        this.G("readBinaryData", BsonType.BINARY);
        byte v0 = this.P();
        return v0;
    }

    public void v1() {
        boolean v0 = this.isClosed();
        if (v0 == 0) {
            AbstractBsonReader$State v0 = this.p1();
            if (v0 != AbstractBsonReader$State.NAME) {
                new AbstractBsonReader$State[][1][0] = AbstractBsonReader$State.NAME;
                this.y1("skipName", new AbstractBsonReader$State[][1]);
            }
            this.t1(AbstractBsonReader$State.VALUE);
            this.l1();
            return;
        }
        IllegalStateException v0 = new IllegalStateException("This instance has been closed");
        throw v0;
    }

    public void w0() {
        this.G("readStartDocument", BsonType.DOCUMENT);
        this.g1();
        this.t1(AbstractBsonReader$State.TYPE);
    }

    public void w1() {
        boolean v0 = this.isClosed();
        if (v0 == 0) {
            AbstractBsonReader$State v0 = this.p1();
            if (v0 != AbstractBsonReader$State.VALUE) {
                new AbstractBsonReader$State[][1][0] = AbstractBsonReader$State.VALUE;
                this.y1("skipValue", new AbstractBsonReader$State[][1]);
            }
            this.m1();
            this.t1(AbstractBsonReader$State.TYPE);
            return;
        }
        IllegalStateException v0 = new IllegalStateException("BSONBinaryWriter");
        throw v0;
    }

    public void x() {
        this.G("readMinKey", BsonType.MIN_KEY);
        AbstractBsonReader$State v0 = this.o1();
        this.t1(v0);
        this.b1();
    }

    protected void x1(String p0, org.bson.BsonContextType p1, org.bson.BsonContextType[] p2) {
        List p2 = Arrays.asList(p2);
        String p2 = o0.a(" or ", p2);
        new Object[][3][0] = p0;
        new Object[][3][1] = p2;
        new Object[][3][2] = p1;
        String p0 = String.format("%s can only be called when ContextType is %s, not when ContextType is %s.", new Object[][3]);
        BsonInvalidOperationException p1 = new BsonInvalidOperationException(p0);
        throw p1;
    }

    protected void y1(String p0, org.bson.AbstractBsonReader$State[] p1) {
        List p1 = Arrays.asList(p1);
        String p1 = o0.a(" or ", p1);
        new Object[][3][0] = p0;
        new Object[][3][1] = p1;
        new Object[][3][2] = this.a;
        String p0 = String.format("%s can only be called when State is %s, not when State is %s.", new Object[][3]);
        BsonInvalidOperationException p1 = new BsonInvalidOperationException(p0);
        throw p1;
    }

    protected abstract void z0();

    protected void z1(String p0, org.bson.BsonType p1) {
        if (this.a != AbstractBsonReader$State.INITIAL) {
            if (this.a != AbstractBsonReader$State.SCOPE_DOCUMENT) {
                if (this.a == AbstractBsonReader$State.TYPE) {
                    this.O0();
                }
                if (this.a == AbstractBsonReader$State.NAME) {
                    this.v1();
                }
                if (this.a != AbstractBsonReader$State.VALUE) {
                    new AbstractBsonReader$State[][1][0] = AbstractBsonReader$State.VALUE;
                    this.y1(p0, new AbstractBsonReader$State[][1]);
                }
                if (this.c == p1) {
                    return;
                }
                new Object[][3][0] = p0;
                new Object[][3][1] = p1;
                new Object[][3][2] = this.c;
                String p0 = String.format("%s can only be called when CurrentBSONType is %s, not when CurrentBSONType is %s.", new Object[][3]);
                BsonInvalidOperationException v0 = new BsonInvalidOperationException(p0);
                throw v0;
            }
        }
    }

    // === Inner / Anonymous Class: AbstractBsonReader$a ===
    // Source file: SourceFile
    abstract class AbstractBsonReader$a {
        static final int[] a;

        static {
            BsonContextType[] v0 = BsonContextType.values();
            AbstractBsonReader$a.a = new int[][v0.length];
            try {
                int v1 = BsonContextType.ARRAY.ordinal();
                new int[][v0.length][v1] = 1;
            }
            catch (NoSuchFieldError e) {
                try {
                    int v1 = BsonContextType.DOCUMENT.ordinal();
                    AbstractBsonReader$a.a[v1] = 2;
                }
                catch (NoSuchFieldError e) {
                    try {
                        int v1 = BsonContextType.SCOPE_DOCUMENT.ordinal();
                        AbstractBsonReader$a.a[v1] = 3;
                    }
                    catch (NoSuchFieldError e) {
                        try {
                            int v1 = BsonContextType.TOP_LEVEL.ordinal();
                            AbstractBsonReader$a.a[v1] = 4;
                        }
                        catch (NoSuchFieldError e) {
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: AbstractBsonReader$b ===
    // Source file: SourceFile
    public abstract class AbstractBsonReader$b {
        private final org.bson.AbstractBsonReader$b a;
        private final org.bson.BsonContextType b;
        final org.bson.AbstractBsonReader c;

        protected AbstractBsonReader$b(org.bson.AbstractBsonReader p0, org.bson.AbstractBsonReader$b p1, org.bson.BsonContextType p2) {
            this.c = p0;
            super();
            this.a = p1;
            this.b = p2;
        }

        static org.bson.AbstractBsonReader$b a(org.bson.AbstractBsonReader$b p0) {
            return p0.a;
        }

        static org.bson.BsonContextType b(org.bson.AbstractBsonReader$b p0) {
            return p0.b;
        }

        protected org.bson.BsonContextType c() {
            return this.b;
        }

        protected org.bson.AbstractBsonReader$b d() {
            return this.a;
        }

    }

    // === Inner / Anonymous Class: AbstractBsonReader$c ===
    // Source file: SourceFile
    public abstract class AbstractBsonReader$c {
        private final org.bson.AbstractBsonReader$State a;
        private final org.bson.AbstractBsonReader$b b;
        private final org.bson.BsonContextType c;
        private final org.bson.BsonType d;
        private final String e;
        final org.bson.AbstractBsonReader f;

        protected AbstractBsonReader$c(org.bson.AbstractBsonReader p0) {
            this.f = p0;
            super();
            AbstractBsonReader$State v0 = AbstractBsonReader.b(p0);
            this.a = v0;
            AbstractBsonReader$b v0 = AbstractBsonReader.i(p0);
            AbstractBsonReader$b v0 = AbstractBsonReader$b.a(v0);
            this.b = v0;
            AbstractBsonReader$b v0 = AbstractBsonReader.i(p0);
            BsonContextType v0 = AbstractBsonReader$b.b(v0);
            this.c = v0;
            BsonType v0 = AbstractBsonReader.l(p0);
            this.d = v0;
            String p0 = AbstractBsonReader.p(p0);
            this.e = p0;
        }

        protected org.bson.BsonContextType a() {
            return this.c;
        }

        protected org.bson.AbstractBsonReader$b b() {
            return this.b;
        }

        public void c() {
            AbstractBsonReader.f(this.f, this.a);
            AbstractBsonReader.n(this.f, this.d);
            AbstractBsonReader.F(this.f, this.e);
        }

    }

    // === Inner / Anonymous Class: AbstractBsonReader$State ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lorg/bson/AbstractBsonReader$State;>;
    public final enum AbstractBsonReader$State {
        private static final org.bson.AbstractBsonReader$State[] $VALUES;
        public static final org.bson.AbstractBsonReader$State CLOSED;
        public static final org.bson.AbstractBsonReader$State DONE;
        public static final org.bson.AbstractBsonReader$State END_OF_ARRAY;
        public static final org.bson.AbstractBsonReader$State END_OF_DOCUMENT;
        public static final org.bson.AbstractBsonReader$State INITIAL;
        public static final org.bson.AbstractBsonReader$State NAME;
        public static final org.bson.AbstractBsonReader$State SCOPE_DOCUMENT;
        public static final org.bson.AbstractBsonReader$State TYPE;
        public static final org.bson.AbstractBsonReader$State VALUE;

        static {
            AbstractBsonReader$State v0 = new AbstractBsonReader$State("INITIAL", 0);
            AbstractBsonReader$State.INITIAL = v0;
            AbstractBsonReader$State v1 = new AbstractBsonReader$State("TYPE", 1);
            AbstractBsonReader$State.TYPE = v1;
            AbstractBsonReader$State v3 = new AbstractBsonReader$State("NAME", 2);
            AbstractBsonReader$State.NAME = v3;
            AbstractBsonReader$State v5 = new AbstractBsonReader$State("VALUE", 3);
            AbstractBsonReader$State.VALUE = v5;
            AbstractBsonReader$State v7 = new AbstractBsonReader$State("SCOPE_DOCUMENT", 4);
            AbstractBsonReader$State.SCOPE_DOCUMENT = v7;
            AbstractBsonReader$State v9 = new AbstractBsonReader$State("END_OF_DOCUMENT", 5);
            AbstractBsonReader$State.END_OF_DOCUMENT = v9;
            AbstractBsonReader$State v11 = new AbstractBsonReader$State("END_OF_ARRAY", 6);
            AbstractBsonReader$State.END_OF_ARRAY = v11;
            AbstractBsonReader$State v13 = new AbstractBsonReader$State("DONE", 7);
            AbstractBsonReader$State.DONE = v13;
            AbstractBsonReader$State v15 = new AbstractBsonReader$State("CLOSED", 8);
            AbstractBsonReader$State.CLOSED = v15;
            new AbstractBsonReader$State[][9][0] = v0;
            new AbstractBsonReader$State[][9][1] = v1;
            new AbstractBsonReader$State[][9][2] = v3;
            new AbstractBsonReader$State[][9][3] = v5;
            new AbstractBsonReader$State[][9][4] = v7;
            new AbstractBsonReader$State[][9][5] = v9;
            new AbstractBsonReader$State[][9][6] = v11;
            new AbstractBsonReader$State[][9][7] = v13;
            new AbstractBsonReader$State[][9][8] = v15;
            AbstractBsonReader$State.$VALUES = new AbstractBsonReader$State[][9];
        }

        // Signature: ()V
        private AbstractBsonReader$State(String p0, int p1) {
            super(p0, p1);
        }

        public static org.bson.AbstractBsonReader$State valueOf(String p0) {
            Enum p0 = Enum.valueOf(AbstractBsonReader$State.class, p0);
            return ((AbstractBsonReader$State) p0);
        }

        public static org.bson.AbstractBsonReader$State[] values() {
            Object v0 = AbstractBsonReader$State.$VALUES.clone();
            return ((AbstractBsonReader$State[]) v0);
        }

    }
}
