package com.kiyo.mobile.ui.wallet.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.me.bills.activity.BillsActivity;
import com.kiyo.mobile.ui.me.wallet.activity.BaseMvpBillingActivity;
import com.kiyo.mobile.ui.me.wallet.adapter.ChargeListAdapter;
import com.kiyo.mobile.ui.me.wallet.presenter.ChargePresenter;
import com.kiyo.mobile.ui.me.wallet.presenter.PayPresenter;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.erban.databinding.ActivityWalletNormalBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.pay.bean.ChargeItemInfo;
import com.tongdaxing.xchat_core.pay.bean.WalletInfo;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import e9.b;
import f9.a;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.z;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/me/wallet/activity/BaseMvpBillingActivity<Lt7/b;Lcom/kiyo/mobile/ui/me/wallet/presenter/ChargePresenter;>;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemClickListener;
@b("Lcom/kiyo/mobile/ui/me/wallet/presenter/ChargePresenter;")
public final class WalletActivity extends com.kiyo.mobile.ui.me.wallet.activity.BaseMvpBillingActivity implements com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    public static final com.kiyo.mobile.ui.wallet.activity.WalletActivity$a n;
    private final boolean k;
    private com.tongdaxing.erban.databinding.ActivityWalletNormalBinding l;
    private final kotlin.f m;

    static {
        WalletActivity$a v0 = new WalletActivity$a(0);
        WalletActivity.n = v0;
    }

    public WalletActivity() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, WalletActivity$_chargeListAdapter$2.INSTANCE);
        this.m = v0;
    }

    public static void Q1(com.kiyo.mobile.ui.wallet.activity.WalletActivity p0) {
        WalletActivity.W1(p0);
    }

    public static void U1(com.kiyo.mobile.ui.wallet.activity.WalletActivity p0, android.view.View p1) {
        WalletActivity.Y1(p0, p1);
    }

    private final com.kiyo.mobile.ui.me.wallet.adapter.ChargeListAdapter V1() {
        Object v0 = this.m.getValue();
        return ((ChargeListAdapter) v0);
    }

    private static final void W1(com.kiyo.mobile.ui.wallet.activity.WalletActivity p0) {
        t.f(p0, "this$0");
        BillsActivity$a.b(BillsActivity.c, p0, 0, 2, 0);
    }

    private static final void Y1(com.kiyo.mobile.ui.wallet.activity.WalletActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        CommonWebViewActivity.x.b(p0, BaseUrl.THIRD_RECHARGE);
    }

    public static final void a2(android.content.Context p0) {
        WalletActivity.n.a(p0);
    }

    public static final void d2(android.content.Context p0) {
        WalletActivity.n.c(p0);
    }

    public void K1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((ChargePresenter) v0).d(1);
    }

    public void o0(java.util.List p0) {
        ChargeListAdapter v0 = this.V1();
        v0.setNewData(p0);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        LayoutInflater p0 = this.getLayoutInflater();
        ActivityWalletNormalBinding p0 = ActivityWalletNormalBinding.inflate(p0);
        t.c(p0);
        this.l = p0;
        View p0 = p0.getRoot();
        this.setContentView(p0);
        if (this.l == 0) {
            t.x("_binding");
        }
        GridLayoutManager v2 = new GridLayoutManager(this, 2);
        0.rvList.setLayoutManager(v2);
        Resources v3 = 0.rvList.getResources();
        int v3 = v3.getDimensionPixelOffset(R.dimen.dp_16);
        Resources v4 = 0.rvList.getResources();
        int v4 = v4.getDimensionPixelOffset(R.dimen.dp_9);
        SpacingDecoration v2 = new SpacingDecoration(v3, v4, 0);
        0.rvList.addItemDecoration(v2);
        ChargeListAdapter v2 = this.V1();
        0.rvList.setAdapter(v2);
        0.rvList.setHasFixedSize(1);
        ChargeListAdapter p0 = this.V1();
        p0.setOnItemClickListener(this);
        AbstractMvpPresenter p0 = this.getMvpPresenter();
        t.e(p0, "getMvpPresenter(...)");
        PayPresenter.e(((PayPresenter) p0), 0, 1, 0);
        if (this.k != 0) {
            AbstractMvpPresenter p0 = this.getMvpPresenter();
            ((ChargePresenter) p0).j(5);
        } else {
            AbstractMvpPresenter p0 = this.getMvpPresenter();
            ((ChargePresenter) p0).j(5);
        }
        if (this.l == 0) {
            t.x("_binding");
        }
        this.back(0.toolbar);
        if (this.l == 0) {
            t.x("_binding");
        }
        a v2 = new a(this);
        0.toolbar.setOnRightTitleClickListener(v2);
        if (this.k == 0) {
            if (this.l == 0) {
                t.x("_binding");
            }
            c.i(0.tvH5Pay);
            if (this.l == 0) {
                t.x("_binding");
            }
            c.i(0.tvRechargeTip);
            if (this.l == 0) {
                t.x("_binding");
            }
            c.i(0.tvFeedback);
        }
        if (this.l == 0) {
            t.x("_binding");
        } else {
        }
        b v0 = new b(this);
        this.l.tvFeedback.setOnClickListener(v0);
    }

    protected void onDestroy() {
        boolean v0 = this.s1();
        if (v0 != 0) {
            boolean v1 = this.u1();
            Boolean v1 = Boolean.valueOf(v1);
            new Object[][1][0] = v1;
            CoreManager.notifyClients(IRoomCoreClient.class, "feeRoomRecharged", new Object[][1]);
        }
        this.onDestroy();
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        ChargeListAdapter p0 = this.V1();
        List p0 = p0.getData();
        t.c(p0);
        boolean p1 = ((Collection) p0).isEmpty();
        if ((p1 ^ 1) != 0) {
            if (p2 >= 0) {
                int p1 = p0.size();
                if (p2 < p1) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p0 = 0.get(p2);
                    if (((ChargeItemInfo) p0) != 0) {
                        this.M1(((ChargeItemInfo) p0));
                        if (this.k != 0) {
                            CommonWebViewActivity.x.b(this, BaseUrl.THIRD_RECHARGE);
                        } else {
                            this.O1();
                        }
                    }
                }
            }
        }
    }

    public void s(com.tongdaxing.xchat_core.pay.bean.WalletInfo p0, boolean p1) {
        this.L1(p1);
        if (this.l == 0) {
            t.x("_binding");
        }
        String v1 = this.getString(R.string.gold_number_format);
        t.e(v1, "getString(...)");
        if (p0 != 0) {
            double v4 = p0.getGoldNum();
        } else {
        }
        Double p0 = Double.valueOf(0, v5);
        new Object[][1][0] = p0;
        Object[] p0 = Arrays.copyOf(new Object[][1], 1);
        String p0 = String.format(Locale.US, v1, p0);
        t.e(p0, "format(locale, format, *args)");
        0.tvDiamondCount.setText(p0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    // === Inner / Anonymous Class: WalletActivity$a ===
    // Source file: SourceFile
    public final class WalletActivity$a {
        private WalletActivity$a() {
            super();
        }

        public WalletActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, WalletActivity.class);
            v0.putExtra("RECHARGE_TYPE", 0);
            p0.startActivity(v0);
        }

        public final void b(android.content.Context p0, boolean p1) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, WalletActivity.class);
            v0.putExtra("RECHARGE_TYPE", 0);
            v0.putExtra("RECHARGE_REFRESH", p1);
            p0.startActivity(v0);
        }

        public final void c(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, WalletActivity.class);
            v0.putExtra("RECHARGE_TYPE", 0);
            v0.setFlags(536870912);
            v0.putExtra("REQ_TYPE", "web");
            p0.startActivity(v0);
        }

    }
}
