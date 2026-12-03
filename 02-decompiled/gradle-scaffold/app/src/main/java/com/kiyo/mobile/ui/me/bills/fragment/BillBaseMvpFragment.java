package com.kiyo.mobile.ui.me.bills.fragment;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.a;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.x;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.international.utils.f;
import com.juxiao.library_utils.DisplayUtils;
import com.jzxiang.pickerview.TimePickerDialog;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.ui.me.bills.adapter.BillBaseAdapter;
import com.kiyo.mobile.ui.me.bills.adapter.BillFilterPopupItemAdapter;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.bean.bills.BaseBillInfo;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ka.a;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import m9.a;
import t7.a;
import t7.c;
import z7.a;
import z7.e;

// Source file: SourceFile
// Generic Signature: <V:Lcom/tongdaxing/xchat_core/bean/bills/BaseBillInfo;T:Lcom/kiyo/mobile/ui/me/bills/adapter/BillBaseAdapter<TV;>;>Lcom/kiyo/mobile/base/fragment/BaseMvpListFragment<TT;Lt7/b;Lcom/kiyo/mobile/ui/me/wallet/presenter/ChargePresenter;>;Lk5/a;Lt7/b;
public abstract class BillBaseMvpFragment extends com.kiyo.mobile.base.fragment.BaseMvpListFragment implements k5.a, t7.b {
    private boolean g;
    private androidx.appcompat.widget.AppCompatImageView h;
    private androidx.appcompat.widget.AppCompatImageView i;
    private long j;
    private final kotlin.f k;
    private java.util.HashMap l;
    private com.kiyo.mobile.ui.me.bills.adapter.BillFilterPopupItemAdapter m;
    private ka.a n;

    public BillBaseMvpFragment() {
        super();
        long v0 = System.currentTimeMillis();
        this.j = v0;
        BillBaseMvpFragment$mDialogYearMonthDayBuild$2 v0 = new BillBaseMvpFragment$mDialogYearMonthDayBuild$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.k = v0;
        HashMap v0 = new HashMap();
        this.l = v0;
        BillFilterPopupItemAdapter v0 = new BillFilterPopupItemAdapter();
        this.m = v0;
    }

    private final com.jzxiang.pickerview.TimePickerDialog$a A4() {
        Object v0 = this.k.getValue();
        t.e(v0, "getValue(...)");
        return ((TimePickerDialog$a) v0);
    }

    private static final void C4(com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.i4(1);
        long v0 = System.currentTimeMillis();
        p0.j = v0;
        p0.b.smoothScrollToPosition(0);
        p0.k4();
        p0.onLazyLoadData();
    }

    private static final void D4(com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        TimePickerDialog$a p1 = p0.A4();
        TimePickerDialog p1 = p1.a();
        FragmentManager p0 = p0.getChildFragmentManager();
        p1.show(p0, "year_month_day");
    }

    private static final void E4(com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.I4();
    }

    private final boolean F4() {
        return (this instanceof BillExpenseMvpFragment);
    }

    private final void I4() {
        Ref$ObjectRef v0 = new Ref$ObjectRef();
        List v1 = this.z4();
        if (v1 == 0) {
            return;
        }
        v0.element = v1;
        if (this.n == 0) {
            View v1 = this.mView.findViewById(R.id.sp);
            int v1 = v1.getHeight();
            View v2 = this.mView.findViewById(R.id.sp);
            int v2 = v2.getWidth();
            Context v3 = this.requireContext();
            Resources v3 = v3.getResources();
            int v3 = v3.getDimensionPixelOffset(R.dimen.dp_28);
            Context v3 = this.getContext();
            a v2 = new a(v3);
            v2.D(R.anim.anim_none);
            int v4 = x.c();
            v2.F(R.layout.dialog_popup_bill_filter, v4, v1);
            v2.G(1);
            v2.s();
            Ref$ObjectRef v1 = new Ref$ObjectRef();
            View v3 = v2.w(R.id.rv);
            v1.element = v3;
            Context v5 = v2.v();
            GridLayoutManager v4 = new GridLayoutManager(v5, 3);
            ((RecyclerView) v3).setLayoutManager(v4);
            ((RecyclerView) v1.element).setAdapter(this.m);
            Context v3 = v2.v();
            Resources v3 = v3.getResources();
            float v5 = v3.getDimension(R.dimen.dp_107);
            Context v3 = v2.v();
            Resources v3 = v3.getResources();
            float v6 = v3.getDimension(R.dimen.dp_24);
            new a().<init>(v5, v6, (v2 - v3), 0, 0, 24, 0);
            ((RecyclerView) v1.element).addItemDecoration(new a());
            this.m.setNewData(((List) v0.element));
            d v4 = new d(this, v0, v1);
            this.m.setOnItemClickListener(v4);
            View v0 = v2.w(R.id.v_back);
            e v1 = new e(this);
            v0.setOnClickListener(v1);
            f v0 = new f(v2);
            v2.H(v0);
            g v0 = new g(v2);
            v2.I(v0);
            this.n = v2;
        }
        if (this.n != 0) {
            View v1 = this.mView.findViewById(R.id.iv_filter);
            this.n.J(v1, 2, 0);
        }
    }

    private static final void J4(com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment p0, kotlin.jvm.internal.Ref$ObjectRef p1, kotlin.jvm.internal.Ref$ObjectRef p2, com.chad.library.adapter.base.BaseQuickAdapter p3, android.view.View p4, int p5) {
        t.f(p0, "this$0");
        t.f(p1, "$list");
        t.f(p2, "$rv");
        p0.m.h(p5);
        Object p1 = ((List) p1.element).get(p5);
        int p1 = ((BillFilterPopupItemAdapter$a) p1).c();
        p0.G4(p1);
        if (p5 == 0) {
            if (p0.i != 0) {
                p0.i.setImageResource(R.mipmap.icon_bill_filter);
                if (p0.i != 0) {
                    p0.i.setImageResource(R.mipmap.icon_bill_filter_on);
                }
            }
            h p2 = new h(p0);
            ((RecyclerView) p2.element).post(p2);
        }
    }

    private static final void K4(com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment p0) {
        t.f(p0, "this$0");
        if (p0.n != 0) {
            p0.n.t();
        }
    }

    private static final void L4(com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.n != 0) {
            p0.n.t();
        }
    }

    private static final void M4(ka.a p0, int p1, int p2, ka.a p3) {
        t.f(p0, "$this_apply");
        View p0 = p0.w(R.id.v_back);
        ViewPropertyAnimator p0 = p0.animate();
        p0.alpha(1065353216);
    }

    private static final void N4(ka.a p0) {
        t.f(p0, "$this_apply");
        View p0 = p0.w(R.id.v_back);
        p0.setAlpha(0);
    }

    public static void l4(ka.a p0, int p1, int p2, ka.a p3) {
        BillBaseMvpFragment.M4(p0, p1, p2, p3);
    }

    public static void m4(com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment p0, android.view.View p1) {
        BillBaseMvpFragment.D4(p0, p1);
    }

    public static void n4(com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment p0, android.view.View p1) {
        BillBaseMvpFragment.C4(p0, p1);
    }

    public static void o4(com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment p0, android.view.View p1) {
        BillBaseMvpFragment.E4(p0, p1);
    }

    public static void p4(ka.a p0) {
        BillBaseMvpFragment.N4(p0);
    }

    public static void q4(com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment p0, kotlin.jvm.internal.Ref$ObjectRef p1, kotlin.jvm.internal.Ref$ObjectRef p2, com.chad.library.adapter.base.BaseQuickAdapter p3, android.view.View p4, int p5) {
        BillBaseMvpFragment.J4(p0, p1, p2, p3, p4, p5);
    }

    public static void r4(com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment p0) {
        BillBaseMvpFragment.K4(p0);
    }

    public static void s4(com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment p0, android.view.View p1) {
        BillBaseMvpFragment.L4(p0, p1);
    }

    public static final androidx.appcompat.widget.AppCompatImageView t4(com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment p0) {
        return p0.h;
    }

    public static final java.util.HashMap u4(com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment p0) {
        return p0.l;
    }

    public static final boolean v4(com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment p0) {
        boolean p0 = p0.F4();
        return p0;
    }

    public static final boolean w4(com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment p0) {
        return p0.g;
    }

    public static final void x4(com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment p0, boolean p1) {
        p0.g = p1;
    }

    public void B(String p0) {
        c.e(this, p0);
    }

    public void B0(com.tongdaxing.xchat_core.bean.bills.ExpendListInfo p0) {
        a.d(this, p0);
    }

    protected final long B4() {
        return this.j;
    }

    public void G0(p4.a p0, String p1) {
        c.b(this, p0, p1);
    }

    protected void G4(int p0) {
        return;
    }

    protected final void H4(java.util.Map p0) {
        if (p0 != 0) {
            int v1 = p0.size();
            ArrayList v0 = new ArrayList(v1);
            Set p0 = p0.entrySet();
            Iterator p0 = p0.iterator();
            boolean v1 = p0.hasNext();
            if (v1 != 0) {
                Object v1 = p0.next();
                Object v3 = ((Map$Entry) v1).getKey();
                Object v1 = ((Map$Entry) v1).getValue();
                Object v1 = this.l.put(v3, v1);
                v0.add(((Long) v1));
                // loop back -> :goto_13
            }
        }
    }

    public void K2(String p0, String p1, String p2, String p3) {
        c.d(this, p0, p1, p2, p3);
    }

    public void P0(p4.a p0, String p1) {
        c.a(this, p0, p1);
    }

    public void Q3() {
        BillBaseMvpFragment$a v1 = new BillBaseMvpFragment$a(this);
        e$a v1 = e$a.b(v1);
        int v2 = DisplayUtils.dip2px(this.mContext, 1110704128);
        e$a v1 = v1.e(v2);
        t.e(this.mContext, "mContext");
        boolean v2 = f.a(this.mContext);
        e$a v1 = v1.c((v2 ^ 1));
        int v2 = a.getColor(this.mContext, R.color.colorPrimaryDark);
        e$a v1 = v1.d(v2);
        e v1 = v1.a();
        this.b.addItemDecoration(v1);
    }

    public void S2(java.util.List p0) {
        a.e(this, p0);
    }

    protected void Z3() {
        BillBaseMvpFragment$b v1 = new BillBaseMvpFragment$b(this);
        this.b.addOnScrollListener(v1);
    }

    public void b2(java.util.List p0) {
        a.c(this, p0);
    }

    protected void c4() {
        View v0 = this.mView.findViewById(R.id.iv_go_today);
        a v1 = new a(this);
        ((AppCompatImageView) v0).setOnClickListener(v1);
        this.h = ((AppCompatImageView) v0);
        View v0 = this.mView.findViewById(R.id.tv_date);
        b v1 = new b(this);
        v0.setOnClickListener(v1);
        View v0 = this.mView.findViewById(R.id.iv_filter);
        this.i = ((AppCompatImageView) v0);
        List v0 = this.z4();
        if (v0 == 0) {
            c.i(this.i);
        }
        if (this.i != 0) {
            c v1 = new c(this);
            this.i.setOnClickListener(v1);
        }
    }

    public int getRootLayoutId() {
        return R.layout.fragment_bill_base;
    }

    public void o0(java.util.List p0) {
        a.a(this, p0);
    }

    public void onDestroyView() {
        TimePickerDialog$a v0 = this.A4();
        v0.b(0);
        if (this.b != 0) {
            this.b.clearOnScrollListeners();
        }
        this.y4();
        this.onDestroyView();
    }

    public void s(com.tongdaxing.xchat_core.pay.bean.WalletInfo p0, boolean p1) {
        c.f(this, p0, p1);
    }

    public void t2(com.tongdaxing.xchat_core.bean.bills.ExpendListInfo p0) {
        a.b(this, p0);
    }

    public void w(com.jzxiang.pickerview.TimePickerDialog p0, long p1) {
        this.i4(1);
        Calendar p0 = Calendar.getInstance();
        long v0 = p0.getTimeInMillis();
        if (Double.compare(p1, v0) > 0) {
            long p0 = p0.getTimeInMillis();
            this.j = p0;
        } else {
            this.j = p1;
        }
        this.k4();
        this.onLazyLoadData();
    }

    protected final void y4() {
        this.l.clear();
    }

    public void z1(String p0) {
        c.c(this, p0);
    }

    protected java.util.List z4() {
        return 0;
    }

    // === Inner / Anonymous Class: BillBaseMvpFragment$a ===
    // Source file: SourceFile
    public final class BillBaseMvpFragment$a implements z7.d {
        final com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment a;

        BillBaseMvpFragment$a(com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment p0) {
            this.a = p0;
            super();
        }

        public String a(int p0) {
            List v0 = ((BillBaseAdapter) this.a.c).getData();
            if (p0 >= 0) {
                int v1 = v0.size();
                if (p0 < v1) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object v0 = 0.get(p0);
                    if (((BaseBillInfo) v0) != 0) {
                        List v0 = ((BillBaseAdapter) this.a.c).getData();
                        Object p0 = v0.get(p0);
                        long v0 = ((BaseBillInfo) p0).getRecordTime();
                        String v2 = TimeUtils.getDateTimeString(v0, 0, "yyyy-MM-dd");
                    }
                }
                if (v2 == 0) {
                }
                return "";
            }
        }

        public android.view.View b(int p0) {
            if (((BillBaseAdapter) this.a.c) != 0) {
                List v2 = ((BillBaseAdapter) this.a.c).getData();
                boolean v2 = a.b(v2);
                if (v2 != 0) {
                    List v2 = ((BillBaseAdapter) this.a.c).getData();
                    int v2 = v2.size();
                    if (v2 > p0) {
                        if (p0 >= 0) {
                        } else {
                        }
                        if (0 != 0) {
                        } else {
                        }
                        if (0 != 0) {
                            LayoutInflater v2 = this.a.getLayoutInflater();
                            View v1 = v2.inflate(R.layout.item_group, 0, 0);
                            List v2 = ((BillBaseAdapter) this.a.c).getData();
                            Object p0 = v2.get(p0);
                            long v5 = ((BaseBillInfo) p0).getRecordTime();
                            String p0 = TimeUtils.getDateTimeString(v5, v6, "yyyy-MM-dd");
                            View v2 = v1.findViewById(R.id.tv_time);
                            ((TextView) v2).setText(p0);
                            boolean v2 = BillBaseMvpFragment.v4(this.a);
                            if (v2 != 0) {
                                View v2 = v1.findViewById(R.id.tv_total);
                                HashMap v5 = BillBaseMvpFragment.u4(this.a);
                                Object p0 = v5.get(p0);
                                if (((Long) p0) == 0) {
                                    Long p0 = Long.valueOf(0, v6);
                                }
                                long v5 = p0.longValue();
                                String p0 = String.valueOf(v5, v6);
                                new Object[][1][0] = p0;
                                String p0 = this.a.getString(R.string.bill_expenditure, new Object[][1]);
                                ((TextView) v2).setText(p0);
                            }
                        }
                        return v1;
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: BillBaseMvpFragment$b ===
    // Source file: SourceFile
    public final class BillBaseMvpFragment$b extends androidx.recyclerview.widget.RecyclerView$OnScrollListener {
        final com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment a;

        BillBaseMvpFragment$b(com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment p0) {
            this.a = p0;
            super();
        }

        public void onScrolled(androidx.recyclerview.widget.RecyclerView p0, int p1, int p2) {
            t.f(p0, "recyclerView");
            this.onScrolled(p0, p1, p2);
            if (p2 > 0) {
                boolean v2 = BillBaseMvpFragment.w4(this.a);
                if (v2 == 0) {
                    BillBaseMvpFragment.x4(this.a, 1);
                    AppCompatImageView p2 = BillBaseMvpFragment.t4(this.a);
                    if (p2 != 0) {
                        // array init new float[][2] = { 0, 1133903872 };
                        ObjectAnimator p2 = ObjectAnimator.ofFloat(p2, "translationY", new float[][2]);
                        ObjectAnimator p0 = p2.setDuration(200, p1);
                        p0.start();
                        if (p2 < 0) {
                            boolean p2 = BillBaseMvpFragment.w4(this.a);
                            if (p2 != 0) {
                                BillBaseMvpFragment.x4(this.a, 0);
                                AppCompatImageView p2 = BillBaseMvpFragment.t4(this.a);
                                if (p2 != 0) {
                                    // array init new float[][new float[][2]] = { 1133903872, 0 };
                                    ObjectAnimator p2 = ObjectAnimator.ofFloat(p2, "translationY", new float[][new float[][2]]);
                                    ObjectAnimator p0 = p2.setDuration(p0, p1);
                                    p0.start();
                                }
                            }
                        }
                    }
                    return;
                }
            }
        }

    }
}
