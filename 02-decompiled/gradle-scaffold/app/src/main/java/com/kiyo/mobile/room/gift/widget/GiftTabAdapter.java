package com.kiyo.mobile.room.gift.widget;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/home/TabInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class GiftTabAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    private final kotlin.f a;
    private final kotlin.f b;
    private int c;

    public GiftTabAdapter() {
        super(R.layout.layout_widget_gift_tab_view_item);
        f v0 = g.a(LazyThreadSafetyMode.NONE, GiftTabAdapter$normalColor$2.INSTANCE);
        this.a = v0;
        f v0 = g.a(LazyThreadSafetyMode.NONE, GiftTabAdapter$selectColor$2.INSTANCE);
        this.b = v0;
    }

    private final int h() {
        Object v0 = this.a.getValue();
        int v0 = ((Number) v0).intValue();
        return v0;
    }

    private final int i() {
        Object v0 = this.b.getValue();
        int v0 = ((Number) v0).intValue();
        return v0;
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((TabInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.home.TabInfo p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        String p1 = p1.getName();
        p0.setText(R.id.tv_tab_title, p1);
        int v1 = p0.getAdapterPosition();
        if (this.c == v1) {
            int p1 = this.i();
        } else {
            int p1 = this.h();
        }
        p0.setTextColor(R.id.tv_tab_title, p1);
    }

    public final void j(int p0) {
        this.c = p0;
        int v0 = this.getItemCount();
        this.notifyItemRangeChanged(0, v0);
    }

}