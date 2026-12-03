package com.kiyo.mobile.room.avroom.activity;

import com.tongdaxing.erban.libcommon.widget.dialog.j;

// Source file: SourceFile
public final class q implements com.tongdaxing.erban.libcommon.widget.dialog.i$c {
    public final com.kiyo.mobile.room.avroom.activity.RoomManagerListActivity a;
    public final int b;
    public final com.tongdaxing.xchat_core.bean.IMChatRoomMember c;

    public q(com.kiyo.mobile.room.avroom.activity.RoomManagerListActivity p0, int p1, com.tongdaxing.xchat_core.bean.IMChatRoomMember p2) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
    }

    public final void a() {
        RoomManagerListActivity.d2(this.a, this.b, this.c);
    }

    public void onCancel() {
        j.a(this);
    }

}