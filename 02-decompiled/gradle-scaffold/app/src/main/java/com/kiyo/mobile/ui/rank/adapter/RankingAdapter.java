package com.kiyo.mobile.ui.rank.adapter;

import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.xchat_core.bean.RankingItemInfo;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import h9.h;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/RankingItemInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class RankingAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    private final int a;

    public RankingAdapter(int p0) {
        super(R.layout.item_chat_ranking_list);
        this.a = p0;
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((RankingItemInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.RankingItemInfo p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            int v0 = p0.getAdapterPosition();
            String v0 = String.valueOf((v0 + 1));
            p0.setText(R.id.ranking_number, v0);
            String v2 = p1.getDiamondSum();
            p0.setText(R.id.number, v2);
            String v2 = p1.getNick();
            p0.setText(R.id.nickname, v2);
            int v0 = p1.getGender();
            if (v0 == 1) {
            } else {
            }
            p0.setImageResource(R.id.gender, R.mipmap.ic_ranking_female);
            View v0 = p0.getView(R.id.avatar);
            String v3 = p1.getAvatar();
            int v6 = p1.getGender();
            h.h(((ImageView) v0), v3, 1, 0, v6, 4, 0);
            View v0 = p0.getView(R.id.iv_headwear);
            String v2 = p1.getHeadwear_url();
            String v3 = p1.getHeadwearVggUrl();
            boolean v3 = StringUtils.isEmpty(v3);
            f.a(((AppCompatImageView) v0), v2, v3);
            if (this.a != 1) {
                if (this.a != 2) {
                } else {
                    View p0 = p0.getView(R.id.iv_user_level);
                    String v0 = p1.getVideoRoomExperLevelPic();
                    boolean v0 = StringUtils.isNotEmpty(v0);
                    if (v0 != 0) {
                        String p1 = p1.getVideoRoomExperLevelPic();
                        h.n(((AppCompatImageView) p0), p1);
                        ((AppCompatImageView) p0).setVisibility(0);
                    } else {
                        c.i(((AppCompatImageView) p0));
                        ((AppCompatImageView) p0).setImageDrawable(0);
                        View p0 = ((AppCompatImageView) p0).getView(R.id.iv_charm_level);
                        String v0 = p1.getCharmLevelPic();
                        boolean v0 = StringUtils.isNotEmpty(v0);
                        if (v0 != 0) {
                            String p1 = p1.getCharmLevelPic();
                            h.n(((AppCompatImageView) p0), p1);
                            ((AppCompatImageView) p0).setVisibility(0);
                        } else {
                            c.i(((AppCompatImageView) p0));
                            ((AppCompatImageView) p0).setImageDrawable(0);
                        }
                    }
                }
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
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object v0 = 0.get(v0);
                    if (((RankingItemInfo) v0) != 0) {
                        View p0 = p0.getView(R.id.svga_wear);
                        if (((SVGAImageView) p0) != 0) {
                            t.c(((SVGAImageView) p0));
                            SVGAExtKt.loadByListValue(((SVGAImageView) p0), "", 0);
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
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object v0 = 0.get(v0);
                    if (((RankingItemInfo) v0) != 0) {
                        View p0 = p0.getView(R.id.svga_wear);
                        String p0 = ((RankingItemInfo) v0).getHeadwearVggUrl();
                        boolean p0 = StringUtils.isNotEmpty(p0);
                        if (p0 != 0) {
                            List v6 = ((RankingItemInfo) v0).getHeadwearCustomize();
                            String p0 = ((RankingItemInfo) v0).getHeadwearVggUrl();
                            String v7 = DESUtils.DESAndBase64DecryptByCar(p0);
                            SVGAExtKt.loadValueWithDynamic$default(((SVGAImageView) p0), v6, v7, 1, 0, 8, 0);
                        } else {
                            String p0 = ((RankingItemInfo) v0).getHeadwearVggUrl();
                            SVGAExtKt.loadByListValue(((SVGAImageView) p0), p0, 0);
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