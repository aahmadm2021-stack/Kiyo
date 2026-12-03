package com.kiyo.mobile.ui.widget;

import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class ShadowTextView extends androidx.appcompat.widget.AppCompatTextView {
    public ShadowTextView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        super(p0, p1);
    }

    protected void onDraw(android.graphics.Canvas p0) {
        if (0 < 5) {
            this.onDraw(p0);
            // loop back -> :goto_1
        }
    }

}