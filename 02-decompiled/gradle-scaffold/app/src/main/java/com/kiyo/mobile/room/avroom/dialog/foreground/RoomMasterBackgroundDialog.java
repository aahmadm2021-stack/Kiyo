package com.kiyo.mobile.room.avroom.dialog.foreground;

import android.view.View;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import h6.a;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class RoomMasterBackgroundDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.room.avroom.dialog.foreground.RoomMasterBackgroundDialog$a c;
    private com.juxiao.androidx.widget.DrawableTextView b;

    static {
        RoomMasterBackgroundDialog$a v0 = new RoomMasterBackgroundDialog$a(0);
        RoomMasterBackgroundDialog.c = v0;
    }

    public RoomMasterBackgroundDialog() {
        super();
    }

    public static void a4(com.kiyo.mobile.room.avroom.dialog.foreground.RoomMasterBackgroundDialog p0, android.view.View p1) {
        RoomMasterBackgroundDialog.b4(p0, p1);
    }

    private static final void b4(com.kiyo.mobile.room.avroom.dialog.foreground.RoomMasterBackgroundDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
    }

    protected void R3(android.view.View p0) {
        if (p0 != 0) {
            View p0 = p0.findViewById(R.id.dt_confirm);
        } else {
        }
        this.b = 0;
    }

    protected int U3() {
        return R.layout.dialog_layout_room_master_background;
    }

    protected void W3() {
        if (this.b != 0) {
            a v1 = new a(this);
            this.b.setOnClickListener(v1);
        }
    }

    // === Inner / Anonymous Class: RoomMasterBackgroundDialog$a ===
    // Source file: SourceFile
    public final class RoomMasterBackgroundDialog$a {
        private RoomMasterBackgroundDialog$a() {
            super();
        }

        public RoomMasterBackgroundDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.dialog.foreground.RoomMasterBackgroundDialog a() {
            RoomMasterBackgroundDialog v0 = new RoomMasterBackgroundDialog();
            return v0;
        }

    }
}
