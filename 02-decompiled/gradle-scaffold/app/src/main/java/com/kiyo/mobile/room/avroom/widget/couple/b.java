package com.kiyo.mobile.room.avroom.widget.couple;

// Source file: SourceFile
public final class b implements android.view.animation.Interpolator {
    public final com.kiyo.mobile.room.avroom.widget.couple.CoupleBannerView a;
    public final boolean b;

    public b(com.kiyo.mobile.room.avroom.widget.couple.CoupleBannerView p0, boolean p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final float getInterpolation(float p0) {
        float p0 = CoupleBannerView$translateAnimation$2.a(this.a, this.b, p0);
        return p0;
    }

}