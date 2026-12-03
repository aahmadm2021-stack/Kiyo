package com.kiyo.mobile.room.avroom.widget.micro;

// Source file: SourceFile
public final class a0 implements Runnable {
    public final com.kiyo.mobile.room.avroom.widget.micro.VideoOwnerMicroView a;
    public final String b;

    public a0(com.kiyo.mobile.room.avroom.widget.micro.VideoOwnerMicroView p0, String p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void run() {
        VideoOwnerMicroView.a(this.a, this.b);
    }

}