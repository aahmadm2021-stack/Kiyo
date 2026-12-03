package com.kiyo.mobile.ui.me.user.adapter;

import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import c8.a;
import com.blankj.utilcode.util.g;
import com.kiyo.mobile.R;
import com.kiyo.mobile.ui.widget.GradientTextView;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import e8.a;
import h8.c;
import java.util.ArrayList;
import java.util.List;

// Source file: SourceFile
public class c extends e8.a {
    private final java.util.List b;
    private final java.util.List c;
    private com.kiyo.mobile.ui.me.user.adapter.c$b d;

    public c(java.util.List p0) {
        super();
        this.b = p0;
        ArrayList p0 = new ArrayList();
        this.c = p0;
        p0.clear();
    }

    public static void h(com.kiyo.mobile.ui.me.user.adapter.c p0, int p1, android.view.View p2) {
        p0.i(p1, p2);
    }

    private void i(int p0, android.view.View p1) {
        if (this.d != 0) {
            this.d.a(p0);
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
        return 0;
    }

    public e8.d c(android.content.Context p0, int p1) {
        c v0 = new c(p0);
        v0.setContentView(R.layout.medal_home_indicator);
        View p0 = v0.findViewById(R.id.tv_name_ind);
        View v1 = v0.findViewById(R.id.view_ind);
        Object v2 = this.b.get(p1);
        String v2 = ((TabInfo) v2).getName();
        ((GradientTextView) p0).setText(v2);
        c$a v2 = new c$a(this, ((GradientTextView) p0), v1);
        v0.setOnPagerTitleChangeListener(v2);
        View p0 = v0.findViewById(R.id.indicator_bg_ll);
        b v1 = new b(this, p1);
        p0.setOnClickListener(v1);
        this.c.add(v0);
        return v0;
    }

    public void j(com.kiyo.mobile.ui.me.user.adapter.c$b p0) {
        this.d = p0;
    }

    // === Inner / Anonymous Class: c$a ===
    // Source file: SourceFile
    class c$a implements h8.c$b {
        final com.kiyo.mobile.ui.widget.GradientTextView a;
        final android.view.View b;
        final com.kiyo.mobile.ui.me.user.adapter.c c;

        c$a(com.kiyo.mobile.ui.me.user.adapter.c p0, com.kiyo.mobile.ui.widget.GradientTextView p1, android.view.View p2) {
            this.c = p0;
            this.a = p1;
            this.b = p2;
            super();
        }

        public void a(int p0, int p1) {
            Typeface p1 = Typeface.defaultFromStyle(0);
            this.a.setTypeface(p1);
            this.b.setVisibility(4);
            this.a.setTextSize(2, 1099956224);
        }

        public void b(int p0, int p1, float p2, boolean p3) {
            int p1 = g.a(R.color.color_FFCCCCCC);
            int p3 = g.a(R.color.color_FFFFEED1);
            int p1 = a.a(p2, p1, p3);
            int p0 = g.a(R.color.color_FFCCCCCC);
            int p3 = g.a(R.color.color_FFCBA068);
            int p0 = a.a(p2, p0, p3);
            this.a.h(p1, p0);
        }

        public void c(int p0, int p1) {
            Typeface p1 = Typeface.defaultFromStyle(1);
            this.a.setTypeface(p1);
            this.b.setVisibility(0);
            this.a.setTextSize(2, 1101004800);
        }

        public void d(int p0, int p1, float p2, boolean p3) {
            int p0 = g.a(R.color.color_FFFFEED1);
            int p3 = g.a(R.color.color_FFCCCCCC);
            int p0 = a.a(p2, p0, p3);
            int p3 = g.a(R.color.color_FFCBA068);
            int p1 = g.a(R.color.color_FFCCCCCC);
            int p1 = a.a(p2, p3, p1);
            this.a.h(p0, p1);
        }

    }

    // === Inner / Anonymous Class: c$b ===
    // Source file: SourceFile
    public abstract interface c$b {
        public abstract void a(int p0);

    }
}
