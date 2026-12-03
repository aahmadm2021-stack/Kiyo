package com.kiyo.mobile.room.dialog.turntable;

import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import h9.h;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class TurntableOutDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.room.dialog.turntable.TurntableOutDialog$a f;
    private String b;
    private String c;
    private androidx.appcompat.widget.AppCompatTextView d;
    private com.tongdaxing.erban.libcommon.widget.image.RecycledImageView e;

    static {
        TurntableOutDialog$a v0 = new TurntableOutDialog$a(0);
        TurntableOutDialog.f = v0;
    }

    public TurntableOutDialog(String p0, String p1) {
        super();
        this.b = p0;
        this.c = p1;
    }

    public static void a4(com.kiyo.mobile.room.dialog.turntable.TurntableOutDialog p0) {
        TurntableOutDialog.g4(p0);
    }

    public static void b4(com.kiyo.mobile.room.dialog.turntable.TurntableOutDialog p0, android.view.View p1) {
        TurntableOutDialog.c4(p0, p1);
    }

    private static final void c4(com.kiyo.mobile.room.dialog.turntable.TurntableOutDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
    }

    public static final com.kiyo.mobile.room.dialog.turntable.TurntableOutDialog d4(String p0, String p1) {
        TurntableOutDialog p0 = TurntableOutDialog.f.a(p0, p1);
        return p0;
    }

    private final void f4() {
        if (this.d == 0) {
            t.x("tvNick");
        }
        0.setText(this.c);
        if (this.e == 0) {
            t.x("icAvater");
        } else {
        }
        h.h("icAvater", this.b, 1, 0, 0, 12, 0);
        if (this.d == 0) {
            t.x("tvNick");
        } else {
        }
        s v0 = new s(this);
        this.d.postDelayed(v0, 1000, this.b);
    }

    private static final void g4(com.kiyo.mobile.room.dialog.turntable.TurntableOutDialog p0) {
        t.f(p0, "this$0");
        try {
            p0.dismiss();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void R3(android.view.View p0) {
        t.f(p0, "view");
        View v0 = p0.findViewById(R.id.tv_nick);
        t.e(v0, "findViewById(...)");
        this.d = ((AppCompatTextView) v0);
        View v0 = p0.findViewById(R.id.ic_avatar);
        t.e(v0, "findViewById(...)");
        this.e = ((RecycledImageView) v0);
        r v0 = new r(this);
        p0.setOnClickListener(v0);
    }

    protected int U3() {
        return R.layout.dialog_turntable_out;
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

    public final void e4(String p0, String p1) {
        this.b = p0;
        this.c = p1;
        this.f4();
    }

    public final void h4(androidx.fragment.app.FragmentManager p0) {
        t.f(p0, "fragmentManager");
        try {
            String v0 = TurntableOutDialog.class.getSimpleName();
            this.show(p0, v0);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void initiate() {
        this.f4();
    }

    // === Inner / Anonymous Class: TurntableOutDialog$a ===
    // Source file: SourceFile
    public final class TurntableOutDialog$a {
        private TurntableOutDialog$a() {
            super();
        }

        public TurntableOutDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.dialog.turntable.TurntableOutDialog a(String p0, String p1) {
            TurntableOutDialog v0 = new TurntableOutDialog(p0, p1);
            return v0;
        }

    }
}
