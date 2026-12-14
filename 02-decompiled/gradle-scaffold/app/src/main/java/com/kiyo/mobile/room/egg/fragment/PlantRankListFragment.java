package com.kiyo.mobile.room.egg.fragment;

import com.kiyo.mobile.R;

import android.view.View;
import android.widget.RadioGroup;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.presenter.egg.IPlantRankListView;
import com.kiyo.mobile.presenter.egg.PlantRankListPresenter;
import com.kiyo.mobile.room.egg.adapter.PlantRankListAdapter;
import com.kiyo.mobile.room.egg.fragment.PlantRankListFragment;
import com.kiyo.mobile.utils.h;
import com.tongdaxing.erban.databinding.LayoutEggRankListBinding;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import lf.b;
import vh.l;

@b(PlantRankListPresenter.class)
public final class PlantRankListFragment extends BaseMvpFragment<IPlantRankListView, PlantRankListPresenter> implements IPlantRankListView, RadioGroup.OnCheckedChangeListener, BaseQuickAdapter.OnItemClickListener {
    private long a;
    private int b = 1;
    private final com.hi.dhl.binding.databind.b c = new com.hi.dhl.binding.databind.b(LayoutEggRankListBinding.class, this, (l) null, 4, (k) null);
    private final f d = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: r9.a
        public final Object invoke() {
            return PlantRankListFragment.E5();
        }
    });
    static final /* synthetic */ j[] f = {u.i(new PropertyReference1Impl(PlantRankListFragment.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/LayoutEggRankListBinding;", 0))};
    public static final a e = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final PlantRankListFragment a() {
            return new PlantRankListFragment();
        }

        private a() {
        }
    }

    public static final PlantRankListAdapter E5() {
        return new PlantRankListAdapter();
    }

    private final LayoutEggRankListBinding F5() {
        return (LayoutEggRankListBinding) this.c.g(this, f[0]);
    }

    private final PlantRankListAdapter G5() {
        return (PlantRankListAdapter) this.d.getValue();
    }

    private final void H5(int i) {
        if (i == this.b) {
            return;
        }
        this.b = i;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return R.layout.layout_egg_rank_list;
    }

    public void initiate() {
        RecyclerView recyclerView = F5().rvEggRank;
        DefaultItemAnimator itemAnimator = recyclerView.getItemAnimator();
        DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
        if (defaultItemAnimator != null) {
            defaultItemAnimator.setSupportsChangeAnimations(false);
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        recyclerView.setAdapter(G5());
        recyclerView.setHasFixedSize(true);
        G5().setEmptyView(R.layout.layout_empty_view, F5().rvEggRank);
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        this.a = roomInfo != null ? roomInfo.getRoomId() : 0L;
        getMvpPresenter().getRankList(this.a, this.b);
    }

    public void onCheckedChanged(RadioGroup radioGroup, int i) {
        r.h(radioGroup, "group");
        switch (i) {
            case R.id.rb_tab_all:
                H5(3);
                break;
            case R.id.rb_tab_day:
                H5(1);
                break;
            case R.id.rb_tab_week:
                H5(2);
                break;
        }
        getMvpPresenter().getRankList(this.a, this.b);
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        UserInfo userInfo;
        List data = G5().getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (userInfo = (UserInfo) data.get(i)) == null) {
            return;
        }
        h.c(this.mContext, userInfo.getUid());
    }

    public void onSetListener() {
        F5().rgRank.setOnCheckedChangeListener(this);
        G5().setOnItemClickListener(this);
    }

    @Override // com.kiyo.mobile.presenter.egg.IPlantRankListView
    public void showRankList(List list) {
        G5().setNewData(list);
    }
}