package com.kiyo.mobile.room.avroom.widget.rank;

import android.widget.TextView;
import com.juxiao.androidx.widget.DrawableTextView;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class MarqueeTextView extends com.juxiao.androidx.widget.DrawableTextView {
    public MarqueeTextView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public MarqueeTextView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
    }

    public MarqueeTextView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public boolean isFocused() {
        return 1;
    }

    protected void onFocusChanged(boolean p0, int p1, android.graphics.Rect p2) {
        if (p0 != 0) {
            this.onFocusChanged(p0, p1, p2);
        }
    }

    public void onWindowFocusChanged(boolean p0) {
        if (p0 != 0) {
            this.onWindowFocusChanged(p0);
        }
    }

}