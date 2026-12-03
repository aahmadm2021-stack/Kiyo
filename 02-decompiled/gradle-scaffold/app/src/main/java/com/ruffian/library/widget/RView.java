package com.ruffian.library.widget;

import android.view.View;
import z8.a;

// Source file: SourceFile
// Generic Signature: Landroid/view/View;
public class RView extends android.view.View {
    private z8.a a;

    public RView(android.content.Context p0, android.util.AttributeSet p1) {
        super(p0, p1, 0);
    }

    public RView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        super(p0, p1, p2);
        a p2 = new a(p0, this, p1);
        this.a = p2;
    }

    public z8.a getHelper() {
        return this.a;
    }

}