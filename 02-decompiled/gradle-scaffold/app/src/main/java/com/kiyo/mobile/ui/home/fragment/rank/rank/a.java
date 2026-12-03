package com.kiyo.mobile.ui.home.fragment.rank.rank;

// Source file: SourceFile
public final class a {
    private final int a;

    public a(int p0) {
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
        if ((p0 instanceof a) == 0) {
            return 0;
        }
        if (this.a != ((a) p0).a) {
            return 0;
        }
        return 1;
    }

    public int hashCode() {
        return this.a;
    }

    public String toString() {
        StringBuilder v1 = new StringBuilder();
        v1.append("RankListFragmentUIModel(rankType=");
        v1.append(this.a);
        v1.append(")");
        String v0 = v1.toString();
        return v0;
    }

}