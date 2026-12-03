package com.kiyo.mobile.ui.me.user.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.user.adapter.GiftWallStateAdapter;
import com.tongdaxing.erban.databinding.ActivityGiftWallStateEidtBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import e9.b;
import f9.a;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.s;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.sequences.g;
import kotlin.sequences.j;
import q7.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lq7/c;Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;>;Lq7/c;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemClickListener;
@b("Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;")
public final class GiftWallStateEditActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements q7.c, com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    public static final com.kiyo.mobile.ui.me.user.activity.GiftWallStateEditActivity$a c;
    private com.tongdaxing.erban.databinding.ActivityGiftWallStateEidtBinding a;
    private final kotlin.f b;

    static {
        GiftWallStateEditActivity$a v0 = new GiftWallStateEditActivity$a(0);
        GiftWallStateEditActivity.c = v0;
    }

    public GiftWallStateEditActivity() {
        super();
        GiftWallStateEditActivity$_giftWallStateAdapter$2 v0 = new GiftWallStateEditActivity$_giftWallStateAdapter$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.b = v0;
    }

    private final void initiate() {
        if (this.a == 0) {
            t.x("_binding");
        }
        0.srlBaseRefresh.setEnabled(0);
        if (this.a == 0) {
            t.x("_binding");
        }
        0.srlBaseRefresh.setRefreshing(1);
        if (this.a == 0) {
            t.x("_binding");
        }
        new NoBugGridLayoutManager().<init>(this, 4, 0, 0, 12, 0);
        0.rvBaseList.setLayoutManager(new NoBugGridLayoutManager());
        RecyclerView$ItemAnimator v5 = 0.rvBaseList.getItemAnimator();
        if ((v5 instanceof DefaultItemAnimator) != 0) {
        } else {
        }
        if (0 == 0) {
        } else {
            0.setSupportsChangeAnimations(0);
        }
        GiftWallStateAdapter v3 = this.p1();
        0.rvBaseList.setAdapter(v3);
        0.rvBaseList.setHasFixedSize(1);
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        AbstractMvpPresenter v3 = this.getMvpPresenter();
        long v5 = ((MinePresenter) v3).getCurrentUserId();
        ((MinePresenter) v0).X(v5, (v5 instanceof DefaultItemAnimator), 1);
        if (this.a == 0) {
            t.x("_binding");
        }
        a v3 = new a(this);
        0.toolbar.setOnRightTitleClickListener(v3);
        if (this.a == 0) {
            t.x("_binding");
        } else {
        }
        b v1 = new b(this);
        this.a.ckAllState.setOnClickListener(v1);
    }

    public static void l1(com.kiyo.mobile.ui.me.user.activity.GiftWallStateEditActivity p0, String p1) {
        GiftWallStateEditActivity.t1(p0, p1);
    }

    public static void n1(com.kiyo.mobile.ui.me.user.activity.GiftWallStateEditActivity p0, android.view.View p1) {
        GiftWallStateEditActivity.r1(p0, p1);
    }

    public static void o1(com.kiyo.mobile.ui.me.user.activity.GiftWallStateEditActivity p0) {
        GiftWallStateEditActivity.q1(p0);
    }

    private final com.kiyo.mobile.ui.me.user.adapter.GiftWallStateAdapter p1() {
        Object v0 = this.b.getValue();
        return ((GiftWallStateAdapter) v0);
    }

    private static final void q1(com.kiyo.mobile.ui.me.user.activity.GiftWallStateEditActivity p0) {
        t.f(p0, "this$0");
        p0.s1();
    }

    private static final void r1(com.kiyo.mobile.ui.me.user.activity.GiftWallStateEditActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        GiftWallStateAdapter p1 = p0.p1();
        if (p0.a == 0) {
            t.x("_binding");
        }
        boolean p0 = 0.ckAllState.isChecked();
        p1.k(p0);
    }

    private final void s1() {
        GiftWallStateAdapter v0 = this.p1();
        List v0 = v0.getData();
        t.e(v0, "getData(...)");
        g v0 = s.D(((Iterable) v0));
        g v0 = j.j(v0, GiftWallStateEditActivity$saveGiftWallStateChanged$giftIds$1.INSTANCE);
        g v0 = j.o(v0, GiftWallStateEditActivity$saveGiftWallStateChanged$giftIds$2.INSTANCE);
        List v0 = j.q(v0);
        String v0 = JsonParser.toJson(v0);
        i v1 = this.getDialogManager();
        String v2 = this.getString(R.string.gift_wall_edit_post_tips);
        c v3 = new c(this, v0);
        v1.x(v2, 1, v3);
    }

    private static final void t1(com.kiyo.mobile.ui.me.user.activity.GiftWallStateEditActivity p0, String p1) {
        t.f(p0, "this$0");
        i v0 = p0.getDialogManager();
        v0.y();
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        ((MinePresenter) p0).Y(p1);
    }

    public void A1(com.tongdaxing.xchat_core.bean.couple.CoupleInfo p0, int p1) {
        b.i(this, p0, p1);
    }

    public void A2(com.tongdaxing.xchat_core.bean.user.LaborInfo p0) {
        b.q(this, p0);
    }

    public void B3(java.util.List p0) {
        if (this.a == 0) {
            t.x("_binding");
        }
        0.srlBaseRefresh.setRefreshing(0);
        GiftWallStateAdapter v0 = this.p1();
        v0.setNewData(p0);
        if (this.a == 0) {
            t.x("_binding");
        } else {
        }
        GiftWallStateAdapter v0 = this.p1();
        boolean v0 = v0.j();
        this.a.ckAllState.setChecked(v0);
    }

    public void C(java.util.List p0) {
        b.C(this, p0);
    }

    public void E3(com.tongdaxing.xchat_core.bean.user.WatchHistoryInfo p0, int p1) {
        b.B(this, p0, p1);
    }

    public void F2() {
        this.setResult(-1);
        this.finish();
    }

    public void G(String p0) {
        b.E(this, p0);
    }

    public void G1(java.util.List p0) {
        b.G(this, p0);
    }

    public void N0(java.util.List p0) {
        b.k(this, p0);
    }

    public void O2(int p0) {
        b.a(this, p0);
    }

    public void P2(java.util.List p0) {
        b.m(this, p0);
    }

    public void R(boolean p0) {
        b.z(this, p0);
    }

    public void R0(com.tongdaxing.xchat_core.bean.home.CountryInfo p0) {
        b.l(this, p0);
    }

    public void T1() {
        b.x(this);
    }

    public void T2(String p0) {
        b.b(this, p0);
    }

    public void U0() {
        b.c(this);
    }

    public void V0(long p0) {
        b.H(this, p0, p1);
    }

    public void X1(String p0) {
        b.d(this, p0);
    }

    public void c2(java.util.List p0) {
        b.w(this, p0);
    }

    public void g3(String p0) {
        b.f(this, p0);
    }

    public void h() {
        b.e(this);
    }

    public void j1(com.tongdaxing.xchat_core.bean.user.UserInfo p0, boolean p1) {
        b.I(this, p0, p1);
    }

    public void l(java.util.List p0) {
        b.t(this, p0);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        LayoutInflater p0 = this.getLayoutInflater();
        ActivityGiftWallStateEidtBinding p0 = ActivityGiftWallStateEidtBinding.inflate(p0);
        t.c(p0);
        this.a = p0;
        View p0 = p0.getRoot();
        this.setContentView(p0);
        if (this.a == 0) {
            t.x("_binding");
        }
        this.back(0.toolbar);
        this.initiate();
    }

    public void onFilterSmsSuccess(com.tongdaxing.xchat_core.auth.SmsFilterInfo p0) {
        b.j(this, p0);
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        GiftWallStateAdapter p0 = this.p1();
        p0.l(p2);
        if (this.a == 0) {
            t.x("_binding");
        }
        GiftWallStateAdapter p1 = this.p1();
        boolean p1 = p1.j();
        0.ckAllState.setChecked(p1);
    }

    public void q0(com.tongdaxing.xchat_core.bean.user.LaborUnionInfo p0) {
        b.r(this, p0);
    }

    public void q2(java.util.List p0) {
        b.o(this, p0);
    }

    public void r3(com.tongdaxing.xchat_core.bean.user.MedalDetailInfo p0) {
        b.s(this, p0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    public void t(java.util.List p0) {
        b.u(this, p0);
    }

    public void t0(java.util.List p0) {
        b.v(this, p0);
    }

    public void v1(java.util.List p0) {
        b.p(this, p0);
    }

    public void w0() {
        b.h(this);
    }

    public void x1() {
        b.A(this);
    }

    public void x3(boolean p0, boolean p1, boolean p2) {
        b.g(this, p0, p1, p2);
    }

    public void y(java.util.List p0) {
        b.D(this, p0);
    }

    public void y2(String p0) {
        b.y(this, p0);
    }

    // === Inner / Anonymous Class: GiftWallStateEditActivity$a ===
    // Source file: SourceFile
    public final class GiftWallStateEditActivity$a {
        private GiftWallStateEditActivity$a() {
            super();
        }

        public GiftWallStateEditActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(androidx.fragment.app.FragmentActivity p0, int p1) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, GiftWallStateEditActivity.class);
            p0.startActivityForResult(v0, p1);
        }

    }
}
