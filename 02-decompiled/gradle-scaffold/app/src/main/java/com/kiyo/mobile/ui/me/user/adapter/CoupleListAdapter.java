package com.kiyo.mobile.ui.me.user.adapter;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.couple.CoupleInfo;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/couple/CoupleInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class CoupleListAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public CoupleListAdapter() {
        super(R.layout.layout_couple_list_item);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((CoupleInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.couple.CoupleInfo p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            int[] v0 = new int[]{R.id.tv_remove, R.id.iv_owner_avatar, R.id.iv_couple_avatar};
            p0.addOnClickListener(v0);
            View v0 = p0.getView(R.id.iv_owner_avatar);
            String v1 = p1.getHead1();
            int v3 = p1.getGender1();
            h.g(((ImageView) v0), v1, 1, 100, v3);
            View p0 = p0.getView(R.id.iv_couple_avatar);
            String v0 = p1.getHead2();
            int p1 = p1.getGender2();
            h.g(((ImageView) p0), v0, 1, 100, p1);
        }
    }

}