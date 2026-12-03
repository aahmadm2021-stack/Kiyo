package com.kiyo.mobile.room.avroom.widget.game;

// Source file: SourceFile
public final class b implements Runnable {
    public final String a;
    public final com.kiyo.mobile.room.avroom.widget.game.LudoGameView b;

    public b(String p0, com.kiyo.mobile.room.avroom.widget.game.LudoGameView p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void run() {
        LudoGameView.k(this.a, this.b);
    }

}