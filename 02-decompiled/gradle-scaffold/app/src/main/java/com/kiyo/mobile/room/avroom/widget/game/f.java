package com.kiyo.mobile.room.avroom.widget.game;

// Source file: SourceFile
public final class f implements android.content.DialogInterface$OnClickListener {
    public final android.webkit.SslErrorHandler a;

    public f(android.webkit.SslErrorHandler p0) {
        super();
        this.a = p0;
    }

    public final void onClick(android.content.DialogInterface p0, int p1) {
        LudoGameView$webView$2$a.b(this.a, p0, p1);
    }

}