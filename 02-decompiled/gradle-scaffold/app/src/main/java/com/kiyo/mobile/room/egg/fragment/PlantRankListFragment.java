package com.kiyo.mobile.room.egg.fragment;

import android.widget.RadioGroup;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.presenter.egg.PlantRankListPresenter;
import com.kiyo.mobile.room.egg.adapter.PlantRankListAdapter;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.tongdaxing.erban.databinding.LayoutEggRankListBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import e9.b;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.j;
import kotlin.reflect.l;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpFragment<Lcom/kiyo/mobile/presenter/egg/IPlantRankListView;Lcom/kiyo/mobile/presenter/egg/PlantRankListPresenter;>;Lcom/kiyo/mobile/presenter/egg/IPlantRankListView;Landroid/widget/RadioGroup$OnCheckedChangeListener;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemClickListener;
@b("Lcom/kiyo/mobile/presenter/egg/PlantRankListPresenter;")
public final class PlantRankListFragment extends com.kiyo.mobile.base.fragment.BaseMvpFragment implements com.kiyo.mobile.presenter.egg.IPlantRankListView, android.widget.RadioGroup$OnCheckedChangeListener, com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    public static final com.kiyo.mobile.room.egg.fragment.PlantRankListFragment$a e;
    static final kotlin.reflect.j[] f;
    private long a;
    private int b;
    private final com.hi.dhl.binding.databind.b c;
    private final kotlin.f d;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(PlantRankListFragment.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/LayoutEggRankListBinding;", 0);
        l v1 = w.h(v1);
        new j[][1][0] = v1;
        PlantRankListFragment.f = new j[][1];
        PlantRankListFragment$a v0 = new PlantRankListFragment$a(0);
        PlantRankListFragment.e = v0;
    }

    public PlantRankListFragment() {
        super();
        this.b = 1;
        new b().<init>(LayoutEggRankListBinding.class, this, 0, 4, 0);
        this.c = new b();
        f v0 = g.a(LazyThreadSafetyMode.NONE, PlantRankListFragment$_rankAdapter$2.INSTANCE);
        this.d = v0;
    }

    private final com.tongdaxing.erban.databinding.LayoutEggRankListBinding P3() {
        ViewDataBinding v0 = this.c.f(this, PlantRankListFragment.f[0]);
        return ((LayoutEggRankListBinding) v0);
    }

    private final com.kiyo.mobile.room.egg.adapter.PlantRankListAdapter Q3() {
        Object v0 = this.d.getValue();
        return ((PlantRankListAdapter) v0);
    }

    private final void R3(int p0) {
        if (p0 == this.b) {
            return;
        }
        this.b = p0;
    }

    public int getRootLayoutId() {
        return R.layout.layout_egg_rank_list;
    }

    public void initiate() {
        LayoutEggRankListBinding v0 = this.P3();
        RecyclerView$ItemAnimator v1 = v0.rvEggRank.getItemAnimator();
        if ((v1 instanceof DefaultItemAnimator) != 0) {
        } else {
        }
        if (0 == 0) {
        } else {
            0.setSupportsChangeAnimations(0);
        }
        LinearLayoutManager v1 = new LinearLayoutManager(this.mContext);
        v0.rvEggRank.setLayoutManager(v1);
        PlantRankListAdapter v1 = this.Q3();
        v0.rvEggRank.setAdapter(v1);
        v0.rvEggRank.setHasFixedSize(1);
        PlantRankListAdapter v0 = this.Q3();
        LayoutEggRankListBinding v1 = this.P3();
        v0.setEmptyView(R.layout.layout_empty_view, v1.rvEggRank);
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getRoomInfo();
        if (v0 != 0) {
            long v0 = v0.getRoomId();
        } else {
        }
        this.a = 0;
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((PlantRankListPresenter) v0).getRankList(this.a, R.layout.layout_empty_view, this.b);
    }

    public void onCheckedChanged(android.widget.RadioGroup p0, int p1) {
        switch (p1) {
            case 2131297672: /* branch -> @0xe */ break;
            case 2131297673: /* branch -> @0x9 */ break;
            case 2131297674: /* branch -> @0x4 */ break;
        }
        this.R3(2);
        this.R3(1);
        this.R3(3);
        AbstractMvpPresenter p0 = this.getMvpPresenter();
        ((PlantRankListPresenter) p0).getRankList(this.a, v1, this.b);
        return;
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        PlantRankListAdapter p0 = this.Q3();
        List p0 = p0.getData();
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
                    if (((UserInfo) p0) != 0) {
                        t.e(this.mContext, "mContext");
                        long v0 = ((UserInfo) p0).getUid();
                        UserInfoActivity.l.a(this.mContext, v0, v1);
                    }
                }
            }
        }
    }

    public void onSetListener() {
        LayoutEggRankListBinding v0 = this.P3();
        v0.rgRank.setOnCheckedChangeListener(this);
        PlantRankListAdapter v0 = this.Q3();
        v0.setOnItemClickListener(this);
    }

    public void showRankList(java.util.List p0) {
        PlantRankListAdapter v0 = this.Q3();
        v0.setNewData(p0);
    }

    // === Inner / Anonymous Class: PlantRankListFragment$a ===
    // Source file: SourceFile
    public final class PlantRankListFragment$a {
        private PlantRankListFragment$a() {
            super();
        }

        public PlantRankListFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.egg.fragment.PlantRankListFragment a() {
            PlantRankListFragment v0 = new PlantRankListFragment();
            return v0;
        }

    }
}
