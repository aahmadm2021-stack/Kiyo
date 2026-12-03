package com.kiyo.mobile.room.dialog;

import com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo;

// Source file: SourceFile
public abstract class c {
    public static com.kiyo.mobile.base.fragment.BaseDialogFragment a(com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo p0, com.kiyo.mobile.room.dialog.c$a p1) {
        int v0 = p0.getStatus();
        if (v0 != 1) {
            if (v0 != 2) {
                String p0 = p0.getMessage();
                LianMicroCloseDialog p0 = LianMicroCloseDialog.Q3(p0);
            } else {
                LianMicroWaitDialog p0 = LianMicroWaitDialog.S3(p0, p1);
                LianMicroApplyDialog p0 = LianMicroApplyDialog.V3(p0, p1);
            }
            return p0;
        }
    }

    // === Inner / Anonymous Class: c$a ===
    // Source file: SourceFile
    public abstract interface c$a {
        public abstract void a();

        public abstract void b();

        public abstract void c();

    }
}
