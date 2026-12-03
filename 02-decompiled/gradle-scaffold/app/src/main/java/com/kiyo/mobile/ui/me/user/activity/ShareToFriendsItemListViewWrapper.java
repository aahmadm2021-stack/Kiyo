package com.kiyo.mobile.ui.me.user.activity;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.share.ShareMemberInfo;
import com.tongdaxing.xchat_core.wrapper.ItemListViewWrapper;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/wrapper/ItemListViewWrapper<Lcom/tongdaxing/xchat_core/share/ShareMemberInfo;>;
public class ShareToFriendsItemListViewWrapper extends com.tongdaxing.xchat_core.wrapper.ItemListViewWrapper {
    private final androidx.fragment.app.FragmentActivity a;
    private int b;

    public ShareToFriendsItemListViewWrapper(androidx.fragment.app.FragmentActivity p0, android.view.View p1) {
        t.f(p0, "_activity");
        t.f(p1, "_view");
        super(p0, p1);
        this.a = p0;
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.d(p0, ((ShareMemberInfo) p1));
    }

    public void d(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.share.ShareMemberInfo p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        View v0 = p0.getView(R.id.iv_avatar);
        String v2 = p1.getAvatar();
        h.h(((ImageView) v0), v2, 1, 0, 0, 12, 0);
        boolean v0 = p1.isSelect();
        if (v0 != 0) {
        } else {
        }
        p0.setImageResource(R.id.iv_choice_state, R.mipmap.ic_share_item_state_normal);
        long v0 = p1.getErbanNo();
        String v0 = String.valueOf(v0, R.id.iv_choice_state);
        p0.setText(R.id.tv_ids, v0);
        String p1 = p1.getNick();
        p0.setText(R.id.tv_nick, p1);
    }

    public final boolean e() {
        if (this.b > 0) {
        } else {
        }
        return 0;
    }

    public boolean enableRefresh() {
        return 0;
    }

    public void f(com.tongdaxing.xchat_core.share.ShareMemberInfo p0, int p1) {
        t.f(p0, "data");
        boolean v0 = p0.isSelect();
        if (v0 != 0) {
            this.b = (this.b + -1);
        } else {
            this.b = (this.b + 1);
        }
        boolean v0 = p0.isSelect();
        p0.setSelect((v0 ^ 1));
        this.notifyItemChanged(p0, p1);
    }

    public void fillInItemsByPageIndex(java.util.List p0) {
        int v0 = this.getCurrentPage();
        int v1 = this.setDefaultPageStart();
        if (v0 == v1) {
            this.b = 0;
        }
        String v0 = this.a.getString(R.string.no_attention_text);
        this.fillInItemsByPageIndex(p0, 0, v0);
    }

    public int getLayoutResId() {
        return R.layout.activity_share_to_list_item;
    }

    public void notifyItemChanged(Object p0, int p1) {
        this.f(((ShareMemberInfo) p0), p1);
    }

    public int setDefaultPageStart() {
        return 0;
    }

}