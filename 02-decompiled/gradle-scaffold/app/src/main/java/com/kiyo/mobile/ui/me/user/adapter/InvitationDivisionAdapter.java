package com.kiyo.mobile.ui.me.user.adapter;

import android.content.Context;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.invitation.BonusInfo;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.z;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter<Lcom/tongdaxing/xchat_core/bean/invitation/BonusInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class InvitationDivisionAdapter extends com.chad.library.adapter.base.BaseMultiItemQuickAdapter {
    public InvitationDivisionAdapter() {
        super(0);
        this.addItemType(1, R.layout.list_income_bonus_title);
        this.addItemType(0, R.layout.list_expend_bonus_item);
    }

    private final void h(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.invitation.BonusInfo p1) {
        String v0 = p1.getNick();
        BaseViewHolder p0 = p0.setText(R.id.tv_user_name, v0);
        String v0 = p1.getBonusNum();
        StringBuilder v1 = new StringBuilder();
        v1.append("+");
        v1.append(v0);
        String v0 = v1.toString();
        BaseViewHolder p0 = p0.setText(R.id.tv_income, v0);
        String v1 = this.mContext.getString(R.string.recharge_j);
        t.e(v1, "getString(...)");
        String p1 = p1.getGoldNum();
        new Object[][1][0] = p1;
        Object[] p1 = Arrays.copyOf(new Object[][1], 1);
        String p1 = String.format(Locale.US, v1, p1);
        t.e(p1, "format(locale, format, *args)");
        p0.setText(R.id.tv_recharge, p1);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((BonusInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.invitation.BonusInfo p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            int v0 = p1.getItemType();
            if (v0 == 1) {
                String p1 = p1.getTime();
                t.e(p1, "getTime(...)");
                long v0 = Long.parseLong(p1);
                String p1 = TimeUtils.getDateTimeString(v0, 1, "yyyy-MM-dd");
                p0.setText(R.id.tv_date, p1);
            } else {
                this.h(p0, p1);
            }
        }
    }

}