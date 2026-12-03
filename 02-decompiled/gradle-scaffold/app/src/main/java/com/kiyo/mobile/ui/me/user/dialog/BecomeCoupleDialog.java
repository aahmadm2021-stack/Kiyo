package com.kiyo.mobile.ui.me.user.dialog;

import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.DialogFragment;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.f;
import h9.h;

// Source file: SourceFile
public final class BecomeCoupleDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.ui.me.user.dialog.BecomeCoupleDialog$a d;
    private androidx.appcompat.widget.AppCompatImageView b;
    private androidx.appcompat.widget.AppCompatImageView c;

    static {
        BecomeCoupleDialog$a v0 = new BecomeCoupleDialog$a(0);
        BecomeCoupleDialog.d = v0;
    }

    public BecomeCoupleDialog() {
        super();
    }

    protected void R3(android.view.View p0) {
        if (p0 != 0) {
            View v0 = p0.findViewById(R.id.iv_couple_gift);
            if (((AppCompatImageView) v0) != 0) {
                Integer v1 = Integer.valueOf(R.mipmap.ic_couple_gift);
                h.t(((AppCompatImageView) v0), v1);
            } else {
            }
            this.c = 0;
            if (p0 != 0) {
                View p0 = p0.findViewById(R.id.tv_confirm);
                if (((DrawableTextView) p0) != 0) {
                    BecomeCoupleDialog$initiateView$2 v0 = new BecomeCoupleDialog$initiateView$2(this);
                    c.l(((DrawableTextView) p0), v0);
                }
            }
        }
    }

    protected int U3() {
        return R.layout.dialog_layout_become_couple;
    }

    protected int V3() {
        return 17;
    }

    protected boolean X3() {
        return 1;
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            p0.setLayout(-2, -2);
        }
    }

    public void onDestroyView() {
        f.g(this.c);
        f.g(this.b);
        this.onDestroyView();
    }

    // === Inner / Anonymous Class: BecomeCoupleDialog$a ===
    // Source file: SourceFile
    public final class BecomeCoupleDialog$a {
        private BecomeCoupleDialog$a() {
            super();
        }

        public BecomeCoupleDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.me.user.dialog.BecomeCoupleDialog a() {
            BecomeCoupleDialog v0 = new BecomeCoupleDialog();
            return v0;
        }

    }
}
