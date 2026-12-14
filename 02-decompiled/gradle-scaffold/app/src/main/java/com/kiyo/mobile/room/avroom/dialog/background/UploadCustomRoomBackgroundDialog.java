package com.kiyo.mobile.room.avroom.dialog.background;

import android.text.Html;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.dialog.background.UploadCustomRoomBackgroundDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.ext.b;
import com.tongdaxing.erban.libcommon.ext.r;
import kotlin.jvm.internal.k;
import kotlin.q;
import vh.l;

public final class UploadCustomRoomBackgroundDialog extends BaseCustomDialogFragment {
    public static final a b = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final UploadCustomRoomBackgroundDialog a() {
            return new UploadCustomRoomBackgroundDialog();
        }

        private a() {
        }
    }

    public static final q R5(final UploadCustomRoomBackgroundDialog uploadCustomRoomBackgroundDialog, r rVar) {
        kotlin.jvm.internal.r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: s7.k
            public final Object invoke(Object obj) {
                return UploadCustomRoomBackgroundDialog.S5(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q S5(UploadCustomRoomBackgroundDialog uploadCustomRoomBackgroundDialog, View view) {
        uploadCustomRoomBackgroundDialog.dismiss();
        return q.a;
    }

    protected void G5(View view) {
        DrawableTextView drawableTextViewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById;
        if (view != null && (appCompatTextViewFindViewById = view.findViewById(R.id.tv_success_tip)) != null) {
            appCompatTextViewFindViewById.setText(Html.fromHtml(getString(R.string.upload_success_audit)));
        }
        if (view == null || (drawableTextViewFindViewById = view.findViewById(R.id.btn)) == null) {
            return;
        }
        b.k(drawableTextViewFindViewById, new l() { // from class: s7.j
            public final Object invoke(Object obj) {
                return UploadCustomRoomBackgroundDialog.R5(this.a, (r) obj);
            }
        });
    }

    protected int J5() {
        return R.layout.dialog_layout_upload_custom_room_background;
    }

    protected int K5() {
        return 17;
    }

    protected boolean M5() {
        return true;
    }

    protected void O5(Window window) {
        if (window != null) {
            window.setLayout(-2, -2);
        }
    }
}