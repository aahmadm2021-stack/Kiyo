package com.kiyo.mobile.room;

import com.tongdaxing.xchat_core.manager.log.RoomEvent;

// Source file: SourceFile
public final class a implements ab.g {
    public final com.kiyo.mobile.room.RoomFrameActivity a;

    public a(com.kiyo.mobile.room.RoomFrameActivity p0) {
        super();
        this.a = p0;
    }

    public final void accept(Object p0) {
        RoomFrameActivity.q1(this.a, ((RoomEvent) p0));
    }

}