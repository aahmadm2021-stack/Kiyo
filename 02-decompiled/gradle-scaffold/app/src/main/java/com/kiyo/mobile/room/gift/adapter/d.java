package com.kiyo.mobile.room.gift.adapter;

// Source file: SourceFile
public final class d implements Runnable {
    public final com.kiyo.mobile.room.avroom.widget.rank.MarqueeTextView a;
    public final boolean b;

    public d(com.kiyo.mobile.room.avroom.widget.rank.MarqueeTextView p0, boolean p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void run() {
        GiftPagerListItemAdapter.e(this.a, this.b);
    }

}