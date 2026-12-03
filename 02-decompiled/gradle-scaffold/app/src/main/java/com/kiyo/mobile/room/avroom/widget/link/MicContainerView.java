package com.kiyo.mobile.room.avroom.widget.link;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.juxiao.androidx.international.utils.f;
import io.reactivex.disposables.b;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.t;
import mb.l;
import wa.m;
import wa.r;
import ya.a;

// Source file: SourceFile
public final class MicContainerView extends android.widget.FrameLayout {
    private io.reactivex.disposables.b a;

    public MicContainerView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public MicContainerView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
    }

    public MicContainerView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static final void a(com.kiyo.mobile.room.avroom.widget.link.MicContainerView p0, io.reactivex.disposables.b p1) {
        p0.a = p1;
    }

    protected void onDetachedFromWindow() {
        if (this.a != 0) {
            boolean v2 = this.a.isDisposed();
            if (v2 == 0) {
            } else {
            }
            if (0 != 0) {
                0.dispose();
            }
        }
        this.a = 0;
        this.onDetachedFromWindow();
    }

    public final void setupMicContainerView(String p0) {
        Context v1 = this.getContext();
        t.e(v1, "getContext(...)");
        new a().<init>(v1, 0, 0, 6, 0);
        new a().setupMicApplyTipsView(p0);
        FrameLayout$LayoutParams p0 = new FrameLayout$LayoutParams(-2, -1);
        p0.gravity = 8388613;
        this.addView(new a(), p0);
        ViewTreeObserver p0 = new a().getViewTreeObserver();
        MicContainerView$setupMicContainerView$1 v0 = new MicContainerView$setupMicContainerView$1(new a(), this);
        p0.addOnGlobalLayoutListener(v0);
    }

    // === Inner / Anonymous Class: MicContainerView$setupMicContainerView$1 ===
    // Source file: SourceFile
    public final class MicContainerView$setupMicContainerView$1 implements android.view.ViewTreeObserver$OnGlobalLayoutListener {
        final com.kiyo.mobile.room.avroom.widget.link.a a;
        final com.kiyo.mobile.room.avroom.widget.link.MicContainerView b;

        MicContainerView$setupMicContainerView$1(com.kiyo.mobile.room.avroom.widget.link.a p0, com.kiyo.mobile.room.avroom.widget.link.MicContainerView p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public void onGlobalLayout() {
            ViewTreeObserver v0 = this.a.getViewTreeObserver();
            v0.removeOnGlobalLayoutListener(this);
            Context v0 = this.b.getContext();
            t.e(v0, "getContext(...)");
            boolean v0 = f.a(v0);
            if (v0 != 0) {
                int v6 = this.a.getWidth();
                new float[][2][0] = (-((float) v6));
                new float[][2][1] = 0;
                ObjectAnimator v0 = ObjectAnimator.ofFloat(this.a, "translationX", new float[][2]);
                t.c(v0);
            } else {
                int v6 = this.a.getWidth();
                new float[][new float[][2]][0] = ((float) v6);
                new float[][new float[][2]][1] = 0;
                ObjectAnimator v0 = ObjectAnimator.ofFloat(this.a, "translationX", new float[][new float[][2]]);
                t.c(v0);
            }
            ObjectAnimator v1 = v0.setDuration(500, 1);
            v1.start();
            MicContainerView$setupMicContainerView$1$onGlobalLayout$1 v1 = new MicContainerView$setupMicContainerView$1$onGlobalLayout$1(this.b, this.a);
            v0.addListener(v1);
        }

    }

    // === Inner / Anonymous Class: MicContainerView$setupMicContainerView$1$onGlobalLayout$1 ===
    // Source file: SourceFile
    public final class MicContainerView$setupMicContainerView$1$onGlobalLayout$1 implements android.animation.Animator$AnimatorListener {
        final com.kiyo.mobile.room.avroom.widget.link.MicContainerView a;
        final com.kiyo.mobile.room.avroom.widget.link.a b;

        MicContainerView$setupMicContainerView$1$onGlobalLayout$1(com.kiyo.mobile.room.avroom.widget.link.MicContainerView p0, com.kiyo.mobile.room.avroom.widget.link.a p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public static void a(mb.l p0, Object p1) {
            MicContainerView$setupMicContainerView$1$onGlobalLayout$1.b(p0, p1);
        }

        private static final void b(mb.l p0, Object p1) {
            t.f(p0, "$tmp0");
            p0.invoke(p1);
        }

        public void onAnimationCancel(android.animation.Animator p0) {
            t.f(p0, "animation");
        }

        public void onAnimationEnd(android.animation.Animator p0) {
            t.f(p0, "animation");
            m v0 = m.z(2, v1, TimeUnit.SECONDS);
            r v1 = a.c();
            m v0 = v0.o(v1);
            MicContainerView$setupMicContainerView$1$onGlobalLayout$1$onAnimationEnd$1 v1 = new MicContainerView$setupMicContainerView$1$onGlobalLayout$1$onAnimationEnd$1(this.a, this.b);
            b v2 = new b(v1);
            b v0 = v0.s(v2);
            MicContainerView.a(this.a, v0);
        }

        public void onAnimationRepeat(android.animation.Animator p0) {
            t.f(p0, "animation");
        }

        public void onAnimationStart(android.animation.Animator p0) {
            t.f(p0, "animation");
        }

    }
}
