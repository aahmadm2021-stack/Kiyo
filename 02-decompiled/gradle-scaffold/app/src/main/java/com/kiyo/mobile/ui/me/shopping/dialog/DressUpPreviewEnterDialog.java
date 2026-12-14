package com.kiyo.mobile.ui.me.shopping.dialog;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.ui.me.shopping.dialog.DressUpPreviewEnterDialog;
import com.netease.nim.uikit.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.databinding.DialogDressUpPreviewEnterBinding;
import com.tongdaxing.erban.libcommon.ext.e;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import jb.j;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.q;
import od.d;
import of.h;
import vh.l;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Store Buyer / Gifter vs Wearer (Frames & Entrances)
 */

public final class DressUpPreviewEnterDialog extends BaseCustomDialogFragment {
    private final e b = new e(new b(this));
    private DressUpInfo c;
    private UserInfo d;
    private j e;
    static final /* synthetic */ kotlin.reflect.j[] g = {u.i(new PropertyReference1Impl(DressUpPreviewEnterDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogDressUpPreviewEnterBinding;", 0))};
    public static final a f = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final DressUpPreviewEnterDialog a(DressUpInfo dressUpInfo) {
            r.h(dressUpInfo, "dressUpInfo");
            DressUpPreviewEnterDialog dressUpPreviewEnterDialog = new DressUpPreviewEnterDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("data", dressUpInfo);
            dressUpPreviewEnterDialog.setArguments(bundle);
            return dressUpPreviewEnterDialog;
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
            Object objInvoke = DialogDressUpPreviewEnterBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogDressUpPreviewEnterBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogDressUpPreviewEnterBinding");
        }
    }

    private final DialogDressUpPreviewEnterBinding T5() {
        return (DialogDressUpPreviewEnterBinding) this.b.c(this, g[0]);
    }

    public static final q U5(DressUpPreviewEnterDialog dressUpPreviewEnterDialog, SVGADynamicEntity sVGADynamicEntity) {
        r.h(sVGADynamicEntity, "$this$load");
        UserInfo userInfo = dressUpPreviewEnterDialog.d;
        if (userInfo != null) {
            String avatar = userInfo.getAvatar();
            String avatar2 = userInfo.getAvatar();
            r.g(avatar2, "getAvatar(...)");
            if (!kotlin.text.q.W(avatar2, "roundPic", false, 2, (Object) null)) {
                avatar = userInfo.getAvatar() + "|roundPic/radius/!50p";
            }
            r.e(avatar);
            SVGADynamicEntity.y(sVGADynamicEntity, avatar, "juxing1", null, 4, null);
            r.e(avatar);
            SVGADynamicEntity.y(sVGADynamicEntity, avatar, "touxiang", null, 4, null);
            String string = sVGADynamicEntity.f().getString(R.string.user_enter_room_banner, new Object[]{userInfo.getNick()});
            r.g(string, "getString(...)");
            int color = Color.parseColor("#FFFFFFFF");
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.MARQUEE;
            int i = 800;
            k kVar = null;
            float f2 = 20.0f;
            float f3 = 1.0f;
            int i2 = 1;
            Typeface typeface = null;
            float f4 = 0.0f;
            float f5 = 0.0f;
            sVGADynamicEntity.B("juxing2", new d(string, f2, f3, color, i2, typeface, alignment, truncateAt, f4, f5, i, kVar));
            sVGADynamicEntity.B("zi", new d(string, f2, f3, Color.parseColor("#FFFFFFFF"), i2, typeface, alignment, truncateAt, f4, f5, i, kVar));
        }
        return q.a;
    }

    public static final void V5(DressUpPreviewEnterDialog dressUpPreviewEnterDialog, View view) {
        dressUpPreviewEnterDialog.dismiss();
    }

    public static final void W5(DressUpPreviewEnterDialog dressUpPreviewEnterDialog, View view) {
        j jVar = dressUpPreviewEnterDialog.e;
        if (jVar != null) {
            jVar.i5(dressUpPreviewEnterDialog.c);
        }
        dressUpPreviewEnterDialog.dismiss();
    }

    protected void E5(Bundle bundle) {
        super.E5(bundle);
        if (bundle != null) {
            this.c = bundle.getParcelable("data");
        }
        this.d = CoreManager.getCore(IUserCore.class).getCacheLoginUserInfo();
        if (this.c == null) {
            dismiss();
            q qVar = q.a;
        }
    }

    protected void G5(View view) {
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.dp_293);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(R.dimen.dp_303);
        h.K(T5().bg, AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_dress_up_preview_enter), dimensionPixelOffset, dimensionPixelOffset2);
        DressUpInfo dressUpInfo = this.c;
        if (dressUpInfo != null) {
            T5().btnBuy.setText(getString((dressUpInfo.isPurchased() || dressUpInfo.isPurchasedAndWear()) ? R.string.txt_renewal_fee : R.string.buy_for_myself));
            SVGAImageView.q(T5().svgaEnter, DESUtils.DESAndBase64DecryptByCar(dressUpInfo.getVggUrl()), new com.opensource.svgaplayer.d(dimensionPixelOffset, dimensionPixelOffset2, true, false, false, 0, 56, null), (l) null, new l() { // from class: lb.c
                public final Object invoke(Object obj) {
                    return DressUpPreviewEnterDialog.U5(this.a, (SVGADynamicEntity) obj);
                }
            }, 4, (Object) null);
        }
    }

    protected int J5() {
        return R.layout.dialog_dress_up_preview_enter;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        T5().btnClose.setOnClickListener(new View.OnClickListener() { // from class: lb.a
            public final void onClick(View view) {
                DressUpPreviewEnterDialog.V5(this.a, view);
            }
        });
        T5().btnBuy.setOnClickListener(new View.OnClickListener() { // from class: lb.b
            public final void onClick(View view) {
                DressUpPreviewEnterDialog.W5(this.a, view);
            }
        });
    }

    protected boolean M5() {
        return false;
    }

    protected void O5(Window window) {
        if (window != null) {
            window.setLayout(-2, -2);
        }
    }

    public final void S5(j jVar) {
        this.e = jVar;
    }
}