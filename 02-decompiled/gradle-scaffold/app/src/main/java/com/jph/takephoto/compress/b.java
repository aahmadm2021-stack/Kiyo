package com.jph.takephoto.compress;

// Source file: SourceFile
public final class b implements Runnable {
    public final com.jph.takephoto.compress.CompressImageUtil a;
    public final android.graphics.Bitmap b;
    public final String c;
    public final com.jph.takephoto.compress.CompressImageUtil$CompressListener d;

    public b(com.jph.takephoto.compress.CompressImageUtil p0, android.graphics.Bitmap p1, String p2, com.jph.takephoto.compress.CompressImageUtil$CompressListener p3) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = p3;
    }

    public final void run() {
        CompressImageUtil.b(this.a, this.b, this.c, this.d);
    }

}