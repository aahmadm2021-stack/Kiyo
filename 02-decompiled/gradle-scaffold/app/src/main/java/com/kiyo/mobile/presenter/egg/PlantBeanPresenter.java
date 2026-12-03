package com.kiyo.mobile.presenter.egg;

import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.ApiResponse;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.gift.EggFreeGiftInfo;
import com.tongdaxing.xchat_core.bean.gift.EggGiftInfo;
import com.tongdaxing.xchat_core.bean.gift.IGiftCore;
import com.tongdaxing.xchat_core.bean.room.DrawCfg;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import java.util.Iterator;
import java.util.List;
import m9.a;
import o5.a;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/BaseMvpPresenter<Lcom/kiyo/mobile/presenter/egg/IPlantBeanView;>;
public class PlantBeanPresenter extends com.tongdaxing.xchat_core.BaseMvpPresenter {
    private o5.a poundEggModel;

    public PlantBeanPresenter() {
        super();
        a v0 = new a();
        this.poundEggModel = v0;
    }

    static void a(com.kiyo.mobile.presenter.egg.PlantBeanPresenter p0) {
        p0.refreshGiftList();
    }

    static void b(com.kiyo.mobile.presenter.egg.PlantBeanPresenter p0, java.util.List p1) {
        p0.setLotteryGiftInfo(p1);
    }

    private void refreshGiftList() {
        IBaseCore v0 = CoreManager.getCore(IGiftCore.class);
        ((IGiftCore) v0).requestPackageGiftList();
    }

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/gift/EggGiftInfo;>;)V
    private void setLotteryGiftInfo(java.util.List p0) {
        boolean v0 = a.a(p0);
        if (v0 != 0) {
            return;
        }
        Iterator p0 = p0.iterator();
        boolean v0 = p0.hasNext();
        if (v0 != 0) {
            Object v0 = p0.next();
            int v1 = ((EggGiftInfo) v0).getGoldPrice();
            if (v1 < 500) {
                // loop back -> :goto_b
            }
            IBaseCore v1 = CoreManager.getCore(IGiftCore.class);
            int v2 = ((EggGiftInfo) v0).getGiftNum();
            ((IGiftCore) v1).sendLotteryMeg(((EggGiftInfo) v0), v2);
            // loop back -> :goto_b
        }
    }

    public void getPoundCfg() {
        PlantBeanPresenter$4 v1 = new PlantBeanPresenter$4(this);
        this.poundEggModel.a(v1);
    }

    public void getPoundEggFreeReward(int p0, boolean p1) {
        PlantBeanPresenter$1 v1 = new PlantBeanPresenter$1(this, p1);
        this.poundEggModel.g(p0, v1);
    }

    public void getPoundEggFreeTimes() {
        PlantBeanPresenter$3 v1 = new PlantBeanPresenter$3(this);
        this.poundEggModel.b(v1);
    }

    public void poundEggFree(boolean p0) {
        PlantBeanPresenter$2 v1 = new PlantBeanPresenter$2(this, p0);
        this.poundEggModel.h(v1);
    }

    // === Inner / Anonymous Class: PlantBeanPresenter$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/MyCallBack<Lcom/tongdaxing/erban/libcommon/net/ApiResponse<Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/gift/EggGiftInfo;>;>;>;
    class PlantBeanPresenter$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack {
        final com.kiyo.mobile.presenter.egg.PlantBeanPresenter this$0;
        final boolean val$playAnim;

        PlantBeanPresenter$1(com.kiyo.mobile.presenter.egg.PlantBeanPresenter p0, boolean p1) {
            this.this$0 = p0;
            this.val$playAnim = p1;
            super();
        }

        public void onError(Exception p0) {
            a v0 = this.this$0.getMvpView();
            if (v0 != 0) {
                a v0 = this.this$0.getMvpView();
                String p0 = p0.getMessage();
                ((IPlantBeanView) v0).showPoundEggErrorAndToast(p0);
            }
        }

        // Signature: (Lcom/tongdaxing/erban/libcommon/net/ApiResponse<Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/gift/EggGiftInfo;>;>;)V
        public void onResponse(com.tongdaxing.erban.libcommon.net.ApiResponse p0) {
            if (p0 != 0) {
                boolean v0 = p0.isSuccess();
                if (v0 != 0) {
                    a v0 = this.this$0.getMvpView();
                    if (v0 != 0) {
                        a v0 = this.this$0.getMvpView();
                        Object v1 = p0.getResponseData();
                        ((IPlantBeanView) v0).showPoundEggReward(((List) v1), this.val$playAnim);
                        a v0 = this.this$0.getMvpView();
                        ((IPlantBeanView) v0).refreshGold();
                        Object p0 = p0.getResponseData();
                        PlantBeanPresenter.b(this.this$0, ((List) p0));
                        PlantBeanPresenter.a(this.this$0);
                        a v0 = this.this$0.getMvpView();
                        if (v0 != 0) {
                            a v0 = this.this$0.getMvpView();
                            String p0 = this.this$0.getMessage();
                            ((IPlantBeanView) v0).showPoundEggErrorAndToast(p0);
                            a p0 = this.this$0.getMvpView();
                            if (p0 != 0) {
                                a p0 = this.this$0.getMvpView();
                                String v0 = this.this$0.getString(R.string.data_exception);
                                ((IPlantBeanView) p0).showPoundEggErrorAndToast(v0);
                            }
                        }
                    }
                }
            }
        }

        public void onResponse(Object p0) {
            this.onResponse(((ApiResponse) p0));
        }

    }

    // === Inner / Anonymous Class: PlantBeanPresenter$2 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/MyCallBack<Lcom/tongdaxing/erban/libcommon/net/ApiResponse<Lcom/tongdaxing/xchat_core/bean/gift/EggFreeGiftInfo;>;>;
    class PlantBeanPresenter$2 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack {
        final com.kiyo.mobile.presenter.egg.PlantBeanPresenter this$0;
        final boolean val$playAnim;

        PlantBeanPresenter$2(com.kiyo.mobile.presenter.egg.PlantBeanPresenter p0, boolean p1) {
            this.this$0 = p0;
            this.val$playAnim = p1;
            super();
        }

        public void onError(Exception p0) {
            a v0 = this.this$0.getMvpView();
            if (v0 != 0) {
                a v0 = this.this$0.getMvpView();
                String p0 = p0.getMessage();
                ((IPlantBeanView) v0).showPoundEggErrorAndToast(p0);
            }
        }

        // Signature: (Lcom/tongdaxing/erban/libcommon/net/ApiResponse<Lcom/tongdaxing/xchat_core/bean/gift/EggFreeGiftInfo;>;)V
        public void onResponse(com.tongdaxing.erban.libcommon.net.ApiResponse p0) {
            if (p0 != 0) {
                boolean v0 = p0.isSuccess();
                if (v0 != 0) {
                    a v0 = this.this$0.getMvpView();
                    if (v0 != 0) {
                        Object v0 = p0.getResponseData();
                        if (v0 != 0) {
                            Object v0 = p0.getResponseData();
                            List v0 = ((EggFreeGiftInfo) v0).getFreeDrawGiftList();
                        } else {
                        }
                        a v1 = this.this$0.getMvpView();
                        ((IPlantBeanView) v1).showPoundEggReward(0, this.val$playAnim);
                        a v1 = this.this$0.getMvpView();
                        ((IPlantBeanView) v1).refreshGold();
                        PlantBeanPresenter.b(this.this$0, 0);
                        PlantBeanPresenter.a(this.this$0);
                        a v0 = this.this$0.getMvpView();
                        Object v1 = p0.getResponseData();
                        if (v1 != 0) {
                            Object p0 = p0.getResponseData();
                            int p0 = ((EggFreeGiftInfo) p0).getFreeDrawGiftTimes();
                        } else {
                        }
                        ((IPlantBeanView) v0).showPoundEggFreeTimes(0);
                        a v0 = this.this$0.getMvpView();
                        if (v0 != 0) {
                            a v0 = this.this$0.getMvpView();
                            String p0 = 0.getMessage();
                            ((IPlantBeanView) v0).showPoundEggErrorAndToast(p0);
                            a p0 = this.this$0.getMvpView();
                            if (p0 != 0) {
                                a p0 = this.this$0.getMvpView();
                                String v0 = this.this$0.getString(R.string.data_exception);
                                ((IPlantBeanView) p0).showPoundEggErrorAndToast(v0);
                            }
                        }
                    }
                }
            }
        }

        public void onResponse(Object p0) {
            this.onResponse(((ApiResponse) p0));
        }

    }

    // === Inner / Anonymous Class: PlantBeanPresenter$3 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/MyCallBack<Lcom/tongdaxing/xchat_framework/util/util/json/Json;>;
    class PlantBeanPresenter$3 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack {
        final com.kiyo.mobile.presenter.egg.PlantBeanPresenter this$0;

        PlantBeanPresenter$3(com.kiyo.mobile.presenter.egg.PlantBeanPresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onError(Exception p0) {
            return;
        }

        public void onResponse(com.tongdaxing.xchat_framework.util.util.json.Json p0) {
            if (p0 != 0) {
                int v0 = p0.num("code");
                if (v0 == 200) {
                    Json p0 = p0.json("data");
                    if (p0 != 0) {
                        a v0 = this.this$0.getMvpView();
                        if (v0 != 0) {
                            a v0 = this.this$0.getMvpView();
                            int v1 = p0.num("switchBtn", 0);
                            if (v1 == 1) {
                            }
                            ((IPlantBeanView) v0).showPoundEggFreeBtn(1);
                            a v0 = this.this$0.getMvpView();
                            int p0 = p0.num("freeDrawTimes");
                            ((IPlantBeanView) v0).showPoundEggFreeTimes(p0);
                        }
                    }
                }
            }
        }

        public void onResponse(Object p0) {
            this.onResponse(((Json) p0));
        }

    }

    // === Inner / Anonymous Class: PlantBeanPresenter$4 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/DrawCfg;>;
    class PlantBeanPresenter$4 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.egg.PlantBeanPresenter this$0;

        PlantBeanPresenter$4(com.kiyo.mobile.presenter.egg.PlantBeanPresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            StringBuilder v0 = new StringBuilder();
            v0.append("getPoundCfg fail,");
            v0.append(p0);
            v0.append(" : ");
            v0.append(p1);
            String p0 = v0.toString();
            LogUtil.i(p0);
        }

        public void onSuccess(String p0, com.tongdaxing.xchat_core.bean.room.DrawCfg p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                a p0 = this.this$0.getMvpView();
                ((IPlantBeanView) p0).refreshCfg(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((DrawCfg) p1));
        }

    }
}
