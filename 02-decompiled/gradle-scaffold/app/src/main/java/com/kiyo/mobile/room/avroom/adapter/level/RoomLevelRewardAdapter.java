package com.kiyo.mobile.room.avroom.adapter.level;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelRewardItemInfo;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/room/level/RoomLevelRewardItemInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class RoomLevelRewardAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public RoomLevelRewardAdapter() {
        super(R.layout.item_room_level_reward);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((RoomLevelRewardItemInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.room.level.RoomLevelRewardItemInfo p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        View v0 = p0.getView(R.id.img);
        String v1 = p1.getImg();
        h.n(((ImageView) v0), v1);
        int v0 = p1.getNum();
        if (v0 > 0) {
            String v0 = p1.getName();
            int p1 = p1.getNum();
            StringBuilder v2 = new StringBuilder();
            v2.append(v0);
            v2.append("*");
            v2.append(p1);
            String p1 = v2.toString();
            p0.setText(R.id.name, p1);
        } else {
            String p1 = p1.getName();
            p0.setText(R.id.name, p1);
        }
    }

}