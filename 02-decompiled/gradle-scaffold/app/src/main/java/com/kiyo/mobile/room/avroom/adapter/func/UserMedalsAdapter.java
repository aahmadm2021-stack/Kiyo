package com.kiyo.mobile.room.avroom.adapter.func;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Ljava/lang/String;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class UserMedalsAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public UserMedalsAdapter() {
        super(R.layout.layout_widget_user_medals);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((String) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, String p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            int v0 = p1.length();
            if (v0 == 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                return;
            }
            View p0 = p0.getView(R.id.iv_medal);
            h.n(((ImageView) p0), p1);
        }
    }

}