package com.kiyo.mobile.ui.home.fragment.rank.base;

// Source file: SourceFile
public final class f {
    public static final com.kiyo.mobile.ui.home.fragment.rank.base.f$a c;
    private final int a;
    private final int b;

    static {
        f$a v0 = new f$a(0);
        f.c = v0;
    }

    public f(int p0, int p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return 1;
        }
        if ((p0 instanceof f) == 0) {
            return 0;
        }
        if (this.a != ((f) p0).a) {
            return 0;
        }
        if (this.b != ((f) p0).b) {
            return 0;
        }
        return 1;
    }

    public int hashCode() {
        return ((this.a * 31) + this.b);
    }

    public String toString() {
        StringBuilder v2 = new StringBuilder();
        v2.append("LazyRankItemFragmentUIModel(rankType=");
        v2.append(this.a);
        v2.append(", rankDayType=");
        v2.append(this.b);
        v2.append(")");
        String v0 = v2.toString();
        return v0;
    }

    // === Inner / Anonymous Class: f$a ===
    // Source file: SourceFile
    public final class f$a {
        private f$a() {
            super();
        }

        public f$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.home.fragment.rank.base.f a(int p0, int p1) {
            f v0 = new f(p0, p1);
            return v0;
        }

    }
}
