package com.kiyo.mobile.room.avroom.fragment.base;

// Source file: SourceFile
public final class b0 implements android.content.DialogInterface$OnDismissListener {
    public final com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment a;

    public b0(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0) {
        super();
        this.a = p0;
    }

    public final void onDismiss(android.content.DialogInterface p0) {
        BaseRoomDetailFragment.V3(this.a, p0);
    }

}