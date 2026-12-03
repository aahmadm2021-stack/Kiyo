package com.kiyo.mobile.room.avroom.adapter.multi;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.avroom.adapter.holder.MultiRoomInviteHolder;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/IMChatRoomMember;Lcom/kiyo/mobile/room/avroom/adapter/holder/MultiRoomInviteHolder;>;
public final class MultiRoomInviteAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public MultiRoomInviteAdapter() {
        super(R.layout.layout_multi_room_invite_list_item);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(((MultiRoomInviteHolder) p0), ((IMChatRoomMember) p1));
    }

    public com.chad.library.adapter.base.BaseViewHolder createBaseViewHolder(android.view.View p0) {
        MultiRoomInviteHolder p0 = this.h(p0);
        return p0;
    }

    protected void g(com.kiyo.mobile.room.avroom.adapter.holder.MultiRoomInviteHolder p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            int v0 = p0.getAdapterPosition();
            int v1 = this.getItemCount();
            if (v0 != (v1 - 1)) {
            } else {
            }
            BaseViewHolder v0 = p0.setGone(R.id.view_line, 0);
            String v2 = p1.getNick();
            BaseViewHolder v0 = v0.setText(R.id.tv_member_name, v2);
            int v1 = p1.getGender();
            if (v1 == 2) {
            } else {
            }
            BaseViewHolder v0 = v0.setImageResource(R.id.sex, R.mipmap.icon_sex_man_pressed);
            int[] v1 = new int[]{R.id.tv_invite};
            v0.addOnClickListener(v1);
            View v0 = p0.getView(R.id.iv_avatar);
            String v2 = p1.getAvatar();
            h.h(((ImageView) v0), v2, 1, 0, 0, 12, 0);
            p0.e(p1);
        }
    }

    protected com.kiyo.mobile.room.avroom.adapter.holder.MultiRoomInviteHolder h(android.view.View p0) {
        t.f(p0, "view");
        MultiRoomInviteHolder v0 = new MultiRoomInviteHolder(p0);
        return v0;
    }

    public final void i(com.tongdaxing.xchat_core.bean.IMChatRoomMember p0, int p1) {
        t.f(p0, "imChatRoomMember");
        long v2 = System.currentTimeMillis();
        p0.setTerminalTime((((long) 20000) + v2), v1);
        this.setData(p1, p0);
    }

    public void j(com.kiyo.mobile.room.avroom.adapter.holder.MultiRoomInviteHolder p0) {
        t.f(p0, "holder");
        this.onViewRecycled(p0);
        p0.h();
    }

    public void onViewRecycled(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        this.j(((MultiRoomInviteHolder) p0));
    }

}