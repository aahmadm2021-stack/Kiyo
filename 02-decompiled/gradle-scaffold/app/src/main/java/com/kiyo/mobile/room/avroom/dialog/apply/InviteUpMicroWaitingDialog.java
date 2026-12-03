package com.kiyo.mobile.room.avroom.dialog.apply;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.im.NotifyInfo;
import j9.c;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.z;
import kotlin.reflect.h;
import kotlin.reflect.j;

// Source file: SourceFile
public final class InviteUpMicroWaitingDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.room.avroom.dialog.apply.InviteUpMicroWaitingDialog$a h;
    static final kotlin.reflect.j[] i;
    private com.tongdaxing.xchat_core.bean.im.NotifyInfo b;
    private com.juxiao.androidx.widget.DrawableTextView c;
    private com.juxiao.androidx.widget.DrawableTextView d;
    private int e;
    private final com.tongdaxing.erban.libcommon.ext.n f;
    private android.os.Handler g;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(InviteUpMicroWaitingDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/dialog/apply/InviteUpMicroWaitingDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        InviteUpMicroWaitingDialog.i = new j[][1];
        InviteUpMicroWaitingDialog$a v0 = new InviteUpMicroWaitingDialog$a(0);
        InviteUpMicroWaitingDialog.h = v0;
    }

    public InviteUpMicroWaitingDialog() {
        super();
        this.e = 20;
        n v0 = new n();
        this.f = v0;
        Looper v0 = Looper.getMainLooper();
        InviteUpMicroWaitingDialog$d v1 = new InviteUpMicroWaitingDialog$d(this, v0);
        this.g = v1;
    }

    public static final int a4(com.kiyo.mobile.room.avroom.dialog.apply.InviteUpMicroWaitingDialog p0) {
        return p0.e;
    }

    public static final com.tongdaxing.xchat_core.bean.im.NotifyInfo b4(com.kiyo.mobile.room.avroom.dialog.apply.InviteUpMicroWaitingDialog p0) {
        return p0.b;
    }

    public static final com.juxiao.androidx.widget.DrawableTextView c4(com.kiyo.mobile.room.avroom.dialog.apply.InviteUpMicroWaitingDialog p0) {
        return p0.c;
    }

    public static final com.kiyo.mobile.room.avroom.dialog.apply.a d4(com.kiyo.mobile.room.avroom.dialog.apply.InviteUpMicroWaitingDialog p0) {
        a p0 = p0.g4();
        return p0;
    }

    public static final void e4(com.kiyo.mobile.room.avroom.dialog.apply.InviteUpMicroWaitingDialog p0, int p1) {
        p0.e = p1;
    }

    private final com.kiyo.mobile.room.avroom.dialog.apply.a g4() {
        Object v0 = this.f.a(this, InviteUpMicroWaitingDialog.i[0]);
        return ((a) v0);
    }

    private final void h4(com.kiyo.mobile.room.avroom.dialog.apply.a p0) {
        this.f.b(this, InviteUpMicroWaitingDialog.i[0], p0);
    }

    protected void P3(android.os.Bundle p0) {
        if (p0 != 0) {
            Parcelable p0 = p0.getParcelable("NOTIFY_INFO");
        } else {
        }
        this.b = 0;
    }

    protected void R3(android.view.View p0) {
        if (p0 != 0) {
            View v1 = p0.findViewById(R.id.tv_reject);
        } else {
        }
        this.c = 0;
        if (p0 != 0) {
            View p0 = p0.findViewById(R.id.tv_confirm);
        }
        this.d = ((DrawableTextView) p0);
    }

    protected int U3() {
        return R.layout.layout_dialog_invite_up_micro_waiting;
    }

    protected int V3() {
        return 17;
    }

    protected void W3() {
        if (this.c != 0) {
            InviteUpMicroWaitingDialog$b v1 = new InviteUpMicroWaitingDialog$b(this);
            this.c.setOnClickListener(v1);
        }
        if (this.d != 0) {
            InviteUpMicroWaitingDialog$c v1 = new InviteUpMicroWaitingDialog$c(this);
            this.d.setOnClickListener(v1);
        }
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            p0.setLayout(-1, -2);
        }
    }

    public final void f4(com.kiyo.mobile.room.avroom.dialog.apply.a p0) {
        this.h4(p0);
    }

    protected void initiate() {
        this.e = 20;
        if (this.c == 0) {
        } else {
            String v3 = this.getString(R.string.invite_up_micro_reject);
            t.e(v3, "getString(...)");
            Integer v6 = Integer.valueOf(this.e);
            new Object[][1][0] = v6;
            Object[] v4 = Arrays.copyOf(new Object[][1], 1);
            String v2 = String.format(Locale.US, v3, v4);
            t.e(v2, "format(locale, format, *args)");
            Spanned v2 = Html.fromHtml(v2);
            this.c.setText(v2);
        }
        if (this.g != 0) {
            this.g.removeCallbacksAndMessages(0);
        }
        if (this.g != 0) {
            this.g.sendEmptyMessageDelayed(0, 1000, "format(locale, format, *args)");
        }
    }

    public void onDestroyView() {
        if (this.g != 0) {
            this.g.removeCallbacksAndMessages(0);
        }
        this.g = 0;
        this.onDestroyView();
    }

    // === Inner / Anonymous Class: InviteUpMicroWaitingDialog$a ===
    // Source file: SourceFile
    public final class InviteUpMicroWaitingDialog$a {
        private InviteUpMicroWaitingDialog$a() {
            super();
        }

        public InviteUpMicroWaitingDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.dialog.apply.InviteUpMicroWaitingDialog a(com.tongdaxing.xchat_core.bean.im.NotifyInfo p0) {
            t.f(p0, "notifyInfo");
            InviteUpMicroWaitingDialog v0 = new InviteUpMicroWaitingDialog();
            Bundle v1 = new Bundle();
            v1.putParcelable("NOTIFY_INFO", p0);
            v0.setArguments(v1);
            return v0;
        }

    }

    // === Inner / Anonymous Class: InviteUpMicroWaitingDialog$b ===
    // Source file: SourceFile
    public final class InviteUpMicroWaitingDialog$b extends j9.c {
        final com.kiyo.mobile.room.avroom.dialog.apply.InviteUpMicroWaitingDialog a;

        InviteUpMicroWaitingDialog$b(com.kiyo.mobile.room.avroom.dialog.apply.InviteUpMicroWaitingDialog p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            this.a.dismiss();
        }

    }

    // === Inner / Anonymous Class: InviteUpMicroWaitingDialog$c ===
    // Source file: SourceFile
    public final class InviteUpMicroWaitingDialog$c extends j9.c {
        final com.kiyo.mobile.room.avroom.dialog.apply.InviteUpMicroWaitingDialog a;

        InviteUpMicroWaitingDialog$c(com.kiyo.mobile.room.avroom.dialog.apply.InviteUpMicroWaitingDialog p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            NotifyInfo p0 = InviteUpMicroWaitingDialog.b4(this.a);
            if (p0 != 0) {
                a v0 = InviteUpMicroWaitingDialog.d4(this.a);
                if (v0 != 0) {
                    v0.f3(p0);
                }
            }
            this.a.dismiss();
        }

    }

    // === Inner / Anonymous Class: InviteUpMicroWaitingDialog$d ===
    // Source file: SourceFile
    public final class InviteUpMicroWaitingDialog$d extends android.os.Handler {
        final com.kiyo.mobile.room.avroom.dialog.apply.InviteUpMicroWaitingDialog a;

        InviteUpMicroWaitingDialog$d(com.kiyo.mobile.room.avroom.dialog.apply.InviteUpMicroWaitingDialog p0, android.os.Looper p1) {
            this.a = p0;
            super(p1);
        }

        public void handleMessage(android.os.Message p0) {
            t.f(p0, "msg");
            int p0 = InviteUpMicroWaitingDialog.a4(this.a);
            if (p0 > 0) {
                int v0 = InviteUpMicroWaitingDialog.a4(this.a);
                InviteUpMicroWaitingDialog.e4(this.a, (v0 + -1));
                DrawableTextView p0 = InviteUpMicroWaitingDialog.c4(this.a);
                if (p0 == 0) {
                } else {
                    String v6 = this.a.getString(R.string.invite_up_micro_reject);
                    t.e(v6, "getString(...)");
                    int v8 = InviteUpMicroWaitingDialog.a4(this.a);
                    Integer v8 = Integer.valueOf(v8);
                    new Object[][1][0] = v8;
                    Object[] v7 = Arrays.copyOf(new Object[][1], 1);
                    String v5 = String.format(Locale.US, v6, v7);
                    t.e(v5, "format(locale, format, *args)");
                    Spanned v5 = Html.fromHtml(v5);
                    p0.setText(v5);
                }
                int p0 = InviteUpMicroWaitingDialog.a4(this.a);
                if (p0 > 0) {
                    this.sendEmptyMessageDelayed(0, 1000, 1);
                } else {
                    InviteUpMicroWaitingDialog.e4(this.a, 0);
                    DrawableTextView p0 = InviteUpMicroWaitingDialog.c4(this.a);
                    if (p0 == 0) {
                    } else {
                        String v3 = this.a.getString(R.string.invite_up_micro_reject);
                        t.e(v3, "getString(...)");
                        int v6 = InviteUpMicroWaitingDialog.a4(this.a);
                        Integer v6 = Integer.valueOf(v6);
                        new Object[][1][0] = v6;
                        Object[] v1 = Arrays.copyOf(new Object[][1], 1);
                        String v1 = String.format(Locale.US, v3, v1);
                        t.e(v1, 1000);
                        Spanned v0 = Html.fromHtml(v1);
                        p0.setText(v0);
                    }
                    this.removeCallbacksAndMessages(0);
                    this.a.dismiss();
                }
            }
        }

    }
}
