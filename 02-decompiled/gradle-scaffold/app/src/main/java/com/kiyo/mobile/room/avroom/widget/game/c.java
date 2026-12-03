package com.kiyo.mobile.room.avroom.widget.game;

// Source file: SourceFile
public final class c implements Runnable {
    public final boolean a;
    public final com.kiyo.mobile.room.avroom.widget.game.LudoGameView b;

    public c(boolean p0, com.kiyo.mobile.room.avroom.widget.game.LudoGameView p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void run() {
        LudoGameView.m(this.a, this.b);
    }

}