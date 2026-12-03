package com.kiyo.mobile.room.dialog.pk;

import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import h9.h;
import j9.c;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.z;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.v;

// Source file: SourceFile
public final class PkPrepareConnectDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.room.dialog.pk.PkPrepareConnectDialog$a i;
    static final kotlin.reflect.j[] j;
    private androidx.appcompat.widget.AppCompatTextView b;
    private com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView c;
    private com.juxiao.androidx.widget.DrawableTextView d;
    private final com.tongdaxing.erban.libcommon.ext.n e;
    private int f;
    private boolean g;
    private android.os.Handler h;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(PkPrepareConnectDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/pk/PkConnectWaitViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        PkPrepareConnectDialog.j = new j[][1];
        PkPrepareConnectDialog$a v0 = new PkPrepareConnectDialog$a(0);
        PkPrepareConnectDialog.i = v0;
    }

    public PkPrepareConnectDialog() {
        super();
        n v0 = new n();
        this.e = v0;
        this.f = -1;
        Looper v0 = Looper.getMainLooper();
        PkPrepareConnectDialog$c v1 = new PkPrepareConnectDialog$c(this, v0);
        this.h = v1;
    }

    public static final int a4(com.kiyo.mobile.room.dialog.pk.PkPrepareConnectDialog p0) {
        return p0.f;
    }

    public static final androidx.appcompat.widget.AppCompatTextView b4(com.kiyo.mobile.room.dialog.pk.PkPrepareConnectDialog p0) {
        return p0.b;
    }

    public static final com.kiyo.mobile.room.dialog.pk.a c4(com.kiyo.mobile.room.dialog.pk.PkPrepareConnectDialog p0) {
        a p0 = p0.g4();
        return p0;
    }

    public static final void d4(com.kiyo.mobile.room.dialog.pk.PkPrepareConnectDialog p0, int p1) {
        p0.f = p1;
    }

    public static final void e4(com.kiyo.mobile.room.dialog.pk.PkPrepareConnectDialog p0, boolean p1) {
        p0.g = p1;
    }

    private final com.kiyo.mobile.room.dialog.pk.a g4() {
        Object v0 = this.e.a(this, PkPrepareConnectDialog.j[0]);
        return ((a) v0);
    }

    private final void h4(com.kiyo.mobile.room.dialog.pk.a p0) {
        this.e.b(this, PkPrepareConnectDialog.j[0], p0);
    }

    protected void R3(android.view.View p0) {
        if (p0 != 0) {
            View v1 = p0.findViewById(R.id.tv_countdown);
        } else {
        }
        this.b = 0;
        if (p0 != 0) {
            View v1 = p0.findViewById(R.id.dt_cancel);
        } else {
        }
        this.d = 0;
        if (p0 != 0) {
            View p0 = p0.findViewById(R.id.iv_avatar_inviter);
        }
        this.c = ((RecycledShapeableImageView) p0);
    }

    protected int U3() {
        return R.layout.layout_dialog_pk_prepare_connect;
    }

    protected int V3() {
        return 80;
    }

    protected void W3() {
        if (this.d != 0) {
            PkPrepareConnectDialog$b v1 = new PkPrepareConnectDialog$b(this);
            this.d.setOnClickListener(v1);
        }
    }

    protected boolean X3() {
        return 1;
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            WindowManager$LayoutParams v0 = p0.getAttributes();
            if (v0 == 0) {
            } else {
                v0.dimAmount = 0;
            }
            p0.setLayout(-1, -2);
        }
    }

    public final void f4(com.kiyo.mobile.room.dialog.pk.a p0) {
        this.h4(p0);
    }

    protected void initiate() {
        IBaseCore v0 = CoreManager.getCore(IUserCore.class);
        if (((IUserCore) v0) != 0) {
            UserInfo v0 = ((IUserCore) v0).getCacheLoginUserInfo();
            if (v0 != 0) {
                String v2 = v0.getAvatar();
                h.h(this.c, v2, 1, 0, 0, 12, 0);
                this.f = 60;
                this.g = 1;
                if (this.h != 0) {
                    this.h.sendEmptyMessageDelayed(0, 1000, 0);
                }
                if (this.b == 0) {
                } else {
                    String v4 = this.getString(R.string.pk_connect_countdown);
                    t.e(v4, "getString(...)");
                    Integer v6 = Integer.valueOf(this.f);
                    new Object[][1][0] = v6;
                    Object[] v0 = Arrays.copyOf(new Object[][1], 1);
                    String v0 = String.format(Locale.US, v4, v0);
                    t.e(v0, "format(locale, format, *args)");
                    Spanned v0 = Html.fromHtml(v0);
                    this.b.setText(v0);
                }
            } else {
            }
            if (0 == 0) {
                this.dismiss();
            }
        }
    }

    public void onDestroyView() {
        if (this.h != 0) {
            this.h.removeCallbacksAndMessages(0);
        }
        this.h = 0;
        this.onDestroyView();
    }

    public void onDismiss(android.content.DialogInterface p0) {
        t.f(p0, "dialog");
        a p0 = this.g4();
        if (p0 != 0) {
            if (this.g != 0) {
                if (this.f > 0) {
                    p0.L(this.f);
                    this.h4(0);
                }
            }
        }
    }

    // === Inner / Anonymous Class: PkPrepareConnectDialog$a ===
    // Source file: SourceFile
    public final class PkPrepareConnectDialog$a {
        private PkPrepareConnectDialog$a() {
            super();
        }

        public PkPrepareConnectDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.dialog.pk.PkPrepareConnectDialog a() {
            PkPrepareConnectDialog v0 = new PkPrepareConnectDialog();
            return v0;
        }

    }

    // === Inner / Anonymous Class: PkPrepareConnectDialog$b ===
    // Source file: SourceFile
    public final class PkPrepareConnectDialog$b extends j9.c {
        final com.kiyo.mobile.room.dialog.pk.PkPrepareConnectDialog a;

        PkPrepareConnectDialog$b(com.kiyo.mobile.room.dialog.pk.PkPrepareConnectDialog p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            a p0 = PkPrepareConnectDialog.c4(this.a);
            if (p0 != 0) {
                p0.W();
            }
        }

    }

    // === Inner / Anonymous Class: PkPrepareConnectDialog$c ===
    // Source file: SourceFile
    public final class PkPrepareConnectDialog$c extends android.os.Handler {
        final com.kiyo.mobile.room.dialog.pk.PkPrepareConnectDialog a;

        PkPrepareConnectDialog$c(com.kiyo.mobile.room.dialog.pk.PkPrepareConnectDialog p0, android.os.Looper p1) {
            this.a = p0;
            super(p1);
        }

        public void handleMessage(android.os.Message p0) {
            t.f(p0, "msg");
            int p0 = PkPrepareConnectDialog.a4(this.a);
            if (p0 > 0) {
                int v0 = PkPrepareConnectDialog.a4(this.a);
                PkPrepareConnectDialog.d4(this.a, (v0 + -1));
                AppCompatTextView p0 = PkPrepareConnectDialog.b4(this.a);
                if (p0 == 0) {
                } else {
                    String v3 = this.a.getString(R.string.pk_connect_countdown);
                    t.e(v3, "getString(...)");
                    int v6 = PkPrepareConnectDialog.a4(this.a);
                    Integer v6 = Integer.valueOf(v6);
                    new Object[][1][0] = v6;
                    Object[] v4 = Arrays.copyOf(new Object[][1], 1);
                    String v2 = String.format(Locale.US, v3, v4);
                    t.e(v2, "format(locale, format, *args)");
                    Spanned v2 = Html.fromHtml(v2);
                    p0.setText(v2);
                }
                int p0 = PkPrepareConnectDialog.a4(this.a);
                if (p0 > 0) {
                    this.sendEmptyMessageDelayed(0, 1000, v2);
                } else {
                    a p0 = PkPrepareConnectDialog.c4(this.a);
                    if (p0 != 0) {
                        p0.a1();
                    }
                    PkPrepareConnectDialog.d4(this.a, 1000);
                    PkPrepareConnectDialog.e4(this.a, 0);
                    this.a.dismiss();
                }
            }
        }

    }
}
