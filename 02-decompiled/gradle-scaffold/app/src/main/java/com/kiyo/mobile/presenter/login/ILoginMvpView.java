package com.kiyo.mobile.presenter.login;

// Source file: SourceFile
public abstract interface ILoginMvpView extends com.kiyo.mobile.presenter.login.IBaseCertMvpView {
    public abstract void dismissDialog();

    public abstract void finish();

    public abstract void onFilterSmsSuccess(com.tongdaxing.xchat_core.auth.SmsFilterInfo p0);

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/home/CountryInfo;>;)V
    public abstract void onGetCountryListResult(java.util.List p0);

    public abstract void toast(int p0);

    public abstract void toast(String p0);

}