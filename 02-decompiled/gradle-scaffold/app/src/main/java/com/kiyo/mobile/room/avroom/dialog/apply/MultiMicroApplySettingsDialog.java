package com.kiyo.mobile.room.avroom.dialog.apply;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.kiyo.mobile.base.fragment.BaseMvpDialogFragment;
import com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.LayoutDialogMultiMicroSettingsBinding;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.presenter.RoomVideoMultiModelPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomVideoMultiModelView;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import lf.b;
import vf.g;
import vh.l;

@b(RoomVideoMultiModelPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience
 * Domain Role Signals: MultiMicroApplySettingsDialog, multiMicroApplySettingsDialog
 */
public final class MultiMicroApplySettingsDialog extends BaseMvpDialogFragment<IRoomVideoMultiModelView, RoomVideoMultiModelPresenter> implements IRoomVideoMultiModelView {
    private boolean m;
    private boolean n;
    static final /* synthetic */ j[] r = {u.i(new PropertyReference1Impl(MultiMicroApplySettingsDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/LayoutDialogMultiMicroSettingsBinding;", 0))};
    public static final a q = new a(null);
    private final com.hi.dhl.binding.databind.b l = new com.hi.dhl.binding.databind.b(LayoutDialogMultiMicroSettingsBinding.class, this, (l) null, 4, (k) null);
    private int o = 4;
    private int p = 4;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final MultiMicroApplySettingsDialog a() {
            return new MultiMicroApplySettingsDialog();
        }

        private a() {
        }
    }

    private final void N5(int i) {
        if (this.o == i) {
            return;
        }
        this.o = i;
        if (i == 4) {
            b6();
        } else if (i == 6) {
            b6();
        } else {
            if (i != 9) {
                return;
            }
            b6();
        }
    }

    private final void O5(final int i, final boolean z, boolean z2) {
        if (z2) {
            getDialogManager().z(getString(R.string.changed_multi_seats_count_tips, new Object[]{Integer.valueOf(i)}), false, new g.c() { // from class: r7.b0
                public final void a() {
                    MultiMicroApplySettingsDialog.P5(this.a, i, z);
                }
            });
        } else {
            getDialogManager().D();
            getMvpPresenter().changeMultiVideoRoomMode(i, z);
        }
    }

    public static final void P5(MultiMicroApplySettingsDialog multiMicroApplySettingsDialog, int i, boolean z) {
        multiMicroApplySettingsDialog.getDialogManager().D();
        multiMicroApplySettingsDialog.getMvpPresenter().changeMultiVideoRoomMode(i, z);
    }

    private final void Q5(boolean z) {
        this.m = z;
        R5().ivFreeMicroSwitch.setImageResource(this.m ? R.mipmap.ic_multi_free_micro_open : R.mipmap.ic_multi_free_micro_close);
    }

    private final LayoutDialogMultiMicroSettingsBinding R5() {
        return (LayoutDialogMultiMicroSettingsBinding) this.l.g(this, r[0]);
    }

    private final void S5(AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView, int i) {
        if (appCompatImageView != null) {
            appCompatImageView.setClickable(false);
        }
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(i);
        }
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(androidx.core.content.a.getColor(this.d, R.color.color_ffd6d6d6));
        }
    }

    public static final void T5(MultiMicroApplySettingsDialog multiMicroApplySettingsDialog, View view) {
        multiMicroApplySettingsDialog.dismiss();
    }

    public static final void U5(MultiMicroApplySettingsDialog multiMicroApplySettingsDialog, View view) {
        multiMicroApplySettingsDialog.dismiss();
    }

    public static final void V5(MultiMicroApplySettingsDialog multiMicroApplySettingsDialog, View view) {
        multiMicroApplySettingsDialog.Q5(!multiMicroApplySettingsDialog.m);
    }

    public static final void W5(MultiMicroApplySettingsDialog multiMicroApplySettingsDialog, View view) {
        multiMicroApplySettingsDialog.N5(4);
    }

    public static final void X5(MultiMicroApplySettingsDialog multiMicroApplySettingsDialog, View view) {
        multiMicroApplySettingsDialog.N5(6);
    }

    public static final void Y5(MultiMicroApplySettingsDialog multiMicroApplySettingsDialog, View view) {
        multiMicroApplySettingsDialog.N5(9);
    }

    public static final void Z5(MultiMicroApplySettingsDialog multiMicroApplySettingsDialog, View view) {
        multiMicroApplySettingsDialog.a6();
    }

    private final void a6() {
        int i = this.p;
        int i2 = this.o;
        if (i == i2 && this.n == this.m) {
            return;
        }
        O5(i2, this.m, i != i2);
    }

    private final void b6() {
        int i = this.p;
        if (i == 4) {
            R5().ivSeatSix.setImageResource(this.o == 6 ? R.mipmap.ic_multi_micro_seat_six_select : R.mipmap.ic_multi_micro_seat_six_normal);
            R5().tvSeatSixName.setTextColor(androidx.core.content.a.getColor(this.d, this.o == 6 ? R.color.color_FFFF6100 : R.color.color_ffb1b1b1));
            R5().ivSeatNine.setImageResource(this.o == 9 ? R.mipmap.ic_multi_micro_seat_nine_select : R.mipmap.ic_multi_micro_seat_nine_normal);
            R5().tvSeatNineName.setTextColor(androidx.core.content.a.getColor(this.d, this.o == 9 ? R.color.color_FFFF6100 : R.color.color_ffb1b1b1));
            return;
        }
        if (i == 6) {
            R5().ivSeatNine.setImageResource(this.o == 9 ? R.mipmap.ic_multi_micro_seat_nine_select : R.mipmap.ic_multi_micro_seat_nine_normal);
            R5().tvSeatNineName.setTextColor(androidx.core.content.a.getColor(this.d, this.o == 9 ? R.color.color_FFFF6100 : R.color.color_ffb1b1b1));
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpDialogFragment
    public int getRootLayoutId() {
        return R.layout.layout_dialog_multi_micro_settings;
    }

    public void initiate() {
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo == null) {
            dismiss();
            return;
        }
        boolean zIsFreeMicroState = currentRoomInfo.isFreeMicroState();
        this.n = zIsFreeMicroState;
        Q5(zIsFreeMicroState);
        this.o = currentRoomInfo.getSeats();
        this.p = currentRoomInfo.getSeats();
        int seats = currentRoomInfo.getSeats();
        if (seats == 4) {
            S5(R5().ivSeatFour, R5().tvSeatFourName, R.mipmap.ic_multi_micro_seat_four_invalid);
            return;
        }
        if (seats == 6) {
            S5(R5().ivSeatFour, R5().tvSeatFourName, R.mipmap.ic_multi_micro_seat_four_invalid);
            S5(R5().ivSeatSix, R5().tvSeatSixName, R.mipmap.ic_multi_micro_seat_six_invalid);
        } else {
            if (seats != 9) {
                return;
            }
            S5(R5().ivSeatFour, R5().tvSeatFourName, R.mipmap.ic_multi_micro_seat_four_invalid);
            S5(R5().ivSeatSix, R5().tvSeatSixName, R.mipmap.ic_multi_micro_seat_six_invalid);
            S5(R5().ivSeatNine, R5().tvSeatNineName, R.mipmap.ic_multi_micro_seat_nine_invalid);
        }
    }

    public void onChangeStateSuccess() {
        dismiss();
    }

    public void onSetListener() {
        R5().blankClose.setOnClickListener(new View.OnClickListener() { // from class: r7.u
            public final void onClick(View view) {
                MultiMicroApplySettingsDialog.T5(this.a, view);
            }
        });
        R5().ivSeatsSettingsClose.setOnClickListener(new View.OnClickListener() { // from class: r7.v
            public final void onClick(View view) {
                MultiMicroApplySettingsDialog.U5(this.a, view);
            }
        });
        R5().ivFreeMicroSwitch.setOnClickListener(new View.OnClickListener() { // from class: r7.w
            public final void onClick(View view) {
                MultiMicroApplySettingsDialog.V5(this.a, view);
            }
        });
        R5().ivSeatFour.setOnClickListener(new View.OnClickListener() { // from class: r7.x
            public final void onClick(View view) {
                MultiMicroApplySettingsDialog.W5(this.a, view);
            }
        });
        R5().ivSeatSix.setOnClickListener(new View.OnClickListener() { // from class: r7.y
            public final void onClick(View view) {
                MultiMicroApplySettingsDialog.X5(this.a, view);
            }
        });
        R5().ivSeatNine.setOnClickListener(new View.OnClickListener() { // from class: r7.z
            public final void onClick(View view) {
                MultiMicroApplySettingsDialog.Y5(this.a, view);
            }
        });
        R5().dtSave.setOnClickListener(new View.OnClickListener() { // from class: r7.a0
            public final void onClick(View view) {
                MultiMicroApplySettingsDialog.Z5(this.a, view);
            }
        });
    }
}