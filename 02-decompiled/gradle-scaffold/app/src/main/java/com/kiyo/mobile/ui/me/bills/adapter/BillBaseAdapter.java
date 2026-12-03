package com.kiyo.mobile.ui.me.bills.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.bean.bills.BaseBillInfo;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: <T:Lcom/tongdaxing/xchat_core/bean/bills/BaseBillInfo;>Lcom/chad/library/adapter/base/BaseQuickAdapter<TT;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public abstract class BillBaseAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public BillBaseAdapter(int p0) {
        super(p0);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((BaseBillInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.bills.BaseBillInfo p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            this.h(p0, p1);
        }
    }

    public abstract void h(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.bills.BaseBillInfo p1);

}