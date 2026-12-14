package com.kiyo.mobile.room.egg.fragment;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.egg.IPlantBeanRuleListView;
import com.kiyo.mobile.presenter.egg.PlantBeanRuleListPresenter;
import com.kiyo.mobile.room.egg.adapter.PlantRuleListAdapter;
import com.kiyo.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;

@b(PlantBeanRuleListPresenter.class)
public final class PlantRuleListFragment extends BaseMvpListFragment<PlantRuleListAdapter, IPlantBeanRuleListView, PlantBeanRuleListPresenter> implements IPlantBeanRuleListView {
    public static final a g = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final PlantRuleListFragment a() {
            return new PlantRuleListFragment();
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
    public void P5() {
        getMvpPresenter().getRuleList();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected RecyclerView.LayoutManager Q5() {
        Context context = this.mContext;
        r.g(context, "mContext");
        return new NoBugLinearLayoutManager(context, 0, false, 6, null);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void U5() {
        getMvpPresenter().getRuleList();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public PlantRuleListAdapter N5() {
        return new PlantRuleListAdapter();
    }

    @Override // com.kiyo.mobile.presenter.egg.IPlantBeanRuleListView
    public void showRuleList(List list) {
        F5(list);
    }
}