package com.kiyo.mobile.ui.message.activity;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.user.FansInfo;
import com.tongdaxing.xchat_core.im.friend.IIMFriendCore;
import com.tongdaxing.xchat_core.wrapper.ItemListViewWrapper;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/wrapper/ItemListViewWrapper<Lcom/tongdaxing/xchat_core/bean/user/FansInfo;>;
public final class FansListItemListWrapper extends com.tongdaxing.xchat_core.wrapper.ItemListViewWrapper {
    private final androidx.fragment.app.FragmentActivity a;

    public FansListItemListWrapper(androidx.fragment.app.FragmentActivity p0, android.view.View p1) {
        t.f(p0, "_activity");
        t.f(p1, "_view");
        super(p0, p1);
        this.a = p0;
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.d(p0, ((FansInfo) p1));
    }

    public void d(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.user.FansInfo p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        int[] v1 = new int[]{R.id.attention_img};
        p0.addOnClickListener(v1);
        String v2 = p1.getNick();
        p0.setText(R.id.tv_userName, v2);
        View v0 = p0.getView(R.id.attention_img);
        t.e(v0, "getView(...)");
        IBaseCore v2 = CoreManager.getCore(IIMFriendCore.class);
        long v3 = p1.getUid();
        String v3 = String.valueOf(v3, v4);
        boolean v2 = ((IIMFriendCore) v2).isMyFriend(v3);
        ((AppCompatTextView) v0).setSelected(v2);
        p1.setMyFriend(v2);
        View p0 = p0.getView(R.id.imageView);
        t.e(p0, "getView(...)");
        String v3 = p1.getAvatar();
        h.h(((RecycledImageView) p0), v3, 1, 0, 0, 12, 0);
    }

    public void fillInItemsByPageIndex(java.util.List p0) {
        String v0 = this.a.getString(R.string.no_fan_text);
        this.fillInItemsByPageIndex(p0, 0, v0);
    }

    public int getLayoutResId() {
        return R.layout.fans_list_item;
    }

}