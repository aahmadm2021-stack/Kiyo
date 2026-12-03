package com.kiyo.mobile.room.avroom.activity;

// Source file: SourceFile
public final class w implements android.widget.CompoundButton$OnCheckedChangeListener {
    public final com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity a;

    public w(com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity p0) {
        super();
        this.a = p0;
    }

    public final void onCheckedChanged(android.widget.CompoundButton p0, boolean p1) {
        RoomSettingsActivity.u1(this.a, p0, p1);
    }

}