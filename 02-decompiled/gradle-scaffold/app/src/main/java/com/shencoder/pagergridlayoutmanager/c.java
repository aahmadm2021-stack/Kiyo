package com.shencoder.pagergridlayoutmanager;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.SnapHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Source file: SourceFile
class c extends androidx.recyclerview.widget.SnapHelper {
    private androidx.recyclerview.widget.RecyclerView a;
    private final java.util.List b;

    c() {
        super();
        ArrayList v0 = new ArrayList(2);
        this.b = v0;
    }

    static int a(com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager p0, android.graphics.Rect p1) {
        boolean v0 = p0.canScrollHorizontally();
        if (v0 == 0) {
            return 0;
        }
        int p0 = c.d(0);
        return (p0 - p1.left);
    }

    static int b(com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager p0, android.graphics.Rect p1) {
        boolean v0 = p0.canScrollVertically();
        if (v0 == 0) {
            return 0;
        }
        int p0 = c.d(0);
        return (p0 - p1.top);
    }

    static int c(androidx.recyclerview.widget.RecyclerView$LayoutManager p0) {
        int v0 = c.e(p0);
        int p0 = c.f(p0);
        return (v0 + (p0 / 2));
    }

    static int d(androidx.recyclerview.widget.RecyclerView$LayoutManager p0) {
        boolean v0 = p0.canScrollHorizontally();
        if (v0 != 0) {
            int v0 = p0.getWidth();
            int p0 = p0.getPaddingEnd();
        } else {
            int v0 = p0.getHeight();
            int p0 = p0.getPaddingBottom();
        }
        return (v0 - p0);
    }

    static int e(androidx.recyclerview.widget.RecyclerView$LayoutManager p0) {
        boolean v0 = p0.canScrollHorizontally();
        if (v0 != 0) {
            int p0 = p0.getPaddingStart();
        } else {
            int p0 = p0.getPaddingTop();
        }
        return p0;
    }

    static int f(androidx.recyclerview.widget.RecyclerView$LayoutManager p0) {
        boolean v0 = p0.canScrollHorizontally();
        if (v0 != 0) {
            int v0 = p0.getWidth();
            int v1 = p0.getPaddingStart();
            int p0 = p0.getPaddingEnd();
        } else {
            int v0 = p0.getHeight();
            int v1 = p0.getPaddingTop();
            int p0 = p0.getPaddingBottom();
        }
        return ((v0 - v1) - p0);
    }

    static int g(androidx.recyclerview.widget.RecyclerView$LayoutManager p0, android.view.View p1) {
        ViewGroup$LayoutParams v0 = p1.getLayoutParams();
        boolean v1 = p0.canScrollHorizontally();
        if (v1 != 0) {
            int p0 = p0.getDecoratedRight(p1);
            return (p0 - ((RecyclerView$LayoutParams) v0).rightMargin);
        }
        int p0 = (p0 - ((RecyclerView$LayoutParams) v0).rightMargin).getDecoratedBottom(((RecyclerView$LayoutParams) v0).rightMargin);
        // loop back -> :goto_12
    }

    static int h(androidx.recyclerview.widget.RecyclerView$LayoutManager p0, android.view.View p1) {
        ViewGroup$LayoutParams v0 = p1.getLayoutParams();
        boolean v1 = p0.canScrollHorizontally();
        if (v1 != 0) {
            int p0 = p0.getDecoratedLeft(p1);
            return (p0 - ((RecyclerView$LayoutParams) v0).leftMargin);
        }
        int p0 = (p0 - ((RecyclerView$LayoutParams) v0).leftMargin).getDecoratedTop(((RecyclerView$LayoutParams) v0).leftMargin);
        // loop back -> :goto_12
    }

    private boolean i(com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager p0, int p1, int p2) {
        boolean v0 = p0.canScrollHorizontally();
        if (v0 != 0) {
            boolean p0 = p0.x();
            if (p0 != 0) {
                if (p1 < 0) {
                    if (p1 > 0) {
                        if (p2 > 0) {
                        } else {
                        }
                        return 0;
                    }
                }
            }
        }
    }

    private void j(com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager p0) {
        boolean v0 = this.b.isEmpty();
        if (v0 == 0) {
            this.b.clear();
        }
        int v0 = p0.getChildCount();
        if (0 < v0) {
            View v2 = p0.getChildAt(0);
            if (v2 == 0) {
            } else {
                int v3 = p0.getPosition(v2);
                int v4 = p0.s();
                if ((v3 % v4) == 0) {
                    this.b.add(v2);
                }
            }
            // loop back -> :goto_12
        }
    }

    public void attachToRecyclerView(androidx.recyclerview.widget.RecyclerView p0) {
        this.attachToRecyclerView(p0);
        this.a = p0;
    }

    public int[] calculateDistanceToFinalSnap(androidx.recyclerview.widget.RecyclerView$LayoutManager p0, android.view.View p1) {
        int v1 = p0.getPosition(p1);
        if ((p0 instanceof PagerGridLayoutManager) != 0) {
            int v3 = c.c(((PagerGridLayoutManager) p0));
            Rect v4 = new Rect();
            p0.getDecoratedBoundsWithMargins(p1, v4);
            boolean p0 = ((PagerGridLayoutManager) p0).S();
            if (p0 != 0) {
                int p0 = c.g(((PagerGridLayoutManager) p0), p1);
                if (p0 >= v3) {
                    Rect p0 = ((PagerGridLayoutManager) p0).z();
                    int p1 = b.a(((PagerGridLayoutManager) p0), p0, v4);
                    int p0 = b.c(((PagerGridLayoutManager) p0), p0, v4);
                } else {
                    int p0 = c.a(((PagerGridLayoutManager) p0), v4);
                    int p0 = c.b(((PagerGridLayoutManager) p0), v4);
                    int p0 = c.h(((PagerGridLayoutManager) p0), (-p0));
                    if (p0 <= v3) {
                        Rect p0 = ((PagerGridLayoutManager) p0).z();
                        int p1 = b.a(((PagerGridLayoutManager) p0), p0, v4);
                        int p0 = b.c(((PagerGridLayoutManager) p0), p0, v4);
                    } else {
                        int p0 = c.a(((PagerGridLayoutManager) p0), v4);
                        int p0 = c.b(((PagerGridLayoutManager) p0), v4);
                    }
                }
                new int[][2][0] = (-p0);
                new int[][2][1] = (-p0);
                if ((-p0) == 0) {
                    if ((-p0) == 0) {
                        ((PagerGridLayoutManager) p0).b(v1);
                    }
                }
                if (PagerGridLayoutManager.A != 0) {
                    StringBuilder p0 = new StringBuilder();
                    p0.append("calculateDistanceToFinalSnap-targetView: ");
                    p0.append(v1);
                    p0.append(",snapDistance: ");
                    String p1 = Arrays.toString(new int[][2]);
                    p0.append(p1);
                }
                return new int[][2];
            }
        }
    }

    protected androidx.recyclerview.widget.RecyclerView$SmoothScroller createScroller(androidx.recyclerview.widget.RecyclerView$LayoutManager p0) {
        if ((p0 instanceof PagerGridLayoutManager) == 0) {
            return 0;
        }
        if (this.a != 0) {
            b v1 = new b(this.a, ((PagerGridLayoutManager) p0));
        }
        return v1;
    }

    public android.view.View findSnapView(androidx.recyclerview.widget.RecyclerView$LayoutManager p0) {
        if ((p0 instanceof PagerGridLayoutManager) != 0) {
            this.j(((PagerGridLayoutManager) p0));
            int v2 = this.b.size();
            if (v2 != 1) {
                if (v2 != 2) {
                    if (v2 != 3) {
                        if (PagerGridLayoutManager.A != 0) {
                            StringBuilder v0 = new StringBuilder();
                            v0.append("findSnapView wrong -> snapList.size: ");
                            int v2 = this.b.size();
                            v0.append(v2);
                            Object v0 = this.b.get(1);
                            int v1 = c.c(((View) v0));
                            Object v2 = this.b.get(0);
                            Object v3 = this.b.get(1);
                            Rect v4 = new Rect();
                            ((View) v0).getDecoratedBoundsWithMargins(((View) v3), v4);
                            boolean v4 = ((View) v0).S();
                            if (v4 != 0) {
                                int v0 = c.g(((View) v0), ((View) v3));
                                if (v0 <= v1) {
                                int v0 = c.h(v0, ((View) v3));
                                if (v0 <= v1) {
                                }
                                Object v0 = this.b.get(((View) v3));
                                if (PagerGridLayoutManager.A != 0) {
                                StringBuilder v0 = new StringBuilder();
                                v0.append("findSnapView: position:");
                                if (((View) v0) == 0) { /* -> :cond_8c */ }
                                int p0 = p0.getPosition(((View) v0));
                                v0.append(-1);
                                v0.append(", snapList.size:");
                                int p0 = this.b.size();
                                v0.append(p0);
                                }
                                this.b.clear();
                                return ((View) v0);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public int findTargetSnapPosition(androidx.recyclerview.widget.RecyclerView$LayoutManager p0, int p1, int p2) {
        int v0 = p0.getItemCount();
        if (v0 == 0) {
            return -1;
        }
        int v0 = p0.getChildCount();
        if (v0 == 0) {
            return -1;
        }
        if ((p0 instanceof PagerGridLayoutManager) == 0) {
            return -1;
        }
        PagerGridLayoutManager$d v0 = ((PagerGridLayoutManager) p0).o();
        if (v0.g == 0) {
            return -1;
        }
        int[] v0 = this.calculateScrollDistance(p1, p2);
        boolean v2 = ((PagerGridLayoutManager) p0).canScrollHorizontally();
        if (v2 != 0) {
        } else {
        }
        boolean v2 = ((PagerGridLayoutManager) p0).S();
        if (v2 != 0) {
        }
        boolean v2 = this.i(((PagerGridLayoutManager) p0), p1, p2);
        int v5 = c.c(((PagerGridLayoutManager) p0));
        this.j(((PagerGridLayoutManager) p0));
        int v6 = this.b.size();
        if (v6 != 1) {
            if (v6 != 2) {
                if (v6 != 3) {
                    if (PagerGridLayoutManager.A != 0) {
                        StringBuilder p0 = new StringBuilder();
                        p0.append("findTargetSnapPosition-snapList.size: ");
                        int v3 = this.b.size();
                        p0.append(v3);
                        Object v1 = this.b.get(1);
                        int v1 = p0.getPosition(((View) v1));
                        Object v3 = this.b.get(v3);
                        p0.getPosition(((View) v3));
                        Object v4 = this.b.get(1);
                        int v6 = p0.getPosition(((View) v4));
                        boolean v7 = p0.S();
                        if (v7 != 0) {
                            if (v2 != 0) {
                                if ((-v0[0][1]) >= v5) {
                                } else {
                                int p0 = c.g(p0, ((View) v4));
                                if ((p0 + (-v0[0][1])) >= v5) {
                                } else {
                                if ((v6 + -1) >= 0) { /* -> :cond_a7 */ }
                                } else {
                                int v4 = Math.abs((-v0[0][1]));
                                if (v4 < v5) { /* -> :cond_b6 */ }
                                if (((v6 + -1) + -1) >= 0) { /* -> :cond_a7 */ }
                                int p0 = c.h((p0 + (-v0[0][1])), ((View) v3));
                                int v3 = Math.abs((-v0[0][1]));
                                if ((p0 - v3) > v5) { /* -> :cond_a7 */ }
                                if ((((v6 + -1) + -1) + -1) >= 0) { /* -> :cond_a7 */ }
                                if (v2 == 0) { /* -> :cond_da */ }
                                if ((-v0[0][1]) < v5) { /* -> :cond_cc */ }
                                // loop back -> :goto_a7
                                int p0 = c.h((p0 - v3), v4);
                                if ((p0 - (-v0[0][1])) > v5) { /* -> :cond_d4 */ }
                                // loop back -> :goto_a7
                                if (((((v6 + -1) + -1) + -1) + -1) >= 0) { /* -> :cond_a7 */ }
                                int v4 = Math.abs((-v0[0][1]));
                                if (v4 < v5) { /* -> :cond_e6 */ }
                                if ((((((v6 + -1) + -1) + -1) + -1) + -1) >= 0) { /* -> :cond_a7 */ }
                                int p0 = c.g((p0 - (-v0[0][1])), v3);
                                int v3 = Math.abs((-v0[0][1]));
                                if ((p0 + v3) < v5) { /* -> :cond_a7 */ }
                                if (((((((v6 + -1) + -1) + -1) + -1) + -1) + -1) >= 0) { /* -> :cond_a7 */ }
                                Object v3 = this.b.get(v3);
                                int v4 = (p0 + v3).getPosition(((View) v3));
                                if (v2 == 0) { /* -> :cond_12a */ }
                                if ((-v0[0][1]) < v5) { /* -> :cond_108 */ }
                                boolean v6 = (p0 + v3).S();
                                if (v6 == 0) { /* -> :cond_11d */ }
                                int p0 = c.g((p0 + v3), ((View) v3));
                                if ((p0 + (-v0[0][1])) < v5) { /* -> :cond_116 */ }
                                if ((v4 + -1) >= 0) { /* -> :cond_11b */ }
                                int p0 = c.h((p0 + (-v0[0][1])), ((View) v3));
                                if ((p0 - (-v0[0][1])) > v5) { /* -> :cond_125 */ }
                                // loop back -> :goto_11b
                                if (((v4 + -1) + -1) >= 0) { /* -> :cond_11b */ }
                                int v6 = Math.abs((-v0[0][1]));
                                if (v6 < v5) { /* -> :cond_135 */ }
                                if ((((v4 + -1) + -1) + -1) >= 0) { /* -> :cond_11b */ }
                                boolean v6 = (p0 - (-v0[0][1])).S();
                                if (v6 == 0) { /* -> :cond_14b */ }
                                int p0 = c.h((p0 - (-v0[0][1])), ((View) v3));
                                int v3 = Math.abs((-v0[0][1]));
                                if ((p0 - v3) >= v5) { /* -> :cond_11b */ }
                                if (((((v4 + -1) + -1) + -1) + -1) >= 0) { /* -> :cond_11b */ }
                                int p0 = c.g((p0 - v3), v3);
                                int v3 = Math.abs((-v0[0][1]));
                                if ((p0 + v3) <= v5) { /* -> :cond_11b */ }
                                if ((((((v4 + -1) + -1) + -1) + -1) + -1) >= 0) { /* -> :cond_11b */ }
                                }
                                if (PagerGridLayoutManager.A != 0) {
                                StringBuilder p0 = new StringBuilder();
                                p0.append("findTargetSnapPosition->forwardDirection:");
                                p0.append(v2);
                                p0.append(",targetPosition:");
                                p0.append((v4 + -1));
                                p0.append(",velocityX: ");
                                p0.append(p1);
                                p0.append(",velocityY: ");
                                p0.append(p2);
                                p0.append(",scrollDistance:");
                                p0.append((-v0[0][1]));
                                p0.append(",snapList:");
                                int p1 = this.b.size();
                                p0.append(p1);
                                }
                                this.b.clear();
                                return (v4 + -1);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

}