package com.kiyo.mobile.room.avroom.adapter.video;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.room.MicroApplyInfo;
import h9.h;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter<Lcom/tongdaxing/xchat_core/bean/room/MicroApplyInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public class MicroApplyListAdapter extends com.chad.library.adapter.base.BaseMultiItemQuickAdapter {
    public MicroApplyListAdapter() {
        super(0);
        this.addItemType(0, R.layout.item_micro_apply_normal);
        this.addItemType(1, R.layout.item_micro_apply_connecting);
    }

    protected void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((MicroApplyInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.room.MicroApplyInfo p1) {
        String v0 = p1.getAvatar();
        boolean v0 = TextUtils.isEmpty(v0);
        if (v0 == 0) {
            View v0 = p0.getView(R.id.civ_avatar);
            String v2 = p1.getAvatar();
            int v4 = p1.getGender();
            h.g(((ImageView) v0), v2, 1, 100, v4);
        }
        String v0 = p1.getNick();
        boolean v0 = TextUtils.isEmpty(v0);
        if (v0 == 0) {
            String v2 = p1.getNick();
            p0.setText(R.id.tv_nick, v2);
        }
        int v0 = p1.getItemType();
        if (v0 != 0) {
            if (v0 != 1) {
            } else {
                int[] p1 = new int[]{R.id.iv_shut_down};
                p0.addOnClickListener(p1);
                Resources v2 = this.mContext.getResources();
                boolean v3 = p1.isAudioType();
                if (v3 != 0) {
                } else {
                }
                String v2 = v2.getString(R.string.video);
                new Object[][1][0] = v2;
                String v0 = this.mContext.getString(R.string.want_connect_micro, new Object[][1]);
                BaseViewHolder p0 = p0.setText(R.id.tv_status, v0);
                boolean p1 = p1.isAudioType();
                if (p1 != 0) {
                } else {
                }
                BaseViewHolder p0 = p0.setImageResource(R.id.iv_type, R.mipmap.icon_video);
                int[] p1 = new int[]{R.id.iv_accept};
                BaseViewHolder p0 = p0.addOnClickListener(p1);
                int[] p1 = new int[]{R.id.iv_reject};
                p0.addOnClickListener(p1);
            }
        }
    }

}