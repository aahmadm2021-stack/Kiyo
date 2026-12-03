package com.kiyo.mobile.ui.widget;

import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class VpSwipeRefreshLayout extends androidx.swiperefreshlayout.widget.SwipeRefreshLayout {
    private int Q;
    private float R;

    public VpSwipeRefreshLayout(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        super(p0, p1);
        ViewConfiguration p0 = ViewConfiguration.get(p0);
        int p0 = p0.getScaledTouchSlop();
        this.Q = p0;
    }

    public boolean onInterceptTouchEvent(android.view.MotionEvent p0) {
        t.f(p0, "event");
        int v0 = p0.getAction();
        if (v0 != 0) {
            if (v0 != 2) {
            } else {
                float v0 = p0.getX();
                float v0 = Math.abs((v0 - this.R));
                if (Double.compare(v0, ((float) this.Q)) > 0) {
                    return 0;
                    MotionEvent v0 = MotionEvent.obtain(0);
                    float v0 = v0.getX();
                    this.R = v0;
                }
            }
            boolean p0 = this.onInterceptTouchEvent(0);
            return p0;
        }
    }

}