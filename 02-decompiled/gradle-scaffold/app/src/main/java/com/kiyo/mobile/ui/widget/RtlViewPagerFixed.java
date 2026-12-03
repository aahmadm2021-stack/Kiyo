package com.kiyo.mobile.ui.widget;

import androidx.viewpager.widget.ViewPager;
import com.juxiao.androidx.international.widget.viewpager.RtlViewPager;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class RtlViewPagerFixed extends com.juxiao.androidx.international.widget.viewpager.RtlViewPager {
    public RtlViewPagerFixed(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public RtlViewPagerFixed(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1);
    }

    public RtlViewPagerFixed(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public boolean onInterceptTouchEvent(android.view.MotionEvent p0) {
        try {
            boolean p0 = this.onInterceptTouchEvent(p0);
        }
        return p0;
        catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public boolean onTouchEvent(android.view.MotionEvent p0) {
        try {
            boolean p0 = this.onTouchEvent(p0);
        }
        return p0;
        catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

}