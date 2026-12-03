package com.kiyo.mobile.room.avroom.holder;

import kotlin.jvm.internal.t;

// Source file: SourceFile
public abstract class a extends androidx.recyclerview.widget.RecyclerView$ViewHolder implements android.view.View$OnClickListener, android.view.View$OnLongClickListener {
    private com.kiyo.mobile.room.avroom.other.o a;

    public a(android.view.View p0) {
        t.f(p0, "itemView");
        super(p0);
    }

    public abstract void b(com.tongdaxing.xchat_core.bean.RoomQueueInfo p0, int p1);

    public abstract void c(com.tongdaxing.xchat_core.bean.RoomQueueInfo p0, int p1);

    public void d() {
        this.a = 0;
    }

    protected final com.kiyo.mobile.room.avroom.other.o e() {
        return this.a;
    }

    public final void f(com.kiyo.mobile.room.avroom.other.o p0) {
        this.a = p0;
    }

}