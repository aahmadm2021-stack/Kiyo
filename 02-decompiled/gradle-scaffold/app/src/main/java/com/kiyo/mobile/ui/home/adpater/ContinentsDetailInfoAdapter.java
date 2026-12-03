package com.kiyo.mobile.ui.home.adpater;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/home/CountryInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class ContinentsDetailInfoAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    private String a;

    public ContinentsDetailInfoAdapter(String p0) {
        t.f(p0, "lastClickCountryName");
        super(R.layout.fragment_continents_detail_list_item);
        this.a = p0;
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((CountryInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.home.CountryInfo p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        View v0 = p0.getView(R.id.tv_national_name);
        View v1 = p0.getView(R.id.iv_national_flag);
        View p0 = p0.getView(R.id.iv_country_hot);
        String v2 = p1.getCountryIcon();
        boolean v2 = StringUtils.isNotEmpty(v2);
        if (v2 != 0) {
            String v2 = p1.getCountryIcon();
            f.e(((AppCompatImageView) v1), v2);
            c.n(((AppCompatImageView) v1));
            ((AppCompatTextView) v0).setGravity(8388611);
            boolean v1 = p1.isHot();
            c.o(p0, v1);
        } else {
            ((AppCompatTextView) v0).setGravity(17);
            v1.setImageDrawable(0);
            c.i(v1);
        }
        String p0 = p1.getCountryNameStr(this.mContext);
        ((AppCompatTextView) v0).setText(p0);
    }

}