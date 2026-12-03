package com.ruffian.library.widget;

import androidx.constraintlayout.widget.ConstraintLayout;
import z8.a;

// Source file: SourceFile
// Generic Signature: Landroidx/constraintlayout/widget/ConstraintLayout;
public class RConstraintLayout extends androidx.constraintlayout.widget.ConstraintLayout {
    private z8.a a;

    public RConstraintLayout(android.content.Context p0, android.util.AttributeSet p1) {
        super(p0, p1, 0);
    }

    public RConstraintLayout(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        super(p0, p1, p2);
        a p2 = new a(p0, this, p1);
        this.a = p2;
    }

    public void dispatchDraw(android.graphics.Canvas p0) {
        this.dispatchDraw(p0);
        this.a.c(p0);
    }

    public z8.a getHelper() {
        return this.a;
    }

    protected void onLayout(boolean p0, int p1, int p2, int p3, int p4) {
        this.onLayout(p0, p1, p2, p3, p4);
        this.a.m(p0, p1, p2, p3, p4);
    }

}