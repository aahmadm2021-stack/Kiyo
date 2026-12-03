package com.kiyo.mobile.ui.me.bills.fragment;

import androidx.fragment.app.Fragment;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.ui.me.bills.adapter.GiftExpendAdapter;
import com.kiyo.mobile.ui.me.wallet.presenter.ChargePresenter;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.bean.bills.ExpendListInfo;
import e9.b;
import java.util.List;
import java.util.Map;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/me/bills/fragment/BillBaseMvpFragment<Lcom/tongdaxing/xchat_core/bean/bills/ExpendInfo;Lcom/kiyo/mobile/ui/me/bills/adapter/GiftExpendAdapter;>;
@b("Lcom/kiyo/mobile/ui/me/wallet/presenter/ChargePresenter;")
public final class BillExpenseMvpFragment extends com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment {
    public static final com.kiyo.mobile.ui.me.bills.fragment.BillExpenseMvpFragment$a o;

    static {
        BillExpenseMvpFragment$a v0 = new BillExpenseMvpFragment$a(0);
        BillExpenseMvpFragment.o = v0;
    }

    public BillExpenseMvpFragment() {
        super();
    }

    public void B0(com.tongdaxing.xchat_core.bean.bills.ExpendListInfo p0) {
        int v0 = this.W3();
        if (v0 == 1) {
            this.y4();
        }
        if (p0 != 0) {
            Map v0 = p0.getDatePaySumMap();
            this.H4(v0);
            List p0 = p0.getBillList();
            String v0 = this.getString(R.string.bill_no_data_text);
            this.S3(p0, v0);
        }
    }

    protected com.kiyo.mobile.ui.me.bills.adapter.GiftExpendAdapter O4() {
        GiftExpendAdapter v0 = new GiftExpendAdapter();
        return v0;
    }

    public com.chad.library.adapter.base.BaseQuickAdapter Y3() {
        GiftExpendAdapter v0 = this.O4();
        return v0;
    }

    protected void f4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        long v2 = this.B4();
        ((ChargePresenter) v0).i(v1, v2, v3);
    }

    public void g4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        long v2 = this.B4();
        ((ChargePresenter) v0).i(v1, v2, v3);
    }

    protected void onLazyLoadData() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        long v2 = this.B4();
        ((ChargePresenter) v0).i(v1, v2, v3);
    }

    // === Inner / Anonymous Class: BillExpenseMvpFragment$a ===
    // Source file: SourceFile
    public final class BillExpenseMvpFragment$a {
        private BillExpenseMvpFragment$a() {
            super();
        }

        public BillExpenseMvpFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.me.bills.fragment.BillExpenseMvpFragment a() {
            BillExpenseMvpFragment v0 = new BillExpenseMvpFragment();
            return v0;
        }

    }
}
