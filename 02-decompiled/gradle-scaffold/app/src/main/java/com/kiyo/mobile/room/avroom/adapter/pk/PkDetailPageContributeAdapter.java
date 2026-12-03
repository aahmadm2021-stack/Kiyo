package com.kiyo.mobile.room.avroom.adapter.pk;

import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.room.pk.ContributeInfo;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/room/pk/ContributeInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class PkDetailPageContributeAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    private final boolean a;

    public PkDetailPageContributeAdapter() {
        super(0, 1, 0);
    }

    public PkDetailPageContributeAdapter(boolean p0) {
        super(R.layout.pk_detail_contribute_list_item);
        this.a = p0;
    }

    public PkDetailPageContributeAdapter(boolean p0, int p1, kotlin.jvm.internal.o p2) {
        if ((p1 & 1) != 0) {
        }
        super(1);
    }

    private final int h(int p0, boolean p1) {
        if (p0 != 0) {
            if (p0 != 1) {
                if (p0 != 2) {
                } else {
                    if (2 != 0) {
                    } else {
                    }
                }
                return R.mipmap.ic_pk_detail_contribute_first;
            }
        }
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((ContributeInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.room.pk.ContributeInfo p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            String v0 = p1.getAvatar();
            if (v0 != 0) {
                int v0 = v0.length();
                if (v0 == 0) {
                } else {
                } else {
                }
                if (1 != 0) {
                    BaseViewHolder p1 = p0.setGone(R.id.iv_avatar, 0);
                    int v0 = p0.getAdapterPosition();
                    int v0 = this.h(v0, 0);
                    BaseViewHolder p1 = p1.setImageResource(R.id.iv_headwear, v0);
                    if (this.a != 0) {
                    } else {
                    }
                    p1.setImageResource(R.id.iv_empty_seat, R.mipmap.ic_pk_detail_invitee_empty);
                    View p0 = p0.getView(R.id.iv_avatar);
                    ((AppCompatImageView) p0).setImageDrawable(0);
                } else {
                    BaseViewHolder v0 = ((AppCompatImageView) p0).setGone(R.id.iv_avatar, 1);
                    BaseViewHolder v0 = v0.setImageResource(R.id.iv_empty_seat, 0);
                    int v1 = ((AppCompatImageView) p0).getAdapterPosition();
                    boolean v2 = 0.isMvpFlag();
                    int v1 = this.h(v1, v2);
                    v0.setImageResource(R.id.iv_headwear, v1);
                    View p0 = ((AppCompatImageView) p0).getView(R.id.iv_avatar);
                    String v1 = 0.getAvatar();
                    h.h(((ImageView) p0), v1, 1, 0, 0, 12, 0);
                }
            }
        }
    }

}