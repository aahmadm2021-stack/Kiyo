package com.kiyo.mobile.ui.widget;

import androidx.core.widget.NestedScrollView;

// Source file: SourceFile
public class ObservableScrollView extends androidx.core.widget.NestedScrollView {
    public ObservableScrollView(android.content.Context p0, android.util.AttributeSet p1) {
        super(p0, p1);
    }

    protected void onScrollChanged(int p0, int p1, int p2, int p3) {
        this.onScrollChanged(p0, p1, p2, p3);
    }

    public void setScrollViewListener(com.kiyo.mobile.ui.widget.ObservableScrollView$a p0) {
        return;
    }

    // === Inner / Anonymous Class: ObservableScrollView$a ===
    // Source file: SourceFile
    public abstract interface ObservableScrollView$a {
    }
}
