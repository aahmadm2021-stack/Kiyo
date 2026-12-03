package com.jzxiang.pickerview.wheel;

import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.Scroller;

// Source file: SourceFile
public class a {
    private final int a;
    private final int b;
    private com.jzxiang.pickerview.wheel.a$c c;
    private android.content.Context d;
    private android.view.GestureDetector e;
    private android.widget.Scroller f;
    private int g;
    private float h;
    private boolean i;
    private android.os.Handler j;
    private android.view.GestureDetector$SimpleOnGestureListener k;

    public a(android.content.Context p0, com.jzxiang.pickerview.wheel.a$c p1) {
        super();
        this.a = 0;
        this.b = 1;
        a$a v1 = new a$a(this);
        this.j = v1;
        a$b v1 = new a$b(this);
        this.k = v1;
        GestureDetector v1 = new GestureDetector(p0, this.k);
        this.e = v1;
        v1.setIsLongpressEnabled(0);
        Scroller v0 = new Scroller(p0);
        this.f = v0;
        this.c = p1;
        this.d = p0;
    }

    static android.widget.Scroller a(com.jzxiang.pickerview.wheel.a p0) {
        return p0.f;
    }

    static int b(com.jzxiang.pickerview.wheel.a p0) {
        return p0.g;
    }

    static int c(com.jzxiang.pickerview.wheel.a p0, int p1) {
        p0.g = p1;
        return p1;
    }

    static com.jzxiang.pickerview.wheel.a$c d(com.jzxiang.pickerview.wheel.a p0) {
        return p0.c;
    }

    static android.os.Handler e(com.jzxiang.pickerview.wheel.a p0) {
        return p0.j;
    }

    static void f(com.jzxiang.pickerview.wheel.a p0) {
        p0.j();
    }

    static void g(com.jzxiang.pickerview.wheel.a p0, int p1) {
        p0.n(p1);
    }

    private void h() {
        this.j.removeMessages(0);
        this.j.removeMessages(1);
    }

    private void j() {
        this.c.b();
        this.n(1);
    }

    private void n(int p0) {
        this.h();
        this.j.sendEmptyMessage(p0);
    }

    private void o() {
        if (this.i == 0) {
            this.i = 1;
            this.c.c();
        }
    }

    void i() {
        if (this.i != 0) {
            this.c.a();
            this.i = 0;
        }
    }

    public boolean k(android.view.MotionEvent p0) {
        int v0 = p0.getAction();
        if (v0 != 0) {
            if (v0 != 2) {
            } else {
                float v0 = p0.getY();
                if (((int) (v0 - this.h)) != 0) {
                    this.o();
                    this.c.d(((int) (v0 - this.h)));
                    float v0 = p0.getY();
                    this.h = v0;
                    float v0 = p0.getY();
                    this.h = v0;
                    this.f.forceFinished(1);
                    this.h();
                }
            }
            boolean v0 = this.e.onTouchEvent(p0);
            if (v0 == 0) {
                int p0 = p0.getAction();
                if (p0 == 1) {
                    this.j();
                }
            }
            return 1;
        }
    }

    public void l(int p0, int p1) {
        this.f.forceFinished(1);
        this.g = 0;
        if (p1 != 0) {
        } else {
        }
        this.f.startScroll(0, 0, 0, p0, 400);
        this.n(0);
        this.o();
    }

    public void m(android.view.animation.Interpolator p0) {
        this.f.forceFinished(1);
        Scroller v0 = new Scroller(this.d, p0);
        this.f = v0;
    }

    public void p() {
        this.f.forceFinished(1);
    }

    // === Inner / Anonymous Class: a$a ===
    // Source file: SourceFile
    class a$a extends android.os.Handler {
        final com.jzxiang.pickerview.wheel.a a;

        a$a(com.jzxiang.pickerview.wheel.a p0) {
            this.a = p0;
            super();
        }

        public void handleMessage(android.os.Message p0) {
            Scroller v0 = a.a(this.a);
            v0.computeScrollOffset();
            Scroller v0 = a.a(this.a);
            int v0 = v0.getCurrY();
            int v1 = a.b(this.a);
            a.c(this.a, v0);
            if ((v1 - v0) != 0) {
                a$c v2 = a.d(this.a);
                v2.d((v1 - v0));
            }
            Scroller v1 = a.a(this.a);
            int v1 = v1.getFinalY();
            int v0 = Math.abs((v0 - v1));
            if (v0 < 1) {
                Scroller v0 = a.a(this.a);
                v0.getFinalY();
                Scroller v0 = a.a(this.a);
                v0.forceFinished(1);
            }
            Scroller v0 = a.a(this.a);
            boolean v0 = v0.isFinished();
            if (v0 == 0) {
                Handler v0 = a.e(this.a);
                v0.sendEmptyMessage(p0.what);
            } else {
                if (p0.what.what == 0) {
                    a.f(this.a);
                } else {
                    this.a.i();
                }
            }
        }

    }

    // === Inner / Anonymous Class: a$b ===
    // Source file: SourceFile
    class a$b extends android.view.GestureDetector$SimpleOnGestureListener {
        final com.jzxiang.pickerview.wheel.a a;

        a$b(com.jzxiang.pickerview.wheel.a p0) {
            this.a = p0;
            super();
        }

        public boolean onFling(android.view.MotionEvent p0, android.view.MotionEvent p1, float p2, float p3) {
            a.c(this.a, 0);
            Scroller v0 = a.a(this.a);
            int v2 = a.b(this.a);
            v0.fling(0, v2, 0, ((int) (-p3)), 0, 0, -2147483647, 2147483647);
            a.g(this.a, 0);
            return 1;
        }

        public boolean onScroll(android.view.MotionEvent p0, android.view.MotionEvent p1, float p2, float p3) {
            return 1;
        }

    }

    // === Inner / Anonymous Class: a$c ===
    // Source file: SourceFile
    public abstract interface a$c {
        public abstract void a();

        public abstract void b();

        public abstract void c();

        public abstract void d(int p0);

    }
}
