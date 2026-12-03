package com.kiyo.mobile.room.avroom.widget.msg;

// Source file: SourceFile
public final class b implements android.widget.TextView$OnEditorActionListener {
    public final com.kiyo.mobile.room.avroom.widget.msg.InputMsgView a;

    public b(com.kiyo.mobile.room.avroom.widget.msg.InputMsgView p0) {
        super();
        this.a = p0;
    }

    public final boolean onEditorAction(android.widget.TextView p0, int p1, android.view.KeyEvent p2) {
        boolean p0 = InputMsgView.e(this.a, p0, p1, p2);
        return p0;
    }

}