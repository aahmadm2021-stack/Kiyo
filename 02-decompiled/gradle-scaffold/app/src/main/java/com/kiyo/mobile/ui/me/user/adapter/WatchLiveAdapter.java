package com.kiyo.mobile.ui.me.user.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.kiyo.mobile.ui.home.widget.DynamicView;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.user.WatchHistoryInfo;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import h9.h;
import java.util.List;
import kotlin.jvm.internal.t;
import kotlin.v;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter<Lcom/tongdaxing/xchat_core/bean/user/WatchHistoryInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class WatchLiveAdapter extends com.chad.library.adapter.base.BaseMultiItemQuickAdapter {
    public WatchLiveAdapter() {
        super(0);
        this.addItemType(0, R.layout.activity_watch_live_list_item);
        this.addItemType(1, R.layout.activity_watch_live_list_item_over);
    }

    private final void i(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.user.WatchHistoryInfo p1) {
        View v0 = p0.getView(R.id.dv_onLive);
        HomeRoom v1 = p1.getLivingRoom();
        if (v1 != 0) {
        } else {
        }
        ((DynamicView) v0).setupDynamicView(0);
        int[] v1 = new int[]{R.id.tv_follow};
        BaseViewHolder v1 = p0.addOnClickListener(v1);
        String v4 = p1.getNick();
        BaseViewHolder v1 = v1.setText(R.id.tv_nick, v4);
        boolean v3 = p1.isFollow();
        BaseViewHolder v0 = v1.setGone(R.id.tv_follow, (1 ^ v3));
        String v1 = p1.getUserDesc();
        boolean v1 = StringUtils.isNotEmpty(v1);
        if (v1 != 0) {
            String v1 = p1.getUserDesc();
        } else {
            String v1 = this.mContext.getString(R.string.other_signature_text);
        }
        v0.setText(R.id.tv_signature, v1);
        View p0 = p0.getView(R.id.iv_avatar);
        String v1 = p1.getAvatar();
        int v4 = p1.getGender();
        h.h(((ImageView) p0), v1, 1, 0, v4, 4, 0);
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((WatchHistoryInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.user.WatchHistoryInfo p1) {
        t.f(p0, "helper");
        if (p1 != 0) {
            int v0 = p1.getItemType();
            if (v0 == 0) {
                this.i(p0, p1);
            }
        }
    }

    public final void h(com.tongdaxing.xchat_core.bean.user.WatchHistoryInfo p0, int p1) {
        t.f(p0, "historyInfo");
        List v0 = this.getData();
        if (p1 >= 0) {
            int v3 = v0.size();
            if (p1 < v3) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                Object v0 = 0.get(p1);
                if (((WatchHistoryInfo) v0) != 0) {
                    long v5 = p0.getUid();
                    long v7 = ((WatchHistoryInfo) v0).getUid();
                    if (Double.compare(v5, v7) == 0) {
                    }
                    if (1 != 0) {
                    }
                    if (((WatchHistoryInfo) v0) != 0) {
                        ((WatchHistoryInfo) v0).setFollow(1);
                        this.setData(p1, ((WatchHistoryInfo) v0));
                    }
                }
            }
        }
    }

}