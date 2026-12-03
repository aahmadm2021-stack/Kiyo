package com.kiyo.mobile.presenter.message;

// Source file: SourceFile
public abstract interface MainMessageView extends com.tongdaxing.erban.libcommon.base.a {
    public abstract void dismissDialog();

    public abstract void finish();

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/user/AttentionInfo;>;)V
    public abstract void onGetAttentionListResult(java.util.List p0);

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/msg/BlackListInfo$ListBean;>;)V
    public abstract void onGetBlacklistResult(java.util.List p0);

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/user/FansInfo;>;)V
    public abstract void onGetFansListResult(java.util.List p0);

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/user/FriendInfo;>;)V
    public abstract void onGetFriendsListResult(java.util.List p0);

    public abstract void onRemoveBlacklist();

    public abstract void toast(int p0);

    public abstract void toast(String p0);

}