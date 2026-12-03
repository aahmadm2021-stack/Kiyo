package com.kiyo.mobile.base.activity;

import com.tongdaxing.xchat_core.manager.log.RoomEvent;

// Source file: SourceFile
public final class b implements ab.g {
    public final com.kiyo.mobile.base.activity.BaseMvpActivity a;

    public b(com.kiyo.mobile.base.activity.BaseMvpActivity p0) {
        super();
        this.a = p0;
    }

    public final void accept(Object p0) {
        BaseMvpActivity.g1(this.a, ((RoomEvent) p0));
    }

}