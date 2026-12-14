package com.kiyo.mobile.ui.home.dialog;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.base.fragment.BaseTransparentDialogFragment;
import com.kiyo.mobile.ui.home.dialog.SignInRewardDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.DialogSignInRewardBinding;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.bean.home.mission.CheckInMissionInfo;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import of.h;
import ta.d0;
import vh.l;

public final class SignInRewardDialog extends BaseTransparentDialogFragment {
    private boolean c;
    static final /* synthetic */ j[] g = {u.f(new MutablePropertyReference1Impl(SignInRewardDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/ui/home/dialog/SignInRewardDialogDelegate;", 0)), u.i(new PropertyReference1Impl(SignInRewardDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogSignInRewardBinding;", 0))};
    public static final a f = new a(null);
    private final v b = new v();
    private final b d = new b(DialogSignInRewardBinding.class, this, (l) null, 4, (k) null);
    private final f e = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: ta.c0
        public final Object invoke() {
            return SignInRewardDialog.N5(this.a);
        }
    });

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final SignInRewardDialog a(CheckInMissionInfo checkInMissionInfo) {
            SignInRewardDialog signInRewardDialog = new SignInRewardDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("KEY_INFO", checkInMissionInfo);
            signInRewardDialog.setArguments(bundle);
            return signInRewardDialog;
        }

        private a() {
        }
    }

    public static final CheckInMissionInfo N5(SignInRewardDialog signInRewardDialog) {
        Bundle arguments = signInRewardDialog.getArguments();
        if (arguments != null) {
            return arguments.getParcelable("KEY_INFO");
        }
        return null;
    }

    private final CheckInMissionInfo O5() {
        return (CheckInMissionInfo) this.e.getValue();
    }

    private final DialogSignInRewardBinding P5() {
        return (DialogSignInRewardBinding) this.d.g(this, g[1]);
    }

    public static final void R5(SignInRewardDialog signInRewardDialog, View view) {
        d0 d0VarQ5 = signInRewardDialog.Q5();
        if (d0VarQ5 != null) {
            d0VarQ5.A();
        }
        signInRewardDialog.c = true;
        signInRewardDialog.dismiss();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseTransparentDialogFragment
    protected int I5() {
        return R.layout.dialog_sign_in_reward;
    }

    public final d0 Q5() {
        return (d0) this.b.a(this, g[0]);
    }

    public final void S5(d0 d0Var) {
        this.b.b(this, g[0], d0Var);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        r.h(dialogInterface, "dialog");
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialogInterface);
        d0 d0VarQ5 = Q5();
        if (d0VarQ5 != null) {
            if (this.c) {
                d0VarQ5 = null;
            }
            if (d0VarQ5 != null) {
                d0VarQ5.l();
            }
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        r.h(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        CheckInMissionInfo checkInMissionInfoO5 = O5();
        if (checkInMissionInfoO5 != null) {
            P5().tvGold.setText(getString(R.string.add_beans_gold, new Object[]{Integer.valueOf(checkInMissionInfoO5.getMcoinNum())}));
            h.t(P5().ivReward, checkInMissionInfoO5.getPicUrl());
        }
        P5().dtvConfirm.setOnClickListener(new View.OnClickListener() { // from class: ta.b0
            public final void onClick(View view2) {
                SignInRewardDialog.R5(this.a, view2);
            }
        });
    }
}