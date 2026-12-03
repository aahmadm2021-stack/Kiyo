package com.kiyo.mobile.ui.message.fragment;

import com.netease.nimlib.sdk.msg.model.IMMessage;

// Source file: SourceFile
public final class f implements com.netease.nimlib.sdk.Observer, java.io.Serializable {
    public final com.kiyo.mobile.ui.message.fragment.MessageListFragment a;

    public f(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0) {
        super();
        this.a = p0;
    }

    public final void onEvent(Object p0) {
        MessageListFragment.P3(this.a, ((IMMessage) p0));
    }

}