package com.kiyo.mobile.room.avroom.widget.link;

import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tongdaxing.erban.databinding.LayoutMicApplyTipsBinding;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class a extends androidx.constraintlayout.widget.ConstraintLayout {
    private final com.tongdaxing.erban.databinding.LayoutMicApplyTipsBinding a;

    public a(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p0 = LayoutInflater.from(p0);
        LayoutMicApplyTipsBinding p0 = LayoutMicApplyTipsBinding.inflate(p0, this, 1);
        t.e(p0, "inflate(...)");
        this.a = p0;
    }

    public a(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public final void setupMicApplyTipsView(String p0) {
        h.h(this.a.ivAvatar, p0, 0, 0, 0, 14, 0);
    }

}