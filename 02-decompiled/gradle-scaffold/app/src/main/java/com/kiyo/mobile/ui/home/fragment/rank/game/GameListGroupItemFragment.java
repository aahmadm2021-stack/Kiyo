package com.kiyo.mobile.ui.home.fragment.rank.game;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.kiyo.mobile.ui.home.adpater.RankListItemGameAdapter;
import com.kiyo.mobile.ui.home.fragment.rank.base.LazyGameItemFragment;
import com.luck.picture.lib.config.FileSizeUnit;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.FragmentRankContributeGameListGroupItemBinding;
import com.tongdaxing.xchat_core.bean.rank.RankInfo;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;

public final class GameListGroupItemFragment extends LazyGameItemFragment<RankListItemGameAdapter> {
    public static final a i = new a(null);
    private long f = -1;
    private long g = -1;
    private FragmentRankContributeGameListGroupItemBinding h;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final GameListGroupItemFragment a() {
            return new GameListGroupItemFragment();
        }

        private a() {
        }
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.LazyGameItemFragment, za.c
    public void K4(long j) {
        long j2 = this.f;
        if (j2 < 0 || this.g < 0) {
            return;
        }
        this.f = j2 - ((long) FileSizeUnit.ACCURATE_KB);
        FragmentRankContributeGameListGroupItemBinding fragmentRankContributeGameListGroupItemBinding = this.h;
        if (fragmentRankContributeGameListGroupItemBinding == null) {
            r.z("_binding");
            fragmentRankContributeGameListGroupItemBinding = null;
        }
        fragmentRankContributeGameListGroupItemBinding.tvCountdown.setText(getString(R.string.rank_list_item_countdown, new Object[]{TimeUtils.secondToTime(this.f)}));
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public View K5(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        r.h(layoutInflater, "inflater");
        FragmentRankContributeGameListGroupItemBinding fragmentRankContributeGameListGroupItemBindingInflate = FragmentRankContributeGameListGroupItemBinding.inflate(layoutInflater, viewGroup, false);
        this.h = fragmentRankContributeGameListGroupItemBindingInflate;
        View root = fragmentRankContributeGameListGroupItemBindingInflate.getRoot();
        r.g(root, "getRoot(...)");
        return root;
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.LazyGameItemFragment
    public RecyclerView R5() {
        FragmentRankContributeGameListGroupItemBinding fragmentRankContributeGameListGroupItemBinding = this.h;
        if (fragmentRankContributeGameListGroupItemBinding == null) {
            r.z("_binding");
            fragmentRankContributeGameListGroupItemBinding = null;
        }
        RecyclerView recyclerView = fragmentRankContributeGameListGroupItemBinding.rvBaseList;
        r.g(recyclerView, "rvBaseList");
        return recyclerView;
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.LazyGameItemFragment
    public SwipeRefreshLayout S5() {
        FragmentRankContributeGameListGroupItemBinding fragmentRankContributeGameListGroupItemBinding = this.h;
        if (fragmentRankContributeGameListGroupItemBinding == null) {
            r.z("_binding");
            fragmentRankContributeGameListGroupItemBinding = null;
        }
        SwipeRefreshLayout swipeRefreshLayout = fragmentRankContributeGameListGroupItemBinding.srlBaseRefresh;
        r.g(swipeRefreshLayout, "srlBaseRefresh");
        return swipeRefreshLayout;
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.LazyGameItemFragment
    public void T5(RankInfo rankInfo) {
        super.T5(rankInfo);
        if (rankInfo == null) {
            this.f = 0L;
            this.g = 0L;
        } else {
            this.f = rankInfo.getCountdown();
            this.g = rankInfo.getNow();
        }
        FragmentRankContributeGameListGroupItemBinding fragmentRankContributeGameListGroupItemBinding = this.h;
        if (fragmentRankContributeGameListGroupItemBinding == null) {
            r.z("_binding");
            fragmentRankContributeGameListGroupItemBinding = null;
        }
        fragmentRankContributeGameListGroupItemBinding.tvCountdown.setText(getString(R.string.rank_list_item_countdown, new Object[]{TimeUtils.secondToTime(this.f)}));
        ((RankListItemGameAdapter) W5()).setNewData(rankInfo != null ? rankInfo.getRankVoList() : null);
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.LazyGameItemFragment
    public RankListItemGameAdapter Q5() {
        return new RankListItemGameAdapter();
    }
}