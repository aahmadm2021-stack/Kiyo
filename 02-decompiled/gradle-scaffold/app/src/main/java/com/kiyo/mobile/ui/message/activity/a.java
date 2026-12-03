package com.kiyo.mobile.ui.message.activity;

import com.tongdaxing.erban.libcommon.widget.dialog.j;

// Source file: SourceFile
public final class a implements com.tongdaxing.erban.libcommon.widget.dialog.i$c {
    public final com.kiyo.mobile.ui.message.activity.BlackListActivity a;
    public final com.tongdaxing.xchat_core.bean.msg.BlackListInfo$ListBean b;

    public a(com.kiyo.mobile.ui.message.activity.BlackListActivity p0, com.tongdaxing.xchat_core.bean.msg.BlackListInfo$ListBean p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void a() {
        BlackListActivity.d2(this.a, this.b);
    }

    public void onCancel() {
        j.a(this);
    }

}