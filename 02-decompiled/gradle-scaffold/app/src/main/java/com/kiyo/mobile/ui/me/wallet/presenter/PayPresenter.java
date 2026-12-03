package com.kiyo.mobile.ui.me.wallet.presenter;

import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.pay.bean.WalletInfo;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.v;
import s7.a;
import t7.d;

// Source file: SourceFile
// Generic Signature: <T::Lt7/d;>Lcom/tongdaxing/xchat_core/BaseMvpPresenter<TT;>;
public class PayPresenter extends com.tongdaxing.xchat_core.BaseMvpPresenter {
    private final kotlin.f a;

    public PayPresenter() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, PayPresenter$payModel$2.INSTANCE);
        this.a = v0;
    }

    public static void e(com.kiyo.mobile.ui.me.wallet.presenter.PayPresenter p0, boolean p1, int p2, Object p3) {
        if (p3 == 0) {
            if ((p2 & 1) != 0) {
            }
            p0.d(0);
            return;
        }
        UnsupportedOperationException p0 = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshWalletInfo");
        throw p0;
    }

    public final void a(String p0, p4.a p1, int p2) {
        t.f(p0, "orderNum");
        t.f(p1, "orderInfo");
        a v0 = this.c();
        PayPresenter$checkOrder$1 v1 = new PayPresenter$checkOrder$1(this, p1);
        v0.a(p0, p1, p2, v1);
    }

    public final void b(String p0, int p1, String p2) {
        t.f(p0, "productId");
        t.f(p2, "skuType");
        a v0 = this.c();
        PayPresenter$generateOrder$1 v1 = new PayPresenter$generateOrder$1(this, p0, p2);
        v0.b(p0, p1, v1);
    }

    protected final s7.a c() {
        Object v0 = this.a.getValue();
        return ((a) v0);
    }

    public final void d(boolean p0) {
        a v0 = this.c();
        PayPresenter$refreshWalletInfo$1 v1 = new PayPresenter$refreshWalletInfo$1(this, p0);
        v0.h(v1);
    }

    // === Inner / Anonymous Class: PayPresenter$checkHuaWeiOrder$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    public final class PayPresenter$checkHuaWeiOrder$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.wallet.presenter.PayPresenter a;

        public void onFailure(int p0, String p1) {
            return;
        }

        public void onSuccess(String p0, Object p1) {
            this.a.d(1);
        }

    }

    // === Inner / Anonymous Class: PayPresenter$checkOrder$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    public final class PayPresenter$checkOrder$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.wallet.presenter.PayPresenter a;
        final p4.a b;

        PayPresenter$checkOrder$1(com.kiyo.mobile.ui.me.wallet.presenter.PayPresenter p0, p4.a p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (((d) p0) != 0) {
                ((d) p0).dismissDialog();
                ((d) p0).P0(this.b, p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p1 = this.a.getMvpView();
            if (((d) p1) != 0) {
                ((d) p1).dismissDialog();
                ((d) p1).G0(this.b, p0);
            }
        }

    }

    // === Inner / Anonymous Class: PayPresenter$generateOrder$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/String;>;
    public final class PayPresenter$generateOrder$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.wallet.presenter.PayPresenter a;
        final String b;
        final String c;

        PayPresenter$generateOrder$1(com.kiyo.mobile.ui.me.wallet.presenter.PayPresenter p0, String p1, String p2) {
            this.a = p0;
            this.b = p1;
            this.c = p2;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (((d) p0) != 0) {
                ((d) p0).dismissDialog();
                ((d) p0).z1(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((String) p1));
        }

        public void onSuccess(String p0, String p1) {
            a v0 = this.a.getMvpView();
            if (((d) v0) != 0) {
                ((d) v0).dismissDialog();
                ((d) v0).K2(p0, p1, this.b, this.c);
            }
        }

    }

    // === Inner / Anonymous Class: PayPresenter$refreshWalletInfo$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/pay/bean/WalletInfo;>;
    public final class PayPresenter$refreshWalletInfo$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.wallet.presenter.PayPresenter a;
        final boolean b;

        PayPresenter$refreshWalletInfo$1(com.kiyo.mobile.ui.me.wallet.presenter.PayPresenter p0, boolean p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (((d) p0) != 0) {
                ((d) p0).B(p1);
            }
        }

        public void onSuccess(String p0, com.tongdaxing.xchat_core.pay.bean.WalletInfo p1) {
            if (p1 != 0) {
                a v0 = this.a.getMvpView();
                if (((d) v0) != 0) {
                    ((d) v0).s(p1, this.b);
                } else {
                }
                if (0 == 0) {
                    a p1 = this.a.getMvpView();
                    if (((d) p1) != 0) {
                        ((d) p1).B(p0);
                    }
                }
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((WalletInfo) p1));
        }

    }
}
