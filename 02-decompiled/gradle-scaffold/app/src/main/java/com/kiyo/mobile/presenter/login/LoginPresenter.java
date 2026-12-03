package com.kiyo.mobile.presenter.login;

import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.ApiCallback;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.auth.SmsFilterInfo;
import java.lang.annotation.Retention;
import java.util.List;
import q5.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/presenter/login/BaseCertMvpPresenter<Lcom/kiyo/mobile/presenter/login/ILoginMvpView;>;
public class LoginPresenter extends com.kiyo.mobile.presenter.login.BaseCertMvpPresenter {
    public static final int FILTER_SMS_BIND_PHONE;
    public static final int FILTER_SMS_FORGET;
    public static final int FILTER_SMS_LOGIN;
    public static final int FILTER_SMS_RESET_PHONE;
    public static final int FILTER_SMS_RESET_PWD;
    private final q5.a model;

    public LoginPresenter() {
        super();
        a v0 = new a();
        this.model = v0;
    }

    public void filterSms(String p0, String p1, String p2, int p3) {
        LoginPresenter$4 v5 = new LoginPresenter$4(this);
        this.model.b(p0, p1, p2, p3, v5);
    }

    public void getCountryList() {
        LoginPresenter$1 v1 = new LoginPresenter$1(this);
        this.model.c(v1);
    }

    public void requestResetPwdByFirebaseAuth(String p0, String p1, String p2, String p3, String p4, String p5) {
        LoginPresenter$2 v7 = new LoginPresenter$2(this);
        this.model.d(p0, p1, p2, p3, p4, p5, v7);
    }

    public void requestResetPwdByNetEaseAuth(String p0, String p1, String p2, String p3) {
        LoginPresenter$3 v5 = new LoginPresenter$3(this);
        this.model.e(p0, p1, p2, p3, v5);
    }

    // === Inner / Anonymous Class: LoginPresenter$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/ApiCallback<Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/home/CountryInfo;>;>;
    class LoginPresenter$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.ApiCallback {
        final com.kiyo.mobile.presenter.login.LoginPresenter this$0;

        LoginPresenter$1(com.kiyo.mobile.presenter.login.LoginPresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(com.tongdaxing.erban.libcommon.net.ApiException p0) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                a p0 = this.this$0.getMvpView();
                ((ILoginMvpView) p0).onGetCountryListResult(0);
            }
        }

        public void onSuccess(Object p0) {
            this.onSuccess(((List) p0));
        }

        // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/home/CountryInfo;>;)V
        public void onSuccess(java.util.List p0) {
            a v0 = this.this$0.getMvpView();
            if (v0 != 0) {
                a v0 = this.this$0.getMvpView();
                ((ILoginMvpView) v0).onGetCountryListResult(p0);
            }
        }

    }

    // === Inner / Anonymous Class: LoginPresenter$2 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class LoginPresenter$2 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.login.LoginPresenter this$0;

        LoginPresenter$2(com.kiyo.mobile.presenter.login.LoginPresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                a p0 = this.this$0.getMvpView();
                ((ILoginMvpView) p0).dismissDialog();
                a p0 = this.this$0.getMvpView();
                ((ILoginMvpView) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                a p0 = this.this$0.getMvpView();
                ((ILoginMvpView) p0).dismissDialog();
                a p0 = this.this$0.getMvpView();
                ((ILoginMvpView) p0).toast(R.string.reset_password_success);
                a p0 = this.this$0.getMvpView();
                ((ILoginMvpView) p0).finish();
            }
        }

    }

    // === Inner / Anonymous Class: LoginPresenter$3 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class LoginPresenter$3 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.login.LoginPresenter this$0;

        LoginPresenter$3(com.kiyo.mobile.presenter.login.LoginPresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                a p0 = this.this$0.getMvpView();
                ((ILoginMvpView) p0).dismissDialog();
                a p0 = this.this$0.getMvpView();
                ((ILoginMvpView) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                a p0 = this.this$0.getMvpView();
                ((ILoginMvpView) p0).dismissDialog();
                a p0 = this.this$0.getMvpView();
                ((ILoginMvpView) p0).toast(R.string.reset_password_success);
                a p0 = this.this$0.getMvpView();
                ((ILoginMvpView) p0).finish();
            }
        }

    }

    // === Inner / Anonymous Class: LoginPresenter$4 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/auth/SmsFilterInfo;>;
    class LoginPresenter$4 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.login.LoginPresenter this$0;

        LoginPresenter$4(com.kiyo.mobile.presenter.login.LoginPresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                a p0 = this.this$0.getMvpView();
                ((ILoginMvpView) p0).dismissDialog();
                a p0 = this.this$0.getMvpView();
                ((ILoginMvpView) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, com.tongdaxing.xchat_core.auth.SmsFilterInfo p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                a p0 = this.this$0.getMvpView();
                ((ILoginMvpView) p0).onFilterSmsSuccess(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((SmsFilterInfo) p1));
        }

    }

    // === Inner / Anonymous Class: LoginPresenter$FilterSmsType ===
    // Source file: SourceFile
    @Retention("RetentionPolicy.SOURCE")
    public abstract interface LoginPresenter$FilterSmsType extends java.lang.annotation.Annotation {
    }
}
