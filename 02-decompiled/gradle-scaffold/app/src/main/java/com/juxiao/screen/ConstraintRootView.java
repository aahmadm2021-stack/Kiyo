package com.juxiao.screen;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class ConstraintRootView extends androidx.constraintlayout.widget.ConstraintLayout implements com.juxiao.screen.c {
    private final int a;
    private int b;
    private int c;
    private final kotlin.f d;
    private boolean e;
    private boolean f;
    private int g;
    private com.juxiao.screen.d h;
    private com.juxiao.screen.b i;

    public ConstraintRootView(android.content.Context p0, android.util.AttributeSet p1) {
        this.<init>(p0, p1, 0, 4, 0);
    }

    public ConstraintRootView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        Resources p0 = this.getResources();
        t.e(p0, "resources");
        DisplayMetrics p0 = p0.getDisplayMetrics();
        this.a = p0.widthPixels;
        f p0 = g.a(LazyThreadSafetyMode.NONE, ConstraintRootView$mEndAnimator$2.INSTANCE);
        this.d = p0;
        ValueAnimator p0 = this.getMEndAnimator();
        ConstraintRootView$a p1 = new ConstraintRootView$a(this);
        p0.addUpdateListener(p1);
        ValueAnimator p0 = this.getMEndAnimator();
        ConstraintRootView$b p1 = new ConstraintRootView$b(this);
        p0.addListener(p1);
    }

    public ConstraintRootView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    private final android.animation.ValueAnimator getMEndAnimator() {
        Object v0 = this.d.getValue();
        return ((ValueAnimator) v0);
    }

    private static void getMOrientation$annotations() {
        return;
    }

    public static final int k(com.juxiao.screen.ConstraintRootView p0) {
        return p0.b;
    }

    public static final int l(com.juxiao.screen.ConstraintRootView p0) {
        return p0.c;
    }

    public static final com.juxiao.screen.b m(com.juxiao.screen.ConstraintRootView p0) {
        return p0.i;
    }

    public static final com.juxiao.screen.d n(com.juxiao.screen.ConstraintRootView p0) {
        return p0.h;
    }

    public static final int o(com.juxiao.screen.ConstraintRootView p0) {
        return p0.g;
    }

    public static final int p(com.juxiao.screen.ConstraintRootView p0) {
        return p0.a;
    }

    public static final void q(com.juxiao.screen.ConstraintRootView p0, boolean p1) {
        p0.e = p1;
    }

    public static final void r(com.juxiao.screen.ConstraintRootView p0, int p1) {
        p0.b = p1;
    }

    public static final void s(com.juxiao.screen.ConstraintRootView p0, int p1) {
        p0.g = p1;
    }

    private final void t(int p0) {
        int p0 = Math.abs(p0);
        if (this.g == 1) {
            if (p0 > (this.a / 3)) {
                this.c = this.a;
            } else {
                if (this.g == 0) {
                    if (p0 > (this.a / 3)) {
                        this.c = 0;
                    }
                }
            }
        }
    }

    private final int u(int p0) {
        int p0 = Math.abs(p0);
        if (this.g == 1) {
        } else {
        }
        return (this.a - ((p0 + -50) + -50));
    }

    private final boolean v(int p0, int p1) {
        if (this.g == 1) {
            if ((p1 - p0) > 50) {
                if ((p0 - (p1 - p0)) > 50) {
                }
            }
            return 1;
        }
    }

    public int getClearSide() {
        return this.g;
    }

    public boolean onInterceptTouchEvent(android.view.MotionEvent p0) {
        t.f(p0, "event");
        if (this.i != 0) {
            boolean v0 = this.i.c();
            if (v0 == 0) {
                float v0 = p0.getX();
                int v1 = p0.getAction();
                if ((v1 & 255) != 0) {
                    if ((v1 & 255) != 2) {
                    } else {
                        boolean v0 = this.v(this.b, ((int) v0));
                        if (v0 != 0) {
                            if (this.f == 0) {
                                this.e = 1;
                                return 1;
                                ValueAnimator v1 = this.getMEndAnimator();
                                boolean v1 = v1.isRunning();
                                this.f = v1;
                                this.b = this.f;
                            }
                        }
                    }
                    boolean p0 = this.onInterceptTouchEvent(1);
                    return p0;
                    boolean p0 = this.onTouchEvent(p0);
                    return p0;
                }
            }
        }
    }

    public boolean onTouchEvent(android.view.MotionEvent p0) {
        t.f(p0, "event");
        if (this.i != 0) {
            boolean v1 = this.i.c();
            if (v1 == 0) {
                float v1 = p0.getX();
                int v3 = p0.getAction();
                if ((v3 & 255) != 1) {
                    if ((v3 & 255) != 2) {
                        if ((v3 & 255) != 5) {
                            boolean v1 = this.v(this.b, ((int) v1));
                            if (v1 != 0) {
                                if (this.e != 0) {
                                int p0 = this.u((((int) v1) - this.b));
                                int v1 = this.getClearSide();
                                if (v1 == 0) {
                                5.b(p0);
                                }
                                if (this.h != 0) {
                                this.h.a(p0, 0);
                                }
                                return 1;
                                boolean v0 = this.v(this.b, 0);
                                if (v0 != 0) {
                                if (this.e == 0) { /* -> :cond_66 */ }
                                int v0 = this.u((((int) v1) - this.b));
                                this.b = v0;
                                this.t((((int) v1) - this.b));
                                ValueAnimator v0 = this.getMEndAnimator();
                                v0.start();
                                }
                                }
                            }
                            boolean p0 = this.onTouchEvent(p0);
                            return p0;
                            boolean p0 = this.onTouchEvent(p0);
                            return p0;
                        }
                    }
                }
            }
        }
    }

    public void release() {
        this.h = 0;
        this.i = 0;
        ValueAnimator v0 = this.getMEndAnimator();
        v0.removeAllUpdateListeners();
        ValueAnimator v0 = this.getMEndAnimator();
        v0.removeAllListeners();
        ValueAnimator v0 = this.getMEndAnimator();
        v0.end();
        ValueAnimator v0 = this.getMEndAnimator();
        v0.cancel();
    }

    public void setClearSide(int p0) {
        this.g = p0;
    }

    public void setIClearEvent(com.juxiao.screen.b p0) {
        this.i = p0;
    }

    public void setIPositionCallBack(com.juxiao.screen.d p0) {
        this.h = p0;
    }

    // === Inner / Anonymous Class: ConstraintRootView$a ===
    // Source file: SourceFile
    final class ConstraintRootView$a implements android.animation.ValueAnimator$AnimatorUpdateListener {
        final com.juxiao.screen.ConstraintRootView a;

        ConstraintRootView$a(com.juxiao.screen.ConstraintRootView p0) {
            this.a = p0;
            super();
        }

        public final void onAnimationUpdate(android.animation.ValueAnimator p0) {
            int v0 = ConstraintRootView.k(this.a);
            int v1 = ConstraintRootView.l(this.a);
            int v2 = ConstraintRootView.k(this.a);
            t.e(p0, "it");
            Object p0 = p0.getAnimatedValue();
            if (p0 != 0) {
                float p0 = ((Float) p0).floatValue();
                d v0 = ConstraintRootView.n(this.a);
                if (v0 != 0) {
                    v0.a(((int) (((float) v0) + (((float) (v1 - v2)) * p0))), 0);
                }
                return;
            }
            NullPointerException p0 = new NullPointerException("null cannot be cast to non-null type kotlin.Float");
            throw p0;
        }

    }

    // === Inner / Anonymous Class: ConstraintRootView$b ===
    // Source file: SourceFile
    public final class ConstraintRootView$b extends android.animation.AnimatorListenerAdapter {
        final com.juxiao.screen.ConstraintRootView a;

        ConstraintRootView$b(com.juxiao.screen.ConstraintRootView p0) {
            this.a = p0;
            super();
        }

        public void onAnimationEnd(android.animation.Animator p0) {
            int p0 = ConstraintRootView.o(this.a);
            if (p0 != 1) {
                int p0 = ConstraintRootView.o(this.a);
                if (p0 == 0) {
                    int p0 = ConstraintRootView.l(this.a);
                    int v2 = ConstraintRootView.p(this.a);
                    if (p0 == v2) {
                        b p0 = ConstraintRootView.m(this.a);
                        if (p0 != 0) {
                            p0.a();
                        }
                        ConstraintRootView.s(this.a, 0);
                    } else {
                        int p0 = ConstraintRootView.o(this.a);
                        if (p0 != 1) {
                            int p0 = ConstraintRootView.o(this.a);
                            if (p0 == 0) {
                                int p0 = ConstraintRootView.l(this.a);
                                if (p0 == 0) {
                                    b p0 = ConstraintRootView.m(this.a);
                                    if (p0 != 0) {
                                    p0.d();
                                    }
                                    ConstraintRootView.s(this.a, 1);
                                }
                            }
                            int v1 = ConstraintRootView.l(this.a);
                            ConstraintRootView.r(this.a, v1);
                            ConstraintRootView.q(this.a, 0);
                        }
                    }
                }
            }
        }

    }
}
