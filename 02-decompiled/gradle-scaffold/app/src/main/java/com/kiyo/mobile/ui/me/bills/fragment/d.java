package com.kiyo.mobile.ui.me.bills.fragment;

// Source file: SourceFile
public final class d implements com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    public final com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment a;
    public final kotlin.jvm.internal.Ref$ObjectRef b;
    public final kotlin.jvm.internal.Ref$ObjectRef c;

    public d(com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment p0, kotlin.jvm.internal.Ref$ObjectRef p1, kotlin.jvm.internal.Ref$ObjectRef p2) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
    }

    public final void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        BillBaseMvpFragment.q4(this.a, this.b, this.c, p0, p1, p2);
    }

}