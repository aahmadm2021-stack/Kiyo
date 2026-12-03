package com.kiyo.mobile.room.avroom.adapter.level;

import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.kiyo.mobile.ui.widget.WearPreviewView;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/IMChatRoomMember;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class RoomLevelManagerAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public RoomLevelManagerAdapter() {
        super(R.layout.item_room_level_manager);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((IMChatRoomMember) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        View v1 = p0.getView(R.id.iv_avatar);
        String v3 = p1.getAvatar();
        String v4 = p1.getHeadwearUrl();
        String v5 = p1.getHeadwearVggUrl();
        int v6 = p1.getGender();
        List v7 = p1.getHeadwearCustomize();
        ((WearPreviewView) v1).k(v3, v4, v5, v6, v7);
        String v2 = p1.getNick();
        p0.setText(R.id.nick, v2);
        AvRoomDataManager v1 = AvRoomDataManager.get();
        long v2 = p1.getLongAccount();
        boolean v1 = v1.isRoomOwner(v2, v3);
        p0.setVisible(R.id.iv_master, v1);
        View v1 = p0.getView(R.id.iv_national_flag);
        String v2 = p1.getCountryFlag();
        boolean v2 = StringUtils.isNotEmpty(v2);
        if (v2 != 0) {
            String v2 = p1.getCountryFlag();
            f.e(((AppCompatImageView) v1), v2);
            c.n(((AppCompatImageView) v1));
        } else {
            ((AppCompatImageView) v1).setImageDrawable(0);
            c.i(((AppCompatImageView) v1));
        }
        int v1 = p1.getGender();
        if (v1 == 2) {
        } else {
        }
        p0.setVisible(R.id.dt_female_bg, 0);
        p0.setVisible(R.id.dt_male_bg, (0 ^ 1));
        if (0 != 0) {
        } else {
        }
        p0.setImageResource(R.id.iv_gender, R.mipmap.ic_user_info_male);
        int v1 = p1.getAge();
        String v1 = String.valueOf(v1);
        p0.setText(R.id.tv_age, v1);
        View v1 = p0.getView(R.id.iv_user_level);
        String v2 = p1.getVideoRoomExperLevelPic();
        f.c(((ImageView) v1), v2);
        View v1 = p0.getView(R.id.iv_charm_level);
        String p1 = p1.getCharmLevelPic();
        f.c(((ImageView) v1), p1);
        int[] p1 = new int[]{R.id.iv_avatar};
        p0.addOnClickListener(p1);
    }

}