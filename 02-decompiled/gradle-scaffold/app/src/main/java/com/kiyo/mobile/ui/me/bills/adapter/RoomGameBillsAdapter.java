package com.kiyo.mobile.ui.me.bills.adapter;

import android.view.View;
import android.widget.ImageView;
import androidx.core.content.a;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.bills.BaseBillInfo;
import com.tongdaxing.xchat_core.bean.bills.GameBillInfo;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import h9.h;
import kotlin.jvm.internal.t;
import kotlin.text.k;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/me/bills/adapter/BillBaseAdapter<Lcom/tongdaxing/xchat_core/bean/bills/GameBillInfo;>;
public final class RoomGameBillsAdapter extends com.kiyo.mobile.ui.me.bills.adapter.BillBaseAdapter {
    public RoomGameBillsAdapter() {
        super(R.layout.fragment_list_room_game_item);
    }

    public void h(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.bills.BaseBillInfo p1) {
        this.i(p0, ((GameBillInfo) p1));
    }

    public void i(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.bills.GameBillInfo p1) {
        t.f(p0, "helper");
        t.f(p1, "value");
        String v0 = p1.getGold();
        t.e(v0, "getGold(...)");
        boolean v0 = k.I(v0, "-", 0, 2, 0);
        String v2 = p1.getItemName();
        BaseViewHolder v1 = p0.setText(R.id.tv_user_name, v2);
        if (v0 != 0) {
        } else {
        }
        String v3 = p1.getGold();
        StringBuilder v4 = new StringBuilder();
        v4.append("+");
        v4.append(v3);
        String v2 = v4.toString();
        BaseViewHolder v1 = v1.setText(R.id.tv_gift_income, v2);
        long v4 = p1.getRecordTime();
        String v2 = TimeUtils.getDateTimeString(v4, v5, "HH:mm:ss");
        BaseViewHolder v1 = v1.setText(R.id.gift_date, v2);
        if (v0 != 0) {
            int v2 = a.getColor(this.mContext, R.color.color_ff2e2e2e);
        } else {
            int v2 = a.getColor(this.mContext, R.color.color_ffffc824);
        }
        BaseViewHolder v1 = v1.setTextColor(R.id.tv_gift_income, v2);
        BaseViewHolder v1 = v1.setGone(R.id.tv_win_bg, (v0 ^ 1));
        v1.setGone(R.id.tv_win, (v0 ^ 1));
        View p0 = p0.getView(R.id.img_avatar);
        String p1 = p1.getItemPic();
        h.n(((ImageView) p0), p1);
    }

}