package com.kiyo.mobile.ui.widget.dialog;

import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.f;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.ui.widget.dialog.ShareDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.DialogShareBinding;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.share.PlatformName;
import com.tongdaxing.xchat_core.share.ShareInfo;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import lc.n;
import vh.l;

public final class ShareDialog extends BaseCustomDialogFragment {
    private final boolean b;
    private final ShareInfo c;
    private final v d;
    private final b e;
    static final /* synthetic */ j[] g = {u.f(new MutablePropertyReference1Impl(ShareDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/ui/widget/dialog/ShareDialogDelegate;", 0)), u.i(new PropertyReference1Impl(ShareDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogShareBinding;", 0))};
    public static final a f = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final ShareDialog a(boolean z, ShareInfo shareInfo) {
            return new ShareDialog(z, shareInfo);
        }

        private a() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ShareDialog() {
        ShareInfo shareInfo = null;
        this(false, shareInfo, 3, shareInfo);
    }

    private final DialogShareBinding Y5() {
        return (DialogShareBinding) this.e.g(this, g[1]);
    }

    private final n Z5() {
        return (n) this.d.a(this, g[0]);
    }

    public static final void a6(ShareDialog shareDialog, View view) {
        FirebaseStatisticManager.onFirebaseEvent("click_room_share_fr");
        n nVarZ5 = shareDialog.Z5();
        if (nVarZ5 != null) {
            nVarZ5.v4();
        }
        shareDialog.dismiss();
    }

    public static final void b6(ShareDialog shareDialog, View view) {
        FirebaseStatisticManager.onFirebaseEvent("click_room_share_fans");
        n nVarZ5 = shareDialog.Z5();
        if (nVarZ5 != null) {
            nVarZ5.S2();
        }
        shareDialog.dismiss();
    }

    public static final void c6(ShareDialog shareDialog, View view) {
        FirebaseStatisticManager.onFirebaseEvent("click_room_share_fb");
        n nVarZ5 = shareDialog.Z5();
        if (nVarZ5 != null) {
            nVarZ5.T2(PlatformName.Facebook, shareDialog.c);
        }
        shareDialog.dismiss();
    }

    public static final void d6(ShareDialog shareDialog, View view) {
        FirebaseStatisticManager.onFirebaseEvent("click_room_share_fb");
        n nVarZ5 = shareDialog.Z5();
        if (nVarZ5 != null) {
            nVarZ5.T2(PlatformName.WhatsApp, shareDialog.c);
        }
        shareDialog.dismiss();
    }

    public static final void e6(ShareDialog shareDialog, View view) {
        FirebaseStatisticManager.onFirebaseEvent("click_room_share_fb");
        n nVarZ5 = shareDialog.Z5();
        if (nVarZ5 != null) {
            nVarZ5.T2(PlatformName.Line, shareDialog.c);
        }
        shareDialog.dismiss();
    }

    public static final void f6(ShareDialog shareDialog, View view) {
        FirebaseStatisticManager.onFirebaseEvent("click_room_share_fb");
        ShareInfo shareInfo = shareDialog.c;
        CharSequence charSequence = (shareInfo != null ? shareInfo.text : null) + "\n" + (shareInfo != null ? shareInfo.linkUrl : null);
        CharSequence charSequence2 = charSequence.length() > 0 ? charSequence : null;
        if (charSequence2 != null) {
            ToastUtils.u(R.string.message_view_copy_success);
            f.a(charSequence2);
        }
        shareDialog.dismiss();
    }

    public static final void g6(ShareDialog shareDialog, View view) {
        shareDialog.dismiss();
    }

    public static final void h6(ShareDialog shareDialog, View view) {
        shareDialog.dismiss();
    }

    public static final ShareDialog i6(boolean z, ShareInfo shareInfo) {
        return f.a(z, shareInfo);
    }

    private final void j6(n nVar) {
        this.d.b(this, g[0], nVar);
    }

    protected void G5(View view) {
        if (this.b) {
            com.tongdaxing.erban.libcommon.ext.b.h(Y5().tvShareFriends);
            com.tongdaxing.erban.libcommon.ext.b.h(Y5().tvShareFans);
        }
        Y5().tvShareFriends.setOnClickListener(new View.OnClickListener() { // from class: lc.f
            public final void onClick(View view2) {
                ShareDialog.a6(this.a, view2);
            }
        });
        Y5().tvShareFans.setOnClickListener(new View.OnClickListener() { // from class: lc.g
            public final void onClick(View view2) {
                ShareDialog.b6(this.a, view2);
            }
        });
        Y5().tvFacebook.setOnClickListener(new View.OnClickListener() { // from class: lc.h
            public final void onClick(View view2) {
                ShareDialog.c6(this.a, view2);
            }
        });
        Y5().tvWhatsapp.setOnClickListener(new View.OnClickListener() { // from class: lc.i
            public final void onClick(View view2) {
                ShareDialog.d6(this.a, view2);
            }
        });
        Y5().tvLine.setOnClickListener(new View.OnClickListener() { // from class: lc.j
            public final void onClick(View view2) {
                ShareDialog.e6(this.a, view2);
            }
        });
        Y5().tvCopy.setOnClickListener(new View.OnClickListener() { // from class: lc.k
            public final void onClick(View view2) {
                ShareDialog.f6(this.a, view2);
            }
        });
        Y5().tvCancel.setOnClickListener(new View.OnClickListener() { // from class: lc.l
            public final void onClick(View view2) {
                ShareDialog.g6(this.a, view2);
            }
        });
        Y5().blankClose.setOnClickListener(new View.OnClickListener() { // from class: lc.m
            public final void onClick(View view2) {
                ShareDialog.h6(this.a, view2);
            }
        });
    }

    protected int J5() {
        return R.layout.dialog_share;
    }

    protected int K5() {
        return 80;
    }

    protected void O5(Window window) {
        WindowManager.LayoutParams attributes;
        super.O5(window);
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.dimAmount = 0.0f;
    }

    public final void X5(n nVar) {
        j6(nVar);
    }

    public ShareDialog(boolean z, ShareInfo shareInfo) {
        this.b = z;
        this.c = shareInfo;
        this.d = new v();
        this.e = new b(DialogShareBinding.class, this, (l) null, 4, (k) null);
    }

    public /* synthetic */ ShareDialog(boolean z, ShareInfo shareInfo, int i, k kVar) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? null : shareInfo);
    }
}