package com.kiyo.mobile.room.avroom.other;

// Source file: SourceFile
public final class q implements android.view.ViewTreeObserver$OnGlobalLayoutListener {
    public final com.kiyo.mobile.room.avroom.other.SoftKeyBoardManager a;

    public q(com.kiyo.mobile.room.avroom.other.SoftKeyBoardManager p0) {
        super();
        this.a = p0;
    }

    public final void onGlobalLayout() {
        SoftKeyBoardManager.a(this.a);
    }

}