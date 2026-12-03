package com.jph.takephoto.compress;

// Source file: SourceFile
public final class c implements Runnable {
    public final boolean a;
    public final com.jph.takephoto.compress.CompressImageUtil$CompressListener b;
    public final String c;
    public final String d;

    public c(boolean p0, com.jph.takephoto.compress.CompressImageUtil$CompressListener p1, String p2, String p3) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = p3;
    }

    public final void run() {
        CompressImageUtil.a(this.a, this.b, this.c, this.d);
    }

}