package com.kiyo.mobile.room.avroom.widget.msg;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.a;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import e8.a;
import f8.a;
import h8.c;
import java.util.List;

// Source file: SourceFile
public class m extends e8.a {
    private final java.util.List b;
    private com.kiyo.mobile.room.avroom.widget.msg.m$b c;

    public m(java.util.List p0) {
        super();
        this.b = p0;
    }

    public static void h(com.kiyo.mobile.room.avroom.widget.msg.m p0, int p1, android.view.View p2) {
        p0.i(p1, p2);
    }

    private void i(int p0, android.view.View p1) {
        if (this.c != 0) {
            this.c.a(p0);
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
        Resources v1 = p0.getResources();
        int v1 = v1.getDimensionPixelSize(R.dimen.dp_2);
        v0.setLineHeight(((float) v1));
        Resources v1 = p0.getResources();
        int v1 = v1.getDimensionPixelSize(R.dimen.dp_2);
        v0.setRoundRadius(((float) v1));
        Resources v1 = p0.getResources();
        int v1 = v1.getDimensionPixelSize(R.dimen.dp_7);
        v0.setLineWidth(((float) v1));
        int v3 = a.getColor(p0, R.color.white);
        Integer v3 = Integer.valueOf(v3);
        new Integer[][1][0] = v3;
        v0.setColors(new Integer[][1]);
        FrameLayout$LayoutParams v1 = new FrameLayout$LayoutParams(-1, -1);
        Resources p0 = p0.getResources();
        int p0 = p0.getDimensionPixelSize(R.dimen.dp_2);
        v1.topMargin = p0;
        v0.setLayoutParams(v1);
        return v0;
    }

    public e8.d c(android.content.Context p0, int p1) {
        c v0 = new c(p0);
        TextView v1 = new TextView(p0);
        v1.setGravity(17);
        v1.setTextSize(1096810496);
        int v3 = a.getColor(p0, R.color.white);
        v1.setTextColor(v3);
        Typeface v3 = Typeface.defaultFromStyle(1);
        v1.setTypeface(v3);
        Object v3 = this.b.get(p1);
        String v3 = ((TabInfo) v3).getName();
        v1.setText(v3);
        FrameLayout$LayoutParams v3 = new FrameLayout$LayoutParams(-1, -1);
        v3.gravity = 17;
        Resources v2 = p0.getResources();
        int v2 = v2.getDimensionPixelSize(R.dimen.dp_12);
        v3.setMarginEnd(v2);
        v3.setMarginStart(v2);
        v0.e(v1, v3);
        l v2 = new l(this, p1);
        v0.setOnClickListener(v2);
        m$a p1 = new m$a(this, v1, p0);
        v0.setOnPagerTitleChangeListener(p1);
        return v0;
    }

    public void j(com.kiyo.mobile.room.avroom.widget.msg.m$b p0) {
        this.c = p0;
    }

    // === Inner / Anonymous Class: m$a ===
    // Source file: SourceFile
    class m$a implements h8.c$b {
        final android.widget.TextView a;
        final android.content.Context b;
        final com.kiyo.mobile.room.avroom.widget.msg.m c;

        m$a(com.kiyo.mobile.room.avroom.widget.msg.m p0, android.widget.TextView p1, android.content.Context p2) {
            this.c = p0;
            this.a = p1;
            this.b = p2;
            super();
        }

        public void a(int p0, int p1) {
            LogUtil.d("onDeselected");
            int p1 = a.getColor(this.b, R.color.white_alpha_50);
            this.a.setTextColor(p1);
        }

        public void b(int p0, int p1, float p2, boolean p3) {
            return;
        }

        public void c(int p0, int p1) {
            LogUtil.d("onSelected");
            int p1 = a.getColor(this.b, R.color.white);
            this.a.setTextColor(p1);
        }

        public void d(int p0, int p1, float p2, boolean p3) {
            return;
        }

    }

    // === Inner / Anonymous Class: m$b ===
    // Source file: SourceFile
    public abstract interface m$b {
        public abstract void a(int p0);

    }
}
