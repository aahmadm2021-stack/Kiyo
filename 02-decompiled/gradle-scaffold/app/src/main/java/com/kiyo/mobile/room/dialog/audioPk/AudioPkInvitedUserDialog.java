package com.kiyo.mobile.room.dialog.audioPk;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.e0;
import com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.kiyo.mobile.room.dialog.audioPk.AudioPkInvitedUserDialog;
import com.kiyo.mobile.room.presenter.audioPk.AudioPkPresenter;
import com.luck.picture.lib.config.FileSizeUnit;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.DialogAudioPkInviteToPkBinding;
import com.tongdaxing.erban.libcommon.ext.e;
import com.tongdaxing.xchat_core.bean.im.AudioPKInviteAttachment;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPKStateEnum;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkHelper;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.q;
import kotlin.reflect.j;
import of.h;
import vh.l;

@lf.b(AudioPkPresenter.class)
public final class AudioPkInvitedUserDialog extends BaseMvpStatusDialogFragment<fa.b, AudioPkPresenter> implements fa.b {
    private AudioPKInviteAttachment h;
    private CountDownTimer i;
    static final /* synthetic */ j[] l = {u.i(new PropertyReference1Impl(AudioPkInvitedUserDialog.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/DialogAudioPkInviteToPkBinding;", 0))};
    public static final a k = new a(null);
    private final e g = new e(new c(this));
    private float j = 351.0f;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final AudioPkInvitedUserDialog a(AudioPKInviteAttachment audioPKInviteAttachment) {
            r.h(audioPKInviteAttachment, "audioPKInviteAttachment");
            AudioPkInvitedUserDialog audioPkInvitedUserDialog = new AudioPkInvitedUserDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("invite_data", audioPKInviteAttachment);
            audioPkInvitedUserDialog.setArguments(bundle);
            return audioPkInvitedUserDialog;
        }

        private a() {
        }
    }

    public static final class b extends CountDownTimer {
        b(long j) {
            super(j, 1000L);
        }

        public void onFinish() {
            AudioPkInvitedUserDialog.this.W5().textAgree.setText(e0.b(R.string.audio_room_pk_invite_agree));
            AudioPkInvitedUserDialog.this.W5().textReject.performClick();
        }

        public void onTick(long j) {
            AudioPkInvitedUserDialog.this.W5().textAgree.setText(e0.b(R.string.audio_room_pk_invite_agree) + "(" + (j / ((long) FileSizeUnit.ACCURATE_KB)) + ")");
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
            Object objInvoke = DialogAudioPkInviteToPkBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogAudioPkInviteToPkBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogAudioPkInviteToPkBinding");
        }
    }

    public final DialogAudioPkInviteToPkBinding W5() {
        return (DialogAudioPkInviteToPkBinding) this.g.c(this, l[0]);
    }

    public static final q X5(final AudioPkInvitedUserDialog audioPkInvitedUserDialog, com.tongdaxing.erban.libcommon.ext.r rVar) {
        r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: h9.u
            public final Object invoke(Object obj) {
                return AudioPkInvitedUserDialog.Y5(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q Y5(AudioPkInvitedUserDialog audioPkInvitedUserDialog, View view) {
        AudioPKInviteAttachment audioPKInviteAttachment = audioPkInvitedUserDialog.h;
        if (audioPKInviteAttachment != null) {
            audioPkInvitedUserDialog.getMvpPresenter().d(Long.valueOf(audioPKInviteAttachment.getUid()), String.valueOf(audioPKInviteAttachment.getRoomId()), "2");
        }
        return q.a;
    }

    public static final q Z5(final AudioPkInvitedUserDialog audioPkInvitedUserDialog, com.tongdaxing.erban.libcommon.ext.r rVar) {
        r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: h9.v
            public final Object invoke(Object obj) {
                return AudioPkInvitedUserDialog.a6(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q a6(AudioPkInvitedUserDialog audioPkInvitedUserDialog, View view) {
        AudioPKInviteAttachment audioPKInviteAttachment = audioPkInvitedUserDialog.h;
        if (audioPKInviteAttachment != null) {
            audioPkInvitedUserDialog.getMvpPresenter().d(Long.valueOf(audioPKInviteAttachment.getUid()), String.valueOf(audioPKInviteAttachment.getRoomId()), "1");
        }
        return q.a;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void F5(Bundle bundle) {
        r.h(bundle, "arguments");
        AudioPKInviteAttachment serializable = bundle.getSerializable("invite_data");
        this.h = serializable instanceof AudioPKInviteAttachment ? serializable : null;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void G5(View view, Bundle bundle) {
        r.h(view, "view");
        AudioPKInviteAttachment audioPKInviteAttachment = this.h;
        if (audioPKInviteAttachment == null) {
            return;
        }
        Context context = this.d;
        r.g(context, "mContext");
        this.j = com.juxiao.androidx.international.utils.a.a(context) ? 9.0f : 351.0f;
        DialogAudioPkInviteToPkBinding dialogAudioPkInviteToPkBindingW5 = W5();
        h.j(dialogAudioPkInviteToPkBindingW5.imageAvatar, audioPKInviteAttachment.getAvatar(), true, 0, 0, 12, (Object) null);
        dialogAudioPkInviteToPkBindingW5.content.setText("ID:" + audioPKInviteAttachment.getUserNo());
        dialogAudioPkInviteToPkBindingW5.iconPk.setRotation(this.j);
        dialogAudioPkInviteToPkBindingW5.content.setRotation(this.j);
        dialogAudioPkInviteToPkBindingW5.title.setRotation(this.j);
        this.i = new b(audioPKInviteAttachment.countdown).start();
        com.tongdaxing.erban.libcommon.ext.b.k(W5().textReject, new l() { // from class: h9.s
            public final Object invoke(Object obj) {
                return AudioPkInvitedUserDialog.X5(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
        com.tongdaxing.erban.libcommon.ext.b.k(W5().btnAgree, new l() { // from class: h9.t
            public final Object invoke(Object obj) {
                return AudioPkInvitedUserDialog.Z5(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.dialog_audio_pk_invite_to_pk;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int M5() {
        return 17;
    }

    @Override // fa.b
    public void S1(String str) {
        if (r.c(str, "1")) {
            AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.AGREE_INVITE);
        } else if (r.c(str, "2")) {
            AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.REFUSE_INVITE);
        }
        dismiss();
    }

    @Override // fa.b
    public void W2(String str) {
        AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.REFUSE_INVITE);
        toast(str);
        dismiss();
    }

    public void onDismiss(DialogInterface dialogInterface) {
        r.h(dialogInterface, "dialog");
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialogInterface);
        CountDownTimer countDownTimer = this.i;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.i = null;
        AudioPkHelper audioPkHelper = AudioPkHelper.INSTANCE;
        if (audioPkHelper.getState() == AudioPKStateEnum.SHOW_ACCEPT_INVITING) {
            audioPkHelper.updateState(AudioPKStateEnum.REFUSE_INVITE);
        }
    }
}