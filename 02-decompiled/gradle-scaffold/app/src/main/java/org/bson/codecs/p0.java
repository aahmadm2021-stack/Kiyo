package org.bson.codecs;

// Source file: SourceFile
public final class p0 {
    private static final org.bson.codecs.p0 b;
    private final boolean a;

    static {
        p0$b v0 = p0.a();
        p0 v0 = v0.a();
        p0.b = v0;
    }

    private p0(org.bson.codecs.p0$b p0) {
        super();
        boolean p0 = p0.b();
        this.a = p0;
    }

    p0(org.bson.codecs.p0$b p0, org.bson.codecs.p0$a p1) {
        super(p0);
    }

    public static org.bson.codecs.p0$b a() {
        p0$b v0 = new p0$b(0);
        return v0;
    }

    // === Inner / Anonymous Class: p0$a ===
    // Source file: SourceFile
    abstract class p0$a {
    }

    // === Inner / Anonymous Class: p0$b ===
    // Source file: SourceFile
    public final class p0$b {
        private boolean a;

        private p0$b() {
            super();
        }

        p0$b(org.bson.codecs.p0$a p0) {
            super();
        }

        public org.bson.codecs.p0 a() {
            p0 v0 = new p0(this, 0);
            return v0;
        }

        public boolean b() {
            return this.a;
        }

    }
}
