package com.kiyo.mobile.room.avroom.adapter.set;

import android.content.res.ColorStateList;
import android.view.View;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.avroom.other.a;
import com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView;
import com.tongdaxing.xchat_core.bean.room.ChatSelectBackgroundInfo;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import h9.h;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter<Lcom/tongdaxing/xchat_core/bean/room/ChatSelectBackgroundInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class RoomSelectBackgroundAdapter extends com.chad.library.adapter.base.BaseMultiItemQuickAdapter {
    private String a;
    private final kotlin.f b;
    private final kotlin.f c;

    public RoomSelectBackgroundAdapter() {
        super(0, 1, 0);
    }

    public RoomSelectBackgroundAdapter(String p0) {
        t.f(p0, "selectIndex");
        super(0);
        this.a = p0;
        RoomSelectBackgroundAdapter$_normalColorStateList$2 p0 = new RoomSelectBackgroundAdapter$_normalColorStateList$2(this);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p0);
        this.b = p0;
        RoomSelectBackgroundAdapter$_selectColorStateList$2 p0 = new RoomSelectBackgroundAdapter$_selectColorStateList$2(this);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p0);
        this.c = p0;
        this.addItemType(0, R.layout.item_normal_chat_room_bg);
        this.addItemType(1, R.layout.item_custom_chat_room_bg);
    }

    public RoomSelectBackgroundAdapter(String p0, int p1, kotlin.jvm.internal.o p2) {
        if ((p1 & 1) != 0) {
        }
        super("");
    }

    public static final android.content.Context g(com.kiyo.mobile.room.avroom.adapter.set.RoomSelectBackgroundAdapter p0) {
        return p0.mContext;
    }

    private final void i(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.room.ChatSelectBackgroundInfo p1) {
        boolean v0 = t.a(this.a, p1.id);
        p0.setGone(R.id.iv_select_icon, v0);
        View p0 = p0.getView(R.id.iv_room_bg);
        boolean v0 = StringUtils.isEmpty(p1.picUrl);
        if (v0 != 0) {
            int v0 = a.a();
            Integer v1 = Integer.valueOf(v0);
            h.w(((RecycledShapeableImageView) p0), v1, R.dimen.dp_8, 0, 4, 0);
        } else {
            h.B(((RecycledShapeableImageView) p0), p1.picUrl, R.dimen.dp_8, 0, 4, 0);
        }
        boolean p1 = t.a(this.a, p1.id);
        if (p1 != 0) {
            ColorStateList p1 = this.k();
        } else {
            ColorStateList p1 = this.j();
        }
        ((RecycledShapeableImageView) p0).setStrokeColor(p1);
    }

    private final android.content.res.ColorStateList j() {
        Object v0 = this.b.getValue();
        return ((ColorStateList) v0);
    }

    private final android.content.res.ColorStateList k() {
        Object v0 = this.c.getValue();
        return ((ColorStateList) v0);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.h(p0, ((ChatSelectBackgroundInfo) p1));
    }

    protected void h(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.room.ChatSelectBackgroundInfo p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        int v0 = p1.getItemType();
        if (v0 == 0) {
            this.i(p0, p1);
        }
    }

    public final void l(com.tongdaxing.xchat_core.bean.room.ChatSelectBackgroundInfo p0) {
        t.f(p0, "item");
        t.e(p0.id, "id");
        this.a = p0.id;
        List p0 = this.getData();
        int p0 = p0.size();
        this.notifyItemRangeChanged(0, p0);
    }

}