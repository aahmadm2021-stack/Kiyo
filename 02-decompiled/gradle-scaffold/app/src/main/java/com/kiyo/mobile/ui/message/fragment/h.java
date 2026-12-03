package com.kiyo.mobile.ui.message.fragment;

import java.util.List;

// Source file: SourceFile
public final class h implements com.netease.nimlib.sdk.Observer, java.io.Serializable {
    public final com.kiyo.mobile.ui.message.fragment.MessageListFragment a;

    public h(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0) {
        super();
        this.a = p0;
    }

    public final void onEvent(Object p0) {
        MessageListFragment.R3(this.a, ((List) p0));
    }

}