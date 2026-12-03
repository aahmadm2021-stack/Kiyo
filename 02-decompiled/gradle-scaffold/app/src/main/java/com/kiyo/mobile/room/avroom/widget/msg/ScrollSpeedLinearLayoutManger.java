package com.kiyo.mobile.room.avroom.widget.msg;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class ScrollSpeedLinearLayoutManger extends androidx.recyclerview.widget.LinearLayoutManager {
    public static final com.kiyo.mobile.room.avroom.widget.msg.ScrollSpeedLinearLayoutManger$a c;
    private int a;
    private androidx.recyclerview.widget.LinearSmoothScroller b;

    static {
        ScrollSpeedLinearLayoutManger$a v0 = new ScrollSpeedLinearLayoutManger$a(0);
        ScrollSpeedLinearLayoutManger.c = v0;
    }

    public ScrollSpeedLinearLayoutManger(android.content.Context p0) {
        t.f(p0, "context");
        super(p0);
        this.a = -1;
        ScrollSpeedLinearLayoutManger$b v0 = new ScrollSpeedLinearLayoutManger$b(p0);
        this.b = v0;
    }

    public void onLayoutChildren(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1) {
        try {
            this.onLayoutChildren(p0, p1);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void smoothScrollToPosition(androidx.recyclerview.widget.RecyclerView p0, androidx.recyclerview.widget.RecyclerView$State p1, int p2) {
        boolean p0 = this.b.isRunning();
        if (p0 != 0) {
            if (this.a != -1) {
                this.scrollToPosition(this.a);
            }
        }
        this.b.setTargetPosition(p2);
        this.startSmoothScroll(this.b);
        this.a = p2;
    }

    // === Inner / Anonymous Class: ScrollSpeedLinearLayoutManger$a ===
    // Source file: SourceFile
    public final class ScrollSpeedLinearLayoutManger$a {
        private ScrollSpeedLinearLayoutManger$a() {
            super();
        }

        public ScrollSpeedLinearLayoutManger$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }

    // === Inner / Anonymous Class: ScrollSpeedLinearLayoutManger$b ===
    // Source file: SourceFile
    public final class ScrollSpeedLinearLayoutManger$b extends androidx.recyclerview.widget.LinearSmoothScroller {
        ScrollSpeedLinearLayoutManger$b(android.content.Context p0) {
            super(p0);
        }

        protected float calculateSpeedPerPixel(android.util.DisplayMetrics p0) {
            return 1045220557;
        }

    }
}
