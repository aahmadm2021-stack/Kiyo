package com.kiyo.mobile.presenter.redpackage;

// Source file: SourceFile
public abstract interface IRedPackageView extends com.tongdaxing.erban.libcommon.base.a {
    public abstract void dismissDialog();

    public abstract void finish();

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/room/lucky/LuckyBagInfo;>;)V
    public abstract void onGetRoomLuckyDetailListResult(java.util.List p0);

    public abstract void onGrabRoomLuckyBagAlreadyReceived();

    public abstract void onGrabRoomLuckyBagReset();

    public abstract void onGrabRoomLuckyBagResult(int p0);

    public abstract void onInitRoomLuckyBagResult(com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p0);

    public abstract void toast(int p0);

    public abstract void toast(String p0);

}