package com.kiyo.mobile.room.avroom.widget.room;

import android.content.Context;
import android.view.View;
import com.juxiao.androidx.international.utils.f;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.room.avroom.other.p;
import com.kiyo.mobile.ui.home.adpater.l;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.tongdaxing.xchat_core.bean.redpacket.ActionDialogInfo;
import com.tongdaxing.xchat_framework.util.util.JavaUtil;
import com.zhpan.bannerview.BannerViewPager;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.t;
import kotlin.v;
import m9.a;
import u6.a;
import z4.b;

// Source file: SourceFile
// Generic Signature: Lcom/zhpan/bannerview/BannerViewPager<Lcom/tongdaxing/xchat_core/bean/redpacket/ActionDialogInfo;>;
public final class RoomBannerViewPager extends com.zhpan.bannerview.BannerViewPager {
    public RoomBannerViewPager(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public RoomBannerViewPager(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
    }

    public RoomBannerViewPager(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static void M(com.kiyo.mobile.room.avroom.widget.room.RoomBannerViewPager p0, android.view.View p1, int p2) {
        RoomBannerViewPager.P(p0, p1, p2);
    }

    private final void N(java.util.List p0, int p1) {
        Object p0 = p0.get(p1);
        if (((ActionDialogInfo) p0) != 0) {
            int v0 = ((ActionDialogInfo) p0).getSkipType();
            if (v0 != 2) {
                if (v0 != 3) {
                    if (v0 != 5) {
                        int p0 = ((ActionDialogInfo) p0).getSkipType();
                        StringBuilder v0 = new StringBuilder();
                        v0.append("handleItemBanner -- parsePageClick -- skipType : ");
                        v0.append(p0);
                        String p0 = v0.toString();
                        LogUtil.d("RoomBannerViewPager", p0);
                    } else {
                        Context v0 = this.getContext();
                        t.e(v0, "getContext(...)");
                        String p0 = p0.getSkipUrl();
                        long v1 = JavaUtil.str2long(p0);
                        p.n(v0, v1, "getContext(...)", 6, 0, 0, 0, 56, 0);
                        Context v1 = this.getContext();
                        t.e(v1, "getContext(...)");
                        String p0 = p0.getSkipUrl();
                        CommonWebViewActivity.x.b(v1, p0);
                        Context v0 = this.getContext();
                        t.e(v0, "getContext(...)");
                        String p0 = p0.getSkipUrl();
                        long v3 = JavaUtil.str2long(p0);
                        p.n(v0, v3, 0, 3, 0, 0, 0, 56, 0);
                    }
                    if (0 == 0) {
                        LogUtil.d("RoomBannerViewPager", "parseBannerClick data is null.");
                    }
                }
            }
        }
    }

    private static final void P(com.kiyo.mobile.room.avroom.widget.room.RoomBannerViewPager p0, android.view.View p1, int p2) {
        t.f(p0, "this$0");
        b.c("room_click_banner");
        List p1 = p0.getData();
        t.e(p1, "getData(...)");
        boolean v0 = a.a(p1);
        if (v0 == 0) {
            if (p2 >= 0) {
                int v0 = p1.size();
                if (p2 >= v0) {
                } else {
                    p0.N(p1, p2);
                }
            }
        }
    }

    public final void O(androidx.lifecycle.Lifecycle p0, java.util.List p1) {
        t.f(p0, "lifecycle");
        if (p1 != 0) {
            boolean v0 = ((Collection) p1).isEmpty();
            if ((v0 ^ 1) != 0) {
            } else {
            }
            if (0 != 0) {
                this.F(0, 0, 0, 0);
                l v1 = new l();
                this.D(v1);
                Context v1 = this.getContext();
                t.e(v1, "getContext(...)");
                boolean v1 = f.a(v1);
                this.I(v1);
                a v1 = new a(this);
                this.H(v1);
                this.G(p0);
                this.setVisibility(0);
                this.g(0);
            }
        }
    }

}