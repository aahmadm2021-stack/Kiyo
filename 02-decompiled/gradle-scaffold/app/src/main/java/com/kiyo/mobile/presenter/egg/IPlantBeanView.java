package com.kiyo.mobile.presenter.egg;

// Source file: SourceFile
public abstract interface IPlantBeanView extends com.tongdaxing.erban.libcommon.base.a {
    public abstract void dismissDialog();

    public abstract void finish();

    public abstract void refreshCfg(com.tongdaxing.xchat_core.bean.room.DrawCfg p0);

    public abstract void refreshGold();

    public abstract void showPoundEggErrorAndToast(String p0);

    public abstract void showPoundEggFreeBtn(boolean p0);

    public abstract void showPoundEggFreeTimes(int p0);

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/gift/EggGiftInfo;>;Z)V
    public abstract void showPoundEggReward(java.util.List p0, boolean p1);

    public abstract void toast(int p0);

    public abstract void toast(String p0);

}