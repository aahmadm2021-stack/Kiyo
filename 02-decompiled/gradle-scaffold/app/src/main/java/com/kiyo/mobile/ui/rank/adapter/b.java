package com.kiyo.mobile.ui.rank.adapter;

import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import e8.a;
import h8.c;
import java.util.List;

// Source file: SourceFile
public class b extends e8.a {
    private android.content.Context b;
    private java.util.List c;
    private com.kiyo.mobile.ui.rank.adapter.b$b d;

    public b(android.content.Context p0, java.util.List p1) {
        super();
        this.b = p0;
        this.c = p1;
    }

    public static void h(com.kiyo.mobile.ui.rank.adapter.b p0, int p1, android.view.View p2) {
        p0.i(p1, p2);
    }

    private void i(int p0, android.view.View p1) {
        if (this.d != 0) {
            this.d.a(p0);
        }
    }

    public int a() {
        if (this.c == 0) {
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
        v0.setContentView(R.layout.indicator_ranking_item);
        View p0 = v0.findViewById(R.id.indicator_title_tv);
        View v1 = v0.findViewById(R.id.indicator_line_view);
        Object v2 = this.c.get(p1);
        String v2 = ((TabInfo) v2).getName();
        ((TextView) p0).setText(v2);
        b$a v2 = new b$a(this, v1, ((TextView) p0));
        v0.setOnPagerTitleChangeListener(v2);
        a p0 = new a(this, p1);
        v0.setOnClickListener(p0);
        return v0;
    }

    public void j(com.kiyo.mobile.ui.rank.adapter.b$b p0) {
        this.d = p0;
    }

    // === Inner / Anonymous Class: b$a ===
    // Source file: SourceFile
    class b$a implements h8.c$b {
        final android.view.View a;
        final android.widget.TextView b;
        final com.kiyo.mobile.ui.rank.adapter.b c;

        b$a(com.kiyo.mobile.ui.rank.adapter.b p0, android.view.View p1, android.widget.TextView p2) {
            this.c = p0;
            this.a = p1;
            this.b = p2;
            super();
        }

        public void a(int p0, int p1) {
            this.a.setVisibility(4);
            Typeface p1 = Typeface.defaultFromStyle(0);
            this.b.setTypeface(p1);
        }

        public void b(int p0, int p1, float p2, boolean p3) {
            return;
        }

        public void c(int p0, int p1) {
            this.a.setVisibility(0);
            Typeface p1 = Typeface.defaultFromStyle(1);
            this.b.setTypeface(p1);
        }

        public void d(int p0, int p1, float p2, boolean p3) {
            return;
        }

    }

    // === Inner / Anonymous Class: b$b ===
    // Source file: SourceFile
    public abstract interface b$b {
        public abstract void a(int p0);

    }
}
