package com.kiyo.mobile.room.avroom.widget.gift;

// Source file: SourceFile
public final class a implements Runnable {
    public final com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView a;
    public final com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo b;

    public a(com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView p0, com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void run() {
        GiftLazyView.b(this.a, this.b);
    }

}