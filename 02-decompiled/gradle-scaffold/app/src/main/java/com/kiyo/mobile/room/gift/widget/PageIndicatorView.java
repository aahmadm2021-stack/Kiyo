package com.kiyo.mobile.room.gift.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class PageIndicatorView extends android.widget.LinearLayout {
    private int a;
    private int b;
    private int c;
    private java.util.List d;

    public PageIndicatorView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public PageIndicatorView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        this.a = 5;
        this.b = 6;
        this.setGravity(17);
        this.setOrientation(0);
        int p1 = DisplayUtils.dip2px(p0, ((float) this.a));
        this.a = p1;
        int p0 = DisplayUtils.dip2px(p0, ((float) this.b));
        this.b = p0;
    }

    public PageIndicatorView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public final void a(int p0) {
        this.c = p0;
        if (this.d == 0) {
            ArrayList v0 = new ArrayList();
            this.d = v0;
        } else {
            if (v0 != 0) {
                v0.clear();
            }
            this.removeAllViews();
        }
        Context v0 = this.getContext();
        if (v0 == 0) {
            return;
        }
        LinearLayout$LayoutParams v0 = new LinearLayout$LayoutParams(this.a, this.a);
        v0.setMargins(this.b, this.b, this.b, this.b);
        if (0 < p0) {
            Context v4 = this.getContext();
            View v3 = new View(v4);
            v3.setBackgroundResource(R.drawable.shape_indicator_present_invisible);
            int v4 = View.generateViewId();
            v3.setId(v4);
            this.addView(v3, v0);
            if (this.d != 0) {
                this.d.add(v3);
            }
            // loop back -> :goto_2b
        }
        if (this.d != 0) {
            int p0 = this.d.size();
        } else {
        }
        if (0 > 0) {
            if (this.d != 0) {
                Object p0 = this.d.get(0);
                if (((View) p0) != 0) {
                    ((View) p0).setBackgroundResource(R.drawable.shape_indicator_present_visible);
                }
            }
        }
    }

    public final void setSelectedPage(int p0) {
        if (this.d != 0) {
            boolean v1 = ((Collection) this.d).isEmpty();
            if ((v1 ^ 1) != 0) {
            } else {
            }
            if (0 != 0) {
                int v1 = 0.size();
                if (0 < v1) {
                    if (0 == p0) {
                        Object v3 = 0.get(0);
                        ((View) v3).setBackgroundResource(R.drawable.shape_indicator_present_visible);
                    } else {
                        Object v3 = 0.get(0);
                        ((View) v3).setBackgroundResource(R.drawable.shape_indicator_present_invisible);
                    }
                    // loop back -> :goto_18
                }
            }
        }
    }

}