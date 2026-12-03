package com.kiyo.mobile.ui.login.activity;

// Source file: SourceFile
public final class w implements android.widget.TextView$OnEditorActionListener {
    public final com.kiyo.mobile.ui.login.activity.SelectCountryActivity a;

    public w(com.kiyo.mobile.ui.login.activity.SelectCountryActivity p0) {
        super();
        this.a = p0;
    }

    public final boolean onEditorAction(android.widget.TextView p0, int p1, android.view.KeyEvent p2) {
        boolean p0 = SelectCountryActivity.d2(this.a, p0, p1, p2);
        return p0;
    }

}