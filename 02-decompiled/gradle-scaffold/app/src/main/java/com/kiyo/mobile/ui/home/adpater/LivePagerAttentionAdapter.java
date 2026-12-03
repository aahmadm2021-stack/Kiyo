package com.kiyo.mobile.ui.home.adpater;

import android.view.View;
import com.bumptech.glide.j;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.kiyo.mobile.ui.widget.HomeItemView;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import h9.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter<Lcom/tongdaxing/xchat_core/bean/home/HomeRoom;Lcom/chad/library/adapter/base/BaseViewHolder;>;Lcom/bumptech/glide/g$a;
public final class LivePagerAttentionAdapter extends com.chad.library.adapter.base.BaseMultiItemQuickAdapter implements com.bumptech.glide.g$a {
    public LivePagerAttentionAdapter() {
        super(0);
        this.addItemType(3, R.layout.item_home_chat_attention_empty);
        this.addItemType(0, R.layout.item_home_live_room);
        this.addItemType(4, R.layout.item_home_live_room_hot);
        i v0 = new i(this);
        this.setSpanSizeLookup(v0);
    }

    public static int g(com.kiyo.mobile.ui.home.adpater.LivePagerAttentionAdapter p0, androidx.recyclerview.widget.GridLayoutManager p1, int p2) {
        int p0 = LivePagerAttentionAdapter.h(p0, p1, p2);
        return p0;
    }

    private static final int h(com.kiyo.mobile.ui.home.adpater.LivePagerAttentionAdapter p0, androidx.recyclerview.widget.GridLayoutManager p1, int p2) {
        t.f(p0, "this$0");
        int p1 = p0.getItemViewType(p2);
        if (p1 != 3) {
            int p0 = p0.getItemViewType(p2);
            if (p0 == 4) {
            } else {
            } else {
            }
            return 2;
        }
    }

    private final void k(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.home.HomeRoom p1) {
        View p0 = p0.getView(R.id.item_live_item_view);
        String v0 = p1.getAvatar();
        t.e(v0, "getAvatar(...)");
        j v0 = this.j(v0);
        ((HomeItemView) p0).b(p1, v0);
    }

    private final void l(com.chad.library.adapter.base.BaseViewHolder p0) {
        int[] v0 = new int[]{R.id.iv_close};
        p0.addOnClickListener(v0);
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
                            if (((HomeRoom) p0).itemType == 0) {
                                String p0 = ((HomeRoom) p0).getAvatar();
                                if (p0 == 0) {
                                }
                                List p0 = Collections.singletonList("");
                            } else {
                                List p0 = Collections.emptyList();
                            }
                            t.c(p0);
                            List p0 = Collections.emptyList();
                            t.c(p0);
                            return p0;
                        }
                    }
                }
            }
        }
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.i(p0, ((HomeRoom) p1));
    }

    public com.bumptech.glide.j d(Object p0) {
        j p0 = this.j(((String) p0));
        return p0;
    }

    protected void i(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.home.HomeRoom p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        if (p1.itemType != 0) {
            if (p1.itemType != 4) {
            } else {
                this.l(p0);
                this.k(p0, 4);
            }
        }
    }

    public com.bumptech.glide.j j(String p0) {
        t.f(p0, "avatar");
        t.e(this.mContext, "mContext");
        j p0 = h.U(this.mContext, p0);
        return p0;
    }

    public final void m(int p0) {
        if (this.mData != 0) {
            if (p0 >= 0) {
                int v0 = this.mData.size();
                if (p0 >= v0) {
                } else {
                    int v0 = this.mData.size();
                    List v2 = this.mData.subList(p0, v0);
                    ArrayList v1 = new ArrayList(((Collection) v2));
                    this.mData.removeAll(v1);
                    this.notifyItemRangeRemoved(p0, v0);
                    this.notifyItemRangeChanged(p0, (v0 - p0));
                }
            }
        }
    }

}