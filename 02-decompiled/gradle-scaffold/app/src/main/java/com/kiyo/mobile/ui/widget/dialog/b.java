package com.kiyo.mobile.ui.widget.dialog;

// Source file: SourceFile
public final class b implements android.widget.CompoundButton$OnCheckedChangeListener {
    public final com.kiyo.mobile.ui.widget.dialog.MicroApplyListDialog a;

    public b(com.kiyo.mobile.ui.widget.dialog.MicroApplyListDialog p0) {
        super();
        this.a = p0;
    }

    public final void onCheckedChanged(android.widget.CompoundButton p0, boolean p1) {
        MicroApplyListDialog.R3(this.a, p0, p1);
    }

}