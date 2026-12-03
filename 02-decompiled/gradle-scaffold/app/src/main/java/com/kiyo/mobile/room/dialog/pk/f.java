package com.kiyo.mobile.room.dialog.pk;

// Source file: SourceFile
public final class f implements android.widget.TextView$OnEditorActionListener {
    public final com.kiyo.mobile.room.dialog.pk.PkPreparedStartSearchDialog a;

    public f(com.kiyo.mobile.room.dialog.pk.PkPreparedStartSearchDialog p0) {
        super();
        this.a = p0;
    }

    public final boolean onEditorAction(android.widget.TextView p0, int p1, android.view.KeyEvent p2) {
        boolean p0 = PkPreparedStartSearchDialog.u4(this.a, p0, p1, p2);
        return p0;
    }

}