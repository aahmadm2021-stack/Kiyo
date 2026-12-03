package com.kiyo.mobile.room.egg.adapter;

import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/user/UserInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class PlantRankListAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public PlantRankListAdapter() {
        super(R.layout.item_plant_bean_rank_list);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((UserInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.user.UserInfo p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        int v0 = p0.getAdapterPosition();
        if ((v0 + 1) != 1) {
            if ((v0 + 1) != 2) {
                if ((v0 + 1) != 3) {
                } else {
                }
                long v4 = p1.getTol();
                String v4 = String.valueOf(v4, v5);
                p0.setText(R.id.tv_gold, v4);
                String v5 = p1.getNick();
                p0.setText(R.id.tv_gift_name, v5);
                int v4 = p0.getAdapterPosition();
                if (v4 < 3) {
                } else {
                }
                p0.setVisible(R.id.iv_rank, 0);
                p0.setImageResource(R.id.iv_rank, R.mipmap.ic_plant_bean_rank_second);
                int v2 = p0.getAdapterPosition();
                if (v2 >= 3) {
                } else {
                }
                p0.setGone(R.id.tv_rank, 0);
                String v0 = String.valueOf((v0 + 1));
                p0.setText(R.id.tv_rank, v0);
                View v0 = p0.getView(R.id.civ_avatar);
                String v7 = p1.getAvatar();
                int v10 = p1.getGender();
                h.h(((ImageView) v0), v7, 1, 0, v10, 4, 0);
                View v0 = p0.getView(R.id.iv_user_level);
                View p0 = p0.getView(R.id.iv_exper_level);
                String v2 = p1.getVideoRoomExperLevelPic();
                if (v2 != 0) {
                    int v2 = v2.length();
                    if (v2 == 0) {
                    } else {
                    } else {
                    }
                    if (1 != 0) {
                        c.i(((RecycledImageView) v0));
                        ((RecycledImageView) v0).setImageDrawable(0);
                    } else {
                        String v2 = p1.getVideoRoomExperLevelPic();
                        h.n(((RecycledImageView) v0), v2);
                        c.n(((RecycledImageView) v0));
                    }
                    String v0 = p1.getExperLevelPic();
                    if (v0 != 0) {
                        int v0 = v0.length();
                        if (v0 == 0) {
                        } else {
                        }
                    }
                    if (0 != 0) {
                        ((RecycledImageView) p0).setImageDrawable(0);
                        c.i(((RecycledImageView) p0));
                    } else {
                        String p1 = p1.getExperLevelPic();
                        h.n(((RecycledImageView) p0), p1);
                        c.n(((RecycledImageView) p0));
                    }
                }
            }
        }
    }

}