package com.kiyo.mobile.ui.me.user.adapter;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.BaseItemDraggableAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.bean.user.UserPhoto;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseItemDraggableAdapter<Lcom/tongdaxing/xchat_core/bean/user/UserPhoto;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class UserPhotoAdapter extends com.chad.library.adapter.base.BaseItemDraggableAdapter {
    public UserPhotoAdapter() {
        super(R.layout.item_user_info_photo_content, 0);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.i(p0, ((UserPhoto) p1));
    }

    protected void i(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.user.UserPhoto p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            int[] v1 = new int[]{R.id.dt_add_photo};
            BaseViewHolder v1 = p0.addOnClickListener(v1);
            int[] v3 = new int[]{R.id.item_photo_avatar_iv};
            v1.addOnClickListener(v3);
            View v1 = p0.getView(R.id.item_photo_avatar_iv);
            View p0 = p0.getView(R.id.dt_add_photo);
            long v2 = p1.getPid();
            if (Double.compare(v2, -2) == 0) {
                String v0 = p1.getPhotoUrl();
                boolean v0 = StringUtils.isEmpty(v0);
                if (v0 != 0) {
                    c.n(((DrawableTextView) p0));
                    c.i(((AppCompatImageView) v1));
                    ((AppCompatImageView) v1).setImageDrawable(0);
                } else {
                    c.i(0);
                    c.n(((AppCompatImageView) v1));
                    String p0 = p1.getPhotoUrl();
                    h.H(((AppCompatImageView) v1), p0, R.dimen.dp_4, 80, 80);
                }
            }
        }
    }

}