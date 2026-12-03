package com.kiyo.mobile.room.egg.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Ljava/lang/String;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class PlantRuleListAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public PlantRuleListAdapter() {
        super(R.layout.item_plant_bean_rule);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((String) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, String p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            int v1 = p1.length();
            if (v1 == 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                return;
            }
            p0.setText(R.id.tv_content, p1);
            int p1 = p0.getAdapterPosition();
            String p1 = String.valueOf((p1 + 1));
            p0.setText(R.id.tv_index, p1);
        }
    }

}