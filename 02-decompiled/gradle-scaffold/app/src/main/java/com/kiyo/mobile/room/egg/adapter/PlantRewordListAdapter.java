package com.kiyo.mobile.room.egg.adapter;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.gift.EggGiftInfo;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import h9.h;
import java.util.Arrays;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.z;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/gift/EggGiftInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class PlantRewordListAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public PlantRewordListAdapter() {
        super(R.layout.item_plant_bean_record);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((EggGiftInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.gift.EggGiftInfo p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        String v3 = p1.getGiftName();
        new Object[][2][0] = v3;
        int v2 = p1.getGiftNum();
        Integer v2 = Integer.valueOf(v2);
        new Object[][2][1] = v2;
        Object[] v0 = Arrays.copyOf(new Object[][2], 2);
        String v0 = String.format("%s  x%s", v0);
        t.e(v0, "format(format, *args)");
        p0.setText(R.id.tv_gift_name, v0);
        long v0 = p1.getCreateTime();
        String v0 = TimeUtils.getDateTimeString(v0, R.id.tv_gift_name, "yyyy-MM-dd HH:mm:ss");
        p0.setText(R.id.tv_gift_date, v0);
        View p0 = p0.getView(R.id.img_avatar);
        String p1 = p1.getPicUrl();
        h.l(((ImageView) p0), p1);
    }

}