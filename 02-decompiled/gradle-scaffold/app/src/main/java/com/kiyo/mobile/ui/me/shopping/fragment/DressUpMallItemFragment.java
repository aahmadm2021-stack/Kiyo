package com.kiyo.mobile.ui.me.shopping.fragment;

import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.hi.dhl.binding.databind.b;
import com.juxiao.library_utils.DisplayUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.shopping.DressUpPresenter;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity;
import com.kiyo.mobile.ui.me.shopping.adapter.DressUpMallItemAdapter;
import com.tongdaxing.erban.databinding.FragmentDressUpMallBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import e9.b;
import hb.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.s;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.z;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.reflect.l;
import n7.a;
import n7.b;
import n7.c;
import n7.d;
import p7.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListFragment<Lcom/kiyo/mobile/ui/me/shopping/adapter/DressUpMallItemAdapter;Lp7/b;Lcom/kiyo/mobile/presenter/shopping/DressUpPresenter;>;Lp7/b;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemClickListener;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemChildClickListener;
@b("Lcom/kiyo/mobile/presenter/shopping/DressUpPresenter;")
public final class DressUpMallItemFragment extends com.kiyo.mobile.base.fragment.BaseMvpListFragment implements p7.b, com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener, com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener {
    public static final com.kiyo.mobile.ui.me.shopping.fragment.DressUpMallItemFragment$a k;
    static final kotlin.reflect.j[] l;
    private final com.hi.dhl.binding.databind.b g;
    private com.tongdaxing.xchat_core.bean.user.DressUpInfo h;
    public com.kiyo.mobile.ui.me.shopping.fragment.a i;
    private final com.tongdaxing.erban.libcommon.ext.n j;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(DressUpMallItemFragment.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/FragmentDressUpMallBinding;", 0);
        l v1 = w.h(v1);
        new j[][2][0] = v1;
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(DressUpMallItemFragment.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/ui/me/shopping/fragment/DressUpMallItemFragmentDelegate;", 0);
        h v1 = w.e(v1);
        new j[][2][1] = v1;
        DressUpMallItemFragment.l = new j[][2];
        DressUpMallItemFragment$a v0 = new DressUpMallItemFragment$a(0);
        DressUpMallItemFragment.k = v0;
    }

    public DressUpMallItemFragment() {
        super();
        new b().<init>(FragmentDressUpMallBinding.class, this, 0, 4, 0);
        this.g = new b();
        n v0 = new n();
        this.j = v0;
    }

    public static void l4(com.kiyo.mobile.ui.me.shopping.fragment.DressUpMallItemFragment p0, android.view.View p1) {
        DressUpMallItemFragment.t4(p0, p1);
    }

    public static void m4(com.kiyo.mobile.ui.me.shopping.fragment.DressUpMallItemFragment p0, android.view.View p1) {
        DressUpMallItemFragment.s4(p0, p1);
    }

    public static void n4(com.kiyo.mobile.ui.me.shopping.fragment.DressUpMallItemFragment p0, com.tongdaxing.xchat_core.bean.user.DressUpInfo p1) {
        DressUpMallItemFragment.y4(p0, p1);
    }

    private final com.tongdaxing.erban.databinding.FragmentDressUpMallBinding o4() {
        ViewDataBinding v0 = this.g.f(this, DressUpMallItemFragment.l[0]);
        return ((FragmentDressUpMallBinding) v0);
    }

    private static final void s4(com.kiyo.mobile.ui.me.shopping.fragment.DressUpMallItemFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.h != 0) {
            t.e(p0.mContext, "mContext");
            a p0 = p0.q4();
            int p0 = p0.a();
            GiveAwayGoodsActivity.g.a(p0.mContext, p0, p0.h);
        }
    }

    private static final void t4(com.kiyo.mobile.ui.me.shopping.fragment.DressUpMallItemFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.h != 0) {
            p0.x4(p0.h);
        }
    }

    private final void u4(com.tongdaxing.xchat_core.bean.user.DressUpInfo p0, boolean p1) {
        if (p1 != 0) {
            return;
        }
        this.h = p0;
        FragmentDressUpMallBinding p1 = this.o4();
        String v1 = this.getString(R.string.valid_period);
        t.e(v1, "getString(...)");
        int v4 = p0.getGoldPrice();
        Integer v4 = Integer.valueOf(v4);
        new Object[][2][0] = v4;
        String v5 = p0.getEffectiveTime();
        new Object[][2][1] = v5;
        Object[] v2 = Arrays.copyOf(new Object[][2], 2);
        String v0 = String.format(Locale.ENGLISH, v1, v2);
        t.e(v0, "format(locale, format, *args)");
        p1.tvCarPrice.setText(v0);
        FragmentDressUpMallBinding p1 = this.o4();
        boolean v0 = p0.isPurchased();
        if (v0 == 0) {
            boolean p0 = p0.isPurchasedAndWear();
            if (p0 != 0) {
            } else {
            } else {
            }
            String p0 = this.getString(R.string.txt_renewal_fee);
            p1.buy.setText(p0);
        }
    }

    private final void x4(com.tongdaxing.xchat_core.bean.user.DressUpInfo p0) {
        int v1 = p0.getGoldPrice();
        String v1 = String.valueOf(v1);
        new Object[][3][0] = v1;
        a v1 = this.q4();
        boolean v1 = v1.c();
        if (v1 != 0) {
            String v1 = p0.getHeadwearName();
        } else {
            String v1 = p0.getCarName();
        }
        new Object[][3][1] = v1;
        String v3 = p0.getEffectiveTime();
        new Object[][3][2] = v3;
        String v0 = this.getString(R.string.buy_mail_item, new Object[][3]);
        t.e(v0, "getString(...)");
        i v1 = this.getDialogManager();
        c v3 = new c(this, p0);
        v1.x(v0, 1, v3);
    }

    private static final void y4(com.kiyo.mobile.ui.me.shopping.fragment.DressUpMallItemFragment p0, com.tongdaxing.xchat_core.bean.user.DressUpInfo p1) {
        t.f(p0, "this$0");
        t.f(p1, "$dressUpInfo");
        i v0 = p0.getDialogManager();
        v0.y();
        AbstractMvpPresenter v0 = p0.getMvpPresenter();
        a v1 = p0.q4();
        int v1 = v1.a();
        int v2 = p1.getIsPurse();
        a p0 = p0.q4();
        boolean p0 = p0.c();
        if (p0 != 0) {
            int p0 = p1.getHeadwearId();
        } else {
            int p0 = p1.getCarId();
        }
        ((DressUpPresenter) v0).onPurseDressUp(v1, v2, p0);
    }

    public boolean U3() {
        return 0;
    }

    public void V2(int p0) {
        a.b(this, p0);
    }

    public com.chad.library.adapter.base.BaseQuickAdapter Y3() {
        DressUpMallItemAdapter v0 = this.r4();
        return v0;
    }

    protected void Z3() {
        FragmentDressUpMallBinding v0 = this.o4();
        a v1 = new a(this);
        v0.give.setOnClickListener(v1);
        FragmentDressUpMallBinding v0 = this.o4();
        b v1 = new b(this);
        v0.buy.setOnClickListener(v1);
        ((DressUpMallItemAdapter) this.c).setOnItemClickListener(this);
        ((DressUpMallItemAdapter) this.c).setOnItemChildClickListener(this);
        FragmentDressUpMallBinding v0 = this.o4();
        a v1 = this.q4();
        boolean v1 = v1.b();
        c.o(v0.llBottom, (v1 ^ 1));
    }

    protected androidx.recyclerview.widget.RecyclerView$LayoutManager b4() {
        t.e(this.mContext, "mContext");
        new NoBugGridLayoutManager().<init>(this.mContext, 2, 0, 0, 12, 0);
        return new NoBugGridLayoutManager();
    }

    protected void c4() {
        int v0 = DisplayUtils.dip2px(this.mContext, 1086324736);
        this.b.setPadding(v0, 0, v0, 0);
    }

    protected void f4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        t.e(v0, "getMvpPresenter(...)");
        a v1 = this.q4();
        int v1 = v1.a();
        DressUpPresenter.getDressUpData$default(((DressUpPresenter) v0), v1, 0, 2, 0);
    }

    public void g4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        t.e(v0, "getMvpPresenter(...)");
        a v1 = this.q4();
        int v1 = v1.a();
        DressUpPresenter.getDressUpData$default(((DressUpPresenter) v0), v1, 0, 2, 0);
    }

    public int getRootLayoutId() {
        return R.layout.fragment_dress_up_mall;
    }

    public void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        Bundle p0 = this.getArguments();
        if (p0 != 0) {
            int v1 = p0.getInt("DATA_DRESS_TYPE", 0);
            boolean p0 = p0.getBoolean("DATA_IS_BACK_PACK", 0);
            a p0 = a.c.a(v1, p0);
            this.w4(p0);
        }
    }

    public void onDestroyView() {
        int v0 = ((DressUpMallItemAdapter) this.c).i();
        if (v0 != -2) {
            a v1 = this.q4();
            boolean v1 = v1.b();
            if (v1 == 0) {
            } else {
                AbstractMvpPresenter v1 = this.getMvpPresenter();
                a v2 = this.q4();
                int v2 = v2.a();
                ((DressUpPresenter) v1).onChangeDressUpState(v2, v0);
            } else {
                StringBuilder v2 = new StringBuilder();
                v2.append("onDestroyView -- selectDressUpId : ");
                v2.append(v0);
                String v0 = v2.toString();
                LogUtil.d(this.TAG, v0);
            }
            this.onDestroyView();
        }
    }

    public void onGetAttentionListResult(java.util.List p0) {
        a.c(this, p0);
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        List p0 = ((DressUpMallItemAdapter) this.c).getData();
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
                    if (((DressUpInfo) p0) != 0) {
                        if (p1 != 0) {
                            int p1 = p1.getId();
                            Integer v0 = Integer.valueOf(p1);
                        }
                        if (v0 == 0) {
                        } else {
                            int p1 = v0.intValue();
                            if (p1 == R.id.play) {
                                d p1 = this.p4();
                                if (p1 != 0) {
                                p1.k0(((DressUpInfo) p0));
                                if (v0 == 0) {
                                } else {
                                int p1 = v0.intValue();
                                if (p1 != R.id.tv_car_type) { /* -> :cond_70 */ }
                                this.u4(((DressUpInfo) p0), 0);
                                ((DressUpMallItemAdapter) this.c).m(((DressUpInfo) p0), p2);
                                d p1 = this.p4();
                                if (p1 == 0) { /* -> :cond_7f */ }
                                p1.m0(((DressUpInfo) p0));
                                } else {
                                if (v0 != 0) { /* -> :cond_73 */ }
                                int p1 = v0.intValue();
                                if (p1 != R.id.bt_renew) { /* -> :cond_7f */ }
                                this.x4(((DressUpInfo) p0));
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        List p0 = ((DressUpMallItemAdapter) this.c).getData();
        t.c(p0);
        boolean p1 = ((Collection) p0).isEmpty();
        if ((p1 ^ 1) != 0) {
            if (p2 >= 0) {
                int p1 = p0.size();
                if (p2 < p1) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p0 = 0.get(p2);
                    if (((DressUpInfo) p0) != 0) {
                        this.h = ((DressUpInfo) p0);
                        int v0 = ((DressUpMallItemAdapter) this.c).j();
                        if (v0 == p2) {
                            LogUtil.d(this.TAG, "click the same item.");
                            return;
                        }
                        this.u4(this.TAG, 0);
                        ((DressUpMallItemAdapter) this.c).l(this.TAG, p2);
                        d p2 = this.p4();
                        if (p2 != 0) {
                            a v0 = this.q4();
                            boolean v0 = v0.c();
                            if (v0 != 0) {
                            }
                            if (p2 != 0) {
                                p2.m0(this.TAG);
                            }
                        }
                    }
                }
            }
        }
    }

    protected void onLazyLoadData() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        t.e(v0, "getMvpPresenter(...)");
        a v1 = this.q4();
        int v1 = v1.a();
        DressUpPresenter.getDressUpData$default(((DressUpPresenter) v0), v1, 0, 2, 0);
    }

    public final n7.d p4() {
        Object v0 = this.j.a(this, DressUpMallItemFragment.l[1]);
        return ((d) v0);
    }

    public final com.kiyo.mobile.ui.me.shopping.fragment.a q4() {
        if (this.i != 0) {
            return this.i;
        }
        t.x("_uiModel");
        return 0;
    }

    protected com.kiyo.mobile.ui.me.shopping.adapter.DressUpMallItemAdapter r4() {
        a v1 = this.q4();
        int v1 = v1.a();
        a v2 = this.q4();
        boolean v2 = v2.b();
        DressUpMallItemAdapter v0 = new DressUpMallItemAdapter(v1, v2);
        return v0;
    }

    public final void v4(n7.d p0) {
        this.j.b(this, DressUpMallItemFragment.l[1], p0);
    }

    public final void w4(com.kiyo.mobile.ui.me.shopping.fragment.a p0) {
        t.f(p0, "<set-?>");
        this.i = p0;
    }

    public void z2(java.util.List p0, com.tongdaxing.xchat_core.bean.user.DressUpInfo p1, int p2, boolean p3) {
        if (p0 != 0) {
            a p1 = this.q4();
            boolean p1 = p1.b();
            if (p1 != 0) {
                ArrayList p1 = new ArrayList();
                Iterator p0 = ((Iterable) p0).iterator();
                boolean p2 = p0.hasNext();
                if (p2 != 0) {
                    Object p2 = p0.next();
                    int v1 = ((DressUpInfo) p2).getIsPurse();
                    if (v1 != 0) {
                    }
                    if (1 == 0) { /* -> :cond_17 */ }
                    p1.add(p2);
                    // loop back -> :goto_17
                }
                DressUpMallItemFragment$b p0 = new DressUpMallItemFragment$b();
                List p0 = s.f0(p1, p0);
                Iterator p1 = p0.iterator();
                boolean v1 = p1.hasNext();
                if (v1 != 0) {
                    Object v2 = p1.next();
                    boolean v3 = ((DressUpInfo) v2).isPurchasedAndWear();
                    if (v3 != 0) {
                    } else {
                        // loop back -> :goto_40
                    }
                    if (0 != 0) {
                        ((DressUpMallItemAdapter) this.c).k(0, 1, p3);
                        this.u4(0, p3);
                    }
                    this.R3(p0);
                    this.R3(p0);
                }
            }
        }
    }

    // === Inner / Anonymous Class: DressUpMallItemFragment$a ===
    // Source file: SourceFile
    public final class DressUpMallItemFragment$a {
        private DressUpMallItemFragment$a() {
            super();
        }

        public DressUpMallItemFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.me.shopping.fragment.DressUpMallItemFragment a(int p0, boolean p1) {
            DressUpMallItemFragment v0 = new DressUpMallItemFragment();
            Bundle v1 = new Bundle();
            v1.putInt("DATA_DRESS_TYPE", p0);
            v1.putBoolean("DATA_IS_BACK_PACK", p1);
            v0.setArguments(v1);
            return v0;
        }

    }

    // === Inner / Anonymous Class: DressUpMallItemFragment$b ===
    // Source file: SourceFile
    public final class DressUpMallItemFragment$b implements java.util.Comparator {
        public DressUpMallItemFragment$b() {
            super();
        }

        public final int compare(Object p0, Object p1) {
            long v0 = ((DressUpInfo) p1).getCreateTime();
            Long p1 = Long.valueOf(v0, v1);
            long v0 = ((DressUpInfo) p0).getCreateTime();
            Long p0 = Long.valueOf(v0, v1);
            int p0 = a.a(p1, p0);
            return p0;
        }

    }
}
