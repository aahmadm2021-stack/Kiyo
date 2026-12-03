package com.kiyo.mobile.room.egg.fragment;

import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.egg.PlantBeanRuleListPresenter;
import com.kiyo.mobile.room.egg.adapter.PlantRuleListAdapter;
import com.kiyo.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import e9.b;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListFragment<Lcom/kiyo/mobile/room/egg/adapter/PlantRuleListAdapter;Lcom/kiyo/mobile/presenter/egg/IPlantBeanRuleListView;Lcom/kiyo/mobile/presenter/egg/PlantBeanRuleListPresenter;>;Lcom/kiyo/mobile/presenter/egg/IPlantBeanRuleListView;
@b("Lcom/kiyo/mobile/presenter/egg/PlantBeanRuleListPresenter;")
public final class PlantRuleListFragment extends com.kiyo.mobile.base.fragment.BaseMvpListFragment implements com.kiyo.mobile.presenter.egg.IPlantBeanRuleListView {
    public static final com.kiyo.mobile.room.egg.fragment.PlantRuleListFragment$a g;

    static {
        PlantRuleListFragment$a v0 = new PlantRuleListFragment$a(0);
        PlantRuleListFragment.g = v0;
    }

    public PlantRuleListFragment() {
        super();
    }

    public boolean U3() {
        return 0;
    }

    public boolean V3() {
        return 0;
    }

    public com.chad.library.adapter.base.BaseQuickAdapter Y3() {
        PlantRuleListAdapter v0 = this.l4();
        return v0;
    }

    public void a4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((PlantBeanRuleListPresenter) v0).getRuleList();
    }

    protected androidx.recyclerview.widget.RecyclerView$LayoutManager b4() {
        t.e(this.mContext, "mContext");
        new NoBugLinearLayoutManager().<init>(this.mContext, 0, 0, 6, 0);
        return new NoBugLinearLayoutManager();
    }

    protected void f4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((PlantBeanRuleListPresenter) v0).getRuleList();
    }

    protected com.kiyo.mobile.room.egg.adapter.PlantRuleListAdapter l4() {
        PlantRuleListAdapter v0 = new PlantRuleListAdapter();
        return v0;
    }

    public void showRuleList(java.util.List p0) {
        this.R3(p0);
    }

    // === Inner / Anonymous Class: PlantRuleListFragment$a ===
    // Source file: SourceFile
    public final class PlantRuleListFragment$a {
        private PlantRuleListFragment$a() {
            super();
        }

        public PlantRuleListFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.egg.fragment.PlantRuleListFragment a() {
            PlantRuleListFragment v0 = new PlantRuleListFragment();
            return v0;
        }

    }
}
