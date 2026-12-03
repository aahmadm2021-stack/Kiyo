package com.kiyo.mobile.room.gift.dialog;

import android.content.Context;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseDialogFragment;
import com.kiyo.mobile.base.fragment.BaseTransparentDialogFragment;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.tongdaxing.erban.databinding.DialogLackOfCandyBinding;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import d7.a;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.j;
import kotlin.reflect.l;

// Source file: SourceFile
public final class LackOfCandyDialog extends com.kiyo.mobile.base.fragment.BaseTransparentDialogFragment {
    public static final com.kiyo.mobile.room.gift.dialog.LackOfCandyDialog$a c;
    static final kotlin.reflect.j[] d;
    private final com.hi.dhl.binding.databind.b b;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(LackOfCandyDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogLackOfCandyBinding;", 0);
        l v1 = w.h(v1);
        new j[][1][0] = v1;
        LackOfCandyDialog.d = new j[][1];
        LackOfCandyDialog$a v0 = new LackOfCandyDialog$a(0);
        LackOfCandyDialog.c = v0;
    }

    public LackOfCandyDialog() {
        super();
        new b().<init>(DialogLackOfCandyBinding.class, this, 0, 4, 0);
        this.b = new b();
    }

    public static void T3(com.kiyo.mobile.room.gift.dialog.LackOfCandyDialog p0, android.view.View p1) {
        LackOfCandyDialog.W3(p0, p1);
    }

    private final com.tongdaxing.erban.databinding.DialogLackOfCandyBinding U3() {
        ViewDataBinding v0 = this.b.f(this, LackOfCandyDialog.d[0]);
        return ((DialogLackOfCandyBinding) v0);
    }

    public static final com.kiyo.mobile.room.gift.dialog.LackOfCandyDialog V3() {
        LackOfCandyDialog v0 = LackOfCandyDialog.c.a();
        return v0;
    }

    private static final void W3(com.kiyo.mobile.room.gift.dialog.LackOfCandyDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        Context v0 = p0.requireContext();
        t.e(v0, "requireContext(...)");
        CommonWebViewActivity.x.b(v0, BaseUrl.MISSION_CENTER);
        p0.dismiss();
    }

    protected int Q3() {
        return R.layout.dialog_lack_of_candy;
    }

    public void onViewCreated(android.view.View p0, android.os.Bundle p1) {
        t.f(p0, "view");
        this.onViewCreated(p0, p1);
        DialogLackOfCandyBinding p0 = this.U3();
        a p1 = new a(this);
        p0.tvMission.setOnClickListener(p1);
    }

    // === Inner / Anonymous Class: LackOfCandyDialog$a ===
    // Source file: SourceFile
    public final class LackOfCandyDialog$a {
        private LackOfCandyDialog$a() {
            super();
        }

        public LackOfCandyDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.gift.dialog.LackOfCandyDialog a() {
            LackOfCandyDialog v0 = new LackOfCandyDialog();
            return v0;
        }

    }
}
