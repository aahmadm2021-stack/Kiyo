package com.arasthel.spannedgridlayoutmanager;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.LinearSmoothScroller;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.g0;
import kotlin.collections.s;
import kotlin.jvm.internal.t;
import kotlin.ranges.h;
import kotlin.ranges.l;
import mb.l;

// Source file: SourceFile
public class SpannedGridLayoutManager extends androidx.recyclerview.widget.RecyclerView$LayoutManager {
    public static final com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$a k;
    private int a;
    protected com.arasthel.spannedgridlayoutmanager.c b;
    private int c;
    private int d;
    private final java.util.Map e;
    private Integer f;
    private boolean g;
    private com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$b h;
    private final com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$Orientation i;
    private final int j;

    static {
        SpannedGridLayoutManager$a v0 = new SpannedGridLayoutManager$a(0);
        SpannedGridLayoutManager.k = v0;
    }

    public SpannedGridLayoutManager(com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$Orientation p0, int p1) {
        t.g(p0, "orientation");
        super();
        this.i = p0;
        this.j = p1;
        LinkedHashMap p0 = new LinkedHashMap();
        this.e = p0;
        if (p1 >= 1) {
            return;
        }
        InvalidMaxSpansException p0 = new InvalidMaxSpansException(p1);
        throw p0;
    }

    private final int a() {
        int v0 = this.getChildCount();
        if (v0 == 0) {
        } else {
            int v0 = this.g();
        }
        return v0;
    }

    protected void b(androidx.recyclerview.widget.RecyclerView$Recycler p0) {
        t.g(p0, "recycler");
        int v1 = this.j();
        if (this.b == 0) {
            t.x("rectsHelper");
        }
        int v2 = this.b.d();
        if (this.b == 0) {
            t.x("rectsHelper");
        }
        int v2 = this.b.d();
        if ((this.d / v2) <= ((this.a + v1) / v2)) {
            if (this.b == 0) {
                t.x("rectsHelper");
            }
            Map v2 = this.b.f();
            Integer v4 = Integer.valueOf((this.d / v2));
            Object v2 = v2.get(v4);
            if (((Set) v2) != 0) {
                Iterator v2 = ((Set) v2).iterator();
                boolean v4 = v2.hasNext();
                if (v4 != 0) {
                    Object v4 = v2.next();
                    int v4 = ((Number) v4).intValue();
                    View v5 = this.findViewByPosition(v4);
                    if (v5 != 0) {
                        // loop back -> :goto_45
                    }
                    this.m(v4, SpannedGridLayoutManager$Direction.END, p0);
                    // loop back -> :goto_45
                }
            }
            if ((this.d / v2) != ((this.a + v1) / v2)) {
                // loop back -> :goto_2a
            }
        }
    }

    protected void c(androidx.recyclerview.widget.RecyclerView$Recycler p0) {
        t.g(p0, "recycler");
        int v1 = this.i();
        if (this.b == 0) {
            t.x("rectsHelper");
        }
        int v1 = this.b.d();
        int v3 = this.j();
        int v3 = this.i();
        if (this.b == 0) {
            t.x("rectsHelper");
        }
        int v3 = this.b.d();
        if (((((this.a + v3) - v3) / v3) + -1) >= ((this.a - v1) / v1)) {
            if (this.b == 0) {
                t.x("rectsHelper");
            }
            Set v3 = this.b.a(((((this.a + v3) - v3) / v3) + -1));
            List v3 = s.b0(v3);
            Iterator v3 = v3.iterator();
            boolean v4 = v3.hasNext();
            if (v4 != 0) {
                Object v4 = v3.next();
                int v4 = ((Number) v4).intValue();
                View v5 = this.findViewByPosition(v4);
                if (v5 != 0) {
                    // loop back -> :goto_49
                }
                this.m(v4, SpannedGridLayoutManager$Direction.START, p0);
                // loop back -> :goto_49
            }
            if (((((this.a + v3) - v3) / v3) + -1) != ((this.a - v1) / v1)) {
                // loop back -> :goto_36
            }
        }
    }

    public boolean canScrollHorizontally() {
        if (this.i == SpannedGridLayoutManager$Orientation.HORIZONTAL) {
        } else {
        }
        return 0;
    }

    public boolean canScrollVertically() {
        if (this.i == SpannedGridLayoutManager$Orientation.VERTICAL) {
        } else {
        }
        return 0;
    }

    public int computeHorizontalScrollExtent(androidx.recyclerview.widget.RecyclerView$State p0) {
        t.g(p0, "state");
        int p0 = this.getChildCount();
        return p0;
    }

    public int computeHorizontalScrollOffset(androidx.recyclerview.widget.RecyclerView$State p0) {
        t.g(p0, "state");
        int p0 = this.a();
        return p0;
    }

    public int computeHorizontalScrollRange(androidx.recyclerview.widget.RecyclerView$State p0) {
        t.g(p0, "state");
        int p0 = p0.getItemCount();
        return p0;
    }

    public int computeVerticalScrollExtent(androidx.recyclerview.widget.RecyclerView$State p0) {
        t.g(p0, "state");
        int p0 = this.getChildCount();
        return p0;
    }

    public int computeVerticalScrollOffset(androidx.recyclerview.widget.RecyclerView$State p0) {
        t.g(p0, "state");
        int p0 = this.a();
        return p0;
    }

    public int computeVerticalScrollRange(androidx.recyclerview.widget.RecyclerView$State p0) {
        t.g(p0, "state");
        int p0 = p0.getItemCount();
        return p0;
    }

    protected void d(com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$Direction p0, androidx.recyclerview.widget.RecyclerView$Recycler p1, androidx.recyclerview.widget.RecyclerView$State p2) {
        t.g(p0, "direction");
        t.g(p1, "recycler");
        t.g(p2, "state");
        if (p0 == SpannedGridLayoutManager$Direction.END) {
            this.b(p1);
        } else {
            this.c(p1);
        }
    }

    protected int e(android.view.View p0) {
        t.g(p0, "child");
        if (this.i == SpannedGridLayoutManager$Orientation.VERTICAL) {
            int p0 = this.getDecoratedBottom(p0);
        } else {
            int p0 = this.getDecoratedRight(p0);
        }
        return p0;
    }

    protected int f(android.view.View p0) {
        t.g(p0, "child");
        if (this.i == SpannedGridLayoutManager$Orientation.VERTICAL) {
            int p0 = this.getDecoratedTop(p0);
        } else {
            int p0 = this.getDecoratedLeft(p0);
        }
        return p0;
    }

    public int g() {
        int v0 = this.getChildCount();
        if (v0 == 0) {
            return 0;
        }
        View v0 = this.getChildAt(0);
        if (v0 == 0) {
            t.r();
        }
        int v0 = this.getPosition(v0);
        return v0;
    }

    public androidx.recyclerview.widget.RecyclerView$LayoutParams generateDefaultLayoutParams() {
        RecyclerView$LayoutParams v0 = new RecyclerView$LayoutParams(-1, -2);
        return v0;
    }

    public int getDecoratedBottom(android.view.View p0) {
        t.g(p0, "child");
        int v0 = this.getPosition(p0);
        int v1 = this.getTopDecorationHeight(p0);
        int p0 = this.getBottomDecorationHeight(p0);
        Integer v0 = Integer.valueOf(v0);
        Object p0 = this.e.get(v0);
        if (p0 == 0) {
            t.r();
        }
        if (this.i == SpannedGridLayoutManager$Orientation.VERTICAL) {
            int v1 = this.i();
        }
        return ((((Rect) p0).bottom + (v1 + p0)) - (this.a - v1));
    }

    public int getDecoratedLeft(android.view.View p0) {
        t.g(p0, "child");
        int v0 = this.getPosition(p0);
        int p0 = this.getLeftDecorationWidth(p0);
        Integer v0 = Integer.valueOf(v0);
        Object v0 = this.e.get(v0);
        if (v0 == 0) {
            t.r();
        }
        if (this.i == SpannedGridLayoutManager$Orientation.HORIZONTAL) {
        }
        return ((((Rect) v0).left + p0) - this.a);
    }

    public int getDecoratedMeasuredHeight(android.view.View p0) {
        t.g(p0, "child");
        int p0 = this.getPosition(p0);
        Integer p0 = Integer.valueOf(p0);
        Object p0 = this.e.get(p0);
        if (p0 == 0) {
            t.r();
        }
        int p0 = ((Rect) p0).height();
        return p0;
    }

    public int getDecoratedMeasuredWidth(android.view.View p0) {
        t.g(p0, "child");
        int p0 = this.getPosition(p0);
        Integer p0 = Integer.valueOf(p0);
        Object p0 = this.e.get(p0);
        if (p0 == 0) {
            t.r();
        }
        int p0 = ((Rect) p0).width();
        return p0;
    }

    public int getDecoratedRight(android.view.View p0) {
        t.g(p0, "child");
        int v0 = this.getPosition(p0);
        int v1 = this.getLeftDecorationWidth(p0);
        int p0 = this.getRightDecorationWidth(p0);
        Integer v0 = Integer.valueOf(v0);
        Object p0 = this.e.get(v0);
        if (p0 == 0) {
            t.r();
        }
        if (this.i == SpannedGridLayoutManager$Orientation.HORIZONTAL) {
            int v1 = this.i();
        }
        return ((((Rect) p0).right + (v1 + p0)) - (this.a - v1));
    }

    public int getDecoratedTop(android.view.View p0) {
        t.g(p0, "child");
        int v0 = this.getPosition(p0);
        int p0 = this.getTopDecorationHeight(p0);
        Integer v0 = Integer.valueOf(v0);
        Object v0 = this.e.get(v0);
        if (v0 == 0) {
            t.r();
        }
        if (this.i == SpannedGridLayoutManager$Orientation.VERTICAL) {
        }
        return ((((Rect) v0).top + p0) - this.a);
    }

    protected int h() {
        if (this.i == SpannedGridLayoutManager$Orientation.VERTICAL) {
            int v0 = this.getPaddingBottom();
        } else {
            int v0 = this.getPaddingRight();
        }
        return v0;
    }

    protected int i() {
        if (this.i == SpannedGridLayoutManager$Orientation.VERTICAL) {
            int v0 = this.getPaddingTop();
        } else {
            int v0 = this.getPaddingLeft();
        }
        return v0;
    }

    public final int j() {
        if (this.i == SpannedGridLayoutManager$Orientation.VERTICAL) {
            int v0 = this.getHeight();
        } else {
            int v0 = this.getWidth();
        }
        return v0;
    }

    public final int k() {
        return this.j;
    }

    protected void l(int p0, android.view.View p1) {
        t.g(p1, "view");
        Integer p0 = Integer.valueOf(p0);
        Object p0 = this.e.get(p0);
        if (((Rect) p0) != 0) {
            int v1 = this.i();
            if (this.i == SpannedGridLayoutManager$Orientation.VERTICAL) {
                int v3 = this.getPaddingLeft();
                int v3 = this.getPaddingLeft();
                this.layoutDecorated(p1, (((Rect) p0).left + v3), ((((Rect) p0).top - this.a) + v1), (((Rect) p0).right + v3), ((((Rect) p0).bottom - this.a) + v1));
            } else {
                int v3 = this.getPaddingTop();
                int v0 = this.getPaddingTop();
                this.layoutDecorated(p1, (((((Rect) p0).bottom - this.a).left - this.a) + v1), ((((Rect) p0).bottom - this.a).top + v3), (((((Rect) p0).bottom - this.a).right - this.a) + v1), ((((Rect) p0).bottom - this.a).bottom + v0));
            }
        }
        this.u(p1);
    }

    protected android.view.View m(int p0, com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$Direction p1, androidx.recyclerview.widget.RecyclerView$Recycler p2) {
        t.g(p1, "direction");
        t.g(p2, "recycler");
        View p0 = this.n(p0, p1, p2);
        if (p1 == SpannedGridLayoutManager$Direction.END) {
            this.addView(p0);
        } else {
            this.addView(p0, 0);
        }
        return p0;
    }

    protected android.view.View n(int p0, com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$Direction p1, androidx.recyclerview.widget.RecyclerView$Recycler p2) {
        t.g(p1, "direction");
        t.g(p2, "recycler");
        View p1 = p2.getViewForPosition(p0);
        t.b(p1, "recycler.getViewForPosition(position)");
        this.o(p0, p1);
        this.l(p0, p1);
        return p1;
    }

    protected void o(int p0, android.view.View p1) {
        t.g(p1, "view");
        if (this.b == 0) {
            t.x("rectsHelper");
        }
        int v1 = this.b.d();
        int v2 = this.b.d();
        if (this.h != 0) {
            d v3 = this.h.b(p0);
            if (v3 != 0) {
            } else {
                d v3 = new d(1, 1);
            }
            if (this.i == SpannedGridLayoutManager$Orientation.HORIZONTAL) {
                int v5 = v3.a();
            } else {
                int v5 = v3.b();
            }
            if (v5 <= this.j) {
                if (v5 >= 1) {
                    Rect v0 = this.b.b(p0, v3);
                    Rect v2 = new Rect();
                    this.calculateItemDecorationsForChild(p1, v2);
                    ViewGroup$LayoutParams v2 = p1.getLayoutParams();
                    v2.width = ((((v0.right * v1) - (v0.left * v1)) - v2.left) - v2.right);
                    v2.height = ((((v0.bottom * v2) - (v0.top * v2)) - v2.top) - v2.bottom);
                    this.measureChildWithMargins(p1, ((((v0.right * v1) - (v0.left * v1)) - v2.left) - v2.right), ((((v0.bottom * v2) - (v0.top * v2)) - v2.top) - v2.bottom));
                    Integer p0 = Integer.valueOf(p0);
                    Rect v2 = new Rect((v0.left * v1), (v0.top * v2), (v0.right * v1), (v0.bottom * v2));
                    this.e.put(p0, v2);
                    return;
                }
            }
            InvalidSpanSizeException p0 = new InvalidSpanSizeException(((((v0.right * v1) - (v0.left * v1)) - v2.left) - v2.right), this.j);
            throw p0;
        }
    }

    public void onLayoutChildren(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1) {
        t.g(p0, "recycler");
        t.g(p1, "state");
        c v0 = new c(this, this.i);
        this.b = v0;
        int v0 = this.i();
        this.c = v0;
        if (this.a != 0) {
            if (this.b == 0) {
                t.x("rectsHelper");
            }
            int v0 = this.b.d();
            if (this.b == 0) {
                t.x("rectsHelper");
            }
            int v0 = this.b.d();
        } else {
            int v1 = this.h();
        }
        this.d = v1;
        this.e.clear();
        this.detachAndScrapAttachedViews(p0);
        System.currentTimeMillis();
        int v0 = p1.getItemCount();
        if (0 < v0) {
            if (this.h != 0) {
                d v5 = this.h.b(0);
                if (v5 != 0) {
                } else {
                    d v5 = new d(1, 1);
                }
                if (this.b == 0) {
                    t.x("rectsHelper");
                }
                Rect v4 = this.b.b(0, v5);
                if (this.b == 0) {
                    t.x("rectsHelper");
                }
                this.b.h(0, v4);
                // loop back -> :goto_50
                int v3 = this.getItemCount();
                if (v3 != 0) {
                    if (this.f != 0) {
                        int v3 = this.f.intValue();
                        if (v3 >= this.j) {
                            if (this.b == 0) {
                                t.x("rectsHelper");
                            }
                            Map v3 = this.b.f();
                            LinkedHashMap v5 = new LinkedHashMap();
                            Set v3 = v3.entrySet();
                            Iterator v3 = v3.iterator();
                            boolean v6 = v3.hasNext();
                            if (v6 != 0) {
                                Object v6 = v3.next();
                                Object v7 = ((Map$Entry) v6).getValue();
                                boolean v7 = ((Set) v7).contains(this.f);
                                if (v7 == 0) { /* -> :cond_a5 */ }
                                Object v7 = ((Map$Entry) v6).getKey();
                                Object v6 = ((Map$Entry) v6).getValue();
                                v5.put(v7, v6);
                                // loop back -> :goto_a5
                            }
                            Set v0 = v5.keySet();
                            Object v0 = s.M(v0);
                            if (((Integer) v0) != 0) {
                                int v3 = this.i();
                                int v0 = ((Integer) v0).intValue();
                                if (this.b == 0) {
                                t.x("rectsHelper");
                                }
                                int v2 = this.b.d();
                                this.a = (v3 + (v0 * v2));
                            }
                            this.f = 0;
                        }
                    }
                }
                this.d(SpannedGridLayoutManager$Direction.END, p0, p1);
                this.r(SpannedGridLayoutManager$Direction.END, p0);
                int v2 = this.j();
                int v2 = this.h();
                int v2 = this.getChildCount();
                h v2 = l.m(0, v2);
                int v5 = s.t(v2, 10);
                ArrayList v3 = new ArrayList(v5);
                Iterator v2 = v2.iterator();
                boolean v5 = v2.hasNext();
                if (v5 != 0) {
                    int v5 = ((g0) v2).a();
                    View v5 = this.getChildAt(v5);
                    if (v5 == 0) {
                        t.r();
                    }
                    int v5 = this.getPosition(v5);
                    Integer v5 = Integer.valueOf(v5);
                    v3.add(v5);
                    // loop back -> :goto_11d
                }
                int v2 = this.getItemCount();
                Integer v2 = Integer.valueOf((v2 - v4));
                boolean v2 = v3.contains(v2);
                int v3 = this.getItemCount();
                if (v3 != 0) {
                    int v3 = this.g();
                    if (v3 == 0) {
                        if (v2 != 0) {
                        }
                    }
                    if (v4 == 0) {
                        if ((((this.a + v2) - this.d) - v2) > 0) {
                            this.s((((this.a + v2) - this.d) - v2), p1);
                            if ((((this.a + v2) - this.d) - v2) > 0) {
                                this.c(p0);
                            } else {
                                this.b(p0);
                            }
                        }
                    }
                }
            }
        }
    }

    public void onRestoreInstanceState(android.os.Parcelable p0) {
        t.g(p0, "state");
        SpannedGridLayoutManager.k.a("Restoring state");
        if ((p0 instanceof SpannedGridLayoutManager$SavedState) == 0) {
        }
        if (((SpannedGridLayoutManager$SavedState) 0) != 0) {
            int p0 = ((SpannedGridLayoutManager$SavedState) 0).getFirstVisibleItem();
            this.scrollToPosition(p0);
        }
    }

    public android.os.Parcelable onSaveInstanceState() {
        if (this.g != 0) {
            int v0 = this.getChildCount();
            if (v0 > 0) {
                StringBuilder v1 = new StringBuilder();
                v1.append("Saving first visible position: ");
                int v2 = this.g();
                v1.append(v2);
                String v1 = v1.toString();
                SpannedGridLayoutManager.k.a(v1);
                int v1 = this.g();
                SpannedGridLayoutManager$SavedState v0 = new SpannedGridLayoutManager$SavedState(v1);
            } else {
            }
            return 0;
        }
    }

    protected void p(com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$Direction p0, androidx.recyclerview.widget.RecyclerView$Recycler p1) {
        t.g(p0, "direction");
        t.g(p1, "recycler");
        int v0 = this.getChildCount();
        int v1 = this.j();
        int v2 = this.h();
        ArrayList v2 = new ArrayList();
        if ((v0 + -1) >= 0) {
            View v3 = this.getChildAt((v0 + -1));
            if (v3 == 0) {
                t.r();
            }
            t.b(v3, "getChildAt(i)!!");
            int v4 = this.f(v3);
            if (v4 <= (v1 + v2)) { /* -> :cond_1c */ }
            v2.add(v3);
            // loop back -> :goto_1c
        }
        Iterator v0 = v2.iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            this.removeAndRecycleView(((View) v1), p1);
            this.v(((View) v1), p0);
            // loop back -> :goto_3c
        }
    }

    protected void q(com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$Direction p0, androidx.recyclerview.widget.RecyclerView$Recycler p1) {
        t.g(p0, "direction");
        t.g(p1, "recycler");
        int v0 = this.getChildCount();
        int v1 = this.i();
        ArrayList v2 = new ArrayList();
        if (0 < v0) {
            View v4 = this.getChildAt(0);
            if (v4 == 0) {
                t.r();
            }
            t.b(v4, "getChildAt(i)!!");
            int v5 = this.e(v4);
            if (v5 < v1) {
                v2.add(v4);
            }
            // loop back -> :goto_18
        }
        Iterator v0 = v2.iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            this.removeAndRecycleView(((View) v1), p1);
            this.v(((View) v1), p0);
            // loop back -> :goto_38
        }
    }

    protected void r(com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$Direction p0, androidx.recyclerview.widget.RecyclerView$Recycler p1) {
        t.g(p0, "direction");
        t.g(p1, "recycler");
        if (p0 == SpannedGridLayoutManager$Direction.END) {
            this.q(p0, p1);
        } else {
            this.p(p0, p1);
        }
    }

    protected int s(int p0, androidx.recyclerview.widget.RecyclerView$State p1) {
        t.g(p1, "state");
        int v0 = this.h();
        if (this.b == 0) {
            t.x("rectsHelper");
        }
        int v2 = this.b.d();
        this.a = (this.a - p0);
        if ((this.a - p0) < 0) {
            this.a = 0;
        }
        int v2 = this.j();
        if ((this.a + v2) > ((this.d + v2) + v0)) {
            int v0 = this.g();
            int v2 = this.getChildCount();
            int p1 = p1.getItemCount();
            if (((v0 + v2) + this.j) >= p1) {
                int v0 = this.j();
                int p1 = this.j();
                this.a = (((this.d + v2) + v0) - p1);
            }
        }
        if (this.i == SpannedGridLayoutManager$Orientation.VERTICAL) {
            this.offsetChildrenVertical(((p0 + (this.a - p0)) - ((((this.d + v2) + v0) - this.a) - v0)));
        } else {
            this.offsetChildrenHorizontal(((p0 + (this.a - p0)) - ((((this.d + v2) + v0) - this.a) - v0)));
        }
        return ((p0 + (this.a - p0)) - ((((this.d + v2) + v0) - this.a) - v0));
    }

    protected int scrollBy(int p0, androidx.recyclerview.widget.RecyclerView$Recycler p1, androidx.recyclerview.widget.RecyclerView$State p2) {
        t.g(p1, "recycler");
        t.g(p2, "state");
        if (p0 == 0) {
            return 0;
        }
        int v1 = this.g();
        if (v1 >= 0) {
            if (this.a > 0) {
                if (p0 < 0) {
                } else {
                }
                int v3 = this.g();
                int v4 = this.getChildCount();
                int v4 = p2.getItemCount();
                if ((v3 + v4) <= v4) {
                    int v4 = this.j();
                    if (this.b == 0) {
                        t.x("rectsHelper");
                    }
                    int v5 = this.b.d();
                    int v5 = this.h();
                    if ((this.a + v4) < ((this.d + v5) + v5)) {
                    } else {
                    }
                    if (0 == 0) {
                        if (0 == 0) {
                            return 0;
                        }
                    }
                    int v0 = this.s((-p0), p2);
                    if (p0 > 0) {
                    } else {
                    }
                    this.r(SpannedGridLayoutManager$Direction.START, p1);
                    this.d(SpannedGridLayoutManager$Direction.START, p1, p2);
                    return (-v0);
                }
            }
        }
    }

    public int scrollHorizontallyBy(int p0, androidx.recyclerview.widget.RecyclerView$Recycler p1, androidx.recyclerview.widget.RecyclerView$State p2) {
        t.g(p1, "recycler");
        t.g(p2, "state");
        int p0 = this.scrollBy(p0, p1, p2);
        return p0;
    }

    public void scrollToPosition(int p0) {
        Integer p0 = Integer.valueOf(p0);
        this.f = p0;
        this.requestLayout();
    }

    public int scrollVerticallyBy(int p0, androidx.recyclerview.widget.RecyclerView$Recycler p1, androidx.recyclerview.widget.RecyclerView$State p2) {
        t.g(p1, "recycler");
        t.g(p2, "state");
        int p0 = this.scrollBy(p0, p1, p2);
        return p0;
    }

    public void smoothScrollToPosition(androidx.recyclerview.widget.RecyclerView p0, androidx.recyclerview.widget.RecyclerView$State p1, int p2) {
        t.g(p0, "recyclerView");
        t.g(p1, "state");
        Context v0 = p0.getContext();
        SpannedGridLayoutManager$c p1 = new SpannedGridLayoutManager$c(this, p0, v0);
        p1.setTargetPosition(p2);
        this.startSmoothScroll(p1);
    }

    public final void t(com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$b p0) {
        this.h = p0;
        this.requestLayout();
    }

    protected void u(android.view.View p0) {
        t.g(p0, "view");
        int p0 = this.f(p0);
        int v0 = this.i();
        if (((p0 + this.a) + v0) < this.c) {
            this.c = ((p0 + this.a) + v0);
        }
        if (this.b == 0) {
            t.x("rectsHelper");
        }
        int v0 = this.b.d();
        if ((((p0 + this.a) + v0) + v0) > this.d) {
            this.d = (((p0 + this.a) + v0) + v0);
        }
    }

    protected void v(android.view.View p0, com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$Direction p1) {
        t.g(p0, "view");
        t.g(p1, "direction");
        int v0 = this.f(p0);
        int p0 = this.e(p0);
        if (p1 == SpannedGridLayoutManager$Direction.END) {
            int p1 = this.i();
            this.c = (p1 + (p0 + this.a));
        } else {
            if ((p1 + (p0 + this.a)) == SpannedGridLayoutManager$Direction.START) {
                int p0 = this.i();
                this.d = (p0 + (v0 + this.a));
            }
        }
    }

    // === Inner / Anonymous Class: SpannedGridLayoutManager$a ===
    // Source file: SourceFile
    public final class SpannedGridLayoutManager$a {
        private SpannedGridLayoutManager$a() {
            super();
        }

        public SpannedGridLayoutManager$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(String p0) {
            t.g(p0, "message");
        }

    }

    // === Inner / Anonymous Class: SpannedGridLayoutManager$b ===
    // Source file: SourceFile
    public class SpannedGridLayoutManager$b {
        private android.util.SparseArray a;
        private boolean b;
        private mb.l c;

        public SpannedGridLayoutManager$b(mb.l p0) {
            super();
            this.c = p0;
            SparseArray p0 = new SparseArray();
            this.a = p0;
        }

        private final com.arasthel.spannedgridlayoutmanager.d c(int p0) {
            if (this.c != 0) {
                Integer p0 = Integer.valueOf(p0);
                Object p0 = this.c.invoke(p0);
                if (((d) p0) != 0) {
                } else {
                    d p0 = this.a();
                }
                return p0;
            }
        }

        protected com.arasthel.spannedgridlayoutmanager.d a() {
            d v0 = new d(1, 1);
            return v0;
        }

        public final com.arasthel.spannedgridlayoutmanager.d b(int p0) {
            if (this.b != 0) {
                Object v0 = this.a.get(p0);
                if (((d) v0) != 0) {
                    return ((d) v0);
                }
                d v0 = this.c(p0);
                this.a.put(p0, v0);
                return v0;
            }
            d p0 = this.c(p0);
            return p0;
        }

    }

    // === Inner / Anonymous Class: SpannedGridLayoutManager$c ===
    // Source file: SourceFile
    public final class SpannedGridLayoutManager$c extends androidx.recyclerview.widget.LinearSmoothScroller {
        final com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager a;
        final androidx.recyclerview.widget.RecyclerView b;

        SpannedGridLayoutManager$c(com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager p0, androidx.recyclerview.widget.RecyclerView p1, android.content.Context p2) {
            this.a = p0;
            this.b = p1;
            super(p2);
        }

        public android.graphics.PointF computeScrollVectorForPosition(int p0) {
            int v0 = this.getChildCount();
            if (v0 == 0) {
                return 0;
            }
            int v0 = this.a.g();
            if (0 < v0) {
            } else {
            }
            PointF v0 = new PointF(0, ((float) 1));
            return v0;
        }

        protected int getVerticalSnapPreference() {
            return -1;
        }

    }

    // === Inner / Anonymous Class: SpannedGridLayoutManager$Direction ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$Direction;>;
    public final enum SpannedGridLayoutManager$Direction {
        private static final com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$Direction[] $VALUES;
        public static final com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$Direction END;
        public static final com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$Direction START;

        static {
            SpannedGridLayoutManager$Direction v1 = new SpannedGridLayoutManager$Direction("START", 0);
            SpannedGridLayoutManager$Direction.START = v1;
            new SpannedGridLayoutManager$Direction[][2][0] = v1;
            SpannedGridLayoutManager$Direction v1 = new SpannedGridLayoutManager$Direction("END", 1);
            SpannedGridLayoutManager$Direction.END = v1;
            new SpannedGridLayoutManager$Direction[][2][1] = v1;
            SpannedGridLayoutManager$Direction.$VALUES = new SpannedGridLayoutManager$Direction[][2];
        }

        // Signature: ()V
        protected SpannedGridLayoutManager$Direction(String p0, int p1) {
            super(p0, p1);
        }

        public static com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$Direction valueOf(String p0) {
            Enum p0 = Enum.valueOf(SpannedGridLayoutManager$Direction.class, p0);
            return ((SpannedGridLayoutManager$Direction) p0);
        }

        public static com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$Direction[] values() {
            Object v0 = SpannedGridLayoutManager$Direction.$VALUES.clone();
            return ((SpannedGridLayoutManager$Direction[]) v0);
        }

    }

    // === Inner / Anonymous Class: SpannedGridLayoutManager$Orientation ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$Orientation;>;
    public final enum SpannedGridLayoutManager$Orientation {
        private static final com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$Orientation[] $VALUES;
        public static final com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$Orientation HORIZONTAL;
        public static final com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$Orientation VERTICAL;

        static {
            SpannedGridLayoutManager$Orientation v1 = new SpannedGridLayoutManager$Orientation("VERTICAL", 0);
            SpannedGridLayoutManager$Orientation.VERTICAL = v1;
            new SpannedGridLayoutManager$Orientation[][2][0] = v1;
            SpannedGridLayoutManager$Orientation v1 = new SpannedGridLayoutManager$Orientation("HORIZONTAL", 1);
            SpannedGridLayoutManager$Orientation.HORIZONTAL = v1;
            new SpannedGridLayoutManager$Orientation[][2][1] = v1;
            SpannedGridLayoutManager$Orientation.$VALUES = new SpannedGridLayoutManager$Orientation[][2];
        }

        // Signature: ()V
        protected SpannedGridLayoutManager$Orientation(String p0, int p1) {
            super(p0, p1);
        }

        public static com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$Orientation valueOf(String p0) {
            Enum p0 = Enum.valueOf(SpannedGridLayoutManager$Orientation.class, p0);
            return ((SpannedGridLayoutManager$Orientation) p0);
        }

        public static com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$Orientation[] values() {
            Object v0 = SpannedGridLayoutManager$Orientation.$VALUES.clone();
            return ((SpannedGridLayoutManager$Orientation[]) v0);
        }

    }

    // === Inner / Anonymous Class: SpannedGridLayoutManager$SavedState ===
    // Source file: SourceFile
    public final class SpannedGridLayoutManager$SavedState implements android.os.Parcelable {
        public static final android.os.Parcelable$Creator CREATOR;
        public static final com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$SavedState$b Companion;
        private final int firstVisibleItem;

        static {
            SpannedGridLayoutManager$SavedState$b v0 = new SpannedGridLayoutManager$SavedState$b(0);
            SpannedGridLayoutManager$SavedState.Companion = v0;
            SpannedGridLayoutManager$SavedState$a v0 = new SpannedGridLayoutManager$SavedState$a();
            SpannedGridLayoutManager$SavedState.CREATOR = v0;
        }

        public SpannedGridLayoutManager$SavedState(int p0) {
            super();
            this.firstVisibleItem = p0;
        }

        public int describeContents() {
            return 0;
        }

        public final int getFirstVisibleItem() {
            return this.firstVisibleItem;
        }

        public void writeToParcel(android.os.Parcel p0, int p1) {
            t.g(p0, "dest");
            p0.writeInt(this.firstVisibleItem);
        }

    }

    // === Inner / Anonymous Class: SpannedGridLayoutManager$SavedState$a ===
    // Source file: SourceFile
    public final class SpannedGridLayoutManager$SavedState$a implements android.os.Parcelable$Creator {
        SpannedGridLayoutManager$SavedState$a() {
            super();
        }

        public com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$SavedState a(android.os.Parcel p0) {
            t.g(p0, "source");
            int p0 = p0.readInt();
            SpannedGridLayoutManager$SavedState v0 = new SpannedGridLayoutManager$SavedState(p0);
            return v0;
        }

        public com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$SavedState[] b(int p0) {
            return new SpannedGridLayoutManager$SavedState[][p0];
        }

        public Object createFromParcel(android.os.Parcel p0) {
            SpannedGridLayoutManager$SavedState p0 = this.a(p0);
            return p0;
        }

        public Object[] newArray(int p0) {
            SpannedGridLayoutManager$SavedState[] p0 = this.b(p0);
            return p0;
        }

    }

    // === Inner / Anonymous Class: SpannedGridLayoutManager$SavedState$b ===
    // Source file: SourceFile
    public final class SpannedGridLayoutManager$SavedState$b {
        private SpannedGridLayoutManager$SavedState$b() {
            super();
        }

        public SpannedGridLayoutManager$SavedState$b(kotlin.jvm.internal.o p0) {
            super();
        }

    }
}
