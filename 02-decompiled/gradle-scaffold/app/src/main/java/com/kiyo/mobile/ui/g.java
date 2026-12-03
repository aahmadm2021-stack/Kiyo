package com.kiyo.mobile.ui;

// Source file: SourceFile
public final class g implements android.view.View$OnTouchListener {
    public final com.kiyo.mobile.ui.RoomNotificationActivity a;

    public g(com.kiyo.mobile.ui.RoomNotificationActivity p0) {
        super();
        this.a = p0;
    }

    public final boolean onTouch(android.view.View p0, android.view.MotionEvent p1) {
        boolean p0 = RoomNotificationActivity.i1(this.a, p0, p1);
        return p0;
    }

}