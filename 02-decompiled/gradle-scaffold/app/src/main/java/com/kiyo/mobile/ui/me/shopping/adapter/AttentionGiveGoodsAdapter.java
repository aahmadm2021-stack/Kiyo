package com.kiyo.mobile.ui.me.shopping.adapter;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.user.AttentionInfo;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/user/AttentionInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class AttentionGiveGoodsAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public AttentionGiveGoodsAdapter() {
        super(R.layout.activity_gift_good_list_item);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((AttentionInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.user.AttentionInfo p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            int[] v0 = new int[]{R.id.bu_invite};
            p0.addOnClickListener(v0);
            p0.setText(R.id.tv_item_name, p1.nick);
            View p0 = p0.getView(R.id.imageView);
            int v4 = p1.getGender();
            h.h(((ImageView) p0), p1.avatar, 1, 0, v4, 4, 0);
        }
    }

}