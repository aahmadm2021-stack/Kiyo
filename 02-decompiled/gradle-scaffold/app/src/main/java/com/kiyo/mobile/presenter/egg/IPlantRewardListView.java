package com.kiyo.mobile.presenter.egg;

// Source file: SourceFile
public abstract interface IPlantRewardListView extends com.tongdaxing.erban.libcommon.base.a {
    public abstract void dismissDialog();

    public abstract void finish();

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/gift/EggGiftInfo;>;)V
    public abstract void onGetPoundEggRewordRecordSuccess(java.util.List p0);

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/gift/EggGiftInfo;>;)V
    public abstract void showPoundEggGifts(java.util.List p0);

    public abstract void toast(int p0);

    public abstract void toast(String p0);

}