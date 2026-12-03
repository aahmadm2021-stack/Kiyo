package com.kiyo.mobile.room.avroom.fragment.base;

// Source file: SourceFile
public final class s implements android.content.DialogInterface$OnDismissListener {
    public final com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment a;

    public s(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0) {
        super();
        this.a = p0;
    }

    public final void onDismiss(android.content.DialogInterface p0) {
        BaseRoomDetailFragment.f4(this.a, p0);
    }

}