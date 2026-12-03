package com.kiyo.mobile.room.gift.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.blankj.utilcode.util.z;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView;
import com.tongdaxing.xchat_core.bean.room.MicMemberInfo;
import h9.h;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/room/MicMemberInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class GiftAvatarAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    static final kotlin.reflect.j[] c;
    private final com.tongdaxing.erban.libcommon.ext.n a;
    private int b;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(GiftAvatarAdapter.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/gift/adapter/GiftAvatarAdapterDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        GiftAvatarAdapter.c = new j[][1];
    }

    public GiftAvatarAdapter() {
        super(R.layout.list_item_gift_avatar);
        n v0 = new n();
        this.a = v0;
    }

    public static void g(com.kiyo.mobile.room.gift.adapter.GiftAvatarAdapter p0, com.tongdaxing.xchat_core.bean.room.MicMemberInfo p1, com.chad.library.adapter.base.BaseViewHolder p2, android.view.View p3) {
        GiftAvatarAdapter.i(p0, p1, p2, p3);
    }

    private static final void i(com.kiyo.mobile.room.gift.adapter.GiftAvatarAdapter p0, com.tongdaxing.xchat_core.bean.room.MicMemberInfo p1, com.chad.library.adapter.base.BaseViewHolder p2, android.view.View p3) {
        t.f(p0, "this$0");
        t.f(p2, "$helper");
        int p3 = p0.getItemCount();
        if (p3 == 1) {
            return;
        }
        boolean p3 = p1.isSelect();
        if (p3 != 0) {
            p1.setSelect(0);
            p0.b = (p0.b + -1);
        } else {
            (p0.b + -1).setSelect(1);
            p0.b = (p0.b + 1);
        }
        int p3 = p0.getItemCount();
        if (p0.b == p3) {
            b p1 = p0.j();
            if (p1 != 0) {
                p1.a(1, p0.b);
                b p1 = p0.j();
                if (p1 != 0) {
                    p1.a(0, p0.b);
                }
            }
            int p1 = p2.getAdapterPosition();
            p0.notifyItemChanged(p1);
        }
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.h(p0, ((MicMemberInfo) p1));
    }

    protected void h(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.room.MicMemberInfo p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        View v1 = p0.getView(R.id.iv_avatar);
        String v3 = p1.getAvatar();
        h.h(((ImageView) v1), v3, 1, 0, 0, 12, 0);
        boolean v1 = p1.isRoomOwner();
        p0.setGone(R.id.ck_pos_owner, v1);
        boolean v1 = p1.isRoomOwner();
        if (v1 == 0) {
            int v1 = p1.getMicPosition();
            if (v1 > -1) {
            } else {
            }
            p0.setGone(R.id.cb_member_select, 0);
            boolean v1 = p1.isSelect();
            p0.setChecked(R.id.ck_pos_owner, v1);
            boolean v1 = p1.isSelect();
            p0.setChecked(R.id.cb_member_select, v1);
            boolean v1 = p1.isSelect();
            if (v1 != 0) {
                View v0 = p0.getView(R.id.iv_avatar);
                int v1 = z.a(1065353216);
                ((RecycledShapeableImageView) v0).setStrokeWidth(((float) v1));
            } else {
                View v0 = p0.getView(((RecycledShapeableImageView) v0));
                int v1 = z.a(0);
                ((RecycledShapeableImageView) v0).setStrokeWidth(((float) v1));
            }
            int v0 = p1.getMicPosition();
            String v0 = String.valueOf((v0 + 1));
            p0.setText(R.id.cb_member_select, v0);
            View v0 = p0.getView(R.id.avatar_container);
            a v1 = new a(this, p1, p0);
            ((RelativeLayout) v0).setOnClickListener(v1);
        }
    }

    public final com.kiyo.mobile.room.gift.adapter.b j() {
        Object v0 = this.a.a(this, GiftAvatarAdapter.c[0]);
        return ((b) v0);
    }

    public final void k() {
        int v1 = this.getItemCount();
        this.notifyItemRangeChanged(0, v1);
    }

    public final void l(boolean p0) {
        if (p0 != 0) {
            int p0 = this.getItemCount();
        } else {
        }
        this.b = 0;
    }

    public final void m(int p0) {
        this.b = p0;
    }

    public final void n(com.kiyo.mobile.room.gift.adapter.b p0) {
        this.a.b(this, GiftAvatarAdapter.c[0], p0);
    }

}