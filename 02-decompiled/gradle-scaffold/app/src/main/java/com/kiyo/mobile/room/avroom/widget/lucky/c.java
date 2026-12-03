package com.kiyo.mobile.room.avroom.widget.lucky;

// Source file: SourceFile
public final class c implements android.view.animation.Interpolator {
    public final com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundBannerView a;
    public final boolean b;

    public c(com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundBannerView p0, boolean p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final float getInterpolation(float p0) {
        float p0 = LuckyPoundBannerView.a(this.a, this.b, p0);
        return p0;
    }

}