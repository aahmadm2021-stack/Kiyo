package com.kiyo.mobile.ui.web.js;

// Source file: SourceFile
public final class k implements android.view.View$OnClickListener {
    public final com.kiyo.mobile.ui.web.js.JSInterface a;

    public k(com.kiyo.mobile.ui.web.js.JSInterface p0) {
        super();
        this.a = p0;
    }

    public final void onClick(android.view.View p0) {
        JSInterface.a(this.a, p0);
    }

}