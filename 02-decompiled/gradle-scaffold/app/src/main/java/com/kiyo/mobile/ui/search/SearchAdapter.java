package com.kiyo.mobile.ui.search;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.avroom.other.p;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.callback.BaseAdapterItemListener;
import h9.h;
import java.util.Locale;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/home/HomeRoom;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public class SearchAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public com.tongdaxing.xchat_core.callback.BaseAdapterItemListener a;

    public SearchAdapter() {
        super(R.layout.list_item_search);
    }

    public static void g(com.kiyo.mobile.ui.search.SearchAdapter p0, com.tongdaxing.xchat_core.bean.home.HomeRoom p1, com.chad.library.adapter.base.BaseViewHolder p2, android.view.View p3) {
        p0.j(p1, p2, p3);
    }

    public static void h(com.kiyo.mobile.ui.search.SearchAdapter p0, com.tongdaxing.xchat_core.bean.home.HomeRoom p1, com.chad.library.adapter.base.BaseViewHolder p2, android.view.View p3) {
        p0.k(p1, p2, p3);
    }

    private void j(com.tongdaxing.xchat_core.bean.home.HomeRoom p0, com.chad.library.adapter.base.BaseViewHolder p1, android.view.View p2) {
        long v0 = p0.getUid();
        int v2 = p0.getType();
        String p0 = p0.getAvatar();
        p.k(this.mContext, v0, v1, v2, p0);
        if (this.a != 0) {
            int p1 = p1.getAdapterPosition();
            this.a.onItemClick(p1);
        }
    }

    private void k(com.tongdaxing.xchat_core.bean.home.HomeRoom p0, com.chad.library.adapter.base.BaseViewHolder p1, android.view.View p2) {
        long v0 = p0.getUid();
        UserInfoActivity.H3(this.mContext, v0, v1);
        if (this.a != 0) {
            int p1 = p1.getAdapterPosition();
            this.a.onItemClick(p1);
        }
    }

    protected void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.i(p0, ((HomeRoom) p1));
    }

    protected void i(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.home.HomeRoom p1) {
        View v0 = p0.getView(R.id.iv_avatar);
        View v2 = p0.getView(R.id.tv_room_type);
        String v3 = p1.getAvatar();
        int v5 = p1.getGender();
        h.g(((RecycledImageView) v0), v3, 1, 100, v5);
        boolean v0 = p1.isValid();
        if (v0 != 0) {
            int v0 = p1.getType();
            if (v0 == 3) {
                ((DrawableTextView) v2).setVisibility(0);
                Resources v0 = this.mContext.getResources();
                String v0 = v0.getString(R.string.on_live);
                ((DrawableTextView) v2).setText(v0);
            } else {
                boolean v0 = p1.isValid();
                if (v0 != 0) {
                    boolean v0 = p1.isVideoRoom();
                    if (v0 != 0) {
                        ((DrawableTextView) v2).setVisibility(0);
                        Resources v0 = this.mContext.getResources();
                        String v0 = v0.getString(R.string.on_live);
                        ((DrawableTextView) v2).setText(v0);
                    } else {
                        ((DrawableTextView) v2).setVisibility(8);
                    }
                    View v0 = p0.getView(R.id.tv_room_type);
                    e v1 = new e(this, p1, p0);
                    v0.setOnClickListener(v1);
                    String v1 = p1.getNick();
                    BaseViewHolder v0 = p0.setText(R.id.tv_user_name, v1);
                    Resources v2 = this.mContext.getResources();
                    String v2 = v2.getString(R.string.me_user_id);
                    long v5 = p1.getErbanNo();
                    Long v5 = Long.valueOf(v5, 1);
                    new Object[][1][0] = v5;
                    String v1 = String.format(Locale.US, v2, new Object[][1]);
                    BaseViewHolder v0 = v0.setText(R.id.tv_erban_no, v1);
                    f v1 = new f(this, p1, p0);
                    v0.setOnClickListener(R.id.container, v1);
                }
            }
        }
    }

}