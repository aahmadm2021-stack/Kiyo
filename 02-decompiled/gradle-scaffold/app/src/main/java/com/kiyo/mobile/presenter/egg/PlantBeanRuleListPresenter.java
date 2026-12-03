package com.kiyo.mobile.presenter.egg;

import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import java.util.List;
import o5.a;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/BaseMvpPresenter<Lcom/kiyo/mobile/presenter/egg/IPlantBeanRuleListView;>;
public class PlantBeanRuleListPresenter extends com.tongdaxing.xchat_core.BaseMvpPresenter {
    private final o5.a poundEggModel;

    public PlantBeanRuleListPresenter() {
        super();
        a v0 = new a();
        this.poundEggModel = v0;
    }

    public void getRuleList() {
        PlantBeanRuleListPresenter$1 v1 = new PlantBeanRuleListPresenter$1(this);
        this.poundEggModel.f(v1);
    }

    // === Inner / Anonymous Class: PlantBeanRuleListPresenter$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<Ljava/lang/String;>;>;
    class PlantBeanRuleListPresenter$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.egg.PlantBeanRuleListPresenter this$0;

        PlantBeanRuleListPresenter$1(com.kiyo.mobile.presenter.egg.PlantBeanRuleListPresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                a p0 = this.this$0.getMvpView();
                ((IPlantBeanRuleListView) p0).toast(p1);
                a p0 = this.this$0.getMvpView();
                ((IPlantBeanRuleListView) p0).showRuleList(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        // Signature: (Ljava/lang/String;Ljava/util/List<Ljava/lang/String;>;)V
        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                a p0 = this.this$0.getMvpView();
                ((IPlantBeanRuleListView) p0).showRuleList(p1);
            }
        }

    }
}
