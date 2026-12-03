package com.kiyo.mobile.presenter.egg;

import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.gift.EggGiftInfos;
import java.util.List;
import o5.a;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/BaseMvpPresenter<Lcom/kiyo/mobile/presenter/egg/IPlantRewardListView;>;
public class PlantRewardListPresenter extends com.tongdaxing.xchat_core.BaseMvpPresenter {
    private o5.a poundEggModel;

    public PlantRewardListPresenter() {
        super();
        a v0 = new a();
        this.poundEggModel = v0;
    }

    public void getPoundEggGifts() {
        PlantRewardListPresenter$1 v1 = new PlantRewardListPresenter$1(this);
        this.poundEggModel.c(v1);
    }

    public void getPoundEggRewordRecord(int p0) {
        PlantRewardListPresenter$2 v1 = new PlantRewardListPresenter$2(this);
        this.poundEggModel.d(p0, v1);
    }

    // === Inner / Anonymous Class: PlantRewardListPresenter$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/gift/EggGiftInfos;>;
    class PlantRewardListPresenter$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.egg.PlantRewardListPresenter this$0;

        PlantRewardListPresenter$1(com.kiyo.mobile.presenter.egg.PlantRewardListPresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                a p0 = this.this$0.getMvpView();
                ((IPlantRewardListView) p0).showPoundEggGifts(0);
                a p0 = this.this$0.getMvpView();
                ((IPlantRewardListView) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, com.tongdaxing.xchat_core.bean.gift.EggGiftInfos p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                if (p1 != 0) {
                    a p0 = this.this$0.getMvpView();
                    List p1 = p1.getGiftList();
                    ((IPlantRewardListView) p0).showPoundEggGifts(p1);
                } else {
                    a p0 = this.this$0.getMvpView();
                    ((IPlantRewardListView) p0).showPoundEggGifts(0);
                }
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((EggGiftInfos) p1));
        }

    }

    // === Inner / Anonymous Class: PlantRewardListPresenter$2 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/gift/EggGiftInfo;>;>;
    class PlantRewardListPresenter$2 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.egg.PlantRewardListPresenter this$0;

        PlantRewardListPresenter$2(com.kiyo.mobile.presenter.egg.PlantRewardListPresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            this.onSuccess(p1, 0);
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        // Signature: (Ljava/lang/String;Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/gift/EggGiftInfo;>;)V
        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                a p0 = this.this$0.getMvpView();
                ((IPlantRewardListView) p0).onGetPoundEggRewordRecordSuccess(p1);
            }
        }

    }
}
