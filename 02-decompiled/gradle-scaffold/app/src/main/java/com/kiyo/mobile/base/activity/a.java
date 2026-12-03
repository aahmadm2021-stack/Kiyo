package com.kiyo.mobile.base.activity;

// Source file: SourceFile
public final class a implements android.view.View$OnClickListener {
    public final com.kiyo.mobile.base.activity.BaseMvpActivity a;

    public a(com.kiyo.mobile.base.activity.BaseMvpActivity p0) {
        super();
        this.a = p0;
    }

    public final void onClick(android.view.View p0) {
        this.a.back(p0);
    }

}