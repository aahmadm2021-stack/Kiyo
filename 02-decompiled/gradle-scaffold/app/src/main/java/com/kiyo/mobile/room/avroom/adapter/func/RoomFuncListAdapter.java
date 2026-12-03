package com.kiyo.mobile.room.avroom.adapter.func;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.room.RoomFuncItemInfo;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/room/RoomFuncItemInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class RoomFuncListAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public RoomFuncListAdapter() {
        super(R.layout.list_item_room_more);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((RoomFuncItemInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.room.RoomFuncItemInfo p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            boolean v1 = p1.isNew();
            BaseViewHolder p0 = p0.setGone(R.id.iv_more_new, v1);
            String v1 = p1.getTitle();
            BaseViewHolder p0 = p0.setText(R.id.tv_more_title, v1);
            int p1 = p1.getIconId();
            p0.setImageResource(R.id.more_icon_image, p1);
        }
    }

}