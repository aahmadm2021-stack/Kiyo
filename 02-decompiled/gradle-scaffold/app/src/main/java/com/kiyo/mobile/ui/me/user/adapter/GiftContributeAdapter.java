package com.kiyo.mobile.ui.me.user.adapter;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.RankingItemInfo;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/RankingItemInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class GiftContributeAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public GiftContributeAdapter() {
        super(R.layout.layout_widget_gift_contribute_list_item);
    }

    private final int h(int p0) {
        if (p0 != 0) {
            if (p0 != 1) {
                if (p0 != 2) {
                } else {
                }
                return R.mipmap.ic_user_info_gift_contribution_first;
            }
        }
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((RankingItemInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.RankingItemInfo p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            int v0 = p0.getAdapterPosition();
            if (v0 >= 0) {
                if (v0 < 3) {
                }
            }
            BaseViewHolder v1 = p0.setGone(R.id.iv_grade, 1);
            int v0 = this.h(v0);
            v1.setImageResource(R.id.iv_grade, v0);
            View p0 = p0.getView(R.id.iv_avatar);
            String v1 = p1.getAvatar();
            int v4 = p1.getGender();
            h.h(((ImageView) p0), v1, 1, 0, v4, 4, 0);
        }
    }

}