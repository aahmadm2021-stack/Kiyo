package com.juxiao.library_utils.log;

// Source file: SourceFile
public final class a implements Runnable {
    public final String a;
    public final int b;
    public final StackTraceElement c;
    public final int d;
    public final long e;
    public final long f;
    public final String g;
    public final String h;

    public a(String p0, int p1, StackTraceElement p2, int p3, long p4, long p5, String p6, String p7) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        this.f = p6;
        this.g = p8;
        this.h = p9;
    }

    public final void run() {
        XLogProxy.a(this.a, this.b, this.c, this.d, this.e, v5, this.f, v7, this.g, this.h);
    }

}