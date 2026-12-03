package com.kiyo.mobile.ui.rank.fragment;

import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.rankinglist.RankingListPresenter;
import com.kiyo.mobile.presenter.rankinglist.a;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.kiyo.mobile.ui.rank.adapter.VideoRankListAdapter;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.bean.rank.RoomRankInfo;
import e9.b;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListFragment<Lcom/kiyo/mobile/ui/rank/adapter/VideoRankListAdapter;Lcom/kiyo/mobile/presenter/rankinglist/IRankingListView;Lcom/kiyo/mobile/presenter/rankinglist/RankingListPresenter;>;Lcom/kiyo/mobile/presenter/rankinglist/IRankingListView;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemClickListener;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemChildClickListener;
@b("Lcom/kiyo/mobile/presenter/rankinglist/RankingListPresenter;")
public final class VideoRankListItemFragment extends com.kiyo.mobile.base.fragment.BaseMvpListFragment implements com.kiyo.mobile.presenter.rankinglist.IRankingListView, com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener, com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener {
    public static final com.kiyo.mobile.ui.rank.fragment.VideoRankListItemFragment$a k;
    private long g;
    private long h;
    private int i;
    private int j;

    static {
        VideoRankListItemFragment$a v0 = new VideoRankListItemFragment$a(0);
        VideoRankListItemFragment.k = v0;
    }

    public VideoRankListItemFragment() {
        super();
    }

    private final void m4(int p0, com.tongdaxing.xchat_core.bean.rank.RoomRankInfo p1) {
        List p1 = p1.getTopList();
        if (p1 != 0) {
            boolean v0 = ((Collection) p1).isEmpty();
            if ((v0 ^ 1) != 0) {
                if (p0 != 0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    if (p0 != R.id.iv_first_headwear) {
                        if (p0 != R.id.iv_second_headwear) {
                        }
                        Object p0 = 0.get(0);
                        if (((RoomRankInfo) p0) != 0) {
                            t.c(((RoomRankInfo) p0));
                            t.e(this.mContext, "mContext");
                            long v1 = ((RoomRankInfo) p0).getCtrbUid();
                            UserInfoActivity.l.a(this.mContext, v1, 0);
                        }
                    }
                }
            }
        }
    }

    public boolean U3() {
        return 0;
    }

    public com.chad.library.adapter.base.BaseQuickAdapter Y3() {
        VideoRankListAdapter v0 = this.l4();
        return v0;
    }

    protected void Z3() {
        ((VideoRankListAdapter) this.c).setOnItemClickListener(this);
        ((VideoRankListAdapter) this.c).setOnItemChildClickListener(this);
    }

    protected void f4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((RankingListPresenter) v0).getVideoRankList(this.j, this.h, v3);
    }

    public void g4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((RankingListPresenter) v0).getVideoRankList(this.j, this.h, v3);
    }

    public void getRankListResult(java.util.List p0, java.util.List p1, long p2, long p3) {
        a.a(this, p0, p1, p2, p3, p4, p5);
    }

    protected com.kiyo.mobile.ui.rank.adapter.VideoRankListAdapter l4() {
        VideoRankListAdapter v0 = new VideoRankListAdapter();
        return v0;
    }

    public void onGetAudioRoomRankingListResult(java.util.List p0) {
        a.b(this, p0);
    }

    public void onGetRankAreaListResult() {
        a.c(this);
    }

    public void onGetVideoRankListResult(java.util.List p0) {
        this.R3(p0);
    }

    protected void onInitArguments(android.os.Bundle p0) {
        if (p0 != 0) {
            long v2 = p0.getLong("uid", 0, v1);
        } else {
        }
        this.g = 0;
        if (p0 != 0) {
            long v0 = p0.getLong("queryUid", 0, v1);
        }
        this.h = v0;
        if (p0 != 0) {
            int v1 = p0.getInt("type", 0);
        } else {
        }
        this.i = 0;
        if (p0 != 0) {
            int v0 = p0.getInt("dateType", 0);
        }
        this.j = v0;
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean v1 = this.e4();
        if (v1 != 0) {
            if (p2 >= 0) {
                List v0 = ((VideoRankListAdapter) this.c).getData();
                int v0 = v0.size();
                if (p2 < v0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (((VideoRankListAdapter) 0) != 0) {
                    List p0 = ((VideoRankListAdapter) 0).getData();
                    Object p0 = p0.get(p2);
                    if (((RoomRankInfo) p0) != 0) {
                        t.c(((RoomRankInfo) p0));
                        if (p1 != 0) {
                            int v2 = p1.getId();
                        }
                        this.m4(v2, ((RoomRankInfo) p0));
                    }
                }
            }
        }
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean v0 = this.e4();
        if (v0 != 0) {
            if (p2 >= 0) {
                List p1 = ((VideoRankListAdapter) this.c).getData();
                int p1 = p1.size();
                if (p2 < p1) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (((VideoRankListAdapter) 0) != 0) {
                    List p0 = ((VideoRankListAdapter) 0).getData();
                    Object p0 = p0.get(p2);
                    if (((RoomRankInfo) p0) != 0) {
                        t.c(((RoomRankInfo) p0));
                        int p1 = ((RoomRankInfo) p0).getItemType();
                        if (p1 == 0) {
                        } else {
                        }
                        if (0 != 0) {
                        }
                        if (((RoomRankInfo) p0) != 0) {
                            t.e(this.mContext, "mContext");
                            long v0 = ((RoomRankInfo) p0).getCtrbUid();
                            UserInfoActivity.l.a(this.mContext, v0, 0);
                        }
                    }
                }
            }
        }
    }

    protected void onLazyLoadData() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((RankingListPresenter) v0).getVideoRankList(this.j, this.h, v3);
    }

    // === Inner / Anonymous Class: VideoRankListItemFragment$a ===
    // Source file: SourceFile
    public final class VideoRankListItemFragment$a {
        private VideoRankListItemFragment$a() {
            super();
        }

        public VideoRankListItemFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.rank.fragment.VideoRankListItemFragment a(int p0, int p1, long p2, long p3) {
            VideoRankListItemFragment v0 = new VideoRankListItemFragment();
            Bundle v1 = new Bundle();
            v1.putInt("type", p0);
            v1.putInt("dateType", p1);
            v1.putLong("uid", p2, p3);
            v1.putLong("queryUid", p4, p5);
            v0.setArguments(v1);
            return v0;
        }

    }
}
