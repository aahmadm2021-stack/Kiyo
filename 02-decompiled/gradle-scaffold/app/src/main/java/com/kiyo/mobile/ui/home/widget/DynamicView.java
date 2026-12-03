package com.kiyo.mobile.ui.home.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.a;
import c9.a;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.databinding.LayoutWidgetDynamicViewBinding;
import com.tongdaxing.xchat_core.manager.svg.SVGAParserManager;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class DynamicView extends androidx.constraintlayout.widget.ConstraintLayout {
    private int a;
    private int b;
    private final com.tongdaxing.erban.databinding.LayoutWidgetDynamicViewBinding c;

    public DynamicView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public DynamicView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p2 = LayoutInflater.from(p0);
        LayoutWidgetDynamicViewBinding p2 = LayoutWidgetDynamicViewBinding.inflate(p2, this, 1);
        t.e(p2, "inflate(...)");
        this.c = p2;
        TypedArray p1 = p0.obtainStyledAttributes(p1, a.f0);
        t.e(p1, "obtainStyledAttributes(...)");
        int v1 = p1.getResourceId(0, -1);
        this.b = v1;
        int p0 = a.getColor(p0, R.color.white);
        int p0 = p1.getColor(1, p0);
        this.a = p0;
        p1.recycle();
        if (this.b != -1) {
        } else {
        }
        this.setBackgroundResource(R.drawable.shape_white_r_8);
        p2.tvContent.setTextColor(this.a);
    }

    public DynamicView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static final com.tongdaxing.erban.databinding.LayoutWidgetDynamicViewBinding k(com.kiyo.mobile.ui.home.widget.DynamicView p0) {
        return p0.c;
    }

    public final void setupDynamicView(boolean p0) {
        if (p0 == 0) {
            this.setVisibility(8);
            this.c.tvContent.setText("");
            this.c.svgaWave.B();
            StringBuilder v0 = new StringBuilder();
            v0.append("setupDynamicView -- roomOpenFlag status : ");
            v0.append(p0);
            v0.append(".");
            String p0 = v0.toString();
            LogUtil.d("DynamicView", p0);
            return;
        }
        this.setVisibility(0);
        Context v0 = this.getContext();
        String v0 = v0.getString(R.string.rank_on_live);
        this.c.tvContent.setText(v0);
        Drawable p0 = this.c.svgaWave.getDrawable();
        if (p0 != 0) {
            boolean p0 = this.c.svgaWave.n();
            if (p0 == 0) {
                this.c.svgaWave.w();
                DynamicView$a p0 = new DynamicView$a(this);
                SVGAParserManager.decodeFromAssets$default("onlineState/microredwave.svga", p0, 0, 4, 0);
            }
        }
    }

    // === Inner / Anonymous Class: DynamicView$a ===
    // Source file: SourceFile
    public final class DynamicView$a implements com.opensource.svgaplayer.SVGAParser$c {
        final com.kiyo.mobile.ui.home.widget.DynamicView a;

        DynamicView$a(com.kiyo.mobile.ui.home.widget.DynamicView p0) {
            this.a = p0;
            super();
        }

        public void onComplete(com.opensource.svgaplayer.SVGAVideoEntity p0) {
            t.f(p0, "videoItem");
            LayoutWidgetDynamicViewBinding v0 = DynamicView.k(this.a);
            v0.svgaWave.setVideoItem(p0);
            LayoutWidgetDynamicViewBinding p0 = DynamicView.k(this.a);
            boolean p0 = p0.svgaWave.n();
            if (p0 == 0) {
                LayoutWidgetDynamicViewBinding p0 = DynamicView.k(this.a);
                p0.svgaWave.w();
            }
        }

        public void onError() {
            LogUtil.d("DynamicView", "setupDynamicView -- error");
        }

    }
}
