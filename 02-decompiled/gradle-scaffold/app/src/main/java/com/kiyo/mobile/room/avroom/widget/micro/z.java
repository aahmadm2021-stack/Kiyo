package com.kiyo.mobile.room.avroom.widget.micro;

// Source file: SourceFile
public final class z implements Runnable {
    public final com.kiyo.mobile.room.avroom.widget.micro.VideoOwnerMicroView a;
    public final boolean b;
    public final String c;

    public z(com.kiyo.mobile.room.avroom.widget.micro.VideoOwnerMicroView p0, boolean p1, String p2) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
    }

    public final void run() {
        VideoOwnerMicroView.c(this.a, this.b, this.c);
    }

}