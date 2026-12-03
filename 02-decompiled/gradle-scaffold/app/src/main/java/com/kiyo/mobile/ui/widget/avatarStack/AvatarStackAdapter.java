package com.kiyo.mobile.ui.widget.avatarStack;

import android.content.res.ColorStateList;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView;
import com.tongdaxing.xchat_core.bean.RankingItemInfo;
import h9.h;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/RankingItemInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class AvatarStackAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    private final kotlin.f a;
    private final kotlin.f b;

    public AvatarStackAdapter() {
        super(R.layout.item_avatar_stack);
        AvatarStackAdapter$_normalColorStateList$2 v0 = new AvatarStackAdapter$_normalColorStateList$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.a = v0;
        AvatarStackAdapter$_selectColorStateList$2 v0 = new AvatarStackAdapter$_selectColorStateList$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.b = v0;
    }

    public static final android.content.Context g(com.kiyo.mobile.ui.widget.avatarStack.AvatarStackAdapter p0) {
        return p0.mContext;
    }

    private final android.content.res.ColorStateList i() {
        Object v0 = this.a.getValue();
        return ((ColorStateList) v0);
    }

    private final android.content.res.ColorStateList j() {
        Object v0 = this.b.getValue();
        return ((ColorStateList) v0);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.h(p0, ((RankingItemInfo) p1));
    }

    protected void h(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.RankingItemInfo p1) {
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
                } else {
                    View v0 = p0.getView(R.id.avatar);
                    String v4 = p1.getAvatar();
                    int v7 = p1.getGender();
                    h.h(((RecycledShapeableImageView) v0), v4, 0, 0, v7, 6, 0);
                    int p1 = p0.getAdapterPosition();
                    if (p1 == 0) {
                        ColorStateList p1 = this.j();
                    } else {
                        ColorStateList p1 = this.i();
                    }
                    ((RecycledShapeableImageView) v0).setStrokeColor(p1);
                    View p1 = p0.getView(R.id.cl_avatar);
                    ViewGroup$LayoutParams p1 = p1.getLayoutParams();
                    t.d(p1, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                    int v0 = p0.getAdapterPosition();
                    if (v0 == 0) {
                    } else {
                        int v0 = DisplayUtils.dip2px(this.mContext, -1054867456);
                    }
                    ((RecyclerView$LayoutParams) p1).setMarginStart(v0);
                    int p1 = p0.getAdapterPosition();
                    if (p1 == 0) {
                    } else {
                    }
                    p0.setVisible(R.id.iv_crown, 0);
                }
            }
        }
    }

}