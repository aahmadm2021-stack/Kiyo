package com.kiyo.mobile.ui.home.dialog;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseDialogFragment;
import com.kiyo.mobile.base.fragment.BaseTransparentDialogFragment;
import com.kiyo.mobile.ui.home.adpater.SignInMissionAdapter;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.erban.databinding.DialogSignInMissionBinding;
import com.tongdaxing.erban.libcommon.ext.n;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.reflect.l;

// Source file: SourceFile
public final class SignInMissionDialog extends com.kiyo.mobile.base.fragment.BaseTransparentDialogFragment {
    public static final com.kiyo.mobile.ui.home.dialog.SignInMissionDialog$a f;
    static final kotlin.reflect.j[] g;
    private boolean b;
    private final com.tongdaxing.erban.libcommon.ext.n c;
    private final com.hi.dhl.binding.databind.b d;
    private final kotlin.f e;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(SignInMissionDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/ui/home/dialog/SignInMissionDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][2][0] = v1;
        PropertyReference1Impl v1 = new PropertyReference1Impl(SignInMissionDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogSignInMissionBinding;", 0);
        l v1 = w.h(v1);
        new j[][2][1] = v1;
        SignInMissionDialog.g = new j[][2];
        SignInMissionDialog$a v0 = new SignInMissionDialog$a(0);
        SignInMissionDialog.f = v0;
    }

    public SignInMissionDialog() {
        super();
        n v0 = new n();
        this.c = v0;
        new b().<init>(DialogSignInMissionBinding.class, this, 0, 4, 0);
        this.d = new b();
        SignInMissionDialog$result$2 v1 = new SignInMissionDialog$result$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v1);
        this.e = v0;
    }

    public static void T3(com.kiyo.mobile.ui.home.dialog.SignInMissionDialog p0, android.view.View p1) {
        SignInMissionDialog.Y3(p0, p1);
    }

    private final java.util.List U3() {
        Object v0 = this.e.getValue();
        return ((List) v0);
    }

    private final com.tongdaxing.erban.databinding.DialogSignInMissionBinding V3() {
        ViewDataBinding v0 = this.d.f(this, SignInMissionDialog.g[1]);
        return ((DialogSignInMissionBinding) v0);
    }

    private final void X3(androidx.recyclerview.widget.RecyclerView p0, java.util.List p1) {
        Context v1 = this.requireContext();
        LinearLayoutManager v0 = new LinearLayoutManager(v1, 0, 0);
        p0.setLayoutManager(v0);
        p0.setHasFixedSize(1);
        Resources v1 = p0.getResources();
        int v1 = v1.getDimensionPixelOffset(R.dimen.dp_7);
        SpacingDecoration v0 = new SpacingDecoration(v1, 0, 0);
        p0.addItemDecoration(v0);
        SignInMissionAdapter v0 = new SignInMissionAdapter(p1);
        p0.setAdapter(v0);
    }

    private static final void Y3(com.kiyo.mobile.ui.home.dialog.SignInMissionDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        h p1 = p0.W3();
        if (p1 != 0) {
            p1.X();
        }
        p0.b = 1;
        p0.dismiss();
    }

    protected int Q3() {
        return R.layout.dialog_sign_in_mission;
    }

    public final com.kiyo.mobile.ui.home.dialog.h W3() {
        Object v0 = this.c.a(this, SignInMissionDialog.g[0]);
        return ((h) v0);
    }

    public final void Z3(com.kiyo.mobile.ui.home.dialog.h p0) {
        this.c.b(this, SignInMissionDialog.g[0], p0);
    }

    public void onDismiss(android.content.DialogInterface p0) {
        t.f(p0, "dialog");
        this.onDismiss(p0);
        h p0 = this.W3();
        if (p0 != 0) {
            if (this.b == 0) {
            } else {
            }
            if (0 != 0) {
                0.d();
            }
        }
    }

    public void onViewCreated(android.view.View p0, android.os.Bundle p1) {
        t.f(p0, "view");
        this.onViewCreated(p0, p1);
        List p0 = this.U3();
        if (p0 != 0) {
            int p1 = p0.size();
            if (p1 == 7) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                DialogSignInMissionBinding p1 = this.V3();
                t.e(p1.rvMission, "rvMission");
                List v0 = 0.subList(0, 4);
                this.X3(p1.rvMission, v0);
                DialogSignInMissionBinding p1 = this.V3();
                t.e(p1.rvMission2, "rvMission2");
                List p0 = 0.subList(4, 7);
                this.X3(p1.rvMission2, p0);
            }
        }
        DialogSignInMissionBinding p0 = this.V3();
        g p1 = new g(this);
        p0.dtvConfirm.setOnClickListener(p1);
    }

    // === Inner / Anonymous Class: SignInMissionDialog$a ===
    // Source file: SourceFile
    public final class SignInMissionDialog$a {
        private SignInMissionDialog$a() {
            super();
        }

        public SignInMissionDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.home.dialog.SignInMissionDialog a(java.util.List p0) {
            SignInMissionDialog v0 = new SignInMissionDialog();
            Bundle v1 = new Bundle();
            v1.putParcelableArrayList("KEY_LIST", ((ArrayList) p0));
            v0.setArguments(v1);
            return v0;
        }

    }
}
