package com.kiyo.mobile.ui.me.bills.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.bills.BaseBillInfo;
import com.tongdaxing.xchat_core.bean.bills.ExpendInfo;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/me/bills/adapter/BillBaseAdapter<Lcom/tongdaxing/xchat_core/bean/bills/ExpendInfo;>;
public final class GiftExpendAdapter extends com.kiyo.mobile.ui.me.bills.adapter.BillBaseAdapter {
    public GiftExpendAdapter() {
        super(R.layout.fragment_list_expend_gift_item);
    }

    public void h(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.bills.BaseBillInfo p1) {
        this.i(p0, ((ExpendInfo) p1));
    }

    public void i(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.bills.ExpendInfo p1) {
        t.f(p0, "helper");
        t.f(p1, "value");
        int v0 = p1.getGoldNum();
        StringBuilder v1 = new StringBuilder();
        v1.append("-");
        v1.append(v0);
        String v0 = v1.toString();
        BaseViewHolder v0 = p0.setText(R.id.tv_gift_income, v0);
        Resources v1 = this.mContext.getResources();
        String v1 = v1.getString(R.string.receiver);
        String v2 = p1.getTargetNick();
        StringBuilder v3 = new StringBuilder();
        v3.append(v1);
        v3.append(v2);
        String v1 = v3.toString();
        BaseViewHolder v0 = v0.setText(R.id.tv_send_name, v1);
        String v2 = p1.getGiftName();
        BaseViewHolder v0 = v0.setText(R.id.tv_user_name, v2);
        long v1 = p1.getRecordTime();
        String v1 = TimeUtils.getDateTimeString(v1, v2, "HH:mm:ss");
        BaseViewHolder v0 = v0.setText(R.id.gift_date, v1);
        v0.setImageResource(R.id.image, R.mipmap.ic_wallet_gold);
        View p0 = p0.getView(R.id.img_avatar);
        String p1 = p1.getGiftPic();
        h.l(((ImageView) p0), p1);
    }

}