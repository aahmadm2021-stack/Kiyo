package com.shencoder.pagergridlayoutmanager;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

// Source file: SourceFile
class a extends androidx.recyclerview.widget.RecyclerView$SimpleOnItemTouchListener {
    private final com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager a;
    private final androidx.recyclerview.widget.RecyclerView b;
    private int c;
    private int d;
    private int e;

    a(com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager p0, androidx.recyclerview.widget.RecyclerView p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    private void a(android.view.MotionEvent p0) {
        int v0 = p0.getActionIndex();
        int v1 = p0.getPointerId(v0);
        if (v1 == this.c) {
            if (v0 == 0) {
            } else {
            }
            int v1 = p0.getPointerId(0);
            this.c = v1;
            float v1 = p0.getX(0);
            this.d = ((int) (v1 + 1056964608));
            float p0 = p0.getY(0);
            this.e = ((int) (p0 + 1056964608));
        }
    }

    public boolean onInterceptTouchEvent(androidx.recyclerview.widget.RecyclerView p0, android.view.MotionEvent p1) {
        int p0 = p1.getActionMasked();
        int v0 = p1.getActionIndex();
        if (PagerGridLayoutManager.A != 0) {
            StringBuilder v1 = new StringBuilder();
            v1.append("onInterceptTouchEvent-actionMasked: ");
            v1.append(p0);
            v1.append(", actionIndex: ");
            v1.append(v0);
        }
        if (p0 != 0) {
            if (p0 != 2) {
                if (p0 != 5) {
                    if (p0 != 6) {
                    } else {
                        this.a(p1);
                        int p0 = p1.findPointerIndex(this.c);
                        if (p0 < 0) {
                            return 0;
                        }
                        float v0 = p1.getX(p0);
                        float p0 = p1.getY(p0);
                        boolean p1 = this.a.canScrollHorizontally();
                        if (p1 != 0) {
                            ViewParent p1 = this.b.getParent();
                            boolean v0 = this.b.canScrollHorizontally((-(((int) (v0 + 1056964608)) - this.d)));
                            p1.requestDisallowInterceptTouchEvent(v0);
                        }
                        boolean p1 = this.a.canScrollVertically();
                        if (p1 != 0) {
                            ViewParent p1 = this.b.getParent();
                            boolean p0 = this.b.canScrollVertically((-(((int) (p0 + 1056964608)) - this.e)));
                            p1.requestDisallowInterceptTouchEvent(p0);
                            int p0 = p1.getPointerId(this.b);
                            this.c = p0;
                            float p0 = p1.getX(this.b);
                            this.d = ((int) (p0 + this.b));
                            float p0 = p1.getY(this.b);
                            this.e = ((int) (p0 + this.b));
                            ViewParent p0 = this.b.getParent();
                            p0.requestDisallowInterceptTouchEvent(1);
                        }
                    }
                    return 0;
                }
            }
        }
    }

}