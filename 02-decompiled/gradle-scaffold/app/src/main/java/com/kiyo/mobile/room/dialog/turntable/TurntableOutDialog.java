package com.kiyo.mobile.room.dialog.turntable;

import com.kiyo.mobile.R;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.u;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.dialog.turntable.TurntableOutDialog;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import of.h;

public final class TurntableOutDialog extends BaseCustomDialogFragment {
    public static final a f = new a(null);
    private AppCompatTextView b;
    private RecycledImageView c;
    private String d = "";
    private String e = "";

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final TurntableOutDialog a(String str, String str2) {
            TurntableOutDialog turntableOutDialog = new TurntableOutDialog();
            Bundle bundle = new Bundle();
            bundle.putString("TURNTABLE_AVATAR", str);
            bundle.putString("TURNTABLE_NICK", str2);
            turntableOutDialog.setArguments(bundle);
            return turntableOutDialog;
        }

        private a() {
        }
    }

    public static final TurntableOutDialog Q5(String str, String str2) {
        return f.a(str, str2);
    }

    private final void S5() {
        ImageView imageView;
        TextView textView = this.b;
        View view = null;
        if (textView == null) {
            r.z("tvNick");
            textView = null;
        }
        textView.setText(this.e);
        ImageView imageView2 = this.c;
        if (imageView2 == null) {
            r.z("icAvater");
            imageView = null;
        } else {
            imageView = imageView2;
        }
        h.j(imageView, this.d, true, 0, 0, 12, (Object) null);
        View view2 = this.b;
        if (view2 == null) {
            r.z("tvNick");
        } else {
            view = view2;
        }
        view.postDelayed(new Runnable() { // from class: o9.w
            public final void run() {
                TurntableOutDialog.T5(this.a);
            }
        }, 1000L);
    }

    public static final void T5(TurntableOutDialog turntableOutDialog) {
        try {
            turntableOutDialog.dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void E5(Bundle bundle) {
        String str;
        String str2 = this.d;
        if (str2 == null || str2.length() == 0 || (str = this.e) == null || str.length() == 0) {
            this.d = bundle != null ? bundle.getString("TURNTABLE_AVATAR") : null;
            this.e = bundle != null ? bundle.getString("TURNTABLE_NICK") : null;
        }
    }

    protected void G5(View view) {
        r.h(view, "view");
        this.b = view.findViewById(R.id.tv_nick);
        this.c = view.findViewById(R.id.ic_avatar);
    }

    protected int J5() {
        return R.layout.dialog_turntable_out;
    }

    protected boolean M5() {
        return true;
    }

    protected void O5(Window window) {
        if (window != null) {
            window.setLayout(-1, -2);
        }
    }

    public final void R5(String str, String str2) {
        this.d = str;
        this.e = str2;
        S5();
    }

    public final void U5(u uVar) {
        r.h(uVar, "fragmentManager");
        try {
            super.show(uVar, TurntableOutDialog.class.getSimpleName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void initiate() {
        S5();
    }
}