package com.kiyo.mobile.ui.message.adapter;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import h9.h;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/msg/BlackListInfo$ListBean;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public class FriendBlackAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public FriendBlackAdapter() {
        super(R.layout.item_rv_friend_black_list);
    }

    protected void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((BlackListInfo$ListBean) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.msg.BlackListInfo$ListBean p1) {
        String v0 = p1.getNick();
        BaseViewHolder v0 = p0.setText(R.id.tv_userName, v0);
        int[] v1 = new int[]{R.id.remove};
        v0.addOnClickListener(v1);
        View p0 = p0.getView(R.id.imageView);
        String p1 = p1.getAvatar();
        h.f(((ImageView) p0), p1, 1);
    }

}