package com.kiyo.mobile.ui.example.lazyFragment;

import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class c {
    public static final com.kiyo.mobile.ui.example.lazyFragment.c$a c;
    private final String a;
    private final String b;

    static {
        c$a v0 = new c$a(0);
        c.c = v0;
    }

    public c(String p0, String p1) {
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
        if ((p0 instanceof c) == 0) {
            return 0;
        }
        boolean v1 = t.a(this.a, ((c) p0).a);
        if (v1 == 0) {
            return 0;
        }
        boolean p0 = t.a(this.b, ((c) p0).b);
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
        v2.append("RankFirstVisibilityFragmentUIModel(parentId=");
        v2.append(this.a);
        v2.append(", content=");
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

        public final com.kiyo.mobile.ui.example.lazyFragment.c a(String p0, String p1) {
            t.f(p0, "parentId");
            t.f(p1, "content");
            c v0 = new c(p0, p1);
            return v0;
        }

    }
}
