package com.kiyo.mobile.ui.me.user.dialog;

import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.kiyo.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.kiyo.mobile.ui.me.user.adapter.CoupleListAdapter;
import com.tongdaxing.erban.libcommon.base.AbstractMvpDialogFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.bean.couple.CoupleInfo;
import e9.b;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import m9.a;
import q7.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListStatusDialogFragment<Lcom/kiyo/mobile/ui/me/user/adapter/CoupleListAdapter;Lq7/c;Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;>;Lq7/c;
@b("Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;")
public final class CoupleListDialog extends com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment implements q7.c {
    public static final com.kiyo.mobile.ui.me.user.dialog.CoupleListDialog$a n;
    static final kotlin.reflect.j[] o;
    private final com.tongdaxing.erban.libcommon.ext.n m;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(CoupleListDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/ui/me/user/dialog/CoupleListDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        CoupleListDialog.o = new j[][1];
        CoupleListDialog$a v0 = new CoupleListDialog$a(0);
        CoupleListDialog.n = v0;
    }

    public CoupleListDialog() {
        super();
        n v0 = new n();
        this.m = v0;
    }

    private static final void A4(com.kiyo.mobile.ui.me.user.dialog.CoupleListDialog p0, com.tongdaxing.xchat_core.bean.couple.CoupleInfo p1, int p2) {
        t.f(p0, "this$0");
        t.f(p1, "$coupleInfo");
        i v0 = p0.getDialogManager();
        v0.y();
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        ((MinePresenter) p0).z(p1, p2);
    }

    public static void t4(com.kiyo.mobile.ui.me.user.dialog.CoupleListDialog p0, com.tongdaxing.xchat_core.bean.couple.CoupleInfo p1, int p2) {
        CoupleListDialog.A4(p0, p1, p2);
    }

    private final void v4(com.tongdaxing.xchat_core.bean.couple.CoupleInfo p0, int p1, Integer p2) {
        if (p2 == 0) {
        } else {
            int v1 = p2.intValue();
            if (v1 == R.id.iv_owner_avatar) {
            } else {
                if (p2 == 0) {
                } else {
                    int v1 = p2.intValue();
                    if (v1 == R.id.iv_couple_avatar) {
                    } else {
                    }
                    if (0 != 0) {
                        t.e(this.d, "mContext");
                        long v0 = p0.requireValidUid();
                        UserInfoActivity.l.a(this.d, v0, v1);
                    } else {
                        if (this.d == 0) {
                        } else {
                            int p2 = this.d.intValue();
                            if (p2 == R.id.tv_remove) {
                                this.z4(p0, UserInfoActivity.l);
                            }
                        }
                    }
                }
            }
        }
    }

    private final com.kiyo.mobile.ui.me.user.dialog.b w4() {
        Object v0 = this.m.a(this, CoupleListDialog.o[0]);
        return ((b) v0);
    }

    private final void y4(com.kiyo.mobile.ui.me.user.dialog.b p0) {
        this.m.b(this, CoupleListDialog.o[0], p0);
    }

    private final void z4(com.tongdaxing.xchat_core.bean.couple.CoupleInfo p0, int p1) {
        i v0 = this.getDialogManager();
        String v1 = this.getString(R.string.remove_cp_title);
        String v4 = p0.requireValidNick();
        new Object[][1][0] = v4;
        String v3 = this.getString(R.string.remove_cp_content, new Object[][1]);
        a v4 = new a(this, p0, p1);
        v0.w(v1, v3, 1, v4);
    }

    public void A1(com.tongdaxing.xchat_core.bean.couple.CoupleInfo p0, int p1) {
        t.f(p0, "coupleInfo");
        ((CoupleListAdapter) this.h).remove(p1);
        b p1 = this.w4();
        if (p1 != 0) {
            p1.Q(p0);
        }
        List p0 = ((CoupleListAdapter) this.h).getData();
        boolean p0 = a.a(p0);
        if (p0 != 0) {
            String p0 = this.getString(R.string.couple_list_empty_tips);
            this.showNoData(p0);
        }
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
        String v0 = this.getString(R.string.couple_list_empty_tips);
        this.d4(p0, v0);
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

    protected int W3() {
        return R.layout.dialog_layout_couple_list;
    }

    public void X1(String p0) {
        b.d(this, p0);
    }

    protected int X3() {
        return 17;
    }

    protected boolean Z3() {
        return 1;
    }

    protected void b4(android.view.Window p0) {
        if (p0 != 0) {
            p0.setLayout(-2, -2);
        }
    }

    public void c2(java.util.List p0) {
        b.w(this, p0);
    }

    public boolean f4() {
        return 0;
    }

    public void g3(String p0) {
        b.f(this, p0);
    }

    public void h() {
        b.e(this);
    }

    public com.chad.library.adapter.base.BaseQuickAdapter i4() {
        CoupleListAdapter v0 = this.x4();
        return v0;
    }

    public void j1(com.tongdaxing.xchat_core.bean.user.UserInfo p0, boolean p1) {
        b.I(this, p0, p1);
    }

    protected void j4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((MinePresenter) v0).D();
    }

    protected androidx.recyclerview.widget.RecyclerView$LayoutManager k4() {
        t.e(this.d, "mContext");
        new NoBugLinearLayoutManager().<init>(this.d, 0, 0, 6, 0);
        return new NoBugLinearLayoutManager();
    }

    public void l(java.util.List p0) {
        b.t(this, p0);
    }

    protected void l4() {
        ((CoupleListAdapter) this.h).setOnItemChildClickListener(this);
    }

    protected void m4(android.view.View p0) {
        t.f(p0, "view");
    }

    protected void o4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((MinePresenter) v0).D();
    }

    public void onFilterSmsSuccess(com.tongdaxing.xchat_core.auth.SmsFilterInfo p0) {
        b.j(this, p0);
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        List p0 = ((CoupleListAdapter) this.h).getData();
        t.c(p0);
        boolean v0 = ((Collection) p0).isEmpty();
        if ((v0 ^ 1) != 0) {
            if (p2 >= 0) {
                int v0 = p0.size();
                if (p2 < v0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p0 = 0.get(p2);
                    if (((CoupleInfo) p0) != 0) {
                        if (p1 != 0) {
                            int p1 = p1.getId();
                            Integer v0 = Integer.valueOf(p1);
                        }
                        this.v4(((CoupleInfo) p0), p2, v0);
                    }
                }
            }
        }
    }

    public void p4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((MinePresenter) v0).D();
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

    public final void u4(com.kiyo.mobile.ui.me.user.dialog.b p0) {
        this.y4(p0);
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

    protected com.kiyo.mobile.ui.me.user.adapter.CoupleListAdapter x4() {
        CoupleListAdapter v0 = new CoupleListAdapter();
        return v0;
    }

    public void y(java.util.List p0) {
        b.D(this, p0);
    }

    public void y2(String p0) {
        b.y(this, p0);
    }

    // === Inner / Anonymous Class: CoupleListDialog$a ===
    // Source file: SourceFile
    public final class CoupleListDialog$a {
        private CoupleListDialog$a() {
            super();
        }

        public CoupleListDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.me.user.dialog.CoupleListDialog a() {
            CoupleListDialog v0 = new CoupleListDialog();
            return v0;
        }

    }
}
