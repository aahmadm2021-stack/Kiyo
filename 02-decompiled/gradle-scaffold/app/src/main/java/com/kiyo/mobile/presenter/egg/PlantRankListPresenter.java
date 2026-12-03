package com.kiyo.mobile.presenter.egg;

import android.text.TextUtils;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import java.util.List;
import o5.a;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/BaseMvpPresenter<Lcom/kiyo/mobile/presenter/egg/IPlantRankListView;>;
public class PlantRankListPresenter extends com.tongdaxing.xchat_core.BaseMvpPresenter {
    private final o5.a poundEggModel;

    public PlantRankListPresenter() {
        super();
        a v0 = new a();
        this.poundEggModel = v0;
    }

    public void getRankList(long p0, int p1) {
        PlantRankListPresenter$1 v1 = new PlantRankListPresenter$1(this);
        this.poundEggModel.e(p0, p1, p2, v1);
    }

    // === Inner / Anonymous Class: PlantRankListPresenter$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/user/UserInfo;>;>;
    class PlantRankListPresenter$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.egg.PlantRankListPresenter this$0;

        PlantRankListPresenter$1(com.kiyo.mobile.presenter.egg.PlantRankListPresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            boolean p0 = TextUtils.isEmpty(p1);
            if (p0 == 0) {
                a p0 = this.this$0.getMvpView();
                if (p0 != 0) {
                    a p0 = this.this$0.getMvpView();
                    ((IPlantRankListView) p0).toast(p1);
                    a p0 = this.this$0.getMvpView();
                    ((IPlantRankListView) p0).showRankList(0);
                }
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        // Signature: (Ljava/lang/String;Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/user/UserInfo;>;)V
        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                a p0 = this.this$0.getMvpView();
                ((IPlantRankListView) p0).showRankList(p1);
            }
        }

    }
}
