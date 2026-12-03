package com.kiyo.mobile.room.avroom.adapter.multi;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.room.pk.ContributeInfo;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/room/pk/ContributeInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class MultiContributeAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public MultiContributeAdapter() {
        super(R.layout.multi_detail_contribute_list_item);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((ContributeInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.room.pk.ContributeInfo p1) {
        t.f(p0, "helper");
        View p0 = p0.getView(R.id.iv_avatar);
        if (p1 != 0) {
            String p0 = p1.getAvatar();
        } else {
        }
        h.h(((ImageView) p0), 0, 1, 0, 0, 12, 0);
    }

}