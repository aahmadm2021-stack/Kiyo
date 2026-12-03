package com.arasthel.spannedgridlayoutmanager;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.p0;
import kotlin.collections.s;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public class c {
    private final java.util.Comparator a;
    private final java.util.Map b;
    private final java.util.Map c;
    private final java.util.List d;
    private final com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager e;
    private final com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$Orientation f;

    public c(com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager p0, com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$Orientation p1) {
        t.g(p0, "layoutManager");
        t.g(p1, "orientation");
        super();
        this.e = p0;
        this.f = p1;
        c$a v0 = new c$a(this);
        this.a = v0;
        LinkedHashMap v0 = new LinkedHashMap();
        this.b = v0;
        LinkedHashMap v0 = new LinkedHashMap();
        this.c = v0;
        ArrayList v0 = new ArrayList();
        this.d = v0;
        if (p1 == SpannedGridLayoutManager$Orientation.VERTICAL) {
            int p0 = p0.k();
            Rect p1 = new Rect(0, 0, p0, 2147483647);
        } else {
            int p0 = p0.k();
            Rect p1 = new Rect(0, 0, 2147483647, p0);
        }
        v0.add(p1);
    }

    public final java.util.Set a(int p0) {
        Integer p0 = Integer.valueOf(p0);
        Object p0 = this.b.get(p0);
        if (((Set) p0) != 0) {
        } else {
            Set p0 = p0.d();
        }
        return p0;
    }

    public final android.graphics.Rect b(int p0, com.arasthel.spannedgridlayoutmanager.d p1) {
        t.g(p1, "spanSize");
        Integer p0 = Integer.valueOf(p0);
        Object p0 = this.c.get(p0);
        if (((Rect) p0) != 0) {
        } else {
            Rect p0 = this.c(p1);
        }
        return p0;
    }

    protected android.graphics.Rect c(com.arasthel.spannedgridlayoutmanager.d p0) {
        t.g(p0, "spanSize");
        Iterator v0 = ((Iterable) this.d).iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            int v5 = p0.b();
            int v7 = p0.a();
            Rect v2 = new Rect(((Rect) v1).left, ((Rect) v1).top, (v5 + ((Rect) v1).left), (((Rect) v1).top + v7));
            boolean v2 = ((Rect) v1).contains(v2);
            if (v2 == 0) { /* -> :cond_d */ }
            int v4 = p0.b();
            int p0 = p0.a();
            Rect v0 = new Rect(((Rect) v1).left, ((Rect) v1).top, (v4 + ((Rect) v1).left), (((Rect) v1).top + p0));
            return v0;
        }
        NoSuchElementException p0 = new NoSuchElementException("Collection contains no element matching the predicate.");
        throw p0;
    }

    public final int d() {
        int v0 = this.g();
        int v1 = this.e.k();
        return (v0 / v1);
    }

    public final com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$Orientation e() {
        return this.f;
    }

    public final java.util.Map f() {
        return this.b;
    }

    public final int g() {
        if (this.f == SpannedGridLayoutManager$Orientation.VERTICAL) {
            int v0 = this.e.getWidth();
            int v1 = this.e.getPaddingLeft();
            int v1 = this.e.getPaddingRight();
        } else {
            int v0 = this.e.getHeight();
            int v1 = this.e.getPaddingTop();
            int v1 = this.e.getPaddingBottom();
        }
        return ((v0 - v1) - v1);
    }

    public final void h(int p0, android.graphics.Rect p1) {
        t.g(p1, "rect");
        if (this.f == SpannedGridLayoutManager$Orientation.VERTICAL) {
        } else {
        }
        Integer v3 = Integer.valueOf(p1.left);
        Object v2 = this.b.get(v3);
        if (((Set) v2) != 0) {
            Set v2 = s.o0(((Set) v2));
            if (v2 != 0) {
            } else {
                LinkedHashSet v2 = new LinkedHashSet();
            }
            Integer v3 = Integer.valueOf(p0);
            v2.add(v3);
            Integer v0 = Integer.valueOf(p1.left);
            this.b.put(v0, v2);
            if (this.f == SpannedGridLayoutManager$Orientation.VERTICAL) {
            } else {
            }
            Integer v2 = Integer.valueOf((p1.right + -1));
            Object v1 = this.b.get(v2);
            if (((Set) v1) != 0) {
                Set v1 = s.o0(((Set) v1));
                if (v1 != 0) {
                } else {
                    LinkedHashSet v1 = new LinkedHashSet();
                }
                Integer v2 = Integer.valueOf(p0);
                v1.add(v2);
                Integer v0 = Integer.valueOf((p1.right + -1));
                this.b.put(v0, v1);
                Integer p0 = Integer.valueOf(p0);
                this.c.put(p0, p1);
                this.i(p1);
            }
        }
    }

    protected void i(android.graphics.Rect p0) {
        t.g(p0, "subtractedRect");
        ArrayList v1 = new ArrayList();
        Iterator v0 = ((Iterable) this.d).iterator();
        boolean v2 = v0.hasNext();
        if (v2 != 0) {
            Object v2 = v0.next();
            boolean v6 = a.b(((Rect) v2), p0);
            if (v6 == 0) {
                boolean v5 = a.a(((Rect) v2), p0);
                if (v5 != 0) {
                }
                if (1 == 0) { /* -> :cond_12 */ }
                v1.add(v2);
                // loop back -> :goto_12
                ArrayList v0 = new ArrayList();
                ArrayList v2 = new ArrayList();
                Iterator v1 = v1.iterator();
                boolean v5 = v1.hasNext();
                if (v5 != 0) {
                    Object v5 = v1.next();
                    boolean v6 = a.b(((Rect) v5), p0);
                    if (v6 != 0) {
                        boolean v6 = p0.contains(((Rect) v5));
                        if (v6 == 0) {
                            v2.add(((Rect) v5));
                            // loop back -> :goto_42
                        }
                    }
                    this.d.remove(((Rect) v5));
                    if (((Rect) v5).left < p0.left) {
                        Rect v6 = new Rect(((Rect) v5).left, ((Rect) v5).top, p0.left, ((Rect) v5).bottom);
                        v0.add(v6);
                    }
                    if (((Rect) v5).right > p0.right) {
                        Rect v6 = new Rect(p0.right, ((Rect) v5).top, ((Rect) v5).right, ((Rect) v5).bottom);
                        v0.add(v6);
                    }
                    if (((Rect) v5).top < p0.top) {
                        Rect v6 = new Rect(((Rect) v5).left, ((Rect) v5).top, ((Rect) v5).right, p0.top);
                        v0.add(v6);
                    }
                    if (((Rect) v5).bottom <= p0.bottom) { /* -> :cond_42 */ }
                    Rect v6 = new Rect(((Rect) v5).left, p0.bottom, ((Rect) v5).right, ((Rect) v5).bottom);
                    v0.add(v6);
                    // loop back -> :goto_42
                }
                Iterator p0 = v0.iterator();
                boolean v1 = p0.hasNext();
                if (v1 != 0) {
                    Object v1 = p0.next();
                    Iterator v5 = v2.iterator();
                    boolean v6 = v5.hasNext();
                    if (v6 != 0) {
                        Object v6 = v5.next();
                        boolean v9 = t.a(((Rect) v6), ((Rect) v1));
                        if ((v9 ^ 1) != 0) {
                            boolean v8 = ((Rect) v6).contains(((Rect) v1));
                            if (v8 != 0) {
                            } else {
                            }
                            if (1 == 0) { /* -> :cond_d0 */ }
                            if (0 != 0) {
                            } else {
                            }
                            if (1 != 0) {
                                // loop back -> :goto_c0
                            }
                            Iterator v5 = v0.iterator();
                            boolean v6 = v5.hasNext();
                            if (v6 != 0) {
                                Object v6 = v5.next();
                                boolean v9 = t.a(((Rect) v6), ((Rect) v1));
                                if ((v9 ^ 1) != 0) {
                                boolean v8 = ((Rect) v6).contains(((Rect) v1));
                                if (v8 != 0) {
                                } else {
                                }
                                if (1 == 0) { /* -> :cond_fe */ }
                                if (v6 != 0) {
                                } else {
                                }
                                if (1 != 0) {
                                // loop back -> :goto_c0
                                }
                                this.d.add(((Rect) v1));
                                // loop back -> :goto_c0
                                s.v(this.d, this.a);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // === Inner / Anonymous Class: c$a ===
    // Source file: SourceFile
    final class c$a implements java.util.Comparator {
        final com.arasthel.spannedgridlayoutmanager.c a;

        c$a(com.arasthel.spannedgridlayoutmanager.c p0) {
            this.a = p0;
            super();
        }

        public final int a(android.graphics.Rect p0, android.graphics.Rect p1) {
            SpannedGridLayoutManager$Orientation v0 = this.a.e();
            int v0 = v0.ordinal();
            if (b.a[v0] != 1) {
                if (b.a[v0] == 2) {
                    if (p0.left == p1.left) {
                        if (p0.top < p1.top) {
                            if (p0.left < p1.left) {
                                NoWhenBranchMatchedException p0 = new NoWhenBranchMatchedException();
                                throw p0;
                                if (p0.top == p1.top.top) {
                                    if (p0.left < p1.top.left) {
                                    } else {
                                    if (p0.top >= p1.top.top) { /* -> :cond_38 */ }
                                    }
                                    return 1;
                                }
                            }
                        }
                    }
                }
            }
        }

        public int compare(Object p0, Object p1) {
            int p0 = this.a(((Rect) p0), ((Rect) p1));
            return p0;
        }

    }
}
