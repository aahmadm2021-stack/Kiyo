package com.kiyo.mobile.ui.me.bills.fragment;

import androidx.fragment.app.Fragment;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.ui.me.bills.adapter.DressExpendAdapter;
import com.kiyo.mobile.ui.me.wallet.presenter.ChargePresenter;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.bean.bills.ExpendListInfo;
import e9.b;
import java.util.List;
import java.util.Map;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/me/bills/fragment/BillBaseMvpFragment<Lcom/tongdaxing/xchat_core/bean/bills/DressInfo;Lcom/kiyo/mobile/ui/me/bills/adapter/DressExpendAdapter;>;
@b("Lcom/kiyo/mobile/ui/me/wallet/presenter/ChargePresenter;")
public final class BillDressMvpFragment extends com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment {
    public static final com.kiyo.mobile.ui.me.bills.fragment.BillDressMvpFragment$a o;

    static {
        BillDressMvpFragment$a v0 = new BillDressMvpFragment$a(0);
        BillDressMvpFragment.o = v0;
    }

    public BillDressMvpFragment() {
        super();
    }

    protected com.kiyo.mobile.ui.me.bills.adapter.DressExpendAdapter O4() {
        DressExpendAdapter v0 = new DressExpendAdapter();
        return v0;
    }

    public com.chad.library.adapter.base.BaseQuickAdapter Y3() {
        DressExpendAdapter v0 = this.O4();
        return v0;
    }

    protected void f4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        long v2 = this.B4();
        ((ChargePresenter) v0).g(v1, v2, v3);
    }

    public void g4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        long v2 = this.B4();
        ((ChargePresenter) v0).g(v1, v2, v3);
    }

    protected void onLazyLoadData() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        long v2 = this.B4();
        ((ChargePresenter) v0).g(v1, v2, v3);
    }

    public void t2(com.tongdaxing.xchat_core.bean.bills.ExpendListInfo p0) {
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

    // === Inner / Anonymous Class: BillDressMvpFragment$a ===
    // Source file: SourceFile
    public final class BillDressMvpFragment$a {
        private BillDressMvpFragment$a() {
            super();
        }

        public BillDressMvpFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.me.bills.fragment.BillDressMvpFragment a() {
            BillDressMvpFragment v0 = new BillDressMvpFragment();
            return v0;
        }

    }
}
