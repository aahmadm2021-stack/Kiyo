package com.kiyo.mobile.room.avroom.widget.msg;

// Source file: SourceFile
public final class a implements android.view.View$OnTouchListener {
    public final com.kiyo.mobile.room.avroom.widget.msg.InputMsgView a;

    public a(com.kiyo.mobile.room.avroom.widget.msg.InputMsgView p0) {
        super();
        this.a = p0;
    }

    public final boolean onTouch(android.view.View p0, android.view.MotionEvent p1) {
        boolean p0 = InputMsgView.d(this.a, p0, p1);
        return p0;
    }

}