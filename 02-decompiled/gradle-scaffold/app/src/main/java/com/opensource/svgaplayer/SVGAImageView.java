package com.opensource.svgaplayer;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.jvm.internal.t;
import kotlin.text.k;
import mb.a;
import w8.c;

// Source file: SourceFile
public class SVGAImageView extends android.widget.ImageView {
    private final String a;
    private boolean b;
    private int c;
    private boolean d;
    private boolean e;
    private com.opensource.svgaplayer.SVGAImageView$FillMode f;
    private com.opensource.svgaplayer.b g;
    private android.animation.ValueAnimator h;
    private boolean i;
    private boolean j;
    private final com.opensource.svgaplayer.SVGAImageView$a k;
    private final com.opensource.svgaplayer.SVGAImageView$b l;
    private int m;
    private int n;

    public SVGAImageView(android.content.Context p0, android.util.AttributeSet p1) {
        this.<init>(p0, p1, 0, 4, 0);
    }

    public SVGAImageView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.g(p0, "context");
        super(p0, p1, p2);
        this.a = "SVGAImageView";
        this.f = SVGAImageView$FillMode.Forward;
        this.i = 1;
        this.j = 1;
        SVGAImageView$a p0 = new SVGAImageView$a(this);
        this.k = p0;
        SVGAImageView$b p0 = new SVGAImageView$b(this);
        this.l = p0;
        if (p1 != 0) {
            this.o(p1);
        }
    }

    public SVGAImageView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static final boolean d(com.opensource.svgaplayer.SVGAImageView p0) {
        return p0.i;
    }

    public static final boolean e(com.opensource.svgaplayer.SVGAImageView p0) {
        return p0.j;
    }

    public static final com.opensource.svgaplayer.d f(com.opensource.svgaplayer.SVGAImageView p0) {
        d p0 = p0.getSVGADrawable();
        return p0;
    }

    public static final void g(com.opensource.svgaplayer.SVGAImageView p0, android.animation.Animator p1) {
        p0.p(p1);
    }

    private final com.opensource.svgaplayer.d getSVGADrawable() {
        Drawable v0 = this.getDrawable();
        if ((v0 instanceof d) == 0) {
        }
        return ((d) 0);
    }

    public static final void h(com.opensource.svgaplayer.SVGAImageView p0, android.animation.ValueAnimator p1) {
        p0.q(p1);
    }

    public static final void i(com.opensource.svgaplayer.SVGAImageView p0, boolean p1) {
        p0.b = p1;
    }

    public static final void j(com.opensource.svgaplayer.SVGAImageView p0, com.opensource.svgaplayer.SVGAVideoEntity p1) {
        p0.x(p1);
    }

    private final com.opensource.svgaplayer.SVGAParser$c l(java.lang.ref.WeakReference p0) {
        SVGAImageView$c v0 = new SVGAImageView$c(p0);
        return v0;
    }

    private final double m() {
        try {
            Class v2 = Class.forName("android.animation.ValueAnimator");
            Method v3 = v2.getDeclaredMethod("getDurationScale", new Class[][0]);
            if (v3 != 0) {
                Object v3 = v3.invoke(v2, new Object[][0]);
                if (v3 != 0) {
                    float v3 = ((Float) v3).floatValue();
                }
                if (Double.compare(((double) v3), 0) == 0) {
                    try {
                        new Class[][1][0] = Float.TYPE;
                        Method v3 = v2.getDeclaredMethod("setDurationScale", new Class[][1]);
                        if (v3 != 0) {
                            v3.setAccessible(1);
                            Float v8 = Float.valueOf(1065353216);
                            new Object[][1][0] = v8;
                            v3.invoke(v2, new Object[][1]);
                        }
                        try {
                            c.a.e(this.a, "The animation duration scale has been reset to 1.0x, because you closed it on developer options.");
                        } else {
                            return ((double) v3);
                            catch (Exception e) {
                                TypeCastException v2 = new TypeCastException("null cannot be cast to non-null type kotlin.Float");
                                throw v2;
                            }
                            return ((double) v3);
                            catch (Exception e) {
                                catch (Exception e) {
                                e.printStackTrace();
                                return ((double) v3);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private final void o(android.util.AttributeSet p0) {
        Context v0 = this.getContext();
        t.b(v0, "context");
        Resources$Theme v0 = v0.getTheme();
        TypedArray p0 = v0.obtainStyledAttributes(p0, a.a, 0, 0);
        int v0 = p0.getInt(a.g, 0);
        this.c = v0;
        boolean v0 = p0.getBoolean(a.e, 0);
        this.d = v0;
        boolean v0 = p0.getBoolean(a.d, 0);
        this.e = v0;
        boolean v0 = p0.getBoolean(a.b, 1);
        this.i = v0;
        boolean v0 = p0.getBoolean(a.c, 1);
        this.j = v0;
        String v0 = p0.getString(a.f);
        if (v0 != 0) {
            int v1 = v0.hashCode();
            switch (v1) {
                case 48: /* branch -> @0x67 */ break;
                case 49: /* branch -> @0x5a */ break;
                case 50: /* branch -> @0x4d */ break;
            }
            boolean v0 = v0.equals("2");
            if (v0 != 0) {
                this.f = SVGAImageView$FillMode.Clear;
                boolean v0 = SVGAImageView$FillMode.Clear.equals("1");
                if (v0 != 0) {
                    this.f = SVGAImageView$FillMode.Forward;
                    boolean v0 = SVGAImageView$FillMode.Forward.equals("0");
                    if (v0 != 0) {
                        this.f = SVGAImageView$FillMode.Backward;
                    }
                }
            }
        }
        String v0 = p0.getString(a.h);
        if (v0 != 0) {
            this.r(v0);
        }
        p0.recycle();
        return;
    }

    private final void p(android.animation.Animator p0) {
        this.b = 0;
        this.B();
        d p0 = this.getSVGADrawable();
        if (p0 != 0) {
            int v0 = this.f.ordinal();
            if (f.a[v0] != 1) {
                if (f.a[v0] != 2) {
                    if (f.a[v0] != 3) {
                    } else {
                        p0.e(1);
                        p0.f(this.n);
                        p0.f(this.m);
                    }
                    if (this.g != 0) {
                        this.g.a();
                    }
                }
            }
        }
    }

    private final void q(android.animation.ValueAnimator p0) {
        d v0 = this.getSVGADrawable();
        if (v0 != 0) {
            if (p0 != 0) {
                Object p0 = p0.getAnimatedValue();
            } else {
            }
            if (0 != 0) {
                int p0 = ((Integer) 0).intValue();
                v0.f(p0);
                int p0 = v0.b();
                SVGAVideoEntity p0 = v0.d();
                int p0 = p0.n();
                if (this.g != 0) {
                    int v0 = v0.b();
                    this.g.b(v0, (((double) (p0 + 1)) / ((double) p0)), v2);
                }
                return;
            }
            TypeCastException p0 = new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            throw p0;
        }
    }

    private final void r(String p0) {
        WeakReference v0 = new WeakReference(this);
        Context v2 = this.getContext();
        SVGAParser v1 = new SVGAParser(v2);
        boolean v2 = k.D(p0, "http://", 0, 2, 0);
        if (v2 == 0) {
            boolean v2 = k.D(p0, "https://", 0, 2, 0);
            if (v2 != 0) {
            } else {
                SVGAParser$c v3 = this.l(v0);
                SVGAParser.p(v1, p0, v3, 0, 4, 0);
            } else {
                URL v2 = new URL(p0);
                SVGAParser$c v3 = this.l(v0);
                SVGAParser.u(v1, v2, v3, 0, 4, 0);
            }
        }
    }

    private final void t(v8.c p0, boolean p1) {
        c.a.e(this.a, "================ start animation ================");
        d p0 = this.getSVGADrawable();
        if (p0 != 0) {
            this.v();
            int v1 = Math.max(0, 0);
            this.m = v1;
            SVGAVideoEntity p0 = p0.d();
            int v1 = p0.n();
            int v0 = Math.min((v1 + -1), ((0 + 2147483647) + -1));
            this.n = v0;
            int[] v0 = new int[]{this.m, v0};
            ValueAnimator v0 = ValueAnimator.ofInt(v0);
            t.b(v0, "animator");
            LinearInterpolator v1 = new LinearInterpolator();
            v0.setInterpolator(v1);
            int p0 = p0.m();
            double v3 = this.m();
            v0.setDuration(((long) (((double) (((this.n - this.m) + 1) * (1000 / p0))) / v3)), (1000 / p0));
            if (this.c <= 0) {
            } else {
            }
            v0.setRepeatCount((99999 + -1));
            v0.addUpdateListener(this.l);
            v0.addListener(this.k);
            if (p1 != 0) {
                v0.reverse();
            } else {
                v0.start();
            }
            this.h = v0;
        }
    }

    private final void v() {
        d v0 = this.getSVGADrawable();
        if (v0 != 0) {
            v0.e(0);
            ImageView$ScaleType v1 = this.getScaleType();
            t.b(v1, "scaleType");
            v0.g(v1);
        }
    }

    private final void x(com.opensource.svgaplayer.SVGAVideoEntity p0) {
        SVGAImageView$d v0 = new SVGAImageView$d(this, p0);
        this.post(v0);
    }

    public final void A(double p0, boolean p1) {
        Drawable v0 = this.getDrawable();
        if ((v0 instanceof d) == 0) {
        }
        if (((d) 0) != 0) {
            SVGAVideoEntity v1 = ((d) 0).d();
            int v1 = v1.n();
            SVGAVideoEntity p1 = ((d) 0).d();
            int p1 = p1.n();
            if (((int) (((double) v1) * p0)) >= p1) {
                if (((int) (((double) v1) * p0)) > 0) {
                    SVGAVideoEntity p0 = ((d) 0).d();
                    int p0 = p0.n();
                }
            }
            this.z((p0 + -1), p2);
        }
    }

    public final void B() {
        this.C(this.d);
    }

    public final void C(boolean p0) {
        if (this.h != 0) {
            this.h.cancel();
        }
        if (this.h != 0) {
            this.h.removeAllListeners();
        }
        if (this.h != 0) {
            this.h.removeAllUpdateListeners();
        }
        d v0 = this.getSVGADrawable();
        if (v0 != 0) {
            v0.h();
        }
        d v0 = this.getSVGADrawable();
        if (v0 != 0) {
            v0.e(p0);
        }
    }

    public final com.opensource.svgaplayer.b getCallback() {
        return this.g;
    }

    public final boolean getClearsAfterDetached() {
        return this.e;
    }

    public final boolean getClearsAfterStop() {
        return this.d;
    }

    public final com.opensource.svgaplayer.SVGAImageView$FillMode getFillMode() {
        return this.f;
    }

    public final int getLoops() {
        return this.c;
    }

    public final void k() {
        d v0 = this.getSVGADrawable();
        if (v0 != 0) {
            v0.e(1);
        }
        d v0 = this.getSVGADrawable();
        if (v0 != 0) {
            v0.a();
        }
        this.setImageDrawable(0);
    }

    public final boolean n() {
        return this.b;
    }

    protected void onDetachedFromWindow() {
        this.onDetachedFromWindow();
        this.C(this.e);
        if (this.e != 0) {
            this.k();
        }
    }

    public boolean onTouchEvent(android.view.MotionEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getAction();
            if (v0 != 0) {
            } else {
                d v0 = this.getSVGADrawable();
                if (v0 != 0) {
                    e v0 = v0.c();
                    HashMap v0 = v0.j();
                    Set v0 = v0.entrySet();
                    Iterator v0 = v0.iterator();
                    boolean v1 = v0.hasNext();
                    if (v1 != 0) {
                        Object v1 = v0.next();
                        Object v2 = ((Map$Entry) v1).getKey();
                        Object v1 = ((Map$Entry) v1).getValue();
                        float v2 = p0.getX();
                        if (Double.compare(v2, ((float) ((int[]) v1)[0])) < 0) { /* -> :cond_1f */ }
                        float v2 = p0.getX();
                        if (Double.compare(v2, ((float) ((int[]) v1)[2])) > 0) { /* -> :cond_1f */ }
                        float v2 = p0.getY();
                        if (Double.compare(v2, ((float) ((int[]) v1)[1])) < 0) { /* -> :cond_1f */ }
                        float v2 = p0.getY();
                        // loop back -> :goto_1f
                    }
                    boolean p0 = this.onTouchEvent(p0);
                    return p0;
                }
                boolean p0 = this.onTouchEvent(p0);
                return p0;
            }
        }
        boolean p0 = this.onTouchEvent(p0);
        return p0;
    }

    public final void s() {
        this.C(0);
        if (this.g != 0) {
            this.g.onPause();
        }
    }

    public final void setCallback(com.opensource.svgaplayer.b p0) {
        this.g = p0;
    }

    public final void setClearsAfterDetached(boolean p0) {
        this.e = p0;
    }

    public final void setClearsAfterStop(boolean p0) {
        this.d = p0;
    }

    public final void setFillMode(com.opensource.svgaplayer.SVGAImageView$FillMode p0) {
        t.g(p0, "<set-?>");
        this.f = p0;
    }

    public final void setLoops(int p0) {
        this.c = p0;
    }

    public final void setOnAnimKeyClickListener(com.opensource.svgaplayer.c p0) {
        t.g(p0, "clickListener");
    }

    public final void setVideoItem(com.opensource.svgaplayer.SVGAVideoEntity p0) {
        e v0 = new e();
        this.u(p0, v0);
    }

    public final void u(com.opensource.svgaplayer.SVGAVideoEntity p0, com.opensource.svgaplayer.e p1) {
        if (p0 == 0) {
            this.setImageDrawable(0);
        } else {
            if (p1 != 0) {
            } else {
                e p1 = new e();
            }
            d v0 = new d(0, p1);
            v0.e(1);
            this.setImageDrawable(v0);
        }
    }

    public final void w() {
        this.y(0, 0);
    }

    public final void y(v8.c p0, boolean p1) {
        this.C(0);
        this.t(p0, p1);
    }

    public final void z(int p0, boolean p1) {
        this.s();
        d v0 = this.getSVGADrawable();
        if (v0 != 0) {
            v0.f(p0);
            if (p1 != 0) {
                this.w();
                if (this.h != 0) {
                    SVGAVideoEntity v0 = v0.d();
                    int v0 = v0.n();
                    float p0 = Math.min(1065353216, (((float) p0) / ((float) v0)));
                    float p0 = Math.max(0, p0);
                    long v0 = this.h.getDuration();
                    this.h.setCurrentPlayTime(((long) (p0 * ((float) v0))), v1);
                }
            }
        }
    }

    // === Inner / Anonymous Class: SVGAImageView$a ===
    // Source file: SourceFile
    final class SVGAImageView$a implements android.animation.Animator$AnimatorListener {
        private final java.lang.ref.WeakReference a;

        public SVGAImageView$a(com.opensource.svgaplayer.SVGAImageView p0) {
            t.g(p0, "view");
            super();
            WeakReference v0 = new WeakReference(p0);
            this.a = v0;
        }

        public void onAnimationCancel(android.animation.Animator p0) {
            Object p0 = this.a.get();
            if (((SVGAImageView) p0) != 0) {
                SVGAImageView.i(((SVGAImageView) p0), 0);
            }
        }

        public void onAnimationEnd(android.animation.Animator p0) {
            Object v0 = this.a.get();
            if (((SVGAImageView) v0) != 0) {
                SVGAImageView.g(((SVGAImageView) v0), p0);
            }
        }

        public void onAnimationRepeat(android.animation.Animator p0) {
            Object p0 = this.a.get();
            if (((SVGAImageView) p0) != 0) {
                b p0 = ((SVGAImageView) p0).getCallback();
                if (p0 != 0) {
                    p0.c();
                }
            }
        }

        public void onAnimationStart(android.animation.Animator p0) {
            Object p0 = this.a.get();
            if (((SVGAImageView) p0) != 0) {
                SVGAImageView.i(((SVGAImageView) p0), 1);
            }
        }

    }

    // === Inner / Anonymous Class: SVGAImageView$b ===
    // Source file: SourceFile
    final class SVGAImageView$b implements android.animation.ValueAnimator$AnimatorUpdateListener {
        private final java.lang.ref.WeakReference a;

        public SVGAImageView$b(com.opensource.svgaplayer.SVGAImageView p0) {
            t.g(p0, "view");
            super();
            WeakReference v0 = new WeakReference(p0);
            this.a = v0;
        }

        public void onAnimationUpdate(android.animation.ValueAnimator p0) {
            Object v0 = this.a.get();
            if (((SVGAImageView) v0) != 0) {
                SVGAImageView.h(((SVGAImageView) v0), p0);
            }
        }

    }

    // === Inner / Anonymous Class: SVGAImageView$c ===
    // Source file: SourceFile
    public final class SVGAImageView$c implements com.opensource.svgaplayer.SVGAParser$c {
        final java.lang.ref.WeakReference a;

        SVGAImageView$c(java.lang.ref.WeakReference p0) {
            this.a = p0;
            super();
        }

        public void onComplete(com.opensource.svgaplayer.SVGAVideoEntity p0) {
            t.g(p0, "videoItem");
            Object v0 = this.a.get();
            if (((SVGAImageView) v0) != 0) {
                SVGAImageView.j(((SVGAImageView) v0), p0);
            }
        }

        public void onError() {
            return;
        }

    }

    // === Inner / Anonymous Class: SVGAImageView$d ===
    // Source file: SourceFile
    final class SVGAImageView$d implements Runnable {
        final com.opensource.svgaplayer.SVGAImageView a;
        final com.opensource.svgaplayer.SVGAVideoEntity b;

        SVGAImageView$d(com.opensource.svgaplayer.SVGAImageView p0, com.opensource.svgaplayer.SVGAVideoEntity p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public final void run() {
            boolean v1 = SVGAImageView.d(this.a);
            this.b.x(v1);
            this.a.setVideoItem(this.b);
            d v0 = SVGAImageView.f(this.a);
            if (v0 != 0) {
                ImageView$ScaleType v1 = this.a.getScaleType();
                t.b(v1, "scaleType");
                v0.g(v1);
            }
            boolean v0 = SVGAImageView.e(this.a);
            if (v0 != 0) {
                this.a.w();
            }
        }

    }

    // === Inner / Anonymous Class: SVGAImageView$FillMode ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/opensource/svgaplayer/SVGAImageView$FillMode;>;
    public final enum SVGAImageView$FillMode {
        private static final com.opensource.svgaplayer.SVGAImageView$FillMode[] $VALUES;
        public static final com.opensource.svgaplayer.SVGAImageView$FillMode Backward;
        public static final com.opensource.svgaplayer.SVGAImageView$FillMode Clear;
        public static final com.opensource.svgaplayer.SVGAImageView$FillMode Forward;

        static {
            SVGAImageView$FillMode v1 = new SVGAImageView$FillMode("Backward", 0);
            SVGAImageView$FillMode.Backward = v1;
            new SVGAImageView$FillMode[][3][0] = v1;
            SVGAImageView$FillMode v1 = new SVGAImageView$FillMode("Forward", 1);
            SVGAImageView$FillMode.Forward = v1;
            new SVGAImageView$FillMode[][3][1] = v1;
            SVGAImageView$FillMode v1 = new SVGAImageView$FillMode("Clear", 2);
            SVGAImageView$FillMode.Clear = v1;
            new SVGAImageView$FillMode[][3][2] = v1;
            SVGAImageView$FillMode.$VALUES = new SVGAImageView$FillMode[][3];
        }

        // Signature: ()V
        private SVGAImageView$FillMode(String p0, int p1) {
            super(p0, p1);
        }

        public static com.opensource.svgaplayer.SVGAImageView$FillMode valueOf(String p0) {
            Enum p0 = Enum.valueOf(SVGAImageView$FillMode.class, p0);
            return ((SVGAImageView$FillMode) p0);
        }

        public static com.opensource.svgaplayer.SVGAImageView$FillMode[] values() {
            Object v0 = SVGAImageView$FillMode.$VALUES.clone();
            return ((SVGAImageView$FillMode[]) v0);
        }

    }
}
