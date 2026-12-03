package com.kiyo.mobile.ui.me.user.fragment;

import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.user.adapter.MedalListAdapter;
import com.kiyo.mobile.ui.me.user.dialog.MedalInfoDetailDialog;
import com.kiyo.mobile.ui.me.viewmodels.MedalViewModel;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.bean.user.MedalInfo;
import e9.b;
import java.util.List;
import kotlin.f;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.c;
import q7.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListFragment<Lcom/kiyo/mobile/ui/me/user/adapter/MedalListAdapter;Lq7/c;Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;>;Lq7/c;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemClickListener;
@b("Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;")
public final class MedalListFragment extends com.kiyo.mobile.base.fragment.BaseMvpListFragment implements q7.c, com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    public static final com.kiyo.mobile.ui.me.user.fragment.MedalListFragment$a j;
    private int g;
    private long h;
    private final kotlin.f i;

    static {
        MedalListFragment$a v0 = new MedalListFragment$a(0);
        MedalListFragment.j = v0;
    }

    public MedalListFragment() {
        super();
        c v0 = w.b(MedalViewModel.class);
        MedalListFragment$special$$inlined$activityViewModels$default$1 v1 = new MedalListFragment$special$$inlined$activityViewModels$default$1(this);
        MedalListFragment$special$$inlined$activityViewModels$default$2 v2 = new MedalListFragment$special$$inlined$activityViewModels$default$2(0, this);
        MedalListFragment$special$$inlined$activityViewModels$default$3 v3 = new MedalListFragment$special$$inlined$activityViewModels$default$3(this);
        f v0 = FragmentViewModelLazyKt.c(this, v0, v1, v2, v3);
        this.i = v0;
    }

    private final com.kiyo.mobile.ui.me.viewmodels.MedalViewModel l4() {
        Object v0 = this.i.getValue();
        return ((MedalViewModel) v0);
    }

    public void A1(com.tongdaxing.xchat_core.bean.couple.CoupleInfo p0, int p1) {
        b.i(this, p0, p1);
    }

    public void A2(com.tongdaxing.xchat_core.bean.user.LaborInfo p0) {
        b.q(this, p0);
    }

    public void B3(java.util.List p0) {
        b.n(this, p0);
    }

    public void C(java.util.List p0) {
        b.C(this, p0);
    }

    public void E3(com.tongdaxing.xchat_core.bean.user.WatchHistoryInfo p0, int p1) {
        b.B(this, p0, p1);
    }

    public void F2() {
        b.F(this);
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

    public boolean U3() {
        return 0;
    }

    public void V0(long p0) {
        b.H(this, p0, p1);
    }

    public void X1(String p0) {
        b.d(this, p0);
    }

    public com.chad.library.adapter.base.BaseQuickAdapter Y3() {
        MedalListAdapter v0 = this.m4();
        return v0;
    }

    protected void Z3() {
        ((MedalListAdapter) this.c).setOnItemClickListener(this);
    }

    public void a4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((MinePresenter) v0).L(this.g, this.h, v3);
    }

    protected androidx.recyclerview.widget.RecyclerView$LayoutManager b4() {
        t.e(this.mContext, "mContext");
        new NoBugGridLayoutManager().<init>(this.mContext, 2, 0, 0, 12, 0);
        return new NoBugGridLayoutManager();
    }

    public void c2(java.util.List p0) {
        b.w(this, p0);
    }

    protected void c4() {
        int v0 = DisplayUtils.dip2px(this.mContext, 1091567616);
        this.b.setPadding(v0, 0, v0, 0);
        MedalViewModel v0 = this.l4();
        LiveData v0 = v0.n();
        MedalListFragment$initMyView$$inlined$observer$1 v1 = new MedalListFragment$initMyView$$inlined$observer$1(this);
        ActivityExtKt$d v2 = new ActivityExtKt$d(v1);
        v0.h(this, v2);
        MedalViewModel v0 = this.l4();
        LiveData v0 = v0.m();
        MedalListFragment$initMyView$$inlined$observer$2 v1 = new MedalListFragment$initMyView$$inlined$observer$2(this);
        ActivityExtKt$d v2 = new ActivityExtKt$d(v1);
        v0.h(this, v2);
    }

    protected void f4() {
        this.a4();
    }

    public void g3(String p0) {
        b.f(this, p0);
    }

    public void g4() {
        this.a4();
    }

    public void h() {
        b.e(this);
    }

    public void j1(com.tongdaxing.xchat_core.bean.user.UserInfo p0, boolean p1) {
        b.I(this, p0, p1);
    }

    public void l(java.util.List p0) {
        String v0 = this.getString(R.string.medal_no_data);
        this.S3(p0, v0);
    }

    protected com.kiyo.mobile.ui.me.user.adapter.MedalListAdapter m4() {
        MedalListAdapter v0 = new MedalListAdapter();
        return v0;
    }

    public void onFilterSmsSuccess(com.tongdaxing.xchat_core.auth.SmsFilterInfo p0) {
        b.j(this, p0);
    }

    protected void onInitArguments(android.os.Bundle p0) {
        if (p0 != 0) {
            int v0 = p0.getInt("TYPE", 0);
        }
        this.g = v0;
        if (p0 != 0) {
            long v0 = p0.getLong("UID", 0, "TYPE");
        }
        this.h = v0;
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean p0 = this.d4();
        if (p0 != 0) {
            return;
        }
        List p0 = ((MedalListAdapter) this.c).getData();
        Object p0 = p0.get(p2);
        MedalViewModel p1 = this.l4();
        LiveData p1 = p1.n();
        Object p1 = p1.f();
        boolean p1 = t.a(p1, Boolean.TRUE);
        if (p1 != 0) {
            MedalViewModel p1 = this.l4();
            p1.p(((MedalInfo) p0));
        } else {
            MedalInfoDetailDialog p0 = MedalInfoDetailDialog.m.a(this.h, v1, ((MedalInfo) p0));
            this.showDialogFragment(p0);
        }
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

    // === Inner / Anonymous Class: MedalListFragment$a ===
    // Source file: SourceFile
    public final class MedalListFragment$a {
        private MedalListFragment$a() {
            super();
        }

        public MedalListFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.me.user.fragment.MedalListFragment a(int p0, long p1) {
            Bundle v0 = new Bundle();
            v0.putInt("TYPE", p0);
            v0.putLong("UID", p1, p2);
            MedalListFragment p0 = new MedalListFragment();
            p0.setArguments(v0);
            return p0;
        }

    }
}
