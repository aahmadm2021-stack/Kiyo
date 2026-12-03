package com.kiyo.mobile.room.avroom.adapter.packet;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter<Lcom/tongdaxing/xchat_core/bean/room/lucky/LuckyBagInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class RoomLuckyBagRecordAdapter extends com.chad.library.adapter.base.BaseMultiItemQuickAdapter {
    public RoomLuckyBagRecordAdapter() {
        super(0);
        this.addItemType(0, R.layout.activity_lucky_bag_record_list_item);
        this.addItemType(1, R.layout.activity_lucky_bag_record_list_item_header);
    }

    private final void h(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p1) {
        String v0 = p1.getBagType();
        boolean v0 = t.a(v0, "ROOM");
        if (v0 != 0) {
            int v4 = p1.getBagNum();
            Integer v4 = Integer.valueOf(v4);
            new Object[][2][0] = v4;
            long v4 = p1.getTotalGold();
            Long v4 = Long.valueOf(v4, v5);
            new Object[][2][1] = v4;
            String v0 = this.mContext.getString(R.string.lucky_bag_room_record_total, new Object[][2]);
        } else {
            long v4 = p1.getTotalGold();
            Long v4 = Long.valueOf(v4, v5);
            new Object[][1][0] = v4;
            String v0 = this.mContext.getString(R.string.lucky_bag_word_record_total, new Object[][1]);
        }
        t.c(v0);
        BaseViewHolder v0 = p0.setText(R.id.tv_total_count, v0);
        String v4 = p1.getNick();
        BaseViewHolder v0 = v0.setText(R.id.tv_nick, v4);
        int v4 = p1.getGrabBagNum();
        Integer v4 = Integer.valueOf(v4);
        new Object[][1][0] = v4;
        String v1 = this.mContext.getString(R.string.lucky_bag_record_received, new Object[][1]);
        v0.setText(R.id.tv_receive_count, v1);
        View p0 = p0.getView(R.id.iv_avatar);
        String v1 = p1.getAvatar();
        h.h(((ImageView) p0), v1, 1, 0, 0, 12, 0);
    }

    private final void i(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p1) {
        String v0 = p1.getNick();
        BaseViewHolder v0 = p0.setText(R.id.tv_nick, v0);
        long v1 = p1.getRecordTime();
        String v1 = TimeUtils.getDateTimeString(v1, v2, "yyyy-MM-dd HH:mm:ss");
        BaseViewHolder v0 = v0.setText(R.id.tv_time, v1);
        int v3 = p1.getGold();
        Integer v3 = Integer.valueOf(v3);
        new Object[][1][0] = v3;
        String v1 = this.mContext.getString(R.string.receive_lucky_bag_count, new Object[][1]);
        v0.setText(R.id.tv_gold, v1);
        View p0 = p0.getView(R.id.iv_avatar);
        String v1 = p1.getAvatar();
        h.h(((ImageView) p0), v1, 1, 0, 0, 12, 0);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((LuckyBagInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            int v0 = p1.getItemType();
            if (v0 != 0) {
                if (v0 != 1) {
                } else {
                    this.h(p0, p1);
                    this.i(p0, p1);
                }
            }
        }
    }

}