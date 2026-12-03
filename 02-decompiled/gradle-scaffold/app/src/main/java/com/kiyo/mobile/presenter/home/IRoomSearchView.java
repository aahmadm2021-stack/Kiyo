package com.kiyo.mobile.presenter.home;

// Source file: SourceFile
public abstract interface IRoomSearchView extends com.tongdaxing.erban.libcommon.base.a {
    public abstract void dismissDialog();

    public abstract void finish();

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/home/HomeRoom;>;)V
    public abstract void onSearchRoomListResult(java.util.List p0);

    public abstract void toast(int p0);

    public abstract void toast(String p0);

}