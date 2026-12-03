package com.kiyo.mobile.room.avroom.other;

// Source file: SourceFile
public final class h implements n9.a$a {
    public final com.tongdaxing.xchat_core.bean.IMChatRoomMember a;
    public final android.content.Context b;

    public h(com.tongdaxing.xchat_core.bean.IMChatRoomMember p0, android.content.Context p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void onClick() {
        ButtonItemFactory.b(this.a, this.b);
    }

}