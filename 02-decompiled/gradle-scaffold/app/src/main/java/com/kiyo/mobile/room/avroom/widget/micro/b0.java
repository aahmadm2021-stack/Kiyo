package com.kiyo.mobile.room.avroom.widget.micro;

// Source file: SourceFile
public final class b0 implements com.tongdaxing.xchat_core.manager.rtc.LinkvCdnView$OnPlayListener {
    public final com.kiyo.mobile.room.avroom.widget.micro.VideoOwnerMicroView a;
    public final String b;

    public b0(com.kiyo.mobile.room.avroom.widget.micro.VideoOwnerMicroView p0, String p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void onPlayEvent(int p0) {
        VideoOwnerMicroView.b(this.a, this.b, p0);
    }

}