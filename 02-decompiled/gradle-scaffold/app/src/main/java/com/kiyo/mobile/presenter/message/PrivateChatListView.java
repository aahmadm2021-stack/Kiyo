package com.kiyo.mobile.presenter.message;

// Source file: SourceFile
public abstract interface PrivateChatListView extends com.tongdaxing.erban.libcommon.base.a {
    public abstract void dismissDialog();

    public abstract void finish();

    public abstract void onCheckBlacklist(boolean p0, com.netease.nimlib.sdk.msg.model.RecentContact p1);

    public abstract void onCheckBlacklistFailed(String p0);

    public abstract void toast(int p0);

    public abstract void toast(String p0);

}