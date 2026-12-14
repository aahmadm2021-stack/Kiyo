package com.kiyo.mobile.ui.home.fragment.rank.game;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.kiyo.mobile.ui.home.adpater.RankListItemRecordAdapter;
import com.kiyo.mobile.ui.home.fragment.rank.base.LazyGameItemFragment;
import com.tongdaxing.erban.databinding.FragmentRankContributeGameListGroupRecordBinding;
import com.tongdaxing.xchat_core.bean.rank.RankInfo;
import com.tongdaxing.xchat_core.bean.rank.RankItemInfo;
import java.util.List;
import kotlin.collections.u;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;

public final class GameRecordItemFragment extends LazyGameItemFragment<RankListItemRecordAdapter> {
    public static final a g = new a(null);
    private FragmentRankContributeGameListGroupRecordBinding f;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final GameRecordItemFragment a() {
            return new GameRecordItemFragment();
        }

        private a() {
        }
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public View K5(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        r.h(layoutInflater, "inflater");
        FragmentRankContributeGameListGroupRecordBinding fragmentRankContributeGameListGroupRecordBindingInflate = FragmentRankContributeGameListGroupRecordBinding.inflate(layoutInflater, viewGroup, false);
        this.f = fragmentRankContributeGameListGroupRecordBindingInflate;
        View root = fragmentRankContributeGameListGroupRecordBindingInflate.getRoot();
        r.g(root, "getRoot(...)");
        return root;
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.LazyGameItemFragment
    public RecyclerView R5() {
        FragmentRankContributeGameListGroupRecordBinding fragmentRankContributeGameListGroupRecordBinding = this.f;
        if (fragmentRankContributeGameListGroupRecordBinding == null) {
            r.z("_binding");
            fragmentRankContributeGameListGroupRecordBinding = null;
        }
        RecyclerView recyclerView = fragmentRankContributeGameListGroupRecordBinding.rvBaseList;
        r.g(recyclerView, "rvBaseList");
        return recyclerView;
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.LazyGameItemFragment
    public SwipeRefreshLayout S5() {
        FragmentRankContributeGameListGroupRecordBinding fragmentRankContributeGameListGroupRecordBinding = this.f;
        if (fragmentRankContributeGameListGroupRecordBinding == null) {
            r.z("_binding");
            fragmentRankContributeGameListGroupRecordBinding = null;
        }
        SwipeRefreshLayout swipeRefreshLayout = fragmentRankContributeGameListGroupRecordBinding.srlBaseRefresh;
        r.g(swipeRefreshLayout, "srlBaseRefresh");
        return swipeRefreshLayout;
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.LazyGameItemFragment
    public void T5(RankInfo rankInfo) {
        String gameBreakTypePicUrl;
        super.T5(rankInfo);
        List rankVoList = rankInfo != null ? rankInfo.getRankVoList() : null;
        if (rankVoList != null && !rankVoList.isEmpty()) {
            ((RankItemInfo) u.a0(rankVoList)).setItemType(1);
        }
        RankListItemRecordAdapter rankListItemRecordAdapterW5 = W5();
        if (rankInfo == null || (gameBreakTypePicUrl = rankInfo.getGameBreakTypePicUrl()) == null) {
            gameBreakTypePicUrl = "";
        }
        rankListItemRecordAdapterW5.j(gameBreakTypePicUrl);
        W5().setNewData(rankVoList);
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.LazyGameItemFragment
    public RankListItemRecordAdapter Q5() {
        return new RankListItemRecordAdapter();
    }
}