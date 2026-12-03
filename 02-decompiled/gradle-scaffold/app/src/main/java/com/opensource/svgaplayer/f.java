package com.opensource.svgaplayer;

// Source file: SourceFile
public abstract class f {
    public static final int[] a;

    static {
        SVGAImageView$FillMode[] v0 = SVGAImageView$FillMode.values();
        f.a = new int[][v0.length];
        int v1 = SVGAImageView$FillMode.Backward.ordinal();
        new int[][v0.length][v1] = 1;
        int v1 = SVGAImageView$FillMode.Forward.ordinal();
        new int[][v0.length][v1] = 2;
        int v1 = SVGAImageView$FillMode.Clear.ordinal();
        new int[][v0.length][v1] = 3;
    }

}