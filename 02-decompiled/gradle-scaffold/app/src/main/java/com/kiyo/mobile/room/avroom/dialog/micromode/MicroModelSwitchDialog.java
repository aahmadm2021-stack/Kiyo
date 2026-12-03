package com.kiyo.mobile.room.avroom.dialog.micromode;

import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.erban.databinding.DialogLayoutMicroModelSwitchBinding;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.reflect.l;

// Source file: SourceFile
public final class MicroModelSwitchDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.room.avroom.dialog.micromode.MicroModelSwitchDialog$a h;
    static final kotlin.reflect.j[] i;
    private final com.tongdaxing.erban.libcommon.ext.n b;
    private final com.hi.dhl.binding.databind.b c;
    private final kotlin.f d;
    private final kotlin.f e;
    private com.tongdaxing.xchat_core.bean.room.RoomInfo f;
    private boolean g;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(MicroModelSwitchDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/dialog/micromode/MicroModelSwitchDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][2][0] = v1;
        PropertyReference1Impl v1 = new PropertyReference1Impl(MicroModelSwitchDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogLayoutMicroModelSwitchBinding;", 0);
        l v1 = w.h(v1);
        new j[][2][1] = v1;
        MicroModelSwitchDialog.i = new j[][2];
        MicroModelSwitchDialog$a v0 = new MicroModelSwitchDialog$a(0);
        MicroModelSwitchDialog.h = v0;
    }

    public MicroModelSwitchDialog() {
        super();
        n v0 = new n();
        this.b = v0;
        new b().<init>(DialogLayoutMicroModelSwitchBinding.class, this, 0, 4, 0);
        this.c = new b();
        MicroModelSwitchDialog$colorNormal$2 v0 = new MicroModelSwitchDialog$colorNormal$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.d = v0;
        MicroModelSwitchDialog$colorSelect$2 v0 = new MicroModelSwitchDialog$colorSelect$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.e = v0;
    }

    public static void a4(com.kiyo.mobile.room.avroom.dialog.micromode.MicroModelSwitchDialog p0, android.view.View p1) {
        MicroModelSwitchDialog.l4(p0, p1);
    }

    public static void b4(com.kiyo.mobile.room.avroom.dialog.micromode.MicroModelSwitchDialog p0, android.view.View p1) {
        MicroModelSwitchDialog.k4(p0, p1);
    }

    public static void c4(com.kiyo.mobile.room.avroom.dialog.micromode.MicroModelSwitchDialog p0, android.view.View p1) {
        MicroModelSwitchDialog.j4(p0, p1);
    }

    public static final android.content.Context d4(com.kiyo.mobile.room.avroom.dialog.micromode.MicroModelSwitchDialog p0) {
        return p0.a;
    }

    private final void e4(boolean p0) {
        this.g = p0;
        DialogLayoutMicroModelSwitchBinding v0 = this.h4();
        if (p0 != 0) {
        } else {
        }
        v0.ivEightChoice.setVisibility(8);
        DialogLayoutMicroModelSwitchBinding v0 = this.h4();
        if (p0 != 0) {
            int v3 = this.g4();
        } else {
            int v3 = this.f4();
        }
        v0.tvEightTitle.setTextColor(v3);
        DialogLayoutMicroModelSwitchBinding v0 = this.h4();
        if (p0 != 0) {
        }
        v0.ivTwelveChoice.setVisibility(8);
        DialogLayoutMicroModelSwitchBinding v0 = this.h4();
        if (p0 != 0) {
            int p0 = this.f4();
        } else {
            int p0 = this.g4();
        }
        v0.tvTwelveTitle.setTextColor(p0);
    }

    private final int f4() {
        Object v0 = this.d.getValue();
        int v0 = ((Number) v0).intValue();
        return v0;
    }

    private final int g4() {
        Object v0 = this.e.getValue();
        int v0 = ((Number) v0).intValue();
        return v0;
    }

    private final com.tongdaxing.erban.databinding.DialogLayoutMicroModelSwitchBinding h4() {
        ViewDataBinding v0 = this.c.f(this, MicroModelSwitchDialog.i[1]);
        return ((DialogLayoutMicroModelSwitchBinding) v0);
    }

    private static final void j4(com.kiyo.mobile.room.avroom.dialog.micromode.MicroModelSwitchDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.e4(1);
    }

    private static final void k4(com.kiyo.mobile.room.avroom.dialog.micromode.MicroModelSwitchDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.e4(0);
    }

    private static final void l4(com.kiyo.mobile.room.avroom.dialog.micromode.MicroModelSwitchDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        d p1 = p0.i4();
        if (p1 != 0) {
            p1.L(p0.g);
        }
        p0.dismiss();
    }

    protected int U3() {
        return R.layout.dialog_layout_micro_model_switch;
    }

    protected int V3() {
        return 17;
    }

    protected void W3() {
        DialogLayoutMicroModelSwitchBinding v0 = this.h4();
        a v1 = new a(this);
        v0.ivMicroModeEightBg.setOnClickListener(v1);
        DialogLayoutMicroModelSwitchBinding v0 = this.h4();
        b v1 = new b(this);
        v0.ivMicroModeTwelveBg.setOnClickListener(v1);
        DialogLayoutMicroModelSwitchBinding v0 = this.h4();
        c v1 = new c(this);
        v0.tvConfirm.setOnClickListener(v1);
    }

    protected boolean X3() {
        return 1;
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            p0.setLayout(-2, -2);
        }
    }

    public final com.kiyo.mobile.room.avroom.dialog.micromode.d i4() {
        Object v0 = this.b.a(this, MicroModelSwitchDialog.i[0]);
        return ((d) v0);
    }

    protected void initiate() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        this.f = v0;
        if (v0 == 0) {
            this.dismiss();
            return;
        }
        if (v0 != 0) {
            int v0 = v0.getSeats();
            if (v0 == 9) {
            }
        }
        this.e4(1);
    }

    public final void m4(com.kiyo.mobile.room.avroom.dialog.micromode.d p0) {
        this.b.b(this, MicroModelSwitchDialog.i[0], p0);
    }

    // === Inner / Anonymous Class: MicroModelSwitchDialog$a ===
    // Source file: SourceFile
    public final class MicroModelSwitchDialog$a {
        private MicroModelSwitchDialog$a() {
            super();
        }

        public MicroModelSwitchDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.dialog.micromode.MicroModelSwitchDialog a() {
            MicroModelSwitchDialog v0 = new MicroModelSwitchDialog();
            return v0;
        }

    }
}
