package com.kiyo.mobile.room.dialog.audioPk;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.luck.picture.lib.config.FileSizeUnit;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.DialogAudioPkMatchSuccessBinding;
import com.tongdaxing.erban.libcommon.ext.e;
import com.tongdaxing.xchat_core.bean.im.AudioPKPanelInfoAttachment;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkInfoDTO;
import h9.w;
import java.io.Serializable;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import of.h;

public final class AudioPkMatchSuccessDialog extends BaseCustomDialogFragment {
    private AudioPKPanelInfoAttachment b;
    private final e c = new e(new c(this));
    private CountDownTimer d;
    private w e;
    static final /* synthetic */ j[] g = {u.i(new PropertyReference1Impl(AudioPkMatchSuccessDialog.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/DialogAudioPkMatchSuccessBinding;", 0))};
    public static final a f = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final AudioPkMatchSuccessDialog a(AudioPKPanelInfoAttachment audioPKPanelInfoAttachment) {
            r.h(audioPKPanelInfoAttachment, "audioPkPanelInfoAttachment");
            AudioPkMatchSuccessDialog audioPkMatchSuccessDialog = new AudioPkMatchSuccessDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("match_data", audioPKPanelInfoAttachment);
            audioPkMatchSuccessDialog.setArguments(bundle);
            return audioPkMatchSuccessDialog;
        }

        private a() {
        }
    }

    public static final class b extends CountDownTimer {
        final /* synthetic */ AudioPKPanelInfoAttachment b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AudioPKPanelInfoAttachment audioPKPanelInfoAttachment, long j) {
            super(j, 1000L);
            this.b = audioPKPanelInfoAttachment;
        }

        public void onFinish() {
            w wVar = AudioPkMatchSuccessDialog.this.e;
            if (wVar != null) {
                wVar.C1(this.b);
            }
            AudioPkMatchSuccessDialog.this.dismiss();
        }

        public void onTick(long j) {
            AudioPkMatchSuccessDialog.this.S5().countDown.setText(AudioPkMatchSuccessDialog.this.getString(R.string.audio_room_pk_start_after_second, new Object[]{String.valueOf(j / ((long) FileSizeUnit.ACCURATE_KB))}));
        }
    }

    public static final class c implements vh.a {
        final /* synthetic */ Fragment a;

        public c(Fragment fragment) {
            this.a = fragment;
        }

        public final g2.a invoke() throws NullPointerException {
            View viewRequireView = this.a.requireView();
            r.g(viewRequireView, "requireView(...)");
            Object objInvoke = DialogAudioPkMatchSuccessBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogAudioPkMatchSuccessBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogAudioPkMatchSuccessBinding");
        }
    }

    public final DialogAudioPkMatchSuccessBinding S5() {
        return (DialogAudioPkMatchSuccessBinding) this.c.c(this, g[0]);
    }

    protected void E5(Bundle bundle) {
        Serializable serializable = bundle != null ? bundle.getSerializable("match_data") : null;
        this.b = serializable instanceof AudioPKPanelInfoAttachment ? (AudioPKPanelInfoAttachment) serializable : null;
    }

    protected void G5(View view) {
    }

    protected int J5() {
        return R.layout.dialog_audio_pk_match_success;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
    }

    protected void O5(Window window) {
        if (window != null) {
            window.setLayout(-1, -2);
        }
    }

    public final void R5(w wVar) {
        r.h(wVar, "delegate");
        this.e = wVar;
    }

    protected void initiate() {
        AudioPKPanelInfoAttachment audioPKPanelInfoAttachment = this.b;
        if (audioPKPanelInfoAttachment == null) {
            return;
        }
        DialogAudioPkMatchSuccessBinding dialogAudioPkMatchSuccessBindingS5 = S5();
        AudioPkInfoDTO toUserInfo = audioPKPanelInfoAttachment.getToUserInfo();
        if (toUserInfo == null) {
            return;
        }
        h.j(dialogAudioPkMatchSuccessBindingS5.imageAvatar, toUserInfo.getAvatar(), true, 0, 0, 12, (Object) null);
        dialogAudioPkMatchSuccessBindingS5.content.setText("ID:" + toUserInfo.getUserNo());
        this.d = new b(audioPKPanelInfoAttachment, audioPKPanelInfoAttachment.getPreTime()).start();
    }

    public void onDismiss(DialogInterface dialogInterface) {
        r.h(dialogInterface, "dialog");
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialogInterface);
        CountDownTimer countDownTimer = this.d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.d = null;
        this.e = null;
    }
}