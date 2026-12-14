package com.kiyo.mobile.ui.home.dialog;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.base.fragment.BaseTransparentDialogFragment;
import com.kiyo.mobile.ui.home.adpater.SignInMissionAdapter;
import com.kiyo.mobile.ui.home.dialog.SignInMissionDialog;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.erban.databinding.DialogSignInMissionBinding;
import com.tongdaxing.erban.libcommon.ext.v;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import ta.a0;
import vh.l;

public final class SignInMissionDialog extends BaseTransparentDialogFragment {
    private boolean b;
    private final v c = new v();
    private final b d = new b(DialogSignInMissionBinding.class, this, (l) null, 4, (k) null);
    private final f e = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: ta.y
        public final Object invoke() {
            return SignInMissionDialog.S5(this.a);
        }
    });
    static final /* synthetic */ j[] g = {u.f(new MutablePropertyReference1Impl(SignInMissionDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/ui/home/dialog/SignInMissionDialogDelegate;", 0)), u.i(new PropertyReference1Impl(SignInMissionDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogSignInMissionBinding;", 0))};
    public static final a f = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final SignInMissionDialog a(List list) {
            SignInMissionDialog signInMissionDialog = new SignInMissionDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("KEY_LIST", (ArrayList) list);
            signInMissionDialog.setArguments(bundle);
            return signInMissionDialog;
        }

        private a() {
        }
    }

    private final List N5() {
        return (List) this.e.getValue();
    }

    private final DialogSignInMissionBinding O5() {
        return (DialogSignInMissionBinding) this.d.g(this, g[1]);
    }

    private final void Q5(RecyclerView recyclerView, List list) {
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        recyclerView.setHasFixedSize(true);
        recyclerView.addItemDecoration(new SpacingDecoration(recyclerView.getResources().getDimensionPixelOffset(R.dimen.dp_7), 0, false));
        recyclerView.setAdapter(new SignInMissionAdapter(list));
    }

    public static final void R5(SignInMissionDialog signInMissionDialog, View view) {
        a0 a0VarP5 = signInMissionDialog.P5();
        if (a0VarP5 != null) {
            a0VarP5.k0();
        }
        signInMissionDialog.b = true;
        signInMissionDialog.dismiss();
    }

    public static final ArrayList S5(SignInMissionDialog signInMissionDialog) {
        Bundle arguments = signInMissionDialog.getArguments();
        if (arguments != null) {
            return arguments.getParcelableArrayList("KEY_LIST");
        }
        return null;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseTransparentDialogFragment
    protected int I5() {
        return R.layout.dialog_sign_in_mission;
    }

    public final a0 P5() {
        return (a0) this.c.a(this, g[0]);
    }

    public final void T5(a0 a0Var) {
        this.c.b(this, g[0], a0Var);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        r.h(dialogInterface, "dialog");
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialogInterface);
        a0 a0VarP5 = P5();
        if (a0VarP5 != null) {
            if (this.b) {
                a0VarP5 = null;
            }
            if (a0VarP5 != null) {
                a0VarP5.S();
            }
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        r.h(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        Iterable iterableN5 = N5();
        if (iterableN5 != null) {
            if (iterableN5.size() != 7) {
                iterableN5 = null;
            }
            if (iterableN5 != null) {
                RecyclerView recyclerView = O5().rvMission;
                r.g(recyclerView, "rvMission");
                Q5(recyclerView, new ArrayList(kotlin.collections.u.B0(iterableN5, 4)));
                RecyclerView recyclerView2 = O5().rvMission2;
                r.g(recyclerView2, "rvMission2");
                Q5(recyclerView2, new ArrayList(kotlin.collections.u.S(iterableN5, 4)));
            }
        }
        O5().dtvConfirm.setOnClickListener(new View.OnClickListener() { // from class: ta.z
            public final void onClick(View view2) {
                SignInMissionDialog.R5(this.a, view2);
            }
        });
    }
}