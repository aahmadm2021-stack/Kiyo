package org.bson;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.bson.types.Decimal128;
import org.bson.types.ObjectId;

// Source file: SourceFile
public class n extends org.bson.AbstractBsonReader {
    private org.bson.g0 f;

    public n(org.bson.BsonDocument p0) {
        super();
        n$c v0 = new n$c(this, 0, BsonContextType.TOP_LEVEL, p0);
        this.q1(v0);
        this.f = p0;
    }

    protected org.bson.n$c A1() {
        AbstractBsonReader$b v0 = this.n1();
        return ((n$c) v0);
    }

    protected int I() {
        f v0 = this.f.asBinary();
        byte[] v0 = v0.g();
        return v0.length;
    }

    protected void I0() {
        n$c v0 = this.A1();
        AbstractBsonReader$b v0 = v0.d();
        this.q1(v0);
        n$c v1 = this.A1();
        BsonContextType v1 = v1.c();
        int v1 = v1.ordinal();
        if (n$a.a[v1] != 1) {
            if (n$a.a[v1] != 2) {
                if (n$a.a[v1] == 3) {
                    this.t1(AbstractBsonReader$State.DONE);
                } else {
                    BSONException v0 = new BSONException("Unexpected ContextType.");
                    throw v0;
                    this.t1(AbstractBsonReader$State.TYPE);
                }
            }
        }
    }

    protected int N0() {
        r v0 = this.f.asInt32();
        int v0 = v0.g();
        return v0;
    }

    public org.bson.BsonType O0() {
        AbstractBsonReader$State v0 = this.p1();
        if (v0 != AbstractBsonReader$State.INITIAL) {
            AbstractBsonReader$State v0 = this.p1();
            if (v0 == AbstractBsonReader$State.SCOPE_DOCUMENT) {
            } else {
                AbstractBsonReader$State v0 = this.p1();
                if (v0 != AbstractBsonReader$State.TYPE) {
                    new AbstractBsonReader$State[][1][0] = AbstractBsonReader$State.TYPE;
                    this.y1("ReadBSONType", new AbstractBsonReader$State[][1]);
                }
                n$c v1 = this.A1();
                BsonContextType v1 = v1.c();
                int v1 = v1.ordinal();
                if (n$a.a[v1] != 1) {
                    if (n$a.a[v1] == 2) {
                        n$c v0 = this.A1();
                        Map$Entry v0 = v0.e();
                        if (v0 == 0) {
                            this.t1(AbstractBsonReader$State.END_OF_DOCUMENT);
                            return BsonType.END_OF_DOCUMENT;
                        }
                        Object v1 = BsonType.END_OF_DOCUMENT.getKey();
                        this.s1(((String) v1));
                        Object v0 = BsonType.END_OF_DOCUMENT.getValue();
                        this.f = ((g0) v0);
                        this.t1(AbstractBsonReader$State.NAME);
                    } else {
                        BSONException v0 = new BSONException("Invalid ContextType.");
                        throw v0;
                        n$c v0 = this.A1();
                        g0 v0 = v0.f();
                        this.f = v0;
                        if (v0 == 0) {
                            this.t1(AbstractBsonReader$State.END_OF_ARRAY);
                            return BsonType.END_OF_DOCUMENT;
                        }
                        this.t1(AbstractBsonReader$State.VALUE);
                    }
                    BsonType v0 = this.f.getBsonType();
                    this.r1(v0);
                    BsonType v0 = this.X0();
                    return v0;
                    this.r1(BsonType.DOCUMENT);
                    this.t1(AbstractBsonReader$State.VALUE);
                    BsonType v0 = this.X0();
                    return v0;
                }
            }
        }
    }

    protected byte P() {
        f v0 = this.f.asBinary();
        byte v0 = v0.h();
        return v0;
    }

    protected long T0() {
        s v0 = this.f.asInt64();
        long v0 = v0.g();
        return v0;
    }

    protected String V0() {
        t v0 = this.f.asJavaScript();
        String v0 = v0.e();
        return v0;
    }

    protected org.bson.f W() {
        f v0 = this.f.asBinary();
        return v0;
    }

    protected boolean Y() {
        j v0 = this.f.asBoolean();
        boolean v0 = v0.g();
        return v0;
    }

    protected String Z0() {
        u v0 = this.f.asJavaScriptWithScope();
        String v0 = v0.g();
        return v0;
    }

    protected void a1() {
        return;
    }

    protected void b1() {
        return;
    }

    protected org.bson.l c0() {
        l v0 = this.f.asDBPointer();
        return v0;
    }

    protected void c1() {
        return;
    }

    protected org.bson.types.ObjectId d1() {
        z v0 = this.f.asObjectId();
        ObjectId v0 = v0.g();
        return v0;
    }

    protected org.bson.b0 e1() {
        b0 v0 = this.f.asRegularExpression();
        return v0;
    }

    protected void f1() {
        e v0 = this.f.asArray();
        n$c v2 = this.A1();
        n$c v1 = new n$c(this, v2, BsonContextType.ARRAY, v0);
        this.q1(v1);
    }

    protected void g1() {
        BsonType v0 = this.f.getBsonType();
        if (v0 == BsonType.JAVASCRIPT_WITH_SCOPE) {
            u v0 = this.f.asJavaScriptWithScope();
            BsonDocument v0 = v0.h();
        } else {
            BsonDocument v0 = this.f.asDocument();
        }
        n$c v2 = this.A1();
        n$c v1 = new n$c(this, v2, BsonContextType.DOCUMENT, v0);
        this.q1(v1);
    }

    protected String h1() {
        c0 v0 = this.f.asString();
        String v0 = v0.g();
        return v0;
    }

    protected String i1() {
        d0 v0 = this.f.asSymbol();
        String v0 = v0.e();
        return v0;
    }

    protected long j0() {
        k v0 = this.f.asDateTime();
        long v0 = v0.g();
        return v0;
    }

    protected org.bson.e0 j1() {
        e0 v0 = this.f.asTimestamp();
        return v0;
    }

    protected void k1() {
        return;
    }

    protected void l1() {
        return;
    }

    protected void m1() {
        return;
    }

    protected org.bson.AbstractBsonReader$b n1() {
        n$c v0 = this.A1();
        return v0;
    }

    public org.bson.types.Decimal128 q0() {
        m v0 = this.f.asDecimal128();
        Decimal128 v0 = v0.e();
        return v0;
    }

    protected double s0() {
        p v0 = this.f.asDouble();
        double v0 = v0.h();
        return v0;
    }

    protected void z0() {
        n$c v0 = this.A1();
        AbstractBsonReader$b v0 = v0.d();
        this.q1(v0);
    }

    // === Inner / Anonymous Class: n$a ===
    // Source file: SourceFile
    abstract class n$a {
        static final int[] a;

        static {
            BsonContextType[] v0 = BsonContextType.values();
            n$a.a = new int[][v0.length];
            try {
                int v1 = BsonContextType.ARRAY.ordinal();
                new int[][v0.length][v1] = 1;
            }
            catch (NoSuchFieldError e) {
                try {
                    int v1 = BsonContextType.DOCUMENT.ordinal();
                    n$a.a[v1] = 2;
                }
                catch (NoSuchFieldError e) {
                    try {
                        int v1 = BsonContextType.TOP_LEVEL.ordinal();
                        n$a.a[v1] = 3;
                    }
                    catch (NoSuchFieldError e) {
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: n$b ===
    // Source file: SourceFile
    class n$b implements java.util.Iterator {
        private java.util.Iterator a;
        private java.util.List b;
        private int c;
        private boolean d;

        protected n$b(java.util.Iterator p0) {
            super();
            ArrayList v0 = new ArrayList();
            this.b = v0;
            this.a = p0;
            this.c = 0;
            this.d = 0;
        }

        public boolean hasNext() {
            boolean v0 = this.a.hasNext();
            if (v0 == 0) {
                int v1 = this.b.size();
                if (this.c < v1) {
                } else {
                } else {
                }
                return 1;
            }
        }

        public Object next() {
            int v1 = this.b.size();
            if (this.c < v1) {
                Object v0 = this.b.get(this.c);
                if (this.d != 0) {
                    this.c = (this.c + 1);
                } else {
                    this.b.remove(0);
                    Object v0 = this.a.next();
                    if (this.d != 0) {
                        this.b.add(v0);
                        this.c = (this.c + 1);
                    }
                }
                return v0;
            }
        }

        public void remove() {
            return;
        }

    }

    // === Inner / Anonymous Class: n$c ===
    // Source file: SourceFile
    public class n$c extends org.bson.AbstractBsonReader$b {
        private org.bson.n$b d;
        private org.bson.n$b e;
        final org.bson.n f;

        protected n$c(org.bson.n p0, org.bson.n$c p1, org.bson.BsonContextType p2, org.bson.BsonDocument p3) {
            this.f = p0;
            super(p0, p1, p2);
            Set p1 = p3.entrySet();
            Iterator p1 = p1.iterator();
            n$b p0 = new n$b(p1);
            this.d = p0;
        }

        protected n$c(org.bson.n p0, org.bson.n$c p1, org.bson.BsonContextType p2, org.bson.e p3) {
            this.f = p0;
            super(p0, p1, p2);
            Iterator p1 = p3.iterator();
            n$b p0 = new n$b(p1);
            this.e = p0;
        }

        public java.util.Map$Entry e() {
            boolean v0 = this.d.hasNext();
            if (v0 != 0) {
                Object v0 = this.d.next();
                return ((Map$Entry) v0);
            }
            return 0;
        }

        public org.bson.g0 f() {
            boolean v0 = this.e.hasNext();
            if (v0 != 0) {
                Object v0 = this.e.next();
                return ((g0) v0);
            }
            return 0;
        }

    }
}
