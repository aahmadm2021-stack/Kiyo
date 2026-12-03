package org.bson.codecs;

// Source file: SourceFile
public final class u0 {
    private static final org.bson.codecs.u0 b;
    private final boolean a;

    static {
        u0$b v0 = u0.a();
        u0 v0 = v0.b();
        u0.b = v0;
    }

    private u0(org.bson.codecs.u0$b p0) {
        super();
        boolean p0 = u0$b.a(p0);
        this.a = p0;
    }

    u0(org.bson.codecs.u0$b p0, org.bson.codecs.u0$a p1) {
        super(p0);
    }

    public static org.bson.codecs.u0$b a() {
        u0$b v0 = new u0$b(0);
        return v0;
    }

    public void b(org.bson.codecs.t0 p0, org.bson.h0 p1, Object p2) {
        p0.a(p1, p2, u0.b);
    }

    public org.bson.codecs.u0 c() {
        return u0.b;
    }

    public boolean d() {
        return this.a;
    }

    // === Inner / Anonymous Class: u0$a ===
    // Source file: SourceFile
    abstract class u0$a {
    }

    // === Inner / Anonymous Class: u0$b ===
    // Source file: SourceFile
    public final class u0$b {
        private boolean a;

        private u0$b() {
            super();
        }

        u0$b(org.bson.codecs.u0$a p0) {
            super();
        }

        static boolean a(org.bson.codecs.u0$b p0) {
            return p0.a;
        }

        public org.bson.codecs.u0 b() {
            u0 v0 = new u0(this, 0);
            return v0;
        }

    }
}
