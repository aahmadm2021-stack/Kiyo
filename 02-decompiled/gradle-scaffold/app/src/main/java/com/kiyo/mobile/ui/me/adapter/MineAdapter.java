package com.kiyo.mobile.ui.me.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.user.MeInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.bean.user.VipDetailInfo;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/user/MeInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class MineAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public MineAdapter(int p0) {
        super(p0);
    }

    private final void h(com.chad.library.adapter.base.BaseViewHolder p0, String p1) {
        p0.setVisible(R.id.mine_hint, 1);
        p0.setText(R.id.tv_mine_hint, p1);
    }

    private final void i(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.user.MeInfo p1) {
        int p1 = p1.getAuditCount();
        if (p1 > 0) {
            String p1 = String.valueOf(p1);
            this.h(p0, p1);
        } else {
            p0.setVisible(R.id.mine_hint, 0);
        }
    }

    private final void j(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.user.MeInfo p1) {
        UserInfo v0 = p1.getUserInfo();
        if (v0 != 0) {
            UserInfo p1 = p1.getUserInfo();
            VipDetailInfo p1 = p1.getVip();
            if (p1 == 0) {
            } else {
                p0.setVisible(R.id.mine_hint, 0);
            } else {
                this.h(p0, "Become");
            }
        }
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((MeInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.user.MeInfo p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        int v1 = p1.getResDrawable();
        p0.setImageResource(R.id.iv_mine_icon, v1);
        String v1 = p1.getTitle();
        p0.setText(R.id.tv_mine_title, v1);
        int v0 = p1.getItemType();
        if (v0 != 8) {
            if (v0 != 13) {
                p0.setVisible(R.id.mine_hint, 0);
            } else {
                this.j(p0, R.id.mine_hint);
                this.i(p0, R.id.mine_hint);
            }
        }
    }

}