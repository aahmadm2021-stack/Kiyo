package com.kiyo.mobile.ui.me.user.widget;

import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kiyo.mobile.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.databinding.ItemWidgetMedalWearBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.bean.user.MedalInfo;
import com.tongdaxing.xchat_core.bean.user.MedalPit;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import h9.h;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class MedalWearItemView extends androidx.constraintlayout.widget.ConstraintLayout {
    private final com.tongdaxing.erban.databinding.ItemWidgetMedalWearBinding a;

    public MedalWearItemView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public MedalWearItemView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p0 = LayoutInflater.from(p0);
        ItemWidgetMedalWearBinding p0 = ItemWidgetMedalWearBinding.inflate(p0, this, 1);
        t.e(p0, "inflate(...)");
        this.a = p0;
    }

    public MedalWearItemView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public final void k() {
        SVGAExtKt.loadValue(this.a.ivWearMedal, 0, 0);
    }

    public final void l(com.tongdaxing.xchat_core.bean.user.MedalPit p0, com.tongdaxing.xchat_core.bean.user.MedalInfo p1, boolean p2) {
        if (p0 == 0) {
            return;
        }
        boolean p2 = p0.getLock();
        if (p2 != 0) {
            c.n(this.a.ivWearState);
            c.j(this.a.ivWearMedal);
            this.a.ivWearState.setImageResource(R.mipmap.ic_wear_medal_lock_bg);
            c.n(this.a.ivLock);
            int p0 = p0.getImageResId();
            this.a.ivLock.setImageResource(p0);
            return;
        }
        c.i(this.a.ivLock);
        if (this.a.ivLock != 0) {
            c.i(this.a.ivWearState);
            c.n(this.a.ivWearMedal);
            String p0 = this.a.ivLock.getVggUrl();
            if (p0 != 0) {
                int p0 = p0.length();
                if (p0 == 0) {
                } else {
                } else {
                }
                if (1 == 0) {
                    List v1 = this.a.ivLock.getMedalCustomize();
                    String v2 = this.a.ivLock.getDecryptVggUrl();
                    SVGAExtKt.loadValueWithDynamic$default(this.a.ivWearMedal, v1, v2, 1, 0, 8, 0);
                } else {
                    this.a.ivWearMedal.B();
                    this.a.ivWearMedal.clearAnimation();
                    this.a.ivWearMedal.setTag(0);
                    String p1 = this.a.ivLock.getUrl();
                    h.P(this.a.ivWearMedal, p1, 0, 2, 0);
                }
                return;
                c.j(this.a.ivWearMedal);
                c.n(this.a.ivWearState);
                this.a.ivWearState.setImageResource(R.mipmap.ic_wear_medal_empty_bg);
            }
        }
    }

}