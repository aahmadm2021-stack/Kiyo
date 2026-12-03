package com.kiyo.mobile.room.avroom.adapter.func;

import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.kiyo.mobile.ui.home.widget.DynamicView;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.ext.c;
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
public final class RoomHourRankListAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public RoomHourRankListAdapter() {
        super(R.layout.layout_room_hour_list_item);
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
            p0.setText(R.id.tv_rank, v0);
            int v0 = p0.getAdapterPosition();
            int v0 = this.h((v0 + 1));
            p0.setTextColor(R.id.tv_rank, v0);
            String v2 = p1.getNick();
            p0.setText(R.id.tv_nick, v2);
            int v0 = p0.getAdapterPosition();
            if (v0 != 0) {
            } else {
            }
            p0.setGone(R.id.tv_number, 0);
            double v4 = p1.getDistance();
            String v0 = StringUtils.transformToK(v4, v5);
            p0.setText(R.id.tv_number, v0);
            int v0 = p0.getAdapterPosition();
            if (v0 >= 0) {
                if (v0 < 3) {
                } else {
                }
                p0.setGone(R.id.iv_rank_headwear, 0);
                int v0 = p0.getAdapterPosition();
                int v0 = this.g(v0);
                p0.setImageResource(R.id.iv_rank_headwear, v0);
                int v0 = p1.getGender();
                if (1 <= v0) {
                    if (v0 < 3) {
                    } else {
                    }
                    if (0 != 0) {
                        int v0 = p1.getGender();
                        if (v0 == 1) {
                        } else {
                        }
                        p0.setImageResource(R.id.iv_gender, 0);
                        View v0 = p0.getView(R.id.dv_onLive);
                        boolean v4 = p1.isRoomOpenFlag();
                        ((DynamicView) v0).setupDynamicView(v4);
                        View v0 = p0.getView(R.id.iv_avatar);
                        String v4 = p1.getAvatar();
                        int v6 = p1.getGender();
                        h.g(((ImageView) v0), v4, 1, 100, v6);
                        View v0 = p0.getView(R.id.iv_medal);
                        String v4 = p1.getVideoRoomExperLevelPic();
                        boolean v4 = StringUtils.isNotEmpty(v4);
                        if (v4 == 0) {
                            String v4 = p1.getCharmLevelPic();
                            boolean v4 = StringUtils.isNotEmpty(v4);
                            if (v4 != 0) {
                            } else {
                                c.i(((RecycledImageView) v0));
                                ((RecycledImageView) v0).setImageDrawable(0);
                            } else {
                                ((RecycledImageView) v0).setVisibility(0);
                                String v4 = p1.getVideoRoomExperLevelPic();
                                boolean v4 = StringUtils.isNotEmpty(v4);
                                if (v4 != 0) {
                                String v4 = p1.getVideoRoomExperLevelPic();
                                h.n(((RecycledImageView) v0), v4);
                                } else {
                                String v4 = p1.getCharmLevelPic();
                                h.n(((RecycledImageView) v0), v4);
                                }
                            }
                            View v0 = p0.getView(R.id.iv_headwear);
                            int p0 = p0.getAdapterPosition();
                            if (p0 >= 0) {
                                if (p0 < 3) {
                                } else {
                                }
                                if (0 != 0) {
                                String p0 = p1.getHeadwearUrl();
                                f.a(((RecycledImageView) v0), p0, 0);
                                } else {
                                String p0 = p1.getHeadwearUrl();
                                f.a(((RecycledImageView) v0), p0, 1);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void j(com.chad.library.adapter.base.BaseViewHolder p0) {
        t.f(p0, "holder");
        this.onViewDetachedFromWindow(p0);
        int v0 = p0.getAdapterPosition();
        List v1 = this.getData();
        t.c(v1);
        boolean v2 = ((Collection) v1).isEmpty();
        if ((v2 ^ 1) != 0) {
            if (v0 >= 3) {
                int v2 = v1.size();
                if (v0 < v2) {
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

    public void onViewAttachedToWindow(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        this.onViewAttachedToWindow(((BaseViewHolder) p0));
    }

    public void onViewAttachedToWindow(com.chad.library.adapter.base.BaseViewHolder p0) {
        t.f(p0, "holder");
        this.onViewAttachedToWindow(p0);
        int v0 = p0.getAdapterPosition();
        List v1 = this.getData();
        t.c(v1);
        boolean v2 = ((Collection) v1).isEmpty();
        if ((v2 ^ 1) != 0) {
            if (v0 >= 3) {
                int v2 = v1.size();
                if (v0 < v2) {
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

    public void onViewDetachedFromWindow(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        this.j(((BaseViewHolder) p0));
    }

}