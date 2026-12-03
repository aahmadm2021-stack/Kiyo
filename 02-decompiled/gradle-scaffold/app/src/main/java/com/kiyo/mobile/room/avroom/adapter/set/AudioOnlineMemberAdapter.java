package com.kiyo.mobile.room.avroom.adapter.set;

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
public final class AudioOnlineMemberAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public AudioOnlineMemberAdapter() {
        super(R.layout.audio_room_online_item);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((IMChatRoomMember) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        View v0 = p0.getView(R.id.iv_avatar);
        String v1 = p1.getAvatar();
        int p1 = p1.getGender();
        h.g(((ImageView) v0), v1, 1, 100, p1);
        int p1 = p0.getAdapterPosition();
        if (p1 == 0) {
        } else {
            int p1 = p0.getAdapterPosition();
            if (p1 == 1) {
            } else {
            }
        }
        p0.setImageResource(R.id.item_avatar_ranking_iv, R.mipmap.ic_audio_avatar_hat_third);
    }

}