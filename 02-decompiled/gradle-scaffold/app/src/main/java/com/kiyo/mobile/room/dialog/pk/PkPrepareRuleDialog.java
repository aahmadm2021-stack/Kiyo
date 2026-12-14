package com.kiyo.mobile.room.dialog.pk;

import com.kiyo.mobile.R;

import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatImageView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.erban.libcommon.ext.v;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;

public final class PkPrepareRuleDialog extends BaseCustomDialogFragment {
    private final v b = new v();
    static final /* synthetic */ j[] d = {u.f(new MutablePropertyReference1Impl(PkPrepareRuleDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/pk/OnPreparedPkStartDelegate;", 0))};
    public static final a c = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final PkPrepareRuleDialog a() {
            return new PkPrepareRuleDialog();
        }

        private a() {
        }
    }

    public static final class b extends qf.c {
        b() {
        }

        public void singleClick(View view) {
            c9.a aVarR5 = PkPrepareRuleDialog.this.R5();
            if (aVarR5 != null) {
                aVarR5.E3();
            }
            PkPrepareRuleDialog.this.dismiss();
        }
    }

    public static final class c extends qf.c {
        c() {
        }

        public void singleClick(View view) {
            c9.a aVarR5 = PkPrepareRuleDialog.this.R5();
            if (aVarR5 != null) {
                aVarR5.E3();
            }
            PkPrepareRuleDialog.this.dismiss();
        }
    }

    public final c9.a R5() {
        return (c9.a) this.b.a(this, d[0]);
    }

    private final void S5(c9.a aVar) {
        this.b.b(this, d[0], aVar);
    }

    protected void G5(View view) {
        AppCompatImageView appCompatImageViewFindViewById;
        View viewFindViewById;
        if (view != null && (viewFindViewById = view.findViewById(R.id.blank_close)) != null) {
            viewFindViewById.setOnClickListener(new b());
        }
        if (view == null || (appCompatImageViewFindViewById = view.findViewById(R.id.iv_close)) == null) {
            return;
        }
        appCompatImageViewFindViewById.setOnClickListener(new c());
    }

    protected int J5() {
        return R.layout.layout_dialog_pk_prepare_rule;
    }

    protected int K5() {
        return 80;
    }

    protected void O5(Window window) {
        WindowManager.LayoutParams attributes;
        super.O5(window);
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.dimAmount = 0.0f;
    }

    public final void Q5(c9.a aVar) {
        S5(aVar);
    }
}