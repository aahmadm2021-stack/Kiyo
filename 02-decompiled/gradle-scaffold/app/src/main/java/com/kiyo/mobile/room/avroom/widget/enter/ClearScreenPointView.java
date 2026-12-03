package com.kiyo.mobile.room.avroom.widget.enter;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.a;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.g;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.databinding.LayoutWidgetClearScreenPointBinding;
import com.tongdaxing.xchat_core.DemoCache;
import kotlin.jvm.internal.t;
import kotlin.v;

// Source file: SourceFile
public final class ClearScreenPointView extends androidx.constraintlayout.widget.ConstraintLayout {
    private boolean a;
    private android.animation.AnimatorSet b;
    private com.tongdaxing.erban.databinding.LayoutWidgetClearScreenPointBinding c;

    public ClearScreenPointView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public ClearScreenPointView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        Context p1 = this.getContext();
        LayoutInflater p1 = LayoutInflater.from(p1);
        ViewDataBinding p1 = g.h(p1, R.layout.layout_widget_clear_screen_point, this, 1);
        t.e(p1, "inflate(...)");
        this.c = ((LayoutWidgetClearScreenPointBinding) p1);
        int p0 = a.getColor(p0, R.color.black_transparent_50);
        this.setBackgroundColor(p0);
        a p0 = new a(this);
        this.setOnClickListener(p0);
        this.setVisibility(8);
    }

    public ClearScreenPointView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static void k(com.kiyo.mobile.room.avroom.widget.enter.ClearScreenPointView p0, android.view.View p1) {
        ClearScreenPointView.l(p0, p1);
    }

    private static final void l(com.kiyo.mobile.room.avroom.widget.enter.ClearScreenPointView p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.m();
    }

    private final void n() {
        this.setVisibility(8);
        if (this.c != 0) {
            if (this.c.ivSwipe != 0) {
                this.c.ivSwipe.clearAnimation();
            }
        }
        if (this.b != 0) {
            this.b.removeAllListeners();
        }
        if (this.b != 0) {
            this.b.cancel();
        }
        this.b = 0;
    }

    private final void p(android.view.View p0) {
        this.setVisibility(0);
        AnimatorSet v1 = new AnimatorSet();
        // array init new float[][2] = { -1020002304, 1127481344 };
        ObjectAnimator v4 = ObjectAnimator.ofFloat(p0, "translationX", new float[][2]);
        v4.setRepeatCount(-1);
        v4.setRepeatMode(1);
        new Animator[][2][0] = v4;
        // array init new float[][2] = { 1065353216, 0 };
        ObjectAnimator p0 = ObjectAnimator.ofFloat(p0, "alpha", new float[][2]);
        p0.setRepeatCount(-1);
        p0.setRepeatMode(1);
        new Animator[][2][1] = p0;
        v1.playTogether(new Animator[][2]);
        v1.setDuration(1200, new Animator[][2]);
        v1.start();
        this.b = v1;
        return;
    }

    public final void m() {
        if (this.a != 0) {
            DemoCache.putClearScreenState();
        }
        this.n();
    }

    public final void o() {
        if (this.c != 0) {
            if (this.c.ivSwipe != 0) {
                boolean v1 = DemoCache.readClearScreenState();
                this.a = v1;
                if (v1 != 0) {
                    if (this.b != 0) {
                        t.c(this.b);
                        boolean v1 = this.b.isRunning();
                        if (v1 == 0) {
                            this.p(this.c.ivSwipe);
                            this.n();
                        }
                    }
                }
            }
        }
    }

    protected void onDetachedFromWindow() {
        this.m();
        this.onDetachedFromWindow();
    }

}