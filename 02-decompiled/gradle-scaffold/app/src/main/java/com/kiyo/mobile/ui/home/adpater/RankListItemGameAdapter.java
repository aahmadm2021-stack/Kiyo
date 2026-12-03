package com.kiyo.mobile.ui.home.adpater;

import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.kiyo.mobile.ui.widget.UserSexView;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.xchat_core.bean.rank.RankItemInfo;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/rank/RankItemInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class RankListItemGameAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public RankListItemGameAdapter() {
        super(R.layout.fragment_rank_contribute_game_list_group_item_game);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((RankItemInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.rank.RankItemInfo p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        String v1 = p1.getNick();
        p0.setText(R.id.tv_nick, v1);
        double v0 = p1.getTotalNum();
        StringBuilder v2 = new StringBuilder();
        v2.append(((long) v0), v1);
        v2.append(" ");
        String v0 = v2.toString();
        p0.setText(R.id.tv_gold_number, v0);
        int v0 = p0.getAdapterPosition();
        if (v0 <= 2) {
        } else {
        }
        p0.setGone(R.id.iv_headwear, 0);
        int v0 = p0.getAdapterPosition();
        if (v0 == 0) {
        } else {
            int v0 = p0.getAdapterPosition();
            if (v0 == 1) {
            } else {
            }
        }
        p0.setImageResource(R.id.iv_headwear, R.mipmap.ic_rank_game_list_head_wear_level3);
        View v0 = p0.getView(R.id.iv_gender);
        int v1 = p1.getGender();
        int v2 = p1.getAge();
        ((UserSexView) v0).k(v1, v2);
        View v0 = p0.getView(R.id.iv_national_flag);
        String v1 = p1.getCountryIcon();
        f.e(((AppCompatImageView) v0), v1);
        View v0 = p0.getView(R.id.iv_medal);
        String v1 = p1.getVideoRoomExperLevelPic();
        f.c(((ImageView) v0), v1);
        View p0 = p0.getView(R.id.iv_avatar);
        String v1 = p1.getAvatar();
        int v4 = p1.getGender();
        h.h(((ImageView) p0), v1, 1, 0, v4, 4, 0);
    }

}