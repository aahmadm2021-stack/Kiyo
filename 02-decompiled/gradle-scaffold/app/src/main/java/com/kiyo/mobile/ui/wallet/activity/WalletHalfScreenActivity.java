package com.kiyo.mobile.ui.wallet.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.ui.me.wallet.activity.BaseMvpBillingActivity;
import com.kiyo.mobile.ui.me.wallet.adapter.ChargeListAdapter;
import com.kiyo.mobile.ui.me.wallet.dialog.MonthFirstChargeSuccessDialog;
import com.kiyo.mobile.ui.me.wallet.dialog.NewbieFirstChargeSuccessDialog;
import com.kiyo.mobile.ui.me.wallet.presenter.ChargePresenter;
import com.kiyo.mobile.ui.me.wallet.presenter.PayPresenter;
import com.kiyo.mobile.ui.wallet.activity.WalletHalfScreenActivity;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.ui.widget.AdBannerViewPager;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.erban.databinding.ActivityWalletHalfscreenBinding;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.pay.bean.ChargeItemInfo;
import com.tongdaxing.xchat_core.pay.bean.WalletInfo;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.q;
import lf.b;

@b(ChargePresenter.class)
public final class WalletHalfScreenActivity extends BaseMvpBillingActivity<yb.a, ChargePresenter> implements yb.a, BaseQuickAdapter.OnItemClickListener {
    public static final a r = new a(null);
    private final boolean m;
    private ActivityWalletHalfscreenBinding n;
    private final f o = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: hc.d
        public final Object invoke() {
            return WalletHalfScreenActivity.s2();
        }
    });
    private boolean p = true;
    private boolean q = true;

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
            Intent intent = new Intent(context, WalletHalfScreenActivity.class);
            intent.putExtra("RECHARGE_TYPE", 0);
            intent.putExtra("RECHARGE_REFRESH", z);
            intent.putExtra("RECHARGE_INSUFFICIENT_BALANCE", z2);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    public static final ChargeListAdapter s2() {
        return new ChargeListAdapter(R.layout.activity_my_wallet_half_layout_list_item);
    }

    private final ChargeListAdapter t2() {
        return (ChargeListAdapter) this.o.getValue();
    }

    public static final void u2(WalletHalfScreenActivity walletHalfScreenActivity, View view) {
        walletHalfScreenActivity.finish();
    }

    public static final void w2(Context context, boolean z, boolean z2) {
        r.a(context, z, z2);
    }

    @Override // yb.b
    public void G2(WalletInfo walletInfo, boolean z) {
        d2(z);
        if (!z) {
            if (walletInfo != null) {
                if (walletInfo.isFirstCharge) {
                    this.p = true;
                    this.q = true;
                    return;
                } else if (walletInfo.isFirstChargeMonthly) {
                    this.p = false;
                    this.q = true;
                    return;
                } else {
                    this.p = false;
                    this.q = false;
                    return;
                }
            }
            return;
        }
        if (walletInfo != null) {
            boolean z2 = walletInfo.isFirstCharge;
            if (z2 || walletInfo.isFirstChargeMonthly) {
                if (z2 || !this.p) {
                    return;
                }
                showDialogFragment(NewbieFirstChargeSuccessDialog.f.a());
                this.p = false;
                return;
            }
            if (this.q) {
                showDialogFragment(MonthFirstChargeSuccessDialog.e.a());
                this.p = false;
                this.q = false;
            }
        }
    }

    @Override // yb.a
    public void L1(List list) {
        ActivityWalletHalfscreenBinding activityWalletHalfscreenBinding = null;
        if (list != null) {
            if ((!list.isEmpty() ? list : null) != null) {
                ActivityWalletHalfscreenBinding activityWalletHalfscreenBinding2 = this.n;
                if (activityWalletHalfscreenBinding2 == null) {
                    r.z("_binding");
                } else {
                    activityWalletHalfscreenBinding = activityWalletHalfscreenBinding2;
                }
                AdBannerViewPager adBannerViewPager = activityWalletHalfscreenBinding.bannerView;
                com.tongdaxing.erban.libcommon.ext.b.l(adBannerViewPager);
                adBannerViewPager.R(com.juxiao.androidx.widget.f.a(adBannerViewPager.getContext(), 343.0f), com.juxiao.androidx.widget.f.a(adBannerViewPager.getContext(), 100.0f));
                Lifecycle lifecycle = getLifecycle();
                r.g(lifecycle, "<get-lifecycle>(...)");
                AdBannerViewPager.T(adBannerViewPager, lifecycle, list, false, 4, null);
                return;
            }
        }
        ActivityWalletHalfscreenBinding activityWalletHalfscreenBinding3 = this.n;
        if (activityWalletHalfscreenBinding3 == null) {
            r.z("_binding");
        } else {
            activityWalletHalfscreenBinding = activityWalletHalfscreenBinding3;
        }
        com.tongdaxing.erban.libcommon.ext.b.h(activityWalletHalfscreenBinding.bannerView);
        q qVar = q.a;
    }

    @Override // com.kiyo.mobile.ui.me.wallet.activity.BaseMvpBillingActivity
    public void c2() {
        if (this.p || this.q) {
            getMvpPresenter().g(true);
        }
    }

    @Override // com.kiyo.mobile.ui.me.wallet.activity.BaseMvpBillingActivity
    protected void onCreate(Bundle bundle) throws UnsupportedOperationException {
        super.onCreate(bundle);
        ActivityWalletHalfscreenBinding activityWalletHalfscreenBindingInflate = ActivityWalletHalfscreenBinding.inflate(getLayoutInflater());
        this.n = activityWalletHalfscreenBindingInflate;
        setContentView(activityWalletHalfscreenBindingInflate.getRoot());
        ActivityWalletHalfscreenBinding activityWalletHalfscreenBinding = this.n;
        ActivityWalletHalfscreenBinding activityWalletHalfscreenBinding2 = null;
        if (activityWalletHalfscreenBinding == null) {
            r.z("_binding");
            activityWalletHalfscreenBinding = null;
        }
        RecyclerView recyclerView = activityWalletHalfscreenBinding.rvList;
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerView.addItemDecoration(new SpacingDecoration(recyclerView.getResources().getDimensionPixelOffset(R.dimen.dp_7), recyclerView.getResources().getDimensionPixelOffset(R.dimen.dp_8), false));
        recyclerView.setAdapter(t2());
        recyclerView.setHasFixedSize(true);
        t2().setOnItemClickListener(this);
        PayPresenter.h(getMvpPresenter(), false, 1, null);
        if (this.m) {
            getMvpPresenter().o(5);
        } else {
            getMvpPresenter().o(1);
        }
        getMvpPresenter().l(true);
        ActivityWalletHalfscreenBinding activityWalletHalfscreenBinding3 = this.n;
        if (activityWalletHalfscreenBinding3 == null) {
            r.z("_binding");
        } else {
            activityWalletHalfscreenBinding2 = activityWalletHalfscreenBinding3;
        }
        activityWalletHalfscreenBinding2.main.setOnClickListener(new View.OnClickListener() { // from class: hc.e
            public final void onClick(View view) {
                WalletHalfScreenActivity.u2(this.a, view);
            }
        });
    }

    protected void onDestroy() {
        if (w1()) {
            CoreManager.notifyClients(IRoomCoreClient.class, "feeRoomRecharged", new Object[]{Boolean.valueOf(B1())});
        }
        super.onDestroy();
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ChargeItemInfo chargeItemInfo;
        List data = t2().getData();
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
            k2();
        }
    }

    @Override // yb.a
    public void p0(List list) {
        t2().setNewData(list);
    }

    @Override // com.kiyo.mobile.ui.me.wallet.activity.BaseMvpBillingActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}