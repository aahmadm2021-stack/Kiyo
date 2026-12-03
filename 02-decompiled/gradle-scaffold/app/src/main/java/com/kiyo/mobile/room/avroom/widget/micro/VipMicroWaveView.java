package com.kiyo.mobile.room.avroom.widget.micro;

import com.juxiao.androidx.widget.MicroWaveView;
import kotlin.jvm.internal.t;
import kotlin.ranges.l;

// Source file: SourceFile
public final class VipMicroWaveView extends com.juxiao.androidx.widget.MicroWaveView {
    private final int[] g;

    public VipMicroWaveView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public VipMicroWaveView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        // array init new int[][6] = { -26215, -1547491, -16737796, -1173211, -14793729, -4980481 };
        this.g = new int[][6];
        return;
    }

    public VipMicroWaveView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public final void setVipGradle(int p0) {
        int p0 = l.h(p0, 0, (this.g.length + -1));
        this.setWaveColor(this.g[p0]);
    }

}