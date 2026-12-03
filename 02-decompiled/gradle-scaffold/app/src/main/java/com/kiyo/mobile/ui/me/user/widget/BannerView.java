package com.kiyo.mobile.ui.me.user.widget;

import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.juxiao.androidx.international.utils.f;
import com.juxiao.library_utils.DisplayUtils;
import com.tongdaxing.erban.databinding.LayoutWidgetBannerViewBinding;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.bean.user.UserPhoto;
import com.zhpan.bannerview.BannerViewPager;
import io.realm.RealmList;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import m9.a;

// Source file: SourceFile
public final class BannerView extends androidx.constraintlayout.widget.ConstraintLayout {
    private final kotlin.f a;
    private final com.tongdaxing.erban.databinding.LayoutWidgetBannerViewBinding b;

    public BannerView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public BannerView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        f p1 = g.a(LazyThreadSafetyMode.NONE, BannerView$bannersInfo$2.INSTANCE);
        this.a = p1;
        LayoutInflater p1 = LayoutInflater.from(p0);
        LayoutWidgetBannerViewBinding p1 = LayoutWidgetBannerViewBinding.inflate(p1, this, 1);
        t.e(p1, "inflate(...)");
        this.b = p1;
        int v0 = DisplayUtils.dip2px(p0, 1106247680);
        p1.bannerView.F(0, 0, 0, v0);
        p1.bannerView.J(1);
        e p2 = new e();
        p1.bannerView.D(p2);
        boolean p0 = f.a(p0);
        p1.bannerView.I(p0);
        ArrayList p0 = this.getBannersInfo();
        p1.bannerView.g(p0);
    }

    public BannerView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    // Signature: ()Ljava/util/ArrayList<Lcom/tongdaxing/xchat_core/bean/user/UserPhoto;>;
    private final java.util.ArrayList getBannersInfo() {
        Object v0 = this.a.getValue();
        return ((ArrayList) v0);
    }

    public final void k(com.tongdaxing.xchat_core.bean.user.UserInfo p0, androidx.lifecycle.Lifecycle p1) {
        t.f(p1, "lifeCycle");
        if (p0 == 0) {
            return;
        }
        ArrayList v0 = this.getBannersInfo();
        v0.clear();
        RealmList v0 = p0.getPrivatePhoto();
        boolean v0 = a.b(v0);
        if (v0 != 0) {
            RealmList v0 = p0.getPrivatePhoto();
            int v0 = v0.size();
            if (v0 > 5) {
                ArrayList v0 = this.getBannersInfo();
                RealmList p0 = p0.getPrivatePhoto();
                List p0 = p0.subList(0, 5);
                v0.addAll(((Collection) p0));
            } else {
                ArrayList v0 = this.getBannersInfo();
                RealmList p0 = ((Collection) p0).getPrivatePhoto();
                v0.addAll(p0);
                ArrayList p0 = this.getBannersInfo();
                UserPhoto v0 = new UserPhoto(0, 0, "");
                p0.add(v0);
            }
            this.b.bannerView.G(p1);
            ArrayList p1 = this.getBannersInfo();
            this.b.bannerView.A(p1);
        }
    }

}