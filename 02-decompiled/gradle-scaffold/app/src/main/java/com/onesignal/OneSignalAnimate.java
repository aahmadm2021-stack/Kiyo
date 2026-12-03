package com.onesignal;

import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;

// Source file: SourceFile
class OneSignalAnimate {
    OneSignalAnimate() {
        super();
    }

    static android.view.animation.Animation animateViewByTranslation(android.view.View p0, float p1, float p2, int p3, android.view.animation.Interpolator p4, android.view.animation.Animation$AnimationListener p5) {
        TranslateAnimation v0 = new TranslateAnimation(0, 0, p1, p2);
        v0.setDuration(((long) p3), p2);
        v0.setInterpolator(p4);
        if (p5 != 0) {
            v0.setAnimationListener(p5);
        }
        p0.setAnimation(v0);
        return v0;
    }

    static android.animation.ValueAnimator animateViewColor(android.view.View p0, int p1, int p2, int p3, android.animation.Animator$AnimatorListener p4) {
        ValueAnimator v0 = new ValueAnimator();
        v0.setDuration(((long) p1), v2);
        int[] p1 = new int[]{p2, p3};
        v0.setIntValues(p1);
        ArgbEvaluator p1 = new ArgbEvaluator();
        v0.setEvaluator(p1);
        OneSignalAnimate$1 p1 = new OneSignalAnimate$1(p0);
        v0.addUpdateListener(p1);
        if (p4 != 0) {
            v0.addListener(p4);
        }
        return v0;
    }

    static android.view.animation.Animation animateViewSmallToLarge(android.view.View p0, int p1, android.view.animation.Interpolator p2, android.view.animation.Animation$AnimationListener p3) {
        new ScaleAnimation().<init>(0, 1065353216, 0, 1065353216, 1, 1056964608, 1, 1056964608);
        new ScaleAnimation().setDuration(((long) p1), 0);
        new ScaleAnimation().setInterpolator(p2);
        if (p3 != 0) {
            new ScaleAnimation().setAnimationListener(p3);
        }
        p0.setAnimation(new ScaleAnimation());
        return new ScaleAnimation();
    }

    // === Inner / Anonymous Class: OneSignalAnimate$1 ===
    // Source file: SourceFile
    class OneSignalAnimate$1 implements android.animation.ValueAnimator$AnimatorUpdateListener {
        final android.view.View val$view;

        OneSignalAnimate$1(android.view.View p0) {
            this.val$view = p0;
            super();
        }

        public void onAnimationUpdate(android.animation.ValueAnimator p0) {
            Object p0 = p0.getAnimatedValue();
            int p0 = ((Integer) p0).intValue();
            this.val$view.setBackgroundColor(p0);
        }

    }
}
