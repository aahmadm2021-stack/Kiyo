package com.kiyo.mobile.ui.widget;

import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.databinding.LayoutWidgetSexBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class UserSexView extends androidx.constraintlayout.widget.ConstraintLayout {
    private com.tongdaxing.erban.databinding.LayoutWidgetSexBinding a;

    public UserSexView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        super(p0, p1);
        LayoutInflater p0 = LayoutInflater.from(p0);
        LayoutWidgetSexBinding p0 = LayoutWidgetSexBinding.inflate(p0, this, 1);
        t.e(p0, "inflate(...)");
        this.a = p0;
    }

    public final com.tongdaxing.erban.databinding.LayoutWidgetSexBinding getViewBinding() {
        return this.a;
    }

    public final void k(int p0, int p1) {
        if (p0 == 1) {
        } else {
        }
        c.o(this.a.dtMaleBg, 0);
        if (p0 == 2) {
        }
        c.o(this.a.dtFemaleBg, 1);
        if (p0 == 1) {
        } else {
        }
        this.a.ivGender.setImageResource(R.mipmap.ic_user_info_female);
        String p1 = String.valueOf(p1);
        this.a.tvAge.setText(p1);
    }

    public final void setViewBinding(com.tongdaxing.erban.databinding.LayoutWidgetSexBinding p0) {
        t.f(p0, "<set-?>");
        this.a = p0;
    }

}