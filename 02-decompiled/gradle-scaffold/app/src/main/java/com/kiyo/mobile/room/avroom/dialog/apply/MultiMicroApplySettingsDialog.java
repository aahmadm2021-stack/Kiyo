package com.kiyo.mobile.room.avroom.dialog.apply;

import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.a;
import androidx.databinding.ViewDataBinding;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.erban.databinding.LayoutDialogMultiMicroSettingsBinding;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.reflect.l;
import kotlin.v;

// Source file: SourceFile
public final class MultiMicroApplySettingsDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog$a h;
    static final kotlin.reflect.j[] i;
    private final com.tongdaxing.erban.libcommon.ext.n b;
    private final com.hi.dhl.binding.databind.b c;
    private boolean d;
    private boolean e;
    private int f;
    private int g;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(MultiMicroApplySettingsDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/dialog/apply/MultiMicroApplySettingsDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][2][0] = v1;
        PropertyReference1Impl v1 = new PropertyReference1Impl(MultiMicroApplySettingsDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/LayoutDialogMultiMicroSettingsBinding;", 0);
        l v1 = w.h(v1);
        new j[][2][1] = v1;
        MultiMicroApplySettingsDialog.i = new j[][2];
        MultiMicroApplySettingsDialog$a v0 = new MultiMicroApplySettingsDialog$a(0);
        MultiMicroApplySettingsDialog.h = v0;
    }

    public MultiMicroApplySettingsDialog() {
        super();
        n v0 = new n();
        this.b = v0;
        new b().<init>(LayoutDialogMultiMicroSettingsBinding.class, this, 0, 4, 0);
        this.c = new b();
        this.f = 4;
        this.g = 4;
    }

    public static void a4(com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog p0, android.view.View p1) {
        MultiMicroApplySettingsDialog.p4(p0, p1);
    }

    public static void b4(com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog p0, android.view.View p1) {
        MultiMicroApplySettingsDialog.q4(p0, p1);
    }

    public static void c4(com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog p0, android.view.View p1) {
        MultiMicroApplySettingsDialog.t4(p0, p1);
    }

    public static void d4(com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog p0, android.view.View p1) {
        MultiMicroApplySettingsDialog.o4(p0, p1);
    }

    public static void e4(com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog p0, android.view.View p1) {
        MultiMicroApplySettingsDialog.r4(p0, p1);
    }

    public static void f4(com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog p0, android.view.View p1) {
        MultiMicroApplySettingsDialog.s4(p0, p1);
    }

    private final void h4(int p0) {
        if (this.f == p0) {
            return;
        }
        this.f = p0;
        if (p0 != 4) {
            if (p0 != 6) {
                if (p0 != 9) {
                } else {
                    this.n4();
                    this.n4();
                    this.n4();
                }
            }
        }
    }

    private final void i4(boolean p0) {
        this.d = p0;
        LayoutDialogMultiMicroSettingsBinding p0 = this.j4();
        if (this.d != 0) {
        } else {
        }
        p0.ivFreeMicroSwitch.setImageResource(R.mipmap.ic_multi_free_micro_close);
    }

    private final com.tongdaxing.erban.databinding.LayoutDialogMultiMicroSettingsBinding j4() {
        ViewDataBinding v0 = this.c.f(this, MultiMicroApplySettingsDialog.i[1]);
        return ((LayoutDialogMultiMicroSettingsBinding) v0);
    }

    private final com.kiyo.mobile.room.avroom.dialog.apply.i k4() {
        Object v0 = this.b.a(this, MultiMicroApplySettingsDialog.i[0]);
        return ((i) v0);
    }

    private final void l4(androidx.appcompat.widget.AppCompatImageView p0, androidx.appcompat.widget.AppCompatTextView p1, int p2) {
        if (p0 == 0) {
        } else {
            p0.setClickable(0);
        }
        if (p0 != 0) {
            p0.setImageResource(p2);
        }
        if (p1 != 0) {
            int p0 = a.getColor(this.a, R.color.color_ffd6d6d6);
            p1.setTextColor(p0);
        }
    }

    private final void m4() {
        if (this.g == this.f) {
            if (this.e != this.d) {
                i v0 = this.k4();
                if (v0 != 0) {
                    if (this.g != this.f) {
                    } else {
                    }
                    v0.a3(this.f, this.d, 0);
                }
            }
            this.dismiss();
        }
    }

    private final void n4() {
        if (this.g == 4) {
            LayoutDialogMultiMicroSettingsBinding v0 = this.j4();
            if (this.f == 6) {
            } else {
            }
            v0.ivSeatSix.setImageResource(R.mipmap.ic_multi_micro_seat_six_normal);
            LayoutDialogMultiMicroSettingsBinding v0 = this.j4();
            if (this.f == 6) {
            } else {
            }
            int v1 = a.getColor(this.a, R.color.color_ffb1b1b1);
            v0.tvSeatSixName.setTextColor(v1);
            LayoutDialogMultiMicroSettingsBinding v0 = this.j4();
            if (this.f == 9) {
            } else {
            }
            v0.ivSeatNine.setImageResource(R.mipmap.ic_multi_micro_seat_nine_normal);
            LayoutDialogMultiMicroSettingsBinding v0 = this.j4();
            if (this.f == 9) {
            } else {
            }
            int v1 = a.getColor(this.a, R.color.color_ffb1b1b1);
            v0.tvSeatNineName.setTextColor(v1);
        } else {
            if (v0.tvSeatNineName == R.color.color_ffb1b1b1) {
                LayoutDialogMultiMicroSettingsBinding v0 = this.j4();
                if (this.f == 9) {
                } else {
                }
                v0.ivSeatNine.setImageResource(R.mipmap.ic_multi_micro_seat_nine_normal);
                LayoutDialogMultiMicroSettingsBinding v0 = this.j4();
                if (this.f == 9) {
                } else {
                }
                int v1 = a.getColor(this.a, R.color.color_ffb1b1b1);
                v0.tvSeatNineName.setTextColor(v1);
            }
        }
    }

    private static final void o4(com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
    }

    private static final void p4(com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.i4((p0.d ^ 1));
    }

    private static final void q4(com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.h4(4);
    }

    private static final void r4(com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.h4(6);
    }

    private static final void s4(com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.h4(9);
    }

    private static final void t4(com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.m4();
    }

    private final void u4(com.kiyo.mobile.room.avroom.dialog.apply.i p0) {
        this.b.b(this, MultiMicroApplySettingsDialog.i[0], p0);
    }

    protected void R3(android.view.View p0) {
        return;
    }

    protected int U3() {
        return R.layout.layout_dialog_multi_micro_settings;
    }

    protected int V3() {
        return 80;
    }

    protected void W3() {
        LayoutDialogMultiMicroSettingsBinding v0 = this.j4();
        c v1 = new c(this);
        v0.ivSeatsSettingsClose.setOnClickListener(v1);
        LayoutDialogMultiMicroSettingsBinding v0 = this.j4();
        d v1 = new d(this);
        v0.ivFreeMicroSwitch.setOnClickListener(v1);
        LayoutDialogMultiMicroSettingsBinding v0 = this.j4();
        e v1 = new e(this);
        v0.ivSeatFour.setOnClickListener(v1);
        LayoutDialogMultiMicroSettingsBinding v0 = this.j4();
        f v1 = new f(this);
        v0.ivSeatSix.setOnClickListener(v1);
        LayoutDialogMultiMicroSettingsBinding v0 = this.j4();
        g v1 = new g(this);
        v0.ivSeatNine.setOnClickListener(v1);
        LayoutDialogMultiMicroSettingsBinding v0 = this.j4();
        h v1 = new h(this);
        v0.dtSave.setOnClickListener(v1);
    }

    protected boolean X3() {
        return 1;
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            p0.setLayout(-1, -2);
        }
    }

    public final void g4(com.kiyo.mobile.room.avroom.dialog.apply.i p0) {
        this.u4(p0);
    }

    protected void initiate() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 != 0) {
            boolean v1 = v0.isFreeMicroState();
            this.e = v1;
            this.i4(v1);
            int v1 = v0.getSeats();
            this.f = v1;
            int v1 = v0.getSeats();
            this.g = v1;
            int v0 = v0.getSeats();
            if (v0 != 4) {
                if (v0 != 6) {
                    if (v0 != 9) {
                    } else {
                        LayoutDialogMultiMicroSettingsBinding v0 = this.j4();
                        LayoutDialogMultiMicroSettingsBinding v1 = this.j4();
                        this.l4(v0.ivSeatFour, v1.tvSeatFourName, R.mipmap.ic_multi_micro_seat_four_invalid);
                        LayoutDialogMultiMicroSettingsBinding v0 = this.j4();
                        LayoutDialogMultiMicroSettingsBinding v1 = this.j4();
                        this.l4(v0.ivSeatSix, v1.tvSeatSixName, R.mipmap.ic_multi_micro_seat_six_invalid);
                        LayoutDialogMultiMicroSettingsBinding v0 = this.j4();
                        LayoutDialogMultiMicroSettingsBinding v1 = this.j4();
                        this.l4(v0.ivSeatNine, v1.tvSeatNineName, R.mipmap.ic_multi_micro_seat_nine_invalid);
                        LayoutDialogMultiMicroSettingsBinding v0 = this.j4();
                        LayoutDialogMultiMicroSettingsBinding v1 = this.j4();
                        this.l4(v0.ivSeatFour, v1.tvSeatFourName, R.mipmap.ic_multi_micro_seat_nine_invalid);
                        LayoutDialogMultiMicroSettingsBinding v0 = this.j4();
                        LayoutDialogMultiMicroSettingsBinding v1 = this.j4();
                        this.l4(v0.ivSeatSix, v1.tvSeatSixName, R.mipmap.ic_multi_micro_seat_six_invalid);
                        LayoutDialogMultiMicroSettingsBinding v0 = this.j4();
                        LayoutDialogMultiMicroSettingsBinding v1 = this.j4();
                        this.l4(v0.ivSeatFour, v1.tvSeatFourName, R.mipmap.ic_multi_micro_seat_nine_invalid);
                    }
                    if (0 == 0) {
                        this.dismiss();
                    }
                }
            }
        }
    }

    // === Inner / Anonymous Class: MultiMicroApplySettingsDialog$a ===
    // Source file: SourceFile
    public final class MultiMicroApplySettingsDialog$a {
        private MultiMicroApplySettingsDialog$a() {
            super();
        }

        public MultiMicroApplySettingsDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog a() {
            MultiMicroApplySettingsDialog v0 = new MultiMicroApplySettingsDialog();
            return v0;
        }

    }
}
