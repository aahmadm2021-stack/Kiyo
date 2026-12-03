package com.kiyo.mobile.ui.message.fragment;

// Source file: SourceFile
public final class a implements com.netease.nim.uikit.common.ui.dialog.CustomAlertDialog$onSeparateItemClickListener {
    public final com.kiyo.mobile.ui.message.fragment.MessageListFragment a;
    public final int b;
    public final com.netease.nimlib.sdk.msg.model.RecentContact c;

    public a(com.kiyo.mobile.ui.message.fragment.MessageListFragment p0, int p1, com.netease.nimlib.sdk.msg.model.RecentContact p2) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
    }

    public final void onClick() {
        MessageListFragment.V3(this.a, this.b, this.c);
    }

}