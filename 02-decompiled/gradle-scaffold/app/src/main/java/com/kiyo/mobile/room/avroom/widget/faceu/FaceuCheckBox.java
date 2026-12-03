package com.kiyo.mobile.room.avroom.widget.faceu;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import c9.a;
import com.hi.dhl.binding.databind.ViewGroupDataBinding;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.databinding.CheckboxFaceuBinding;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.j;
import kotlin.reflect.l;
import p0.a;

// Source file: SourceFile
public final class FaceuCheckBox extends androidx.constraintlayout.widget.ConstraintLayout {
    static final kotlin.reflect.j[] e;
    private boolean a;
    private android.graphics.drawable.Drawable b;
    private String c;
    private final com.hi.dhl.binding.databind.ViewGroupDataBinding d;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(FaceuCheckBox.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/CheckboxFaceuBinding;", 0);
        l v1 = w.h(v1);
        new j[][1][0] = v1;
        FaceuCheckBox.e = new j[][1];
    }

    public FaceuCheckBox(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public FaceuCheckBox(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        this.c = "";
        Context v1 = this.getContext();
        LayoutInflater v4 = LayoutInflater.from(v1);
        t.e(v4, "from(getContext())");
        new ViewGroupDataBinding().<init>(CheckboxFaceuBinding.class, R.layout.checkbox_faceu, v4, 0, 0, 24, 0);
        this.d = new ViewGroupDataBinding();
        TypedArray p0 = p0.obtainStyledAttributes(p1, a.i0, p2, 0);
        t.e(p0, "obtainStyledAttributes(...)");
        Drawable p1 = p0.getDrawable(1);
        this.b = p1;
        String p1 = p0.getString(2);
        this.c = p1;
        CheckboxFaceuBinding p1 = this.get_binding();
        p1.checkBoxSrcIv.setImageDrawable(this.b);
        CheckboxFaceuBinding p1 = this.get_binding();
        if (this.c != 0) {
        }
        p1.checkBoxNameTv.setText(this.c);
        p0.recycle();
    }

    public FaceuCheckBox(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    private final com.tongdaxing.erban.databinding.CheckboxFaceuBinding get_binding() {
        a v0 = this.d.e(this, FaceuCheckBox.e[0]);
        return ((CheckboxFaceuBinding) v0);
    }

    public final void setCheck(boolean p0) {
        this.a = p0;
        if (p0 != 0) {
            CheckboxFaceuBinding p0 = this.get_binding();
            p0.checkBoxSelectIv.setImageResource(R.mipmap.icon_beauty_select);
        } else {
            CheckboxFaceuBinding p0 = this.get_binding();
            p0.checkBoxSelectIv.setImageDrawable(0);
        }
    }

}