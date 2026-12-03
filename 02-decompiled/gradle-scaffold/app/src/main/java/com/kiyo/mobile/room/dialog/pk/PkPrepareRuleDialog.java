package com.kiyo.mobile.room.dialog.pk;

import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.widget.pk.a;
import com.tongdaxing.erban.libcommon.ext.n;
import j9.c;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;

// Source file: SourceFile
public final class PkPrepareRuleDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.room.dialog.pk.PkPrepareRuleDialog$a c;
    static final kotlin.reflect.j[] d;
    private final com.tongdaxing.erban.libcommon.ext.n b;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(PkPrepareRuleDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/pk/OnPreparedPkStartDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        PkPrepareRuleDialog.d = new j[][1];
        PkPrepareRuleDialog$a v0 = new PkPrepareRuleDialog$a(0);
        PkPrepareRuleDialog.c = v0;
    }

    public PkPrepareRuleDialog() {
        super();
        n v0 = new n();
        this.b = v0;
    }

    public static final com.kiyo.mobile.room.avroom.widget.pk.a a4(com.kiyo.mobile.room.dialog.pk.PkPrepareRuleDialog p0) {
        a p0 = p0.c4();
        return p0;
    }

    private final com.kiyo.mobile.room.avroom.widget.pk.a c4() {
        Object v0 = this.b.a(this, PkPrepareRuleDialog.d[0]);
        return ((a) v0);
    }

    private final void d4(com.kiyo.mobile.room.avroom.widget.pk.a p0) {
        this.b.b(this, PkPrepareRuleDialog.d[0], p0);
    }

    protected void R3(android.view.View p0) {
        if (p0 != 0) {
            View p0 = p0.findViewById(R.id.iv_close);
            if (((AppCompatImageView) p0) != 0) {
                PkPrepareRuleDialog$b v0 = new PkPrepareRuleDialog$b(this);
                ((AppCompatImageView) p0).setOnClickListener(v0);
            }
        }
    }

    protected int U3() {
        return R.layout.layout_dialog_pk_prepare_rule;
    }

    protected int V3() {
        return 80;
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            WindowManager$LayoutParams v0 = p0.getAttributes();
            if (v0 == 0) {
            } else {
                v0.dimAmount = 0;
            }
            p0.setLayout(-1, -2);
        }
    }

    public final void b4(com.kiyo.mobile.room.avroom.widget.pk.a p0) {
        this.d4(p0);
    }

    // === Inner / Anonymous Class: PkPrepareRuleDialog$a ===
    // Source file: SourceFile
    public final class PkPrepareRuleDialog$a {
        private PkPrepareRuleDialog$a() {
            super();
        }

        public PkPrepareRuleDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.dialog.pk.PkPrepareRuleDialog a() {
            PkPrepareRuleDialog v0 = new PkPrepareRuleDialog();
            return v0;
        }

    }

    // === Inner / Anonymous Class: PkPrepareRuleDialog$b ===
    // Source file: SourceFile
    public final class PkPrepareRuleDialog$b extends j9.c {
        final com.kiyo.mobile.room.dialog.pk.PkPrepareRuleDialog a;

        PkPrepareRuleDialog$b(com.kiyo.mobile.room.dialog.pk.PkPrepareRuleDialog p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            a p0 = PkPrepareRuleDialog.a4(this.a);
            if (p0 != 0) {
                p0.S0();
            }
            this.a.dismiss();
        }

    }
}
