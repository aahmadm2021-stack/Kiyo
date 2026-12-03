package com.kiyo.mobile.ui.home.adpater;

import android.text.TextUtils;
import android.view.View;
import com.bumptech.glide.j;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.juxiao.androidx.international.utils.f;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.avroom.other.p;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.ui.widget.HomeItemView;
import com.tongdaxing.xchat_core.bean.home.BannerInfo;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.zhpan.bannerview.BannerViewPager;
import h9.h;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.v;
import z4.b;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter<Lcom/tongdaxing/xchat_core/bean/home/HomeRoom;Lcom/chad/library/adapter/base/BaseViewHolder;>;Lcom/bumptech/glide/g$a;
public final class LiveStreamRecyclerAdapter extends com.chad.library.adapter.base.BaseMultiItemQuickAdapter implements com.bumptech.glide.g$a {
    private final androidx.lifecycle.Lifecycle a;
    private boolean b;
    private final kotlin.f c;

    public LiveStreamRecyclerAdapter(androidx.lifecycle.Lifecycle p0) {
        t.f(p0, "lifeCycle");
        super(0);
        this.a = p0;
        this.setPreLoadNumber(4);
        this.addItemType(1, R.layout.item_home_live_master_banner);
        this.addItemType(0, R.layout.item_home_live_room);
        this.addItemType(3, R.layout.item_home_live_no_data);
        this.addItemType(5, R.layout.item_home_live_network_error);
        k p0 = new k(this);
        this.setSpanSizeLookup(p0);
        f p0 = g.a(LazyThreadSafetyMode.NONE, LiveStreamRecyclerAdapter$bannerViewPagerAdapter$2.INSTANCE);
        this.c = p0;
    }

    public static int g(com.kiyo.mobile.ui.home.adpater.LiveStreamRecyclerAdapter p0, androidx.recyclerview.widget.GridLayoutManager p1, int p2) {
        int p0 = LiveStreamRecyclerAdapter.i(p0, p1, p2);
        return p0;
    }

    public static void h(com.kiyo.mobile.ui.home.adpater.LiveStreamRecyclerAdapter p0, com.zhpan.bannerview.BannerViewPager p1, android.view.View p2, int p3) {
        LiveStreamRecyclerAdapter.n(p0, p1, p2, p3);
    }

    private static final int i(com.kiyo.mobile.ui.home.adpater.LiveStreamRecyclerAdapter p0, androidx.recyclerview.widget.GridLayoutManager p1, int p2) {
        t.f(p0, "this$0");
        int p0 = p0.getItemViewType(p2);
        if (p0 == 0) {
        } else {
        }
        return 2;
    }

    private final com.kiyo.mobile.ui.home.adpater.a k() {
        Object v0 = this.c.getValue();
        return ((a) v0);
    }

    private final void m(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.home.HomeRoom p1) {
        View p0 = p0.getView(R.id.banner_view);
        a v0 = this.k();
        ((BannerViewPager) p0).D(v0);
        j v0 = new j(this, ((BannerViewPager) p0));
        ((BannerViewPager) p0).H(v0);
        t.e(this.mContext, "mContext");
        boolean v0 = f.a(this.mContext);
        ((BannerViewPager) p0).I(v0);
        ((BannerViewPager) p0).G(this.a);
        List p1 = p1.getMasterBanner();
        ((BannerViewPager) p0).g(p1);
    }

    private static final void n(com.kiyo.mobile.ui.home.adpater.LiveStreamRecyclerAdapter p0, com.zhpan.bannerview.BannerViewPager p1, android.view.View p2, int p3) {
        t.f(p0, "this$0");
        List p1 = p1.getData();
        t.e(p1, "getData(...)");
        p0.r(p1, p3);
    }

    private final void o(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.home.HomeRoom p1) {
        return;
    }

    private final void p(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.home.HomeRoom p1) {
        return;
    }

    private final void q(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.home.HomeRoom p1) {
        View v0 = p0.getView(R.id.item_live_item_view);
        String v1 = p1.getAvatar();
        t.e(v1, "getAvatar(...)");
        j v1 = this.l(v1);
        ((HomeItemView) v0).b(p1, v1);
        if (this.b != 0) {
            int p0 = p0.getAdapterPosition();
            ((HomeItemView) v0).setBorder(p0);
        }
    }

    private final void r(java.util.List p0, int p1) {
        boolean v2 = ((Collection) p0).isEmpty();
        if ((v2 ^ 1) != 0) {
            if (p1 >= 0) {
                int v2 = p0.size();
                if (p1 < v2) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object v1 = 0.get(p1);
                    if (((BannerInfo) v1) != 0) {
                        b.c("click_banner");
                        String v2 = ((BannerInfo) v1).getSkipUri();
                        if (v2 != 0) {
                            t.c(v2);
                            int v8 = v2.length();
                            if (v8 > 0) {
                            } else {
                            }
                            if (0 != 0) {
                            } else {
                            }
                            if (0 != 0) {
                                int v3 = ((BannerInfo) v1).getSkipType();
                                if (v3 != 2) {
                                if (v3 != 3) {
                                if (v3 == 5) { /* -> :cond_76 */ }
                                int v3 = ((BannerInfo) v1).getSkipType();
                                StringBuilder v4 = new StringBuilder();
                                v4.append("handleItemBanner -- parsePageClick -- skipType : ");
                                v4.append(v3);
                                String v3 = v4.toString();
                                LogUtil.d(BaseQuickAdapter.TAG, v3);
                                boolean v3 = TextUtils.isDigitsOnly(BaseQuickAdapter.TAG);
                                if (v3 == 0) { /* -> :cond_94 */ }
                                t.e(this.mContext, "mContext");
                                t.c(BaseQuickAdapter.TAG);
                                long v9 = Long.parseLong(BaseQuickAdapter.TAG);
                                p.n(this.mContext, v9, v10, 6, 0, 0, 0, 56, 0);
                                int v3 = ((BannerInfo) v1).getSkipType();
                                String v4 = ((BannerInfo) v1).getSkipUri();
                                StringBuilder v5 = new StringBuilder();
                                v5.append("handleItemBanner -- parsePageClick -- skipType : ");
                                v5.append(v3);
                                v5.append(" ; skipUri : ");
                                v5.append(v4);
                                String v3 = v5.toString();
                                LogUtil.d(BaseQuickAdapter.TAG, v3);
                                } else {
                                t.e(this.mContext, v5);
                                CommonWebViewActivity.x.b(this.mContext, BaseQuickAdapter.TAG);
                                boolean v3 = TextUtils.isDigitsOnly(BaseQuickAdapter.TAG);
                                if (v3 == 0) { /* -> :cond_e0 */ }
                                t.e(this.mContext, v5);
                                t.c(BaseQuickAdapter.TAG);
                                long v9 = Long.parseLong(BaseQuickAdapter.TAG);
                                p.n(this.mContext, v9, v10, 3, 0, 0, 0, 56, 0);
                                int v3 = ((BannerInfo) v1).getSkipType();
                                String v4 = ((BannerInfo) v1).getSkipUri();
                                StringBuilder v5 = new StringBuilder();
                                v5.append("handleItemBanner -- parsePageClick -- skipType : ");
                                v5.append(v3);
                                v5.append(" ; skipUri : ");
                                v5.append(v4);
                                String v3 = v5.toString();
                                LogUtil.d(BaseQuickAdapter.TAG, v3);
                                }
                                if (v.a == 0) {
                                int v3 = ((BannerInfo) v1).getSkipType();
                                String v1 = ((BannerInfo) v1).getSkipUri();
                                StringBuilder v4 = new StringBuilder();
                                v4.append("handleItemBanner -- parsePageClick -- skipType : ");
                                v4.append(v3);
                                v4.append(" ; skipUri : ");
                                v4.append(v1);
                                String v1 = v4.toString();
                                LogUtil.d(BaseQuickAdapter.TAG, v1);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public java.util.List c(int p0) {
        List v0 = this.getData();
        if (((Collection) v0) != 0) {
            boolean v0 = ((Collection) v0).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 == 0) {
                if (p0 >= 0) {
                    List v0 = this.getData();
                    int v0 = v0.size();
                    if (p0 >= v0) {
                    } else {
                        List v0 = this.getData();
                        Object p0 = v0.get(p0);
                        if (((HomeRoom) p0).itemType == 0) {
                            String p0 = ((HomeRoom) p0).getAvatar();
                            if (p0 == 0) {
                            }
                            List p0 = Collections.singletonList("");
                        } else {
                            List p0 = Collections.emptyList();
                        }
                        t.c(p0);
                    } else {
                        List p0 = Collections.emptyList();
                        t.c(p0);
                    }
                    return p0;
                }
            }
        }
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.j(p0, ((HomeRoom) p1));
    }

    public com.bumptech.glide.j d(Object p0) {
        j p0 = this.l(((String) p0));
        return p0;
    }

    protected void j(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.home.HomeRoom p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            int v0 = p1.getItemType();
            if (v0 != 0) {
                if (v0 != 1) {
                    if (v0 != 3) {
                        if (v0 != 5) {
                        } else {
                            this.p(p0, p1);
                            this.o(p0, p1);
                            this.m(p0, p1);
                            this.q(p0, p1);
                        }
                    }
                }
            }
        }
    }

    public com.bumptech.glide.j l(String p0) {
        t.f(p0, "avatar");
        t.e(this.mContext, "mContext");
        j p0 = h.U(this.mContext, p0);
        return p0;
    }

    public final void s(boolean p0) {
        this.b = p0;
    }

}