package com.kiyo.mobile.ui.me.bills.activity;

import a8.c;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.juxiao.androidx.international.widget.viewpager.RtlViewPager;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.home.adpater.c;
import com.kiyo.mobile.ui.me.bills.fragment.BillDressMvpFragment;
import com.kiyo.mobile.ui.me.bills.fragment.BillExpenseMvpFragment;
import com.kiyo.mobile.ui.me.bills.fragment.BillGameMvpFragment;
import com.kiyo.mobile.ui.me.bills.fragment.BillRechargeMvpFragment;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.tongdaxing.erban.databinding.ActivityBillBinding;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import d8.b;
import e9.b;
import f9.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import n5.a;
import t7.a;
import t7.c;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lt7/b;Lcom/kiyo/mobile/ui/me/wallet/presenter/ChargePresenter;>;Lt7/b;Lcom/kiyo/mobile/ui/home/adpater/c$a;
@b("Lcom/kiyo/mobile/ui/me/wallet/presenter/ChargePresenter;")
public final class BillsActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements t7.b, com.kiyo.mobile.ui.home.adpater.c$a {
    public static final com.kiyo.mobile.ui.me.bills.activity.BillsActivity$a c;
    private com.tongdaxing.erban.databinding.ActivityBillBinding a;
    private final kotlin.f b;

    static {
        BillsActivity$a v0 = new BillsActivity$a(0);
        BillsActivity.c = v0;
    }

    public BillsActivity() {
        super();
        BillsActivity$_defaultPosition$2 v0 = new BillsActivity$_defaultPosition$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.b = v0;
    }

    private final void initiate() {
        ArrayList v0 = new ArrayList(4);
        BillExpenseMvpFragment v2 = BillExpenseMvpFragment.o.a();
        v0.add(v2);
        BillRechargeMvpFragment v2 = BillRechargeMvpFragment.p.a();
        v0.add(v2);
        BillGameMvpFragment v2 = BillGameMvpFragment.p.a();
        v0.add(v2);
        BillDressMvpFragment v2 = BillDressMvpFragment.o.a();
        v0.add(v2);
        ArrayList v2 = new ArrayList(4);
        String v4 = this.getString(R.string.bill_expenses_gift);
        TabInfo v3 = new TabInfo(1, v4);
        v2.add(v3);
        String v4 = this.getString(R.string.bill_charge_record);
        TabInfo v3 = new TabInfo(2, v4);
        v2.add(v3);
        String v4 = this.getString(R.string.bill_game_record);
        TabInfo v3 = new TabInfo(3, v4);
        v2.add(v3);
        String v4 = this.getString(R.string.bill_dress_record);
        TabInfo v3 = new TabInfo(4, v4);
        v2.add(v3);
        c v1 = new c(v2);
        v1.p(this);
        v1.q(R.color.mm_theme);
        v1.r(16);
        b v3 = new b(this);
        v3.setAdapter(v1);
        if (this.a == 0) {
            t.x("_binding");
        }
        0.miBillIndicator.setNavigator(v3);
        LinearLayout v1 = v3.getTitleContainer();
        v1.setShowDividers(2);
        if (this.a == 0) {
            t.x("_binding");
        }
        FragmentManager v5 = this.getSupportFragmentManager();
        a v3 = new a(v5, v0);
        0.vpBill.setAdapter(v3);
        if (this.a == 0) {
            t.x("_binding");
        }
        int v1 = v2.size();
        0.vpBill.setOffscreenPageLimit(v1);
        if (this.a == 0) {
            t.x("_binding");
        }
        if (this.a == 0) {
            t.x("_binding");
        }
        c.a(0.miBillIndicator, 0.vpBill);
        if (this.a == 0) {
            t.x("_binding");
        }
        this.back(0.toolbar);
        if (this.a == 0) {
            t.x("_binding");
        } else {
        }
        int v1 = this.l1();
        this.a.vpBill.setCurrentItem(v1);
    }

    private final int l1() {
        Object v0 = this.b.getValue();
        int v0 = ((Number) v0).intValue();
        return v0;
    }

    public void B(String p0) {
        c.e(this, p0);
    }

    public void B0(com.tongdaxing.xchat_core.bean.bills.ExpendListInfo p0) {
        a.d(this, p0);
    }

    public void G0(p4.a p0, String p1) {
        c.b(this, p0, p1);
    }

    public void K2(String p0, String p1, String p2, String p3) {
        c.d(this, p0, p1, p2, p3);
    }

    public void P0(p4.a p0, String p1) {
        c.a(this, p0, p1);
    }

    public void S2(java.util.List p0) {
        a.e(this, p0);
    }

    public void a(int p0) {
        if (this.a == 0) {
            t.x("_binding");
        }
        0.vpBill.setCurrentItem(p0);
    }

    public void b2(java.util.List p0) {
        a.c(this, p0);
    }

    public void o0(java.util.List p0) {
        a.a(this, p0);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        LayoutInflater p0 = this.getLayoutInflater();
        ActivityBillBinding p0 = ActivityBillBinding.inflate(p0);
        t.c(p0);
        this.a = p0;
        View p0 = p0.getRoot();
        this.setContentView(p0);
        this.initiate();
    }

    public void s(com.tongdaxing.xchat_core.pay.bean.WalletInfo p0, boolean p1) {
        c.f(this, p0, p1);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    public void t2(com.tongdaxing.xchat_core.bean.bills.ExpendListInfo p0) {
        a.b(this, p0);
    }

    public void z1(String p0) {
        c.c(this, p0);
    }

    // === Inner / Anonymous Class: BillsActivity$a ===
    // Source file: SourceFile
    public final class BillsActivity$a {
        private BillsActivity$a() {
            super();
        }

        public BillsActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public static void b(com.kiyo.mobile.ui.me.bills.activity.BillsActivity$a p0, android.content.Context p1, int p2, int p3, Object p4) {
            if ((p3 & 2) != 0) {
            }
            p0.a(p1, 0);
        }

        public final void a(android.content.Context p0, int p1) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, BillsActivity.class);
            v0.putExtra("DEFAULT_POSITION", p1);
            p0.startActivity(v0);
        }

    }
}
