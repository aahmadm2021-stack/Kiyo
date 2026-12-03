package com.kiyo.mobile.ui.home.fragment.rank.game;

// Source file: SourceFile
public final class d {
    public static final com.kiyo.mobile.ui.home.fragment.rank.game.d$a b;
    private final int a;

    static {
        d$a v0 = new d$a(0);
        d.b = v0;
    }

    public d(int p0) {
        super();
        this.a = p0;
    }

    public final int a() {
        return this.a;
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return 1;
        }
        if ((p0 instanceof d) == 0) {
            return 0;
        }
        if (this.a != ((d) p0).a) {
            return 0;
        }
        return 1;
    }

    public int hashCode() {
        return this.a;
    }

    public String toString() {
        StringBuilder v1 = new StringBuilder();
        v1.append("GameListGroupFragmentUIModel(rankGameType=");
        v1.append(this.a);
        v1.append(")");
        String v0 = v1.toString();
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

        public final com.kiyo.mobile.ui.home.fragment.rank.game.d a(int p0) {
            d v0 = new d(p0);
            return v0;
        }

    }
}
