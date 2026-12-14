package com.kiyo.mobile.ui.rank.fragment;

import com.kiyo.mobile.R;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.rankinglist.IRankingListView;
import com.kiyo.mobile.presenter.rankinglist.RankingListPresenter;
import com.kiyo.mobile.ui.rank.adapter.VideoRankListAdapter;
import com.kiyo.mobile.utils.h;
import com.tongdaxing.xchat_core.bean.rank.RoomRankInfo;
import java.util.List;
import kotlin.jvm.internal.k;
import lf.b;

@b(RankingListPresenter.class)
public final class VideoRankListItemFragment extends BaseMvpListFragment<VideoRankListAdapter, IRankingListView, RankingListPresenter> implements IRankingListView, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener {
    public static final a k = new a(null);
    private long g;
    private long h;
    private int i;
    private int j;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final VideoRankListItemFragment a(int i, int i2, long j, long j2) {
            VideoRankListItemFragment videoRankListItemFragment = new VideoRankListItemFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("type", i);
            bundle.putInt("dateType", i2);
            bundle.putLong("uid", j);
            bundle.putLong("queryUid", j2);
            videoRankListItemFragment.setArguments(bundle);
            return videoRankListItemFragment;
        }

        private a() {
        }
    }

    private final void b6(int i, RoomRankInfo roomRankInfo) {
        int i2;
        List topList = roomRankInfo.getTopList();
        if (topList != null) {
            if (topList.isEmpty() || i == 0) {
                topList = null;
            }
            if (topList != null) {
                if (i != R.id.iv_first_headwear) {
                    i2 = i != R.id.iv_second_headwear ? 2 : 1;
                } else {
                    i2 = 0;
                }
                RoomRankInfo roomRankInfo2 = (RoomRankInfo) topList.get(i2);
                if (roomRankInfo2 != null) {
                    h.c(this.mContext, roomRankInfo2.getCtrbUid());
                }
            }
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public boolean I5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void O5() {
        this.c.setOnItemClickListener(this);
        this.c.setOnItemChildClickListener(this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void U5() {
        getMvpPresenter().getVideoRankList(this.j, this.h);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void V5() {
        getMvpPresenter().getVideoRankList(this.j, this.h);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public VideoRankListAdapter N5() {
        return new VideoRankListAdapter();
    }

    @Override // com.kiyo.mobile.presenter.rankinglist.IRankingListView
    public void onGetVideoRankListResult(List list) {
        F5(list);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        this.g = bundle != null ? bundle.getLong("uid", 0L) : 0L;
        this.h = bundle != null ? bundle.getLong("queryUid", 0L) : 0L;
        this.i = bundle != null ? bundle.getInt("type", 0) : 0;
        this.j = bundle != null ? bundle.getInt("dateType", 0) : 0;
    }

    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RoomRankInfo roomRankInfo;
        VideoRankListAdapter videoRankListAdapter = this.c;
        VideoRankListAdapter videoRankListAdapter2 = videoRankListAdapter;
        if (!T5() || i < 0 || i >= videoRankListAdapter2.getData().size()) {
            videoRankListAdapter = null;
        }
        VideoRankListAdapter videoRankListAdapter3 = videoRankListAdapter;
        if (videoRankListAdapter3 == null || (roomRankInfo = (RoomRankInfo) videoRankListAdapter3.getData().get(i)) == null) {
            return;
        }
        b6(view != null ? view.getId() : 0, roomRankInfo);
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RoomRankInfo roomRankInfo;
        VideoRankListAdapter videoRankListAdapter = this.c;
        VideoRankListAdapter videoRankListAdapter2 = videoRankListAdapter;
        if (!T5() || i < 0 || i >= videoRankListAdapter2.getData().size()) {
            videoRankListAdapter = null;
        }
        VideoRankListAdapter videoRankListAdapter3 = videoRankListAdapter;
        if (videoRankListAdapter3 == null || (roomRankInfo = (RoomRankInfo) videoRankListAdapter3.getData().get(i)) == null) {
            return;
        }
        RoomRankInfo roomRankInfo2 = roomRankInfo.getItemType() == 0 ? roomRankInfo : null;
        if (roomRankInfo2 != null) {
            h.c(this.mContext, roomRankInfo2.getCtrbUid());
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        getMvpPresenter().getVideoRankList(this.j, this.h);
    }
}