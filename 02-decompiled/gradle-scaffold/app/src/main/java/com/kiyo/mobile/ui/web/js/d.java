package com.kiyo.mobile.ui.web.js;

// Source file: SourceFile
public final class d implements Runnable {
    public final com.kiyo.mobile.ui.web.js.JSInterface a;
    public final int b;

    public d(com.kiyo.mobile.ui.web.js.JSInterface p0, int p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void run() {
        JSInterface.d(this.a, this.b);
    }

}