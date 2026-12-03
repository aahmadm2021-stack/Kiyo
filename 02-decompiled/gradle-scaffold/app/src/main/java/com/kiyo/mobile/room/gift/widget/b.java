package com.kiyo.mobile.room.gift.widget;

// Source file: SourceFile
public final class b implements android.view.View$OnTouchListener {
    public final com.kiyo.mobile.room.gift.widget.GiftPagerSelector a;

    public b(com.kiyo.mobile.room.gift.widget.GiftPagerSelector p0) {
        super();
        this.a = p0;
    }

    public final boolean onTouch(android.view.View p0, android.view.MotionEvent p1) {
        boolean p0 = GiftPagerSelector.k(this.a, p0, p1);
        return p0;
    }

}