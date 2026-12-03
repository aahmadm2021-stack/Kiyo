package com.zhpan.bannerview;

import aa.a;
import aa.b;
import aa.e;
import aa.f;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import ba.b;
import ba.c;
import ca.a;
import ca.c;
import ea.a;
import fa.a;
import ga.b;
import ia.b;
import java.util.Collections;
import java.util.List;

// Source file: SourceFile
// Generic Signature: <T:Ljava/lang/Object;>Landroid/widget/RelativeLayout;Landroidx/lifecycle/s;
public class BannerViewPager extends android.widget.RelativeLayout implements androidx.lifecycle.s {
    private int a;
    private boolean b;
    private boolean c;
    private com.zhpan.bannerview.BannerViewPager$b d;
    private ga.b e;
    private android.widget.RelativeLayout f;
    private androidx.viewpager2.widget.ViewPager2 g;
    private ba.b h;
    private final android.os.Handler i;
    private com.zhpan.bannerview.a j;
    private androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback k;
    private final Runnable l;
    private android.graphics.RectF m;
    private android.graphics.Path n;
    private int o;
    private int p;
    private final androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback q;

    public BannerViewPager(android.content.Context p0, android.util.AttributeSet p1) {
        super(p0, p1, 0);
    }

    public BannerViewPager(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        super(p0, p1, p2);
        Looper v0 = Looper.getMainLooper();
        Handler p2 = new Handler(v0);
        this.i = p2;
        a p2 = new a(this);
        this.l = p2;
        BannerViewPager$a p2 = new BannerViewPager$a(this);
        this.q = p2;
        this.i(p0, p1);
    }

    private void B(java.util.List p0) {
        this.setIndicatorValues(p0);
        c v0 = this.h.b();
        b v0 = v0.c();
        int v1 = this.g.getCurrentItem();
        int p0 = p0.size();
        int p0 = a.c(v1, p0);
        v0.q(p0);
        this.e.D();
    }

    private void C(int p0) {
        boolean v0 = this.s();
        if (v0 != 0) {
            int v2 = this.j.h();
            int v2 = a.b(v2);
            this.g.setCurrentItem((v2 + p0), 0);
        } else {
            this.g.setCurrentItem(p0, 0);
        }
    }

    public static void b(com.zhpan.bannerview.BannerViewPager p0, java.util.List p1) {
        p0.u(p1);
    }

    public static void c(com.zhpan.bannerview.BannerViewPager p0) {
        p0.h();
    }

    static void d(com.zhpan.bannerview.BannerViewPager p0, int p1, float p2, int p3) {
        p0.y(p1, p2, p3);
    }

    static void e(com.zhpan.bannerview.BannerViewPager p0, int p1) {
        p0.z(p1);
    }

    static void f(com.zhpan.bannerview.BannerViewPager p0, int p1) {
        p0.x(p1);
    }

    private int getInterval() {
        c v0 = this.h.b();
        int v0 = v0.e();
        return v0;
    }

    private void h() {
        if (this.j != 0) {
            int v0 = this.j.h();
            if (v0 > 1) {
                boolean v0 = this.r();
                if (v0 != 0) {
                    int v2 = this.g.getCurrentItem();
                    this.g.setCurrentItem((v2 + 1));
                    int v2 = this.getInterval();
                    this.i.postDelayed(this.l, ((long) v2), v3);
                }
            }
        }
    }

    private void i(android.content.Context p0, android.util.AttributeSet p1) {
        b v0 = new b();
        this.h = v0;
        v0.d(p0, p1);
        this.q();
    }

    private void j() {
        List v0 = this.j.getData();
        if (v0 != 0) {
            this.setIndicatorValues(v0);
            this.setupViewPager(v0);
            this.p();
        }
    }

    private void k(ia.b p0, java.util.List p1) {
        ViewParent v0 = ((View) this.e).getParent();
        if (v0 == 0) {
            this.f.removeAllViews();
            this.f.addView(((View) this.e));
            this.m();
            this.l();
        }
        this.e.setIndicatorOptions(p0);
        int p1 = p1.size();
        p0.v(p1);
        this.e.D();
    }

    private void l() {
        ViewGroup$LayoutParams v0 = ((View) this.e).getLayoutParams();
        c v1 = this.h.b();
        int v1 = v1.a();
        if (v1 != 0) {
            if (v1 != 2) {
                if (v1 != 4) {
                } else {
                    ((RelativeLayout$LayoutParams) v0).addRule(11);
                    ((RelativeLayout$LayoutParams) v0).addRule(9);
                    ((RelativeLayout$LayoutParams) v0).addRule(14);
                }
            }
        }
    }

    private void m() {
        ViewGroup$LayoutParams v0 = ((View) this.e).getLayoutParams();
        c v1 = this.h.b();
        c$a v1 = v1.b();
        if (v1 == 0) {
            int v1 = a.a(1092616192);
            ((ViewGroup$MarginLayoutParams) v0).setMargins(v1, v1, v1, v1);
        } else {
            int v2 = v1.b();
            int v3 = v1.d();
            int v4 = v1.c();
            int v1 = v1.a();
            ((ViewGroup$MarginLayoutParams) v0).setMargins(v2, v3, v4, v1);
        }
    }

    private void n(int p0) {
        c v0 = this.h.b();
        float v0 = v0.j();
        if (p0 == 4) {
            this.h.g(1, v0);
        } else {
            if (this.h == 8) {
                this.h.g(0, v0);
            }
        }
    }

    private void o(ba.c p0) {
        int v0 = p0.l();
        int v1 = p0.f();
        if (v1 == -1000) {
            if (v0 != -1000) {
                View v2 = this.g.getChildAt(0);
                int v4 = p0.h();
                int v5 = p0.i();
                int p0 = p0.i();
                if (v4 == 0) {
                    ((RecyclerView) v2).setPadding((p0 + v1), 0, (v5 + v0), 0);
                } else {
                    if (v4 == 1) {
                        ((RecyclerView) v2).setPadding(0, (p0 + v1), 0, (v5 + v0));
                    }
                }
                ((RecyclerView) v2).setClipToPadding(0);
            }
            this.h.a();
        }
    }

    private void p() {
        c v0 = this.h.b();
        int v0 = v0.m();
        if (v0 > 0) {
            c.a(this, ((float) v0));
        }
    }

    private void q() {
        Context v0 = this.getContext();
        View.inflate(v0, f.a, this);
        View v0 = this.findViewById(e.b);
        this.g = ((ViewPager2) v0);
        View v0 = this.findViewById(e.a);
        this.f = ((RelativeLayout) v0);
        CompositePageTransformer v1 = this.h.c();
        this.g.setPageTransformer(v1);
    }

    private boolean r() {
        c v0 = this.h.b();
        boolean v0 = v0.p();
        return v0;
    }

    private boolean s() {
        if (this.h != 0) {
            c v0 = this.h.b();
            if (v0 != 0) {
                c v0 = this.h.b();
                boolean v0 = v0.q();
                if (v0 != 0) {
                    if (this.j != 0) {
                        int v0 = this.j.h();
                        if (v0 > 1) {
                        } else {
                        }
                        return 0;
                    }
                }
            }
        }
    }

    // Signature: (Ljava/util/List<+TT;>;)V
    private void setIndicatorValues(java.util.List p0) {
        c v0 = this.h.b();
        int v2 = v0.d();
        this.f.setVisibility(v2);
        v0.t();
        if (this.b != 0) {
            if (this.e == 0) {
                Context v2 = this.getContext();
                a v1 = new a(v2);
                this.e = v1;
            }
            b v0 = v0.c();
            this.k(v0, p0);
        }
    }

    // Signature: (Ljava/util/List<TT;>;)V
    private void setupViewPager(java.util.List p0) {
        if (this.j != 0) {
            c v0 = this.h.b();
            int v1 = v0.o();
            if (v1 != 0) {
                int v2 = v0.o();
                a.a(this.g, v2);
            }
            this.a = 0;
            boolean v3 = v0.q();
            this.j.m(v3);
            this.j.n(this.d);
            this.g.setAdapter(this.j);
            boolean v2 = this.s();
            if (v2 != 0) {
                int p0 = p0.size();
                int p0 = a.b(p0);
                this.g.setCurrentItem(p0, 0);
            }
            this.g.unregisterOnPageChangeCallback(this.q);
            this.g.registerOnPageChangeCallback(this.q);
            int v1 = v0.h();
            this.g.setOrientation(v1);
            int v1 = v0.g();
            this.g.setOffscreenPageLimit(v1);
            this.o(v0);
            int p0 = v0.k();
            this.n(p0);
            this.K();
            return;
        }
        NullPointerException p0 = new NullPointerException("You must set adapter for BannerViewPager");
        throw p0;
    }

    private boolean t() {
        c v0 = this.h.b();
        boolean v0 = v0.s();
        return v0;
    }

    private void u(java.util.List p0) {
        boolean v0 = this.isAttachedToWindow();
        if (v0 != 0) {
            if (p0 != 0) {
                if (this.j != 0) {
                    this.L();
                    this.j.setData(p0);
                    this.j.notifyDataSetChanged();
                    int v0 = this.getCurrentItem();
                    this.C(v0);
                    this.B(p0);
                    this.K();
                }
            }
        }
    }

    private void v(int p0, int p1, int p2) {
        if (p1 > p2) {
            c p1 = this.h.b();
            boolean p1 = p1.q();
            if (p1 == 0) {
                if (this.a == 0) {
                    if ((p0 - this.o) > 0) {
                        ViewParent p0 = this.getParent();
                        p0.requestDisallowInterceptTouchEvent(0);
                    } else {
                        ViewParent p1 = this.getParent();
                        List v2 = this.getData();
                        int v2 = v2.size();
                        if (this.a == (v2 - 1)) {
                            if ((p0 - this.o) >= 0) {
                            }
                            p1.requestDisallowInterceptTouchEvent(1);
                            ViewParent p0 = this.getParent();
                            p0.requestDisallowInterceptTouchEvent(1);
                            if (1 > p1) {
                                ViewParent p0 = this.getParent();
                                p0.requestDisallowInterceptTouchEvent(1);
                            }
                        }
                    }
                }
            }
        }
    }

    private void w(int p0, int p1, int p2) {
        if (p2 > p1) {
            c p1 = this.h.b();
            boolean p1 = p1.q();
            if (p1 == 0) {
                if (this.a == 0) {
                    if ((p0 - this.p) > 0) {
                        ViewParent p0 = this.getParent();
                        p0.requestDisallowInterceptTouchEvent(0);
                    } else {
                        ViewParent p1 = this.getParent();
                        List v2 = this.getData();
                        int v2 = v2.size();
                        if (this.a == (v2 - 1)) {
                            if ((p0 - this.p) >= 0) {
                            }
                            p1.requestDisallowInterceptTouchEvent(1);
                            ViewParent p0 = this.getParent();
                            p0.requestDisallowInterceptTouchEvent(1);
                            if (p1 > 1) {
                                ViewParent p0 = this.getParent();
                                p0.requestDisallowInterceptTouchEvent(1);
                            }
                        }
                    }
                }
            }
        }
    }

    private void x(int p0) {
        if (this.e != 0) {
            this.e.onPageScrollStateChanged(p0);
        }
        if (this.k != 0) {
            this.k.onPageScrollStateChanged(p0);
        }
    }

    private void y(int p0, float p1, int p2) {
        int v0 = this.j.h();
        c v1 = this.h.b();
        v1.q();
        int p0 = a.c(p0, v0);
        if (v0 > 0) {
            if (this.k != 0) {
                this.k.onPageScrolled(p0, p1, p2);
            }
            if (this.e != 0) {
                this.e.onPageScrolled(p0, p1, p2);
            }
        }
    }

    private void z(int p0) {
        int v0 = this.j.h();
        c v1 = this.h.b();
        boolean v1 = v1.q();
        int v2 = a.c(p0, v0);
        this.a = v2;
        if (v0 > 0) {
            if (v1 != 0) {
                if (p0 != 0) {
                    if (p0 == 999) {
                    } else {
                    }
                    if (0 != 0) {
                        this.C(v2);
                    }
                    if (this.k != 0) {
                        this.k.onPageSelected(this.a);
                    }
                    if (this.e != 0) {
                        this.e.onPageSelected(this.a);
                    }
                }
            }
        }
    }

    public void A(java.util.List p0) {
        b v0 = new b(this, p0);
        this.post(v0);
    }

    public com.zhpan.bannerview.BannerViewPager D(com.zhpan.bannerview.a p0) {
        this.j = p0;
        return this;
    }

    public void E(int p0, boolean p1) {
        boolean v0 = this.s();
        if (v0 != 0) {
            int v0 = this.j.h();
            if (p0 >= v0) {
            }
            int v1 = this.g.getCurrentItem();
            c v2 = this.h.b();
            v2.q();
            int v2 = a.c(v1, v0);
            if (v1 != (v0 + -1)) {
                if ((v0 + -1) == 0) {
                    if (v2 == (v0 + -1)) {
                        this.g.setCurrentItem((v1 + 1), p1);
                    } else {
                        if (v2 == 0) {
                            if (this.g == (v0 + -1)) {
                                this.g.setCurrentItem(((v1 + 1) + -1), p1);
                            } else {
                                this.g.setCurrentItem((((v1 + 1) + -1) + (this.g - v2)), p1);
                                this.g.setCurrentItem((this.g - v2), p1);
                            }
                        }
                    }
                }
            }
        }
    }

    public com.zhpan.bannerview.BannerViewPager F(int p0, int p1, int p2, int p3) {
        c v0 = this.h.b();
        v0.z(p0, p1, p2, p3);
        return this;
    }

    public com.zhpan.bannerview.BannerViewPager G(androidx.lifecycle.Lifecycle p0) {
        p0.a(this);
        return this;
    }

    public com.zhpan.bannerview.BannerViewPager H(com.zhpan.bannerview.BannerViewPager$b p0) {
        this.d = p0;
        return this;
    }

    public com.zhpan.bannerview.BannerViewPager I(boolean p0) {
        this.g.setLayoutDirection(p0);
        c v0 = this.h.b();
        v0.L(p0);
        return this;
    }

    public com.zhpan.bannerview.BannerViewPager J(boolean p0) {
        c v0 = this.h.b();
        v0.N(p0);
        return this;
    }

    public void K() {
        if (this.c == 0) {
            boolean v0 = this.r();
            if (v0 != 0) {
                if (this.j != 0) {
                    int v0 = this.j.h();
                    if (v0 > 1) {
                        int v3 = this.getInterval();
                        this.i.postDelayed(this.l, ((long) v3), v4);
                        this.c = 1;
                    }
                }
            }
        }
    }

    public void L() {
        if (this.c != 0) {
            this.i.removeCallbacks(this.l);
            this.c = 0;
        }
    }

    protected void dispatchDraw(android.graphics.Canvas p0) {
        c v0 = this.h.b();
        float[] v0 = v0.n();
        if (this.m != 0) {
            if (this.n != 0) {
                if (v0 != 0) {
                    int v2 = this.getWidth();
                    this.m.right = ((float) v2);
                    int v2 = this.getHeight();
                    this.m.bottom = ((float) v2);
                    this.n.addRoundRect(this.m, v0, Path$Direction.CW);
                    p0.clipPath(this.n);
                }
            }
        }
        this.dispatchDraw(p0);
    }

    public boolean dispatchTouchEvent(android.view.MotionEvent p0) {
        int v0 = p0.getAction();
        if (v0 != 0) {
            if (v0 != 1) {
                if (v0 != 3) {
                    if (v0 != 4) {
                    } else {
                        this.c = 0;
                        this.K();
                        this.c = 4;
                        this.L();
                    }
                    boolean p0 = this.dispatchTouchEvent(p0);
                    return p0;
                }
            }
        }
    }

    public void g(java.util.List p0) {
        if (this.j != 0) {
            this.j.setData(p0);
            this.j();
            return;
        }
        NullPointerException p0 = new NullPointerException("You must set adapter for BannerViewPager");
        throw p0;
    }

    // Signature: ()Lcom/zhpan/bannerview/a;
    public com.zhpan.bannerview.a getAdapter() {
        return this.j;
    }

    public int getCurrentItem() {
        return this.a;
    }

    // Signature: ()Ljava/util/List<TT;>;
    public java.util.List getData() {
        if (this.j != 0) {
            List v0 = this.j.getData();
            return v0;
        }
        List v0 = Collections.emptyList();
        return v0;
    }

    protected void onAttachedToWindow() {
        this.onAttachedToWindow();
        if (this.h != 0) {
            boolean v0 = this.t();
            if (v0 != 0) {
                this.K();
            }
        }
    }

    @b0("Lifecycle$Event.ON_DESTROY")
    public void onDestroy() {
        this.L();
    }

    protected void onDetachedFromWindow() {
        if (this.h != 0) {
            boolean v0 = this.t();
            if (v0 != 0) {
                this.L();
            }
        }
        this.onDetachedFromWindow();
    }

    public boolean onInterceptTouchEvent(android.view.MotionEvent p0) {
        boolean v0 = this.g.isUserInputEnabled();
        if (v0 != 0) {
            if (this.j != 0) {
                List v0 = this.j.getData();
                int v0 = v0.size();
                if (v0 <= 1) {
                } else {
                } else {
                }
                if (1 != 0) {
                    boolean p0 = this.onInterceptTouchEvent(p0);
                    return p0;
                }
                int v0 = p0.getAction();
                if (v0 != 0) {
                    if (v0 != 1) {
                        if (v0 != 2) {
                            if (v0 != 3) {
                                float v0 = p0.getX();
                                float v1 = p0.getY();
                                int v3 = Math.abs((((int) v0) - this.o));
                                int v4 = Math.abs((((int) v1) - this.p));
                                c v5 = this.h.b();
                                int v5 = v5.h();
                                if (v5 == 3) {
                                this.w(((int) v1), v3, v4);
                                } else {
                                if (v5 == 0) {
                                this.v(((int) v0), v3, v4);
                                ViewParent v0 = this.getParent();
                                v0.requestDisallowInterceptTouchEvent(((int) v1));
                                float v0 = p0.getX();
                                this.o = ((int) v0);
                                float v0 = p0.getY();
                                this.p = ((int) v0);
                                ViewParent v0 = this.getParent();
                                c v1 = this.h.b();
                                boolean v1 = v1.r();
                                v0.requestDisallowInterceptTouchEvent((v1 ^ 3));
                                }
                                }
                                boolean p0 = this.onInterceptTouchEvent(p0);
                                return p0;
                            }
                        }
                    }
                }
            }
        }
    }

    @b0("Lifecycle$Event.ON_PAUSE")
    public void onPause() {
        this.L();
    }

    protected void onRestoreInstanceState(android.os.Parcelable p0) {
        Parcelable v0 = ((Bundle) p0).getParcelable("SUPER_STATE");
        this.onRestoreInstanceState(v0);
        int v0 = ((Bundle) p0).getInt("CURRENT_POSITION");
        this.a = v0;
        boolean p0 = ((Bundle) p0).getBoolean("IS_CUSTOM_INDICATOR");
        this.b = p0;
        this.E(this.a, 0);
    }

    @b0("Lifecycle$Event.ON_RESUME")
    public void onResume() {
        boolean v0 = this.isAttachedToWindow();
        if (v0 == 0) {
            boolean v0 = this.t();
            if (v0 == 0) {
                this.K();
            }
        }
    }

    protected android.os.Parcelable onSaveInstanceState() {
        Parcelable v0 = this.onSaveInstanceState();
        Bundle v1 = new Bundle();
        v1.putParcelable("SUPER_STATE", v0);
        v1.putInt("CURRENT_POSITION", this.a);
        v1.putBoolean("IS_CUSTOM_INDICATOR", this.b);
        return v1;
    }

    public void setCurrentItem(int p0) {
        this.E(p0, 1);
    }

    // === Inner / Anonymous Class: BannerViewPager$a ===
    // Source file: SourceFile
    class BannerViewPager$a extends androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback {
        final com.zhpan.bannerview.BannerViewPager a;

        BannerViewPager$a(com.zhpan.bannerview.BannerViewPager p0) {
            this.a = p0;
            super();
        }

        public void onPageScrollStateChanged(int p0) {
            this.onPageScrollStateChanged(p0);
            BannerViewPager.f(this.a, p0);
        }

        public void onPageScrolled(int p0, float p1, int p2) {
            this.onPageScrolled(p0, p1, p2);
            BannerViewPager.d(this.a, p0, p1, p2);
        }

        public void onPageSelected(int p0) {
            this.onPageSelected(p0);
            BannerViewPager.e(this.a, p0);
        }

    }

    // === Inner / Anonymous Class: BannerViewPager$b ===
    // Source file: SourceFile
    public abstract interface BannerViewPager$b {
        public abstract void a(android.view.View p0, int p1);

    }
}
