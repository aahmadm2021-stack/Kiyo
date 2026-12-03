package com.onesignal;

// Source file: SourceFile
class OneSignalBounceInterpolator implements android.view.animation.Interpolator {
    private double mAmplitude;
    private double mFrequency;

    OneSignalBounceInterpolator(double p0, double p1) {
        super();
        this.mAmplitude = p0;
        this.mFrequency = p2;
    }

    public float getInterpolation(float p0) {
        double v0 = Math.pow(0x4005bf0a8b145769L, v3, (((double) (-p0)) / this.mAmplitude), v1);
        double v2 = Math.cos((this.mFrequency * ((double) p0)), v3);
        return ((float) (((v0 * -1074790400) * v2) + 1072693248));
    }

}