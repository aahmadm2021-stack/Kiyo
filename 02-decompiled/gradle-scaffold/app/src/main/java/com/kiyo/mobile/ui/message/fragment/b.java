package com.kiyo.mobile.ui.message.fragment;

// Source file: SourceFile
public final class b implements com.netease.nim.uikit.common.ui.dialog.CustomAlertDialog$onSeparateItemClickListener {
    public final com.kiyo.mobile.ui.message.fragment.MessageListFragment a;
    public final com.netease.nimlib.sdk.msg.model.RecentContact b;

    public b(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0, com.netease.nimlib.sdk.msg.model.RecentContact p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void onClick() {
        MessageListFragment.X3(this.a, this.b);
    }

}