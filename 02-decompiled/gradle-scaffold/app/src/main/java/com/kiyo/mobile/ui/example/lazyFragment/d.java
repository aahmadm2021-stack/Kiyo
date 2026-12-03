package com.kiyo.mobile.ui.example.lazyFragment;

import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class d {
    public static final com.kiyo.mobile.ui.example.lazyFragment.d$a c;
    private final String a;
    private final String b;

    static {
        d$a v0 = new d$a(0);
        d.c = v0;
    }

    public d(String p0, String p1) {
        t.f(p0, "parentId");
        t.f(p1, "content");
        super();
        this.a = p0;
        this.b = p1;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return 1;
        }
        if ((p0 instanceof d) == 0) {
            return 0;
        }
        boolean v1 = t.a(this.a, ((d) p0).a);
        if (v1 == 0) {
            return 0;
        }
        boolean p0 = t.a(this.b, ((d) p0).b);
        if (p0 == 0) {
            return 0;
        }
        return 1;
    }

    public int hashCode() {
        int v0 = this.a.hashCode();
        int v1 = this.b.hashCode();
        return ((v0 * 31) + v1);
    }

    public String toString() {
        StringBuilder v2 = new StringBuilder();
        v2.append("RankSecondVisibilityFragmentUIModel(parentId=");
        v2.append(this.a);
        v2.append(", content=");
        v2.append(this.b);
        v2.append(")");
        String v0 = v2.toString();
        return v0;
    }

    // === Inner / Anonymous Class: d$a ===
    // Source file: SourceFile
    public final class d$a {
        private d$a() {
            super();
        }

        public d$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.example.lazyFragment.d a(String p0, String p1) {
            t.f(p0, "parentId");
            t.f(p1, "content");
            d v0 = new d(p0, p1);
            return v0;
        }

    }
}
