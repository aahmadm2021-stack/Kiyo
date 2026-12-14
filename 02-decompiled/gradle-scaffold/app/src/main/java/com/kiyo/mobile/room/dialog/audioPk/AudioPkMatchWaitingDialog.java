package com.kiyo.mobile.room.dialog.audioPk;

import com.kiyo.mobile.R;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.ToastUtils;
import com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.kiyo.mobile.room.dialog.audioPk.AudioPkMatchWaitingDialog;
import com.kiyo.mobile.room.presenter.audioPk.AudioPkPresenter;
import com.luck.picture.lib.config.FileSizeUnit;
import com.tongdaxing.erban.databinding.DialogAudioPkWaitingMatchBinding;
import com.tongdaxing.erban.libcommon.ext.e;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.q;
import kotlin.reflect.j;
import of.h;
import vh.l;

@lf.b(AudioPkPresenter.class)
public final class AudioPkMatchWaitingDialog extends BaseMvpStatusDialogFragment<fa.b, AudioPkPresenter> implements fa.b {
    private int g;
    private long h;
    private CountDownTimer j;
    static final /* synthetic */ j[] m = {u.i(new PropertyReference1Impl(AudioPkMatchWaitingDialog.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/DialogAudioPkWaitingMatchBinding;", 0)), u.f(new MutablePropertyReference1Impl(AudioPkMatchWaitingDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/audioPk/AudioPkAudioPkCreatePkDialogDelegate;", 0))};
    public static final a l = new a(null);
    private final e i = new e(new c(this));
    private final v k = new v();

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final AudioPkMatchWaitingDialog a(int i) {
            AudioPkMatchWaitingDialog audioPkMatchWaitingDialog = new AudioPkMatchWaitingDialog();
            Bundle bundle = new Bundle();
            bundle.putInt("match_other_room_id", i);
            audioPkMatchWaitingDialog.setArguments(bundle);
            return audioPkMatchWaitingDialog;
        }

        private a() {
        }
    }

    public static final class b extends CountDownTimer {
        b() {
            super(5000L, 1000L);
        }

        public void onFinish() {
            AudioPkMatchWaitingDialog.this.dismiss();
        }

        public void onTick(long j) {
            AudioPkMatchWaitingDialog.this.V5().time.setText((j / ((long) FileSizeUnit.ACCURATE_KB)) + "S");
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
            Object objInvoke = DialogAudioPkWaitingMatchBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogAudioPkWaitingMatchBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogAudioPkWaitingMatchBinding");
        }
    }

    public final DialogAudioPkWaitingMatchBinding V5() {
        return this.i.c(this, m[0]);
    }

    private final h9.a W5() {
        return (h9.a) this.k.a(this, m[1]);
    }

    public static final q X5(final AudioPkMatchWaitingDialog audioPkMatchWaitingDialog, com.tongdaxing.erban.libcommon.ext.r rVar) {
        r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: h9.y
            public final Object invoke(Object obj) {
                return AudioPkMatchWaitingDialog.Y5(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q Y5(AudioPkMatchWaitingDialog audioPkMatchWaitingDialog, View view) {
        audioPkMatchWaitingDialog.dismiss();
        return q.a;
    }

    private final void Z5(h9.a aVar) {
        this.k.b(this, m[1], aVar);
    }

    @Override // fa.b
    public void C() {
        FirebaseStatisticManager.onFirebaseEvent("click_PK_pick_success");
        dismiss();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void F5(Bundle bundle) {
        r.h(bundle, "arguments");
        FirebaseStatisticManager.onFirebaseEvent("click_PK_pick");
        this.g = bundle.getInt("match_other_room_id", 0);
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        long roomId = roomInfo != null ? roomInfo.getRoomId() : 0L;
        this.h = roomId;
        if (this.g <= 0 || roomId <= 0) {
            dismiss();
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void G5(View view, Bundle bundle) {
        r.h(view, "view");
        getMvpPresenter().f(String.valueOf(this.h), String.valueOf(this.g));
        h.j(V5().userAvatar, AvRoomDataManager.get().getOwnerMember().getAvatar(), true, 0, 0, 12, (Object) null);
        this.j = new b().start();
    }

    @Override // fa.b
    public void K3(int i, String str) {
        if (i == 20470) {
            h9.a aVarW5 = W5();
            if (aVarW5 != null) {
                aVarW5.S();
            }
        } else {
            ToastUtils.v(str, new Object[0]);
        }
        dismiss();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.dialog_audio_pk_waiting_match;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int M5() {
        return 80;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void N5() {
        com.tongdaxing.erban.libcommon.ext.b.k(V5().blankClose, new l() { // from class: h9.x
            public final Object invoke(Object obj) {
                return AudioPkMatchWaitingDialog.X5(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected boolean O5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void Q5(Window window) {
        WindowManager.LayoutParams attributes;
        super.Q5(window);
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.dimAmount = 0.0f;
    }

    public final void U5(h9.a aVar) {
        Z5(aVar);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        r.h(dialogInterface, "dialog");
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialogInterface);
        CountDownTimer countDownTimer = this.j;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.j = null;
    }
}