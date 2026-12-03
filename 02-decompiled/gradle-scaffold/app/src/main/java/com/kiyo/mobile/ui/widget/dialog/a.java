package com.kiyo.mobile.ui.widget.dialog;

import com.tongdaxing.xchat_core.manager.log.RoomEvent;

// Source file: SourceFile
public final class a implements ab.g {
    public final com.kiyo.mobile.ui.widget.dialog.MicroApplyListDialog a;

    public a(com.kiyo.mobile.ui.widget.dialog.MicroApplyListDialog p0) {
        super();
        this.a = p0;
    }

    public final void accept(Object p0) {
        MicroApplyListDialog.S3(this.a, ((RoomEvent) p0));
    }

}