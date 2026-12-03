package com.kiyo.mobile.presenter.home;

// Source file: SourceFile
public abstract interface IHomeView extends com.tongdaxing.erban.libcommon.base.a {
    public abstract void dismissDialog();

    public abstract void finish();

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/home/HomeRoom;>;)V
    public abstract void onGetCountryVideoRoomListResult(java.util.List p0);

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/VideoRoomTagInfo;>;)V
    public abstract void onGetHomeRoomTagListResult(java.util.List p0);

    public abstract void onGetHomeTopInfoResult(com.tongdaxing.xchat_core.bean.user.HomeTopInfo p0);

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/home/HomeRoom;>;)V
    public abstract void onGetTagVideoRoomListResult(java.util.List p0);

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/home/ContinentsInfo;>;)V
    public abstract void onGetVideoRoomContinentsResult(java.util.List p0);

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/home/HomeRoom;>;)V
    public abstract void onHomeAttentionListSuccess(java.util.List p0);

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/home/HomeRoom;>;)V
    public abstract void onLiveVideoRoomSucceed(java.util.List p0);

    public abstract void toast(int p0);

    public abstract void toast(String p0);

}