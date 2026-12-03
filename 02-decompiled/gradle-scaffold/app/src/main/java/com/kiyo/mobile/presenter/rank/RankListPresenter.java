package com.kiyo.mobile.presenter.rank;

import com.kiyo.mobile.presenter.rankinglist.IRankingListView;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.constant.Constants;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import t5.a;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/BaseMvpPresenter<Lcom/kiyo/mobile/presenter/rankinglist/IRankingListView;>;
public final class RankListPresenter extends com.tongdaxing.xchat_core.BaseMvpPresenter {
    private final kotlin.f rankListModel$delegate;

    public RankListPresenter() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, RankListPresenter$rankListModel$2.INSTANCE);
        this.rankListModel$delegate = v0;
    }

    private final t5.a getRankListModel() {
        Object v0 = this.rankListModel$delegate.getValue();
        return ((a) v0);
    }

    public final void getRankAreaList() {
        a v0 = this.getRankListModel();
        RankListPresenter$getRankAreaList$1 v1 = new RankListPresenter$getRankAreaList$1(this);
        v0.a(v1);
    }

    public final boolean isGuildManager() {
        UserInfo v0 = this.getCurrentUserInfo();
        if (v0 != 0) {
            boolean v1 = v0.isGuildManager();
            if (v1 != 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            return 0;
        }
    }

    // === Inner / Anonymous Class: RankListPresenter$getRankAreaList$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/rank/RankRegionInfo;>;>;
    public final class RankListPresenter$getRankAreaList$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.rank.RankListPresenter this$0;

        RankListPresenter$getRankAreaList$1(com.kiyo.mobile.presenter.rank.RankListPresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.this$0.getMvpView();
            if (((IRankingListView) p0) != 0) {
                ((IRankingListView) p0).dismissDialog();
                ((IRankingListView) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        // Signature: (Ljava/lang/String;Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/rank/RankRegionInfo;>;)V
        public void onSuccess(String p0, java.util.List p1) {
            Constants.rankAreaList = p1;
            a p0 = this.this$0.getMvpView();
            if (((IRankingListView) p0) != 0) {
                ((IRankingListView) p0).dismissDialog();
                ((IRankingListView) p0).onGetRankAreaListResult();
            }
        }

    }
}
