package com.kiyo.mobile.ui.me.shopping.dialog;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.ui.me.shopping.dialog.DressUpPreviewRoomChatDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.DialogDressUpPreviewRoomChatBgBinding;
import com.tongdaxing.erban.libcommon.ext.e;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_core.ninepatch.NinePatchBitmapLoader;
import jb.j;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.q;
import of.h;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Store Buyer / Gifter vs Wearer (Frames & Entrances)
 */

public final class DressUpPreviewRoomChatDialog extends BaseCustomDialogFragment {
    private final e b = new e(new b(this));
    private DressUpInfo c;
    private j d;
    static final /* synthetic */ kotlin.reflect.j[] f = {u.i(new PropertyReference1Impl(DressUpPreviewRoomChatDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogDressUpPreviewRoomChatBgBinding;", 0))};
    public static final a e = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final DressUpPreviewRoomChatDialog a(DressUpInfo dressUpInfo) {
            r.h(dressUpInfo, "dressUpInfo");
            DressUpPreviewRoomChatDialog dressUpPreviewRoomChatDialog = new DressUpPreviewRoomChatDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("data", dressUpInfo);
            dressUpPreviewRoomChatDialog.setArguments(bundle);
            return dressUpPreviewRoomChatDialog;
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
            Object objInvoke = DialogDressUpPreviewRoomChatBgBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogDressUpPreviewRoomChatBgBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogDressUpPreviewRoomChatBgBinding");
        }
    }

    private final DialogDressUpPreviewRoomChatBgBinding S5() {
        return (DialogDressUpPreviewRoomChatBgBinding) this.b.c(this, f[0]);
    }

    public static final void T5(DressUpPreviewRoomChatDialog dressUpPreviewRoomChatDialog, View view) {
        dressUpPreviewRoomChatDialog.dismiss();
    }

    public static final void U5(DressUpPreviewRoomChatDialog dressUpPreviewRoomChatDialog, View view) {
        j jVar = dressUpPreviewRoomChatDialog.d;
        if (jVar != null) {
            jVar.i5(dressUpPreviewRoomChatDialog.c);
        }
        dressUpPreviewRoomChatDialog.dismiss();
    }

    protected void E5(Bundle bundle) {
        super.E5(bundle);
        if (bundle != null) {
            this.c = bundle.getParcelable("data");
        }
        if (this.c == null) {
            dismiss();
            q qVar = q.a;
        }
    }

    protected void G5(View view) {
        h.B(S5().bg, R.mipmap.bg_room_audio_default, R.dimen.dp_6, 0, 4, (Object) null);
        DressUpInfo dressUpInfo = this.c;
        if (dressUpInfo != null) {
            S5().btnBuy.setText(getString((dressUpInfo.isPurchased() || dressUpInfo.isPurchasedAndWear()) ? R.string.txt_renewal_fee : R.string.buy_for_myself));
            S5().tv1.setTextColor(Color.parseColor(dressUpInfo.getColor()));
            S5().tv2.setTextColor(Color.parseColor(dressUpInfo.getColor()));
            NinePatchBitmapLoader.Companion companion = NinePatchBitmapLoader.Companion;
            companion.getInstance().doLoadNinePatch(S5().tv1, dressUpInfo.getPicUrl(), R.drawable.bg_live_msg_default);
            companion.getInstance().doLoadNinePatch(S5().tv2, dressUpInfo.getPicUrl(), R.drawable.bg_live_msg_default);
        }
    }

    protected int J5() {
        return R.layout.dialog_dress_up_preview_room_chat_bg;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        S5().btnClose.setOnClickListener(new View.OnClickListener() { // from class: lb.d
            public final void onClick(View view) {
                DressUpPreviewRoomChatDialog.T5(this.a, view);
            }
        });
        S5().btnBuy.setOnClickListener(new View.OnClickListener() { // from class: lb.e
            public final void onClick(View view) {
                DressUpPreviewRoomChatDialog.U5(this.a, view);
            }
        });
    }

    protected boolean M5() {
        return false;
    }

    protected void O5(Window window) {
        if (window != null) {
            Dimens dimens = Dimens.INSTANCE;
            if (dimens.getDecorViewPaddingBottom() > 0) {
                window.setLayout(-1, -1);
            } else {
                window.setLayout(-1, dimens.getScreenHeight());
            }
        }
    }

    public final void R5(j jVar) {
        this.d = jVar;
    }
}