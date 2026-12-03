package com.kiyo.mobile.room.avroom.widget.msg;

// Source file: SourceFile
public final class c implements android.view.View$OnClickListener {
    public final com.kiyo.mobile.room.avroom.widget.msg.InputMsgView a;
    public final android.content.Context b;

    public c(com.kiyo.mobile.room.avroom.widget.msg.InputMsgView p0, android.content.Context p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void onClick(android.view.View p0) {
        InputMsgView.c(this.a, this.b, p0);
    }

}