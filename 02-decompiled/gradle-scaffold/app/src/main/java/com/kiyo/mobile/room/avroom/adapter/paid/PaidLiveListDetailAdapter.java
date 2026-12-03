package com.kiyo.mobile.room.avroom.adapter.paid;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.room.RecordInfo;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/room/RecordInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class PaidLiveListDetailAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public PaidLiveListDetailAdapter() {
        super(R.layout.dialog_paid_live_list_detail_list_item);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((RecordInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.room.RecordInfo p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            String v1 = p1.getNick();
            p0.setText(R.id.tv_nick, v1);
            View p0 = p0.getView(R.id.iv_avatar);
            String v1 = p1.getAvatar();
            h.h(((ImageView) p0), v1, 1, 0, 0, 12, 0);
        }
    }

}