package com.kiyo.mobile.ui.home.adpater;

import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.a;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import e8.a;
import f8.a;
import h8.d;
import java.util.List;
import x7.b;

// Source file: SourceFile
public class c extends e8.a {
    private final java.util.List b;
    private final int c;
    private float d;
    private int e;
    private int f;
    private int g;
    private float h;
    private float i;
    private float j;
    private int k;
    private android.graphics.Typeface l;
    private com.kiyo.mobile.ui.home.adpater.c$a m;

    public c(java.util.List p0) {
        super();
        this.d = 1092616192;
        this.e = R.color.color_999999;
        this.f = R.color.color_1A1A1A;
        this.g = R.color.mm_theme;
        this.h = 1104674816;
        this.i = 1075838976;
        this.j = 1063675494;
        this.k = 16;
        this.l = Typeface.DEFAULT;
        this.b = p0;
        this.c = 0;
    }

    public static void h(com.kiyo.mobile.ui.home.adpater.c p0, int p1, android.view.View p2) {
        p0.i(p1, p2);
    }

    private void i(int p0, android.view.View p1) {
        if (this.m != 0) {
            this.m.a(p0);
        }
    }

    public int a() {
        if (this.b == 0) {
        } else {
            int v0 = 0.size();
        }
        return v0;
    }

    public e8.c b(android.content.Context p0) {
        a v0 = new a(p0);
        v0.setMode(2);
        int v1 = DisplayUtils.dip2px(p0, this.i);
        v0.setLineHeight(((float) v1));
        int v1 = DisplayUtils.dip2px(p0, (this.i / 1073741824));
        v0.setRoundRadius(((float) v1));
        int v1 = DisplayUtils.dip2px(p0, this.h);
        v0.setLineWidth(((float) v1));
        int p0 = a.getColor(p0, this.g);
        Integer p0 = Integer.valueOf(p0);
        new Integer[][1][0] = p0;
        v0.setColors(new Integer[][1]);
        FrameLayout$LayoutParams p0 = new FrameLayout$LayoutParams(-1, -1);
        p0.bottomMargin = this.c;
        v0.setLayoutParams(p0);
        return v0;
    }

    public e8.d c(android.content.Context p0, int p1) {
        b v0 = new b(p0, this.d);
        int v1 = a.getColor(p0, this.e);
        v0.setNormalColor(v1);
        int p0 = a.getColor(p0, this.f);
        v0.setSelectedColor(p0);
        v0.setTextSize(1, ((float) this.k));
        v0.setTypeface(this.l);
        v0.setMinScale(this.j);
        Object p0 = this.b.get(p1);
        String p0 = ((TabInfo) p0).getName();
        v0.setText(p0);
        b p0 = new b(this, p1);
        v0.setOnClickListener(p0);
        return v0;
    }

    public void j(int p0) {
        this.g = p0;
    }

    public void k(float p0) {
        this.d = p0;
    }

    public void l(float p0) {
        this.i = p0;
    }

    public void m(float p0) {
        this.h = p0;
    }

    public void n(float p0) {
        this.j = p0;
    }

    public void o(int p0) {
        this.e = p0;
    }

    public void p(com.kiyo.mobile.ui.home.adpater.c$a p0) {
        this.m = p0;
    }

    public void q(int p0) {
        this.f = p0;
    }

    public void r(int p0) {
        this.k = p0;
    }

    public void s(android.graphics.Typeface p0) {
        this.l = p0;
    }

    // === Inner / Anonymous Class: c$a ===
    // Source file: SourceFile
    public abstract interface c$a {
        public abstract void a(int p0);

    }
}
