package com.kiyo.mobile.room.egg.adapter;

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
public final class PlantRewardRecordAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public PlantRewardRecordAdapter(java.util.List p0) {
        t.f(p0, "data");
        super(R.layout.item_plant_bean_reward_record, p0);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((EggGiftInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.gift.EggGiftInfo p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        View v0 = p0.getView(R.id.iv_pic);
        String v1 = p1.getPicUrl();
        h.l(((ImageView) v0), v1);
        int p1 = p1.getGiftNum();
        StringBuilder v0 = new StringBuilder();
        v0.append("x");
        v0.append(p1);
        String p1 = v0.toString();
        p0.setText(R.id.tv_num, p1);
    }

}