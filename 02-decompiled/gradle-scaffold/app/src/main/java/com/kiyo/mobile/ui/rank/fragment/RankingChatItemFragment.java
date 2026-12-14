package com.kiyo.mobile.ui.rank.fragment;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.rankinglist.IRankingListView;
import com.kiyo.mobile.presenter.rankinglist.RankingListPresenter;
import com.kiyo.mobile.ui.rank.adapter.RankingAdapter;
import com.kiyo.mobile.utils.h;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.bean.RankingItemInfo;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;

@b(RankingListPresenter.class)
public final class RankingChatItemFragment extends BaseMvpListFragment<RankingAdapter, IRankingListView, RankingListPresenter> implements IRankingListView, BaseQuickAdapter.OnItemClickListener {
    public static final a i = new a(null);
    private int g;
    private int h;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RankingChatItemFragment a(int i, int i2) {
            RankingChatItemFragment rankingChatItemFragment = new RankingChatItemFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("bundle_type", i);
            bundle.putInt("bundle_data_type", i2);
            rankingChatItemFragment.setArguments(bundle);
            return rankingChatItemFragment;
        }

        private a() {
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public boolean I5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void O5() {
        ((RankingAdapter) this.c).setOnItemClickListener(this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void U5() {
        getMvpPresenter().getRoomRankingList(this.g, this.h);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void V5() {
        getMvpPresenter().getRoomRankingList(this.g, this.h);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public RankingAdapter N5() {
        return new RankingAdapter(this.g);
    }

    @Override // com.kiyo.mobile.presenter.rankinglist.IRankingListView
    public void onGetAudioRoomRankingListResult(List list) {
        H5(list, getString(R.string.have_no_people_send_gift), R.mipmap.icon_gift_top_empty);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        this.g = bundle != null ? bundle.getInt("bundle_type", 0) : 0;
        this.h = bundle != null ? bundle.getInt("bundle_data_type", 0) : 0;
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        RankingItemInfo rankingItemInfo;
        List data = ((RankingAdapter) this.c).getData();
        r.e(data);
        if (data.isEmpty() || i2 < 0 || i2 >= data.size()) {
            data = null;
        }
        if (data == null || (rankingItemInfo = (RankingItemInfo) data.get(i2)) == null) {
            return;
        }
        h.c(this.mContext, rankingItemInfo.getCtrbUid());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        getMvpPresenter().getRoomRankingList(this.g, this.h);
    }
}