package com.kiyo.mobile.presenter.message;

// Source file: SourceFile
public abstract interface MessageFriendListView extends com.tongdaxing.erban.libcommon.base.a {
    public abstract void dismissDialog();

    public abstract void finish();

    public abstract void onCheckBlacklist(boolean p0);

    public abstract void onCheckBlacklistFailed(String p0);

    public abstract void toast(int p0);

    public abstract void toast(String p0);

}