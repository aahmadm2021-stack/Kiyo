package com.kiyo.mobile.room.avroom.adapter.audio;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/IMChatRoomMember;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class AudioRoomBlackAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public AudioRoomBlackAdapter() {
        super(R.layout.list_item_room_black);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((IMChatRoomMember) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            View v0 = p0.getView(R.id.imageView);
            String v1 = p1.getAvatar();
            int v3 = p1.getGender();
            h.g(((ImageView) v0), v1, 1, 100, v3);
            String p1 = p1.getNick();
            p0.setText(R.id.tv_userName, p1);
        }
    }

}