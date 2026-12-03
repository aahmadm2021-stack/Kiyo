package com.kiyo.mobile.ui.widget.tab;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.a;
import c9.a;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.databinding.LayoutWidgetTabItemBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class TabItemView extends androidx.constraintlayout.widget.ConstraintLayout {
    private int a;
    private int b;
    private int c;
    private int d;
    private String e;
    private int f;
    private final com.tongdaxing.erban.databinding.LayoutWidgetTabItemBinding g;

    public TabItemView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public TabItemView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        this.e = "";
        LayoutInflater p2 = LayoutInflater.from(p0);
        LayoutWidgetTabItemBinding p2 = LayoutWidgetTabItemBinding.inflate(p2, this, 1);
        t.e(p2, "inflate(...)");
        this.g = p2;
        TypedArray p1 = p0.obtainStyledAttributes(p1, a.F2);
        t.e(p1, "obtainStyledAttributes(...)");
        int v1 = p1.getResourceId(0, R.mipmap.icon_main_home_normal);
        this.a = v1;
        int v1 = p1.getResourceId(1, R.mipmap.icon_main_home_select);
        this.b = v1;
        int v3 = a.getColor(p0, R.color.color_333333);
        int v3 = p1.getColor(3, v3);
        this.c = v3;
        int v1 = a.getColor(p0, R.color.color_333333);
        int v1 = p1.getColor(4, v1);
        this.d = v1;
        String v1 = p1.getString(2);
        if (v1 == 0) {
            String v1 = p0.getString(R.string.empty);
        }
        this.e = v1;
        int p0 = p1.getInt(6, 0);
        this.f = p0;
        p1.recycle();
        if (this.e != 0) {
            int p1 = this.e.length();
            if (p1 == 0) {
            } else {
            } else {
            }
            c.o(p2.tvTabTitle, (1 ^ 1));
            this.k(0);
        }
    }

    public TabItemView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public final void k(boolean p0) {
        if (p0 != 0) {
        } else {
        }
        this.g.tvTabTitle.setTextColor(this.c);
        if (p0 != 0) {
        } else {
        }
        this.g.ivTabIcon.setImageResource(this.a);
    }

    public final void setTipCount(int p0) {
        if (p0 == 0) {
            c.i(this.g.tvMsgCount);
        } else {
            if (1 <= this.g.tvMsgCount) {
                if (this.g.tvMsgCount < 100) {
                }
            }
            if (1 != 0) {
                c.n(this.g.tvMsgCount);
                String p0 = String.valueOf(this.g.tvMsgCount);
                this.g.tvMsgCount.setText(p0);
            } else {
                c.n(this.g.tvMsgCount);
                this.g.tvMsgCount.setText("99+");
            }
        }
    }

    public final void setTipState(boolean p0) {
        c.o(this.g.tvMsgTip, p0);
    }

}