package com.kiyo.mobile.room.dialog.audioPk;

import com.kiyo.mobile.R;

import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.dialog.audioPk.AudioPkPickFailDialog;
import com.tongdaxing.erban.databinding.DialogAudioPkPickFailBinding;
import com.tongdaxing.erban.libcommon.ext.e;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.q;
import kotlin.reflect.j;
import vh.l;

public final class AudioPkPickFailDialog extends BaseCustomDialogFragment {
    private final e b = new e(new b(this));
    private com.kiyo.mobile.room.dialog.audioPk.a c;
    static final /* synthetic */ j[] e = {u.i(new PropertyReference1Impl(AudioPkPickFailDialog.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/DialogAudioPkPickFailBinding;", 0))};
    public static final a d = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final AudioPkPickFailDialog a() {
            return new AudioPkPickFailDialog();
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
            Object objInvoke = DialogAudioPkPickFailBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogAudioPkPickFailBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogAudioPkPickFailBinding");
        }
    }

    private final DialogAudioPkPickFailBinding S5() {
        return (DialogAudioPkPickFailBinding) this.b.c(this, e[0]);
    }

    public static final q T5(final AudioPkPickFailDialog audioPkPickFailDialog, com.tongdaxing.erban.libcommon.ext.r rVar) {
        r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: h9.a0
            public final Object invoke(Object obj) {
                return AudioPkPickFailDialog.U5(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q U5(AudioPkPickFailDialog audioPkPickFailDialog, View view) {
        com.kiyo.mobile.room.dialog.audioPk.a aVar = audioPkPickFailDialog.c;
        if (aVar != null) {
            aVar.A(true);
        }
        audioPkPickFailDialog.dismiss();
        return q.a;
    }

    protected void G5(View view) {
    }

    protected int J5() {
        return R.layout.dialog_audio_pk_pick_fail;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        com.tongdaxing.erban.libcommon.ext.b.k(S5().btn, new l() { // from class: h9.z
            public final Object invoke(Object obj) {
                return AudioPkPickFailDialog.T5(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
    }

    protected void O5(Window window) {
        if (window != null) {
            window.setLayout(-1, -2);
        }
    }

    public final void R5(com.kiyo.mobile.room.dialog.audioPk.a aVar) {
        r.h(aVar, "delegate");
        this.c = aVar;
    }

    protected void initiate() {
    }
}