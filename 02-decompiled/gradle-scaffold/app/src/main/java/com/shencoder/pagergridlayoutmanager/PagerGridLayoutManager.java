package com.shencoder.pagergridlayoutmanager;

import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

// Source file: SourceFile
public class PagerGridLayoutManager extends androidx.recyclerview.widget.RecyclerView$LayoutManager implements androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider {
    static boolean A;
    private com.shencoder.pagergridlayoutmanager.c a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    protected final com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager$d l;
    protected final com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager$b m;
    private final android.graphics.Rect n;
    private final android.graphics.Rect o;
    private androidx.recyclerview.widget.RecyclerView p;
    private boolean q;
    protected boolean r;
    private com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager$e s;
    private int t;
    private int u;
    private boolean v;
    private float w;
    private int x;
    private final androidx.recyclerview.widget.RecyclerView$OnChildAttachStateChangeListener y;
    private androidx.recyclerview.widget.RecyclerView$OnItemTouchListener z;

    static {
        return;
    }

    public PagerGridLayoutManager(int p0, int p1) {
        super(p0, p1, 0);
    }

    public PagerGridLayoutManager(int p0, int p1, int p2) {
        super(p0, p1, p2, 0);
    }

    public PagerGridLayoutManager(int p0, int p1, int p2, boolean p3) {
        super();
        this.b = 0;
        this.f = 0;
        this.g = -1;
        Rect v1 = new Rect();
        this.n = v1;
        Rect v1 = new Rect();
        this.o = v1;
        this.q = 0;
        this.r = 0;
        this.t = 0;
        this.u = 0;
        this.v = 1;
        this.w = 1120403456;
        this.x = 500;
        PagerGridLayoutManager$a v0 = new PagerGridLayoutManager$a(this);
        this.y = v0;
        PagerGridLayoutManager$d v0 = this.e();
        this.l = v0;
        PagerGridLayoutManager$b v0 = this.d();
        this.m = v0;
        this.R(p0);
        this.L(p1);
        this.setOrientation(p2);
        this.setReverseLayout(p3);
    }

    private boolean A() {
        if (this.p != 0) {
            int v0 = this.p.getScrollState();
            if (v0 == 0) {
            } else {
            } else {
            }
            return 1;
        }
    }

    private boolean B(android.view.View p0) {
        ViewParent p0 = p0.getParent();
        if ((p0 instanceof ViewGroup) != 0) {
            boolean v0 = ((ViewGroup) p0).shouldDelayChildPressedState();
            if (v0 != 0) {
                return 1;
            }
            ViewParent p0 = 1.getParent();
            // loop back -> :goto_4
        }
        return 0;
    }

    private boolean C(int p0) {
        if (this.b == 0) {
            if (((p0 % this.e) / this.d) == 0) {
            } else {
            }
            return 0;
        }
        if ((((p0 % this.e) / this.d) % this.d) == 0) {
        } else {
        }
        return 0;
    }

    private boolean D(int p0) {
        if (this.b == 0) {
            if (((p0 % this.e) / this.d) == (this.c - 1)) {
            }
            return 1;
        }
        if ((((p0 % this.e) / this.d) % this.d) == (this.d - 1)) {
        }
        return 1;
    }

    private void E(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager$d p2, com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager$b p3) {
        if (p2.d == 1) {
        } else {
        }
        View p0 = p2.d(p0);
        if (0 != 0) {
            this.addView(p0);
        } else {
            this.addView(p0, 0);
        }
        if (0 != 0) {
            int p1 = p2.a(p2.c, this.b, this.c, this.d, p1);
        } else {
            int p1 = p2.b(p2.c, this.b, this.c, this.d, p1);
        }
        p2.c = p1;
        this.measureChildWithMargins(p0, this.j, this.k);
        if (0 != 0) {
            boolean p1 = this.C(p2.c);
        } else {
            boolean p1 = this.D(p2.c);
        }
        if (p1 != 0) {
            if (this.b == 0) {
            } else {
            }
            p3.a = 0;
            if (this.b == 0) {
                if (0 != 0) {
                    if (p1 != 0) {
                        int p3 = this.a(1, p2.c);
                        int p3 = this.getPaddingTop();
                    } else {
                    }
                } else {
                    if (p3.left != 0) {
                        int p3 = this.a(this.i, p2.c);
                        int p3 = this.getHeight();
                        int v0 = this.getPaddingBottom();
                    } else {
                    }
                    if (((p3 - v0).top - this.i) != 0) {
                        if ((p3 - v0).left != 0) {
                            int p1 = this.getPaddingStart();
                            int v0 = this.a(1, p2.c);
                        } else {
                        }
                    } else {
                        if ((((p3 - v0).top.bottom + v0).left + this.h) != 0) {
                            int p1 = this.getWidth();
                            int v0 = this.getPaddingEnd();
                            int v1 = this.a(this.i, p2.c);
                        } else {
                        }
                        p2.e(((((p3 - v0).top.bottom + v0).top.top - v1).left - this.h), (((p3 - v0).top.bottom + v0).top.top - v1).top, (this.h + ((((p3 - v0).top.bottom + v0).top.top - v1).left - this.h)), (this.i + (((p3 - v0).top.bottom + v0).top.top - v1).top));
                        this.layoutDecoratedWithMargins(p0, ((((p3 - v0).top.bottom + v0).top.top - v1).left - this.h), (((p3 - v0).top.bottom + v0).top.top - v1).top, (this.h + ((((p3 - v0).top.bottom + v0).top.top - v1).left - this.h)), (this.i + (((p3 - v0).top.bottom + v0).top.top - v1).top));
                    }
                }
            }
        }
    }

    private void F(int p0) {
        if (this.b == 0) {
            this.offsetChildrenHorizontal(p0);
        } else {
            this.offsetChildrenVertical(p0);
        }
    }

    private void G(androidx.recyclerview.widget.RecyclerView$Recycler p0) {
        if (this.l.b == 0) {
            return;
        }
        boolean v0 = this.S();
        if (v0 != 0) {
            if (this.l.d == -1) {
                this.I(p0);
            } else {
                this.H(p0);
                if (this.l.d == -1) {
                    this.H(p0);
                } else {
                    this.I(p0);
                }
            }
        }
    }

    private void H(androidx.recyclerview.widget.RecyclerView$Recycler p0) {
        boolean v0 = this.getClipToPadding();
        if (v0 != 0) {
            int v0 = this.m();
        } else {
            if (this.b == 0) {
                int v0 = this.getWidth();
            } else {
                int v0 = this.getHeight();
            }
        }
        int v1 = this.getChildCount();
        if ((v1 + -1) >= 0) {
            View v2 = this.getChildAt((v1 + -1));
            if (v2 != 0) {
                int v3 = this.i(v2);
                if (v3 <= v0) {
                } else {
                    if (PagerGridLayoutManager.A != 0) {
                        StringBuilder v3 = new StringBuilder();
                        v3.append("recycleViewsFromEnd-removeAndRecycleViewAt: ");
                        v3.append((v1 + -1));
                        v3.append(", position: ");
                        int v2 = this.getPosition(v2);
                        v3.append(v2);
                    }
                    this.removeAndRecycleViewAt((v1 + -1), p0);
                }
            }
            // loop back -> :goto_1e
        }
    }

    private void I(androidx.recyclerview.widget.RecyclerView$Recycler p0) {
        boolean v0 = this.getClipToPadding();
        if (v0 != 0) {
            int v0 = this.y();
        } else {
        }
        int v1 = this.getChildCount();
        if ((v1 + -1) >= 0) {
            View v2 = this.getChildAt((v1 + -1));
            if (v2 != 0) {
                int v3 = this.h(v2);
                if (v3 >= 0) {
                } else {
                    if (PagerGridLayoutManager.A != 0) {
                        StringBuilder v3 = new StringBuilder();
                        v3.append("recycleViewsFromStart-removeAndRecycleViewAt: ");
                        v3.append((v1 + -1));
                        v3.append(", position: ");
                        int v2 = this.getPosition(v2);
                        v3.append(v2);
                    }
                    this.removeAndRecycleViewAt((v1 + -1), p0);
                }
            }
            // loop back -> :goto_12
        }
    }

    private void J(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager$d p2, com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager$b p3) {
        if (p2.d == 1) {
        } else {
        }
        View p0 = p2.d(p0);
        if (0 != 0) {
            this.addView(p0);
        } else {
            this.addView(p0, 0);
        }
        if (0 != 0) {
            int p1 = p2.a(p2.c, this.b, this.c, this.d, p1);
        } else {
            int p1 = p2.b(p2.c, this.b, this.c, this.d, p1);
        }
        p2.c = p1;
        this.measureChildWithMargins(p0, this.j, this.k);
        if (0 != 0) {
            boolean p1 = this.C(p2.c);
        } else {
            boolean p1 = this.D(p2.c);
        }
        if (p1 != 0) {
            if (this.b == 0) {
            } else {
            }
            p3.a = 0;
            if (this.b == 0) {
                if (0 != 0) {
                    if (p1 != 0) {
                        int p3 = this.a(1, p2.c);
                        int p3 = this.getPaddingTop();
                    } else {
                    }
                } else {
                    if (p3.left != 0) {
                        int p3 = this.a(this.i, p2.c);
                        int p3 = this.getHeight();
                        int v0 = this.getPaddingBottom();
                    } else {
                    }
                    if (((p3 - v0).top - this.i) != 0) {
                        if ((p3 - v0).left != 0) {
                            int p1 = this.getWidth();
                            int v0 = this.getPaddingEnd();
                            int v0 = this.a(1, p2.c);
                        } else {
                        }
                    } else {
                        if (((p3 - v0).top.bottom + v0).left != 0) {
                            int p1 = this.getPaddingStart();
                            int v1 = this.a((this.i + ((p3 - v0).top.bottom + v0).top), p2.c);
                        } else {
                        }
                        p2.e((((p3 - v0).top.bottom + v0).top.top - v1).right, (((p3 - v0).top.bottom + v0).top.top - v1).top, (this.h + (((p3 - v0).top.bottom + v0).top.top - v1).right), (this.i + (((p3 - v0).top.bottom + v0).top.top - v1).top));
                        this.layoutDecoratedWithMargins(p0, (((p3 - v0).top.bottom + v0).top.top - v1).right, (((p3 - v0).top.bottom + v0).top.top - v1).top, (this.h + (((p3 - v0).top.bottom + v0).top.top - v1).right), (this.i + (((p3 - v0).top.bottom + v0).top.top - v1).top));
                    }
                }
            }
        }
    }

    private void M(int p0) {
        if (this.g == p0) {
            return;
        }
        this.g = p0;
        if (this.s != 0) {
            this.s.b(this.g, p0);
        }
    }

    public static void N(boolean p0) {
        PagerGridLayoutManager.A = p0;
    }

    private void Q(int p0) {
        if (this.f == p0) {
            return;
        }
        this.f = p0;
        if (this.s != 0) {
            this.s.a(p0);
        }
    }

    private void U(boolean p0, int p1, boolean p2, androidx.recyclerview.widget.RecyclerView$State p3) {
        if (p0 != 0) {
            View v0 = this.getChildClosestToEnd();
            boolean v1 = this.S();
            if (v1 != 0) {
                int v1 = this.i(v0);
                int v2 = this.y();
            } else {
                int v1 = this.h(v0);
                int v2 = this.m();
                View v0 = this.getChildClosestToStart();
                boolean v1 = this.S();
                if (v1 != 0) {
                    int v1 = this.h(v0);
                    int v2 = this.m();
                } else {
                    int v1 = this.i(v0);
                    int v2 = this.y();
                }
                this.getDecoratedBoundsWithMargins(v0, this.l.f);
                if (p0 != 0) {
                    int v4 = this.getPosition(v0);
                    int p0 = this.l.a(v4, this.b, this.c, this.d, p3);
                } else {
                    int v4 = this.getPosition(v0);
                    int p0 = this.l.b(v4, this.b, this.c, this.d, p3);
                }
                this.l.c = p0;
                this.l.a = p1;
                if (p2 != 0) {
                    this.l.a = (p1 - ((-v1) + v2));
                }
                this.l.e = ((-v1) + v2);
            }
        }
    }

    private int a(boolean p0, int p1) {
        boolean v0 = this.getClipToPadding();
        if (v0 == 0) {
            if (p0 != 0) {
            } else {
            }
            if ((p1 % this.e) == (0 + -1)) {
                int v1 = this.g();
            }
        }
        return v1;
    }

    private void c() {
        this.e = (this.c * this.d);
    }

    private int computeScrollExtent(androidx.recyclerview.widget.RecyclerView$State p0) {
        int v0 = this.getChildCount();
        if (v0 != 0) {
            int p0 = p0.getItemCount();
            if (p0 == 0) {
            } else {
                int p0 = this.l();
                if (PagerGridLayoutManager.A != 0) {
                    StringBuilder v0 = new StringBuilder();
                    v0.append("computeScrollExtent: ");
                    v0.append(p0);
                }
                return p0;
            }
        }
        return 0;
    }

    private int computeScrollOffset(androidx.recyclerview.widget.RecyclerView$State p0) {
        int v0 = this.getChildCount();
        if (v0 != 0) {
            int v0 = p0.getItemCount();
            if (v0 == 0) {
            } else {
                View v0 = this.getChildAt(0);
                if (v0 == 0) {
                    return 0;
                }
                int v1 = this.getPosition(v0);
                int v2 = this.l();
                if (this.b == 0) {
                } else {
                }
                if (this.b == 0) {
                    int v3 = this.t(v1);
                } else {
                }
                boolean v1 = this.S();
                if (v1 != 0) {
                    int v1 = this.computeScrollRange(p0);
                    int p0 = this.computeScrollExtent(p0);
                    int v0 = this.h(v0);
                    int v2 = this.m();
                    int p0 = Math.round(((((float) ((v1 % this.d) / this.d)) * (((float) v2) / ((float) this.c))) + ((float) (v0 - v2))));
                } else {
                    int v1 = this.y();
                    int v0 = this.i(((float) (v0 - v2)));
                    int v1 = Math.round(((((float) ((v1 % this.d) / this.d)) * v2) + ((float) (v1 - v0))));
                }
                if (PagerGridLayoutManager.A != 0) {
                    StringBuilder p0 = new StringBuilder();
                    p0.append("computeScrollOffset: ");
                    p0.append(v1);
                }
            }
        }
        return v1;
    }

    private int computeScrollRange(androidx.recyclerview.widget.RecyclerView$State p0) {
        int v0 = this.getChildCount();
        if (v0 != 0) {
            int p0 = p0.getItemCount();
            if (p0 == 0) {
            } else {
                int p0 = Math.max(this.f, 0);
                int v0 = this.l();
                if (PagerGridLayoutManager.A != 0) {
                    StringBuilder v0 = new StringBuilder();
                    v0.append("computeScrollRange: ");
                    v0.append((p0 * v0));
                }
                return (p0 * v0);
            }
        }
        return "computeScrollRange: ";
    }

    private int f(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1) {
        if (this.l.a > 0) {
            boolean v4 = this.l.c(p1);
            if (v4 != 0) {
                if (this.r != 0) {
                    this.J(p0, p1, this.l, this.m);
                } else {
                    this.E(p0, p1, this.l, this.m);
                }
                this.l.a = (this.l.a - this.m.a);
                // loop back -> :goto_7
            }
        }
        if (this.l.d == 1) {
        } else {
        }
        boolean v3 = this.l.c(p1);
        if (v3 != 0) {
            if (0 != 0) {
                boolean v3 = this.C(this.l.c);
            } else {
                boolean v3 = this.D(v3);
            }
            if (v3 != 0) {
            } else {
                if (this.r != 0) {
                    this.J(p0, p1, this.l, this.m);
                    // loop back -> :goto_2a
                }
                this.E(p0, p1, this.l, this.m);
                // loop back -> :goto_2a
            }
        }
        this.G(p0);
        return (this.l.a - this.l.a);
    }

    private int g() {
        if (this.b == 0) {
            int v0 = this.getPaddingStart();
            int v1 = this.getPaddingEnd();
        } else {
            int v0 = this.getPaddingTop();
            int v1 = this.getPaddingBottom();
        }
        return (v0 + v1);
    }

    private android.view.View getChildClosestToEnd() {
        int v0 = this.getChildCount();
        View v0 = this.getChildAt((v0 + -1));
        return v0;
    }

    private android.view.View getChildClosestToStart() {
        View v0 = this.getChildAt(0);
        return v0;
    }

    private int h(android.view.View p0) {
        ViewGroup$LayoutParams v0 = p0.getLayoutParams();
        if (this.b == 0) {
            int p0 = this.getDecoratedRight(p0);
        } else {
            int p0 = this.getDecoratedBottom(p0);
        }
        return (p0 + ((PagerGridLayoutManager$c) v0).rightMargin.bottomMargin);
    }

    private int i(android.view.View p0) {
        ViewGroup$LayoutParams v0 = p0.getLayoutParams();
        if (this.b == 0) {
            int p0 = this.getDecoratedLeft(p0);
        } else {
            int p0 = this.getDecoratedTop(p0);
        }
        return (p0 - ((PagerGridLayoutManager$c) v0).leftMargin.topMargin);
    }

    private int l() {
        if (this.b == 0) {
            int v0 = this.w();
        } else {
            int v0 = this.v();
        }
        return v0;
    }

    private int m() {
        if (this.b == 0) {
            int v0 = this.getWidth();
            int v1 = this.getPaddingEnd();
        } else {
            int v0 = this.getHeight();
            int v1 = this.getPaddingBottom();
        }
        return (v0 - v1);
    }

    private void resolveShouldLayoutReverse() {
        if (this.b != 1) {
            boolean v0 = this.isLayoutRTL();
            if (v0 == 0) {
            } else {
                this.r = (this.q ^ 1);
            } else {
                this.r = this.q;
            }
        }
    }

    private int scrollBy(int p0, androidx.recyclerview.widget.RecyclerView$Recycler p1, androidx.recyclerview.widget.RecyclerView$State p2) {
        int v0 = this.getChildCount();
        if (v0 != 0) {
            if (p0 != 0) {
                if (this.f == 1) {
                } else {
                    this.l.b = 1;
                    boolean v0 = this.S();
                    if (v0 != 0) {
                        if (p0 > 0) {
                        } else {
                            if (p0 > 0) {
                                // loop back -> :goto_1e
                            }
                        }
                        this.l.d = 1;
                        if (1 == 1) {
                        } else {
                        }
                        int v4 = Math.abs(p0);
                        if (PagerGridLayoutManager.A != 0) {
                            StringBuilder v5 = new StringBuilder();
                            v5.append("scrollBy -> before : childCount:");
                            int v8 = this.getChildCount();
                            v5.append(v8);
                            v5.append(",recycler.scrapList.size:");
                            List v8 = p1.getScrapList();
                            int v8 = v8.size();
                            v5.append(v8);
                            v5.append(",delta:");
                            v5.append(p0);
                        }
                        this.U(0, v4, 1, p2);
                        int p2 = this.f(p1, p2);
                        if (0 != 0) {
                        }
                        if (((this.l.e + p2) + this.l.h) < 0) {
                            return 0;
                        }
                        if (v4 > ((this.l.e + p2) + this.l.h)) {
                        }
                        if (1 != 0) {
                        } else {
                        }
                        this.F((-p0));
                        this.l.g = p0;
                        this.G(p1);
                        if (PagerGridLayoutManager.A != 0) {
                            StringBuilder p2 = new StringBuilder();
                            p2.append("scrollBy -> end : childCount:");
                            int v0 = this.getChildCount();
                            p2.append(v0);
                            p2.append(",recycler.scrapList.size:");
                            List p1 = p1.getScrapList();
                            int p1 = p1.size();
                            p2.append(p1);
                            p2.append(",delta:");
                            p2.append(p0);
                            p2.append(",scrolled:");
                            p2.append(p0);
                        }
                        return p0;
                        return 1;
                    }
                }
            }
        }
    }

    private int u(int p0, boolean p1) {
        if (p1 != 0) {
        } else {
        }
        return ((((p0 * this.e) * this.e) + this.e) + -1);
    }

    private int v() {
        int v0 = this.getHeight();
        int v1 = this.getPaddingTop();
        int v1 = this.getPaddingBottom();
        return ((v0 - v1) - v1);
    }

    private int w() {
        int v0 = this.getWidth();
        int v1 = this.getPaddingStart();
        int v1 = this.getPaddingEnd();
        return ((v0 - v1) - v1);
    }

    private int y() {
        if (this.b == 0) {
            int v0 = this.getPaddingStart();
        } else {
            int v0 = this.getPaddingTop();
        }
        return v0;
    }

    public void K(int p0) {
        this.assertNotInLayoutOrScroll(0);
        int p0 = Math.max(p0, 0);
        int v0 = this.p();
        int p0 = Math.min(p0, v0);
        if (p0 == this.g) {
            return;
        }
        this.M(p0);
        this.requestLayout();
    }

    public void L(int p0) {
        this.assertNotInLayoutOrScroll(0);
        if (this.d == p0) {
            return;
        }
        int p0 = Math.max(p0, 1);
        this.d = p0;
        this.f = 0;
        this.g = -1;
        this.c();
        this.requestLayout();
    }

    public final void O(boolean p0) {
        this.v = p0;
    }

    public void P(com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager$e p0) {
        this.s = p0;
    }

    public void R(int p0) {
        this.assertNotInLayoutOrScroll(0);
        if (this.c == p0) {
            return;
        }
        int p0 = Math.max(p0, 1);
        this.c = p0;
        this.f = 0;
        this.g = -1;
        this.c();
        this.requestLayout();
    }

    boolean S() {
        if (this.r != 0) {
            if (this.b == 0) {
            } else {
            }
            return 0;
        }
    }

    public void T(int p0) {
        this.assertNotInLayoutOrScroll(0);
        int p0 = Math.max(p0, 0);
        int v1 = this.p();
        int p0 = Math.min(p0, v1);
        if (p0 == this.g) {
            return;
        }
        if (p0 > this.g) {
        }
        int v2 = Math.abs((p0 - this.g));
        if (v2 > 3) {
            if (p0 > this.g) {
            } else {
            }
            this.K((p0 + 3));
            if (this.p != 0) {
                int p0 = this.u(p0, 1);
                PagerGridLayoutManager$f v2 = new PagerGridLayoutManager$f(p0, this, this.p);
                this.p.post(v2);
                b v1 = new b(this.p, this);
                int p0 = this.u(p0, this.p);
                v1.setTargetPosition(p0);
                this.startSmoothScroll(v1);
            }
        }
    }

    final void b(int p0) {
        int p0 = this.t(p0);
        this.M(p0);
    }

    public final boolean canScrollHorizontally() {
        if (this.b == 0) {
        } else {
        }
        return 0;
    }

    public final boolean canScrollVertically() {
        if (this.b == 1) {
        } else {
        }
        return 0;
    }

    public boolean checkLayoutParams(androidx.recyclerview.widget.RecyclerView$LayoutParams p0) {
        return (p0 instanceof PagerGridLayoutManager$c);
    }

    public int computeHorizontalScrollExtent(androidx.recyclerview.widget.RecyclerView$State p0) {
        int p0 = this.computeScrollExtent(p0);
        return p0;
    }

    public int computeHorizontalScrollOffset(androidx.recyclerview.widget.RecyclerView$State p0) {
        int p0 = this.computeScrollOffset(p0);
        return p0;
    }

    public int computeHorizontalScrollRange(androidx.recyclerview.widget.RecyclerView$State p0) {
        int p0 = this.computeScrollRange(p0);
        return p0;
    }

    public android.graphics.PointF computeScrollVectorForPosition(int p0) {
        int v0 = this.getChildCount();
        if (v0 == 0) {
            return 0;
        }
        if ((v0 + -1) >= 0) {
            View v3 = this.getChildAt((v0 + -1));
            if (v3 != 0) {
                int v3 = this.getPosition(v3);
                if ((v3 % this.e) == 0) {
                } else {
                    // loop back -> :goto_a
                }
                if (-1 == -1) {
                    return 0;
                }
                if (p0 < -1) {
                } else {
                }
                boolean v1 = this.S();
                if (v1 != 0) {
                }
                if (PagerGridLayoutManager.A != 0) {
                    StringBuilder v1 = new StringBuilder();
                    v1.append("computeScrollVectorForPosition-firstSnapPosition: ");
                    v1.append(-1);
                    v1.append(", targetPosition:");
                    v1.append(p0);
                    v1.append(",mOrientation :");
                    v1.append(this.b);
                    v1.append(", direction:");
                    v1.append((-1065353216));
                }
                if (this.b == 0) {
                    PointF p0 = new PointF((-1065353216), 0);
                    return p0;
                }
                PointF p0 = new PointF(0, (-1065353216));
                return p0;
            }
        }
    }

    public int computeVerticalScrollExtent(androidx.recyclerview.widget.RecyclerView$State p0) {
        int p0 = this.computeScrollExtent(p0);
        return p0;
    }

    public int computeVerticalScrollOffset(androidx.recyclerview.widget.RecyclerView$State p0) {
        int p0 = this.computeScrollOffset(p0);
        return p0;
    }

    public int computeVerticalScrollRange(androidx.recyclerview.widget.RecyclerView$State p0) {
        int p0 = this.computeScrollRange(p0);
        return p0;
    }

    protected com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager$b d() {
        PagerGridLayoutManager$b v0 = new PagerGridLayoutManager$b();
        return v0;
    }

    protected com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager$d e() {
        PagerGridLayoutManager$d v0 = new PagerGridLayoutManager$d();
        return v0;
    }

    public android.view.View findViewByPosition(int p0) {
        int v0 = this.getChildCount();
        if (v0 == 0) {
            return 0;
        }
        View v1 = this.getChildAt(0);
        int v1 = this.getPosition(v1);
        if ((0 - v1) >= 0) {
            if ((0 - v1) < v0) {
                View v0 = this.getChildAt((0 - v1));
                int v1 = this.getPosition(v0);
                if (v1 == 0) {
                    return v0;
                }
            }
        }
        View p0 = this.findViewByPosition(0);
        return p0;
    }

    public final androidx.recyclerview.widget.RecyclerView$LayoutParams generateDefaultLayoutParams() {
        PagerGridLayoutManager$c v0 = new PagerGridLayoutManager$c(-1, -1);
        return v0;
    }

    public androidx.recyclerview.widget.RecyclerView$LayoutParams generateLayoutParams(android.content.Context p0, android.util.AttributeSet p1) {
        PagerGridLayoutManager$c v0 = new PagerGridLayoutManager$c(p0, p1);
        return v0;
    }

    public androidx.recyclerview.widget.RecyclerView$LayoutParams generateLayoutParams(android.view.ViewGroup$LayoutParams p0) {
        if ((p0 instanceof RecyclerView$LayoutParams) != 0) {
            PagerGridLayoutManager$c v0 = new PagerGridLayoutManager$c(((RecyclerView$LayoutParams) p0));
            return v0;
        }
        if ((((RecyclerView$LayoutParams) p0) instanceof ViewGroup$MarginLayoutParams) != 0) {
            PagerGridLayoutManager$c v0 = new PagerGridLayoutManager$c(((ViewGroup$MarginLayoutParams) ((RecyclerView$LayoutParams) p0)));
            return v0;
        }
        PagerGridLayoutManager$c v0 = new PagerGridLayoutManager$c(((ViewGroup$MarginLayoutParams) ((RecyclerView$LayoutParams) p0)));
        return v0;
    }

    public final int getHeight() {
        int v0 = this.getHeight();
        int v1 = this.j();
        return (v0 - v1);
    }

    public final int getWidth() {
        int v0 = this.getWidth();
        int v1 = this.k();
        return (v0 - v1);
    }

    protected boolean isLayoutRTL() {
        int v0 = this.getLayoutDirection();
        if (v0 == 1) {
        } else {
        }
        return 0;
    }

    public final int j() {
        int v0 = Math.max(this.u, 0);
        return v0;
    }

    public final int k() {
        int v0 = Math.max(this.t, 0);
        return v0;
    }

    final android.graphics.Rect n() {
        return this.o;
    }

    final com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager$d o() {
        return this.l;
    }

    public void onAttachedToWindow(androidx.recyclerview.widget.RecyclerView p0) {
        this.onAttachedToWindow(p0);
        p0.setHasFixedSize(1);
        boolean v0 = this.B(p0);
        if (v0 != 0) {
            if (this.v != 0) {
                a v0 = new a(this, p0);
                this.z = v0;
                p0.addOnItemTouchListener(v0);
            }
        }
        p0.addOnChildAttachStateChangeListener(this.y);
        c v0 = new c();
        this.a = v0;
        v0.attachToRecyclerView(p0);
        this.p = p0;
    }

    public void onDetachedFromWindow(androidx.recyclerview.widget.RecyclerView p0, androidx.recyclerview.widget.RecyclerView$Recycler p1) {
        this.onDetachedFromWindow(p0, p1);
        if (this.p != 0) {
            if (this.z != 0) {
                this.p.removeOnItemTouchListener(this.z);
            }
            this.p.removeOnChildAttachStateChangeListener(this.y);
            this.p = 0;
        }
        this.a.attachToRecyclerView(0);
        this.a = 0;
    }

    public void onLayoutChildren(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1) {
        if (PagerGridLayoutManager.A != 0) {
            StringBuilder v0 = new StringBuilder();
            v0.append("onLayoutChildren: ");
            String v1 = p1.toString();
            v0.append(v1);
        }
        int v0 = this.getItemCount();
        if (v0 == 0) {
            this.removeAndRecycleAllViews(p0);
            this.Q(0);
            this.M(-1);
            return;
        }
        boolean v3 = p1.isPreLayout();
        if (v3 != 0) {
            return;
        }
        this.resolveShouldLayoutReverse();
        if (this.r != 0) {
            int v4 = this.getWidth();
            int v5 = this.getPaddingEnd();
            int v5 = this.getPaddingTop();
            int v6 = this.getWidth();
            int v7 = this.getPaddingEnd();
            int v7 = this.getPaddingTop();
            this.n.set(((v4 - v5) - this.h), v5, (v6 - v7), (v7 + this.i));
            int v4 = this.getPaddingStart();
            int v5 = this.getHeight();
            int v6 = this.getPaddingBottom();
            int v6 = this.getPaddingStart();
            int v7 = this.getHeight();
            int v8 = this.getPaddingBottom();
            this.o.set(v4, ((v5 - v6) - this.i), (v6 + this.h), (v7 - v8));
        } else {
            int v4 = this.getPaddingStart();
            int v5 = this.getPaddingTop();
            int v6 = this.getPaddingStart();
            int v7 = this.getPaddingTop();
            this.n.set(v4, v5, (v6 + this.h), (v7 + this.i));
            int v4 = this.getWidth();
            int v5 = this.getPaddingEnd();
            int v5 = this.getHeight();
            int v6 = this.getPaddingBottom();
            int v6 = this.getWidth();
            int v7 = this.getPaddingEnd();
            int v7 = this.getHeight();
            int v8 = this.getPaddingBottom();
            this.o.set(((v4 - v5) - this.h), ((v5 - v6) - this.i), (v6 - v7), (v7 - v8));
        }
        if ((v0 % this.e) != 0) {
        }
        this.l.h = 0;
        if (((v0 / this.e) + 1) > 1) {
            if ((v0 % this.e) != 0) {
                if (this.b == 0) {
                    if (((v0 % this.e) / this.d) == 0) {
                        if (this.h > 0) {
                        }
                    } else {
                    }
                    this.l.h = 0;
                    this.l.b = 0;
                    this.l.d = 1;
                    int v0 = this.l();
                    this.l.a = v0;
                    this.l.e = -2147483648;
                    if (this.g == -1) {
                    } else {
                        int v1 = this.p();
                        int v2 = Math.min(this.g, v1);
                    }
                    boolean v0 = this.A();
                    if (v0 == 0) {
                        int v0 = this.getChildCount();
                        if (v0 != 0) {
                            View v0 = this.getChildClosestToStart();
                        } else {
                        }
                        if (this.r != 0) {
                            if (0 == 0) {
                                this.l.c = (this.e * v2);
                                int v1 = this.a(1, (this.e * v2));
                                if (this.b == 0) {
                                int v3 = this.getHeight();
                                int v5 = this.getPaddingBottom();
                                int v5 = this.getWidth();
                                int v6 = this.getPaddingEnd();
                                } else {
                                int v3 = this.getPaddingTop();
                                int v5 = this.getPaddingStart();
                                int v1 = this.getPosition(0);
                                this.l.c = v1;
                                int v5 = this.a(v6, v1);
                                this.getDecoratedBoundsWithMargins(0, this.l.f);
                                if (this.b == 0) {
                                boolean v1 = this.C(v1);
                                if (v1 == 0) { /* -> :cond_186 */ }
                                int v1 = this.getHeight();
                                int v6 = this.getPaddingBottom();
                                } else {
                                boolean v1 = this.C((this.l.f.right + v5).top);
                                if (v1 == 0) { /* -> :cond_199 */ }
                                int v3 = this.getPaddingStart();
                                }
                                if (this.b == 0) {
                                int v1 = this.i(0);
                                int v6 = this.m();
                                } else {
                                int v1 = this.i(0);
                                }
                                this.l.a = (this.l.a - v1);
                                }
                                if (0 == 0) {
                                this.l.c = (this.e * v2);
                                int v1 = this.a((this.h + v3.right), (this.e * v2));
                                if (this.b == 0) {
                                int v3 = this.getHeight();
                                int v5 = this.getPaddingBottom();
                                int v5 = this.getPaddingStart();
                                } else {
                                int v3 = this.getPaddingTop();
                                int v1 = this.getWidth();
                                int v5 = this.getPaddingEnd();
                                }
                                } else {
                                int v1 = this.getPosition(0);
                                this.l.c = v1;
                                int v5 = this.a((v1 - v5), v1);
                                this.getDecoratedBoundsWithMargins(0, this.l.f);
                                if (this.b == 0) {
                                boolean v1 = this.C(v1);
                                if (v1 == 0) { /* -> :cond_219 */ }
                                int v1 = this.getHeight();
                                int v6 = this.getPaddingBottom();
                                } else {
                                boolean v1 = this.C(this.l.f.left.top);
                                if (v1 == 0) { /* -> :cond_231 */ }
                                int v3 = this.getWidth();
                                int v5 = this.getPaddingEnd();
                                }
                                int v5 = this.i(0);
                                this.l.a = (this.l.a - v5);
                                }
                                this.l.e(((v3 - v5).left - this.h), ((v3 - v5).bottom - this.i), (v3 - v5).left, (v3 - v5).bottom);
                                if (PagerGridLayoutManager.A != 0) {
                                StringBuilder v1 = new StringBuilder();
                                v1.append("onLayoutChildren-pagerCount:");
                                v1.append(((v0 / this.e) + 1));
                                v1.append(",mLayoutState.mAvailable: ");
                                v1.append(this.l.a);
                                }
                                this.detachAndScrapAttachedViews(p0);
                                this.f(p0, p1);
                                if (PagerGridLayoutManager.A != 0) {
                                StringBuilder p1 = new StringBuilder();
                                p1.append("onLayoutChildren: childCount:");
                                int v1 = this.getChildCount();
                                p1.append(v1);
                                p1.append(",recycler.scrapList.size:");
                                List p0 = p0.getScrapList();
                                int p0 = p0.size();
                                p1.append(p0);
                                p1.append(",mLayoutState.replenishDelta:");
                                p1.append(this.l.h);
                                }
                                if (0 == 0) {
                                this.Q(((v0 / this.e) + 1));
                                this.M(v2);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void onLayoutCompleted(androidx.recyclerview.widget.RecyclerView$State p0) {
        return;
    }

    public void onMeasure(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, int p2, int p3) {
        int v0 = View$MeasureSpec.getMode(p2);
        int v1 = View$MeasureSpec.getMode(p3);
        if (v0 == 1073741824) {
            if (v1 == 1073741824) {
                int v0 = View$MeasureSpec.getSize(p2);
                int v1 = View$MeasureSpec.getSize(p3);
                int v2 = this.getPaddingStart();
                int v3 = this.getPaddingEnd();
                int v3 = this.getPaddingTop();
                int v4 = this.getPaddingBottom();
                if (this.d > 0) {
                } else {
                }
                this.h = 0;
                if (this.c > 0) {
                }
                this.i = (((v1 - v3) - v4) / this.c);
                this.t = (((v0 - v2) - v3) - (this.d * 0));
                this.u = (((v1 - v3) - v4) - (this.c * (((v1 - v3) - v4) / this.c)));
                this.j = ((((v0 - v2) - v3) - (((v0 - v2) - v3) - (this.d * 0))) - 0);
                this.k = ((((v1 - v3) - v4) - (((v1 - v3) - v4) - (this.c * (((v1 - v3) - v4) / this.c)))) - (((v1 - v3) - v4) / this.c));
                if (PagerGridLayoutManager.A != 0) {
                    StringBuilder v2 = new StringBuilder();
                    v2.append("onMeasure-originalWidthSize: ");
                    v2.append(v0);
                    v2.append(",originalHeightSize: ");
                    v2.append(v1);
                    v2.append(",diffWidth: ");
                    v2.append(this.t);
                    v2.append(",diffHeight: ");
                    v2.append(this.u);
                    v2.append(",mItemWidth: ");
                    v2.append(this.h);
                    v2.append(",mItemHeight: ");
                    v2.append(this.i);
                    v2.append(",mStartSnapRect:");
                    v2.append(this.n);
                    v2.append(",mEndSnapRect:");
                    v2.append(this.o);
                }
                this.onMeasure(p0, p1, p2, p3);
                return;
            }
        }
        IllegalStateException p0 = new IllegalStateException("RecyclerView's width and height must be exactly");
        throw p0;
    }

    public void onRestoreInstanceState(android.os.Parcelable p0) {
        if ((p0 instanceof PagerGridLayoutManager$SavedState) != 0) {
            this.b = ((PagerGridLayoutManager$SavedState) p0).mOrientation;
            this.c = ((PagerGridLayoutManager$SavedState) p0).mRows;
            this.d = ((PagerGridLayoutManager$SavedState) p0).mColumns;
            this.c();
            this.M(((PagerGridLayoutManager$SavedState) p0).mCurrentPagerIndex);
            this.q = ((PagerGridLayoutManager$SavedState) p0).mReverseLayout;
            this.requestLayout();
        }
    }

    public android.os.Parcelable onSaveInstanceState() {
        PagerGridLayoutManager$SavedState v0 = new PagerGridLayoutManager$SavedState();
        v0.mOrientation = this.b;
        v0.mRows = this.c;
        v0.mColumns = this.d;
        v0.mCurrentPagerIndex = this.g;
        v0.mReverseLayout = this.q;
        return v0;
    }

    public void onScrollStateChanged(int p0) {
        return;
    }

    public final int p() {
        int v0 = this.getItemCount();
        int v0 = this.t((v0 + -1));
        return v0;
    }

    public final int q() {
        return this.x;
    }

    public final float r() {
        return this.w;
    }

    public final int s() {
        return this.e;
    }

    public int scrollHorizontallyBy(int p0, androidx.recyclerview.widget.RecyclerView$Recycler p1, androidx.recyclerview.widget.RecyclerView$State p2) {
        if (this.b == 1) {
            return 0;
        }
        int p0 = this.scrollBy(0, p1, p2);
        return p0;
    }

    public void scrollToPosition(int p0) {
        this.assertNotInLayoutOrScroll(0);
        int p0 = this.t(p0);
        this.K(p0);
    }

    public int scrollVerticallyBy(int p0, androidx.recyclerview.widget.RecyclerView$Recycler p1, androidx.recyclerview.widget.RecyclerView$State p2) {
        if (this.b == 0) {
            return 0;
        }
        int p0 = this.scrollBy(0, p1, p2);
        return p0;
    }

    public void setOrientation(int p0) {
        this.assertNotInLayoutOrScroll(0);
        if (p0 != 0) {
            if (p0 == 1) {
            } else {
                StringBuilder v1 = new StringBuilder();
                v1.append("invalid orientation:");
                v1.append(p0);
                String p0 = v1.toString();
                IllegalArgumentException v0 = new IllegalArgumentException(p0);
                throw v0;
            }
        }
        if (p0 != this.b) {
            this.b = p0;
            this.requestLayout();
        }
    }

    public void setReverseLayout(boolean p0) {
        this.assertNotInLayoutOrScroll(0);
        if (p0 == this.q) {
            return;
        }
        this.q = p0;
        this.requestLayout();
    }

    public void smoothScrollToPosition(androidx.recyclerview.widget.RecyclerView p0, androidx.recyclerview.widget.RecyclerView$State p1, int p2) {
        this.assertNotInLayoutOrScroll(0);
        int p0 = this.t(p2);
        this.T(p0);
    }

    public final int t(int p0) {
        return (p0 / this.e);
    }

    boolean x() {
        return this.r;
    }

    final android.graphics.Rect z() {
        return this.n;
    }

    // === Inner / Anonymous Class: PagerGridLayoutManager$a ===
    // Source file: SourceFile
    class PagerGridLayoutManager$a implements androidx.recyclerview.widget.RecyclerView$OnChildAttachStateChangeListener {
        final com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager a;

        PagerGridLayoutManager$a(com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager p0) {
            this.a = p0;
            super();
        }

        public void onChildViewAttachedToWindow(android.view.View p0) {
            ViewGroup$LayoutParams p0 = p0.getLayoutParams();
            if (((PagerGridLayoutManager$c) p0).width == -1) {
                if (((PagerGridLayoutManager$c) p0).height == -1) {
                    return;
                }
            }
            IllegalStateException p0 = new IllegalStateException("Item layout  must fill the whole PagerGridLayoutManager (use match_parent)");
            throw p0;
        }

        public void onChildViewDetachedFromWindow(android.view.View p0) {
            return;
        }

    }

    // === Inner / Anonymous Class: PagerGridLayoutManager$b ===
    // Source file: SourceFile
    public class PagerGridLayoutManager$b {
        protected int a;

        protected PagerGridLayoutManager$b() {
            super();
        }

    }

    // === Inner / Anonymous Class: PagerGridLayoutManager$c ===
    // Source file: SourceFile
    public class PagerGridLayoutManager$c extends androidx.recyclerview.widget.RecyclerView$LayoutParams {
        public PagerGridLayoutManager$c(int p0, int p1) {
            super(p0, p1);
        }

        public PagerGridLayoutManager$c(android.content.Context p0, android.util.AttributeSet p1) {
            super(p0, p1);
        }

        public PagerGridLayoutManager$c(android.view.ViewGroup$LayoutParams p0) {
            super(p0);
        }

        public PagerGridLayoutManager$c(android.view.ViewGroup$MarginLayoutParams p0) {
            super(p0);
        }

        public PagerGridLayoutManager$c(androidx.recyclerview.widget.RecyclerView$LayoutParams p0) {
            super(p0);
        }

    }

    // === Inner / Anonymous Class: PagerGridLayoutManager$d ===
    // Source file: SourceFile
    public class PagerGridLayoutManager$d {
        protected int a;
        protected boolean b;
        protected int c;
        protected int d;
        protected int e;
        protected final android.graphics.Rect f;
        protected int g;
        protected int h;

        protected PagerGridLayoutManager$d() {
            super();
            Rect v0 = new Rect();
            this.f = v0;
        }

        protected int a(int p0, int p1, int p2, int p3, androidx.recyclerview.widget.RecyclerView$State p4) {
            if (p1 == 0) {
                if ((p0 % (p2 * p3)) == ((p2 * p3) - 1)) {
                } else {
                    if (((p0 % (p2 * p3)) / p3) == (p2 - 1)) {
                    } else {
                    }
                    if (0 != 0) {
                    } else {
                        int p4 = p4.getItemCount();
                        if (((p0 - (((p0 % (p2 * p3)) / p3) * p3)) + p3) >= p4) {
                            if ((p0 % p3) != (p3 + -1)) {
                                // loop back -> :goto_16
                            }
                        }
                    } else {
                    }
                    return (((p0 - (((p0 % (p2 * p3)) / p3) * p3)) + p3) + 1);
                }
            }
        }

        protected int b(int p0, int p1, int p2, int p3, androidx.recyclerview.widget.RecyclerView$State p4) {
            if (p1 == 0) {
                if ((p0 % (p2 * p3)) == 0) {
                } else {
                    if (((p0 % (p2 * p3)) / p3) == 0) {
                    } else {
                    }
                    if (0 != 0) {
                    } else {
                    }
                    return ((((p0 - 1) + ((p2 - 1) * p3)) - p3) - 1);
                }
            }
        }

        protected boolean c(androidx.recyclerview.widget.RecyclerView$State p0) {
            if (this.c >= 0) {
                int p0 = p0.getItemCount();
                if (this.c < p0) {
                } else {
                }
                return 0;
            }
        }

        protected android.view.View d(androidx.recyclerview.widget.RecyclerView$Recycler p0) {
            View p0 = p0.getViewForPosition(this.c);
            return p0;
        }

        protected void e(int p0, int p1, int p2, int p3) {
            this.f.set(p0, p1, p2, p3);
        }

    }

    // === Inner / Anonymous Class: PagerGridLayoutManager$e ===
    // Source file: SourceFile
    public abstract interface PagerGridLayoutManager$e {
        public abstract void a(int p0);

        public abstract void b(int p0, int p1);

    }

    // === Inner / Anonymous Class: PagerGridLayoutManager$f ===
    // Source file: SourceFile
    class PagerGridLayoutManager$f implements Runnable {
        private final int a;
        private final com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager b;
        private final androidx.recyclerview.widget.RecyclerView c;

        PagerGridLayoutManager$f(int p0, com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager p1, androidx.recyclerview.widget.RecyclerView p2) {
            super();
            this.a = p0;
            this.b = p1;
            this.c = p2;
        }

        public void run() {
            b v0 = new b(this.c, this.b);
            v0.setTargetPosition(this.a);
            this.b.startSmoothScroll(v0);
        }

    }

    // === Inner / Anonymous Class: PagerGridLayoutManager$SavedState ===
    // Source file: SourceFile
    public class PagerGridLayoutManager$SavedState implements android.os.Parcelable {
        public static final android.os.Parcelable$Creator CREATOR;
        protected int mColumns;
        protected int mCurrentPagerIndex;
        protected int mOrientation;
        protected boolean mReverseLayout;
        protected int mRows;

        static {
            PagerGridLayoutManager$SavedState$a v0 = new PagerGridLayoutManager$SavedState$a();
            PagerGridLayoutManager$SavedState.CREATOR = v0;
        }

        public PagerGridLayoutManager$SavedState() {
            super();
            this.mCurrentPagerIndex = -1;
            this.mReverseLayout = 0;
        }

        protected PagerGridLayoutManager$SavedState(android.os.Parcel p0) {
            super();
            this.mCurrentPagerIndex = -1;
            this.mReverseLayout = 0;
            int v0 = p0.readInt();
            this.mOrientation = v0;
            int v0 = p0.readInt();
            this.mRows = v0;
            int v0 = p0.readInt();
            this.mColumns = v0;
            int p0 = p0.readInt();
            this.mCurrentPagerIndex = p0;
        }

        public int describeContents() {
            return 0;
        }

        public void readFromParcel(android.os.Parcel p0) {
            int v0 = p0.readInt();
            this.mOrientation = v0;
            int v0 = p0.readInt();
            this.mRows = v0;
            int v0 = p0.readInt();
            this.mColumns = v0;
            int p0 = p0.readInt();
            this.mCurrentPagerIndex = p0;
        }

        public String toString() {
            StringBuilder v0 = new StringBuilder();
            v0.append("SavedState{mOrientation=");
            v0.append(this.mOrientation);
            v0.append(", mRows=");
            v0.append(this.mRows);
            v0.append(", mColumns=");
            v0.append(this.mColumns);
            v0.append(", mCurrentPagerIndex=");
            v0.append(this.mCurrentPagerIndex);
            v0.append(125);
            String v0 = v0.toString();
            return v0;
        }

        public void writeToParcel(android.os.Parcel p0, int p1) {
            p0.writeInt(this.mOrientation);
            p0.writeInt(this.mRows);
            p0.writeInt(this.mColumns);
            p0.writeInt(this.mCurrentPagerIndex);
        }

    }

    // === Inner / Anonymous Class: PagerGridLayoutManager$SavedState$a ===
    // Source file: SourceFile
    class PagerGridLayoutManager$SavedState$a implements android.os.Parcelable$Creator {
        PagerGridLayoutManager$SavedState$a() {
            super();
        }

        public com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager$SavedState a(android.os.Parcel p0) {
            PagerGridLayoutManager$SavedState v0 = new PagerGridLayoutManager$SavedState(p0);
            return v0;
        }

        public com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager$SavedState[] b(int p0) {
            return new PagerGridLayoutManager$SavedState[][p0];
        }

        public Object createFromParcel(android.os.Parcel p0) {
            PagerGridLayoutManager$SavedState p0 = this.a(p0);
            return p0;
        }

        public Object[] newArray(int p0) {
            PagerGridLayoutManager$SavedState[] p0 = this.b(p0);
            return p0;
        }

    }
}
