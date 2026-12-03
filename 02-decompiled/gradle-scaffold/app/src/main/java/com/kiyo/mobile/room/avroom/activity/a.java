package com.kiyo.mobile.room.avroom.activity;

import com.tongdaxing.erban.libcommon.widget.dialog.j;

// Source file: SourceFile
public final class a implements com.tongdaxing.erban.libcommon.widget.dialog.i$c {
    public final com.kiyo.mobile.room.avroom.activity.AudioRoomBlackListActivity a;
    public final com.tongdaxing.xchat_core.bean.IMChatRoomMember b;

    public a(com.kiyo.mobile.room.avroom.activity.AudioRoomBlackListActivity p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void a() {
        AudioRoomBlackListActivity.d2(this.a, this.b);
    }

    public void onCancel() {
        j.a(this);
    }

}