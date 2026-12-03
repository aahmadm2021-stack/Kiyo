package com.kiyo.mobile.room.avroom.dialog.background;

import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import e6.e;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class UploadCustomRoomBackgroundDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.room.avroom.dialog.background.UploadCustomRoomBackgroundDialog$a b;

    static {
        UploadCustomRoomBackgroundDialog$a v0 = new UploadCustomRoomBackgroundDialog$a(0);
        UploadCustomRoomBackgroundDialog.b = v0;
    }

    public UploadCustomRoomBackgroundDialog() {
        super();
    }

    public static void a4(com.kiyo.mobile.room.avroom.dialog.background.UploadCustomRoomBackgroundDialog p0, android.view.View p1) {
        UploadCustomRoomBackgroundDialog.b4(p0, p1);
    }

    private static final void b4(com.kiyo.mobile.room.avroom.dialog.background.UploadCustomRoomBackgroundDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
    }

    protected void R3(android.view.View p0) {
        if (p0 != 0) {
            View v0 = p0.findViewById(R.id.tv_success_tip);
            if (((AppCompatTextView) v0) != 0) {
                String v1 = this.getString(R.string.upload_success_audit);
                Spanned v1 = Html.fromHtml(v1);
                ((AppCompatTextView) v0).setText(v1);
            }
        }
        if (p0 != 0) {
            View p0 = p0.findViewById(R.id.root_layout);
            if (p0 != 0) {
                e v0 = new e(this);
                p0.setOnClickListener(v0);
            }
        }
    }

    protected int U3() {
        return R.layout.dialog_layout_upload_custom_room_background;
    }

    protected int V3() {
        return 17;
    }

    protected boolean X3() {
        return 1;
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            int v0 = DisplayUtils.getScreenHeight(this.a);
            p0.setLayout(-1, v0);
        }
    }

    // === Inner / Anonymous Class: UploadCustomRoomBackgroundDialog$a ===
    // Source file: SourceFile
    public final class UploadCustomRoomBackgroundDialog$a {
        private UploadCustomRoomBackgroundDialog$a() {
            super();
        }

        public UploadCustomRoomBackgroundDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.dialog.background.UploadCustomRoomBackgroundDialog a() {
            UploadCustomRoomBackgroundDialog v0 = new UploadCustomRoomBackgroundDialog();
            return v0;
        }

    }
}
