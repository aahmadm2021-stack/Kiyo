package com.kiyo.mobile.ui.home.fragment.rank.base;

// Source file: SourceFile
public final class c {
    public static final com.kiyo.mobile.ui.home.fragment.rank.base.c$a c;
    private final int a;
    private final int b;

    static {
        c$a v0 = new c$a(0);
        c.c = v0;
    }

    public c(int p0, int p1) {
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
        if ((p0 instanceof c) == 0) {
            return 0;
        }
        if (this.a != ((c) p0).a) {
            return 0;
        }
        if (this.b != ((c) p0).b) {
            return 0;
        }
        return 1;
    }

    public int hashCode() {
        return ((this.a * 31) + this.b);
    }

    public String toString() {
        StringBuilder v2 = new StringBuilder();
        v2.append("LazyGameItemFragmentUIModel(rankGameType=");
        v2.append(this.a);
        v2.append(", rankDayType=");
        v2.append(this.b);
        v2.append(")");
        String v0 = v2.toString();
        return v0;
    }

    // === Inner / Anonymous Class: c$a ===
    // Source file: SourceFile
    public final class c$a {
        private c$a() {
            super();
        }

        public c$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.home.fragment.rank.base.c a(int p0, int p1) {
            c v0 = new c(p0, p1);
            return v0;
        }

    }
}
