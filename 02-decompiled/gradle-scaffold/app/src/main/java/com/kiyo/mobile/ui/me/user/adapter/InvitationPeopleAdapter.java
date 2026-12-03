package com.kiyo.mobile.ui.me.user.adapter;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.invitation.InvitationPeopleInfo;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/invitation/InvitationPeopleInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class InvitationPeopleAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public InvitationPeopleAdapter() {
        super(R.layout.invitation_item);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((InvitationPeopleInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.invitation.InvitationPeopleInfo p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            String v1 = p1.getNick();
            BaseViewHolder v0 = p0.setText(R.id.tv_nickname, v1);
            long v1 = p1.getRegisterTime();
            String v1 = TimeUtils.getDateTimeString(v1, v2, "yyyy-MM-dd");
            v0.setText(R.id.tv_time, v1);
            View p0 = p0.getView(R.id.iv_user_head);
            String v1 = p1.getAvatar();
            h.h(((ImageView) p0), v1, 1, 0, 0, 12, 0);
        }
    }

}