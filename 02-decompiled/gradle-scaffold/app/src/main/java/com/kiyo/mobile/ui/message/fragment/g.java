package com.kiyo.mobile.ui.message.fragment;

import com.netease.nimlib.sdk.msg.model.RecentContact;

// Source file: SourceFile
public final class g implements com.netease.nimlib.sdk.Observer, java.io.Serializable {
    public final com.kiyo.mobile.ui.message.fragment.MessageListFragment a;

    public g(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0) {
        super();
        this.a = p0;
    }

    public final void onEvent(Object p0) {
        MessageListFragment.W3(this.a, ((RecentContact) p0));
    }

}