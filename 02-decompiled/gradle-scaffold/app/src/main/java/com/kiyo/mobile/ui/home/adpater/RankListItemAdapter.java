package com.kiyo.mobile.ui.home.adpater;

import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.kiyo.mobile.ui.home.widget.DynamicView;
import com.kiyo.mobile.ui.widget.PrettyIDView;
import com.kiyo.mobile.ui.widget.UserSexView;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.rank.RankItemInfo;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import h9.h;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/rank/RankItemInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public class RankListItemAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    private int a;

    public RankListItemAdapter(int p0, int p1) {
        super(p1);
        this.a = p0;
    }

    public RankListItemAdapter(int p0, int p1, int p2, kotlin.jvm.internal.o p3) {
        if ((p2 & 2) != 0) {
        }
        super(p0, R.layout.fragment_layout_rank_list_item);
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
        View v0 = p0.getView(R.id.tv_id);
        long v1 = p1.getErbanNo();
        Long v1 = Long.valueOf(v1, v2);
        boolean v2 = p1.isHasPrettyErbanNo();
        int v3 = p1.getNoLevel();
        Integer v3 = Integer.valueOf(v3);
        ((PrettyIDView) v0).h(v1, v2, v3);
        int v0 = p0.getAdapterPosition();
        String v0 = String.valueOf((v0 + 4));
        p0.setText(R.id.tv_position, v0);
        View v0 = p0.getView(R.id.iv_gender);
        int v1 = p1.getGender();
        int v2 = p1.getAge();
        ((UserSexView) v0).k(v1, v2);
        double v0 = p1.getDistance();
        String v0 = StringUtils.transformToK(v0, v1);
        p0.setText(R.id.tv_number, v0);
        View v0 = p0.getView(R.id.iv_avatar);
        String v2 = p1.getAvatar();
        int v5 = p1.getGender();
        h.h(((ImageView) v0), v2, 1, 0, v5, 4, 0);
        View v0 = p0.getView(R.id.dv_onLive);
        boolean v1 = p1.isRoomOpenFlag();
        ((DynamicView) v0).setupDynamicView(v1);
        View v0 = p0.getView(R.id.iv_medal);
        if (this.a != 1) {
            if (this.a != 2) {
                if (this.a != 12) {
                    f.c(((RecycledImageView) v0), "");
                } else {
                    String v1 = p1.getVideoRoomExperLevelPic();
                    f.c(((RecycledImageView) v0), v1);
                    String v1 = p1.getVideoRoomExperLevelPic();
                    f.c(((RecycledImageView) v0), v1);
                    String v1 = p1.getCharmLevelPic();
                    f.c(((RecycledImageView) v0), v1);
                }
                View v0 = p0.getView(R.id.iv_headwear);
                String v1 = p1.getHeadwearUrl();
                String v2 = p1.getHeadwearVggUrl();
                boolean v2 = StringUtils.isEmpty(v2);
                f.a(((AppCompatImageView) v0), v1, v2);
                View p0 = p0.getView(R.id.iv_national_flag);
                String p1 = p1.getCountryIcon();
                f.e(((AppCompatImageView) p0), p1);
            }
        }
    }

    public void h(com.chad.library.adapter.base.BaseViewHolder p0) {
        t.f(p0, "helper");
        this.onViewDetachedFromWindow(p0);
        int v0 = p0.getAdapterPosition();
        List v1 = this.getData();
        t.c(v1);
        boolean v2 = ((Collection) v1).isEmpty();
        if ((v2 ^ 1) != 0) {
            if (v0 >= 0) {
                int v2 = v1.size();
                if (v0 < v2) {
                    int v2 = this.getItemViewType(v0);
                    if (v2 == 0) {
                    } else {
                    }
                    if (0 != 0) {
                    } else {
                    }
                    if (0 != 0) {
                        Object v0 = 0.get(v0);
                        if (((RankItemInfo) v0) != 0) {
                            View p0 = p0.getView(R.id.svga_wear);
                            if (((SVGAImageView) p0) != 0) {
                                t.c(((SVGAImageView) p0));
                                SVGAExtKt.loadByListValue(((SVGAImageView) p0), 0, 0);
                                ((SVGAImageView) p0).k();
                                ((SVGAImageView) p0).B();
                                ((SVGAImageView) p0).clearAnimation();
                                ((SVGAImageView) p0).setVideoItem(0);
                            }
                        }
                    }
                }
            }
        }
    }

    public void onViewAttachedToWindow(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        this.onViewAttachedToWindow(((BaseViewHolder) p0));
    }

    public void onViewAttachedToWindow(com.chad.library.adapter.base.BaseViewHolder p0) {
        t.f(p0, "helper");
        this.onViewAttachedToWindow(p0);
        int v0 = p0.getAdapterPosition();
        List v1 = this.getData();
        t.c(v1);
        boolean v2 = ((Collection) v1).isEmpty();
        if ((v2 ^ 1) != 0) {
            if (v0 >= 0) {
                int v2 = v1.size();
                if (v0 < v2) {
                    int v2 = this.getItemViewType(v0);
                    if (v2 == 0) {
                    } else {
                    }
                    if (0 != 0) {
                    } else {
                    }
                    if (0 != 0) {
                        Object v0 = 0.get(v0);
                        if (((RankItemInfo) v0) != 0) {
                            View p0 = p0.getView(R.id.svga_wear);
                            String p0 = ((RankItemInfo) v0).getHeadwearVggUrl();
                            boolean p0 = StringUtils.isNotEmpty(p0);
                            if (p0 != 0) {
                                List v6 = ((RankItemInfo) v0).getHeadwearCustomize();
                                String p0 = ((RankItemInfo) v0).getHeadwearVggUrl();
                                String v7 = DESUtils.DESAndBase64DecryptByCar(p0);
                                SVGAExtKt.loadValueWithDynamic$default(((SVGAImageView) p0), v6, v7, 1, 0, 8, 0);
                            } else {
                                String p0 = ((RankItemInfo) v0).getHeadwearVggUrl();
                                SVGAExtKt.loadByListValue(((SVGAImageView) p0), p0, 0);
                            }
                        }
                    }
                }
            }
        }
    }

    public void onViewDetachedFromWindow(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        this.h(((BaseViewHolder) p0));
    }

}