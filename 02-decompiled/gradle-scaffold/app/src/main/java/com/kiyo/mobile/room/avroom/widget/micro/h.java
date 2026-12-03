package com.kiyo.mobile.room.avroom.widget.micro;

// Source file: SourceFile
public final class h implements android.view.View$OnClickListener {
    public final com.tongdaxing.erban.libcommon.widget.image.RecycledImageView a;
    public final com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView b;

    public h(com.tongdaxing.erban.libcommon.widget.image.RecycledImageView p0, com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void onClick(android.view.View p0) {
        AudioMicroView.g(this.a, this.b, p0);
    }

}