package com.kiyo.mobile.presenter.rankinglist;

// Source file: SourceFile
public abstract interface IRankingListView extends com.tongdaxing.erban.libcommon.base.a {
    public abstract void dismissDialog();

    public abstract void finish();

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/rank/RankItemInfo;>;Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/rank/RankItemInfo;>;JJ)V
    public abstract void getRankListResult(java.util.List p0, java.util.List p1, long p2, long p3);

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/RankingItemInfo;>;)V
    public abstract void onGetAudioRoomRankingListResult(java.util.List p0);

    public abstract void onGetRankAreaListResult();

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/rank/RoomRankInfo;>;)V
    public abstract void onGetVideoRankListResult(java.util.List p0);

    public abstract void toast(int p0);

    public abstract void toast(String p0);

}