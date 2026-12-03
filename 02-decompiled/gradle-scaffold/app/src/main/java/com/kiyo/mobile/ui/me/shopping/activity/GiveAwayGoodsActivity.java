package com.kiyo.mobile.ui.me.shopping.activity;

import a8.c;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Parcelable;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.hi.dhl.binding.databind.a;
import com.juxiao.androidx.international.widget.viewpager.RtlViewPager;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.presenter.shopping.DressUpPresenter;
import com.kiyo.mobile.ui.home.adpater.c;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.tongdaxing.erban.databinding.ActivityGiveGoodsBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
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
import n5.a;
import p7.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lp7/b;Lcom/kiyo/mobile/presenter/shopping/DressUpPresenter;>;Lp7/b;Lcom/kiyo/mobile/ui/home/adpater/c$a;
@b("Lcom/kiyo/mobile/presenter/shopping/DressUpPresenter;")
public final class GiveAwayGoodsActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements p7.b, com.kiyo.mobile.ui.home.adpater.c$a {
    public static final com.kiyo.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity$a g;
    static final kotlin.reflect.j[] h;
    private final com.hi.dhl.binding.databind.a a;
    private com.tongdaxing.xchat_core.bean.user.DressUpInfo b;
    private int c;
    private final kotlin.f d;
    private final kotlin.f e;
    private o7.a f;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(GiveAwayGoodsActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityGiveGoodsBinding;", 0);
        l v1 = w.h(v1);
        new j[][1][0] = v1;
        GiveAwayGoodsActivity.h = new j[][1];
        GiveAwayGoodsActivity$a v0 = new GiveAwayGoodsActivity$a(0);
        GiveAwayGoodsActivity.g = v0;
    }

    public GiveAwayGoodsActivity() {
        super();
        new a().<init>(this, R.layout.activity_give_goods, 0, 4, 0);
        this.a = new a();
        GiveAwayGoodsActivity$fragments$2 v1 = new GiveAwayGoodsActivity$fragments$2(this);
        f v1 = g.a(LazyThreadSafetyMode.NONE, v1);
        this.d = v1;
        GiveAwayGoodsActivity$tabs$2 v1 = new GiveAwayGoodsActivity$tabs$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v1);
        this.e = v0;
        c v0 = new c(this);
        this.f = v0;
    }

    private final void initiate() {
        Intent v0 = this.getIntent();
        Parcelable v0 = v0.getParcelableExtra("DRESS_UP_INFO");
        this.b = ((DressUpInfo) v0);
        Intent v0 = this.getIntent();
        int v0 = v0.getIntExtra("DRESS_TYPE", 0);
        this.c = v0;
        ActivityGiveGoodsBinding v0 = this.r1();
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
        v0.giveGoodsIndicator.setNavigator(v1);
        ActivityGiveGoodsBinding v0 = this.r1();
        FragmentManager v2 = this.getSupportFragmentManager();
        List v3 = this.p1();
        a v1 = new a(v2, v3);
        v0.vpGiveGoods.setAdapter(v1);
        List v1 = this.p1();
        int v1 = v1.size();
        v0.vpGiveGoods.setOffscreenPageLimit(v1);
        ActivityGiveGoodsBinding v0 = this.r1();
        ActivityGiveGoodsBinding v1 = this.r1();
        c.a(v0.giveGoodsIndicator, v1.vpGiveGoods);
        ActivityGiveGoodsBinding v0 = this.r1();
        this.back(v0.toolbar);
    }

    public static void l1(com.kiyo.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity p0, String p1, String p2) {
        GiveAwayGoodsActivity.s1(p0, p1, p2);
    }

    public static void n1(com.kiyo.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity p0, String p1, com.tongdaxing.xchat_core.bean.user.DressUpInfo p2) {
        GiveAwayGoodsActivity.t1(p0, p1, p2);
    }

    public static final o7.a o1(com.kiyo.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity p0) {
        return p0.f;
    }

    private final java.util.List p1() {
        Object v0 = this.d.getValue();
        return ((List) v0);
    }

    private final java.util.List q1() {
        Object v0 = this.e.getValue();
        return ((List) v0);
    }

    private final com.tongdaxing.erban.databinding.ActivityGiveGoodsBinding r1() {
        ViewDataBinding v0 = this.a.h(this, GiveAwayGoodsActivity.h[0]);
        return ((ActivityGiveGoodsBinding) v0);
    }

    private static final void s1(com.kiyo.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity p0, String p1, String p2) {
        t.f(p0, "this$0");
        t.f(p1, "uid");
        t.f(p2, "userName");
        if (p0.b != 0) {
            if (p0.c == 0) {
                String v1 = p0.b.getHeadwearName();
            } else {
                String v1 = p0.b.getCarName();
            }
            i v2 = p0.getDialogManager();
            String v3 = p0.getString(R.string.ensure_buy);
            String v4 = p0.getString(R.string.and_give_it_to);
            StringBuilder v5 = new StringBuilder();
            v5.append(v3);
            v5.append("“");
            v5.append(v1);
            v5.append("”");
            v5.append(v4);
            v5.append(p2);
            v5.append("？");
            String p2 = v5.toString();
            d v1 = new d(p0, p1, p0.b);
            v2.x(p2, 1, v1);
        }
    }

    private static final void t1(com.kiyo.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity p0, String p1, com.tongdaxing.xchat_core.bean.user.DressUpInfo p2) {
        t.f(p0, "this$0");
        t.f(p1, "$uid");
        t.f(p2, "$it");
        i v0 = p0.getDialogManager();
        v0.y();
        AbstractMvpPresenter v0 = p0.getMvpPresenter();
        if (p0.c == 0) {
            int p2 = p2.getHeadwearId();
        } else {
            int p2 = p2.getCarId();
        }
        String p2 = String.valueOf(p2);
        ((DressUpPresenter) v0).giveGift(p0.c, p1, p2);
    }

    public void V2(int p0) {
        a.b(this, p0);
    }

    public void a(int p0) {
        ActivityGiveGoodsBinding v0 = this.r1();
        v0.vpGiveGoods.setCurrentItem(p0, 1);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        this.initiate();
    }

    protected void onDestroy() {
        this.f = 0;
        this.onDestroy();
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

    // === Inner / Anonymous Class: GiveAwayGoodsActivity$a ===
    // Source file: SourceFile
    public final class GiveAwayGoodsActivity$a {
        private GiveAwayGoodsActivity$a() {
            super();
        }

        public GiveAwayGoodsActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0, int p1, com.tongdaxing.xchat_core.bean.user.DressUpInfo p2) {
            t.f(p0, "context");
            t.f(p2, "dressUpInfo");
            Intent v0 = new Intent(p0, GiveAwayGoodsActivity.class);
            v0.putExtra("DRESS_UP_INFO", p2);
            v0.putExtra("DRESS_TYPE", p1);
            p0.startActivity(v0);
        }

    }
}
