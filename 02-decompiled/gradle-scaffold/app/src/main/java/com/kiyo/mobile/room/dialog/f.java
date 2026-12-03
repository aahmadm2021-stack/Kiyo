package com.kiyo.mobile.room.dialog;

import com.tongdaxing.erban.libcommon.widget.dialog.j;

// Source file: SourceFile
public final class f implements com.tongdaxing.erban.libcommon.widget.dialog.i$c {
    public final com.kiyo.mobile.room.dialog.PersonalChatFragment a;
    public final long b;
    public final com.netease.nimlib.sdk.msg.model.IMMessage c;

    public f(com.kiyo.mobile.room.dialog.PersonalChatFragment p0, long p1, com.netease.nimlib.sdk.msg.model.IMMessage p2) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p3;
    }

    public final void a() {
        PersonalChatFragment.Q3(this.a, this.b, v2, this.c);
    }

    public void onCancel() {
        j.a(this);
    }

}