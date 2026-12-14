package com.kiyo.mobile.ui.me.wallet.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.me.wallet.adapter.FirstChargeRewardAdapter;
import com.kiyo.mobile.ui.me.wallet.presenter.ChargePresenter;
import com.tongdaxing.xchat_core.pay.bean.FirstChargeInfo;
import com.tongdaxing.xchat_core.pay.bean.FirstChargeRewardInfo;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;
import vb.e;

@b(ChargePresenter.class)
public final class MonthFirstChargeRewardListFragment extends BaseMvpListFragment<FirstChargeRewardAdapter, yb.a, ChargePresenter> implements yb.a, BaseQuickAdapter.OnItemClickListener {
    public static final a i = new a(null);
    private FirstChargeInfo g;
    private e h;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final MonthFirstChargeRewardListFragment a(FirstChargeInfo firstChargeInfo) {
            r.h(firstChargeInfo, "chargeInfoInfo");
            MonthFirstChargeRewardListFragment monthFirstChargeRewardListFragment = new MonthFirstChargeRewardListFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("CHARGE_DATA", firstChargeInfo);
            monthFirstChargeRewardListFragment.setArguments(bundle);
            return monthFirstChargeRewardListFragment;
        }

        private a() {
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public boolean I5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public boolean J5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void O5() {
        ((FirstChargeRewardAdapter) this.c).setOnItemClickListener(this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void P5() {
        FirstChargeInfo firstChargeInfo = this.g;
        if (firstChargeInfo != null) {
            List awards = firstChargeInfo.getAwards();
            r.g(awards, "getAwards(...)");
            if (awards.isEmpty()) {
                firstChargeInfo = null;
            }
            if (firstChargeInfo != null) {
                ((FirstChargeRewardAdapter) this.c).setNewData(firstChargeInfo.getAwards());
            }
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected RecyclerView.LayoutManager Q5() {
        Context context = this.mContext;
        r.g(context, "mContext");
        return new NoBugGridLayoutManager(context, 3, 0, false, 12, null);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void R5() {
    }

    public final void a6(e eVar) {
        r.h(eVar, "delegate");
        this.h = eVar;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public FirstChargeRewardAdapter N5() {
        return new FirstChargeRewardAdapter();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.g = arguments.getParcelable("CHARGE_DATA");
        }
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        e eVar;
        FirstChargeInfo firstChargeInfo = this.g;
        if (firstChargeInfo != null) {
            List awards = firstChargeInfo.getAwards();
            r.g(awards, "getAwards(...)");
            if (awards.isEmpty() || firstChargeInfo.getAwards().size() <= i2) {
                firstChargeInfo = null;
            }
            if (firstChargeInfo == null || (eVar = this.h) == null) {
                return;
            }
            eVar.u2((FirstChargeRewardInfo) firstChargeInfo.getAwards().get(i2));
        }
    }
}