package com.kiyo.mobile.ui.me.bills.fragment;

import androidx.fragment.app.Fragment;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.ui.me.bills.adapter.ChargeBillsAdapter;
import com.kiyo.mobile.ui.me.wallet.presenter.ChargePresenter;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import e9.b;
import java.util.ArrayList;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/me/bills/fragment/BillBaseMvpFragment<Lcom/tongdaxing/xchat_core/bean/bills/ExpendInfo;Lcom/kiyo/mobile/ui/me/bills/adapter/ChargeBillsAdapter;>;
@b("Lcom/kiyo/mobile/ui/me/wallet/presenter/ChargePresenter;")
public final class BillRechargeMvpFragment extends com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment {
    public static final com.kiyo.mobile.ui.me.bills.fragment.BillRechargeMvpFragment$a p;
    private int o;

    static {
        BillRechargeMvpFragment$a v0 = new BillRechargeMvpFragment$a(0);
        BillRechargeMvpFragment.p = v0;
    }

    public BillRechargeMvpFragment() {
        super();
    }

    protected void G4(int p0) {
        this.o = p0;
        this.onReloadData();
    }

    protected com.kiyo.mobile.ui.me.bills.adapter.ChargeBillsAdapter O4() {
        t.e(this.mContext, "mContext");
        ChargeBillsAdapter v0 = new ChargeBillsAdapter(this.mContext);
        return v0;
    }

    public void S2(java.util.List p0) {
        String v0 = this.getString(R.string.bill_no_data_text);
        this.S3(p0, v0);
    }

    public com.chad.library.adapter.base.BaseQuickAdapter Y3() {
        ChargeBillsAdapter v0 = this.O4();
        return v0;
    }

    protected void f4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        long v3 = this.B4();
        ((ChargePresenter) v0).f(v1, this.o, v3, v4);
    }

    public void g4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        long v3 = this.B4();
        ((ChargePresenter) v0).f(v1, this.o, v3, v4);
    }

    protected void onLazyLoadData() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        long v3 = this.B4();
        ((ChargePresenter) v0).f(v1, this.o, v3, v4);
    }

    protected java.util.List z4() {
        ArrayList v0 = new ArrayList();
        BillFilterPopupItemAdapter$a v1 = new BillFilterPopupItemAdapter$a(0, R.string.bill_type_all, 0);
        v0.add(v1);
        BillFilterPopupItemAdapter$a v1 = new BillFilterPopupItemAdapter$a(1, R.string.bill_type_official, 0);
        v0.add(v1);
        BillFilterPopupItemAdapter$a v1 = new BillFilterPopupItemAdapter$a(2, R.string.bill_type_recharge, 0);
        v0.add(v1);
        BillFilterPopupItemAdapter$a v1 = new BillFilterPopupItemAdapter$a(3, R.string.bill_type_agent_recharge, 0);
        v0.add(v1);
        BillFilterPopupItemAdapter$a v1 = new BillFilterPopupItemAdapter$a(4, R.string.bill_type_agent_lucky_gift, 0);
        v0.add(v1);
        BillFilterPopupItemAdapter$a v1 = new BillFilterPopupItemAdapter$a(5, R.string.bill_type_rebate, 0);
        v0.add(v1);
        BillFilterPopupItemAdapter$a v1 = new BillFilterPopupItemAdapter$a(6, R.string.bill_type_rewards, 0);
        v0.add(v1);
        return v0;
    }

    // === Inner / Anonymous Class: BillRechargeMvpFragment$a ===
    // Source file: SourceFile
    public final class BillRechargeMvpFragment$a {
        private BillRechargeMvpFragment$a() {
            super();
        }

        public BillRechargeMvpFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.me.bills.fragment.BillRechargeMvpFragment a() {
            BillRechargeMvpFragment v0 = new BillRechargeMvpFragment();
            return v0;
        }

    }
}
