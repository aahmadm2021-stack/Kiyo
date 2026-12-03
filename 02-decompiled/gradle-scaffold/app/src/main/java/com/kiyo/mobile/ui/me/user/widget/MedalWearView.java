package com.kiyo.mobile.ui.me.user.widget;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tongdaxing.erban.databinding.LayoutWidgetMedalWearBinding;
import com.tongdaxing.xchat_core.bean.user.MedalInfo;
import com.tongdaxing.xchat_core.bean.user.MedalPit;
import h9.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.s;
import kotlin.jvm.internal.t;
import kotlin.ranges.l;

// Source file: SourceFile
public final class MedalWearView extends androidx.constraintlayout.widget.ConstraintLayout {
    private boolean a;
    private final java.util.ArrayList b;
    private final java.util.ArrayList c;
    private final com.tongdaxing.erban.databinding.LayoutWidgetMedalWearBinding d;

    public MedalWearView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public MedalWearView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        ArrayList p1 = new ArrayList();
        this.b = p1;
        ArrayList p1 = new ArrayList();
        this.c = p1;
        LayoutInflater p0 = LayoutInflater.from(p0);
        LayoutWidgetMedalWearBinding p0 = LayoutWidgetMedalWearBinding.inflate(p0, this, 1);
        t.e(p0, "inflate(...)");
        this.d = p0;
    }

    public MedalWearView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public final void k(int p0, int p1) {
        if (p0 <= p1) {
            switch (p0) {
                case 0: /* branch -> @0x34 */ break;
                case 1: /* branch -> @0x2f */ break;
                case 2: /* branch -> @0x2a */ break;
                case 3: /* branch -> @0x25 */ break;
                case 4: /* branch -> @0x20 */ break;
                case 5: /* branch -> @0x1b */ break;
                case 6: /* branch -> @0x16 */ break;
                case 7: /* branch -> @0x11 */ break;
                case 8: /* branch -> @0xc */ break;
                case 9: /* branch -> @0x7 */ break;
            }
            if (this.d.v1 != 0) {
                Object v1 = s.O(this.c, p0);
                Object v2 = s.O(this.b, p0);
                this.d.v1.l(((MedalPit) v1), ((MedalInfo) v2), this.a);
            }
            if (p0 != p1) {
                // loop back -> :goto_2
            }
        }
        return;
    }

    public final void l(boolean p0) {
        this.a = p0;
        int p0 = this.c.size();
        this.k(0, p0);
    }

    protected void onDetachedFromWindow() {
        this.onDetachedFromWindow();
        int v0 = this.c.size();
        if (v0 >= 0) {
            switch (0) {
                case 0: /* branch -> @0x3e */ break;
                case 1: /* branch -> @0x39 */ break;
                case 2: /* branch -> @0x34 */ break;
                case 3: /* branch -> @0x2f */ break;
                case 4: /* branch -> @0x2a */ break;
                case 5: /* branch -> @0x25 */ break;
                case 6: /* branch -> @0x20 */ break;
                case 7: /* branch -> @0x1b */ break;
                case 8: /* branch -> @0x16 */ break;
                case 9: /* branch -> @0x11 */ break;
            }
            if (this.d.v1 != 0) {
                this.d.v1.k();
            }
            if (0 != v0) {
                // loop back -> :goto_c
            }
        }
        return;
    }

    public final void setAvatar(String p0) {
        h.h(this.d.head, p0, 1, 0, 0, 12, 0);
    }

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/user/MedalPit;>;)V
    public final void setMedalPits(java.util.List p0) {
        t.f(p0, "list");
        this.c.clear();
        this.c.addAll(((Collection) p0));
        int p0 = this.c.size();
        this.k(0, p0);
    }

    // Signature: (Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/user/MedalInfo;>;)V
    public final void setWearMedals(java.util.List p0) {
        t.f(p0, "list");
        int v0 = this.b.size();
        int v1 = p0.size();
        int v0 = l.c(v0, v1);
        this.b.clear();
        this.b.addAll(((Collection) p0));
        this.k(0, v0);
    }

}