package com.kiyo.mobile.ui.me.user.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.tongdaxing.erban.databinding.LayoutWidgetUserInfoSupporterBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.bean.user.SupporterInfo;
import h9.h;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class SupporterRankView extends androidx.constraintlayout.widget.ConstraintLayout {
    public java.util.List a;
    private final com.tongdaxing.erban.databinding.LayoutWidgetUserInfoSupporterBinding b;

    public SupporterRankView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public SupporterRankView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p1 = LayoutInflater.from(p0);
        LayoutWidgetUserInfoSupporterBinding p1 = LayoutWidgetUserInfoSupporterBinding.inflate(p1, this, 1);
        t.e(p1, "inflate(...)");
        this.b = p1;
        b v0 = new b(p0, this);
        p1.first.setOnClickListener(v0);
        c v0 = new c(p0, this);
        p1.second.setOnClickListener(v0);
        d p2 = new d(p0, this);
        p1.third.setOnClickListener(p2);
    }

    public SupporterRankView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static void k(android.content.Context p0, com.kiyo.mobile.ui.me.user.widget.SupporterRankView p1, android.view.View p2) {
        SupporterRankView.o(p0, p1, p2);
    }

    public static void l(android.content.Context p0, com.kiyo.mobile.ui.me.user.widget.SupporterRankView p1, android.view.View p2) {
        SupporterRankView.p(p0, p1, p2);
    }

    public static void m(android.content.Context p0, com.kiyo.mobile.ui.me.user.widget.SupporterRankView p1, android.view.View p2) {
        SupporterRankView.n(p0, p1, p2);
    }

    private static final void n(android.content.Context p0, com.kiyo.mobile.ui.me.user.widget.SupporterRankView p1, android.view.View p2) {
        t.f(p0, "$context");
        t.f(p1, "this$0");
        List p1 = p1.getSupporterInfoList();
        Object p1 = p1.get(0);
        long v0 = ((SupporterInfo) p1).getUid();
        UserInfoActivity.l.a(p0, v0, v1);
    }

    private static final void o(android.content.Context p0, com.kiyo.mobile.ui.me.user.widget.SupporterRankView p1, android.view.View p2) {
        t.f(p0, "$context");
        t.f(p1, "this$0");
        List p1 = p1.getSupporterInfoList();
        Object p1 = p1.get(1);
        long v0 = ((SupporterInfo) p1).getUid();
        UserInfoActivity.l.a(p0, v0, v1);
    }

    private static final void p(android.content.Context p0, com.kiyo.mobile.ui.me.user.widget.SupporterRankView p1, android.view.View p2) {
        t.f(p0, "$context");
        t.f(p1, "this$0");
        List p1 = p1.getSupporterInfoList();
        Object p1 = p1.get(2);
        long v0 = ((SupporterInfo) p1).getUid();
        UserInfoActivity.l.a(p0, v0, v1);
    }

    // Signature: ()Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/user/SupporterInfo;>;
    public final java.util.List getSupporterInfoList() {
        if (this.a != 0) {
            return this.a;
        }
        t.x("supporterInfoList");
        return 0;
    }

    public final void q() {
        c.o(this.b.first, 0);
        c.o(this.b.second, 0);
        c.o(this.b.third, 0);
    }

    // Signature: (Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/user/SupporterInfo;>;)V
    public final void setData(java.util.List p0) {
        t.f(p0, "supporterInfos");
        boolean v0 = p0.isEmpty();
        if (v0 != 0) {
            return;
        }
        this.setSupporterInfoList(p0);
        c.n(this);
        this.q();
        List p0 = this.getSupporterInfoList();
        Iterator p0 = p0.iterator();
        boolean v0 = p0.hasNext();
        if (v0 != 0) {
            Object v0 = p0.next();
            List v1 = this.getSupporterInfoList();
            int v1 = v1.indexOf(((SupporterInfo) v0));
            if (v1 != 0) {
                if (v1 != 1) {
                    if (v1 != 2) {
                        // loop back -> :goto_1d
                    }
                    this.setThird(((SupporterInfo) v0));
                    // loop back -> :goto_1d
                }
                this.setSecond(((SupporterInfo) v0));
                // loop back -> :goto_1d
            }
            this.setFirst(((SupporterInfo) v0));
            // loop back -> :goto_1d
        }
    }

    public final void setFirst(com.tongdaxing.xchat_core.bean.user.SupporterInfo p0) {
        t.f(p0, "supporterInfo");
        c.o(this.b.first, 1);
        String v2 = p0.getAvatar();
        h.h(this.b.headFirst, v2, 1, 0, 0, 12, 0);
        String p0 = p0.getNick();
        this.b.nicknameFirst.setText(p0);
    }

    public final void setSecond(com.tongdaxing.xchat_core.bean.user.SupporterInfo p0) {
        t.f(p0, "supporterInfo");
        c.o(this.b.second, 1);
        String v2 = p0.getAvatar();
        h.h(this.b.headSecond, v2, 1, 0, 0, 12, 0);
        String p0 = p0.getNick();
        this.b.nicknameSecond.setText(p0);
    }

    // Signature: (Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/user/SupporterInfo;>;)V
    public final void setSupporterInfoList(java.util.List p0) {
        t.f(p0, "<set-?>");
        this.a = p0;
    }

    public final void setThird(com.tongdaxing.xchat_core.bean.user.SupporterInfo p0) {
        t.f(p0, "supporterInfo");
        c.o(this.b.third, 1);
        String v2 = p0.getAvatar();
        h.h(this.b.headThird, v2, 1, 0, 0, 12, 0);
        String p0 = p0.getNick();
        this.b.nicknameThird.setText(p0);
    }

}