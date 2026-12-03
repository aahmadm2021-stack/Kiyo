package com.kiyo.mobile.ui.me.bills.fragment;

import androidx.fragment.app.Fragment;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.ui.me.bills.adapter.RoomGameBillsAdapter;
import com.kiyo.mobile.ui.me.wallet.presenter.ChargePresenter;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import e9.b;
import java.util.ArrayList;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/me/bills/fragment/BillBaseMvpFragment<Lcom/tongdaxing/xchat_core/bean/bills/GameBillInfo;Lcom/kiyo/mobile/ui/me/bills/adapter/RoomGameBillsAdapter;>;
@b("Lcom/kiyo/mobile/ui/me/wallet/presenter/ChargePresenter;")
public final class BillGameMvpFragment extends com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment {
    public static final com.kiyo.mobile.ui.me.bills.fragment.BillGameMvpFragment$a p;
    private int o;

    static {
        BillGameMvpFragment$a v0 = new BillGameMvpFragment$a(0);
        BillGameMvpFragment.p = v0;
    }

    public BillGameMvpFragment() {
        super();
    }

    protected void G4(int p0) {
        this.o = p0;
        this.onReloadData();
    }

    protected com.kiyo.mobile.ui.me.bills.adapter.RoomGameBillsAdapter O4() {
        RoomGameBillsAdapter v0 = new RoomGameBillsAdapter();
        return v0;
    }

    public com.chad.library.adapter.base.BaseQuickAdapter Y3() {
        RoomGameBillsAdapter v0 = this.O4();
        return v0;
    }

    public void b2(java.util.List p0) {
        String v0 = this.getString(R.string.bill_no_data_text);
        this.S3(p0, v0);
    }

    protected void f4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        long v3 = this.B4();
        ((ChargePresenter) v0).h(v1, this.o, v3, v4);
    }

    public void g4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        long v3 = this.B4();
        ((ChargePresenter) v0).h(v1, this.o, v3, v4);
    }

    protected void onLazyLoadData() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        long v3 = this.B4();
        ((ChargePresenter) v0).h(v1, this.o, v3, v4);
    }

    protected java.util.List z4() {
        ArrayList v0 = new ArrayList();
        BillFilterPopupItemAdapter$a v1 = new BillFilterPopupItemAdapter$a(0, R.string.bill_type_all, 0);
        v0.add(v1);
        BillFilterPopupItemAdapter$a v1 = new BillFilterPopupItemAdapter$a(1, R.string.tv_roulette, R.mipmap.ic_more_roulette);
        v0.add(v1);
        BillFilterPopupItemAdapter$a v1 = new BillFilterPopupItemAdapter$a(2, R.string.tv_poker, R.mipmap.ic_more_btn_poker);
        v0.add(v1);
        BillFilterPopupItemAdapter$a v1 = new BillFilterPopupItemAdapter$a(3, R.string.tv_fruit, R.mipmap.ic_more_room_fruit_loops);
        v0.add(v1);
        BillFilterPopupItemAdapter$a v1 = new BillFilterPopupItemAdapter$a(6, R.string.tv_ferris_wheel, R.mipmap.more_btn_ferris_wheel);
        v0.add(v1);
        BillFilterPopupItemAdapter$a v1 = new BillFilterPopupItemAdapter$a(12, R.string.tv_seed_beans, R.mipmap.iv_seed_beans);
        v0.add(v1);
        BillFilterPopupItemAdapter$a v1 = new BillFilterPopupItemAdapter$a(5, R.string.tv_lucky_bags, R.mipmap.ic_more_room_lucky_bag);
        v0.add(v1);
        BillFilterPopupItemAdapter$a v1 = new BillFilterPopupItemAdapter$a(13, R.string.tv_ludo_fish, R.mipmap.ic_fishing);
        v0.add(v1);
        BillFilterPopupItemAdapter$a v1 = new BillFilterPopupItemAdapter$a(14, R.string.tv_ludo_aircraft, R.mipmap.ic_plane_war);
        v0.add(v1);
        BillFilterPopupItemAdapter$a v1 = new BillFilterPopupItemAdapter$a(15, R.string.tv_truntable, R.mipmap.ic_more_turntable);
        v0.add(v1);
        return v0;
    }

    // === Inner / Anonymous Class: BillGameMvpFragment$a ===
    // Source file: SourceFile
    public final class BillGameMvpFragment$a {
        private BillGameMvpFragment$a() {
            super();
        }

        public BillGameMvpFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.me.bills.fragment.BillGameMvpFragment a() {
            BillGameMvpFragment v0 = new BillGameMvpFragment();
            return v0;
        }

    }
}
