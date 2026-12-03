package com.kiyo.mobile.room.egg.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.gift.EggGiftInfo;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/gift/EggGiftInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class PlantRewardListAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public PlantRewardListAdapter() {
        super(R.layout.item_plant_reward_list);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((EggGiftInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.gift.EggGiftInfo p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        View v0 = p0.getView(R.id.iv_reward);
        String v1 = p1.getPicUrl();
        h.l(((ImageView) v0), v1);
        String v1 = p1.getGiftName();
        p0.setText(R.id.tv_reward_name, v1);
        int p1 = p1.getGoldPrice();
        String p1 = String.valueOf(p1);
        new Object[][1][0] = p1;
        String p1 = this.mContext.getString(R.string.fee_room_coins, new Object[][1]);
        p0.setText(R.id.tv_reward_price, p1);
    }

}