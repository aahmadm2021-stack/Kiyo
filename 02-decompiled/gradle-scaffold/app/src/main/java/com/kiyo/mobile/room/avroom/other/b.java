package com.kiyo.mobile.room.avroom.other;

// Source file: SourceFile
public final class b implements n9.a$a {
    public final com.tongdaxing.xchat_core.bean.IMChatRoomMember a;
    public final android.content.Context b;
    public final long c;
    public final String d;
    public final String e;

    public b(com.tongdaxing.xchat_core.bean.IMChatRoomMember p0, android.content.Context p1, long p2, String p3, String p4) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = p4;
        this.e = p5;
    }

    public final void onClick() {
        ButtonItemFactory.j(this.a, this.b, this.c, v3, this.d, this.e);
    }

}