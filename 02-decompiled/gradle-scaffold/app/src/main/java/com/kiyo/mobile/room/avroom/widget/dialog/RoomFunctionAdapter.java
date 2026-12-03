package com.kiyo.mobile.room.avroom.widget.dialog;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionBean;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/room/RoomFunctionBean;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public class RoomFunctionAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public RoomFunctionAdapter() {
        super(R.layout.item_room_bottom_function);
    }

    protected void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((RoomFunctionBean) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.room.RoomFunctionBean p1) {
        String v0 = p1.getTitle();
        p0.setText(R.id.tv_bottom_function, v0);
        int v1 = p1.getImgRes();
        p0.setImageResource(R.id.iv_bottom_function, v1);
        boolean p1 = p1.isTagEnable();
        p0.setVisible(R.id.iv_room_msg_mark, p1);
    }

}