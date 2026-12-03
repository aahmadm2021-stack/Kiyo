package com.kiyo.mobile.ui.me.shopping.fragment;

// Source file: SourceFile
public final class a {
    public static final com.kiyo.mobile.ui.me.shopping.fragment.a$a c;
    private final int a;
    private final boolean b;

    static {
        a$a v0 = new a$a(0);
        a.c = v0;
    }

    public a(int p0, boolean p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final int a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean c() {
        if (this.a == 0) {
        } else {
        }
        return 0;
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return 1;
        }
        if ((p0 instanceof a) == 0) {
            return 0;
        }
        if (this.a != ((a) p0).a) {
            return 0;
        }
        if (this.b != ((a) p0).b) {
            return 0;
        }
        return 1;
    }

    public int hashCode() {
        if (this.b != 0) {
        }
        return ((this.a * 31) + 1);
    }

    public String toString() {
        StringBuilder v2 = new StringBuilder();
        v2.append("DressUpMallItemFragmentUIModel(dressType=");
        v2.append(this.a);
        v2.append(", isBackPack=");
        v2.append(this.b);
        v2.append(")");
        String v0 = v2.toString();
        return v0;
    }

    // === Inner / Anonymous Class: a$a ===
    // Source file: SourceFile
    public final class a$a {
        private a$a() {
            super();
        }

        public a$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.me.shopping.fragment.a a(int p0, boolean p1) {
            a v0 = new a(p0, p1);
            return v0;
        }

    }
}
