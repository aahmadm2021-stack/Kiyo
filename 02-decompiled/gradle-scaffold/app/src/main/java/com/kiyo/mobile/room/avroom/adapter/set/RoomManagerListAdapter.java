package com.kiyo.mobile.room.avroom.adapter.set;

import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.kiyo.mobile.ui.widget.PrettyIDView;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import h9.h;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/IMChatRoomMember;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class RoomManagerListAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public RoomManagerListAdapter() {
        super(R.layout.list_item_room_normal);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((IMChatRoomMember) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            String v1 = p1.getNick();
            BaseViewHolder v0 = p0.setText(R.id.nick, v1);
            int[] v1 = new int[]{R.id.remove_opration};
            v0.addOnClickListener(v1);
            View v0 = p0.getView(R.id.tv_id);
            long v1 = p1.getErbanNo();
            Long v1 = Long.valueOf(v1, v2);
            boolean v2 = p1.isHasPrettyErbanNo();
            int v3 = p1.getNoLevel();
            Integer v3 = Integer.valueOf(v3);
            ((PrettyIDView) v0).h(v1, v2, v3);
            View v0 = p0.getView(R.id.avatar);
            String v1 = p1.getAvatar();
            int v3 = p1.getGender();
            h.g(((ImageView) v0), v1, 1, 100, v3);
            View p0 = p0.getView(R.id.iv_user_level);
            String v0 = p1.getVideoRoomExperLevelPic();
            if (v0 == 0) {
                String v0 = p1.getExperLevelPic();
            }
            if (v0 != 0) {
                int p1 = v0.length();
                if (p1 == 0) {
                } else {
                }
            }
            if (0 != 0) {
                ((RecycledImageView) p0).setImageDrawable(0);
                c.i(((RecycledImageView) p0));
            } else {
                c.n(((RecycledImageView) p0));
                h.n(((RecycledImageView) p0), v0);
            }
        }
    }

    public final void h(int p0) {
        try {
            this.mData.remove(p0);
            this.setNewData(this.mData);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

}