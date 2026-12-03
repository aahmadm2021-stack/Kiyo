package com.kiyo.mobile.presenter.login;

// Source file: SourceFile
public abstract interface IBaseCertMvpView extends com.tongdaxing.erban.libcommon.base.a {
    public abstract void dismissDialog();

    public abstract void finish();

    public abstract void onInitCheckUserInfoFail(String p0);

    public abstract void onInitCheckUserInfoSuccess(boolean p0);

    public abstract void toast(int p0);

    public abstract void toast(String p0);

}