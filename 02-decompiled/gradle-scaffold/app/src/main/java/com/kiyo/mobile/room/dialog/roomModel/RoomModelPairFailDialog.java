package com.kiyo.mobile.room.dialog.roomModel;

import com.kiyo.mobile.R;

import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.dialog.roomModel.RoomModelPairFailDialog;
import com.tongdaxing.erban.databinding.DialogAudioPairFailBinding;
import com.tongdaxing.erban.libcommon.ext.e;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;

public final class RoomModelPairFailDialog extends BaseCustomDialogFragment {
    private final e b = new e(new b(this));
    static final /* synthetic */ j[] d = {u.i(new PropertyReference1Impl(RoomModelPairFailDialog.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/DialogAudioPairFailBinding;", 0))};
    public static final a c = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RoomModelPairFailDialog a() {
            return new RoomModelPairFailDialog();
        }

        private a() {
        }
    }

    public static final class b implements vh.a {
        final /* synthetic */ Fragment a;

        public b(Fragment fragment) {
            this.a = fragment;
        }

        public final g2.a invoke() throws NullPointerException {
            View viewRequireView = this.a.requireView();
            r.g(viewRequireView, "requireView(...)");
            Object objInvoke = DialogAudioPairFailBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogAudioPairFailBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogAudioPairFailBinding");
        }
    }

    private final DialogAudioPairFailBinding R5() {
        return (DialogAudioPairFailBinding) this.b.c(this, d[0]);
    }

    public static final void S5(RoomModelPairFailDialog roomModelPairFailDialog, View view) {
        roomModelPairFailDialog.dismiss();
    }

    public static final void T5(RoomModelPairFailDialog roomModelPairFailDialog) {
        roomModelPairFailDialog.dismiss();
    }

    protected int J5() {
        return R.layout.dialog_audio_pair_fail;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        R5().close.setOnClickListener(new View.OnClickListener() { // from class: n9.q0
            public final void onClick(View view) {
                RoomModelPairFailDialog.S5(this.a, view);
            }
        });
        R5().close.postDelayed(new Runnable() { // from class: n9.r0
            public final void run() {
                RoomModelPairFailDialog.T5(this.a);
            }
        }, 3000L);
    }

    protected boolean M5() {
        return true;
    }

    protected void O5(Window window) {
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.dimAmount = 0.0f;
            }
            window.setLayout(-1, -2);
        }
    }
}