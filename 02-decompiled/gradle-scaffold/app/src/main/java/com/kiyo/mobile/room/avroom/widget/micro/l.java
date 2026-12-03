package com.kiyo.mobile.room.avroom.widget.micro;

// Source file: SourceFile
public abstract interface l {
    public abstract void E2();

    public abstract void M2();

    public abstract void O();

    public abstract void Y1(com.tongdaxing.xchat_core.bean.IMChatRoomMember p0);

    public abstract void s1();

    public abstract void u1();

    public abstract void v3();

    public abstract void z();

    // === Inner / Anonymous Class: l$a ===
    // Source file: SourceFile
    public abstract class l$a {
        public static void a(com.kiyo.mobile.room.avroom.widget.micro.l p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1, int p2, Object p3) {
            if (p3 == 0) {
                if ((p2 & 1) != 0) {
                }
                p0.Y1(0);
                return;
            }
            UnsupportedOperationException p0 = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: audioMicroViewDelegateOnlineItemSelected");
            throw p0;
        }

    }
}
