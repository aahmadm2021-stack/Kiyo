package com.kiyo.mobile.ui.message.adapter;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.user.AttentionInfo;
import com.tongdaxing.xchat_core.manager.svg.SVGAParserManager;
import h9.h;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/user/AttentionInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public class AttentionListAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public AttentionListAdapter() {
        super(R.layout.attention_item);
    }

    protected void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((AttentionInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.user.AttentionInfo p1) {
        if (p1 == 0) {
            return;
        }
        int[] v1 = new int[]{R.id.find_him_layout};
        BaseViewHolder v1 = p0.addOnClickListener(v1);
        String v3 = p1.getNick();
        BaseViewHolder v1 = v1.setText(R.id.tv_userName, v3);
        RoomInfo v2 = p1.getUserInRoom();
        if (v2 != 0) {
        } else {
        }
        v1.setVisible(R.id.find_him_layout, 0);
        View v0 = p0.getView(R.id.imageView);
        int v5 = p1.getGender();
        h.g(((RecycledImageView) v0), p1.avatar, 1, 100, v5);
        boolean p1 = p1.isInRoom();
        if (p1 != 0) {
            View p1 = p0.getView(R.id.online_state_fl);
            p1.setVisibility(0);
            View p0 = p0.getView(R.id.svga_wave);
            Drawable p1 = ((SVGAImageView) p0).getDrawable();
            if (p1 != 0) {
                boolean p1 = ((SVGAImageView) p0).n();
                if (p1 == 0) {
                    ((SVGAImageView) p0).w();
                    AttentionListAdapter$a p1 = new AttentionListAdapter$a(this, ((SVGAImageView) p0));
                    SVGAParserManager.decodeFromAssets("onlineState/microredwave.svga", p1);
                    View p0 = "onlineState/microredwave.svga".getView(R.id.online_state_fl);
                    p0.setVisibility(8);
                }
            }
        }
    }

    // === Inner / Anonymous Class: AttentionListAdapter$a ===
    // Source file: SourceFile
    class AttentionListAdapter$a implements com.opensource.svgaplayer.SVGAParser$c {
        final com.opensource.svgaplayer.SVGAImageView a;
        final com.kiyo.mobile.ui.message.adapter.AttentionListAdapter b;

        AttentionListAdapter$a(com.kiyo.mobile.ui.message.adapter.AttentionListAdapter p0, com.opensource.svgaplayer.SVGAImageView p1) {
            this.b = p0;
            this.a = p1;
            super();
        }

        public void onComplete(com.opensource.svgaplayer.SVGAVideoEntity p0) {
            this.a.setVideoItem(p0);
            boolean p0 = this.a.n();
            if (p0 == 0) {
                this.a.w();
            }
        }

        public void onError() {
            LogUtil.e("svgaWave onError");
        }

    }
}
