package com.kiyo.mobile.ui.login.adapter;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/home/CountryInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class SelectCountryAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public SelectCountryAdapter() {
        super(R.layout.activity_select_country_item);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((CountryInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.home.CountryInfo p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        String v0 = p1.getCountryNameStr(this.mContext);
        p0.setText(R.id.tv_country_area, v0);
        View p0 = p0.getView(R.id.iv_national_flag);
        String p1 = p1.getCountryIcon();
        f.e(((AppCompatImageView) p0), p1);
    }

}