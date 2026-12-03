package com.kiyo.mobile.room.avroom.adapter.paid;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import h9.h;
import java.util.List;
import kotlin.jvm.internal.t;
import m9.a;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/gift/GiftInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class PaidLivePrepareAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    private int a;

    public PaidLivePrepareAdapter() {
        super(R.layout.dialog_paid_live_prepare_list_item);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((GiftInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.gift.GiftInfo p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        View v0 = p0.getView(R.id.view_item);
        int v2 = p0.getAdapterPosition();
        if (this.a == v2) {
        } else {
        }
        v0.setSelected(0);
        String v1 = p1.getGiftName();
        p0.setText(R.id.tv_gift_name, v1);
        int v2 = p1.getGoldPrice();
        String v2 = String.valueOf(v2);
        new Object[][1][0] = v2;
        String v0 = this.mContext.getString(R.string.fee_room_coins, new Object[][1]);
        p0.setText(R.id.dt_gift_count, v0);
        View p0 = p0.getView(R.id.iv_gift);
        String p1 = p1.getGiftUrl();
        h.l(((ImageView) p0), p1);
    }

    public final com.tongdaxing.xchat_core.bean.gift.GiftInfo h() {
        List v0 = this.getData();
        boolean v0 = a.a(v0);
        if (v0 == 0) {
            if (this.a >= 0) {
                List v1 = this.getData();
                int v1 = v1.size();
                if (this.a >= v1) {
                } else {
                    List v0 = this.getData();
                    Object v0 = v0.get(this.a);
                    return ((GiftInfo) v0);
                }
            }
        }
        return 0;
    }

    public final void i(int p0) {
        this.a = p0;
        int v0 = this.getItemCount();
        this.notifyItemRangeChanged(0, v0);
    }

}