package com.kiyo.mobile.room.avroom.adapter.video;

import android.view.View;
import com.bumptech.glide.j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.kiyo.mobile.ui.widget.HomeItemView;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import h9.h;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/home/HomeRoom;Lcom/chad/library/adapter/base/BaseViewHolder;>;Lcom/bumptech/glide/g$a;
public final class VideoRoomClosedAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.bumptech.glide.g$a {
    public VideoRoomClosedAdapter() {
        super(R.layout.item_home_live_room);
    }

    public java.util.List c(int p0) {
        List v0 = this.getData();
        if (((Collection) v0) != 0) {
            boolean v0 = ((Collection) v0).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 == 0) {
                if (p0 >= 0) {
                    List v0 = this.getData();
                    int v0 = v0.size();
                    if (p0 >= v0) {
                    } else {
                        List v0 = this.getData();
                        Object p0 = v0.get(p0);
                        if (((HomeRoom) p0) != 0) {
                            String p0 = ((HomeRoom) p0).getAvatar();
                            if (p0 == 0) {
                            }
                            List p0 = Collections.singletonList("");
                        } else {
                            List p0 = Collections.emptyList();
                        }
                        t.c(p0);
                    } else {
                        List p0 = Collections.emptyList();
                        t.c(p0);
                    }
                    return p0;
                }
            }
        }
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((HomeRoom) p1));
    }

    public com.bumptech.glide.j d(Object p0) {
        j p0 = this.h(((String) p0));
        return p0;
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.home.HomeRoom p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        View p0 = p0.getView(R.id.item_live_item_view);
        String v0 = p1.getAvatar();
        t.e(v0, "getAvatar(...)");
        j v0 = this.h(v0);
        ((HomeItemView) p0).b(p1, v0);
    }

    public com.bumptech.glide.j h(String p0) {
        t.f(p0, "avatar");
        t.e(this.mContext, "mContext");
        j p0 = h.U(this.mContext, p0);
        return p0;
    }

}