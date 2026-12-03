package com.kiyo.mobile.room.dialog.pk;

import android.os.Bundle;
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
import com.kiyo.mobile.room.avroom.widget.pk.a;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import h9.h;
import j9.c;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.z;
import kotlin.reflect.h;
import kotlin.reflect.j;

// Source file: SourceFile
public final class PkInvitedInfoDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.room.dialog.pk.PkInvitedInfoDialog$a j;
    static final kotlin.reflect.j[] k;
    private com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView b;
    private androidx.appcompat.widget.AppCompatTextView c;
    private com.juxiao.androidx.widget.DrawableTextView d;
    private com.juxiao.androidx.widget.DrawableTextView e;
    private com.tongdaxing.xchat_core.bean.home.HomeRoom f;
    private int g;
    private final com.tongdaxing.erban.libcommon.ext.n h;
    private android.os.Handler i;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(PkInvitedInfoDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/pk/OnPreparedPkStartDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        PkInvitedInfoDialog.k = new j[][1];
        PkInvitedInfoDialog$a v0 = new PkInvitedInfoDialog$a(0);
        PkInvitedInfoDialog.j = v0;
    }

    public PkInvitedInfoDialog() {
        super();
        this.g = 20;
        n v0 = new n();
        this.h = v0;
        Looper v0 = Looper.getMainLooper();
        PkInvitedInfoDialog$d v1 = new PkInvitedInfoDialog$d(this, v0);
        this.i = v1;
    }

    public static final int a4(com.kiyo.mobile.room.dialog.pk.PkInvitedInfoDialog p0) {
        return p0.g;
    }

    public static final com.tongdaxing.xchat_core.bean.home.HomeRoom b4(com.kiyo.mobile.room.dialog.pk.PkInvitedInfoDialog p0) {
        return p0.f;
    }

    public static final com.juxiao.androidx.widget.DrawableTextView c4(com.kiyo.mobile.room.dialog.pk.PkInvitedInfoDialog p0) {
        return p0.d;
    }

    public static final com.kiyo.mobile.room.avroom.widget.pk.a d4(com.kiyo.mobile.room.dialog.pk.PkInvitedInfoDialog p0) {
        a p0 = p0.g4();
        return p0;
    }

    public static final void e4(com.kiyo.mobile.room.dialog.pk.PkInvitedInfoDialog p0, int p1) {
        p0.g = p1;
    }

    private final com.kiyo.mobile.room.avroom.widget.pk.a g4() {
        Object v0 = this.h.a(this, PkInvitedInfoDialog.k[0]);
        return ((a) v0);
    }

    private final void h4(com.kiyo.mobile.room.avroom.widget.pk.a p0) {
        this.h.b(this, PkInvitedInfoDialog.k[0], p0);
    }

    protected void P3(android.os.Bundle p0) {
        if (p0 != 0) {
            Serializable p0 = p0.getSerializable("INVITE_USER");
        } else {
        }
        if ((0 instanceof HomeRoom) != 0) {
        }
        this.f = ((HomeRoom) 0);
    }

    protected void R3(android.view.View p0) {
        if (p0 != 0) {
            View v1 = p0.findViewById(R.id.iv_avatar);
        } else {
        }
        this.b = 0;
        if (p0 != 0) {
            View v1 = p0.findViewById(R.id.tv_nick);
        } else {
        }
        this.c = 0;
        if (p0 != 0) {
            View v1 = p0.findViewById(R.id.tv_reject);
        } else {
        }
        this.d = 0;
        if (p0 != 0) {
            View p0 = p0.findViewById(R.id.tv_connect);
        }
        this.e = ((DrawableTextView) p0);
    }

    protected int U3() {
        return R.layout.dialog_layout_pk_invited_info;
    }

    protected int V3() {
        return 17;
    }

    protected void W3() {
        if (this.d != 0) {
            PkInvitedInfoDialog$b v1 = new PkInvitedInfoDialog$b(this);
            this.d.setOnClickListener(v1);
        }
        if (this.e != 0) {
            PkInvitedInfoDialog$c v1 = new PkInvitedInfoDialog$c(this);
            this.e.setOnClickListener(v1);
        }
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            p0.setLayout(-1, -2);
        }
    }

    public final void f4(com.kiyo.mobile.room.avroom.widget.pk.a p0) {
        this.h4(p0);
    }

    protected void initiate() {
        this.g = 20;
        if (this.i != 0) {
            this.i.removeCallbacksAndMessages(0);
        }
        if (this.f != 0) {
            if (this.c == 0) {
            } else {
                String v2 = this.f.getNick();
                this.c.setText(v2);
            }
            String v4 = this.f.getAvatar();
            int v7 = this.f.getGender();
            h.h(this.b, v4, 0, 0, v7, 6, 0);
        }
        if (this.i != 0) {
            this.i.sendEmptyMessageDelayed(0, 1000, this.b);
        }
        if (this.d == 0) {
        } else {
            String v3 = this.getString(R.string.invite_up_micro_reject);
            t.e(v3, "getString(...)");
            Integer v6 = Integer.valueOf(this.g);
            new Object[][1][0] = v6;
            Object[] v1 = Arrays.copyOf(new Object[][1], 1);
            String v1 = String.format(Locale.US, v3, v1);
            t.e(v1, "format(locale, format, *args)");
            Spanned v1 = Html.fromHtml(v1);
            this.d.setText(v1);
        }
    }

    public void onDestroyView() {
        if (this.i != 0) {
            this.i.removeCallbacksAndMessages(0);
        }
        this.i = 0;
        this.onDestroyView();
    }

    // === Inner / Anonymous Class: PkInvitedInfoDialog$a ===
    // Source file: SourceFile
    public final class PkInvitedInfoDialog$a {
        private PkInvitedInfoDialog$a() {
            super();
        }

        public PkInvitedInfoDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.dialog.pk.PkInvitedInfoDialog a(com.tongdaxing.xchat_core.bean.home.HomeRoom p0) {
            t.f(p0, "homeRoom");
            PkInvitedInfoDialog v0 = new PkInvitedInfoDialog();
            Bundle v1 = new Bundle();
            v1.putSerializable("INVITE_USER", p0);
            v0.setArguments(v1);
            return v0;
        }

    }

    // === Inner / Anonymous Class: PkInvitedInfoDialog$b ===
    // Source file: SourceFile
    public final class PkInvitedInfoDialog$b extends j9.c {
        final com.kiyo.mobile.room.dialog.pk.PkInvitedInfoDialog a;

        PkInvitedInfoDialog$b(com.kiyo.mobile.room.dialog.pk.PkInvitedInfoDialog p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            HomeRoom p0 = PkInvitedInfoDialog.b4(this.a);
            if (p0 != 0) {
                a v0 = PkInvitedInfoDialog.d4(this.a);
                if (v0 != 0) {
                    v0.f2(p0);
                }
            }
            this.a.dismiss();
        }

    }

    // === Inner / Anonymous Class: PkInvitedInfoDialog$c ===
    // Source file: SourceFile
    public final class PkInvitedInfoDialog$c extends j9.c {
        final com.kiyo.mobile.room.dialog.pk.PkInvitedInfoDialog a;

        PkInvitedInfoDialog$c(com.kiyo.mobile.room.dialog.pk.PkInvitedInfoDialog p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            HomeRoom p0 = PkInvitedInfoDialog.b4(this.a);
            if (p0 != 0) {
                a v0 = PkInvitedInfoDialog.d4(this.a);
                if (v0 != 0) {
                    v0.n1(p0);
                }
            }
            this.a.dismiss();
        }

    }

    // === Inner / Anonymous Class: PkInvitedInfoDialog$d ===
    // Source file: SourceFile
    public final class PkInvitedInfoDialog$d extends android.os.Handler {
        final com.kiyo.mobile.room.dialog.pk.PkInvitedInfoDialog a;

        PkInvitedInfoDialog$d(com.kiyo.mobile.room.dialog.pk.PkInvitedInfoDialog p0, android.os.Looper p1) {
            this.a = p0;
            super(p1);
        }

        public void handleMessage(android.os.Message p0) {
            t.f(p0, "msg");
            int p0 = PkInvitedInfoDialog.a4(this.a);
            if (p0 > 0) {
                int v0 = PkInvitedInfoDialog.a4(this.a);
                PkInvitedInfoDialog.e4(this.a, (v0 + -1));
                DrawableTextView p0 = PkInvitedInfoDialog.c4(this.a);
                if (p0 == 0) {
                } else {
                    String v6 = this.a.getString(R.string.invite_up_micro_reject);
                    t.e(v6, "getString(...)");
                    int v8 = PkInvitedInfoDialog.a4(this.a);
                    Integer v8 = Integer.valueOf(v8);
                    new Object[][1][0] = v8;
                    Object[] v7 = Arrays.copyOf(new Object[][1], 1);
                    String v5 = String.format(Locale.US, v6, v7);
                    t.e(v5, "format(locale, format, *args)");
                    Spanned v5 = Html.fromHtml(v5);
                    p0.setText(v5);
                }
                int p0 = PkInvitedInfoDialog.a4(this.a);
                if (p0 > 0) {
                    this.sendEmptyMessageDelayed(0, 1000, 1);
                } else {
                    PkInvitedInfoDialog.e4(this.a, 0);
                    DrawableTextView p0 = PkInvitedInfoDialog.c4(this.a);
                    if (p0 == 0) {
                    } else {
                        String v3 = this.a.getString(R.string.invite_up_micro_reject);
                        t.e(v3, "getString(...)");
                        int v6 = PkInvitedInfoDialog.a4(this.a);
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
