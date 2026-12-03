package com.kiyo.mobile.ui.me.shopping.adapter;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.netease.nimlib.sdk.uinfo.model.NimUserInfo;
import com.netease.nimlib.sdk.uinfo.model.UserInfo;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/netease/nimlib/sdk/uinfo/model/NimUserInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class FriendsGiveGoodsAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public FriendsGiveGoodsAdapter() {
        super(R.layout.activity_gift_good_list_item);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((NimUserInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.netease.nimlib.sdk.uinfo.model.NimUserInfo p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            int[] v0 = new int[]{R.id.bu_invite};
            p0.addOnClickListener(v0);
            String v1 = p1.getName();
            p0.setText(R.id.tv_item_name, v1);
            View p0 = p0.getView(R.id.imageView);
            String v1 = p1.getAvatar();
            h.h(((ImageView) p0), v1, 1, 0, 0, 12, 0);
        }
    }

}