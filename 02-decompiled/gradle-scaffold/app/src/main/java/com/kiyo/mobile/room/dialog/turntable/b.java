package com.kiyo.mobile.room.dialog.turntable;

// Source file: SourceFile
public final class b implements com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    public final com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog a;

    public b(com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog p0) {
        super();
        this.a = p0;
    }

    public final void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        TurntableCreateDialog.i4(this.a, p0, p1, p2);
    }

}