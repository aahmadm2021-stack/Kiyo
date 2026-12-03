package com.kiyo.mobile.room.avroom.widget.game;

// Source file: SourceFile
public final class d implements Runnable {
    public final boolean a;
    public final com.kiyo.mobile.room.avroom.widget.game.LudoGameView b;

    public d(boolean p0, com.kiyo.mobile.room.avroom.widget.game.LudoGameView p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void run() {
        LudoGameView.l(this.a, this.b);
    }

}