package com.juxiao.library_utils.log;

// Source file: SourceFile
public final class b implements Runnable {
    public final java.util.concurrent.CountDownLatch a;

    public b(java.util.concurrent.CountDownLatch p0) {
        super();
        this.a = p0;
    }

    public final void run() {
        XLogProxy.c(this.a);
    }

}