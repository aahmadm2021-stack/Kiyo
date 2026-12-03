package com.kiyo.mobile.presenter.rankinglist;

import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.rank.RoomRankInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.s;
import kotlin.f;
import kotlin.g;
import kotlin.ranges.h;
import kotlin.ranges.l;
import kotlin.v;
import t5.a;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/BaseMvpPresenter<Lcom/kiyo/mobile/presenter/rankinglist/IRankingListView;>;
public final class RankingListPresenter extends com.tongdaxing.xchat_core.BaseMvpPresenter {
    private final kotlin.f dataSource$delegate;

    public RankingListPresenter() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, RankingListPresenter$dataSource$2.INSTANCE);
        this.dataSource$delegate = v0;
    }

    private final t5.a getDataSource() {
        Object v0 = this.dataSource$delegate.getValue();
        return ((a) v0);
    }

    public final void getRoomRankingList(int p0, int p1) {
        a v0 = this.getDataSource();
        RankingListPresenter$getRoomRankingList$1 v1 = new RankingListPresenter$getRoomRankingList$1(this);
        v0.c(p0, p1, v1);
    }

    public final void getVideoRankList(int p0, long p1) {
        a v0 = this.getDataSource();
        RankingListPresenter$getVideoRankList$1 v1 = new RankingListPresenter$getVideoRankList$1(this);
        v0.d(p0, p1, p2, v1);
    }

    // === Inner / Anonymous Class: RankingListPresenter$getRoomRankingList$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/RankingItemInfo;>;>;
    public final class RankingListPresenter$getRoomRankingList$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.rankinglist.RankingListPresenter this$0;

        RankingListPresenter$getRoomRankingList$1(com.kiyo.mobile.presenter.rankinglist.RankingListPresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.this$0.getMvpView();
            if (((IRankingListView) p0) != 0) {
                ((IRankingListView) p0).onGetAudioRoomRankingListResult(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        // Signature: (Ljava/lang/String;Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/RankingItemInfo;>;)V
        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.this$0.getMvpView();
            if (((IRankingListView) p0) != 0) {
                ((IRankingListView) p0).onGetAudioRoomRankingListResult(p1);
            }
        }

    }

    // === Inner / Anonymous Class: RankingListPresenter$getVideoRankList$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/rank/RoomRankInfo;>;>;
    public final class RankingListPresenter$getVideoRankList$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.rankinglist.RankingListPresenter this$0;

        RankingListPresenter$getVideoRankList$1(com.kiyo.mobile.presenter.rankinglist.RankingListPresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            this.onSuccess(p1, 0);
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        // Signature: (Ljava/lang/String;Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/rank/RoomRankInfo;>;)V
        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.this$0.getMvpView();
            if (((IRankingListView) p0) != 0) {
                if (((Collection) p1) != 0) {
                    boolean v0 = ((Collection) p1).isEmpty();
                    if (v0 != 0) {
                    } else {
                    } else {
                    }
                    if (1 != 0) {
                        ((IRankingListView) p0).onGetVideoRankListResult(0);
                    } else {
                        int v0 = 0.size();
                        if (v0 > 3) {
                            int v4 = 0.size();
                            h v0 = l.m(2, v4);
                            List v0 = s.e0(0, v0);
                            Object v4 = v0.get(0);
                            ((RoomRankInfo) v4).setItemType(1);
                            Object v1 = v0.get(0);
                            h v2 = l.m(0, 3);
                            List p1 = s.e0(0, v2);
                            ((RoomRankInfo) v1).setTopList(p1);
                            ((IRankingListView) p0).onGetVideoRankListResult(v0);
                        } else {
                            RoomRankInfo v3 = new RoomRankInfo();
                            v3.setItemType(((RoomRankInfo) v1));
                            v3.setTopList(p1);
                            new RoomRankInfo[][((RoomRankInfo) v1)][v2] = v3;
                            ArrayList p1 = s.f(new RoomRankInfo[][((RoomRankInfo) v1)]);
                            ((IRankingListView) p0).onGetVideoRankListResult(p1);
                        }
                    }
                }
            }
        }

    }
}
