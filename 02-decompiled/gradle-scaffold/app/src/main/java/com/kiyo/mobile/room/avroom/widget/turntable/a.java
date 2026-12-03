package com.kiyo.mobile.room.avroom.widget.turntable;

// Source file: SourceFile
public final class a implements android.view.animation.Interpolator {
    public final com.kiyo.mobile.room.avroom.widget.turntable.TurntableBannerView a;
    public final boolean b;

    public a(com.kiyo.mobile.room.avroom.widget.turntable.TurntableBannerView p0, boolean p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final float getInterpolation(float p0) {
        float p0 = TurntableBannerView.a(this.a, this.b, p0);
        return p0;
    }

}