package com.kiyo.mobile.ui.me.user.adapter;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.bean.user.MedalInfo;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import h9.h;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/user/MedalInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class MedalWallAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public MedalWallAdapter() {
        super(R.layout.item_user_info_medal_wall_content);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((MedalInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.user.MedalInfo p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        View p0 = p0.getView(R.id.iv_medal);
        String v0 = p1.getVggUrl();
        if (v0 != 0) {
            int v0 = v0.length();
            if (v0 == 0) {
            } else {
            } else {
            }
            if (1 == 0) {
                int v0 = p1.getType();
                if (v0 == 1) {
                    boolean v0 = p1.isHave();
                    if (v0 == 0) {
                    } else {
                        c.i(((AppCompatImageView) p0));
                    } else {
                        c.n(((AppCompatImageView) p0));
                        String p1 = p1.getUrl();
                        h.P(((AppCompatImageView) p0), p1, 0, 2, 0);
                    }
                }
            }
        }
    }

    public void h(com.chad.library.adapter.base.BaseViewHolder p0) {
        t.f(p0, "holder");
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
                    if (((MedalInfo) v0) != 0) {
                        View p0 = p0.getView(R.id.iv_vgg_medal);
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
                    if (((MedalInfo) v0) != 0) {
                        View p0 = p0.getView(R.id.iv_vgg_medal);
                        String p0 = ((MedalInfo) v0).getVggUrl();
                        if (p0 != 0) {
                            int p0 = p0.length();
                            if (p0 == 0) {
                            } else {
                            } else {
                            }
                            if (1 == 0) {
                                int p0 = ((MedalInfo) v0).getType();
                                if (p0 == 1) {
                                boolean p0 = ((MedalInfo) v0).isHave();
                                if (p0 != 0) {
                                List v6 = ((MedalInfo) v0).getMedalCustomize();
                                String v7 = ((MedalInfo) v0).getDecryptVggUrl();
                                SVGAExtKt.loadValueWithDynamic$default(((SVGAImageView) p0), v6, v7, 1, 0, 8, 0);
                                } else {
                                String p0 = ((MedalInfo) v0).getVggUrl();
                                SVGAExtKt.loadByListValue(((SVGAImageView) p0), p0, 0);
                                }
                                }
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