package org.bson.json;

import gc.a;

// Source file: SourceFile
public final class r0 {
    private final boolean a;
    private final String b;
    private final String c;
    private final int d;

    private r0(org.bson.json.r0$b p0) {
        super();
        boolean v0 = r0$b.a(p0);
        this.a = v0;
        String v0 = r0$b.b(p0);
        if (v0 != 0) {
            String v0 = r0$b.b(p0);
        } else {
            String v0 = System.getProperty("line.separator");
        }
        this.b = v0;
        String v0 = r0$b.c(p0);
        this.c = v0;
        int p0 = r0$b.d(p0);
        this.d = p0;
    }

    r0(org.bson.json.r0$b p0, org.bson.json.r0$a p1) {
        super(p0);
    }

    public static org.bson.json.r0$b a() {
        r0$b v0 = new r0$b(0);
        return v0;
    }

    public String b() {
        return this.c;
    }

    public int c() {
        return this.d;
    }

    public String d() {
        return this.b;
    }

    public boolean e() {
        return this.a;
    }

    // === Inner / Anonymous Class: r0$a ===
    // Source file: SourceFile
    abstract class r0$a {
    }

    // === Inner / Anonymous Class: r0$b ===
    // Source file: SourceFile
    public final class r0$b {
        private boolean a;
        private String b;
        private String c;
        private int d;

        private r0$b() {
            super();
            String v0 = System.getProperty("line.separator");
            this.b = v0;
            this.c = "  ";
        }

        r0$b(org.bson.json.r0$a p0) {
            super();
        }

        static boolean a(org.bson.json.r0$b p0) {
            return p0.a;
        }

        static String b(org.bson.json.r0$b p0) {
            return p0.b;
        }

        static String c(org.bson.json.r0$b p0) {
            return p0.c;
        }

        static int d(org.bson.json.r0$b p0) {
            return p0.d;
        }

        public org.bson.json.r0 e() {
            r0 v0 = new r0(this, 0);
            return v0;
        }

        public org.bson.json.r0$b f(boolean p0) {
            this.a = p0;
            return this;
        }

        public org.bson.json.r0$b g(String p0) {
            a.d("indentCharacters", p0);
            this.c = p0;
            return this;
        }

        public org.bson.json.r0$b h(int p0) {
            this.d = p0;
            return this;
        }

        public org.bson.json.r0$b i(String p0) {
            a.d("newLineCharacters", p0);
            this.b = p0;
            return this;
        }

    }
}
