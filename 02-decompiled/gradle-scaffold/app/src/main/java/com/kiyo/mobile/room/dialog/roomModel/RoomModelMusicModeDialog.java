package com.kiyo.mobile.room.dialog.roomModel;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.kiyo.mobile.base.fragment.BaseMvpDialogFragment;
import com.kiyo.mobile.room.dialog.roomModel.RoomModelMusicModeDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.DialogLayoutRoomModelMusicModeBinding;
import com.tongdaxing.erban.libcommon.ext.e;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.presenter.RoomModelPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomModelView;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import of.h;

@lf.b(RoomModelPresenter.class)
public final class RoomModelMusicModeDialog extends BaseMvpDialogFragment<IRoomModelView, RoomModelPresenter> implements IRoomModelView {
    private int l = 1;
    private final e m = new e(new b(this));
    private int n = -1;
    private int o = -1;
    static final /* synthetic */ j[] q = {u.i(new PropertyReference1Impl(RoomModelMusicModeDialog.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/DialogLayoutRoomModelMusicModeBinding;", 0))};
    public static final a p = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RoomModelMusicModeDialog a() {
            return new RoomModelMusicModeDialog();
        }

        private a() {
        }
    }

    public static final class b implements vh.a {
        final /* synthetic */ Fragment a;

        public b(Fragment fragment) {
            this.a = fragment;
        }

        public final g2.a invoke() throws NullPointerException {
            View viewRequireView = this.a.requireView();
            r.g(viewRequireView, "requireView(...)");
            Object objInvoke = DialogLayoutRoomModelMusicModeBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogLayoutRoomModelMusicModeBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogLayoutRoomModelMusicModeBinding");
        }
    }

    private final DialogLayoutRoomModelMusicModeBinding L5() {
        return (DialogLayoutRoomModelMusicModeBinding) this.m.c(this, q[0]);
    }

    public static final void M5(RoomModelMusicModeDialog roomModelMusicModeDialog, View view) {
        roomModelMusicModeDialog.dismiss();
    }

    public static final void N5(RoomModelMusicModeDialog roomModelMusicModeDialog, View view) {
        roomModelMusicModeDialog.l = 1;
        roomModelMusicModeDialog.S5();
    }

    public static final void O5(RoomModelMusicModeDialog roomModelMusicModeDialog, View view) {
        roomModelMusicModeDialog.l = 2;
        roomModelMusicModeDialog.S5();
    }

    public static final void P5(RoomModelMusicModeDialog roomModelMusicModeDialog, View view) {
        roomModelMusicModeDialog.l = 3;
        roomModelMusicModeDialog.S5();
    }

    public static final void Q5(RoomModelMusicModeDialog roomModelMusicModeDialog, View view) {
        roomModelMusicModeDialog.dismiss();
    }

    public static final void R5(RoomModelMusicModeDialog roomModelMusicModeDialog, View view) {
        int i = roomModelMusicModeDialog.l;
        if (i == 1) {
            FirebaseStatisticManager.onFirebaseEvent("click_k_mode_default_count");
        } else if (i == 2) {
            FirebaseStatisticManager.onFirebaseEvent("click_k_mode_lyrical_count");
        } else if (i == 3) {
            FirebaseStatisticManager.onFirebaseEvent("click_k_mode_rock_count");
        }
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        if (roomInfo != null) {
            roomModelMusicModeDialog.getMvpPresenter().selectRoomModelLightMode(roomInfo.getRoomId(), roomModelMusicModeDialog.l);
        }
    }

    private final void S5() {
        int i = this.l;
        if (i == 1) {
            com.tongdaxing.erban.libcommon.ext.b.l(L5().bgSelect1);
            com.tongdaxing.erban.libcommon.ext.b.i(L5().bgSelect2);
            com.tongdaxing.erban.libcommon.ext.b.i(L5().bgSelect3);
            com.tongdaxing.erban.libcommon.ext.b.h(L5().mask1);
            com.tongdaxing.erban.libcommon.ext.b.l(L5().mask2);
            com.tongdaxing.erban.libcommon.ext.b.l(L5().mask3);
            L5().name1.setTextColor(this.n);
            L5().name2.setTextColor(this.o);
            L5().name3.setTextColor(this.o);
            return;
        }
        if (i == 2) {
            com.tongdaxing.erban.libcommon.ext.b.i(L5().bgSelect1);
            com.tongdaxing.erban.libcommon.ext.b.l(L5().bgSelect2);
            com.tongdaxing.erban.libcommon.ext.b.i(L5().bgSelect3);
            com.tongdaxing.erban.libcommon.ext.b.l(L5().mask1);
            com.tongdaxing.erban.libcommon.ext.b.h(L5().mask2);
            com.tongdaxing.erban.libcommon.ext.b.l(L5().mask3);
            L5().name1.setTextColor(this.o);
            L5().name2.setTextColor(this.n);
            L5().name3.setTextColor(this.o);
            return;
        }
        if (i != 3) {
            return;
        }
        com.tongdaxing.erban.libcommon.ext.b.i(L5().bgSelect1);
        com.tongdaxing.erban.libcommon.ext.b.i(L5().bgSelect2);
        com.tongdaxing.erban.libcommon.ext.b.l(L5().bgSelect3);
        com.tongdaxing.erban.libcommon.ext.b.l(L5().mask1);
        com.tongdaxing.erban.libcommon.ext.b.l(L5().mask2);
        com.tongdaxing.erban.libcommon.ext.b.h(L5().mask3);
        L5().name1.setTextColor(this.o);
        L5().name2.setTextColor(this.o);
        L5().name3.setTextColor(this.n);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpDialogFragment
    public int getRootLayoutId() {
        return R.layout.dialog_layout_room_model_music_mode;
    }

    public void initiate() {
        this.n = androidx.core.content.a.getColor(this.d, R.color.color_FFFF7E00);
        this.o = androidx.core.content.a.getColor(this.d, R.color.color_666666);
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        this.l = roomInfo != null ? roomInfo.getLightMode() : 1;
        S5();
        h.B(L5().icon1, R.mipmap.icon_light_mode1, R.dimen.dp_16, 0, 4, (Object) null);
        h.B(L5().icon2, R.mipmap.icon_light_mode2, R.dimen.dp_16, 0, 4, (Object) null);
        h.B(L5().icon3, R.mipmap.icon_light_mode3, R.dimen.dp_16, 0, 4, (Object) null);
    }

    public void onSelectRoomModelLightModeSuccess() {
        dismiss();
    }

    public void onSetListener() {
        L5().blankClose.setOnClickListener(new View.OnClickListener() { // from class: n9.k0
            public final void onClick(View view) {
                RoomModelMusicModeDialog.M5(this.a, view);
            }
        });
        L5().icon1.setOnClickListener(new View.OnClickListener() { // from class: n9.l0
            public final void onClick(View view) {
                RoomModelMusicModeDialog.N5(this.a, view);
            }
        });
        L5().icon2.setOnClickListener(new View.OnClickListener() { // from class: n9.m0
            public final void onClick(View view) {
                RoomModelMusicModeDialog.O5(this.a, view);
            }
        });
        L5().icon3.setOnClickListener(new View.OnClickListener() { // from class: n9.n0
            public final void onClick(View view) {
                RoomModelMusicModeDialog.P5(this.a, view);
            }
        });
        L5().btnCancel.setOnClickListener(new View.OnClickListener() { // from class: n9.o0
            public final void onClick(View view) {
                RoomModelMusicModeDialog.Q5(this.a, view);
            }
        });
        L5().btnOk.setOnClickListener(new View.OnClickListener() { // from class: n9.p0
            public final void onClick(View view) {
                RoomModelMusicModeDialog.R5(this.a, view);
            }
        });
    }
}