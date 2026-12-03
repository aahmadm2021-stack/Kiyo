package com.kiyo.mobile.ui.me.wallet.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.h;
import com.google.android.gms.common.GoogleApiAvailability;
import com.hule.core.billing.manager.BillingManager;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.me.wallet.presenter.PayPresenter;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.CoroutineScopeExtKt;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.pay.bean.ChargeItemInfo;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import f9.a;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import kotlin.coroutines.a;
import kotlin.jvm.internal.t;
import kotlinx.coroutines.d0;
import p4.a;
import p4.b;
import t7.a;
import t7.c;
import z4.a;
import z4.b;

// Source file: SourceFile
// Generic Signature: <V::Lt7/d;P:Lcom/kiyo/mobile/ui/me/wallet/presenter/PayPresenter<TV;>;>Lcom/kiyo/mobile/base/activity/BaseMvpActivity<TV;TP;>;Lt7/b;Ls4/o;Ls4/p;
public abstract class BaseMvpBillingActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements t7.b, s4.o, s4.p {
    public static final com.kiyo.mobile.ui.me.wallet.activity.BaseMvpBillingActivity$a j;
    private com.tongdaxing.xchat_core.pay.bean.ChargeItemInfo a;
    private boolean b;
    private final java.util.Stack c;
    private com.hule.core.billing.manager.BillingManager d;
    private int e;
    private com.android.billingclient.api.SkuDetails f;
    private boolean g;
    private boolean h;
    private final kotlinx.coroutines.d0 i;

    static {
        BaseMvpBillingActivity$a v0 = new BaseMvpBillingActivity$a(0);
        BaseMvpBillingActivity.j = v0;
    }

    public BaseMvpBillingActivity() {
        super();
        Stack v0 = new Stack();
        this.c = v0;
        BaseMvpBillingActivity$b v1 = new BaseMvpBillingActivity$b(d0.c0);
        this.i = v1;
    }

    private final void C1(String p0, com.android.billingclient.api.Purchase p1) {
        String v0 = p1.a();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        long v0 = ((PayPresenter) v0).getCurrentUserId();
        ArrayList v2 = p1.f();
        Object v2 = v2.get(0);
        DemoCache.removeOrderNum(v0, v1, ((String) v2));
        this.w1();
        if (p0 != 0) {
            int p0 = p0.length();
            if (p0 == 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                a.c(this, "wallet_on_purchases_error");
                b.c("wallet_on_purchases_error");
                this.q1("{success:false, error:'purchases error, onAcknowledge token is empty'}");
                LogUtil.i("BillingLoggerImpl", "onConsumeOrAcknowledgeFinished --> pay error.");
                String p0 = this.getString(R.string.pay_exception);
                this.toast(p0);
                return;
            }
            String p0 = this.getString(R.string.pay_success);
            this.toast(p0);
            a.c(this, "wallet_on_purchases");
            b.c("wallet_on_purchases");
            if (this.a != 0) {
                double v1 = this.a.getMoney();
            } else {
            }
            String v1 = String.valueOf(0, ((String) v2));
            a.e(this, this.f, p1, v1, 0);
            BranchTrackManager.completePurchase(this, this.f, this.a);
            LogUtil.i("BillingLoggerImpl", "onConsumeOrAcknowledgeFinished --> SUCCESS.");
            this.q1("{success:true,error:null}");
            this.K1();
        }
    }

    private final void E1(java.util.List p0, boolean p1) {
        int v0 = p0.size();
        StringBuilder v1 = new StringBuilder();
        v1.append("onPurchasesInAppUpdated --> checkOrderCache : ");
        v1.append(p1);
        v1.append(" ; purchases : ");
        v1.append(v0);
        String v0 = v1.toString();
        LogUtil.i("BillingLoggerImpl", v0);
        if (p1 != 0) {
            Iterator p0 = p0.iterator();
            boolean p1 = p0.hasNext();
            if (p1 != 0) {
                Object p1 = p0.next();
                this.p1(((Purchase) p1));
                // loop back -> :goto_28
            }
            this.N1();
        } else {
            if (this.a != 0) {
                String p0 = this.a.getChargeProdId();
            } else {
            }
            if (0 != 0) {
                int p1 = 0.length();
                if (p1 == 0) {
                } else {
                } else {
                }
                if (1 != 0) {
                    a.c(this, "wallet_on_purchases_error");
                    b.c("wallet_on_purchases_error");
                    this.q1("{success:false, error:'purchases error, product info error!'}");
                    LogUtil.i("BillingLoggerImpl", "onPurchasesInAppUpdated --> pay error.");
                    this.toast(R.string.pay_exception);
                } else {
                    this.r1(R.string.pay_exception);
                }
            }
        }
    }

    private final void F1(java.util.List p0, boolean p1) {
        if (p1 != 0) {
            Iterator p0 = p0.iterator();
            boolean p1 = p0.hasNext();
            if (p1 != 0) {
                Object p1 = p0.next();
                this.p1(((Purchase) p1));
                // loop back -> :goto_6
            }
            this.N1();
        } else {
            if (this.a != 0) {
                String p0 = this.a.getChargeProdId();
            } else {
            }
            if (0 != 0) {
                int p1 = 0.length();
                if (p1 == 0) {
                } else {
                } else {
                }
                if (1 != 0) {
                    a.c(this, "wallet_on_purchases_error");
                    b.c("wallet_on_purchases_error");
                    this.q1("{success:false, error:'purchases error, product info error!'}");
                    LogUtil.i("BillingLoggerImpl", "onPurchasesSubsUpdated --> pay error.");
                    this.toast(R.string.pay_exception);
                } else {
                    this.r1(R.string.pay_exception);
                }
            }
        }
    }

    private final void H1(p4.a p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        long v0 = ((PayPresenter) v0).getCurrentUserId();
        String v0 = DemoCache.getCacheOrderNum(v0, v1, p0);
        t.e(v0, "getCacheOrderNum(...)");
        this.P1(v0, p0);
    }

    private final void I1(p4.a p0) {
        BaseMvpBillingActivity$processOrderPurchaseState$1 v0 = new BaseMvpBillingActivity$processOrderPurchaseState$1(this, p0, 0);
        CoroutineScopeExtKt.d(this, v0);
    }

    private final void N1() {
        boolean v0 = this.c.isEmpty();
        if (v0 != 0) {
            i v0 = this.getDialogManager();
            v0.e();
            return;
        }
        Object v0 = this.c.pop();
        t.e(v0, "pop(...)");
        this.H1(((a) v0));
    }

    private final void P1(String p0, p4.a p1) {
        if (p0 != 0) {
            int v2 = p0.length();
            if (v2 == 0) {
            } else {
            } else {
            }
            if (1 == 0) {
            } else {
            }
            Purchase v3 = p1.b();
            int v3 = v3.c();
            i v4 = this.getDialogManager();
            boolean v5 = v4.i();
            if (v5 == 0) {
            } else {
            }
            if (0 != 0) {
                String v5 = this.getString(R.string.order_check);
                0.A(v5, 0);
            }
            Purchase v4 = p1.b();
            String v4 = v4.a();
            StringBuilder v5 = new StringBuilder();
            v5.append("订单校验 rechargeType = ");
            v5.append(this.e);
            v5.append(" orderNum = ");
            v5.append(p0);
            v5.append(" googleOrderId = ");
            v5.append(v4);
            v5.append(" purchaseState : ");
            v5.append(v3);
            v5.append(".");
            String v0 = v5.toString();
            LogUtil.i("BillingLoggerImpl", v0);
            if (v3 != 0) {
                if (v3 != 1) {
                    if (v3 != 2) {
                        LogUtil.i("BillingLoggerImpl", "verifyOrder --> PURCHASED.");
                        AbstractMvpPresenter p0 = this.getMvpPresenter();
                        ((PayPresenter) p0).a("", p1, this.e);
                    } else {
                        if (v3 == 0) {
                        } else {
                        }
                        StringBuilder v1 = new StringBuilder();
                        v1.append("verifyOrder --> ");
                        v1.append("PENDING");
                        v1.append(((PayPresenter) p0));
                        String p0 = v1.toString();
                        LogUtil.i("BillingLoggerImpl", p0);
                        this.I1(p1);
                    }
                }
            }
        }
    }

    public static final void l1(com.kiyo.mobile.ui.me.wallet.activity.BaseMvpBillingActivity p0, p4.a p1) {
        p0.o1(p1);
    }

    public static final void n1(com.kiyo.mobile.ui.me.wallet.activity.BaseMvpBillingActivity p0) {
        p0.w1();
    }

    private final void o1(p4.a p0) {
        Purchase v0 = p0.b();
        String v0 = v0.a();
        int v1 = p0.a();
        StringBuilder v2 = new StringBuilder();
        v2.append("addCheckErrorOrder --> orderId : ");
        v2.append(v0);
        v2.append(" ; checkCount : ");
        v2.append(v1);
        v2.append(".");
        String v2 = v2.toString();
        LogUtil.i("BillingLoggerImpl", v2);
        int v2 = p0.a();
        p0.d((v2 + -1));
        int v2 = p0.a();
        if (v2 > 0) {
            Purchase v2 = p0.b();
            String v2 = v2.a();
            int v4 = p0.a();
            StringBuilder v5 = new StringBuilder();
            v5.append("addCheckErrorOrder --> changed orderId : ");
            v5.append(v2);
            v5.append(" ; checkCount : ");
            v5.append(v4);
            v5.append(".");
            String v0 = v5.toString();
            LogUtil.i("BillingLoggerImpl", v0);
            this.c.add(p0);
        } else {
            Purchase p0 = p0.b();
            String p0 = p0.a();
            StringBuilder v0 = new StringBuilder();
            v0.append("addCheckErrorOrder --> order check error, orderID : ");
            v0.append(p0);
            v0.append(".");
            String p0 = v0.toString();
            LogUtil.i("BillingLoggerImpl", p0);
        }
    }

    private final void p1(com.android.billingclient.api.Purchase p0) {
        LogUtil.i("BillingLoggerImpl", "add order cache.");
        Iterator v0 = this.c.iterator();
        boolean v2 = v0.hasNext();
        if (v2 != 0) {
            Object v2 = v0.next();
            Purchase v2 = ((a) v2).b();
            String v2 = v2.a();
            String v5 = p0.a();
            boolean v2 = t.a(v2, v5);
            if (v2 == 0) { /* -> :cond_d */ }
        } else {
        }
        if (0 != 0) {
            LogUtil.i("BillingLoggerImpl", "addOrderCache --> isAdd state is true.");
            return;
        }
        a v0 = new a("addOrderCache --> isAdd state is true.");
        String p0 = this.t1();
        boolean v1 = t.a("subs", p0);
        if (v1 != 0) {
            AbstractMvpPresenter v1 = this.getMvpPresenter();
            long v1 = ((PayPresenter) v1).getCurrentUserId();
            String v1 = DemoCache.getCacheOrderNum(v1, v2, v0);
            t.e(v1, "getCacheOrderNum(...)");
            int v1 = v1.length();
            if (v1 == 0) {
            } else {
            }
            if (0 != 0) {
                return;
            }
        }
        v0.e(p0);
        this.c.add(v0);
    }

    private final void r1(String p0) {
        if (this.b != 0) {
            LogUtil.i("BillingLoggerImpl", "generateOrder --> _isRecharging : true.");
            return;
        }
        try {
            this.b = 1;
            i v0 = this.getDialogManager();
            boolean v1 = v0.i();
            if (v1 == 0) {
            } else {
            }
            if (0 != 0) {
                String v1 = this.getString(R.string.waiting_text);
                0.A(v1, 0);
            }
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            String v2 = this.t1();
            ((PayPresenter) v0).b("BillingLoggerImpl", this.e, v2);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void w1() {
        boolean v0 = this.c.isEmpty();
        if (v0 != 0) {
            i v0 = this.getDialogManager();
            v0.e();
        } else {
            Object v0 = this.c.pop();
            t.e(v0, "pop(...)");
            this.H1(((a) v0));
        }
    }

    public void B(String p0) {
        c.e(this, p0);
    }

    public void B0(com.tongdaxing.xchat_core.bean.bills.ExpendListInfo p0) {
        a.d(this, p0);
    }

    public void F() {
        o$a.b(this);
    }

    public void G0(p4.a p0, String p1) {
        t.f(p0, "orderInfo");
        String p1 = p0.c();
        boolean p1 = t.a("inapp", p1);
        if (p1 != 0) {
            if (this.d == 0) {
                t.x("_billingManager");
            } else {
            }
            Purchase p0 = p0.b();
            t.e(p0, "getPurchase(...)");
            this.d.D(p0);
        } else {
            if (this.d == 0) {
                t.x("_billingManager");
            } else {
            }
            Purchase p0 = p0.b();
            t.e(p0, "getPurchase(...)");
            this.d.A(p0);
        }
    }

    public void K1() {
        return;
    }

    public void K2(String p0, String p1, String p2, String p3) {
        t.f(p2, "productId");
        t.f(p3, "skuType");
        this.b = 0;
        StringBuilder v1 = new StringBuilder();
        v1.append("generateOrderResultSuccess --> 后台下单成功 订单 = ");
        v1.append(p1);
        v1.append(" rechargeType = ");
        v1.append(this.e);
        String v0 = v1.toString();
        LogUtil.e("BillingLoggerImpl", v0);
        if (p1 != 0) {
            int v0 = p1.length();
            if (v0 == 0) {
            }
            if (1 != 0) {
                a.c(this, "wallet_on_purchases_error");
                b.c("wallet_on_purchases_error");
                this.q1("{success:false, error:'generator order error, orderNum is empty'}");
                LogUtil.i("BillingLoggerImpl", "generateOrderResultSuccess --> orderNum is null or empty.");
                String p0 = this.getString(R.string.pay_exception);
                this.toast(p0);
            } else {
                if (this.d == 0) {
                    t.x("_billingManager");
                }
                0.W(p3, p2, p1, this);
            }
        }
    }

    protected final void L1(boolean p0) {
        this.g = p0;
    }

    protected final void M1(com.tongdaxing.xchat_core.pay.bean.ChargeItemInfo p0) {
        this.a = p0;
    }

    protected final void O1() {
        LogUtil.i("BillingLoggerImpl", "开始调用谷歌充值");
        GoogleApiAvailability v0 = GoogleApiAvailability.getInstance();
        int v0 = v0.isGooglePlayServicesAvailable(this);
        if (v0 != 0) {
            if (v0 != 9) {
                a.c(this, "wallet_on_purchases_error");
                b.c("wallet_on_purchases_error");
                this.q1("{success:false, error:'start google play error, isGooglePlayServicesAvailable error'}");
                StringBuilder v2 = new StringBuilder();
                v2.append("startGooglePay --> servicesAvailable : ");
                v2.append(v0);
                v2.append(".");
                String v0 = v2.toString();
                LogUtil.i("BillingLoggerImpl", v0);
                this.toast(R.string.pay_exception);
            } else {
                this.toast(R.string.google_play_service_not_available);
                if (this.a == 0) {
                    LogUtil.i("BillingLoggerImpl", "startGooglePay --> launch google service, but current rechargeItem is null or empty.");
                    return;
                }
                if (this.d == 0) {
                    t.x("_billingManager");
                }
                String v1 = this.t1();
                0.S(v1, 0);
            }
        }
    }

    public void P0(p4.a p0, String p1) {
        t.f(p0, "orderInfo");
        boolean v0 = NetworkUtils.isNetworkAvailable(this);
        if (v0 != 0) {
            this.toast(p1);
        } else {
            this.o1(p0);
        }
        this.w1();
    }

    public void S2(java.util.List p0) {
        a.e(this, p0);
    }

    public void Y(java.util.List p0, boolean p1) {
        t.f(p0, "purchases");
        LogUtil.i("BillingLoggerImpl", "billingManagerDelegateOnPurchasesUpdated --> 购买成功后回调");
        String v1 = this.t1();
        boolean v0 = t.a("inapp", v1);
        if (v0 != 0) {
            this.E1(p0, p1);
        } else {
            this.F1(p0, p1);
        }
    }

    public void a0() {
        this.toast(R.string.consume_failue);
    }

    public void b2(java.util.List p0) {
        a.c(this, p0);
    }

    public void c() {
        this.toast(R.string.google_play_service_not_available);
    }

    public void d0(String p0) {
        o$a.a(this, p0);
    }

    public void f(String p0, com.android.billingclient.api.h p1, com.android.billingclient.api.Purchase p2) {
        t.f(p1, "billingResult");
        t.f(p2, "purchase");
        int p1 = p1.b();
        StringBuilder v0 = new StringBuilder();
        v0.append("billingManagerDelegateOnAcknowledgeFinished >> ResponseCode : ");
        v0.append(p1);
        v0.append(" ; token : ");
        v0.append(p0);
        v0.append(" ; Purchase : ");
        v0.append(p2);
        v0.append(".");
        String p1 = v0.toString();
        LogUtil.i("BillingLoggerImpl", p1);
        this.C1(p0, p2);
    }

    public void g0() {
        p$a.a(this);
    }

    public void i(String p0, com.android.billingclient.api.h p1, com.android.billingclient.api.Purchase p2) {
        t.f(p1, "billingResult");
        t.f(p2, "purchase");
        int p1 = p1.b();
        StringBuilder v0 = new StringBuilder();
        v0.append("billingManagerDelegateOnConsumeFinished >> ResponseCode : ");
        v0.append(p1);
        v0.append(" ; token : ");
        v0.append(p0);
        v0.append(" ; Purchase : ");
        v0.append(p2);
        v0.append(".");
        String p1 = v0.toString();
        LogUtil.i("BillingLoggerImpl", p1);
        this.C1(p0, p2);
    }

    public void i0(com.android.billingclient.api.h p0) {
        t.f(p0, "billingResult");
        int v0 = p0.b();
        String p0 = p0.a();
        StringBuilder v1 = new StringBuilder();
        v1.append("billingManagerDelegateClientSetupFinishedState --> responseCode : ");
        v1.append(v0);
        v1.append(" ; error msg : ");
        v1.append(p0);
        String p0 = v1.toString();
        LogUtil.i("BillingLoggerImpl", p0);
    }

    public void n(String p0, p4.b p1) {
        t.f(p1, "details");
        if (p0 != 0) {
            int v0 = p0.length();
            if (v0 == 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                LogUtil.i("BillingLoggerImpl", "paySuccess --> orderId is null or empty.");
                return;
            }
            LogUtil.i("BillingLoggerImpl", "paySuccess --> orderId is valid, save order number.");
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            long v0 = ((PayPresenter) v0).getCurrentUserId();
            String p1 = p1.a();
            DemoCache.saveOrderNumber(v0, "BillingLoggerImpl", p1, "paySuccess --> orderId is null or empty.");
        }
    }

    public void n0(int p0, String p1) {
        a.c(this, "wallet_on_purchases_error");
        b.c("wallet_on_purchases_error");
        StringBuilder v0 = new StringBuilder();
        v0.append("payError --> errorCode : ");
        v0.append(p0);
        v0.append(" ; errorMsg : ");
        v0.append(p1);
        v0.append(".");
        String p0 = v0.toString();
        LogUtil.i("BillingLoggerImpl", p0);
        this.toast(R.string.pay_exception);
    }

    public void o0(java.util.List p0) {
        a.a(this, p0);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        Intent p0 = this.getIntent();
        int v0 = p0.getIntExtra("RECHARGE_TYPE", 0);
        this.e = v0;
        boolean p0 = p0.getBooleanExtra("RECHARGE_REFRESH", 0);
        this.h = p0;
        WeakReference v1 = new WeakReference(this);
        Lifecycle v2 = this.getLifecycle();
        t.e(v2, "<get-lifecycle>(...)");
        new BillingManager().<init>(v1, v2, 0, this, 4, 0);
        this.d = new BillingManager();
    }

    public void q1(String p0) {
        t.f(p0, "result");
    }

    public void s(com.tongdaxing.xchat_core.pay.bean.WalletInfo p0, boolean p1) {
        c.f(this, p0, p1);
    }

    protected final boolean s1() {
        return this.h;
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    protected String t1() {
        return "inapp";
    }

    public void t2(com.tongdaxing.xchat_core.bean.bills.ExpendListInfo p0) {
        a.b(this, p0);
    }

    protected final boolean u1() {
        return this.g;
    }

    public void z1(String p0) {
        this.b = 0;
        this.toast(p0);
    }

    // === Inner / Anonymous Class: BaseMvpBillingActivity$a ===
    // Source file: SourceFile
    public final class BaseMvpBillingActivity$a {
        private BaseMvpBillingActivity$a() {
            super();
        }

        public BaseMvpBillingActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }

    // === Inner / Anonymous Class: BaseMvpBillingActivity$b ===
    // Source file: SourceFile
    public final class BaseMvpBillingActivity$b extends kotlin.coroutines.a implements kotlinx.coroutines.d0 {
        public BaseMvpBillingActivity$b(kotlinx.coroutines.d0$a p0) {
            super(p0);
        }

        public void handleException(kotlin.coroutines.CoroutineContext p0, Throwable p1) {
            String v0 = p1.getMessage();
            StringBuilder v1 = new StringBuilder();
            v1.append("coroutineContext ");
            v1.append(p0);
            v1.append(", error msg : ");
            v1.append(v0);
            String p0 = v1.toString();
            LogUtil.d("BillingLoggerImpl", p0);
            p1.printStackTrace();
        }

    }
}
