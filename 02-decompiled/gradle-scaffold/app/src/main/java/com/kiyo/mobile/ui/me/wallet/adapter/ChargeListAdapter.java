package com.kiyo.mobile.ui.me.wallet.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.pay.bean.ChargeItemInfo;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/pay/bean/ChargeItemInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class ChargeListAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public ChargeListAdapter() {
        super(R.layout.activity_my_wallet_layout_list_item);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((ChargeItemInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.pay.bean.ChargeItemInfo p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        int[] v1 = new int[]{R.id.tv_cost_count};
        BaseViewHolder v1 = p0.addOnClickListener(v1);
        String v2 = p1.getProdName();
        boolean v2 = StringUtils.isNotEmpty(v2);
        BaseViewHolder v1 = v1.setGone(R.id.tv_special_notice, v2);
        String v2 = p1.getProdDesc();
        String v2 = v2.toString();
        BaseViewHolder v0 = v1.setText(R.id.tv_cost_count, v2);
        String v1 = p1.getProdNameNew();
        String v1 = v1.toString();
        v0.setText(R.id.tv_diamond_count, v1);
        double v0 = p1.getMoney();
        if (Double.compare(v0, 0x407f400000000000L) > 0) {
            p0.setImageResource(R.id.iv_coin, R.mipmap.ic_charge_item_money_3);
        } else {
            double v2 = R.mipmap.ic_charge_item_money_3.getMoney();
            if (100 <= ((int) v2)) {
                if (((int) v2) < 500) {
                } else {
                }
                if (0 != 0) {
                    p0.setImageResource(R.id.iv_coin, R.mipmap.ic_charge_item_money_2);
                } else {
                    double v5 = R.mipmap.ic_charge_item_money_2.getMoney();
                    if (10 <= ((int) v5)) {
                        if (((int) v5) < 100) {
                        } else {
                        }
                        if (0 != 0) {
                            p0.setImageResource(R.id.iv_coin, R.mipmap.ic_charge_item_money_1);
                        } else {
                            p0.setImageResource(R.id.iv_coin, R.mipmap.ic_charge_item_money_0);
                        }
                    }
                }
            }
        }
    }

}