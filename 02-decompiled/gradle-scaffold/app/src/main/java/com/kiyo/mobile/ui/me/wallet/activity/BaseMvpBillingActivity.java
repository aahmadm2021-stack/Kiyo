package com.kiyo.mobile.ui.me.wallet.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.SkuDetails;
import com.android.billingclient.api.h;
import com.google.android.gms.common.GoogleApiAvailability;
import com.hule.core.billing.manager.BillingManager;
import com.hule.core.billing.manager.n;
import com.hule.core.billing.manager.p;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.me.wallet.presenter.PayPresenter;
import com.netease.nim.uikit.R;
import com.netease.nimlib.amazonaws.services.s3.model.InstructionFileId;
import com.qiniu.android.collect.ReportItem;
import com.tongdaxing.erban.libcommon.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.pay.bean.ChargeItemInfo;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import kotlin.coroutines.i;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlinx.coroutines.j0;
import vf.g;
import yb.b;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: getCurrentUserId, wallet, wallet_on_purchases_error, wallet_on_purchases
 */

public abstract class BaseMvpBillingActivity<V extends yb.b, P extends PayPresenter<V>> extends BaseMvpActivity<V, P> implements yb.a, n, p {
    public static final a l = new a(null);
    private ChargeItemInfo a;
    private boolean b;
    private BillingManager f;
    private int g;
    private boolean h;
    private boolean i;
    private boolean j;
    private final Stack c = new Stack();
    private final HashSet d = new HashSet();
    private final HashMap e = new HashMap();
    private final j0 k = new b(j0.q0);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends kotlin.coroutines.a implements j0 {
        public b(j0.a aVar) {
            super(aVar);
        }

        public void handleException(i iVar, Throwable th) {
            LogUtil.d("BillingLoggerImpl", "coroutineContext " + iVar + ", error msg : " + th.getMessage());
            th.printStackTrace();
        }
    }

    public final void C1() {
        if (this.c.isEmpty()) {
            runOnUiThread(new Runnable() { // from class: com.kiyo.mobile.ui.me.wallet.activity.a
                public final void run() {
                    BaseMvpBillingActivity.H1(this.a);
                }
            });
            return;
        }
        Object objPop = this.c.pop();
        r.g(objPop, "pop(...)");
        Y1((w5.a) objPop);
    }

    public static final void H1(BaseMvpBillingActivity baseMvpBillingActivity) {
        baseMvpBillingActivity.getDialogManager().f();
    }

    private final void J1(String str, Purchase purchase) {
        BillingManager billingManager = this.f;
        if (billingManager == null) {
            r.z("_billingManager");
            billingManager = null;
        }
        String str2 = (String) (billingManager.B() ? purchase.c().get(0) : purchase.g().get(0));
        purchase.a();
        DemoCache.removeOrderNum(getMvpPresenter().getCurrentUserId(), (String) purchase.g().get(0));
        if (this.d.contains(str2)) {
            this.d.remove(str2);
        } else {
            toast(getString(R.string.pay_success));
        }
        C1();
        if (str == null || str.length() == 0) {
            j6.a.c(this, "wallet_on_purchases_error");
            FirebaseStatisticManager.onFirebaseEvent("wallet_on_purchases_error");
            r1("{success:false, error:'purchases error, onAcknowledge token is empty'}");
            LogUtil.i("BillingLoggerImpl", "onConsumeOrAcknowledgeFinished --> pay error.");
            toast(getString(R.string.pay_exception));
            return;
        }
        toast(getString(R.string.pay_success));
        j6.a.c(this, "wallet_on_purchases");
        FirebaseStatisticManager.onFirebaseEvent("wallet_on_purchases");
        if (this.j) {
            FirebaseStatisticManager.onFirebaseEvent("insufficient_balance_to_recharge_success");
        }
        BranchTrackManager.completePurchase((SkuDetails) null, this.a);
        LogUtil.i("BillingLoggerImpl", "onConsumeOrAcknowledgeFinished --> SUCCESS.");
        r1("{success:true,error:null}");
        c2();
    }

    private final void O1(List list, boolean z) {
        LogUtil.i("BillingLoggerImpl", "onPurchasesInAppUpdated --> checkOrderCache : " + z + " ; purchases : " + list.size());
        if (z) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                n1((Purchase) it.next());
            }
            h2();
            return;
        }
        ChargeItemInfo chargeItemInfo = this.a;
        String chargeProdId = chargeItemInfo != null ? chargeItemInfo.getChargeProdId() : null;
        if (chargeProdId != null && chargeProdId.length() != 0) {
            s1(chargeProdId);
            return;
        }
        j6.a.c(this, "wallet_on_purchases_error");
        FirebaseStatisticManager.onFirebaseEvent("wallet_on_purchases_error");
        r1("{success:false, error:'purchases error, product info error!'}");
        LogUtil.i("BillingLoggerImpl", "onPurchasesInAppUpdated --> pay error.");
        toast(R.string.pay_exception);
    }

    private final void Q1(List list, boolean z) {
        if (z) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                n1((Purchase) it.next());
            }
            h2();
            return;
        }
        ChargeItemInfo chargeItemInfo = this.a;
        String chargeProdId = chargeItemInfo != null ? chargeItemInfo.getChargeProdId() : null;
        if (chargeProdId != null && chargeProdId.length() != 0) {
            s1(chargeProdId);
            return;
        }
        j6.a.c(this, "wallet_on_purchases_error");
        FirebaseStatisticManager.onFirebaseEvent("wallet_on_purchases_error");
        r1("{success:false, error:'purchases error, product info error!'}");
        LogUtil.i("BillingLoggerImpl", "onPurchasesSubsUpdated --> pay error.");
        toast(R.string.pay_exception);
    }

    private final void Y1(w5.a aVar) {
        BillingManager billingManager = this.f;
        if (billingManager == null) {
            r.z("_billingManager");
            billingManager = null;
        }
        String str = billingManager.B() ? (String) aVar.b().g().get(0) : (String) aVar.b().c().get(0);
        CharSequence charSequence = (CharSequence) this.e.get(str);
        if (charSequence != null && charSequence.length() != 0) {
            l2((String) this.e.get(str), aVar);
            return;
        }
        LogUtil.i("BillingLoggerImpl", "checkNoConsumeGoogleOrder --> " + aVar.b().a());
        PayPresenter mvpPresenter = getMvpPresenter();
        String strA = aVar.b().a();
        long currentUserId = getMvpPresenter().getCurrentUserId();
        r.e(str);
        mvpPresenter.b(aVar, strA, currentUserId, str, this.g, y1());
    }

    private final void b2(w5.a aVar) {
        CoroutineScopeExtKt.d(this, new BaseMvpBillingActivity$processOrderPurchaseState$1(this, aVar, null));
    }

    private final void h2() {
        if (this.c.isEmpty()) {
            getDialogManager().f();
            return;
        }
        Object objPop = this.c.pop();
        r.g(objPop, "pop(...)");
        Y1((w5.a) objPop);
    }

    private final void l2(String str, w5.a aVar) {
        String str2 = (str == null || str.length() == 0) ? "" : str;
        int iD = aVar.b().d();
        g dialogManager = getDialogManager();
        if (dialogManager.j()) {
            dialogManager = null;
        }
        if (dialogManager != null) {
            dialogManager.F(getString(R.string.order_check), false);
        }
        LogUtil.i("BillingLoggerImpl", "订单校验 rechargeType = " + this.g + " orderNum = " + str + " googleOrderId = " + aVar.b().a() + " purchaseState : " + iD + InstructionFileId.DOT);
        if (iD != 0) {
            if (iD == 1) {
                LogUtil.i("BillingLoggerImpl", "verifyOrder --> PURCHASED.");
                getMvpPresenter().c(str2, aVar, this.g);
                return;
            } else if (iD != 2) {
                return;
            }
        }
        LogUtil.i("BillingLoggerImpl", "verifyOrder --> " + (iD == 0 ? "UNSPECIFIED_STATE" : "PENDING") + InstructionFileId.DOT);
        b2(aVar);
    }

    public final void m1(w5.a aVar) {
        LogUtil.i("BillingLoggerImpl", "addCheckErrorOrder --> orderId : " + aVar.b().a() + " ; checkCount : " + aVar.a() + InstructionFileId.DOT);
        aVar.d(aVar.a() + (-1));
        if (aVar.a() <= 0) {
            LogUtil.i("BillingLoggerImpl", "addCheckErrorOrder --> order check error, orderID : " + aVar.b().a() + InstructionFileId.DOT);
            return;
        }
        LogUtil.i("BillingLoggerImpl", "addCheckErrorOrder --> changed orderId : " + aVar.b().a() + " ; checkCount : " + aVar.a() + InstructionFileId.DOT);
        this.c.add(aVar);
    }

    private final void n1(Purchase purchase) {
        LogUtil.i("BillingLoggerImpl", "add order cache.");
        Iterator it = this.c.iterator();
        r.g(it, "iterator(...)");
        while (it.hasNext()) {
            if (r.c(((w5.a) it.next()).b().a(), purchase.a())) {
                LogUtil.i("BillingLoggerImpl", "addOrderCache --> isAdd state is true.");
                return;
            }
        }
        w5.a aVar = new w5.a(purchase);
        String strY1 = y1();
        BillingManager billingManager = this.f;
        if (billingManager == null) {
            r.z("_billingManager");
            billingManager = null;
        }
        String str = billingManager.B() ? (String) aVar.b().g().get(0) : (String) aVar.b().c().get(0);
        if (r.c("subs", strY1)) {
            String cacheOrderNum = DemoCache.getCacheOrderNum(getMvpPresenter().getCurrentUserId(), (String) aVar.b().g().get(0));
            r.g(cacheOrderNum, "getCacheOrderNum(...)");
            if (cacheOrderNum.length() == 0) {
                return;
            }
        }
        aVar.e(strY1);
        this.c.add(aVar);
        this.d.add(str);
    }

    private final void s1(String str) {
        if (this.b) {
            LogUtil.i("BillingLoggerImpl", "generateOrder --> _isRecharging : true.");
            return;
        }
        try {
            this.b = true;
            g dialogManager = getDialogManager();
            if (dialogManager.j()) {
                dialogManager = null;
            }
            if (dialogManager != null) {
                dialogManager.F(getString(R.string.waiting_text), false);
            }
            getMvpPresenter().d(str, this.g, y1());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void B(List list, boolean z) {
        r.h(list, "purchases");
        LogUtil.i("BillingLoggerImpl", "billingManagerDelegateOnPurchasesUpdated --> 购买成功后回调");
        if (r.c("inapp", y1())) {
            O1(list, z);
        } else {
            Q1(list, z);
        }
    }

    protected final boolean B1() {
        return this.h;
    }

    @Override // yb.b
    public void D2(w5.a aVar, String str) {
        r.h(aVar, "orderInfo");
        Purchase purchaseB = aVar.b();
        BillingManager billingManager = this.f;
        BillingManager billingManager2 = null;
        if (billingManager == null) {
            r.z("_billingManager");
            billingManager = null;
        }
        String str2 = (String) (billingManager.B() ? purchaseB.c().get(0) : purchaseB.g().get(0));
        String strA = purchaseB.a();
        if (strA != null && strA.length() > 0) {
            DemoCache.removeOrderNum(getMvpPresenter().getCurrentUserId(), str2);
            this.e.remove(str2);
        }
        if (r.c("inapp", aVar.c())) {
            BillingManager billingManager3 = this.f;
            if (billingManager3 == null) {
                r.z("_billingManager");
            } else {
                billingManager2 = billingManager3;
            }
            Purchase purchaseB2 = aVar.b();
            r.g(purchaseB2, "getPurchase(...)");
            billingManager2.t(purchaseB2);
            return;
        }
        BillingManager billingManager4 = this.f;
        if (billingManager4 == null) {
            r.z("_billingManager");
        } else {
            billingManager2 = billingManager4;
        }
        Purchase purchaseB3 = aVar.b();
        r.g(purchaseB3, "getPurchase(...)");
        billingManager2.s(purchaseB3);
    }

    @Override // yb.b
    public void F4(w5.a aVar, String str, String str2, String str3, String str4) {
        r.h(aVar, "orderInfo");
        l2(str2, aVar);
    }

    @Override // yb.b
    public void I0(w5.a aVar) {
        if (aVar == null) {
            return;
        }
        BillingManager billingManager = null;
        if (r.c("inapp", aVar.c())) {
            BillingManager billingManager2 = this.f;
            if (billingManager2 == null) {
                r.z("_billingManager");
            } else {
                billingManager = billingManager2;
            }
            Purchase purchaseB = aVar.b();
            r.g(purchaseB, "getPurchase(...)");
            billingManager.t(purchaseB);
            return;
        }
        BillingManager billingManager3 = this.f;
        if (billingManager3 == null) {
            r.z("_billingManager");
        } else {
            billingManager = billingManager3;
        }
        Purchase purchaseB2 = aVar.b();
        r.g(purchaseB2, "getPurchase(...)");
        billingManager.s(purchaseB2);
    }

    public void K() {
        p.a.a(this);
    }

    public void M(h hVar) {
        r.h(hVar, "billingResult");
        LogUtil.i("BillingLoggerImpl", "billingManagerDelegateClientSetupFinishedState --> responseCode : " + hVar.c() + " ; error msg : " + hVar.a());
    }

    public void P() {
        toast(R.string.google_play_service_not_available);
    }

    public void R(String str, w5.b bVar) {
        r.h(bVar, "details");
        if (str == null || str.length() == 0) {
            LogUtil.i("BillingLoggerImpl", "paySuccess --> orderId is null or empty.");
            return;
        }
        LogUtil.i("BillingLoggerImpl", "paySuccess --> orderId is valid, save order number.");
        DemoCache.saveOrderNumber(getMvpPresenter().getCurrentUserId(), bVar.a(), str);
        this.e.put(bVar.a(), str);
    }

    @Override // yb.b
    public void R1(String str, String str2, String str3, String str4) {
        r.h(str3, "productId");
        r.h(str4, "skuType");
        this.b = false;
        LogUtil.e("BillingLoggerImpl", "generateOrderResultSuccess --> 后台下单成功 订单 = " + str2 + " rechargeType = " + this.g);
        if (str2 == null || str2.length() == 0) {
            j6.a.c(this, "wallet_on_purchases_error");
            FirebaseStatisticManager.onFirebaseEvent("wallet_on_purchases_error");
            r1("{success:false, error:'generator order error, orderNum is empty'}");
            LogUtil.i("BillingLoggerImpl", "generateOrderResultSuccess --> orderNum is null or empty.");
            toast(getString(R.string.pay_exception));
            return;
        }
        BillingManager billingManager = this.f;
        if (billingManager == null) {
            r.z("_billingManager");
            billingManager = null;
        }
        billingManager.H(str4, str3, str2, this);
    }

    public void a0() {
        n.a.b(this);
    }

    @Override // yb.b
    public void c1(String str) {
        this.b = false;
        toast(str);
    }

    public void c2() {
    }

    protected final void d2(boolean z) {
        this.h = z;
    }

    public void e(String str, h hVar, Purchase purchase) {
        r.h(hVar, "billingResult");
        r.h(purchase, "purchase");
        LogUtil.i("BillingLoggerImpl", "billingManagerDelegateOnAcknowledgeFinished >> ResponseCode : " + hVar.c() + " ; token : " + str + " ; Purchase : " + purchase + InstructionFileId.DOT);
        J1(str, purchase);
    }

    protected final void e2(ChargeItemInfo chargeItemInfo) {
        this.a = chargeItemInfo;
    }

    public void g(String str, h hVar, Purchase purchase) {
        r.h(hVar, "billingResult");
        r.h(purchase, "purchase");
        LogUtil.i("BillingLoggerImpl", "billingManagerDelegateOnConsumeFinished >> ResponseCode : " + hVar.c() + " ; token : " + str + " ; Purchase : " + purchase + InstructionFileId.DOT);
        if (hVar.c() == 0) {
            J1(str, purchase);
        } else {
            C1();
        }
    }

    protected final void k2() {
        LogUtil.i("BillingLoggerImpl", "开始调用谷歌充值");
        int iIsGooglePlayServicesAvailable = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(this);
        if (iIsGooglePlayServicesAvailable == 0) {
            if (this.a == null) {
                LogUtil.i("BillingLoggerImpl", "startGooglePay --> launch google service, but current rechargeItem is null or empty.");
                return;
            }
            BillingManager billingManager = this.f;
            if (billingManager == null) {
                r.z("_billingManager");
                billingManager = null;
            }
            billingManager.E(y1(), false);
            return;
        }
        if (iIsGooglePlayServicesAvailable == 9) {
            toast(R.string.google_play_service_not_available);
            return;
        }
        j6.a.c(this, "wallet_on_purchases_error");
        FirebaseStatisticManager.onFirebaseEvent("wallet_on_purchases_error");
        r1("{success:false, error:'start google play error, isGooglePlayServicesAvailable error'}");
        LogUtil.i("BillingLoggerImpl", "startGooglePay --> servicesAvailable : " + iIsGooglePlayServicesAvailable + InstructionFileId.DOT);
        toast(R.string.pay_exception);
    }

    public void l0() {
        toast(R.string.consume_failue);
    }

    @Override // yb.b
    public void o(w5.a aVar, String str) {
        r.h(aVar, "orderInfo");
        if (NetworkUtils.isNetworkAvailable(this)) {
            toast(str);
        } else {
            m1(aVar);
        }
        C1();
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.g = intent.getIntExtra("RECHARGE_TYPE", 0);
        this.i = intent.getBooleanExtra("RECHARGE_REFRESH", false);
        boolean booleanExtra = intent.getBooleanExtra("RECHARGE_INSUFFICIENT_BALANCE", false);
        this.j = booleanExtra;
        if (booleanExtra) {
            FirebaseStatisticManager.onFirebaseEvent("insufficient_balance_to_recharge");
        }
        WeakReference weakReference = new WeakReference(this);
        Lifecycle lifecycle = getLifecycle();
        r.g(lifecycle, "<get-lifecycle>(...)");
        this.f = new BillingManager(weakReference, lifecycle, 0, this, 4, (k) null);
    }

    public void q0(String str) {
        n.a.a(this, str);
    }

    public void r1(String str) {
        r.h(str, ReportItem.QualityKeyResult);
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    public void v0(int i, String str) {
        j6.a.c(this, "wallet_on_purchases_error");
        FirebaseStatisticManager.onFirebaseEvent("wallet_on_purchases_error");
        LogUtil.i("BillingLoggerImpl", "payError --> errorCode : " + i + " ; errorMsg : " + str + InstructionFileId.DOT);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{success:false, error:'");
        sb2.append(str);
        sb2.append("'}");
        r1(sb2.toString());
        toast(R.string.pay_exception);
    }

    protected final boolean w1() {
        return this.i;
    }

    protected String y1() {
        return "inapp";
    }
}