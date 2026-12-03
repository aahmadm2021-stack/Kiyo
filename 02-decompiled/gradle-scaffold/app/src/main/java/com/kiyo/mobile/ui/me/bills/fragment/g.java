package com.kiyo.mobile.ui.me.bills.fragment;

// Source file: SourceFile
public final class g implements android.widget.PopupWindow$OnDismissListener {
    public final ka.a a;

    public g(ka.a p0) {
        super();
        this.a = p0;
    }

    public final void onDismiss() {
        BillBaseMvpFragment.p4(this.a);
    }

}