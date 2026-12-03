package com.kiyo.mobile.ui.me.user.adapter;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Ljava/lang/String;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class GiftBadgeAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public GiftBadgeAdapter() {
        super(R.layout.layout_widget_badge_list_item);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((String) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, String p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            View p0 = p0.getView(R.id.iv_medal);
            h.h(((ImageView) p0), p1, 0, 0, 0, 14, 0);
        }
    }

}