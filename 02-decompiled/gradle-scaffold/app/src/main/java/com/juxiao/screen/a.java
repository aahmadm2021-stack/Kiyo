package com.juxiao.screen;

import android.view.View;
import java.util.Collection;
import java.util.LinkedList;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class a {
    private com.juxiao.screen.c a;
    private java.util.LinkedList b;
    private com.juxiao.screen.b c;
    private com.juxiao.screen.b d;

    public a(android.content.Context p0, com.juxiao.screen.c p1) {
        t.f(p0, "context");
        super();
        a$a v0 = new a$a(this);
        this.d = v0;
        this.g(p0, p1);
        this.f();
        this.e();
    }

    public static final java.util.LinkedList a(com.juxiao.screen.a p0) {
        return p0.b;
    }

    public static final com.juxiao.screen.b b(com.juxiao.screen.a p0) {
        return p0.c;
    }

    private final void e() {
        if (this.a != 0) {
            a$b v1 = new a$b(this);
            this.a.setIPositionCallBack(v1);
        }
        if (this.a != 0) {
            this.a.setIClearEvent(this.d);
        }
    }

    private final void f() {
        LinkedList v0 = new LinkedList();
        this.b = v0;
        this.i(1);
    }

    private final void g(android.content.Context p0, com.juxiao.screen.c p1) {
        this.a = p1;
        View p1 = new View(p0);
        LinearLayout$LayoutParams p0 = new LinearLayout$LayoutParams(-1, -1);
        p1.setLayoutParams(p0);
        p1.setClickable(1);
        int p0 = View.generateViewId();
        p1.setId(p0);
        if (this.a != 0) {
            this.a.addView(p1, 0);
        }
    }

    public final void c(android.view.View[] p0) {
        t.f(p0, "cellList");
        if (this.b != 0) {
            if (0 < p0.length) {
                boolean v4 = this.b.contains(p0[0]);
                if (v4 == 0) {
                    this.b.add(p0[0]);
                }
                // loop back -> :goto_b
            }
        }
    }

    public final void d() {
        if (this.a != 0) {
            this.a.removeAllViews();
            this.a.setIPositionCallBack(0);
            this.a.setIClearEvent(0);
            this.a.release();
        }
        this.a = 0;
        this.j();
        this.b = 0;
        this.c = 0;
    }

    public final void h(com.juxiao.screen.b p0) {
        this.c = p0;
    }

    public final void i(int p0) {
        if (this.a != 0) {
            this.a.setClearSide(p0);
        }
    }

    public final void j() {
        if (this.b != 0) {
            this.b.clear();
        }
    }

    // === Inner / Anonymous Class: a$a ===
    // Source file: SourceFile
    public final class a$a implements com.juxiao.screen.b {
        final com.juxiao.screen.a a;

        a$a(com.juxiao.screen.a p0) {
            this.a = p0;
            super();
        }

        public void a() {
            b v0 = a.b(this.a);
            if (v0 != 0) {
                v0.a();
            }
        }

        public void b(int p0) {
            b v0 = a.b(this.a);
            if (v0 != 0) {
                v0.b(p0);
            }
        }

        public boolean c() {
            b v0 = a.b(this.a);
            if (v0 != 0) {
                boolean v0 = v0.c();
            } else {
            }
            return 0;
        }

        public void d() {
            b v0 = a.b(this.a);
            if (v0 != 0) {
                v0.d();
            }
        }

    }

    // === Inner / Anonymous Class: a$b ===
    // Source file: SourceFile
    final class a$b implements com.juxiao.screen.d {
        final com.juxiao.screen.a a;

        a$b(com.juxiao.screen.a p0) {
            this.a = p0;
            super();
        }

        public final void a(int p0, int p1) {
            LinkedList v0 = a.a(this.a);
            if (v0 != 0) {
                boolean v2 = v0.isEmpty();
                if (v2 != 0) {
                } else {
                } else {
                }
                if (1 != 0) {
                    return;
                }
                int v2 = v0.size();
                if (0 < v2) {
                    Object v3 = v0.get(0);
                    t.e(v3, "clearList[i]");
                    ((View) v3).setTranslationX(((float) p0));
                    ((View) v3).setTranslationY(((float) p1));
                    // loop back -> :goto_1a
                }
            }
        }

    }
}
