package com.kiyo.mobile.room.egg.fragment;

import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.egg.PlantRewardListPresenter;
import com.kiyo.mobile.presenter.egg.b;
import com.kiyo.mobile.room.egg.adapter.PlantRewordListAdapter;
import com.kiyo.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import e9.b;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListFragment<Lcom/kiyo/mobile/room/egg/adapter/PlantRewordListAdapter;Lcom/kiyo/mobile/presenter/egg/IPlantRewardListView;Lcom/kiyo/mobile/presenter/egg/PlantRewardListPresenter;>;Lcom/kiyo/mobile/presenter/egg/IPlantRewardListView;
@b("Lcom/kiyo/mobile/presenter/egg/PlantRewardListPresenter;")
public final class MyPlantRewordFragment extends com.kiyo.mobile.base.fragment.BaseMvpListFragment implements com.kiyo.mobile.presenter.egg.IPlantRewardListView {
    public static final com.kiyo.mobile.room.egg.fragment.MyPlantRewordFragment$a g;

    static {
        MyPlantRewordFragment$a v0 = new MyPlantRewordFragment$a(0);
        MyPlantRewordFragment.g = v0;
    }

    public MyPlantRewordFragment() {
        super();
    }

    public boolean U3() {
        return 0;
    }

    public boolean V3() {
        return 0;
    }

    public com.chad.library.adapter.base.BaseQuickAdapter Y3() {
        PlantRewordListAdapter v0 = this.l4();
        return v0;
    }

    public void a4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        ((PlantRewardListPresenter) v0).getPoundEggRewordRecord(v1);
    }

    protected androidx.recyclerview.widget.RecyclerView$LayoutManager b4() {
        t.e(this.mContext, "mContext");
        new NoBugLinearLayoutManager().<init>(this.mContext, 0, 0, 6, 0);
        return new NoBugLinearLayoutManager();
    }

    protected void f4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        ((PlantRewardListPresenter) v0).getPoundEggRewordRecord(v1);
    }

    protected com.kiyo.mobile.room.egg.adapter.PlantRewordListAdapter l4() {
        PlantRewordListAdapter v0 = new PlantRewordListAdapter();
        return v0;
    }

    public void onGetPoundEggRewordRecordSuccess(java.util.List p0) {
        this.R3(p0);
    }

    public void showPoundEggGifts(java.util.List p0) {
        b.b(this, p0);
    }

    // === Inner / Anonymous Class: MyPlantRewordFragment$a ===
    // Source file: SourceFile
    public final class MyPlantRewordFragment$a {
        private MyPlantRewordFragment$a() {
            super();
        }

        public MyPlantRewordFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.egg.fragment.MyPlantRewordFragment a() {
            MyPlantRewordFragment v0 = new MyPlantRewordFragment();
            return v0;
        }

    }
}
