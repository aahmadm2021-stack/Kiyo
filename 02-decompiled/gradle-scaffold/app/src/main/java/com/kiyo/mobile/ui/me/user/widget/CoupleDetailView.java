package com.kiyo.mobile.ui.me.user.widget;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.databinding.LayoutWidgetCoupleDetailBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import h9.h;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;

// Source file: SourceFile
public final class CoupleDetailView extends androidx.constraintlayout.widget.ConstraintLayout {
    static final kotlin.reflect.j[] c;
    private final com.tongdaxing.erban.libcommon.ext.n a;
    private final com.tongdaxing.erban.databinding.LayoutWidgetCoupleDetailBinding b;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(CoupleDetailView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/ui/me/user/widget/CoupleDetailViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        CoupleDetailView.c = new j[][1];
    }

    public CoupleDetailView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public CoupleDetailView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        n p1 = new n();
        this.a = p1;
        LayoutInflater p0 = LayoutInflater.from(p0);
        LayoutWidgetCoupleDetailBinding p0 = LayoutWidgetCoupleDetailBinding.inflate(p0, this, 1);
        t.e(p0, "inflate(...)");
        this.b = p0;
        CoupleDetailView$1 p1 = new CoupleDetailView$1(this);
        c.l(p0.ivCoupleAvatar, p1);
    }

    public CoupleDetailView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    private final com.kiyo.mobile.ui.me.user.widget.a get_delegate() {
        Object v0 = this.a.a(this, CoupleDetailView.c[0]);
        return ((a) v0);
    }

    public static final com.kiyo.mobile.ui.me.user.widget.a k(com.kiyo.mobile.ui.me.user.widget.CoupleDetailView p0) {
        a p0 = p0.get_delegate();
        return p0;
    }

    private final void set_delegate(com.kiyo.mobile.ui.me.user.widget.a p0) {
        this.a.b(this, CoupleDetailView.c[0], p0);
    }

    public final void l(com.kiyo.mobile.ui.me.user.widget.a p0) {
        this.set_delegate(p0);
    }

    protected void onDetachedFromWindow() {
        f.g(this.b.ivCoupleAvatar);
        f.g(this.b.ivOwnerAvatar);
        this.onDetachedFromWindow();
    }

    public final void setupCoupleDetailView(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        if (p0 == 0) {
            this.setVisibility(8);
            return;
        }
        String v3 = p0.getAvatar();
        if (v3 != 0) {
            int v6 = p0.getGender();
            h.h(this.b.ivOwnerAvatar, v3, 1, 0, v6, 4, 0);
            int v3 = p0.getGender();
            if (v3 == 2) {
            } else {
            }
            this.b.ivOwnerHeadwear.setImageResource(R.drawable.bg_user_info_couple_2);
        } else {
            Integer v3 = Integer.valueOf(R.drawable.bg_user_info_couple_empty);
            h.t(this.b.ivOwnerAvatar, v3);
        }
        String v2 = p0.getCpAvatar();
        boolean v2 = StringUtils.isEmpty(v2);
        if (v2 != 0) {
            AvRoomDataManager v2 = AvRoomDataManager.get();
            long v4 = p0.getUid();
            boolean v2 = v2.isOwner(v4, 0);
            if (v2 != 0) {
                Integer v2 = Integer.valueOf(R.drawable.bg_user_info_couple_empty);
                h.t(this.b.ivCoupleAvatar, v2);
            } else {
                f.g(this.b.ivCoupleAvatar);
                String v13 = p0.getCpAvatar();
                int v16 = p0.getCpGender();
                h.h(this.b.ivCoupleAvatar, v13, 1, 0, v16, 4, 0);
                int v2 = p0.getCpGender();
                if (v2 == 2) {
                } else {
                }
                this.b.ivCoupleHeadwear.setImageResource(R.drawable.bg_user_info_couple_2);
                // loop back -> :goto_69
            }
            this.setVisibility(this.b.ivCoupleHeadwear);
            p0.getCpTime();
            long v1 = p0.getCpTime();
            if (Double.compare(v1, 0) > 0) {
                long v3 = System.currentTimeMillis();
                long v5 = p0.getCpTime();
                String v3 = StringUtils.transformToK(((v3 - v5) / 86400000), v4);
                Resources v4 = this.getResources();
                String v2 = v4.getString(R.string.tian);
                StringBuilder v4 = new StringBuilder();
                v4.append(v3);
                v4.append(v2);
                String v2 = v4.toString();
                this.b.tvCoupleTime.setText(v2);
            } else {
                Resources v3 = this.getResources();
                String v2 = v3.getString(v2);
                StringBuilder v3 = new StringBuilder();
                v3.append("0");
                v3.append(v2);
                String v2 = v3.toString();
                this.b.tvCoupleTime.setText(v2);
            }
        }
    }

}