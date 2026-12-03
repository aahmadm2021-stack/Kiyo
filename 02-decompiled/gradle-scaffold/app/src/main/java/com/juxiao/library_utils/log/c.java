package com.juxiao.library_utils.log;

// Source file: SourceFile
public final class c implements Runnable {
    public final java.util.concurrent.CountDownLatch a;

    public c(java.util.concurrent.CountDownLatch p0) {
        super();
        this.a = p0;
    }

    public final void run() {
        XLogProxy.b(this.a);
    }

}