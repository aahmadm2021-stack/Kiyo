package com.kiyo.mobile.room.dialog.roomModel;

import android.os.Bundle;
import android.text.Spanned;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.dialog.roomModel.RoomModelTipDialog;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.team.helper.AnnouncementHelper;
import com.tongdaxing.erban.databinding.DialogLayoutRoomModelTipBinding;
import com.tongdaxing.erban.libcommon.ext.e;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import n9.i1;

public final class RoomModelTipDialog extends BaseCustomDialogFragment {
    private final e b = new e(new b(this));
    private i1 c;
    private String d;
    private String e;
    private String f;
    private Spanned g;
    static final /* synthetic */ j[] i = {u.i(new PropertyReference1Impl(RoomModelTipDialog.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/DialogLayoutRoomModelTipBinding;", 0))};
    public static final a h = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public static /* synthetic */ RoomModelTipDialog b(a aVar, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                str3 = null;
            }
            return aVar.a(str, str2, str3);
        }

        public final RoomModelTipDialog a(String str, String str2, String str3) {
            RoomModelTipDialog roomModelTipDialog = new RoomModelTipDialog();
            Bundle bundle = new Bundle();
            bundle.putString(AnnouncementHelper.JSON_KEY_TITLE, str);
            bundle.putString("content", str2);
            bundle.putString("ok", str3);
            roomModelTipDialog.setArguments(bundle);
            return roomModelTipDialog;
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
            Object objInvoke = DialogLayoutRoomModelTipBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogLayoutRoomModelTipBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogLayoutRoomModelTipBinding");
        }
    }

    private final DialogLayoutRoomModelTipBinding S5() {
        return (DialogLayoutRoomModelTipBinding) this.b.c(this, i[0]);
    }

    public static final void U5(RoomModelTipDialog roomModelTipDialog, View view) {
        roomModelTipDialog.dismiss();
    }

    public static final void V5(RoomModelTipDialog roomModelTipDialog, View view) {
        i1 i1Var = roomModelTipDialog.c;
        if (i1Var != null) {
            i1Var.a();
        }
        roomModelTipDialog.dismiss();
    }

    protected void E5(Bundle bundle) {
        if (bundle != null) {
            this.d = bundle.getString(AnnouncementHelper.JSON_KEY_TITLE);
            this.e = bundle.getString("content");
            this.f = bundle.getString("ok", getString(R.string.confirm));
        }
    }

    protected int J5() {
        return R.layout.dialog_layout_room_model_tip;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        S5().btnCancel.setOnClickListener(new View.OnClickListener() { // from class: n9.g1
            public final void onClick(View view) {
                RoomModelTipDialog.U5(this.a, view);
            }
        });
        S5().btnOk.setOnClickListener(new View.OnClickListener() { // from class: n9.h1
            public final void onClick(View view) {
                RoomModelTipDialog.V5(this.a, view);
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

    public final void R5(i1 i1Var) {
        r.h(i1Var, "delegate");
        this.c = i1Var;
    }

    public final void T5(Spanned spanned) {
        r.h(spanned, "span");
        this.g = spanned;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    protected void initiate() {
        CharSequence charSequence = this.d;
        if (charSequence == null) {
            com.tongdaxing.erban.libcommon.ext.b.h(S5().tvTitle);
        } else {
            if (charSequence.length() <= 0) {
                charSequence = null;
            }
            if (charSequence != null) {
                com.tongdaxing.erban.libcommon.ext.b.l(S5().tvTitle);
                S5().tvTitle.setText(charSequence);
            } else {
                com.tongdaxing.erban.libcommon.ext.b.h(S5().tvTitle);
            }
        }
        AppCompatTextView appCompatTextView = S5().message;
        String str = this.g;
        if (str == null) {
            str = this.e;
        }
        appCompatTextView.setText(str);
        S5().btnOk.setText(this.f);
    }
}