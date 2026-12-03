package com.kiyo.mobile.ui.home.adpater;

import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.rank.RankItemInfo;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import h9.h;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.z;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter<Lcom/tongdaxing/xchat_core/bean/rank/RankItemInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class RankListItemRecordAdapter extends com.chad.library.adapter.base.BaseMultiItemQuickAdapter {
    private String a;

    public RankListItemRecordAdapter() {
        super(0);
        this.addItemType(0, R.layout.fragment_rank_contribute_game_list_group_item_record_normal);
        this.addItemType(1, R.layout.fragment_rank_contribute_game_list_group_item_record_header);
    }

    private final void h(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.rank.RankItemInfo p1) {
        View v0 = p0.getView(R.id.iv_game_type);
        h.n(((ImageView) v0), this.a);
        long v0 = p1.getRecordTime();
        String v0 = TimeUtils.getDateTimeString(v0, this.a, "yyyy-MM-dd HH:mm:ss");
        p0.setText(R.id.tv_won_time, v0);
        double v0 = p1.getTotalNum();
        String v0 = StringUtils.decimalFormat(v0, R.id.tv_won_time);
        View v1 = p0.getView(R.id.tv_won_gold_number);
        String v3 = this.mContext.getString(R.string.rank_game_won_gold_str);
        t.e(v3, "getString(...)");
        new Object[][1][0] = v0;
        Object[] v0 = Arrays.copyOf(new Object[][1], 1);
        String v0 = String.format(Locale.US, v3, v0);
        t.e(v0, "format(locale, format, *args)");
        Spanned v0 = Html.fromHtml(v0);
        ((AppCompatTextView) v1).setText(v0);
        String v1 = p1.getNick();
        p0.setText(R.id.tv_nick, v1);
        View p0 = p0.getView(R.id.iv_avatar);
        String v1 = p1.getAvatar();
        int v4 = p1.getGender();
        h.h(((ImageView) p0), v1, 1, 0, v4, 4, 0);
    }

    private final void i(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.rank.RankItemInfo p1) {
        View v0 = p0.getView(R.id.iv_game_type);
        h.n(((ImageView) v0), this.a);
        long v0 = p1.getRecordTime();
        String v0 = TimeUtils.getDateTimeString(v0, this.a, "yyyy-MM-dd HH:mm:ss");
        p0.setText(R.id.tv_won_time, v0);
        double v0 = p1.getTotalNum();
        String v0 = StringUtils.decimalFormat(v0, R.id.tv_won_time);
        View v1 = p0.getView(R.id.tv_won_gold_number);
        String v3 = this.mContext.getString(R.string.rank_game_won_gold_str);
        t.e(v3, "getString(...)");
        new Object[][1][0] = v0;
        Object[] v0 = Arrays.copyOf(new Object[][1], 1);
        String v0 = String.format(Locale.US, v3, v0);
        t.e(v0, "format(locale, format, *args)");
        Spanned v0 = Html.fromHtml(v0);
        ((AppCompatTextView) v1).setText(v0);
        String v1 = p1.getNick();
        p0.setText(R.id.tv_nick, v1);
        View p0 = p0.getView(R.id.iv_avatar);
        String v1 = p1.getAvatar();
        int v4 = p1.getGender();
        h.h(((ImageView) p0), v1, 0, 0, v4, 6, 0);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((RankItemInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.rank.RankItemInfo p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        int v0 = p1.getItemType();
        if (v0 != 0) {
            if (v0 != 1) {
            } else {
                this.h(p0, p1);
                this.i(p0, p1);
            }
        }
    }

    public final void j(String p0) {
        this.a = p0;
    }

}