package com.kiyo.mobile.room.avroom.dialog.micromode;

import com.kiyo.mobile.R;

import android.view.View;
import android.view.Window;
import androidx.appcompat.app.w;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.dialog.micromode.MicroModelSwitchDialog;
import com.tongdaxing.erban.databinding.DialogLayoutMicroModelSwitchBinding;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import vh.l;

public final class MicroModelSwitchDialog extends BaseCustomDialogFragment {
    private final v b = new v();
    private final b c = new b(DialogLayoutMicroModelSwitchBinding.class, this, (l) null, 4, (k) null);
    private final f d;
    private final f e;
    private RoomInfo f;
    private boolean g;
    static final /* synthetic */ j[] i = {u.f(new MutablePropertyReference1Impl(MicroModelSwitchDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/dialog/micromode/MicroModelSwitchDialogDelegate;", 0)), u.i(new PropertyReference1Impl(MicroModelSwitchDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogLayoutMicroModelSwitchBinding;", 0))};
    public static final a h = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
        }
    }

    public MicroModelSwitchDialog() {
        vh.a aVar = new vh.a() { // from class: y7.d
            public final Object invoke() {
                return Integer.valueOf(MicroModelSwitchDialog.V5(this.a));
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.d = g.a(lazyThreadSafetyMode, aVar);
        this.e = g.a(lazyThreadSafetyMode, new vh.a() { // from class: y7.e
            public final Object invoke() {
                return Integer.valueOf(MicroModelSwitchDialog.W5(this.a));
            }
        });
    }

    private final void U5(boolean z) {
        this.g = z;
        Z5().ivEightChoice.setVisibility(z ? 0 : 8);
        Z5().tvEightTitle.setTextColor(z ? Y5() : X5());
        Z5().ivTwelveChoice.setVisibility(z ? 8 : 0);
        Z5().tvTwelveTitle.setTextColor(z ? X5() : Y5());
    }

    public static final int V5(MicroModelSwitchDialog microModelSwitchDialog) {
        return androidx.core.content.a.getColor(((BaseCustomDialogFragment) microModelSwitchDialog).a, R.color.color_666666);
    }

    public static final int W5(MicroModelSwitchDialog microModelSwitchDialog) {
        return androidx.core.content.a.getColor(((BaseCustomDialogFragment) microModelSwitchDialog).a, R.color.color_FFFFBC0F);
    }

    private final int X5() {
        return ((Number) this.d.getValue()).intValue();
    }

    private final int Y5() {
        return ((Number) this.e.getValue()).intValue();
    }

    private final DialogLayoutMicroModelSwitchBinding Z5() {
        return (DialogLayoutMicroModelSwitchBinding) this.c.g(this, i[1]);
    }

    public static final void b6(MicroModelSwitchDialog microModelSwitchDialog, View view) {
        microModelSwitchDialog.U5(true);
    }

    public static final void c6(MicroModelSwitchDialog microModelSwitchDialog, View view) {
        microModelSwitchDialog.U5(false);
    }

    public static final void d6(MicroModelSwitchDialog microModelSwitchDialog, View view) {
        microModelSwitchDialog.a6();
        microModelSwitchDialog.dismiss();
    }

    protected int J5() {
        return R.layout.dialog_layout_micro_model_switch;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        Z5().ivMicroModeEightBg.setOnClickListener(new View.OnClickListener() { // from class: y7.a
            public final void onClick(View view) {
                MicroModelSwitchDialog.b6(this.a, view);
            }
        });
        Z5().ivMicroModeTwelveBg.setOnClickListener(new View.OnClickListener() { // from class: y7.b
            public final void onClick(View view) {
                MicroModelSwitchDialog.c6(this.a, view);
            }
        });
        Z5().tvConfirm.setOnClickListener(new View.OnClickListener() { // from class: y7.c
            public final void onClick(View view) {
                MicroModelSwitchDialog.d6(this.a, view);
            }
        });
    }

    protected boolean M5() {
        return true;
    }

    protected void O5(Window window) {
        if (window != null) {
            window.setLayout(-2, -2);
        }
    }

    public final y7.f a6() {
        w.a(this.b.a(this, i[0]));
        return null;
    }

    protected void initiate() {
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        this.f = currentRoomInfo;
        if (currentRoomInfo == null) {
            dismiss();
            return;
        }
        boolean z = false;
        if (currentRoomInfo != null && currentRoomInfo.getSeats() == 9) {
            z = true;
        }
        U5(z);
    }
}