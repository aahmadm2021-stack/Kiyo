package com.kiyo.mobile.room.dialog.audioPk;

import com.kiyo.mobile.R;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.dialog.audioPk.AudioPkResultDialog;
import com.tongdaxing.erban.databinding.DialogAudioPkResultBinding;
import com.tongdaxing.erban.databinding.LayoutWidgetAudioPkContributionAvatarBinding;
import com.tongdaxing.erban.libcommon.ext.e;
import com.tongdaxing.xchat_core.bean.im.AudioPKPanelInfoAttachment;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkTopInfo;
import com.tongdaxing.xchat_core.bean.room.audioPk.IAudioPkCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import of.h;

public final class AudioPkResultDialog extends BaseCustomDialogFragment {
    private AudioPKPanelInfoAttachment b;
    private final e c = new e(new b(this));
    private com.kiyo.mobile.room.dialog.audioPk.a d;
    static final /* synthetic */ j[] f = {u.i(new PropertyReference1Impl(AudioPkResultDialog.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/DialogAudioPkResultBinding;", 0))};
    public static final a e = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final AudioPkResultDialog a(AudioPKPanelInfoAttachment audioPKPanelInfoAttachment) {
            r.h(audioPKPanelInfoAttachment, "audioPKPanelInfoAttachment");
            AudioPkResultDialog audioPkResultDialog = new AudioPkResultDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("result_data", audioPKPanelInfoAttachment);
            audioPkResultDialog.setArguments(bundle);
            return audioPkResultDialog;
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
            Object objInvoke = DialogAudioPkResultBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogAudioPkResultBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogAudioPkResultBinding");
        }
    }

    private final DialogAudioPkResultBinding T5() {
        return (DialogAudioPkResultBinding) this.c.c(this, f[0]);
    }

    private final void U5(ImageView imageView, ImageView imageView2, String str) {
        if (str.length() <= 0) {
            com.tongdaxing.erban.libcommon.ext.b.h(imageView);
            com.tongdaxing.erban.libcommon.ext.b.h(imageView2);
        } else {
            h.j(imageView, str, true, 0, 0, 12, (Object) null);
            com.tongdaxing.erban.libcommon.ext.b.l(imageView);
            com.tongdaxing.erban.libcommon.ext.b.l(imageView2);
        }
    }

    public static final void V5(AudioPkResultDialog audioPkResultDialog, View view) throws UnsupportedOperationException {
        FirebaseStatisticManager.onFirebaseEvent("click_PK_one_more");
        com.kiyo.mobile.room.dialog.audioPk.a aVar = audioPkResultDialog.d;
        if (aVar != null) {
            com.kiyo.mobile.room.dialog.audioPk.a.C٠٠١٥a.a(aVar, false, 1, null);
        }
        audioPkResultDialog.dismiss();
    }

    protected void E5(Bundle bundle) {
        Serializable serializable = bundle != null ? bundle.getSerializable("result_data") : null;
        this.b = serializable instanceof AudioPKPanelInfoAttachment ? (AudioPKPanelInfoAttachment) serializable : null;
    }

    protected void G5(View view) {
    }

    protected int J5() {
        return R.layout.dialog_audio_pk_result;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        T5().btn.setOnClickListener(new View.OnClickListener() { // from class: h9.b0
            public final void onClick(View view) throws UnsupportedOperationException {
                AudioPkResultDialog.V5(this.a, view);
            }
        });
    }

    protected boolean M5() {
        return true;
    }

    protected void O5(Window window) {
        if (window != null) {
            window.setLayout(-1, -2);
        }
    }

    public final void Q5(boolean z, String str, String str2, String str3) {
        r.h(str, "avatar1");
        r.h(str2, "avatar2");
        r.h(str3, "avatar3");
        if (z) {
            LayoutWidgetAudioPkContributionAvatarBinding layoutWidgetAudioPkContributionAvatarBinding = T5().userContribution;
            ImageView imageView = layoutWidgetAudioPkContributionAvatarBinding.userAvatar1;
            r.g(imageView, "userAvatar1");
            ImageView imageView2 = layoutWidgetAudioPkContributionAvatarBinding.userAvatarWear1;
            r.g(imageView2, "userAvatarWear1");
            U5(imageView, imageView2, str);
            ImageView imageView3 = layoutWidgetAudioPkContributionAvatarBinding.userAvatar2;
            r.g(imageView3, "userAvatar2");
            ImageView imageView4 = layoutWidgetAudioPkContributionAvatarBinding.userAvatarWear2;
            r.g(imageView4, "userAvatarWear2");
            U5(imageView3, imageView4, str2);
            ImageView imageView5 = layoutWidgetAudioPkContributionAvatarBinding.userAvatar3;
            r.g(imageView5, "userAvatar3");
            ImageView imageView6 = layoutWidgetAudioPkContributionAvatarBinding.userAvatarWear3;
            r.g(imageView6, "userAvatarWear3");
            U5(imageView5, imageView6, str3);
            return;
        }
        LayoutWidgetAudioPkContributionAvatarBinding layoutWidgetAudioPkContributionAvatarBinding2 = T5().touserContribution;
        ImageView imageView7 = layoutWidgetAudioPkContributionAvatarBinding2.userAvatar1;
        r.g(imageView7, "userAvatar1");
        ImageView imageView8 = layoutWidgetAudioPkContributionAvatarBinding2.userAvatarWear1;
        r.g(imageView8, "userAvatarWear1");
        U5(imageView7, imageView8, str);
        ImageView imageView9 = layoutWidgetAudioPkContributionAvatarBinding2.userAvatar2;
        r.g(imageView9, "userAvatar2");
        ImageView imageView10 = layoutWidgetAudioPkContributionAvatarBinding2.userAvatarWear2;
        r.g(imageView10, "userAvatarWear2");
        U5(imageView9, imageView10, str2);
        ImageView imageView11 = layoutWidgetAudioPkContributionAvatarBinding2.userAvatar3;
        r.g(imageView11, "userAvatar3");
        ImageView imageView12 = layoutWidgetAudioPkContributionAvatarBinding2.userAvatarWear3;
        r.g(imageView12, "userAvatarWear3");
        U5(imageView11, imageView12, str3);
    }

    public final void R5(com.kiyo.mobile.room.dialog.audioPk.a aVar) {
        r.h(aVar, "delegate");
        this.d = aVar;
    }

    public final void S5(boolean z, List list) {
        String avatar;
        String avatar2;
        String avatar3;
        if (list != null) {
            String str = "";
            if (list.isEmpty() || (avatar = ((AudioPkTopInfo) list.get(0)).getAvatar()) == null) {
                avatar = "";
            }
            if (list.size() <= 1 || (avatar2 = ((AudioPkTopInfo) list.get(1)).getAvatar()) == null) {
                avatar2 = "";
            }
            if (list.size() > 2 && (avatar3 = ((AudioPkTopInfo) list.get(2)).getAvatar()) != null) {
                str = avatar3;
            }
            Q5(z, avatar, avatar2, str);
        }
    }

    protected void initiate() {
        AudioPKPanelInfoAttachment audioPKPanelInfoAttachment = this.b;
        if (audioPKPanelInfoAttachment != null) {
            int result = audioPKPanelInfoAttachment.getUserInfo().getResult();
            if (result == 0) {
                T5().icStatus.setBackgroundResource(R.mipmap.icon_audio_pk_status_draw);
                com.tongdaxing.erban.libcommon.ext.b.h(T5().userWin);
                com.tongdaxing.erban.libcommon.ext.b.h(T5().touserWin);
            } else if (result == 1) {
                T5().icStatus.setBackgroundResource(R.mipmap.icon_audio_pk_status_victory);
                com.tongdaxing.erban.libcommon.ext.b.l(T5().userWin);
                com.tongdaxing.erban.libcommon.ext.b.h(T5().touserWin);
            } else if (result == 2) {
                T5().icStatus.setBackgroundResource(R.mipmap.icon_audio_pk_status_lose);
                com.tongdaxing.erban.libcommon.ext.b.h(T5().userWin);
                com.tongdaxing.erban.libcommon.ext.b.l(T5().touserWin);
            }
            h.j(T5().userAvatar, audioPKPanelInfoAttachment.getUserInfo().getAvatar(), true, 0, 0, 12, (Object) null);
            T5().tvUserId.setText("ID:" + audioPKPanelInfoAttachment.getUserInfo().getUserNo());
            h.j(T5().touserAvatar, audioPKPanelInfoAttachment.getToUserInfo().getAvatar(), true, 0, 0, 12, (Object) null);
            T5().tvTouserId.setText("ID:" + audioPKPanelInfoAttachment.getToUserInfo().getUserNo());
            T5().layoutPanelProgressBar.f(audioPKPanelInfoAttachment.getUserInfo().getValue(), audioPKPanelInfoAttachment.getToUserInfo().getValue());
            S5(true, audioPKPanelInfoAttachment.getUserInfo().getTop());
            S5(false, audioPKPanelInfoAttachment.getToUserInfo().getTop());
        }
    }

    @CoreEvent(coreClientClass = IAudioPkCoreClient.class)
    public final void onAudioPkInviteRejected() {
        dismissAllowingStateLoss();
    }

    @CoreEvent(coreClientClass = IAudioPkCoreClient.class)
    public final void onAudioPkMatchSuccess() {
        dismissAllowingStateLoss();
    }

    @CoreEvent(coreClientClass = IAudioPkCoreClient.class)
    public final void onAudioPkUpdateAutoMatch() {
        dismissAllowingStateLoss();
    }

    public void onDismiss(DialogInterface dialogInterface) {
        r.h(dialogInterface, "dialog");
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialogInterface);
        this.d = null;
    }
}