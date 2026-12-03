package com.kiyo.mobile.room.dialog.packet;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import x6.c;
import x6.d;
import x6.e;

// Source file: SourceFile
public final class LuckyBagReceiveDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.room.dialog.packet.LuckyBagReceiveDialog$a j;
    static final kotlin.reflect.j[] k;
    private final com.tongdaxing.erban.libcommon.ext.n b;
    private androidx.appcompat.widget.AppCompatTextView c;
    private androidx.appcompat.widget.AppCompatTextView d;
    private androidx.appcompat.widget.AppCompatTextView e;
    private androidx.appcompat.widget.AppCompatImageView f;
    private androidx.appcompat.widget.AppCompatImageView g;
    private com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo h;
    private android.animation.ObjectAnimator i;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(LuckyBagReceiveDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/packet/LuckyBagReceiveDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        LuckyBagReceiveDialog.k = new j[][1];
        LuckyBagReceiveDialog$a v0 = new LuckyBagReceiveDialog$a(0);
        LuckyBagReceiveDialog.j = v0;
    }

    public LuckyBagReceiveDialog() {
        super();
        n v0 = new n();
        this.b = v0;
    }

    public static void a4(com.kiyo.mobile.room.dialog.packet.LuckyBagReceiveDialog p0, android.view.View p1) {
        LuckyBagReceiveDialog.i4(p0, p1);
    }

    public static void b4(com.kiyo.mobile.room.dialog.packet.LuckyBagReceiveDialog p0, android.view.View p1) {
        LuckyBagReceiveDialog.h4(p0, p1);
    }

    private final void d4() {
        if (this.i != 0) {
            this.i.cancel();
        }
        this.i = 0;
    }

    private final x6.e e4() {
        Object v0 = this.b.a(this, LuckyBagReceiveDialog.k[0]);
        return ((e) v0);
    }

    public static final com.kiyo.mobile.room.dialog.packet.LuckyBagReceiveDialog f4(com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p0) {
        LuckyBagReceiveDialog p0 = LuckyBagReceiveDialog.j.a(p0);
        return p0;
    }

    private static final void h4(com.kiyo.mobile.room.dialog.packet.LuckyBagReceiveDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.k4();
        if (p0.e == 0) {
        } else {
            p0.e.setEnabled(0);
        }
        e p1 = p0.e4();
        if (p1 != 0) {
            t.c(p0.h);
            p1.T(p0.h);
        }
    }

    private static final void i4(com.kiyo.mobile.room.dialog.packet.LuckyBagReceiveDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
    }

    private final void j4(x6.e p0) {
        this.b.b(this, LuckyBagReceiveDialog.k[0], p0);
    }

    private final void k4() {
        if (this.g != 0) {
            // array init new float[][2] = { 0, 1144258560 };
            ObjectAnimator v0 = ObjectAnimator.ofFloat(this.g, "rotationY", new float[][2]);
            this.i = v0;
            if (v0 != 0) {
                v0.setRepeatCount(-1);
                v0.setDuration(2500, "rotationY");
                v0.start();
            }
        }
        return;
    }

    protected void P3(android.os.Bundle p0) {
        if (p0 != 0) {
            Parcelable p0 = p0.getParcelable("LUCKY_BAG_INFO");
            this.h = ((LuckyBagInfo) p0);
        }
    }

    protected void R3(android.view.View p0) {
        t.f(p0, "view");
        if (this.h == 0) {
            this.dismiss();
            return;
        }
        View v0 = p0.findViewById(R.id.tv_nick);
        this.c = ((AppCompatTextView) v0);
        View v0 = p0.findViewById(R.id.tv_gold);
        this.d = ((AppCompatTextView) v0);
        View v0 = p0.findViewById(R.id.iv_gold);
        this.g = ((AppCompatImageView) v0);
        View v0 = p0.findViewById(R.id.tv_open);
        this.e = ((AppCompatTextView) v0);
        View p0 = p0.findViewById(R.id.iv_close);
        this.f = ((AppCompatImageView) p0);
    }

    protected int U3() {
        return R.layout.dialog_lucky_bag_receive;
    }

    protected void W3() {
        if (this.e != 0) {
            c v1 = new c(this);
            this.e.setOnClickListener(v1);
        }
        if (this.f != 0) {
            d v1 = new d(this);
            this.f.setOnClickListener(v1);
        }
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            int v0 = DisplayUtils.getScreenHeight(this.a);
            p0.setLayout(-1, v0);
        }
    }

    public final void c4(x6.e p0) {
        this.j4(p0);
    }

    public void dismiss() {
        this.dismiss();
        e v0 = this.e4();
        if (v0 != 0) {
            v0.n2();
        }
    }

    public final void g4() {
        if (this.i != 0) {
            this.i.cancel();
        }
        if (this.e == 0) {
        } else {
            this.e.setEnabled(1);
        }
    }

    protected void initiate() {
        if (this.h != 0) {
            if (this.c == 0) {
            } else {
                String v2 = this.h.getNick();
                this.c.setText(v2);
            }
            if (this.d == 0) {
            } else {
                long v2 = this.h.getTotalGold();
                String v0 = String.valueOf(v2, v3);
                this.d.setText(v0);
            }
        }
    }

    public void onDestroyView() {
        this.d4();
        this.onDestroyView();
    }

    // === Inner / Anonymous Class: LuckyBagReceiveDialog$a ===
    // Source file: SourceFile
    public final class LuckyBagReceiveDialog$a {
        private LuckyBagReceiveDialog$a() {
            super();
        }

        public LuckyBagReceiveDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.dialog.packet.LuckyBagReceiveDialog a(com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p0) {
            t.f(p0, "luckyBagInfo");
            LuckyBagReceiveDialog v0 = new LuckyBagReceiveDialog();
            Bundle v1 = new Bundle();
            v1.putParcelable("LUCKY_BAG_INFO", p0);
            v0.setArguments(v1);
            return v0;
        }

    }
}
