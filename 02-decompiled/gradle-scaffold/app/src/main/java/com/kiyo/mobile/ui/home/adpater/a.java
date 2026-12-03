package com.kiyo.mobile.ui.home.adpater;

import aa.d;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.ImageView;
import com.kiyo.mobile.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.xchat_core.bean.home.BannerInfo;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.zhpan.bannerview.a;
import ea.a;
import h9.h;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class a extends com.zhpan.bannerview.a {
    public a() {
        super();
    }

    public void f(aa.d p0, Object p1, int p2, int p3) {
        this.o(p0, ((BannerInfo) p1), p2, p3);
    }

    public int getLayoutId(int p0) {
        return R.layout.banner_page_item;
    }

    protected void o(aa.d p0, com.tongdaxing.xchat_core.bean.home.BannerInfo p1, int p2, int p3) {
        if (p1 != 0) {
            if (p0 == 0) {
            } else {
                String p2 = p1.getVggUrl();
                if (p2 != 0) {
                    int p2 = p2.length();
                    if (p2 == 0) {
                    } else {
                    } else {
                    }
                    if (1 != 0) {
                        Resources p2 = Resources.getSystem();
                        DisplayMetrics p2 = p2.getDisplayMetrics();
                        View v3 = p0.b(R.id.iv_banner_view);
                        String p1 = p1.getBannerPic();
                        h.H(((ImageView) v3), p1, R.dimen.dp_6, ((int) (((float) 343) * p2.density)), ((int) (((float) 106) * p2.density)));
                        p0.c(R.id.iv_banner_view, 0);
                        p0.c(R.id.iv_banner_svga, 8);
                    } else {
                        p0.c(R.id.iv_banner_view, 8);
                        p0.c(R.id.iv_banner_svga, 0);
                    }
                }
            }
        }
    }

    public void onViewAttachedToWindow(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        this.p(((d) p0));
    }

    public void onViewDetachedFromWindow(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        this.q(((d) p0));
    }

    public void p(aa.d p0) {
        t.f(p0, "holder");
        this.onViewAttachedToWindow(p0);
        int v0 = p0.getAdapterPosition();
        int v1 = this.a.size();
        int v0 = a.c(v0, v1);
        Object v0 = this.a.get(v0);
        if (((BannerInfo) v0) != 0) {
            View p0 = p0.b(R.id.iv_banner_svga);
            String p0 = ((BannerInfo) v0).getVggUrl();
            if (p0 != 0) {
                int p0 = p0.length();
                if (p0 == 0) {
                } else {
                } else {
                }
                if (1 == 0) {
                    List v2 = ((BannerInfo) v0).getBannerCustomize();
                    String v3 = ((BannerInfo) v0).getVggUrl();
                    SVGAExtKt.loadValueWithDynamic$default(((SVGAImageView) p0), v2, v3, 1, 0, 8, 0);
                } else {
                    String p0 = ((BannerInfo) v0).getVggUrl();
                    SVGAExtKt.loadByListValue(((SVGAImageView) p0), p0, v2);
                }
            }
        }
    }

    public void q(aa.d p0) {
        t.f(p0, "holder");
        this.onViewDetachedFromWindow(p0);
        int v0 = p0.getAdapterPosition();
        int v1 = this.a.size();
        int v0 = a.c(v0, v1);
        Object v0 = this.a.get(v0);
        if (((BannerInfo) v0) != 0) {
            String v0 = ((BannerInfo) v0).getVggUrl();
            if (v0 != 0) {
                int v0 = v0.length();
                if (v0 == 0) {
                } else {
                } else {
                }
                if (1 == 0) {
                    View p0 = p0.b(R.id.iv_banner_svga);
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