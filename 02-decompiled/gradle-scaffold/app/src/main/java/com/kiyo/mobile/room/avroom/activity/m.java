package com.kiyo.mobile.room.avroom.activity;

// Source file: SourceFile
public final class m implements android.content.DialogInterface$OnCancelListener {
    public final com.kiyo.mobile.room.avroom.activity.RoomChoosePhotoActivity a;

    public m(com.kiyo.mobile.room.avroom.activity.RoomChoosePhotoActivity p0) {
        super();
        this.a = p0;
    }

    public final void onCancel(android.content.DialogInterface p0) {
        RoomChoosePhotoActivity.q1(this.a, p0);
    }

}