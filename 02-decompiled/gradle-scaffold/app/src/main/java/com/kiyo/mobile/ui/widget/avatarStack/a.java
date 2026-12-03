package com.kiyo.mobile.ui.widget.avatarStack;

// Source file: SourceFile
public final class a implements android.view.View$OnTouchListener {
    public final com.kiyo.mobile.ui.widget.avatarStack.AvatarStackView a;

    public a(com.kiyo.mobile.ui.widget.avatarStack.AvatarStackView p0) {
        super();
        this.a = p0;
    }

    public final boolean onTouch(android.view.View p0, android.view.MotionEvent p1) {
        boolean p0 = AvatarStackView.b(this.a, p0, p1);
        return p0;
    }

}