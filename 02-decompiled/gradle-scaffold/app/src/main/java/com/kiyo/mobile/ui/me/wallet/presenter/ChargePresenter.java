package com.kiyo.mobile.ui.me.wallet.presenter;

import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.bean.bills.ExpendListInfo;
import java.util.List;
import s7.a;
import t7.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/me/wallet/presenter/PayPresenter<Lt7/b;>;
public final class ChargePresenter extends com.kiyo.mobile.ui.me.wallet.presenter.PayPresenter {
    public ChargePresenter() {
        super();
    }

    public final void f(int p0, int p1, long p2) {
        a v0 = this.c();
        ChargePresenter$getBillsList$1 v5 = new ChargePresenter$getBillsList$1(this);
        v0.c(p0, p1, p2, v4, v5);
    }

    public final void g(int p0, long p1) {
        a v0 = this.c();
        ChargePresenter$getDressBillsList$1 v1 = new ChargePresenter$getDressBillsList$1(this);
        v0.d(p0, p1, p2, v1);
    }

    public final void h(int p0, int p1, long p2) {
        a v0 = this.c();
        ChargePresenter$getGameBillsList$1 v5 = new ChargePresenter$getGameBillsList$1(this);
        v0.e(p0, p1, p2, v4, v5);
    }

    public final void i(int p0, long p1) {
        a v0 = this.c();
        ChargePresenter$getGiftExpendBills$1 v1 = new ChargePresenter$getGiftExpendBills$1(this);
        v0.f(p0, p1, p2, v1);
    }

    public final void j(int p0) {
        a v0 = this.c();
        ChargePresenter$getReChargeList$1 v1 = new ChargePresenter$getReChargeList$1(this);
        v0.g(p0, v1);
    }

    // === Inner / Anonymous Class: ChargePresenter$getBillsList$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/bills/ExpendListInfo<Lcom/tongdaxing/xchat_core/bean/bills/ExpendInfo;>;>;
    public final class ChargePresenter$getBillsList$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.wallet.presenter.ChargePresenter a;

        ChargePresenter$getBillsList$1(com.kiyo.mobile.ui.me.wallet.presenter.ChargePresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.bills.ExpendListInfo p1) {
            a p0 = this.a.getMvpView();
            if (((b) p0) != 0) {
                if (p1 != 0) {
                    List p1 = p1.getBillList();
                } else {
                }
                ((b) p0).S2(0);
            }
        }

        public void onFailure(int p0, String p1) {
            this.a(p1, 0);
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((ExpendListInfo) p1));
        }

    }

    // === Inner / Anonymous Class: ChargePresenter$getDressBillsList$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/bills/ExpendListInfo<Lcom/tongdaxing/xchat_core/bean/bills/DressInfo;>;>;
    public final class ChargePresenter$getDressBillsList$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.wallet.presenter.ChargePresenter a;

        ChargePresenter$getDressBillsList$1(com.kiyo.mobile.ui.me.wallet.presenter.ChargePresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.bills.ExpendListInfo p1) {
            a p0 = this.a.getMvpView();
            if (((b) p0) != 0) {
                ((b) p0).t2(p1);
            }
        }

        public void onFailure(int p0, String p1) {
            this.a(p1, 0);
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((ExpendListInfo) p1));
        }

    }

    // === Inner / Anonymous Class: ChargePresenter$getGameBillsList$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/bills/ExpendListInfo<Lcom/tongdaxing/xchat_core/bean/bills/GameBillInfo;>;>;
    public final class ChargePresenter$getGameBillsList$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.wallet.presenter.ChargePresenter a;

        ChargePresenter$getGameBillsList$1(com.kiyo.mobile.ui.me.wallet.presenter.ChargePresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.bills.ExpendListInfo p1) {
            a p0 = this.a.getMvpView();
            if (((b) p0) != 0) {
                if (p1 != 0) {
                    List p1 = p1.getBillList();
                } else {
                }
                ((b) p0).b2(0);
            }
        }

        public void onFailure(int p0, String p1) {
            this.a(p1, 0);
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((ExpendListInfo) p1));
        }

    }

    // === Inner / Anonymous Class: ChargePresenter$getGiftExpendBills$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/bills/ExpendListInfo<Lcom/tongdaxing/xchat_core/bean/bills/ExpendInfo;>;>;
    public final class ChargePresenter$getGiftExpendBills$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.wallet.presenter.ChargePresenter a;

        ChargePresenter$getGiftExpendBills$1(com.kiyo.mobile.ui.me.wallet.presenter.ChargePresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.bills.ExpendListInfo p1) {
            a p0 = this.a.getMvpView();
            if (((b) p0) != 0) {
                ((b) p0).B0(p1);
            }
        }

        public void onFailure(int p0, String p1) {
            this.a(p1, 0);
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((ExpendListInfo) p1));
        }

    }

    // === Inner / Anonymous Class: ChargePresenter$getReChargeList$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<+Lcom/tongdaxing/xchat_core/pay/bean/ChargeItemInfo;>;>;
    public final class ChargePresenter$getReChargeList$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.wallet.presenter.ChargePresenter a;

        ChargePresenter$getReChargeList$1(com.kiyo.mobile.ui.me.wallet.presenter.ChargePresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (((b) p0) != 0) {
                ((b) p0).toast(p1);
                ((b) p0).o0(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.a.getMvpView();
            if (((b) p0) != 0) {
                ((b) p0).o0(p1);
            }
        }

    }
}
