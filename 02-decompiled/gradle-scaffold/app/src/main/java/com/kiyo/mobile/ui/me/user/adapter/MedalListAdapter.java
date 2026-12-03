package com.kiyo.mobile.ui.me.user.adapter;

import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.bean.user.MedalInfo;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import h9.h;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/user/MedalInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class MedalListAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    private boolean a;
    private java.util.List b;
    private final kotlin.f c;

    public MedalListAdapter() {
        super(R.layout.fragment_medal_list_item);
        f v0 = g.a(LazyThreadSafetyMode.NONE, MedalListAdapter$_grayColorFilter$2.INSTANCE);
        this.c = v0;
    }

    private final boolean g(com.tongdaxing.xchat_core.bean.user.MedalInfo p0) {
        if (((Collection) this.b) != 0) {
            boolean v0 = ((Collection) this.b).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                return 0;
            }
            t.c(this.b);
            Iterator v0 = this.b.iterator();
            boolean v3 = v0.hasNext();
            if (v3 != 0) {
                Object v3 = v0.next();
                int v3 = ((MedalInfo) v3).getId();
                int v4 = p0.getId();
                if (v3 != v4) { /* -> :cond_1e */ }
            } else {
            }
            return 0;
        }
    }

    private final android.graphics.ColorMatrixColorFilter i() {
        Object v0 = this.c.getValue();
        return ((ColorMatrixColorFilter) v0);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.h(p0, ((MedalInfo) p1));
    }

    protected void h(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.user.MedalInfo p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        boolean v0 = this.g(p1);
        String v2 = p1.getName();
        p0.setText(R.id.tv_medal_name, v2);
        long v1 = p1.getGetTime();
        Long v1 = Long.valueOf(v1, v2);
        long v2 = v1.longValue();
        if (Double.compare(v2, 0) > 0) {
        } else {
        }
        if (0 != 0) {
        } else {
        }
        if (0 != 0) {
            long v1 = 0.longValue();
            String v1 = TimeUtils.getDateTimeString(v1, 0, "yyyy.MM.dd");
            p0.setText(R.id.tv_medal_time, v1);
        }
        View v1 = p0.getView(R.id.iv_medal);
        int v2 = p1.getType();
        if (v2 == 1) {
            boolean v2 = p1.isHave();
            if (v2 == 0) {
                ColorMatrixColorFilter v2 = this.i();
                ((AppCompatImageView) v1).setColorFilter(v2);
            } else {
                ((AppCompatImageView) v1).setColorFilter(0);
            }
            String v2 = p1.getVggUrl();
            if (v2 != 0) {
                int v2 = v2.length();
                if (v2 == 0) {
                } else {
                } else {
                }
                if (1 == 0) {
                    int v2 = p1.getType();
                    if (v2 == 1) {
                        boolean v2 = p1.isHave();
                        if (v2 == 0) {
                        } else {
                            c.i(((AppCompatImageView) v1));
                        } else {
                            c.n(((AppCompatImageView) v1));
                            String p1 = p1.getUrl();
                            h.P(((AppCompatImageView) v1), p1, 0, 2, 0);
                        }
                        View p0 = p0.getView(R.id.view_background);
                        if (this.a != 0) {
                            if (v0 != 0) {
                            }
                        }
                        c.o(p0, 1);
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

    public final void k(boolean p0) {
        this.a = p0;
        int v0 = this.getItemCount();
        this.notifyItemRangeChanged(0, v0);
    }

    public final void l(java.util.List p0) {
        this.b = p0;
        int v0 = this.getItemCount();
        this.notifyItemRangeChanged(0, v0);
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
        this.j(((BaseViewHolder) p0));
    }

}