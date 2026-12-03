package com.kiyo.mobile.room.avroom.widget.enter;

// Source file: SourceFile
public final class b implements android.animation.TimeInterpolator {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;

    public b(float p0, float p1, float p2, float p3, float p4, float p5, float p6) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        this.f = p5;
        this.g = p6;
    }

    public final float getInterpolation(float p0) {
        float p0 = ComingMsgView$objectAnimator$2.a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, p0);
        return p0;
    }

}