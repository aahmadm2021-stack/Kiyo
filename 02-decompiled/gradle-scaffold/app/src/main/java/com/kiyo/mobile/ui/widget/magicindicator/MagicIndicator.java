package com.kiyo.mobile.ui.widget.magicindicator;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import b8.a;

// Source file: SourceFile
public class MagicIndicator extends android.widget.FrameLayout {
    private b8.a a;

    public MagicIndicator(android.content.Context p0, android.util.AttributeSet p1) {
        super(p0, p1);
    }

    public void a(int p0) {
        if (this.a != 0) {
            this.a.onPageScrollStateChanged(p0);
        }
    }

    public void b(int p0, float p1, int p2) {
        if (this.a != 0) {
            this.a.onPageScrolled(p0, p1, p2);
        }
    }

    public void c(int p0) {
        if (this.a != 0) {
            this.a.onPageSelected(p0);
        }
    }

    public b8.a getNavigator() {
        return this.a;
    }

    public void setNavigator(b8.a p0) {
        if (this.a == p0) {
            return;
        }
        if (this.a != 0) {
            this.a.f();
        }
        this.a = p0;
        this.removeAllViews();
        if ((this.a instanceof View) != 0) {
            FrameLayout$LayoutParams p0 = new FrameLayout$LayoutParams(-1, -1);
            this.addView(((View) this.a), p0);
            this.a.e();
        }
    }

}