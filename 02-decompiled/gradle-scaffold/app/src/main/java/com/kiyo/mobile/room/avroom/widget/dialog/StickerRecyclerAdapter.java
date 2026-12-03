package com.kiyo.mobile.room.avroom.widget.dialog;

import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.home.StickerInfo;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/home/StickerInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class StickerRecyclerAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    private int a;

    public StickerRecyclerAdapter() {
        super(R.layout.item_beauty_sticker);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((StickerInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.home.StickerInfo p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        int v0 = p1.getId();
        if (v0 == -1) {
        } else {
        }
        int v4 = p0.getAdapterPosition();
        if (this.a == v4) {
        } else {
        }
        p0.setGone(R.id.item_avatar_select_iv, 0);
        View v1 = p0.getView(R.id.item_avatar_riv);
        if (0 != 0) {
            int p1 = p1.getDrawableRes();
            ((AppCompatImageView) v1).setImageResource(p1);
            p0.setGone(R.id.iv_download, 0);
            p0.setGone(R.id.progress_circular, 0);
        } else {
            String v0 = p1.getImageUrl();
            h.n(((AppCompatImageView) v1), v0);
            String v0 = p1.getLocalFilePath();
            if (v0 != 0) {
                int v0 = v0.length();
                if (v0 == 0) {
                } else {
                }
            }
            View v0 = p0.getView(R.id.iv_download);
            View p0 = p0.getView(R.id.progress_circular);
            boolean v1 = p1.isDownloading();
            if (v1 != 0) {
                ((AppCompatImageView) v0).setVisibility(8);
                ((ProgressBar) p0).setVisibility(0);
                long v0 = p1.getProgress();
                ((ProgressBar) p0).setProgress(((int) v0));
            } else {
                if (0 != 0) {
                    v0.setVisibility(0);
                    ((ProgressBar) p0).setVisibility(8);
                    ((ProgressBar) p0).setProgress(0);
                } else {
                    v0.setVisibility(8);
                    ((ProgressBar) p0).setVisibility(8);
                    ((ProgressBar) p0).setProgress(0);
                }
            }
        }
    }

    public final void h() {
        int v1 = this.getItemCount();
        this.notifyItemRangeChanged(0, v1);
    }

    public final void i(int p0) {
        this.a = p0;
        int v0 = this.getItemCount();
        this.notifyItemRangeChanged(0, v0);
    }

}