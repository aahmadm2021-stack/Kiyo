package com.arasthel.spannedgridlayoutmanager;

// Source file: SourceFile
public abstract class b {
    public static final int[] a;

    static {
        SpannedGridLayoutManager$Orientation[] v0 = SpannedGridLayoutManager$Orientation.values();
        b.a = new int[][v0.length];
        int v1 = SpannedGridLayoutManager$Orientation.VERTICAL.ordinal();
        new int[][v0.length][v1] = 1;
        int v1 = SpannedGridLayoutManager$Orientation.HORIZONTAL.ordinal();
        new int[][v0.length][v1] = 2;
    }

}