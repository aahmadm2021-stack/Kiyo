package com.jzxiang.pickerview.wheel;

import android.content.Context;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.o;
import f5.a;
import g5.d;
import h5.b;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import m5.a;
import m5.b;
import m5.c;

// Source file: SourceFile
public class WheelView extends android.view.View {
    boolean a;
    int b;
    int c;
    private int d;
    private int e;
    private int f;
    private com.jzxiang.pickerview.wheel.a g;
    private boolean h;
    private int i;
    private android.widget.LinearLayout j;
    private int k;
    private g5.d l;
    private m5.c m;
    private android.graphics.Paint n;
    private android.graphics.Paint o;
    private android.graphics.Paint p;
    private int q;
    private java.util.List r;
    private java.util.List s;
    com.jzxiang.pickerview.wheel.a$c t;
    private java.util.List u;
    private android.database.DataSetObserver v;

    public WheelView(android.content.Context p0, android.util.AttributeSet p1) {
        super(p0, p1);
        this.a = 0;
        this.d = 0;
        this.e = 5;
        this.f = 0;
        c p1 = new c(this);
        this.m = p1;
        LinkedList p1 = new LinkedList();
        this.r = p1;
        LinkedList p1 = new LinkedList();
        this.s = p1;
        WheelView$a p1 = new WheelView$a(this);
        this.t = p1;
        LinkedList p1 = new LinkedList();
        this.u = p1;
        WheelView$b p1 = new WheelView$b(this);
        this.v = p1;
        this.q(p0);
    }

    private boolean A() {
        a v0 = this.getItemsRange();
        if (this.j != 0) {
            int v1 = this.m.f(this.j, this.k, v0, this.d);
            if (this.k != v1) {
            } else {
            }
            this.k = v1;
        } else {
            this.k();
        }
        if (1 == 0) {
            int v4 = v0.c();
            if (this.k == v4) {
                int v1 = this.j.getChildCount();
                int v4 = v0.b();
                if (v1 != v4) {
                } else {
                } else {
                }
                int v5 = v0.c();
                if (this.k > v5) {
                    int v5 = v0.d();
                    if (this.k <= v5) {
                        int v5 = v0.c();
                        if ((this.k - 1) >= v5) {
                            boolean v5 = this.h((this.k - 1), 1);
                            if (v5 == 0) {
                            } else {
                                this.k = (this.k - 1);
                                // loop back -> :goto_4f
                                int v1 = v0.c();
                                this.k = v1;
                            }
                        }
                        int v3 = this.j.getChildCount();
                        int v5 = v0.b();
                        if (v3 < v5) {
                            boolean v5 = this.h((this.k + v3), 0);
                            if (v5 == 0) {
                                int v5 = this.j.getChildCount();
                                if (v5 == 0) {
                                }
                            }
                            // loop back -> :goto_6f
                        }
                        this.k = (this.k + 1);
                        return 1;
                    }
                }
            }
        }
    }

    private void E() {
        boolean v0 = this.A();
        if (v0 != 0) {
            int v0 = this.getWidth();
            this.j(v0, 1073741824);
            int v0 = this.getWidth();
            int v1 = this.getHeight();
            this.v(v0, v1);
        }
    }

    static boolean a(com.jzxiang.pickerview.wheel.WheelView p0) {
        return p0.h;
    }

    static boolean b(com.jzxiang.pickerview.wheel.WheelView p0, boolean p1) {
        p0.h = p1;
        return p1;
    }

    static void c(com.jzxiang.pickerview.wheel.WheelView p0, int p1) {
        p0.l(p1);
    }

    static int d(com.jzxiang.pickerview.wheel.WheelView p0) {
        return p0.i;
    }

    static int e(com.jzxiang.pickerview.wheel.WheelView p0, int p1) {
        p0.i = p1;
        return p1;
    }

    static com.jzxiang.pickerview.wheel.a f(com.jzxiang.pickerview.wheel.WheelView p0) {
        return p0.g;
    }

    private int getItemHeight() {
        if (this.f != 0) {
            return this.f;
        }
        if (this.j != 0) {
            View v0 = this.j.getChildAt(0);
            if (v0 != 0) {
                View v0 = this.j.getChildAt(0);
                int v0 = v0.getHeight();
                this.f = v0;
                return v0;
            }
        }
        int v0 = this.getHeight();
        return (v0 / this.e);
    }

    private m5.a getItemsRange() {
        int v0 = this.getItemHeight();
        if (v0 == 0) {
            return 0;
        }
        int v2 = this.getItemHeight();
        int v3 = this.getHeight();
        if ((v2 * 1) < v3) {
            // loop back -> :goto_b
        }
        if (this.i != 0) {
            if (this.i > 0) {
            }
            int v3 = this.getItemHeight();
            double v1 = Math.asin(((double) (this.i / v3)), (this.i / v3));
        }
        a v2 = new a((((this.d + -1) + -1) - (this.i / v3)), ((int) (((double) ((1 + 2) + 1)) + v1)));
        return v2;
    }

    private boolean h(int p0, boolean p1) {
        View v0 = this.p(p0);
        this.B(v0, p0);
        if (v0 != 0) {
            if (p1 != 0) {
                this.j.addView(v0, 0);
            } else {
                this.j.addView(v0);
            }
        }
        return 1;
    }

    private void i() {
        if (this.j != 0) {
            a v3 = new a();
            this.m.f(this.j, this.k, v3, this.d);
        } else {
            this.k();
        }
        if ((this.d + (this.e / 2)) >= (this.d - (this.e / 2))) {
            boolean v2 = this.h((this.d + (this.e / 2)), 1);
            if (v2 != 0) {
                this.k = (this.d + (this.e / 2));
            }
            // loop back -> :goto_1d
        }
    }

    private int j(int p0, int p1) {
        this.r();
        ViewGroup$LayoutParams v1 = new ViewGroup$LayoutParams(-2, -2);
        this.j.setLayoutParams(v1);
        int v2 = View$MeasureSpec.makeMeasureSpec(p0, 0);
        int v3 = View$MeasureSpec.makeMeasureSpec(0, 0);
        this.j.measure(v2, v3);
        int v0 = this.j.getMeasuredWidth();
        if (p1 == 1073741824) {
        } else {
            int v3 = this.getSuggestedMinimumWidth();
            int v0 = Math.max((v0 + 20), v3);
            if (p1 == -2147483648) {
                if (p0 < v0) {
                } else {
                }
                int v0 = View$MeasureSpec.makeMeasureSpec((v0 + -20), 1073741824);
                int v1 = View$MeasureSpec.makeMeasureSpec(0, 0);
                this.j.measure(v0, v1);
                return v0;
            }
        }
    }

    private void k() {
        if (this.j == 0) {
            Context v1 = this.getContext();
            LinearLayout v0 = new LinearLayout(v1);
            this.j = v0;
            v0.setOrientation(1);
        }
    }

    private void l(int p0) {
        this.i = (this.i + p0);
        int p0 = this.getItemHeight();
        int v2 = this.l.b();
        int v4 = Math.abs((this.i % p0));
        if (v4 <= (p0 / 2)) {
        }
        if (this.a != 0) {
            if (v2 > 0) {
                if (0 > 0) {
                } else {
                    if (0 < 0) {
                    }
                }
                if ((((this.d - (this.i / p0)) + -1) + 1) < 0) {
                    // loop back -> :goto_35
                }
            } else {
                if ((((((this.d - (this.i / p0)) + -1) + 1) + v2) % v2) < 0) {
                } else {
                    if (0 >= v2) {
                    } else {
                        if ((v2 + -1) > 0) {
                            if (0 > 0) {
                            } else {
                                if (((v2 + -1) + -1) < (v2 + -1)) {
                                if (0 < 0) {
                                }
                                }
                            }
                            if ((((v2 + -1) + -1) + 1) != this.d) {
                                this.D((((v2 + -1) + -1) + 1), 0);
                            } else {
                                this.invalidate();
                            }
                            this.i = (this.i - (((((this.d - v2) + 1) + 1) + -1) * p0));
                            int p0 = this.getHeight();
                            if ((this.i - (((((this.d - v2) + 1) + 1) + -1) * p0)) > p0) {
                                int v0 = this.getHeight();
                                int v0 = this.getHeight();
                                this.i = ((this.i % v0) + v0);
                            }
                        }
                    }
                }
            }
        }
    }

    private void m(android.graphics.Canvas p0) {
        int v1 = this.getHeight();
        int v2 = this.getItemHeight();
        int v3 = this.getWidth();
        p0.drawRect(0, ((float) ((v1 / 2) - ((int) (((double) (v2 / 2)) * 0x3ff3333333333333L)))), ((float) v3), ((float) ((v1 / 2) + ((int) (((double) (v2 / 2)) * 0x3ff3333333333333L)))), this.p);
        int v1 = this.getWidth();
        p0.drawLine(0, ((float) ((v1 / 2) - ((int) (((double) (v2 / 2)) * 0x3ff3333333333333L)))), ((float) v1), ((float) ((v1 / 2) - ((int) (((double) (v2 / 2)) * 0x3ff3333333333333L)))), this.n);
        int v1 = this.getWidth();
        p0.drawLine(0, ((float) ((v1 / 2) + ((int) (((double) (v2 / 2)) * 0x3ff3333333333333L)))), ((float) v1), ((float) ((v1 / 2) + ((int) (((double) (v2 / 2)) * 0x3ff3333333333333L)))), this.n);
        int v1 = this.getWidth();
        int v1 = this.getHeight();
        p0.drawLine(((float) (v1 + -1)), ((float) this.q), ((float) (v1 + -1)), ((float) (v1 - this.q)), this.o);
    }

    private void n(android.graphics.Canvas p0) {
        p0.save();
        int v1 = this.getItemHeight();
        int v1 = this.getItemHeight();
        int v2 = this.getHeight();
        p0.translate(1092616192, ((float) ((-(((this.d - this.k) * v1) + ((v1 - v2) / 2))) + this.i)));
        this.j.draw(p0);
        p0.restore();
    }

    private int o(android.widget.LinearLayout p0) {
        if (p0 != 0) {
            View v1 = p0.getChildAt(0);
            if (v1 != 0) {
                View p0 = p0.getChildAt(0);
                int p0 = p0.getMeasuredHeight();
                this.f = p0;
            }
        }
        int p0 = this.getSuggestedMinimumHeight();
        int p0 = Math.max(((this.e * this.f) - ((this.f * 10) / 50)), p0);
        return p0;
    }

    private android.view.View p(int p0) {
        if (this.l != 0) {
            int v0 = this.l.b();
            if (v0 == 0) {
            } else {
                int v0 = this.l.b();
                boolean v1 = this.u(p0);
                if (v1 == 0) {
                    View v0 = this.m.d();
                    View p0 = this.l.c(v0, this.j);
                    return p0;
                }
                if (p0 < 0) {
                    // loop back -> :goto_26
                }
                View v1 = this.m.e();
                View p0 = this.l.a(((p0 + v0) % v0), v1, this.j);
                return p0;
            }
        }
        return 0;
    }

    private void q(android.content.Context p0) {
        Context v1 = this.getContext();
        a v0 = new a(v1, this.t);
        this.g = v0;
        Paint v0 = new Paint();
        this.n = v0;
        v0.setColor(-1703918);
        this.n.setAntiAlias(1);
        this.n.setStrokeWidth(1065353216);
        this.n.setStyle(Paint$Style.FILL);
        Paint v0 = new Paint();
        this.o = v0;
        v0.setColor(-1513240);
        this.o.setAntiAlias(1);
        this.o.setStrokeWidth(1065353216);
        this.o.setStyle(Paint$Style.FILL);
        Paint v0 = new Paint();
        this.p = v0;
        v0.setColor(-1703918);
        this.p.setAlpha(25);
        this.p.setAntiAlias(1);
        this.p.setStyle(Paint$Style.FILL);
        Resources p0 = p0.getResources();
        int p0 = p0.getDimensionPixelSize(a.b);
        this.q = p0;
        this.b = -6710887;
        this.c = -12566464;
    }

    private void r() {
        this.setBackgroundResource(17170443);
    }

    private boolean u(int p0) {
        if (this.l != 0) {
            int v0 = this.l.b();
            if (v0 > 0) {
                if (this.a == 0) {
                    if (p0 >= 0) {
                        int v0 = this.l.b();
                        if (p0 < v0) {
                        } else {
                        }
                        return 0;
                    }
                }
            }
        }
    }

    private void v(int p0, int p1) {
        this.j.layout(0, 0, (p0 + -20), p1);
    }

    void B(android.view.View p0, int p1) {
        if ((p0 instanceof TextView) == 0) {
            return;
        }
        if (p1 == this.d) {
            ((TextView) p0).setTextColor(this.c);
        } else {
            ((TextView) p0).setTextColor(this.b);
        }
    }

    public void C(int p0, int p1) {
        int v0 = this.getItemHeight();
        this.g.l(((p0 * v0) - this.i), p1);
    }

    public void D(int p0, boolean p1) {
        if (this.l != 0) {
            int v0 = this.l.b();
            if (v0 == 0) {
            } else {
                int v0 = this.l.b();
                if (p0 >= 0) {
                    if (p0 >= v0) {
                        if (this.a != 0) {
                            if (p0 < 0) {
                                // loop back -> :goto_19
                            }
                            if (((p0 + v0) % v0) != this.d) {
                                if (p1 != 0) {
                                if (this.a != 0) {
                                int v1 = Math.min(((p0 + v0) % v0), this.d);
                                int p0 = Math.max(((p0 + v0) % v0), this.d);
                                int p0 = Math.abs((((p0 + v0) % v0) - this.d));
                                if (((v0 + v1) - p0) >= p0) { /* -> :cond_43 */ }
                                if ((((p0 + v0) % v0) - this.d) >= 0) { /* -> :cond_41 */ }
                                }
                                this.C((-((v0 + v1) - p0)), 0);
                                } else {
                                this.i = 0;
                                this.d = (-((v0 + v1) - p0));
                                this.w(this.d, (-((v0 + v1) - p0)));
                                this.invalidate();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void g(m5.b p0) {
        this.r.add(p0);
    }

    public int getCurrentItem() {
        return this.d;
    }

    public g5.d getViewAdapter() {
        return this.l;
    }

    public int getVisibleItems() {
        return this.e;
    }

    protected void onDraw(android.graphics.Canvas p0) {
        this.onDraw(p0);
        if (this.l != 0) {
            int v0 = this.l.b();
            if (v0 > 0) {
                this.E();
                this.n(p0);
                this.m(p0);
            }
        }
    }

    protected void onLayout(boolean p0, int p1, int p2, int p3, int p4) {
        this.v((p3 - p1), (p4 - p2));
    }

    protected void onMeasure(int p0, int p1) {
        int v0 = View$MeasureSpec.getMode(p0);
        int v1 = View$MeasureSpec.getMode(p1);
        int p0 = View$MeasureSpec.getSize(p0);
        int p1 = View$MeasureSpec.getSize(p1);
        this.i();
        int p0 = this.j(p0, v0);
        if (v1 == 1073741824) {
        } else {
            int v0 = this.o(this.j);
            if (v1 == -2147483648) {
                int p1 = Math.min(v0, p1);
            } else {
            }
        }
        this.setMeasuredDimension(p0, v0);
    }

    public boolean onTouchEvent(android.view.MotionEvent p0) {
        boolean v0 = this.isEnabled();
        if (v0 != 0) {
            d v0 = this.getViewAdapter();
            if (v0 == 0) {
            } else {
                int v0 = p0.getAction();
                if (v0 != 1) {
                    if (v0 != 2) {
                    } else {
                        ViewParent v0 = this.getParent();
                        if (v0 != 0) {
                            ViewParent v0 = this.getParent();
                            v0.requestDisallowInterceptTouchEvent(1);
                            if (this.h == 0) {
                                float v0 = p0.getY();
                                int v1 = this.getHeight();
                                if ((((int) v0) - (v1 / 2)) > 0) {
                                int v1 = this.getItemHeight();
                                } else {
                                int v1 = this.getItemHeight();
                                }
                                int v1 = this.getItemHeight();
                                if (((((((int) v0) - (v1 / 2)) + (v1 / 2)) - (v1 / 2)) / v1) != 0) {
                                boolean v1 = this.u((this.d + ((((((int) v0) - (v1 / 2)) + (v1 / 2)) - (v1 / 2)) / v1)));
                                if (v1 != 0) {
                                this.x((this.d + ((((((int) v0) - (v1 / 2)) + (v1 / 2)) - (v1 / 2)) / v1)));
                                }
                                }
                            }
                        }
                    }
                    boolean p0 = this.g.k(p0);
                    return p0;
                    return (this.d + ((((((int) v0) - (v1 / 2)) + (v1 / 2)) - (v1 / 2)) / v1));
                }
            }
        }
    }

    public void s(boolean p0) {
        if (p0 != 0) {
            this.m.b();
            if (this.j != 0) {
                this.j.removeAllViews();
            }
            this.i = 0;
        } else {
            if (this.j != 0) {
                a v2 = new a();
                this.m.f(this.j, this.k, v2, this.d);
            }
        }
        this.invalidate();
    }

    public void setConfig(h5.b p0) {
        this.n.setColor(p0.b);
        this.p.setColor(p0.b);
        this.p.setAlpha(25);
        this.b = p0.g;
        this.c = p0.h;
    }

    public void setCurrentItem(int p0) {
        this.D(p0, 0);
    }

    public void setCyclic(boolean p0) {
        this.a = p0;
        this.s(0);
    }

    public void setInterpolator(android.view.animation.Interpolator p0) {
        this.g.m(p0);
    }

    public void setViewAdapter(g5.d p0) {
        if (this.l != 0) {
            this.l.unregisterDataSetObserver(this.v);
        }
        this.l = p0;
        if (p0 != 0) {
            p0.registerDataSetObserver(this.v);
        }
        b p0 = p0.getConfig();
        this.setConfig(p0);
        this.s(1);
    }

    public void setVisibleItems(int p0) {
        this.e = p0;
    }

    public boolean t() {
        return this.a;
    }

    protected void w(int p0, int p1) {
        Iterator v0 = this.r.iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            ((b) v1).a(this, p0, p1);
            // loop back -> :goto_6
        }
        if (p0 >= 0) {
            if (p1 >= 0) {
                if (this.j == 0) {
                } else {
                    View v0 = this.j.getChildAt((p0 - this.k));
                    View v1 = this.j.getChildAt((p1 - this.k));
                    this.B(v0, p0);
                    this.B(v1, p1);
                }
            }
        }
    }

    protected void x(int p0) {
        Iterator p0 = this.u.iterator();
        boolean v0 = p0.hasNext();
        if (v0 == 0) {
            return;
        }
        Object p0 = p0.next();
        o.a(p0);
        throw 0;
    }

    protected void y() {
        Iterator v0 = this.s.iterator();
        boolean v1 = v0.hasNext();
        if (v1 == 0) {
            return;
        }
        Object v0 = v0.next();
        o.a(v0);
        throw 0;
    }

    protected void z() {
        Iterator v0 = this.s.iterator();
        boolean v1 = v0.hasNext();
        if (v1 == 0) {
            return;
        }
        Object v0 = v0.next();
        o.a(v0);
        throw 0;
    }

    // === Inner / Anonymous Class: WheelView$a ===
    // Source file: SourceFile
    class WheelView$a implements com.jzxiang.pickerview.wheel.a$c {
        final com.jzxiang.pickerview.wheel.WheelView a;

        WheelView$a(com.jzxiang.pickerview.wheel.WheelView p0) {
            this.a = p0;
            super();
        }

        public void a() {
            boolean v0 = WheelView.a(this.a);
            if (v0 != 0) {
                this.a.y();
                WheelView.b(this.a, 0);
            }
            WheelView.e(this.a, 0);
            this.a.invalidate();
        }

        public void b() {
            int v0 = WheelView.d(this.a);
            int v0 = Math.abs(v0);
            if (v0 > 1) {
                a v0 = WheelView.f(this.a);
                int v1 = WheelView.d(this.a);
                v0.l(v1, 0);
            }
        }

        public void c() {
            WheelView.b(this.a, 1);
            this.a.z();
        }

        public void d(int p0) {
            WheelView.c(this.a, p0);
            int p0 = this.a.getHeight();
            int v0 = WheelView.d(this.a);
            if (v0 > p0) {
                WheelView.e(this.a, p0);
                a p0 = WheelView.f(this.a);
                p0.p();
            } else {
                int v0 = WheelView.d(this.a);
                if (v0 < (-p0)) {
                    WheelView.e(this.a, (-p0));
                    a p0 = WheelView.f(this.a);
                    p0.p();
                }
            }
        }

    }

    // === Inner / Anonymous Class: WheelView$b ===
    // Source file: SourceFile
    class WheelView$b extends android.database.DataSetObserver {
        final com.jzxiang.pickerview.wheel.WheelView a;

        WheelView$b(com.jzxiang.pickerview.wheel.WheelView p0) {
            this.a = p0;
            super();
        }

        public void onChanged() {
            this.a.s(0);
        }

        public void onInvalidated() {
            this.a.s(1);
        }

    }
}
