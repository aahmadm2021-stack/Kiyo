package com.kiyo.mobile.ui.me.shopping.activity;

import a8.c;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.hi.dhl.binding.databind.a;
import com.juxiao.androidx.international.widget.viewpager.RtlViewPager;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.home.adpater.c;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.databinding.ActivityDressUpMallBackpackBinding;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.svg.SVGAParserManager;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import d8.b;
import e9.b;
import f9.a;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.j;
import kotlin.reflect.l;
import kotlin.v;
import n5.a;
import p7.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lp7/b;Lcom/kiyo/mobile/presenter/shopping/DressUpPresenter;>;Lp7/b;Ln7/d;Lcom/kiyo/mobile/ui/home/adpater/c$a;
@b("Lcom/kiyo/mobile/presenter/shopping/DressUpPresenter;")
public final class DressUpMallBackpackActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements p7.b, n7.d, com.kiyo.mobile.ui.home.adpater.c$a {
    public static final com.kiyo.mobile.ui.me.shopping.activity.DressUpMallBackpackActivity$a f;
    static final kotlin.reflect.j[] g;
    private final com.hi.dhl.binding.databind.a a;
    private com.tongdaxing.xchat_core.bean.user.UserInfo b;
    private boolean c;
    private final kotlin.f d;
    private final kotlin.f e;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(DressUpMallBackpackActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityDressUpMallBackpackBinding;", 0);
        l v1 = w.h(v1);
        new j[][1][0] = v1;
        DressUpMallBackpackActivity.g = new j[][1];
        DressUpMallBackpackActivity$a v0 = new DressUpMallBackpackActivity$a(0);
        DressUpMallBackpackActivity.f = v0;
    }

    public DressUpMallBackpackActivity() {
        super();
        new a().<init>(this, R.layout.activity_dress_up_mall_backpack, 0, 4, 0);
        this.a = new a();
        DressUpMallBackpackActivity$tabs$2 v0 = new DressUpMallBackpackActivity$tabs$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.d = v0;
        DressUpMallBackpackActivity$fragments$2 v0 = new DressUpMallBackpackActivity$fragments$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.e = v0;
    }

    private final void initiate() {
        IBaseCore v0 = CoreManager.getCore(IUserCore.class);
        UserInfo v0 = ((IUserCore) v0).getCacheLoginUserInfo();
        this.b = v0;
        ActivityDressUpMallBackpackBinding v0 = this.r1();
        b v1 = new b(this);
        List v3 = this.q1();
        c v2 = new c(v3);
        Typeface v4 = Typeface.defaultFromStyle(1);
        v2.s(v4);
        v2.p(this);
        v2.q(R.color.mm_theme);
        v2.r(18);
        v1.setAdapter(v2);
        v1.setAdjustMode(1);
        v0.miDressType.setNavigator(v1);
        ActivityDressUpMallBackpackBinding v0 = this.r1();
        FragmentManager v2 = this.getSupportFragmentManager();
        List v3 = this.p1();
        a v1 = new a(v2, v3);
        v0.vpShop.setAdapter(v1);
        List v1 = this.p1();
        int v1 = v1.size();
        v0.vpShop.setOffscreenPageLimit(v1);
        ActivityDressUpMallBackpackBinding v0 = this.r1();
        ActivityDressUpMallBackpackBinding v1 = this.r1();
        c.a(v0.miDressType, v1.vpShop);
        ActivityDressUpMallBackpackBinding v0 = this.r1();
        this.back(v0.toolbar);
    }

    public static final com.tongdaxing.erban.databinding.ActivityDressUpMallBackpackBinding l1(com.kiyo.mobile.ui.me.shopping.activity.DressUpMallBackpackActivity p0) {
        ActivityDressUpMallBackpackBinding p0 = p0.r1();
        return p0;
    }

    public static final void n1(com.kiyo.mobile.ui.me.shopping.activity.DressUpMallBackpackActivity p0, boolean p1) {
        p0.c = p1;
    }

    private final void o1(String p0) {
        DressUpMallBackpackActivity$b v0 = new DressUpMallBackpackActivity$b(this);
        SVGAParserManager.decodeFromURL$default(p0, v0, 0, 4, 0);
    }

    private final java.util.List p1() {
        Object v0 = this.e.getValue();
        return ((List) v0);
    }

    private final java.util.List q1() {
        Object v0 = this.d.getValue();
        return ((List) v0);
    }

    private final com.tongdaxing.erban.databinding.ActivityDressUpMallBackpackBinding r1() {
        ViewDataBinding v0 = this.a.h(this, DressUpMallBackpackActivity.g[0]);
        return ((ActivityDressUpMallBackpackBinding) v0);
    }

    public void V2(int p0) {
        a.b(this, p0);
    }

    public void a(int p0) {
        ActivityDressUpMallBackpackBinding v0 = this.r1();
        v0.vpShop.setCurrentItem(p0, 1);
    }

    public void k0(com.tongdaxing.xchat_core.bean.user.DressUpInfo p0) {
        t.f(p0, "dressUpInfo");
        if (this.c == 0) {
            String v0 = p0.getVggUrl();
            boolean v0 = StringUtils.isEmpty(v0);
            if (v0 != 0) {
            } else {
                this.c = 1;
                String p0 = p0.getVggUrl();
                String p0 = DESUtils.DESAndBase64DecryptByCar(p0);
                if (p0 != 0) {
                    this.o1(p0);
                } else {
                }
                if (0 == 0) {
                    this.toast("decode car url is error.");
                    this.c = 0;
                }
                return;
            }
        }
        this.toast(R.string.txt_dress_up_car_try);
    }

    public void m0(com.tongdaxing.xchat_core.bean.user.DressUpInfo p0) {
        t.f(p0, "dressUpInfo");
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        this.initiate();
    }

    public void onGetAttentionListResult(java.util.List p0) {
        a.c(this, p0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    public void z2(java.util.List p0, com.tongdaxing.xchat_core.bean.user.DressUpInfo p1, int p2, boolean p3) {
        a.a(this, p0, p1, p2, p3);
    }

    // === Inner / Anonymous Class: DressUpMallBackpackActivity$a ===
    // Source file: SourceFile
    public final class DressUpMallBackpackActivity$a {
        private DressUpMallBackpackActivity$a() {
            super();
        }

        public DressUpMallBackpackActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, DressUpMallBackpackActivity.class);
            p0.startActivity(v0);
        }

    }

    // === Inner / Anonymous Class: DressUpMallBackpackActivity$b ===
    // Source file: SourceFile
    public final class DressUpMallBackpackActivity$b implements com.opensource.svgaplayer.SVGAParser$c {
        final com.kiyo.mobile.ui.me.shopping.activity.DressUpMallBackpackActivity a;

        DressUpMallBackpackActivity$b(com.kiyo.mobile.ui.me.shopping.activity.DressUpMallBackpackActivity p0) {
            this.a = p0;
            super();
        }

        public void onComplete(com.opensource.svgaplayer.SVGAVideoEntity p0) {
            t.f(p0, "videoItem");
            ActivityDressUpMallBackpackBinding v0 = DressUpMallBackpackActivity.l1(this.a);
            v0.svgaImageview.setVisibility(0);
            v0.svgaImageview.setVideoItem(p0);
            v0.svgaImageview.w();
        }

        public void onError() {
            LogUtil.d("SVGAImageView loadValue", "error");
            DressUpMallBackpackActivity.n1(this.a, 0);
            ActivityDressUpMallBackpackBinding v0 = DressUpMallBackpackActivity.l1(this.a);
            v0.svgaImageview.setVisibility(8);
            v0.svgaImageview.setVideoItem(0);
            v0.svgaImageview.k();
            v0.svgaImageview.B();
            v0.svgaImageview.clearAnimation();
        }

    }
}
