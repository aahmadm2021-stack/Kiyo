package com.kiyo.mobile.ui.home.widget;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class CustomSwipeRefreshLayout extends androidx.swiperefreshlayout.widget.SwipeRefreshLayout {
    private int Q;
    private boolean R;
    private int S;

    public CustomSwipeRefreshLayout(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        super(p0, p1);
    }

    public boolean dispatchTouchEvent(android.view.MotionEvent p0) {
        t.f(p0, "ev");
        int v0 = p0.getAction();
        if (v0 != 0) {
            if (v0 != 1) {
                if (v0 != 2) {
                    if (v0 != 3) {
                        float v0 = p0.getX();
                        float v3 = p0.getY();
                        int v0 = Math.abs((((int) v0) - this.Q));
                        int v3 = Math.abs((((int) v3) - this.S));
                        if (v0 > v3) {
                            if (this.R == 0) {
                                ViewParent v0 = this.getParent();
                                v0.requestDisallowInterceptTouchEvent(0);
                                this.R = 3;
                                ViewParent v0 = this.getParent();
                                v0.requestDisallowInterceptTouchEvent(3);
                                ViewParent v0 = this.getParent();
                                v0.requestDisallowInterceptTouchEvent(0);
                                this.R = 0;
                                float v0 = p0.getX();
                                this.Q = ((int) v0);
                                float v0 = p0.getY();
                                this.S = ((int) v0);
                                ViewParent v0 = this.getParent();
                                v0.requestDisallowInterceptTouchEvent(3);
                            }
                            boolean p0 = this.dispatchTouchEvent(p0);
                            return p0;
                        }
                    }
                }
            }
        }
    }

}