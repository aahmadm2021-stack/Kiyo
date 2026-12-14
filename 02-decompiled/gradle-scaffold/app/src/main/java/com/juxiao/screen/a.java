package com.juxiao.screen;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.LinkedList;
import kotlin.jvm.internal.r;

public final class a {
    private c a;
    private LinkedList b;
    private com.juxiao.screen.b c;
    private com.juxiao.screen.b d;

    public static final class C٠٠٠٧a implements com.juxiao.screen.b {
        C٠٠٠٧a() {
        }

        @Override // com.juxiao.screen.b
        public void a() {
            com.juxiao.screen.b bVar = a.this.c;
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // com.juxiao.screen.b
        public void b(int i) {
            com.juxiao.screen.b bVar = a.this.c;
            if (bVar != null) {
                bVar.b(i);
            }
        }

        @Override // com.juxiao.screen.b
        public boolean c() {
            com.juxiao.screen.b bVar = a.this.c;
            if (bVar != null) {
                return bVar.c();
            }
            return false;
        }

        @Override // com.juxiao.screen.b
        public void d() {
            com.juxiao.screen.b bVar = a.this.c;
            if (bVar != null) {
                bVar.d();
            }
        }
    }

    static final class b implements d {
        b() {
        }

        @Override // com.juxiao.screen.d
        public final void a(int i, int i2) {
            LinkedList linkedList = a.this.b;
            if (linkedList == null || linkedList.isEmpty()) {
                return;
            }
            int size = linkedList.size();
            for (int i3 = 0; i3 < size; i3++) {
                Object obj = linkedList.get(i3);
                r.g(obj, "clearList[i]");
                View view = (View) obj;
                view.setTranslationX(i);
                view.setTranslationY(i2);
            }
        }
    }

    public a(Context context, c cVar) {
        r.h(context, "context");
        this.d = new C٠٠٠٧a();
        g(context, cVar);
        f();
        e();
    }

    private final void e() {
        c cVar = this.a;
        if (cVar != null) {
            cVar.setIPositionCallBack(new b());
        }
        c cVar2 = this.a;
        if (cVar2 != null) {
            cVar2.setIClearEvent(this.d);
        }
    }

    private final void f() {
        this.b = new LinkedList();
        i(1);
    }

    private final void g(Context context, c cVar) {
        this.a = cVar;
        View view = new View(context);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        view.setClickable(true);
        view.setId(View.generateViewId());
        c cVar2 = this.a;
        if (cVar2 != null) {
            cVar2.addView(view, 0);
        }
    }

    public final void c(View... viewArr) {
        r.h(viewArr, "cellList");
        LinkedList linkedList = this.b;
        if (linkedList != null) {
            for (View view : viewArr) {
                if (!linkedList.contains(view)) {
                    linkedList.add(view);
                }
            }
        }
    }

    public final void d() {
        c cVar = this.a;
        if (cVar != null) {
            cVar.removeAllViews();
            cVar.setIPositionCallBack(null);
            cVar.setIClearEvent(null);
            cVar.release();
        }
        this.a = null;
        j();
        this.b = null;
        this.c = null;
    }

    public final void h(com.juxiao.screen.b bVar) {
        this.c = bVar;
    }

    public final void i(int i) {
        c cVar = this.a;
        if (cVar != null) {
            cVar.setClearSide(i);
        }
    }

    public final void j() {
        LinkedList linkedList = this.b;
        if (linkedList != null) {
            linkedList.clear();
        }
    }
}