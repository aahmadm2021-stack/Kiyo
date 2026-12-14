package com.kiyo.mobile.room.dialog.roomModel;

import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.dialog.roomModel.RoomModeBirthdayProgressDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.DialogAudioBirthdayBoxProgressBinding;
import com.tongdaxing.erban.libcommon.ext.e;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelBirthdayProgressInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import java.util.Arrays;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.jvm.internal.x;
import kotlin.reflect.j;
import n9.j0;

public final class RoomModeBirthdayProgressDialog extends BaseCustomDialogFragment {
    private final e b = new e(new b(this));
    private RoomModelBirthdayProgressInfo c;
    private j0 d;
    static final /* synthetic */ j[] f = {u.i(new PropertyReference1Impl(RoomModeBirthdayProgressDialog.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/DialogAudioBirthdayBoxProgressBinding;", 0))};
    public static final a e = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RoomModeBirthdayProgressDialog a() {
            return new RoomModeBirthdayProgressDialog();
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
            Object objInvoke = DialogAudioBirthdayBoxProgressBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogAudioBirthdayBoxProgressBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogAudioBirthdayBoxProgressBinding");
        }
    }

    private final DialogAudioBirthdayBoxProgressBinding S5() {
        return (DialogAudioBirthdayBoxProgressBinding) this.b.c(this, f[0]);
    }

    public static final void T5(RoomModeBirthdayProgressDialog roomModeBirthdayProgressDialog, View view) {
        j0 j0Var = roomModeBirthdayProgressDialog.d;
        if (j0Var != null) {
            j0Var.h5(BaseUrl.ROOM_MODEL_RULE_TYPE_BIRTHDAY_BOX);
        }
        roomModeBirthdayProgressDialog.dismiss();
    }

    public static final void U5(RoomModeBirthdayProgressDialog roomModeBirthdayProgressDialog, View view) {
        roomModeBirthdayProgressDialog.dismiss();
    }

    protected int J5() {
        return R.layout.dialog_audio_birthday_box_progress;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        S5().icRule.setOnClickListener(new View.OnClickListener() { // from class: n9.e
            public final void onClick(View view) {
                RoomModeBirthdayProgressDialog.T5(this.a, view);
            }
        });
        S5().btnConfirm.setOnClickListener(new View.OnClickListener() { // from class: n9.f
            public final void onClick(View view) {
                RoomModeBirthdayProgressDialog.U5(this.a, view);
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

    public final void R5(j0 j0Var) {
        r.h(j0Var, "delegate");
        this.d = j0Var;
    }

    protected void initiate() {
        RoomModelBirthdayProgressInfo birthdayProgressInfo = AvRoomDataManager.get().getBirthdayProgressInfo();
        this.c = birthdayProgressInfo;
        if (birthdayProgressInfo == null) {
            dismiss();
            return;
        }
        TextView textView = S5().tvContent1;
        x xVar = x.a;
        String string = getString(R.string.room_model_birthday_gift_box_content1);
        r.g(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{StringUtils.decimalFormat(birthdayProgressInfo.getTotalProcess())}, 1));
        r.g(str, "format(...)");
        textView.setText(str);
        S5().progress.setMax(birthdayProgressInfo.getTotalProcess());
        S5().progress.setProgress((int) birthdayProgressInfo.getProcess());
        S5().tvValue.setText(birthdayProgressInfo.getProcess() + "/" + birthdayProgressInfo.getTotalProcess());
        TextView textView2 = S5().tvContent2;
        String string2 = getString(R.string.room_model_birthday_gift_box_content2);
        r.g(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{Double.valueOf(((double) birthdayProgressInfo.getTotalProcess()) - birthdayProgressInfo.getProcess())}, 1));
        r.g(str2, "format(...)");
        textView2.setText(str2);
    }
}