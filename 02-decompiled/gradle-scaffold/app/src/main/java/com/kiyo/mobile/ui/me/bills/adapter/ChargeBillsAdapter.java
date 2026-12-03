package com.kiyo.mobile.ui.me.bills.adapter;

import com.chad.library.adapter.base.BaseViewHolder;
import com.juxiao.androidx.international.utils.f;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.bills.BaseBillInfo;
import com.tongdaxing.xchat_core.bean.bills.ExpendInfo;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/me/bills/adapter/BillBaseAdapter<Lcom/tongdaxing/xchat_core/bean/bills/ExpendInfo;>;
public final class ChargeBillsAdapter extends com.kiyo.mobile.ui.me.bills.adapter.BillBaseAdapter {
    private final boolean a;

    public ChargeBillsAdapter(android.content.Context p0) {
        t.f(p0, "context");
        super(R.layout.fragment_list_charge_bills_item);
        boolean p0 = f.a(p0);
        this.a = p0;
    }

    public void h(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.bills.BaseBillInfo p1) {
        this.i(p0, ((ExpendInfo) p1));
    }

    public void i(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.bills.ExpendInfo p1) {
        t.f(p0, "helper");
        t.f(p1, "value");
        String v0 = p1.getShowStr();
        p0.setText(R.id.tv_money, v0);
        int v0 = p1.getGoldNum();
        StringBuilder v1 = new StringBuilder();
        v1.append("+");
        v1.append(v0);
        String v0 = v1.toString();
        p0.setText(R.id.tv_gold, v0);
        long v0 = p1.getRecordTime();
        String v0 = TimeUtils.getDateTimeString(v0, R.id.tv_gold, "HH:mm:ss");
        p0.setText(R.id.tv_charge_time, v0);
        String v0 = p1.getUnitGold();
        if (v0 != 0) {
            int v0 = v0.length();
            if (v0 == 0) {
            } else {
            } else {
            }
            p0.setGone(R.id.tv_unit_gold, (1 ^ 1));
            if ((1 ^ 1) != 0) {
                String v0 = p1.getUnitGold();
            } else {
            }
            p0.setText(R.id.tv_unit_gold, "");
            String v0 = p1.getUnitGold();
            if (v0 != 0) {
                int v0 = v0.length();
                if (v0 == 0) {
                }
                p0.setGone(R.id.tv_proportion, (1 ^ 1));
                if ((1 ^ 1) != 0) {
                    String p1 = p1.getProportion();
                    if (this.a != 0) {
                        StringBuilder v0 = new StringBuilder();
                        v0.append(p1);
                        v0.append("x");
                    } else {
                        StringBuilder v0 = new StringBuilder();
                        v0.append("x");
                        v0.append(p1);
                    }
                    String v4 = v0.toString();
                }
                p0.setText(R.id.tv_proportion, v4);
            }
        }
    }

}