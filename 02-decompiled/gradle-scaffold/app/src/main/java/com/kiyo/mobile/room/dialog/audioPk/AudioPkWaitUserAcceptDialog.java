package com.kiyo.mobile.room.dialog.audioPk;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.e0;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.luck.picture.lib.config.FileSizeUnit;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.DialogAudioPkWaitInviteBinding;
import com.tongdaxing.erban.libcommon.ext.e;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkInviteFriendEntity;
import com.tongdaxing.xchat_core.bean.room.audioPk.IAudioPkCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import of.h;

public final class AudioPkWaitUserAcceptDialog extends BaseCustomDialogFragment {
    private AudioPkInviteFriendEntity b;
    private final e c = new e(new c(this));
    private CountDownTimer d;
    static final /* synthetic */ j[] f = {u.i(new PropertyReference1Impl(AudioPkWaitUserAcceptDialog.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/DialogAudioPkWaitInviteBinding;", 0))};
    public static final a e = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final AudioPkWaitUserAcceptDialog a(AudioPkInviteFriendEntity audioPkInviteFriendEntity) {
            r.h(audioPkInviteFriendEntity, "pkPanelInfoBean");
            AudioPkWaitUserAcceptDialog audioPkWaitUserAcceptDialog = new AudioPkWaitUserAcceptDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("invite_data", audioPkInviteFriendEntity);
            audioPkWaitUserAcceptDialog.setArguments(bundle);
            return audioPkWaitUserAcceptDialog;
        }

        private a() {
        }
    }

    public static final class b extends CountDownTimer {
        b(long j) {
            super(j, 1000L);
        }

        public void onFinish() {
            AudioPkWaitUserAcceptDialog.this.dismiss();
        }

        public void onTick(long j) {
            try {
                AudioPkWaitUserAcceptDialog.this.Q5().countDown.setText(e0.c(R.string.audio_room_pk_waiting_time, new Object[]{String.valueOf(j / ((long) FileSizeUnit.ACCURATE_KB))}));
            } catch (Exception e) {
                e.printStackTrace();
            }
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
            Object objInvoke = DialogAudioPkWaitInviteBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogAudioPkWaitInviteBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogAudioPkWaitInviteBinding");
        }
    }

    public final DialogAudioPkWaitInviteBinding Q5() {
        return (DialogAudioPkWaitInviteBinding) this.c.c(this, f[0]);
    }

    protected void E5(Bundle bundle) {
        Serializable serializable = bundle != null ? bundle.getSerializable("invite_data") : null;
        this.b = serializable instanceof AudioPkInviteFriendEntity ? (AudioPkInviteFriendEntity) serializable : null;
    }

    protected void G5(View view) {
    }

    protected int J5() {
        return R.layout.dialog_audio_pk_wait_invite;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
    }

    protected boolean M5() {
        return false;
    }

    protected void O5(Window window) {
        if (window != null) {
            window.setLayout(-1, -2);
        }
    }

    protected void initiate() {
        AudioPkInviteFriendEntity audioPkInviteFriendEntity = this.b;
        if (audioPkInviteFriendEntity != null) {
            try {
                h.j(Q5().imageAvatar, audioPkInviteFriendEntity.getAvatar(), true, 0, 0, 12, (Object) null);
                Q5().content.setText("ID:" + audioPkInviteFriendEntity.getErbanNo());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        this.d = new b(TimeUnit.SECONDS.toMillis(20L)).start();
    }

    @CoreEvent(coreClientClass = IAudioPkCoreClient.class)
    public final void onAudioPkInviteRejected() {
        dismiss();
    }

    @CoreEvent(coreClientClass = IAudioPkCoreClient.class)
    public final void onAudioPkMatchSuccess() {
        dismiss();
    }

    public void onDismiss(DialogInterface dialogInterface) {
        r.h(dialogInterface, "dialog");
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialogInterface);
        try {
            CountDownTimer countDownTimer = this.d;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.d = null;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}