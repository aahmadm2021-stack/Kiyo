package com.kiyo.mobile.ui.rank.adapter;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.rank.RoomRankInfo;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import h9.h;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter<Lcom/tongdaxing/xchat_core/bean/rank/RoomRankInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class VideoRankListAdapter extends com.chad.library.adapter.base.BaseMultiItemQuickAdapter {
    private final kotlin.f a;
    private final kotlin.f b;

    public VideoRankListAdapter() {
        super(0);
        VideoRankListAdapter$icRankingMale$2 v0 = new VideoRankListAdapter$icRankingMale$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.a = v0;
        VideoRankListAdapter$icRankingFemale$2 v0 = new VideoRankListAdapter$icRankingFemale$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.b = v0;
        this.addItemType(0, R.layout.fragment_video_rank_list_item);
        this.addItemType(1, R.layout.fragment_video_rank_list_header);
    }

    public static final android.content.Context g(com.kiyo.mobile.ui.rank.adapter.VideoRankListAdapter p0) {
        return p0.mContext;
    }

    private final android.graphics.drawable.Drawable i() {
        Object v0 = this.b.getValue();
        return ((Drawable) v0);
    }

    private final android.graphics.drawable.Drawable j() {
        Object v0 = this.a.getValue();
        return ((Drawable) v0);
    }

    private final void l(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.rank.RoomRankInfo p1) {
        List p1 = p1.getTopList();
        if (p1 != 0) {
            boolean v0 = ((Collection) p1).isEmpty();
            if ((v0 ^ 1) != 0) {
            } else {
            }
            if (0 != 0) {
                int v0 = 0.size();
                if (v0 >= 2) {
                } else {
                }
                p0.setGone(R.id.group_second, 0);
                int v0 = 0.size();
                if (v0 >= 3) {
                } else {
                }
                p0.setGone(R.id.group_third, 0);
                int[] v0 = new int[]{R.id.iv_first_headwear, R.id.iv_second_headwear, R.id.iv_third_headwear};
                p0.addOnClickListener(v0);
                Iterator p1 = 0.iterator();
                boolean v0 = p1.hasNext();
                if (v0 != 0) {
                    Object v2 = p1.next();
                    if (0 != 0) {
                        if (0 != 1) {
                            View v3 = p0.getView(R.id.item_header_third_avatar_civ);
                            t.e(v3, "getView(...)");
                            View v3 = p0.getView(R.id.item_header_third_gender);
                            t.e(v3, "getView(...)");
                            View v3 = p0.getView(R.id.item_header_third_name_tv);
                            t.e(v3, "getView(...)");
                            View v3 = p0.getView(R.id.item_header_third_user_level_view);
                            t.e(v3, "getView(...)");
                            View v3 = p0.getView(R.id.item_header_third_num_tv);
                            t.e(v3, "getView(...)");
                            this.n(((RecycledImageView) v3), ((AppCompatImageView) v3), ((AppCompatTextView) v3), ((RecycledImageView) v3), ((DrawableTextView) v3), ((RoomRankInfo) v2));
                        } else {
                            View v3 = p0.getView(R.id.item_header_second_avatar_civ);
                            t.e(v3, "getView(...)");
                            View v3 = p0.getView(R.id.item_header_second_gender);
                            t.e(v3, "getView(...)");
                            View v3 = p0.getView(R.id.item_header_second_name_tv);
                            t.e(v3, "getView(...)");
                            View v3 = p0.getView(R.id.item_header_second_user_level_view);
                            t.e(v3, "getView(...)");
                            View v3 = p0.getView(R.id.item_header_second_num_tv);
                            t.e(v3, "getView(...)");
                            this.n(((RecycledImageView) v3), ((AppCompatImageView) v3), ((AppCompatTextView) v3), ((RecycledImageView) v3), ((DrawableTextView) v3), ((RoomRankInfo) v2));
                            View v3 = p0.getView(R.id.item_header_first_avatar_civ);
                            t.e(v3, "getView(...)");
                            View v3 = p0.getView(R.id.item_header_first_gender);
                            t.e(v3, "getView(...)");
                            View v3 = p0.getView(R.id.item_header_first_name_tv);
                            t.e(v3, "getView(...)");
                            View v3 = p0.getView(R.id.item_header_first_user_level_view);
                            t.e(v3, "getView(...)");
                            View v3 = p0.getView(R.id.item_header_first_num_tv);
                            t.e(v3, "getView(...)");
                            this.n(((RecycledImageView) v3), ((AppCompatImageView) v3), ((AppCompatTextView) v3), ((RecycledImageView) v3), ((DrawableTextView) v3), ((RoomRankInfo) v2));
                        }
                        // loop back -> :goto_4a
                    }
                }
            }
        }
    }

    private final void m(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.rank.RoomRankInfo p1) {
        int v0 = p0.getAdapterPosition();
        String v0 = String.valueOf((v0 + 3));
        p0.setText(R.id.ranking_number, v0);
        int v0 = p1.getGender();
        if (v0 == 2) {
            Drawable v0 = this.i();
        } else {
            Drawable v0 = this.j();
        }
        p0.setImageDrawable(R.id.gender, v0);
        String v1 = p1.getDiamondSum();
        p0.setText(R.id.number, v1);
        String v1 = p1.getNick();
        p0.setText(R.id.nickname, v1);
        View v0 = p0.getView(R.id.iv_user_level);
        String v1 = p1.getVideoRoomExperLevelPic();
        f.c(((ImageView) v0), v1);
        View v0 = p0.getView(R.id.avatar);
        String v2 = p1.getAvatar();
        int v5 = p1.getGender();
        h.h(((ImageView) v0), v2, 1, 0, v5, 4, 0);
        View p0 = p0.getView(R.id.iv_headwear);
        String v0 = p1.getHeadwearUrl();
        String p1 = p1.getHeadwearVggUrl();
        boolean p1 = StringUtils.isEmpty(p1);
        f.a(((AppCompatImageView) p0), v0, p1);
    }

    private final void n(com.tongdaxing.erban.libcommon.widget.image.RecycledImageView p0, androidx.appcompat.widget.AppCompatImageView p1, androidx.appcompat.widget.AppCompatTextView p2, com.tongdaxing.erban.libcommon.widget.image.RecycledImageView p3, com.juxiao.androidx.widget.DrawableTextView p4, com.tongdaxing.xchat_core.bean.rank.RoomRankInfo p5) {
        if (p5 != 0) {
            String v0 = p5.getNick();
            p2.setText(v0);
            String v2 = p5.getAvatar();
            int v5 = p5.getGender();
            h.h(p0, v2, 1, 0, v5, 4, 0);
            String p0 = p5.getVideoRoomExperLevelPic();
            boolean p0 = StringUtils.isNotEmpty(p0);
            if (p0 != 0) {
                String p0 = p5.getVideoRoomExperLevelPic();
                h.n(p3, p0);
                p3.setVisibility(0);
            } else {
                c.i(p3);
                p3.setImageDrawable(0);
            }
            String p0 = p5.getDiamondSum();
            p4.setText(p0);
            int p0 = p5.getGender();
            if (p0 == 2) {
                Drawable p0 = this.i();
            } else {
                Drawable p0 = this.j();
            }
            p1.setImageDrawable(p0);
        }
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.h(p0, ((RoomRankInfo) p1));
    }

    protected void h(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.rank.RoomRankInfo p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            int v0 = p1.getItemType();
            if (v0 != 0) {
                if (v0 != 1) {
                } else {
                    this.l(p0, p1);
                    this.m(p0, p1);
                }
            }
        }
    }

    public void k(com.chad.library.adapter.base.BaseViewHolder p0) {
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
                        if (((RoomRankInfo) v0) != 0) {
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
                        if (((RoomRankInfo) v0) != 0) {
                            View p0 = p0.getView(R.id.svga_wear);
                            String p0 = ((RoomRankInfo) v0).getHeadwearVggUrl();
                            boolean p0 = StringUtils.isNotEmpty(p0);
                            if (p0 != 0) {
                                List v6 = ((RoomRankInfo) v0).getHeadwearCustomize();
                                String p0 = ((RoomRankInfo) v0).getHeadwearVggUrl();
                                String v7 = DESUtils.DESAndBase64DecryptByCar(p0);
                                SVGAExtKt.loadValueWithDynamic$default(((SVGAImageView) p0), v6, v7, 1, 0, 8, 0);
                            } else {
                                String p0 = ((RoomRankInfo) v0).getHeadwearVggUrl();
                                SVGAExtKt.loadByListValue(((SVGAImageView) p0), p0, 0);
                            }
                        }
                    }
                }
            }
        }
    }

    public void onViewDetachedFromWindow(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        this.k(((BaseViewHolder) p0));
    }

}