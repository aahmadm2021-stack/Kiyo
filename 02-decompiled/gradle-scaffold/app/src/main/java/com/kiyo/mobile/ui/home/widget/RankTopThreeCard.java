package com.kiyo.mobile.ui.home.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import c9.a;
import com.juxiao.androidx.international.utils.f;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.databinding.LayoutRankTopThreeCardViewBinding;
import h9.h;
import java.util.Collection;
import kotlin.collections.s;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class RankTopThreeCard extends androidx.constraintlayout.widget.ConstraintLayout {
    private com.tongdaxing.erban.databinding.LayoutRankTopThreeCardViewBinding a;

    public RankTopThreeCard(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        super(p0, p1);
        LayoutInflater v0 = LayoutInflater.from(p0);
        LayoutRankTopThreeCardViewBinding v0 = LayoutRankTopThreeCardViewBinding.inflate(v0, this, 1);
        t.e(v0, "inflate(...)");
        this.a = v0;
        TypedArray p1 = p0.obtainStyledAttributes(p1, a.b2);
        t.e(p1, "obtainStyledAttributes(...)");
        String v0 = p1.getString(4);
        int v2 = p1.getResourceId(3, -1);
        int v4 = p1.getResourceId(0, -1);
        int v1 = p1.getResourceId(1, -1);
        int v5 = p1.getResourceId(2, -1);
        p1.recycle();
        this.a.tv.setText(v0);
        if (v2 != -1) {
            this.a.ivBg.setImageResource(v2);
            boolean p0 = f.a(p0);
            if (p0 != 0) {
                this.a.ivBg.setScaleX(-1082130432);
            }
        }
        if (v4 != -1) {
            this.a.ivCrown1.setImageResource(v4);
        }
        if (v1 != -1) {
            this.a.ivCrown2.setImageResource(v1);
        }
        if (v5 != -1) {
            this.a.ivCrown3.setImageResource(v5);
        }
        if (v2 == R.mipmap.icon_wr_bg) {
            ViewGroup$LayoutParams p0 = this.a.ivCrown1.getLayoutParams();
            Resources p1 = this.getResources();
            int p1 = p1.getDimensionPixelSize(R.dimen.dp_39);
            p0.width = p1;
            Resources p1 = this.getResources();
            int p1 = p1.getDimensionPixelSize(R.dimen.dp_37);
            p0.height = p1;
            ViewGroup$LayoutParams p0 = this.a.ivCrown2.getLayoutParams();
            Resources p1 = this.getResources();
            int p1 = p1.getDimensionPixelSize(R.dimen.dp_35);
            p0.width = p1;
            Resources p1 = this.getResources();
            int p1 = p1.getDimensionPixelSize(R.dimen.dp_31);
            p0.height = p1;
            ViewGroup$LayoutParams p0 = this.a.ivCrown3.getLayoutParams();
            Resources p1 = this.getResources();
            int p1 = p1.getDimensionPixelSize(R.dimen.dp_35);
            p0.width = p1;
            Resources p1 = this.getResources();
            int p1 = p1.getDimensionPixelSize(R.dimen.dp_31);
            p0.height = p1;
            this.invalidate();
        }
    }

    public final com.tongdaxing.erban.databinding.LayoutRankTopThreeCardViewBinding getBinding() {
        return this.a;
    }

    public final void k(java.util.List p0) {
        if (((Collection) p0) != 0) {
            boolean v0 = ((Collection) p0).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                return;
            }
            Object v0 = s.O(p0, 0);
            h.h(this.a.iv1, ((String) v0), 1, 0, 0, 12, 0);
            Object v0 = s.O(p0, 1);
            h.h(this.a.iv2, ((String) v0), 1, 0, 0, 12, 0);
            Object p0 = s.O(p0, 2);
            h.h(this.a.iv3, ((String) p0), 1, 0, 0, 12, 0);
        }
    }

    public final void setBinding(com.tongdaxing.erban.databinding.LayoutRankTopThreeCardViewBinding p0) {
        t.f(p0, "<set-?>");
        this.a = p0;
    }

}