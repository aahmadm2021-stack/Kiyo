package com.kiyo.mobile.ui.home.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseDialogFragment;
import com.kiyo.mobile.base.fragment.BaseTransparentDialogFragment;
import com.tongdaxing.erban.databinding.DialogSignInRewardBinding;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.home.mission.CheckInMissionInfo;
import h9.h;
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
public final class SignInRewardDialog extends com.kiyo.mobile.base.fragment.BaseTransparentDialogFragment {
    public static final com.kiyo.mobile.ui.home.dialog.SignInRewardDialog$a f;
    static final kotlin.reflect.j[] g;
    private final com.tongdaxing.erban.libcommon.ext.n b;
    private boolean c;
    private final com.hi.dhl.binding.databind.b d;
    private final kotlin.f e;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(SignInRewardDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/ui/home/dialog/SignInRewardDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][2][0] = v1;
        PropertyReference1Impl v1 = new PropertyReference1Impl(SignInRewardDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogSignInRewardBinding;", 0);
        l v1 = w.h(v1);
        new j[][2][1] = v1;
        SignInRewardDialog.g = new j[][2];
        SignInRewardDialog$a v0 = new SignInRewardDialog$a(0);
        SignInRewardDialog.f = v0;
    }

    public SignInRewardDialog() {
        super();
        n v0 = new n();
        this.b = v0;
        new b().<init>(DialogSignInRewardBinding.class, this, 0, 4, 0);
        this.d = new b();
        SignInRewardDialog$checkInMissionInfo$2 v1 = new SignInRewardDialog$checkInMissionInfo$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v1);
        this.e = v0;
    }

    public static void T3(com.kiyo.mobile.ui.home.dialog.SignInRewardDialog p0, android.view.View p1) {
        SignInRewardDialog.X3(p0, p1);
    }

    private final com.tongdaxing.xchat_core.bean.home.mission.CheckInMissionInfo U3() {
        Object v0 = this.e.getValue();
        return ((CheckInMissionInfo) v0);
    }

    private final com.tongdaxing.erban.databinding.DialogSignInRewardBinding V3() {
        ViewDataBinding v0 = this.d.f(this, SignInRewardDialog.g[1]);
        return ((DialogSignInRewardBinding) v0);
    }

    private static final void X3(com.kiyo.mobile.ui.home.dialog.SignInRewardDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        j p1 = p0.W3();
        if (p1 != 0) {
            p1.W();
        }
        p0.c = 1;
        p0.dismiss();
    }

    protected int Q3() {
        return R.layout.dialog_sign_in_reward;
    }

    public final com.kiyo.mobile.ui.home.dialog.j W3() {
        Object v0 = this.b.a(this, SignInRewardDialog.g[0]);
        return ((j) v0);
    }

    public final void Y3(com.kiyo.mobile.ui.home.dialog.j p0) {
        this.b.b(this, SignInRewardDialog.g[0], p0);
    }

    public void onDismiss(android.content.DialogInterface p0) {
        t.f(p0, "dialog");
        this.onDismiss(p0);
        j p0 = this.W3();
        if (p0 != 0) {
            if (this.c == 0) {
            } else {
            }
            if (0 != 0) {
                0.M();
            }
        }
    }

    public void onViewCreated(android.view.View p0, android.os.Bundle p1) {
        t.f(p0, "view");
        this.onViewCreated(p0, p1);
        CheckInMissionInfo p0 = this.U3();
        if (p0 != 0) {
            DialogSignInRewardBinding p1 = this.V3();
            int v1 = p0.getMcoinNum();
            Integer v1 = Integer.valueOf(v1);
            new Object[][1][0] = v1;
            String v0 = this.getString(R.string.add_beans_gold, new Object[][1]);
            p1.tvGold.setText(v0);
            DialogSignInRewardBinding p1 = this.V3();
            String p0 = p0.getPicUrl();
            h.n(p1.ivReward, p0);
        }
        DialogSignInRewardBinding p0 = this.V3();
        i p1 = new i(this);
        p0.dtvConfirm.setOnClickListener(p1);
    }

    // === Inner / Anonymous Class: SignInRewardDialog$a ===
    // Source file: SourceFile
    public final class SignInRewardDialog$a {
        private SignInRewardDialog$a() {
            super();
        }

        public SignInRewardDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.home.dialog.SignInRewardDialog a(com.tongdaxing.xchat_core.bean.home.mission.CheckInMissionInfo p0) {
            SignInRewardDialog v0 = new SignInRewardDialog();
            Bundle v1 = new Bundle();
            v1.putParcelable("KEY_INFO", p0);
            v0.setArguments(v1);
            return v0;
        }

    }
}
