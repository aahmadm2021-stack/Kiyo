package com.kiyo.mobile.ui.me.user.dialog;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.f;
import com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.kiyo.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.user.adapter.CoupleListAdapter;
import com.kiyo.mobile.ui.me.user.dialog.CoupleListDialog;
import com.kiyo.mobile.utils.h;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.bean.couple.CoupleInfo;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import lf.b;
import qb.e;
import vf.g;

@b(MinePresenter.class)
public final class CoupleListDialog extends BaseMvpListStatusDialogFragment<CoupleListAdapter, rb.b, MinePresenter> implements rb.b, View.OnClickListener {
    private final v n = new v();
    private View o;
    private LinearLayout p;
    private TextView q;
    private TextView r;
    private CoupleInfo s;
    private int t;
    private int u;
    static final /* synthetic */ j[] w = {u.f(new MutablePropertyReference1Impl(CoupleListDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/ui/me/user/dialog/CoupleListDialogDelegate;", 0))};
    public static final a v = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final CoupleListDialog a() {
            return new CoupleListDialog();
        }

        private a() {
        }
    }

    private final void l6() {
        this.s = null;
        this.t = 0;
    }

    private final e m6() {
        return (e) this.n.a(this, w[0]);
    }

    private final void o6(e eVar) {
        this.n.b(this, w[0], eVar);
    }

    private final void p6(boolean z) {
        TextView textView = null;
        if (!z) {
            View view = this.o;
            if (view == null) {
                r.z("blankView");
                view = null;
            }
            com.tongdaxing.erban.libcommon.ext.b.h(view);
            TextView textView2 = this.p;
            if (textView2 == null) {
                r.z("moreButtomGroup");
            } else {
                textView = textView2;
            }
            com.tongdaxing.erban.libcommon.ext.b.h(textView);
            return;
        }
        View view2 = this.o;
        if (view2 == null) {
            r.z("blankView");
            view2 = null;
        }
        com.tongdaxing.erban.libcommon.ext.b.l(view2);
        View view3 = this.p;
        if (view3 == null) {
            r.z("moreButtomGroup");
            view3 = null;
        }
        com.tongdaxing.erban.libcommon.ext.b.l(view3);
        TextView textView3 = this.q;
        if (textView3 == null) {
            r.z("btnTop");
        } else {
            textView = textView3;
        }
        CoupleInfo coupleInfo = this.s;
        textView.setText(getString(coupleInfo != null ? coupleInfo.isTop() : false ? R.string.cp_more_remove_top : R.string.cp_more_top));
    }

    private final void q6() {
        final CoupleInfo coupleInfo = this.s;
        if (coupleInfo != null) {
            getDialogManager().y(getString(!coupleInfo.isTop() ? R.string.cp_more_top_title : R.string.cp_more_remove_top_title), getString(!coupleInfo.isTop() ? R.string.cp_more_top_tip : R.string.cp_more_remove_top_tip, new Object[]{coupleInfo.requireValidNick()}), true, new g.c() { // from class: qb.c
                public final void a() {
                    CoupleListDialog.r6(this.a, coupleInfo);
                }
            });
        }
    }

    public static final void r6(CoupleListDialog coupleListDialog, CoupleInfo coupleInfo) {
        coupleListDialog.getDialogManager().D();
        coupleListDialog.getMvpPresenter().j0(coupleListDialog.s, coupleListDialog.t, !coupleInfo.isTop());
    }

    private final void s6() {
        CoupleInfo coupleInfo = this.s;
        if (coupleInfo != null) {
            getDialogManager().y(getString(R.string.remove_cp_title), getString(R.string.remove_cp_content, new Object[]{coupleInfo.requireValidNick()}), true, new g.c() { // from class: qb.d
                public final void a() {
                    CoupleListDialog.t6(this.a);
                }
            });
        }
    }

    public static final void t6(CoupleListDialog coupleListDialog) {
        coupleListDialog.getDialogManager().D();
        coupleListDialog.getMvpPresenter().C(coupleListDialog.s, coupleListDialog.t);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.dialog_layout_couple_list;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int M5() {
        return 17;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected boolean O5() {
        return true;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void Q5(Window window) {
        if (window != null) {
            window.setLayout(-2, -2);
        }
    }

    @Override // rb.b
    public void U1(List list) {
        S5(list, getString(R.string.couple_list_empty_tips));
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public boolean U5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void Y5() {
        getMvpPresenter().J();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected RecyclerView.LayoutManager Z5() {
        Context context = this.d;
        r.g(context, "mContext");
        return new NoBugLinearLayoutManager(context, 0, false, 6, null);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void a6() {
        ((CoupleListAdapter) this.i).setOnItemChildClickListener(this);
        View view = this.o;
        View view2 = null;
        if (view == null) {
            r.z("blankView");
            view = null;
        }
        view.setOnClickListener(this);
        View view3 = this.q;
        if (view3 == null) {
            r.z("btnTop");
            view3 = null;
        }
        view3.setOnClickListener(this);
        View view4 = this.r;
        if (view4 == null) {
            r.z("btnRemove");
        } else {
            view2 = view4;
        }
        view2.setOnClickListener(this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void b6(View view) {
        r.h(view, "view");
        this.o = view.findViewById(R.id.blank);
        this.p = view.findViewById(R.id.group_btn_more);
        this.q = view.findViewById(R.id.tv_more_top);
        this.r = view.findViewById(R.id.tv_more_del);
        this.u = f.a(this.d, 60.0f);
    }

    @Override // rb.b
    public void d1(CoupleInfo coupleInfo, int i) {
        r.h(coupleInfo, "couple");
        l6();
        ((CoupleListAdapter) this.i).remove(i);
        e eVarM6 = m6();
        if (eVarM6 != null) {
            eVarM6.y(coupleInfo);
        }
        if (tf.a.a(((CoupleListAdapter) this.i).getData())) {
            showNoData(getString(R.string.couple_list_empty_tips));
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void d6() {
        getMvpPresenter().J();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void e6() {
        getMvpPresenter().J();
    }

    @Override // rb.b
    public void f0(CoupleInfo coupleInfo, int i) {
        r.h(coupleInfo, "coupleInfo");
        l6();
        A1();
        e eVarM6 = m6();
        if (eVarM6 != null) {
            eVarM6.h();
        }
    }

    public final void k6(e eVar) {
        o6(eVar);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public CoupleListAdapter X5() {
        return new CoupleListAdapter();
    }

    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.blank) {
            l6();
            p6(false);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.tv_more_del) {
            s6();
            p6(false);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.tv_more_top) {
            q6();
            p6(false);
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CoupleInfo coupleInfo;
        List data = ((CoupleListAdapter) this.i).getData();
        r.e(data);
        View view2 = null;
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (coupleInfo = (CoupleInfo) data.get(i)) == null) {
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if ((numValueOf != null && numValueOf.intValue() == R.id.iv_owner_avatar) || (numValueOf != null && numValueOf.intValue() == R.id.iv_couple_avatar)) {
            h.c(this.d, coupleInfo.requireValidUid());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_more) {
            if (view != null) {
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                View view3 = this.p;
                if (view3 == null) {
                    r.z("moreButtomGroup");
                    view3 = null;
                }
                ConstraintLayout.b layoutParams = view3.getLayoutParams();
                r.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.b bVar = layoutParams;
                ((ViewGroup.MarginLayoutParams) bVar).topMargin = iArr[1] - ((this.u - view.getHeight()) / 2);
                View view4 = this.p;
                if (view4 == null) {
                    r.z("moreButtomGroup");
                    view4 = null;
                }
                view4.setLayoutParams(bVar);
                View view5 = this.p;
                if (view5 == null) {
                    r.z("moreButtomGroup");
                } else {
                    view2 = view5;
                }
                view2.requestLayout();
            }
            this.s = coupleInfo;
            this.t = i;
            p6(true);
        }
    }
}