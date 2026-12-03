package com.kiyo.mobile.presenter.login;

import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;

// Source file: SourceFile
// Generic Signature: <V::Lcom/kiyo/mobile/presenter/login/IBaseCertMvpView;>Lcom/tongdaxing/xchat_core/BaseMvpPresenter<TV;>;
public class BaseCertMvpPresenter extends com.tongdaxing.xchat_core.BaseMvpPresenter {
    public BaseCertMvpPresenter() {
        super();
    }

    public void checkUserInfoValid(com.tongdaxing.xchat_core.auth.AccountInfo p0) {
        IBaseCore v0 = CoreManager.getCore(IUserCore.class);
        BaseCertMvpPresenter$1 v1 = new BaseCertMvpPresenter$1(this);
        ((IUserCore) v0).checkUserInfoValid(p0, v1);
    }

    // === Inner / Anonymous Class: BaseCertMvpPresenter$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Boolean;>;
    class BaseCertMvpPresenter$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.presenter.login.BaseCertMvpPresenter this$0;

        BaseCertMvpPresenter$1(com.kiyo.mobile.presenter.login.BaseCertMvpPresenter p0) {
            this.this$0 = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                a p0 = this.this$0.getMvpView();
                ((IBaseCertMvpView) p0).onInitCheckUserInfoFail(p1);
            }
        }

        public void onFinish() {
            a v0 = this.this$0.getMvpView();
            if (v0 != 0) {
                a v0 = this.this$0.getMvpView();
                ((IBaseCertMvpView) v0).dismissDialog();
            }
        }

        public void onSuccess(String p0, Boolean p1) {
            a p0 = this.this$0.getMvpView();
            if (p0 != 0) {
                a p0 = this.this$0.getMvpView();
                boolean p1 = p1.booleanValue();
                ((IBaseCertMvpView) p0).onInitCheckUserInfoSuccess(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((Boolean) p1));
        }

    }
}
