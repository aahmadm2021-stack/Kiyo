package org.bson;

import gc.a;
import java.nio.ByteBuffer;
import jc.b;
import jc.c;
import jc.e;
import org.bson.types.Decimal128;
import org.bson.types.ObjectId;

// Source file: SourceFile
public class g extends org.bson.AbstractBsonReader {
    private final jc.b f;
    private org.bson.g$c g;

    public g(java.nio.ByteBuffer p0) {
        Object p0 = a.d("byteBuffer", p0);
        k0 v1 = new k0(((ByteBuffer) p0));
        e v0 = new e(v1);
        super(v0);
    }

    public g(jc.b p0) {
        super();
        if (p0 != 0) {
            this.f = p0;
            new g$b().<init>(this, 0, BsonContextType.TOP_LEVEL, 0, 0);
            this.q1(new g$b());
            return;
        }
        IllegalArgumentException p0 = new IllegalArgumentException("bsonInput is null");
        throw p0;
    }

    static jc.b A1(org.bson.g p0) {
        return p0.f;
    }

    private int E1() {
        int v0 = this.f.g();
        if (v0 >= 0) {
            return v0;
        }
        Integer v0 = Integer.valueOf(v0);
        new Object[][1][0] = v0;
        String v0 = String.format("Size %s is not valid because it is negative.", new Object[][1]);
        BsonSerializationException v1 = new BsonSerializationException(v0);
        throw v1;
    }

    public jc.b B1() {
        return this.f;
    }

    protected org.bson.g$b C1() {
        AbstractBsonReader$b v0 = this.n1();
        return ((g$b) v0);
    }

    public void D1() {
        if (this.g == 0) {
            g$c v0 = new g$c(this);
            this.g = v0;
            return;
        }
        BSONException v0 = new BSONException("A mark already exists; it needs to be reset before creating a new one");
        throw v0;
    }

    public void F1() {
        if (this.g != 0) {
            this.g.c();
            this.g = 0;
            return;
        }
        BSONException v0 = new BSONException("trying to reset a mark before creating it");
        throw v0;
    }

    protected int I() {
        this.D1();
        int v0 = this.E1();
        this.F1();
        return v0;
    }

    protected void I0() {
        g$b v0 = this.C1();
        int v1 = this.f.getPosition();
        g$b v0 = v0.h(v1);
        this.q1(v0);
        g$b v0 = this.C1();
        BsonContextType v0 = v0.c();
        if (v0 == BsonContextType.JAVASCRIPT_WITH_SCOPE) {
            g$b v0 = this.C1();
            int v1 = this.f.getPosition();
            g$b v0 = v0.h(v1);
            this.q1(v0);
        }
    }

    protected int N0() {
        int v0 = this.f.g();
        return v0;
    }

    public org.bson.BsonType O0() {
        boolean v0 = this.isClosed();
        if (v0 == 0) {
            AbstractBsonReader$State v0 = this.p1();
            if (v0 != AbstractBsonReader$State.INITIAL) {
                AbstractBsonReader$State v0 = this.p1();
                if (v0 != AbstractBsonReader$State.DONE) {
                    AbstractBsonReader$State v0 = this.p1();
                    if (v0 == AbstractBsonReader$State.SCOPE_DOCUMENT) {
                    } else {
                        AbstractBsonReader$State v0 = this.p1();
                        if (v0 != AbstractBsonReader$State.TYPE) {
                            new AbstractBsonReader$State[][1][0] = AbstractBsonReader$State.TYPE;
                            this.y1("ReadBSONType", new AbstractBsonReader$State[][1]);
                        }
                        byte v0 = this.f.readByte();
                        BsonType v1 = BsonType.findByValue(v0);
                        if (v1 != 0) {
                            this.r1(v1);
                            BsonType v0 = this.X0();
                            if (v0 == BsonType.END_OF_DOCUMENT) {
                                g$b v6 = this.C1();
                                BsonContextType v6 = v6.c();
                                int v6 = v6.ordinal();
                                if (g$a.a[v6] != 1) {
                                if (g$a.a[v6] != 2) {
                                if (g$a.a[v6] != 3) { /* -> :cond_63 */ }
                                g$b v3 = this.C1();
                                BsonContextType v3 = v3.c();
                                new Object[][1][0] = v3;
                                String v1 = String.format("BSONType EndOfDocument is not valid when ContextType is %s.", new Object[][1]);
                                BsonSerializationException v0 = new BsonSerializationException(v1);
                                throw v0;
                                }
                                this.t1(AbstractBsonReader$State.END_OF_DOCUMENT);
                                return v1;
                                }
                                this.t1(AbstractBsonReader$State.END_OF_ARRAY);
                                return v1;
                            }
                            g$b v1 = this.C1();
                            BsonContextType v1 = v1.c();
                            int v1 = v1.ordinal();
                            if (g$a.a[v1] != v3) {
                                if (g$a.a[v1] != 2) {
                                if (g$a.a[v1] == 3) {
                                } else {
                                BSONException v0 = new BSONException("Unexpected ContextType.");
                                throw v0;
                                }
                                }
                                String v0 = this.f.L();
                                this.s1(v0);
                                this.t1(AbstractBsonReader$State.NAME);
                            } else {
                                this.f.m0();
                                this.t1(AbstractBsonReader$State.VALUE);
                            }
                            BsonType v0 = this.X0();
                            return v0;
                        }
                        String v1 = this.f.L();
                        Byte v0 = Byte.valueOf(v0);
                        new Object[][2]["BSONType EndOfDocument is not valid when ContextType is %s."] = v0;
                        new Object[][2][v3] = v1;
                        String v0 = String.format("Detected unknown BSON type \"\\x%x\" for fieldname \"%s\". Are you using the latest driver version?", new Object[][2]);
                        BsonSerializationException v5 = new BsonSerializationException(v0);
                        throw v5;
                    }
                }
            }
            this.r1(BsonType.DOCUMENT);
            this.t1(AbstractBsonReader$State.VALUE);
            BsonType v0 = this.X0();
            return v0;
        }
        IllegalStateException v0 = new IllegalStateException("BSONBinaryWriter");
        throw v0;
    }

    protected byte P() {
        this.D1();
        this.E1();
        byte v0 = this.f.readByte();
        this.F1();
        return v0;
    }

    protected long T0() {
        long v0 = this.f.h();
        return v0;
    }

    protected String V0() {
        String v0 = this.f.readString();
        return v0;
    }

    protected org.bson.f W() {
        int v0 = this.E1();
        byte v1 = this.f.readByte();
        byte v2 = BsonBinarySubType.OLD_BINARY.getValue();
        if (v1 == v2) {
            int v2 = this.f.g();
            if (v2 == (v0 + -4)) {
            } else {
                BsonSerializationException v0 = new BsonSerializationException("Binary sub type OldBinary has inconsistent sizes");
                throw v0;
            }
        }
        this.f.S(new byte[][v0]);
        f v2 = new f("Binary sub type OldBinary has inconsistent sizes", new byte[][v0]);
        return v2;
    }

    protected boolean Y() {
        byte v0 = this.f.readByte();
        if (v0 != 0) {
            if (v0 == 1) {
            } else {
                Byte v0 = Byte.valueOf(v0);
                new Object[][1][0] = v0;
                String v0 = String.format("Expected a boolean value but found %d", new Object[][1]);
                BsonSerializationException v3 = new BsonSerializationException(v0);
                throw v3;
            }
        }
        if (v0 == new Object[][1]) {
        }
        return new Object[][1];
    }

    protected String Z0() {
        int v5 = this.f.getPosition();
        int v6 = this.E1();
        g$b v3 = this.C1();
        new g$b().<init>(this, v3, BsonContextType.JAVASCRIPT_WITH_SCOPE, v5, v6);
        this.q1(new g$b());
        String v0 = this.f.readString();
        return v0;
    }

    protected void a1() {
        return;
    }

    protected void b1() {
        return;
    }

    protected org.bson.l c0() {
        String v1 = this.f.readString();
        ObjectId v2 = this.f.d();
        l v0 = new l(v1, v2);
        return v0;
    }

    protected void c1() {
        return;
    }

    public void close() {
        this.close();
    }

    protected org.bson.types.ObjectId d1() {
        ObjectId v0 = this.f.d();
        return v0;
    }

    protected org.bson.b0 e1() {
        String v1 = this.f.L();
        String v2 = this.f.L();
        b0 v0 = new b0(v1, v2);
        return v0;
    }

    public void f1() {
        int v5 = this.f.getPosition();
        int v6 = this.E1();
        g$b v3 = this.C1();
        new g$b().<init>(this, v3, BsonContextType.ARRAY, v5, v6);
        this.q1(new g$b());
    }

    protected void g1() {
        AbstractBsonReader$State v0 = this.p1();
        if (v0 == AbstractBsonReader$State.SCOPE_DOCUMENT) {
        } else {
        }
        int v5 = this.f.getPosition();
        int v6 = this.E1();
        g$b v3 = this.C1();
        new g$b().<init>(this, v3, BsonContextType.DOCUMENT, v5, v6);
        this.q1(new g$b());
    }

    protected String h1() {
        String v0 = this.f.readString();
        return v0;
    }

    protected String i1() {
        String v0 = this.f.readString();
        return v0;
    }

    protected long j0() {
        long v0 = this.f.h();
        return v0;
    }

    protected org.bson.e0 j1() {
        long v1 = this.f.h();
        e0 v0 = new e0(v1, v2);
        return v0;
    }

    protected void k1() {
        return;
    }

    protected void l1() {
        return;
    }

    protected void m1() {
        boolean v0 = this.isClosed();
        if (v0 == 0) {
            AbstractBsonReader$State v0 = this.p1();
            if (v0 != AbstractBsonReader$State.VALUE) {
                new AbstractBsonReader$State[][1][0] = AbstractBsonReader$State.VALUE;
                this.y1("skipValue", new AbstractBsonReader$State[][1]);
            }
            BsonType v1 = this.X0();
            int v1 = v1.ordinal();
            switch (g$a.b[v1]) {
                case 1: /* branch -> @0x84 */ break;
                case 2: /* branch -> @0x7e */ break;
                case 3: /* branch -> @0x8a */ break;
                case 4: /* branch -> @0x7c */ break;
                case 5: /* branch -> @0x77 */ break;
                case 6: /* branch -> @0x7c */ break;
                case 7: /* branch -> @0x75 */ break;
                case 8: /* branch -> @0x7c */ break;
                case 9: /* branch -> @0x72 */ break;
                case 10: /* branch -> @0x6d */ break;
                case 11: /* branch -> @0x68 */ break;
                case 12: /* branch -> @0x66 */ break;
                case 13: /* branch -> @0x66 */ break;
                case 14: /* branch -> @0x66 */ break;
                case 15: /* branch -> @0x64 */ break;
                case 16: /* branch -> @0x59 */ break;
                case 17: /* branch -> @0x54 */ break;
                case 18: /* branch -> @0x4f */ break;
                case 19: /* branch -> @0x7c */ break;
                case 20: /* branch -> @0x66 */ break;
                case 21: /* branch -> @0x48 */ break;
            }
            StringBuilder v1 = new StringBuilder();
            v1.append("Unexpected BSON type: ");
            BsonType v2 = this.X0();
            v1.append(v2);
            String v1 = v1.toString();
            BSONException v0 = new BSONException(v1);
            throw v0;
            int v0 = this.E1();
            int v2 = this.E1();
            int v2 = this.E1();
            this.f.m0();
            this.f.m0();
            int v0 = this.E1();
            int v2 = this.E1();
            int v0 = this.E1();
            int v0 = this.E1();
            int v0 = this.E1();
            this.f.e((v0 + -4));
            this.t1(AbstractBsonReader$State.TYPE);
            return;
        }
        IllegalStateException v0 = new IllegalStateException("BSONBinaryWriter");
        throw v0;
    }

    protected org.bson.AbstractBsonReader$b n1() {
        g$b v0 = this.C1();
        return v0;
    }

    public org.bson.types.Decimal128 q0() {
        long v0 = this.f.h();
        long v2 = this.f.h();
        Decimal128 v0 = Decimal128.fromIEEE754BIDEncoding(v2, v3, v0, v1);
        return v0;
    }

    protected double s0() {
        double v0 = this.f.readDouble();
        return v0;
    }

    protected void z0() {
        g$b v0 = this.C1();
        int v1 = this.f.getPosition();
        g$b v0 = v0.h(v1);
        this.q1(v0);
    }

    // === Inner / Anonymous Class: g$a ===
    // Source file: SourceFile
    abstract class g$a {
        static final int[] a;
        static final int[] b;

        static {
            BsonType[] v0 = BsonType.values();
            g$a.b = new int[][v0.length];
            try {
                int v2 = BsonType.ARRAY.ordinal();
                new int[][v0.length][v2] = 1;
            }
            catch (NoSuchFieldError e) {
                try {
                    int v3 = BsonType.BINARY.ordinal();
                    g$a.b[v3] = 2;
                }
                catch (NoSuchFieldError e) {
                    try {
                        int v4 = BsonType.BOOLEAN.ordinal();
                        g$a.b[v4] = 3;
                    }
                    catch (NoSuchFieldError e) {
                        try {
                            int v4 = BsonType.DATE_TIME.ordinal();
                            g$a.b[v4] = 4;
                        }
                        catch (NoSuchFieldError e) {
                            try {
                                int v4 = BsonType.DOCUMENT.ordinal();
                                g$a.b[v4] = 5;
                            }
                            catch (NoSuchFieldError e) {
                                try {
                                    int v4 = BsonType.DOUBLE.ordinal();
                                    g$a.b[v4] = 6;
                                }
                                catch (NoSuchFieldError e) {
                                    try {
                                    int v4 = BsonType.INT32.ordinal();
                                    g$a.b[v4] = 7;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v4 = BsonType.INT64.ordinal();
                                    g$a.b[v4] = 8;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v4 = BsonType.DECIMAL128.ordinal();
                                    g$a.b[v4] = 9;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v4 = BsonType.JAVASCRIPT.ordinal();
                                    g$a.b[v4] = 10;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v4 = BsonType.JAVASCRIPT_WITH_SCOPE.ordinal();
                                    g$a.b[v4] = 11;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v4 = BsonType.MAX_KEY.ordinal();
                                    g$a.b[v4] = 12;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v4 = BsonType.MIN_KEY.ordinal();
                                    g$a.b[v4] = 13;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v4 = BsonType.NULL.ordinal();
                                    g$a.b[v4] = 14;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v4 = BsonType.OBJECT_ID.ordinal();
                                    g$a.b[v4] = 15;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v4 = BsonType.REGULAR_EXPRESSION.ordinal();
                                    g$a.b[v4] = 16;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v4 = BsonType.STRING.ordinal();
                                    g$a.b[v4] = 17;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v4 = BsonType.SYMBOL.ordinal();
                                    g$a.b[v4] = 18;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v4 = BsonType.TIMESTAMP.ordinal();
                                    g$a.b[v4] = 19;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v4 = BsonType.UNDEFINED.ordinal();
                                    g$a.b[v4] = 20;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v4 = BsonType.DB_POINTER.ordinal();
                                    g$a.b[v4] = 21;
                                    }
                                    catch (NoSuchFieldError e) {
                                    BsonContextType[] v3 = BsonContextType.values();
                                    g$a.a = new int[][v3.length];
                                    try {
                                    int v4 = BsonContextType.ARRAY.ordinal();
                                    new int[][v3.length][v4] = 1;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v3 = BsonContextType.DOCUMENT.ordinal();
                                    g$a.a[v3] = 2;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = BsonContextType.SCOPE_DOCUMENT.ordinal();
                                    g$a.a[v1] = 3;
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
            }
        }

    }

    // === Inner / Anonymous Class: g$b ===
    // Source file: SourceFile
    public class g$b extends org.bson.AbstractBsonReader$b {
        private final int d;
        private final int e;
        final org.bson.g f;

        g$b(org.bson.g p0, org.bson.g$b p1, org.bson.BsonContextType p2, int p3, int p4) {
            this.f = p0;
            super(p0, p1, p2);
            this.d = p3;
            this.e = p4;
        }

        static int e(org.bson.g$b p0) {
            return p0.d;
        }

        static int f(org.bson.g$b p0) {
            return p0.e;
        }

        protected org.bson.g$b g() {
            AbstractBsonReader$b v0 = this.d();
            return ((g$b) v0);
        }

        org.bson.g$b h(int p0) {
            if ((p0 - this.d) == this.e) {
                g$b p0 = this.g();
                return p0;
            }
            Integer v2 = Integer.valueOf(this.e);
            new Object[][2][0] = v2;
            Integer p0 = Integer.valueOf(p0);
            new Object[][2][1] = p0;
            String p0 = String.format("Expected size to be %d, not %d.", new Object[][2]);
            BsonSerializationException v0 = new BsonSerializationException(p0);
            throw v0;
        }

    }

    // === Inner / Anonymous Class: g$c ===
    // Source file: SourceFile
    public class g$c extends org.bson.AbstractBsonReader$c {
        private final int g;
        private final int h;
        private final jc.c i;
        final org.bson.g j;

        protected g$c(org.bson.g p0) {
            this.j = p0;
            super(p0);
            g$b v0 = p0.C1();
            int v0 = g$b.e(v0);
            this.g = v0;
            g$b v0 = p0.C1();
            int v0 = g$b.f(v0);
            this.h = v0;
            b p0 = g.A1(p0);
            c p0 = p0.B0(2147483647);
            this.i = p0;
        }

        public void c() {
            this.c();
            this.i.reset();
            AbstractBsonReader$b v1 = this.b();
            BsonContextType v4 = this.a();
            new g$b().<init>(this.j, ((g$b) v1), v4, this.g, this.h);
            this.j.q1(new g$b());
        }

    }
}
