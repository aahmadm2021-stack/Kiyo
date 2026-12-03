package com.kiyo.mobile.ui.web.js;

// Source file: SourceFile
public final class h implements Runnable {
    public final com.kiyo.mobile.ui.web.js.JSInterface a;
    public final boolean b;

    public h(com.kiyo.mobile.ui.web.js.JSInterface p0, boolean p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void run() {
        JSInterface.c(this.a, this.b);
    }

}