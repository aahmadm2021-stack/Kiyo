package com.kiyo.mobile.room.egg.fragment;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.egg.PlantRewardListPresenter;
import com.kiyo.mobile.presenter.egg.b;
import com.kiyo.mobile.room.egg.adapter.PlantRewardListAdapter;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import e9.b;
import kotlin.jvm.internal.t;
import z7.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListFragment<Lcom/kiyo/mobile/room/egg/adapter/PlantRewardListAdapter;Lcom/kiyo/mobile/presenter/egg/IPlantRewardListView;Lcom/kiyo/mobile/presenter/egg/PlantRewardListPresenter;>;Lcom/kiyo/mobile/presenter/egg/IPlantRewardListView;
@b("Lcom/kiyo/mobile/presenter/egg/PlantRewardListPresenter;")
public final class PlantRewardListFragment extends com.kiyo.mobile.base.fragment.BaseMvpListFragment implements com.kiyo.mobile.presenter.egg.IPlantRewardListView {
    public static final com.kiyo.mobile.room.egg.fragment.PlantRewardListFragment$a g;

    static {
        PlantRewardListFragment$a v0 = new PlantRewardListFragment$a(0);
        PlantRewardListFragment.g = v0;
    }

    public PlantRewardListFragment() {
        super();
    }

    public boolean U3() {
        return 0;
    }

    public boolean V3() {
        return 0;
    }

    public com.chad.library.adapter.base.BaseQuickAdapter Y3() {
        PlantRewardListAdapter v0 = this.l4();
        return v0;
    }

    public void a4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((PlantRewardListPresenter) v0).getPoundEggGifts();
    }

    protected androidx.recyclerview.widget.RecyclerView$LayoutManager b4() {
        t.e(this.mContext, "mContext");
        new NoBugGridLayoutManager().<init>(this.mContext, 3, 0, 0, 12, 0);
        return new NoBugGridLayoutManager();
    }

    protected com.kiyo.mobile.room.egg.adapter.PlantRewardListAdapter l4() {
        PlantRewardListAdapter v0 = new PlantRewardListAdapter();
        return v0;
    }

    public void onGetPoundEggRewordRecordSuccess(java.util.List p0) {
        b.a(this, p0);
    }

    public void onViewCreated(android.view.View p0, android.os.Bundle p1) {
        t.f(p0, "view");
        this.onViewCreated(p0, p1);
        Context p1 = this.requireContext();
        int p1 = DisplayUtils.dip2px(p1, 1102053376);
        Context v1 = this.requireContext();
        int v1 = DisplayUtils.dip2px(v1, 1101004800);
        Context v3 = this.requireContext();
        int v0 = DisplayUtils.dip2px(v3, 1102053376);
        this.b.setPadding(p1, v1, v0, 0);
        Context v0 = this.requireContext();
        int v0 = DisplayUtils.dip2px(v0, 1119879168);
        Context v0 = this.requireContext();
        int v0 = DisplayUtils.dip2px(v0, 1101004800);
        new a().<init>(((float) v0), ((float) v0), 0, 0, 1);
        this.b.addItemDecoration(new a());
    }

    public void showPoundEggGifts(java.util.List p0) {
        this.R3(p0);
    }

    // === Inner / Anonymous Class: PlantRewardListFragment$a ===
    // Source file: SourceFile
    public final class PlantRewardListFragment$a {
        private PlantRewardListFragment$a() {
            super();
        }

        public PlantRewardListFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.egg.fragment.PlantRewardListFragment a() {
            PlantRewardListFragment v0 = new PlantRewardListFragment();
            return v0;
        }

    }
}
