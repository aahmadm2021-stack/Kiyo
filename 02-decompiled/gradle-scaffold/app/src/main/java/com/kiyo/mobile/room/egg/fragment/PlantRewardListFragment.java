package com.kiyo.mobile.room.egg.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.juxiao.androidx.widget.f;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.egg.IPlantRewardListView;
import com.kiyo.mobile.presenter.egg.PlantRewardListPresenter;
import com.kiyo.mobile.room.egg.adapter.PlantRewardListAdapter;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;

@b(PlantRewardListPresenter.class)
public final class PlantRewardListFragment extends BaseMvpListFragment<PlantRewardListAdapter, IPlantRewardListView, PlantRewardListPresenter> implements IPlantRewardListView {
    public static final a g = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final PlantRewardListFragment a() {
            return new PlantRewardListFragment();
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
        getMvpPresenter().getPoundEggGifts();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected RecyclerView.LayoutManager Q5() {
        Context context = this.mContext;
        r.g(context, "mContext");
        return new NoBugGridLayoutManager(context, 3, 0, false, 12, null);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public PlantRewardListAdapter N5() {
        return new PlantRewardListAdapter();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onViewCreated(View view, Bundle bundle) {
        r.h(view, "view");
        super.onViewCreated(view, bundle);
        this.b.setPadding(f.a(requireContext(), 22.0f), f.a(requireContext(), 20.0f), f.a(requireContext(), 22.0f), 0);
        this.b.addItemDecoration(new nc.a(f.a(requireContext(), 96.0f), f.a(requireContext(), 20.0f), 0, false, true));
    }

    @Override // com.kiyo.mobile.presenter.egg.IPlantRewardListView
    public void showPoundEggGifts(List list) {
        F5(list);
    }
}