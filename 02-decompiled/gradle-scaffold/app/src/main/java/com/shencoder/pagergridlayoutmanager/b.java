package com.shencoder.pagergridlayoutmanager;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearSmoothScroller;

// Source file: SourceFile
class b extends androidx.recyclerview.widget.LinearSmoothScroller {
    private final com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager a;
    private final androidx.recyclerview.widget.RecyclerView b;

    b(androidx.recyclerview.widget.RecyclerView p0, com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager p1) {
        Context v0 = p0.getContext();
        super(v0);
        this.b = p0;
        this.a = p1;
    }

    static int a(com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager p0, android.graphics.Rect p1, android.graphics.Rect p2) {
        boolean p0 = p0.canScrollHorizontally();
        if (p0 == 0) {
            return 0;
        }
        return (p2.left - p1.left);
    }

    static int b(com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager p0, android.graphics.Rect p1, android.graphics.Rect p2, boolean p3) {
        boolean p0 = p0.canScrollHorizontally();
        if (p0 == 0) {
            return 0;
        }
        if (p3 != 0) {
        } else {
        }
        return (p2.right - p1.left.right);
    }

    static int c(com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager p0, android.graphics.Rect p1, android.graphics.Rect p2) {
        boolean p0 = p0.canScrollVertically();
        if (p0 == 0) {
            return 0;
        }
        return (p2.top - p1.top);
    }

    static int d(com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager p0, android.graphics.Rect p1, android.graphics.Rect p2, boolean p3) {
        boolean p0 = p0.canScrollVertically();
        if (p0 == 0) {
            return 0;
        }
        if (p3 != 0) {
        } else {
        }
        return (p2.bottom - p1.top.bottom);
    }

    protected float calculateSpeedPerPixel(android.util.DisplayMetrics p0) {
        float v0 = this.a.r();
        if (PagerGridLayoutManager.A != 0) {
            StringBuilder p0 = new StringBuilder();
            p0.append("calculateSpeedPerPixel-speed: ");
            p0.append((v0 / ((float) p0.densityDpi)));
        }
        return (v0 / ((float) p0.densityDpi));
    }

    protected final int calculateTimeForScrolling(int p0) {
        int v0 = this.a.q();
        int p0 = this.calculateTimeForScrolling(p0);
        int p0 = Math.min(v0, p0);
        StringBuilder v0 = new StringBuilder();
        v0.append("calculateTimeForScrolling-time: ");
        v0.append(p0);
        return p0;
    }

    protected void onTargetFound(android.view.View p0, androidx.recyclerview.widget.RecyclerView$State p1, androidx.recyclerview.widget.RecyclerView$SmoothScroller$Action p2) {
        RecyclerView$LayoutManager p1 = this.getLayoutManager();
        if ((p1 instanceof PagerGridLayoutManager) != 0) {
            int v1 = ((PagerGridLayoutManager) p1).getPosition(p0);
            PointF v2 = this.computeScrollVectorForPosition(v1);
            if (v2 == 0) {
                return;
            }
            if (Double.compare(v2.x, 0) <= 0) {
                if (Double.compare(v2.y, 0) > 0) {
                } else {
                } else {
                }
                boolean v3 = ((PagerGridLayoutManager) p1).S();
                if (v3 != 0) {
                }
                if ((1 ^ 1) != 0) {
                    Rect v3 = ((PagerGridLayoutManager) p1).z();
                } else {
                    Rect v3 = ((PagerGridLayoutManager) p1).n();
                }
                Rect v4 = new Rect();
                p1.getDecoratedBoundsWithMargins(p0, v4);
                int p0 = b.b(((PagerGridLayoutManager) p1), v3, v4, (1 ^ 1));
                int p1 = b.d(((PagerGridLayoutManager) p1), v3, v4, (1 ^ 1));
                int v5 = Math.abs(p0);
                int v6 = Math.abs(p1);
                int v5 = Math.max(v5, v6);
                int v5 = this.calculateTimeForDeceleration(v5);
                if (PagerGridLayoutManager.A != 0) {
                    StringBuilder v6 = new StringBuilder();
                    v6.append("onTargetFound-targetPosition:");
                    v6.append(v1);
                    v6.append(", dx:");
                    v6.append(p0);
                    v6.append(",dy:");
                    v6.append(p1);
                    v6.append(",time:");
                    v6.append(v5);
                    v6.append(",isLayoutToEnd:");
                    v6.append((1 ^ 1));
                    v6.append(",snapRect:");
                    v6.append(v3);
                    v6.append(",targetRect:");
                    v6.append(v4);
                }
                if (v5 > 0) {
                    p2.update(p0, p1, v5, this.mDecelerateInterpolator);
                } else {
                    this.mDecelerateInterpolator.b(v1);
                }
            }
        }
    }

}