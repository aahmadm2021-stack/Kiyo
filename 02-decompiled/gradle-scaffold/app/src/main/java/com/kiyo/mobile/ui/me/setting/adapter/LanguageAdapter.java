package com.kiyo.mobile.ui.me.setting.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.international.entity.Language;
import com.kiyo.mobile.R;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/juxiao/androidx/international/entity/Language;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public class LanguageAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public LanguageAdapter() {
        super(R.layout.item_language_list);
    }

    protected void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((Language) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.juxiao.androidx.international.entity.Language p1) {
        View v0 = p0.itemView.findViewById(R.id.tv_language);
        String v1 = p1.getLanguageName();
        ((TextView) v0).setText(v1);
        View p0 = p0.itemView.findViewById(R.id.iv_select_icon);
        boolean p1 = p1.getSelect();
        if (p1 != 0) {
        } else {
        }
        ((ImageView) p0).setVisibility(8);
    }

}