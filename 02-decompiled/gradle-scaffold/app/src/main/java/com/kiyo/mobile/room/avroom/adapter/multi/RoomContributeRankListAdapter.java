package com.kiyo.mobile.room.avroom.adapter.multi;

import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.kiyo.mobile.ui.home.widget.DynamicView;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.bean.rank.RankItemInfo;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/rank/RankItemInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class RoomContributeRankListAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public RoomContributeRankListAdapter() {
        super(R.layout.layout_room_contribute_list_item);
    }

    private final int g(int p0) {
        if (p0 != 0) {
            if (p0 != 1) {
                if (p0 != 2) {
                } else {
                }
                return R.mipmap.ic_room_hour_rank_first;
            }
        }
    }

    private final int h(int p0) {
        if (p0 != 1) {
            if (p0 != 2) {
                if (p0 != 3) {
                    int p0 = Color.parseColor("#656C7D");
                } else {
                    int p0 = Color.parseColor("#EB9F20");
                    int p0 = Color.parseColor("#9ECBFD");
                    int p0 = Color.parseColor("#FCD43A");
                }
                return p0;
            }
        }
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.i(p0, ((RankItemInfo) p1));
    }

    protected void i(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.rank.RankItemInfo p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            int v0 = p0.getAdapterPosition();
            String v0 = String.valueOf((v0 + 1));
            BaseViewHolder v0 = p0.setText(R.id.tv_rank, v0);
            int v3 = p0.getAdapterPosition();
            int v3 = this.h((v3 + 1));
            BaseViewHolder v0 = v0.setTextColor(R.id.tv_rank, v3);
            String v3 = p1.getNick();
            BaseViewHolder v0 = v0.setText(R.id.tv_nick, v3);
            double v2 = p1.getTotalNum();
            String v2 = StringUtils.transformToK(v2, v3);
            BaseViewHolder v0 = v0.setText(R.id.tv_number, v2);
            int v2 = p0.getAdapterPosition();
            if (v2 >= 0) {
                if (v2 < 3) {
                } else {
                }
                BaseViewHolder v0 = v0.setGone(R.id.iv_headwear, 0);
                int v2 = p0.getAdapterPosition();
                int v2 = this.g(v2);
                BaseViewHolder v0 = v0.setImageResource(R.id.iv_headwear, v2);
                int v2 = p1.getGender();
                if (1 <= v2) {
                    if (v2 < 3) {
                    } else {
                    }
                    if (0 != 0) {
                        int v2 = p1.getGender();
                        if (v2 == 1) {
                        } else {
                        }
                        v0.setImageResource(R.id.iv_gender, 0);
                        View v0 = p0.getView(R.id.dv_onLive);
                        boolean v2 = p1.isRoomOpenFlag();
                        ((DynamicView) v0).setupDynamicView(v2);
                        View v0 = p0.getView(R.id.iv_avatar);
                        String v2 = p1.getAvatar();
                        int v5 = p1.getGender();
                        h.g(((ImageView) v0), v2, 1, 100, v5);
                        View p0 = p0.getView(R.id.iv_medal);
                        String v0 = p1.getVideoRoomExperLevelPic();
                        boolean v0 = StringUtils.isNotEmpty(v0);
                        if (v0 == 0) {
                            String v0 = p1.getCharmLevelPic();
                            boolean v0 = StringUtils.isNotEmpty(v0);
                            if (v0 != 0) {
                            } else {
                                c.i(((AppCompatImageView) p0));
                                ((AppCompatImageView) p0).setImageDrawable(0);
                            } else {
                                ((AppCompatImageView) p0).setVisibility(0);
                                String v0 = 0.getVideoRoomExperLevelPic();
                                boolean v0 = StringUtils.isNotEmpty(v0);
                                if (v0 != 0) {
                                String p1 = 0.getVideoRoomExperLevelPic();
                                h.n(((AppCompatImageView) p0), p1);
                                } else {
                                String p1 = p1.getCharmLevelPic();
                                h.n(((AppCompatImageView) p0), p1);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

}