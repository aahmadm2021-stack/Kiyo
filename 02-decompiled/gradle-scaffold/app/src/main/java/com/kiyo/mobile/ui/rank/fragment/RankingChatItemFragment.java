package com.kiyo.mobile.ui.rank.fragment;

import android.os.BaseBundle;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.rankinglist.RankingListPresenter;
import com.kiyo.mobile.presenter.rankinglist.a;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.kiyo.mobile.ui.rank.adapter.RankingAdapter;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.bean.RankingItemInfo;
import e9.b;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListFragment<Lcom/kiyo/mobile/ui/rank/adapter/RankingAdapter;Lcom/kiyo/mobile/presenter/rankinglist/IRankingListView;Lcom/kiyo/mobile/presenter/rankinglist/RankingListPresenter;>;Lcom/kiyo/mobile/presenter/rankinglist/IRankingListView;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemClickListener;
@b("Lcom/kiyo/mobile/presenter/rankinglist/RankingListPresenter;")
public final class RankingChatItemFragment extends com.kiyo.mobile.base.fragment.BaseMvpListFragment implements com.kiyo.mobile.presenter.rankinglist.IRankingListView, com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    public static final com.kiyo.mobile.ui.rank.fragment.RankingChatItemFragment$a i;
    private int g;
    private int h;

    static {
        RankingChatItemFragment$a v0 = new RankingChatItemFragment$a(0);
        RankingChatItemFragment.i = v0;
    }

    public RankingChatItemFragment() {
        super();
    }

    public boolean U3() {
        return 0;
    }

    public com.chad.library.adapter.base.BaseQuickAdapter Y3() {
        RankingAdapter v0 = this.l4();
        return v0;
    }

    protected void Z3() {
        ((RankingAdapter) this.c).setOnItemClickListener(this);
    }

    public void g4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((RankingListPresenter) v0).getRoomRankingList(this.g, this.h);
    }

    public void getRankListResult(java.util.List p0, java.util.List p1, long p2, long p3) {
        a.a(this, p0, p1, p2, p3, p4, p5);
    }

    protected com.kiyo.mobile.ui.rank.adapter.RankingAdapter l4() {
        RankingAdapter v0 = new RankingAdapter(this.g);
        return v0;
    }

    public void onGetAudioRoomRankingListResult(java.util.List p0) {
        String v0 = this.getString(R.string.have_no_people_send_gift);
        this.T3(p0, v0, R.mipmap.icon_gift_top_empty);
    }

    public void onGetRankAreaListResult() {
        a.c(this);
    }

    public void onGetVideoRankListResult(java.util.List p0) {
        a.d(this, p0);
    }

    protected void onInitArguments(android.os.Bundle p0) {
        if (p0 != 0) {
            int v1 = p0.getInt("bundle_type", 0);
        } else {
        }
        this.g = 0;
        if (p0 != 0) {
            int v0 = p0.getInt("bundle_data_type", 0);
        }
        this.h = v0;
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        List p0 = ((RankingAdapter) this.c).getData();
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
                    if (((RankingItemInfo) p0) != 0) {
                        t.e(this.mContext, "mContext");
                        long v0 = ((RankingItemInfo) p0).getCtrbUid();
                        UserInfoActivity.l.a(this.mContext, v0, v1);
                    }
                }
            }
        }
    }

    protected void onLazyLoadData() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((RankingListPresenter) v0).getRoomRankingList(this.g, this.h);
    }

    // === Inner / Anonymous Class: RankingChatItemFragment$a ===
    // Source file: SourceFile
    public final class RankingChatItemFragment$a {
        private RankingChatItemFragment$a() {
            super();
        }

        public RankingChatItemFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.rank.fragment.RankingChatItemFragment a(int p0, int p1) {
            RankingChatItemFragment v0 = new RankingChatItemFragment();
            Bundle v1 = new Bundle();
            v1.putInt("bundle_type", p0);
            v1.putInt("bundle_data_type", p1);
            v0.setArguments(v1);
            return v0;
        }

    }
}
