package com.kiyo.mobile.room.avroom.adapter.pk;

import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter<Lcom/tongdaxing/xchat_core/bean/home/HomeRoom;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class PkItemInfoAdapter extends com.chad.library.adapter.base.BaseMultiItemQuickAdapter {
    public static final com.kiyo.mobile.room.avroom.adapter.pk.PkItemInfoAdapter$a b;
    private final int a;

    static {
        PkItemInfoAdapter$a v0 = new PkItemInfoAdapter$a(0);
        PkItemInfoAdapter.b = v0;
    }

    public PkItemInfoAdapter() {
        super(0, 1, 0);
    }

    public PkItemInfoAdapter(int p0) {
        super(0);
        this.a = p0;
        this.addItemType(0, R.layout.dialog_layout_pk_item_info);
        this.addItemType(1, R.layout.dialog_layout_pk_item_banner);
    }

    public PkItemInfoAdapter(int p0, int p1, kotlin.jvm.internal.o p2) {
        if ((p1 & 1) != 0) {
        }
        super(0);
    }

    private final void h(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.home.HomeRoom p1) {
        int[] p1 = new int[]{R.id.tv_pk_random, R.id.tv_pk_friends, R.id.tv_search};
        p0.addOnClickListener(p1);
    }

    private final void i(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.home.HomeRoom p1) {
        int[] v1 = new int[]{R.id.tv_invite_pk};
        BaseViewHolder v1 = p0.addOnClickListener(v1);
        String v2 = p1.getNick();
        BaseViewHolder v1 = v1.setText(R.id.tv_nick, v2);
        int v2 = p1.getGender();
        if (v2 == 1) {
        } else {
        }
        v1.setImageResource(R.id.iv_gender, R.mipmap.ic_ranking_female);
        View v1 = p0.getView(R.id.iv_avatar);
        String v5 = p1.getAvatar();
        h.h(((ImageView) v1), v5, 1, 0, 0, 12, 0);
        View v1 = p0.getView(R.id.iv_second_medal);
        boolean v2 = StringUtils.isEmpty(p1.charmLevelPic);
        if (v2 != 0) {
            c.i(((AppCompatImageView) v1));
            ((AppCompatImageView) v1).setImageDrawable(0);
        } else {
            h.n(((AppCompatImageView) v1), p1.charmLevelPic);
            ((AppCompatImageView) v1).setVisibility(0);
        }
        if (this.a == 1) {
            boolean p1 = p1.isOnlineFlag();
            if (p1 != 0) {
                BaseViewHolder p0 = p0.setGone(R.id.tv_offline, 0);
                p0.setGone(R.id.tv_invite_pk, 1);
            } else {
                BaseViewHolder p0 = p0.setGone(R.id.tv_offline, 1);
                p0.setGone(R.id.tv_invite_pk, 0);
                BaseViewHolder p0 = p0.setGone(R.id.tv_offline, 0);
                p0.setGone(R.id.tv_invite_pk, 1);
            }
        }
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((HomeRoom) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.home.HomeRoom p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            if (p1.itemType == 0) {
                this.i(p0, p1);
            } else {
                this.h(p0, p1);
            }
        }
    }

    // === Inner / Anonymous Class: PkItemInfoAdapter$a ===
    // Source file: SourceFile
    public final class PkItemInfoAdapter$a {
        private PkItemInfoAdapter$a() {
            super();
        }

        public PkItemInfoAdapter$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }
}
