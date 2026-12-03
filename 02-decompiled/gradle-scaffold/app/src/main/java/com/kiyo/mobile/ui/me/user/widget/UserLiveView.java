package com.kiyo.mobile.ui.me.user.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.databinding.LayoutWidgetUserLiveBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class UserLiveView extends androidx.cardview.widget.CardView {
    private final com.tongdaxing.erban.databinding.LayoutWidgetUserLiveBinding a;

    public UserLiveView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public UserLiveView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p1 = LayoutInflater.from(p0);
        LayoutWidgetUserLiveBinding p1 = LayoutWidgetUserLiveBinding.inflate(p1, this, 1);
        t.e(p1, "inflate(...)");
        this.a = p1;
        int p1 = DisplayUtils.dip2px(p0, 1084227584);
        this.setCardElevation(((float) p1));
        int p0 = DisplayUtils.dip2px(p0, 1101004800);
        this.setRadius(((float) p0));
    }

    public UserLiveView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    protected void onDetachedFromWindow() {
        this.a.ivWave.setImageDrawable(0);
        this.onDetachedFromWindow();
    }

    public final void setupUserLiveView(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        if (p0 == 0) {
            c.i(this);
            this.a.ivWave.setImageDrawable(0);
            return;
        }
        boolean p0 = this.a.ivWave.isRoomOpenFlag();
        if (p0 != 0) {
            Integer v0 = Integer.valueOf(R.mipmap.ic_wave);
            h.k(this.a.ivWave, v0);
        } else {
            this.a.ivWave.setImageDrawable(v0);
        }
        this.setVisibility(8);
    }

}