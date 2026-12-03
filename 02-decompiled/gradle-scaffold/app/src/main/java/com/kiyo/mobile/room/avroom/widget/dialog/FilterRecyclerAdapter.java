package com.kiyo.mobile.room.avroom.widget.dialog;

import com.androidx.faceunity.entity.a;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/androidx/faceunity/entity/a;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class FilterRecyclerAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    private int a;

    public FilterRecyclerAdapter() {
        super(R.layout.item_beauty_filter);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((a) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.androidx.faceunity.entity.a p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        int v1 = p0.getAdapterPosition();
        if (this.a == v1) {
        } else {
        }
        p0.setGone(R.id.item_avatar_select_iv, 0);
        int v1 = p1.b();
        p0.setImageResource(R.id.item_avatar_riv, v1);
        String p1 = p1.a();
        p0.setText(R.id.item_name_tv, p1);
    }

    public final void h(int p0) {
        this.a = p0;
        int v0 = this.getItemCount();
        this.notifyItemRangeChanged(0, v0);
    }

}