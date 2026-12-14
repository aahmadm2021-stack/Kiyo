package com.kiyo.mobile.room.dialog;

import android.media.MediaPlayer;
import android.os.Vibrator;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.ToastUtils;
import com.kiyo.mobile.base.fragment.BaseMvpDialogFragment;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.DialogRecordVoiceBinding;
import com.tongdaxing.xchat_core.manager.recording.RecorderManager;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.v1;
import kotlinx.coroutines.z0;

public final class UserRecordVoiceDialog extends BaseMvpDialogFragment<rb.b, MinePresenter> implements rb.b, cd.a.b {
    private RecorderManager l;
    private v1 m;
    private vh.p o;
    private boolean q;
    static final /* synthetic */ kotlin.reflect.j[] s = {kotlin.jvm.internal.u.i(new PropertyReference1Impl(UserRecordVoiceDialog.class, "mBinding", "getMBinding()Lcom/tongdaxing/erban/databinding/DialogRecordVoiceBinding;", 0))};
    public static final a r = new a(null);
    private final com.tongdaxing.erban.libcommon.ext.e n = new com.tongdaxing.erban.libcommon.ext.e(new b(this));
    private String p = "";

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final UserRecordVoiceDialog a() {
            return new UserRecordVoiceDialog();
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
            kotlin.jvm.internal.r.g(viewRequireView, "requireView(...)");
            Object objInvoke = DialogRecordVoiceBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogRecordVoiceBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogRecordVoiceBinding");
        }
    }

    private final void M5() {
        FirebaseStatisticManager.onFirebaseEvent("click_record_dialog_delete");
        U5();
    }

    public final void N5() {
        String recordFilePath;
        v1 v1Var = this.m;
        if (v1Var != null) {
            v1.a.b(v1Var, (CancellationException) null, 1, (Object) null);
        }
        RecorderManager recorderManager = this.l;
        if (recorderManager != null) {
            recorderManager.stop();
        }
        com.tongdaxing.erban.libcommon.ext.b.l(O5().g2);
        O5().btnRecord.setImageResource(R.mipmap.ic_audio_record_play);
        O5().tvRecord.setText(R.string.record_voice_play);
        RecorderManager recorderManager2 = this.l;
        if (recorderManager2 == null || (recordFilePath = recorderManager2.getRecordFilePath()) == null) {
            recordFilePath = "";
        }
        this.p = recordFilePath;
    }

    public final DialogRecordVoiceBinding O5() {
        return (DialogRecordVoiceBinding) this.n.c(this, s[0]);
    }

    public static final void P5(UserRecordVoiceDialog userRecordVoiceDialog, View view) {
        v1 v1Var = userRecordVoiceDialog.m;
        if (v1Var != null) {
            v1.a.b(v1Var, (CancellationException) null, 1, (Object) null);
        }
        RecorderManager recorderManager = userRecordVoiceDialog.l;
        if (recorderManager != null) {
            recorderManager.stop();
        }
        userRecordVoiceDialog.dismiss();
    }

    public static final void Q5(UserRecordVoiceDialog userRecordVoiceDialog, View view) {
        userRecordVoiceDialog.dismiss();
    }

    public static final void R5(UserRecordVoiceDialog userRecordVoiceDialog, View view) {
        userRecordVoiceDialog.M5();
    }

    public static final void S5(UserRecordVoiceDialog userRecordVoiceDialog, View view) {
        userRecordVoiceDialog.Y5();
    }

    public static final void T5(UserRecordVoiceDialog userRecordVoiceDialog, View view) {
        if (AvRoomDataManager.get().getCurrentRoomInfo() != null) {
            ToastUtils.u(R.string.record_voice_not_in_room);
            return;
        }
        if (userRecordVoiceDialog.p.length() == 0) {
            RecorderManager recorderManager = userRecordVoiceDialog.l;
            if (recorderManager == null || !recorderManager.isRecording()) {
                userRecordVoiceDialog.X5();
                return;
            } else {
                userRecordVoiceDialog.N5();
                return;
            }
        }
        cd.a.C٠٠٠٣a r2 = cd.a.e;
        if (r2.a().e() == null) {
            r2.a().n(userRecordVoiceDialog);
        }
        MediaPlayer mediaPlayerD = r2.a().d();
        if (mediaPlayerD != null && mediaPlayerD.getCurrentPosition() == 0) {
            FirebaseStatisticManager.onFirebaseEvent("click_record_dialog_play");
        }
        r2.a().j(userRecordVoiceDialog.p);
    }

    private final void W5() {
        v1 v1Var = this.m;
        if (v1Var != null) {
            v1.a.b(v1Var, (CancellationException) null, 1, (Object) null);
        }
        this.m = kotlinx.coroutines.h.d(kotlinx.coroutines.o0.a(com.tongdaxing.erban.libcommon.ext.c.a.b()), z0.c(), (CoroutineStart) null, new UserRecordVoiceDialog$startRealTimeAudio$1(this, null), 2, (Object) null);
    }

    private final void X5() {
        FirebaseStatisticManager.onFirebaseEvent("click_record_dialog_begin");
        RecorderManager recorderManager = RecorderManager.getInstance(String.valueOf(System.currentTimeMillis()));
        this.l = recorderManager;
        if (recorderManager != null) {
            recorderManager.start();
        }
        W5();
        O5().btnRecord.setImageResource(R.mipmap.ic_audio_record_pause);
        Z5(new long[]{0, 50}, false);
        com.tongdaxing.erban.libcommon.ext.b.h(O5().g2);
    }

    private final void Y5() {
        String recordFilePath;
        FirebaseStatisticManager.onFirebaseEvent("click_record_dialog_confirm");
        if (AvRoomDataManager.get().getCurrentRoomInfo() != null) {
            ToastUtils.u(R.string.record_voice_not_in_room);
            return;
        }
        RecorderManager recorderManager = this.l;
        int duration = recorderManager != null ? recorderManager.getDuration() : 0;
        if (duration <= 5000) {
            U5();
            ToastUtils.u(R.string.record_voice_min_time);
            return;
        }
        vh.p pVar = this.o;
        if (pVar != null) {
            Integer numValueOf = Integer.valueOf(duration);
            RecorderManager recorderManager2 = this.l;
            if (recorderManager2 == null || (recordFilePath = recorderManager2.getRecordFilePath()) == null) {
                recordFilePath = "";
            }
            pVar.invoke(numValueOf, recordFilePath);
            this.q = true;
        }
        dismiss();
    }

    private final void Z5(long[] jArr, boolean z) {
        Object systemService = com.blankj.utilcode.util.h0.a().getSystemService("vibrator");
        kotlin.jvm.internal.r.f(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        Vibrator vibrator = (Vibrator) systemService;
        if (vibrator.hasVibrator()) {
            vibrator.vibrate(jArr, z ? 1 : -1);
        }
    }

    @Override // cd.a.b
    public void I4() {
        O5().btnRecord.setImageResource(R.mipmap.ic_audio_record_play);
    }

    public final void U5() {
        RecorderManager recorderManager;
        v1 v1Var = this.m;
        if (v1Var != null) {
            v1.a.b(v1Var, (CancellationException) null, 1, (Object) null);
        }
        RecorderManager recorderManager2 = this.l;
        if (recorderManager2 != null) {
            recorderManager2.stop();
        }
        O5().tvTime.setText("00:00");
        O5().tvRecord.setText(getString(R.string.record_voice_start));
        O5().btnRecord.setImageResource(R.mipmap.ic_audio_record_start);
        com.tongdaxing.erban.libcommon.ext.b.h(O5().g2);
        cd.a.e.a().l();
        this.p = "";
        if (this.q || (recorderManager = this.l) == null) {
            return;
        }
        recorderManager.deleteRecordFile();
    }

    public final void V5(vh.p pVar) {
        this.o = pVar;
    }

    @Override // cd.a.b
    public void Y1(int i) {
        cd.a.e.a().i();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpDialogFragment
    public int getRootLayoutId() {
        return R.layout.dialog_record_voice;
    }

    public void initiate() {
        setCancelable(false);
    }

    @Override // cd.a.b
    public void onCompletion() {
        O5().btnRecord.setImageResource(R.mipmap.ic_audio_record_play);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpDialogFragment
    public void onDestroyView() {
        super.onDestroyView();
        U5();
    }

    public void onPause() {
        super.onPause();
        U5();
    }

    @Override // cd.a.b
    public void onPlay() {
        O5().btnRecord.setImageResource(R.mipmap.ic_audio_record_pause);
    }

    public void onSetListener() {
        cd.a.e.a().n(this);
        O5().btnClose.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.dialog.h0
            public final void onClick(View view) {
                UserRecordVoiceDialog.P5(this.a, view);
            }
        });
        O5().blankClose.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.dialog.i0
            public final void onClick(View view) {
                UserRecordVoiceDialog.Q5(this.a, view);
            }
        });
        O5().btnCancel.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.dialog.j0
            public final void onClick(View view) {
                UserRecordVoiceDialog.R5(this.a, view);
            }
        });
        O5().btnConfirm.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.dialog.k0
            public final void onClick(View view) {
                UserRecordVoiceDialog.S5(this.a, view);
            }
        });
        O5().btnRecord.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.dialog.l0
            public final void onClick(View view) {
                UserRecordVoiceDialog.T5(this.a, view);
            }
        });
    }

    @Override // cd.a.b
    public void reset() {
    }

    @Override // cd.a.b
    public void setProgress(int i) {
    }
}