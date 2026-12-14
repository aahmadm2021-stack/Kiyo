package com.kiyo.mobile.ui.wallet.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.c0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.ui.me.bills.activity.BillsActivity;
import com.kiyo.mobile.ui.me.wallet.activity.BaseMvpBillingActivity;
import com.kiyo.mobile.ui.me.wallet.adapter.ChargeListAdapter;
import com.kiyo.mobile.ui.me.wallet.dialog.MonthFirstChargeDetailDialog;
import com.kiyo.mobile.ui.me.wallet.dialog.MonthFirstChargeSuccessDialog;
import com.kiyo.mobile.ui.me.wallet.dialog.NewbieFirstChargeDetailDialog;
import com.kiyo.mobile.ui.me.wallet.dialog.NewbieFirstChargeSuccessDialog;
import com.kiyo.mobile.ui.me.wallet.presenter.ChargePresenter;
import com.kiyo.mobile.ui.me.wallet.presenter.PayPresenter;
import com.kiyo.mobile.ui.wallet.activity.WalletActivity;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.ui.widget.AdBannerViewPager;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.erban.databinding.ActivityWalletNormalBinding;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.pay.IPayCoreClient;
import com.tongdaxing.xchat_core.pay.bean.ChargeItemInfo;
import com.tongdaxing.xchat_core.pay.bean.FirstChargeInfo;
import com.tongdaxing.xchat_core.pay.bean.WalletInfo;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.x;
import kotlin.q;

@lf.b(ChargePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: getCurrentUserId, wallet, WalletActivity, WalletInfo, walletActivity, walletInfo
 */
public final class WalletActivity extends BaseMvpBillingActivity<yb.a, ChargePresenter> implements yb.a, BaseQuickAdapter.OnItemClickListener {
    public static final a w = new a(null);
    private final boolean m;
    private ActivityWalletNormalBinding n;
    private int t;
    private int u;
    private final f o = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: hc.a
        public final Object invoke() {
            return WalletActivity.t2();
        }
    });
    private boolean p = true;
    private boolean q = true;
    private boolean r = true;
    private boolean s = true;
    private final Handler v = new b(Looper.getMainLooper());

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public static /* synthetic */ void b(a aVar, Context context, boolean z, boolean z2, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                z2 = false;
            }
            aVar.a(context, z, z2);
        }

        public final void a(Context context, boolean z, boolean z2) {
            r.h(context, "context");
            Intent intent = new Intent(context, WalletActivity.class);
            intent.putExtra("RECHARGE_TYPE", 0);
            intent.putExtra("RECHARGE_REFRESH", z);
            intent.putExtra("RECHARGE_INSUFFICIENT_BALANCE", z2);
            context.startActivity(intent);
        }

        public final void c(Context context) {
            r.h(context, "context");
            Intent intent = new Intent(context, WalletActivity.class);
            intent.putExtra("RECHARGE_TYPE", 0);
            intent.setFlags(536870912);
            intent.putExtra("REQ_TYPE", "web");
            context.startActivity(intent);
        }

        private a() {
        }
    }

    public static final class b extends Handler {
        b(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            r.h(message, "msg");
            super.handleMessage(message);
            if (message.what == 1 && WalletActivity.this.q) {
                WalletActivity.this.getMvpPresenter().m();
            }
        }
    }

    public static final void A2(WalletActivity walletActivity, View view) {
        CommonWebViewActivity.C.b(walletActivity, BaseUrl.getThirdRechargeUrl());
    }

    public static final void B2(WalletActivity walletActivity, View view) {
        BillsActivity.a.b(BillsActivity.c, walletActivity, 0, 2, null);
    }

    public static final void L2(Context context, boolean z, boolean z2) {
        w.a(context, z, z2);
    }

    public static final void M2(Context context) {
        w.c(context);
    }

    public static final ChargeListAdapter t2() {
        return new ChargeListAdapter(0, 1, null);
    }

    private final ChargeListAdapter w2() {
        return (ChargeListAdapter) this.o.getValue();
    }

    @Override // yb.b
    public void G2(WalletInfo walletInfo, boolean z) {
        d2(z);
        x xVar = x.a;
        Locale locale = Locale.US;
        String string = getString(R.string.gold_number_format);
        r.g(string, "getString(...)");
        String str = String.format(locale, string, Arrays.copyOf(new Object[]{Double.valueOf(walletInfo != null ? walletInfo.getGoldNum() : 0.0d)}, 1));
        r.g(str, "format(...)");
        J2(str);
        int i = this.t;
        if (i == 1) {
            FirebaseStatisticManager.onFirebaseEvent("click_rechange_new_fulfil");
        } else if (i == 2) {
            FirebaseStatisticManager.onFirebaseEvent("click_rechange_month_fulfil");
        }
        CoreManager.notifyClients(IPayCoreClient.class, "onFinishGooglePay", new Object[0]);
        if (z) {
            if (walletInfo != null) {
                boolean z2 = walletInfo.isFirstCharge;
                if (z2 || walletInfo.isFirstChargeMonthly) {
                    if (z2 || !this.r) {
                        return;
                    }
                    showDialogFragment(NewbieFirstChargeSuccessDialog.f.a());
                    this.r = false;
                    return;
                }
                if (this.s) {
                    showDialogFragment(MonthFirstChargeSuccessDialog.e.a());
                    this.r = false;
                    this.s = false;
                    return;
                }
                return;
            }
            return;
        }
        if (walletInfo != null) {
            if (walletInfo.isFirstCharge) {
                this.r = true;
                this.s = true;
                this.q = false;
                if (this.p) {
                    getMvpPresenter().n();
                    return;
                }
                return;
            }
            if (walletInfo.isFirstChargeMonthly) {
                this.r = false;
                this.s = true;
            } else {
                this.p = false;
                this.r = false;
                this.q = false;
                this.s = false;
            }
        }
    }

    public final void J2(String str) {
        r.h(str, "count");
        ActivityWalletNormalBinding activityWalletNormalBinding = null;
        if (this.u == 0) {
            int iE = com.juxiao.androidx.widget.f.e(this);
            ActivityWalletNormalBinding activityWalletNormalBinding2 = this.n;
            if (activityWalletNormalBinding2 == null) {
                r.z("_binding");
                activityWalletNormalBinding2 = null;
            }
            int width = iE - activityWalletNormalBinding2.tvDiamondTitle.getWidth();
            ActivityWalletNormalBinding activityWalletNormalBinding3 = this.n;
            if (activityWalletNormalBinding3 == null) {
                r.z("_binding");
                activityWalletNormalBinding3 = null;
            }
            this.u = (width - activityWalletNormalBinding3.tvBill.getWidth()) - c0.a(37.0f);
            ActivityWalletNormalBinding activityWalletNormalBinding4 = this.n;
            if (activityWalletNormalBinding4 == null) {
                r.z("_binding");
                activityWalletNormalBinding4 = null;
            }
            ViewGroup.LayoutParams layoutParams = activityWalletNormalBinding4.tvDiamondCount.getLayoutParams();
            layoutParams.width = this.u;
            ActivityWalletNormalBinding activityWalletNormalBinding5 = this.n;
            if (activityWalletNormalBinding5 == null) {
                r.z("_binding");
                activityWalletNormalBinding5 = null;
            }
            activityWalletNormalBinding5.tvDiamondCount.setLayoutParams(layoutParams);
        }
        ActivityWalletNormalBinding activityWalletNormalBinding6 = this.n;
        if (activityWalletNormalBinding6 == null) {
            r.z("_binding");
            activityWalletNormalBinding6 = null;
        }
        activityWalletNormalBinding6.tvDiamondCount.setText(str);
        int iA = c0.a(52.0f);
        ActivityWalletNormalBinding activityWalletNormalBinding7 = this.n;
        if (activityWalletNormalBinding7 == null) {
            r.z("_binding");
            activityWalletNormalBinding7 = null;
        }
        int iMeasureText = (int) activityWalletNormalBinding7.tvDiamondCount.getPaint().measureText(str);
        int i = this.u - iA;
        if (iMeasureText > i) {
            iMeasureText = i;
        }
        ActivityWalletNormalBinding activityWalletNormalBinding8 = this.n;
        if (activityWalletNormalBinding8 == null) {
            r.z("_binding");
            activityWalletNormalBinding8 = null;
        }
        ConstraintLayout.b layoutParams2 = activityWalletNormalBinding8.icCoin.getLayoutParams();
        r.f(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = layoutParams2;
        bVar.setMarginEnd(i - iMeasureText);
        ActivityWalletNormalBinding activityWalletNormalBinding9 = this.n;
        if (activityWalletNormalBinding9 == null) {
            r.z("_binding");
            activityWalletNormalBinding9 = null;
        }
        activityWalletNormalBinding9.icCoin.setLayoutParams(bVar);
        ActivityWalletNormalBinding activityWalletNormalBinding10 = this.n;
        if (activityWalletNormalBinding10 == null) {
            r.z("_binding");
        } else {
            activityWalletNormalBinding = activityWalletNormalBinding10;
        }
        com.tongdaxing.erban.libcommon.ext.b.l(activityWalletNormalBinding.icCoin);
    }

    @Override // yb.a
    public void L1(List list) {
        ActivityWalletNormalBinding activityWalletNormalBinding = null;
        if (list != null) {
            if ((!list.isEmpty() ? list : null) != null) {
                ActivityWalletNormalBinding activityWalletNormalBinding2 = this.n;
                if (activityWalletNormalBinding2 == null) {
                    r.z("_binding");
                    activityWalletNormalBinding2 = null;
                }
                com.tongdaxing.erban.libcommon.ext.b.l(activityWalletNormalBinding2.gBanner);
                ActivityWalletNormalBinding activityWalletNormalBinding3 = this.n;
                if (activityWalletNormalBinding3 == null) {
                    r.z("_binding");
                } else {
                    activityWalletNormalBinding = activityWalletNormalBinding3;
                }
                AdBannerViewPager adBannerViewPager = activityWalletNormalBinding.bannerView;
                adBannerViewPager.R(com.juxiao.androidx.widget.f.a(adBannerViewPager.getContext(), 343.0f), com.juxiao.androidx.widget.f.a(adBannerViewPager.getContext(), 110.0f));
                Lifecycle lifecycle = getLifecycle();
                r.g(lifecycle, "<get-lifecycle>(...)");
                AdBannerViewPager.T(adBannerViewPager, lifecycle, list, false, 4, null);
                return;
            }
        }
        ActivityWalletNormalBinding activityWalletNormalBinding4 = this.n;
        if (activityWalletNormalBinding4 == null) {
            r.z("_binding");
        } else {
            activityWalletNormalBinding = activityWalletNormalBinding4;
        }
        com.tongdaxing.erban.libcommon.ext.b.h(activityWalletNormalBinding.gBanner);
        q qVar = q.a;
    }

    @Override // yb.a
    public void Q4(FirstChargeInfo firstChargeInfo) {
        if (firstChargeInfo == null || !this.p) {
            return;
        }
        showDialogFragment(NewbieFirstChargeDetailDialog.l.a(firstChargeInfo));
        DemoCache.saveShowNewbieFirstChargeDetail(String.valueOf(getMvpPresenter().getCurrentUserId()));
        this.p = false;
        FirebaseStatisticManager.onFirebaseEvent("trig_rechange_new");
    }

    @Override // com.kiyo.mobile.ui.me.wallet.activity.BaseMvpBillingActivity
    public void c2() {
        getMvpPresenter().g(true);
    }

    @Override // com.kiyo.mobile.ui.me.wallet.activity.BaseMvpBillingActivity
    protected void onCreate(Bundle bundle) throws UnsupportedOperationException {
        super.onCreate(bundle);
        ActivityWalletNormalBinding activityWalletNormalBindingInflate = ActivityWalletNormalBinding.inflate(getLayoutInflater());
        this.n = activityWalletNormalBindingInflate;
        setContentView(activityWalletNormalBindingInflate.getRoot());
        CoreManager.addClient(this);
        ActivityWalletNormalBinding activityWalletNormalBinding = this.n;
        ActivityWalletNormalBinding activityWalletNormalBinding2 = null;
        if (activityWalletNormalBinding == null) {
            r.z("_binding");
            activityWalletNormalBinding = null;
        }
        RecyclerView recyclerView = activityWalletNormalBinding.rvList;
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerView.addItemDecoration(new SpacingDecoration(recyclerView.getResources().getDimensionPixelOffset(R.dimen.dp_16), recyclerView.getResources().getDimensionPixelOffset(R.dimen.dp_9), false));
        recyclerView.setAdapter(w2());
        recyclerView.setHasFixedSize(true);
        w2().setOnItemClickListener(this);
        PayPresenter.h(getMvpPresenter(), false, 1, null);
        if (this.m) {
            getMvpPresenter().o(5);
        } else {
            getMvpPresenter().o(1);
        }
        getMvpPresenter().l(false);
        this.p = !DemoCache.hasShowNewbieFirstChargeDetail(String.valueOf(getMvpPresenter().getCurrentUserId()));
        this.q = !DemoCache.hasShowMonthFirstChargeDetail(String.valueOf(getMvpPresenter().getCurrentUserId()));
        ActivityWalletNormalBinding activityWalletNormalBinding3 = this.n;
        if (activityWalletNormalBinding3 == null) {
            r.z("_binding");
            activityWalletNormalBinding3 = null;
        }
        back(activityWalletNormalBinding3.toolbar);
        if (!this.m) {
            ActivityWalletNormalBinding activityWalletNormalBinding4 = this.n;
            if (activityWalletNormalBinding4 == null) {
                r.z("_binding");
                activityWalletNormalBinding4 = null;
            }
            com.tongdaxing.erban.libcommon.ext.b.h(activityWalletNormalBinding4.tvH5Pay);
            ActivityWalletNormalBinding activityWalletNormalBinding5 = this.n;
            if (activityWalletNormalBinding5 == null) {
                r.z("_binding");
                activityWalletNormalBinding5 = null;
            }
            com.tongdaxing.erban.libcommon.ext.b.h(activityWalletNormalBinding5.tvRechargeTip);
            ActivityWalletNormalBinding activityWalletNormalBinding6 = this.n;
            if (activityWalletNormalBinding6 == null) {
                r.z("_binding");
                activityWalletNormalBinding6 = null;
            }
            com.tongdaxing.erban.libcommon.ext.b.h(activityWalletNormalBinding6.tvFeedback);
        }
        ActivityWalletNormalBinding activityWalletNormalBinding7 = this.n;
        if (activityWalletNormalBinding7 == null) {
            r.z("_binding");
            activityWalletNormalBinding7 = null;
        }
        activityWalletNormalBinding7.tvFeedback.setOnClickListener(new View.OnClickListener() { // from class: hc.b
            public final void onClick(View view) {
                WalletActivity.A2(this.a, view);
            }
        });
        ActivityWalletNormalBinding activityWalletNormalBinding8 = this.n;
        if (activityWalletNormalBinding8 == null) {
            r.z("_binding");
        } else {
            activityWalletNormalBinding2 = activityWalletNormalBinding8;
        }
        activityWalletNormalBinding2.tvBill.setOnClickListener(new View.OnClickListener() { // from class: hc.c
            public final void onClick(View view) {
                WalletActivity.B2(this.a, view);
            }
        });
    }

    protected void onDestroy() {
        if (w1()) {
            CoreManager.notifyClients(IRoomCoreClient.class, "feeRoomRecharged", new Object[]{Boolean.valueOf(B1())});
        }
        this.v.removeCallbacksAndMessages((Object) null);
        CoreManager.removeClient(this);
        super.onDestroy();
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ChargeItemInfo chargeItemInfo;
        List data = w2().getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (chargeItemInfo = (ChargeItemInfo) data.get(i)) == null) {
            return;
        }
        e2(chargeItemInfo);
        if (this.m) {
            CommonWebViewActivity.C.b(this, BaseUrl.getThirdRechargeUrl());
        } else {
            this.t = 0;
            k2();
        }
    }

    protected void onPause() {
        super.onPause();
        this.v.removeMessages(1);
    }

    protected void onResume() {
        super.onResume();
        this.v.removeMessages(1);
        if (this.q) {
            this.v.sendEmptyMessageDelayed(1, 30000L);
        }
    }

    @CoreEvent(coreClientClass = IPayCoreClient.class)
    public final void onStartGooglePay(String str, int i) {
        r.h(str, "productId");
        this.t = i;
        ChargeItemInfo chargeItemInfo = new ChargeItemInfo();
        chargeItemInfo.setChargeProdId(str);
        e2(chargeItemInfo);
        k2();
    }

    @Override // yb.a
    public void p0(List list) {
        w2().setNewData(list);
    }

    @Override // com.kiyo.mobile.ui.me.wallet.activity.BaseMvpBillingActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    @Override // yb.a
    public void v1(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            boolean z = false;
            while (it.hasNext()) {
                if (((FirstChargeInfo) it.next()).isCompleted()) {
                    z = true;
                }
            }
            if (z || !this.q) {
                return;
            }
            MonthFirstChargeDetailDialog.a aVar = MonthFirstChargeDetailDialog.n;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            q qVar = q.a;
            showDialogFragment(aVar.a(arrayList));
            DemoCache.saveShowMonthFirstChargeDetail(String.valueOf(getMvpPresenter().getCurrentUserId()));
            this.q = false;
            FirebaseStatisticManager.onFirebaseEvent("trig_rechange_month");
        }
    }
}