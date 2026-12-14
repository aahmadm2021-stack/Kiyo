package com.kiyo.mobile.room.egg.fragment;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.egg.IPlantRewardListView;
import com.kiyo.mobile.presenter.egg.PlantRewardListPresenter;
import com.kiyo.mobile.room.egg.adapter.PlantRewordListAdapter;
import com.kiyo.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;

@b(PlantRewardListPresenter.class)
public final class MyPlantRewordFragment extends BaseMvpListFragment<PlantRewordListAdapter, IPlantRewardListView, PlantRewardListPresenter> implements IPlantRewardListView {
    public static final a g = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final MyPlantRewordFragment a() {
            return new MyPlantRewordFragment();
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
        getMvpPresenter().getPoundEggRewordRecord(K5());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected RecyclerView.LayoutManager Q5() {
        Context context = this.mContext;
        r.g(context, "mContext");
        return new NoBugLinearLayoutManager(context, 0, false, 6, null);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void U5() {
        getMvpPresenter().getPoundEggRewordRecord(K5());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public PlantRewordListAdapter N5() {
        return new PlantRewordListAdapter();
    }

    @Override // com.kiyo.mobile.presenter.egg.IPlantRewardListView
    public void onGetPoundEggRewordRecordSuccess(List list) {
        F5(list);
    }
}