package com.kiyo.mobile.ui.home.adpater;

import androidx.core.content.a;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.rank.RankRegionInfo;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/rank/RankRegionInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class RankContributeAreaAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    private int a;

    public RankContributeAreaAdapter(java.util.List p0, int p1) {
        t.f(p0, "data");
        super(R.layout.dialog_layout_rank_area_list_item, p0);
        this.a = p1;
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((RankRegionInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.rank.RankRegionInfo p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            int v0 = p0.getAdapterPosition();
            List v1 = this.getData();
            int v1 = v1.size();
            if (v0 != (v1 - 1)) {
            } else {
            }
            BaseViewHolder v0 = p0.setGone(R.id.view_divider, 0);
            int p0 = p0.getAdapterPosition();
            if (this.a == p0) {
            } else {
            }
            int p0 = a.getColor(this.mContext, R.color.color_80555555);
            BaseViewHolder p0 = v0.setTextColor(R.id.tv_area_name, p0);
            String p1 = p1.getName();
            p0.setText(R.id.tv_area_name, p1);
        }
    }

    public final void h(com.tongdaxing.xchat_core.bean.rank.RankRegionInfo p0) {
        List v0 = this.getData();
        t.c(v0);
        boolean v1 = ((Collection) v0).isEmpty();
        if ((v1 ^ 1) != 0) {
        } else {
        }
        if (0 != 0) {
            Iterator v0 = 0.iterator();
            boolean v4 = v0.hasNext();
            if (v4 != 0) {
                Object v5 = v0.next();
                if (p0 != 0) {
                    int v5 = ((RankRegionInfo) v5).getRankRegion();
                    int v6 = p0.getRankRegion();
                    if (v5 == v6) {
                    } else {
                    }
                    if (0 != 0) {
                        this.a = 0;
                        List p0 = this.getData();
                        int p0 = p0.size();
                        this.notifyItemRangeChanged(0, p0);
                    } else {
                        // loop back -> :goto_1c
                    }
                }
            }
        }
    }

}