package com.kiyo.mobile.room.dialog.turntable;

import android.view.View;
import android.view.Window;
import android.view.animation.Animation;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import h9.h;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class TurntableWinDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.room.dialog.turntable.TurntableWinDialog$a j;
    private com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails b;
    private androidx.appcompat.widget.AppCompatTextView c;
    private androidx.appcompat.widget.AppCompatTextView d;
    private com.tongdaxing.erban.libcommon.widget.image.RecycledImageView e;
    private com.tongdaxing.erban.libcommon.widget.image.RecycledImageView f;
    private androidx.appcompat.widget.AppCompatImageView g;
    private final kotlin.f h;
    private com.kiyo.mobile.room.dialog.turntable.w i;

    static {
        TurntableWinDialog$a v0 = new TurntableWinDialog$a(0);
        TurntableWinDialog.j = v0;
    }

    public TurntableWinDialog(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0) {
        super();
        this.b = p0;
        TurntableWinDialog$_rotateAnim$2 p0 = new TurntableWinDialog$_rotateAnim$2(this);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p0);
        this.h = p0;
    }

    public static void a4(com.kiyo.mobile.room.dialog.turntable.TurntableWinDialog p0, android.view.View p1) {
        TurntableWinDialog.f4(p0, p1);
    }

    public static void b4(com.kiyo.mobile.room.dialog.turntable.TurntableWinDialog p0, android.view.View p1) {
        TurntableWinDialog.i4(p0, p1);
    }

    public static void c4(com.kiyo.mobile.room.dialog.turntable.TurntableWinDialog p0) {
        TurntableWinDialog.k4(p0);
    }

    private final android.view.animation.Animation e4() {
        Object v0 = this.h.getValue();
        return ((Animation) v0);
    }

    private static final void f4(com.kiyo.mobile.room.dialog.turntable.TurntableWinDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
    }

    public static final com.kiyo.mobile.room.dialog.turntable.TurntableWinDialog g4(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0) {
        TurntableWinDialog p0 = TurntableWinDialog.j.a(p0);
        return p0;
    }

    private static final void i4(com.kiyo.mobile.room.dialog.turntable.TurntableWinDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
        if (p0.i != 0) {
            p0.i.D0();
        }
    }

    private final void j4() {
        if (this.b != 0) {
            if (this.c == 0) {
                t.x("tvNick");
            }
            String v4 = this.b.getNick();
            0.setText(v4);
            if (this.e == 0) {
                t.x("icAvater");
            } else {
            }
            String v5 = this.b.getAvatar();
            h.h("icAvater", v5, 1, 0, 0, 12, 0);
            if (this.d == 0) {
                t.x("tvCoin");
            }
            int v4 = this.b.getPond();
            String v4 = String.valueOf(v4);
            0.setText(v4);
            if (this.g == 0) {
                t.x("btn");
            }
            long v4 = this.b.getInitiatorUid();
            IBaseCore v0 = CoreManager.getCore(IAuthCore.class);
            long v6 = ((IAuthCore) v0).getCurrentUid();
            if (Double.compare(v4, v6) == 0) {
            } else {
            }
            c.o(0, 0);
            if (this.c == 0) {
                t.x("tvNick");
            } else {
            }
            v v0 = new v(this);
            this.c.postDelayed(v0, 5000, "tvNick");
        }
    }

    private static final void k4(com.kiyo.mobile.room.dialog.turntable.TurntableWinDialog p0) {
        t.f(p0, "this$0");
        try {
            p0.dismiss();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void P3(android.os.Bundle p0) {
        return;
    }

    protected void R3(android.view.View p0) {
        t.f(p0, "view");
        t v0 = new t(this);
        p0.setOnClickListener(v0);
        View v0 = p0.findViewById(R.id.tv_nick);
        t.e(v0, "findViewById(...)");
        this.c = ((AppCompatTextView) v0);
        View v0 = p0.findViewById(R.id.tv_coins);
        t.e(v0, "findViewById(...)");
        this.d = ((AppCompatTextView) v0);
        View v0 = p0.findViewById(R.id.ic_avatar);
        t.e(v0, "findViewById(...)");
        this.e = ((RecycledImageView) v0);
        View v0 = p0.findViewById(R.id.bg_animate);
        t.e(v0, "findViewById(...)");
        this.f = ((RecycledImageView) v0);
        View p0 = p0.findViewById(R.id.btn);
        t.e(p0, "findViewById(...)");
        this.g = ((AppCompatImageView) p0);
        if (this.f == 0) {
            t.x("icAnimate");
        }
        Animation v0 = this.e4();
        0.setAnimation(v0);
    }

    protected int U3() {
        return R.layout.dialog_turntable_win;
    }

    protected void W3() {
        this.W3();
        if (this.g == 0) {
            t.x("btn");
        }
        u v1 = new u(this);
        0.setOnClickListener(v1);
    }

    protected boolean X3() {
        return 1;
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            int v0 = DisplayUtils.getScreenHeight(this.a);
            p0.setLayout(-1, v0);
        }
    }

    public final void d4(com.kiyo.mobile.room.dialog.turntable.w p0) {
        this.i = p0;
    }

    public final void h4(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0) {
        this.b = p0;
        this.j4();
    }

    protected void initiate() {
        this.j4();
    }

    public final void l4(androidx.fragment.app.FragmentManager p0) {
        t.f(p0, "fragmentManager");
        try {
            String v0 = TurntableWinDialog.class.getSimpleName();
            this.show(p0, v0);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    // === Inner / Anonymous Class: TurntableWinDialog$a ===
    // Source file: SourceFile
    public final class TurntableWinDialog$a {
        private TurntableWinDialog$a() {
            super();
        }

        public TurntableWinDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.dialog.turntable.TurntableWinDialog a(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0) {
            TurntableWinDialog v0 = new TurntableWinDialog(p0);
            return v0;
        }

    }
}
