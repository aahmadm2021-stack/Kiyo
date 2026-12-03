package com.kiyo.mobile.ui.me.user.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.user.GiftWallInfo;
import h9.h;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.z;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter<Lcom/tongdaxing/xchat_core/bean/user/GiftWallInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class GiftWallAdapter extends com.chad.library.adapter.base.BaseMultiItemQuickAdapter {
    public GiftWallAdapter() {
        super(0);
        this.addItemType(0, R.layout.item_user_info_gift_wall_content);
        this.addItemType(1, R.layout.item_user_info_gift_wall_divider);
        a v0 = new a(this);
        this.setSpanSizeLookup(v0);
    }

    public static int g(com.kiyo.mobile.ui.me.user.adapter.GiftWallAdapter p0, androidx.recyclerview.widget.GridLayoutManager p1, int p2) {
        int p0 = GiftWallAdapter.h(p0, p1, p2);
        return p0;
    }

    private static final int h(com.kiyo.mobile.ui.me.user.adapter.GiftWallAdapter p0, androidx.recyclerview.widget.GridLayoutManager p1, int p2) {
        t.f(p0, "this$0");
        int p0 = p0.getItemViewType(p2);
        if (p0 == 1) {
            int p2 = p1.getSpanCount();
        }
        return p2;
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.i(p0, ((GiftWallInfo) p1));
    }

    protected void i(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.user.GiftWallInfo p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            int v0 = p1.getItemType();
            if (v0 != 0) {
            } else {
                String v1 = p1.getGiftName();
                p0.setText(R.id.gift_name_tv, v1);
                String v1 = this.mContext.getString(R.string.userinfo_gift_wall);
                t.e(v1, "getString(...)");
                int v4 = p1.getReceiveCount();
                Integer v4 = Integer.valueOf(v4);
                new Object[][1][0] = v4;
                Object[] v2 = Arrays.copyOf(new Object[][1], 1);
                String v0 = String.format(Locale.US, v1, v2);
                t.e(v0, "format(locale, format, *args)");
                p0.setText(R.id.gift_num_tv, v0);
                View v0 = p0.getView(R.id.item_pic_iv);
                String v1 = p1.getPicUrl();
                h.l(((ImageView) v0), v1);
                boolean v1 = p1.isHiddenGift();
                p0.setGone(R.id.tv_hide_background, v1);
                boolean p1 = p1.isHiddenGift();
                p0.setGone(R.id.iv_lock, p1);
            }
        }
    }

}