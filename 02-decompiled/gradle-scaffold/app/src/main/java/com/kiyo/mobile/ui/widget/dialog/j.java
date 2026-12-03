package com.kiyo.mobile.ui.widget.dialog;

import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.k;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.databinding.DialogShareBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.share.PlatformName;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import z4.b;

// Source file: SourceFile
public final class j extends com.google.android.material.bottomsheet.BottomSheetDialog {
    static final kotlin.reflect.j[] e;
    private final android.content.Context a;
    private final boolean b;
    private final com.tongdaxing.erban.libcommon.ext.n c;
    private com.tongdaxing.erban.databinding.DialogShareBinding d;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(j.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/ui/widget/dialog/ShareDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        j.e = new j[][1];
    }

    public j(android.content.Context p0) {
        t.f(p0, "_context");
        super(p0, 0, 2, 0);
    }

    public j(android.content.Context p0, boolean p1) {
        t.f(p0, "_context");
        super(p0, R.style.ErbanBottomSheetDialog);
        this.a = p0;
        this.b = p1;
        n p0 = new n();
        this.c = p0;
    }

    public j(android.content.Context p0, boolean p1, int p2, kotlin.jvm.internal.o p3) {
        if ((p2 & 2) != 0) {
        }
        super(p0, 1);
    }

    public static void b(com.kiyo.mobile.ui.widget.dialog.j p0, android.view.View p1) {
        j.l(p0, p1);
    }

    public static void c(com.kiyo.mobile.ui.widget.dialog.j p0, android.view.View p1) {
        j.q(p0, p1);
    }

    public static void d(com.kiyo.mobile.ui.widget.dialog.j p0, android.view.View p1) {
        j.m(p0, p1);
    }

    public static void e(com.kiyo.mobile.ui.widget.dialog.j p0, android.view.View p1) {
        j.k(p0, p1);
    }

    public static void f(com.kiyo.mobile.ui.widget.dialog.j p0, android.view.View p1) {
        j.p(p0, p1);
    }

    public static void g(com.kiyo.mobile.ui.widget.dialog.j p0, android.view.View p1) {
        j.n(p0, p1);
    }

    public static void h(com.kiyo.mobile.ui.widget.dialog.j p0, android.view.View p1) {
        j.o(p0, p1);
    }

    private final com.kiyo.mobile.ui.widget.dialog.l j() {
        Object v0 = this.c.a(this, j.e[0]);
        return ((l) v0);
    }

    private static final void k(com.kiyo.mobile.ui.widget.dialog.j p0, android.view.View p1) {
        t.f(p0, "this$0");
        b.c("click_room_share_fr");
        l p1 = p0.j();
        if (p1 != 0) {
            p1.i2();
        }
        p0.dismiss();
    }

    private static final void l(com.kiyo.mobile.ui.widget.dialog.j p0, android.view.View p1) {
        t.f(p0, "this$0");
        b.c("click_room_share_fans");
        l p1 = p0.j();
        if (p1 != 0) {
            p1.J();
        }
        p0.dismiss();
    }

    private static final void m(com.kiyo.mobile.ui.widget.dialog.j p0, android.view.View p1) {
        t.f(p0, "this$0");
        b.c("click_room_share_fb");
        l p1 = p0.j();
        if (p1 != 0) {
            p1.n3(PlatformName.Facebook);
        }
        p0.dismiss();
    }

    private static final void n(com.kiyo.mobile.ui.widget.dialog.j p0, android.view.View p1) {
        t.f(p0, "this$0");
        b.c("click_room_share_fb");
        l p1 = p0.j();
        if (p1 != 0) {
            p1.n3(PlatformName.WhatsApp);
        }
        p0.dismiss();
    }

    private static final void o(com.kiyo.mobile.ui.widget.dialog.j p0, android.view.View p1) {
        t.f(p0, "this$0");
        b.c("click_room_share_fb");
        l p1 = p0.j();
        if (p1 != 0) {
            p1.n3(PlatformName.Line);
        }
        p0.dismiss();
    }

    private static final void p(com.kiyo.mobile.ui.widget.dialog.j p0, android.view.View p1) {
        t.f(p0, "this$0");
        b.c("click_room_share_fb");
        l p1 = p0.j();
        if (p1 != 0) {
            p1.C2();
        }
        p0.dismiss();
    }

    private static final void q(com.kiyo.mobile.ui.widget.dialog.j p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
    }

    private final void r(com.kiyo.mobile.ui.widget.dialog.l p0) {
        this.c.b(this, j.e[0], p0);
    }

    public final void i(com.kiyo.mobile.ui.widget.dialog.l p0) {
        this.r(p0);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        this.setCanceledOnTouchOutside(1);
        LayoutInflater p0 = this.getLayoutInflater();
        DialogShareBinding p0 = DialogShareBinding.inflate(p0);
        t.c(p0);
        this.d = p0;
        View p0 = p0.getRoot();
        this.setContentView(p0);
        if (this.b != 0) {
            if (this.d == 0) {
                t.x("_binding");
            }
            c.i(0.tvShareFriends);
            if (this.d == 0) {
                t.x("_binding");
            }
            c.i(0.tvShareFans);
        }
        Window p0 = this.getWindow();
        if (p0 != 0) {
            WindowManager$LayoutParams p0 = p0.getAttributes();
        } else {
        }
        if (0 == 0) {
            WindowManager$LayoutParams p0 = new WindowManager$LayoutParams(-1, -1);
        }
        p0.width = -1;
        p0.height = -1;
        Window v2 = this.getWindow();
        if (v2 == 0) {
        } else {
            v2.setAttributes(p0);
        }
        if (this.d == 0) {
            t.x("_binding");
        }
        c v2 = new c(this);
        0.tvShareFriends.setOnClickListener(v2);
        if (this.d == 0) {
            t.x("_binding");
        }
        d v2 = new d(this);
        0.tvShareFans.setOnClickListener(v2);
        if (this.d == 0) {
            t.x("_binding");
        }
        e v2 = new e(this);
        0.tvFacebook.setOnClickListener(v2);
        if (this.d == 0) {
            t.x("_binding");
        }
        f v2 = new f(this);
        0.tvWhatsapp.setOnClickListener(v2);
        if (this.d == 0) {
            t.x("_binding");
        }
        g v2 = new g(this);
        0.tvLine.setOnClickListener(v2);
        if (this.d == 0) {
            t.x("_binding");
        }
        h v2 = new h(this);
        0.tvCopy.setOnClickListener(v2);
        if (this.d == 0) {
            t.x("_binding");
        } else {
        }
        i v0 = new i(this);
        this.d.tvCancel.setOnClickListener(v0);
    }

    public void show() {
        try {
            this.show();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

}