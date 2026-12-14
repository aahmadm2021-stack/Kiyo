package com.kiyo.mobile.room.dialog.roomModel;

import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.e0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpDialogFragment;
import com.kiyo.mobile.room.avroom.adapter.roomModel.RoomModelListAdapter;
import com.kiyo.mobile.room.avroom.adapter.roomModel.RoomModelRenewalAdapter;
import com.kiyo.mobile.room.avroom.adapter.roomModel.RoomModelSeatAdapter;
import com.kiyo.mobile.room.dialog.roomModel.RoomModelDialog;
import com.kiyo.mobile.ui.wallet.activity.WalletHalfScreenActivity;
import com.kiyo.mobile.ui.widget.AnimationPlayerView;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.erban.databinding.DialogLayoutRoomModelBinding;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelItemInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelRenewalInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelUserInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.room.presenter.RoomModelPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomModelView;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import io.reactivex.subjects.PublishSubject;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.jvm.internal.x;
import kotlin.q;
import kotlin.reflect.j;
import n9.c1;
import n9.i1;
import n9.j0;
import vh.l;

@lf.b(RoomModelPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Self / Owner View Signals: wallet, WalletHalfScreenActivity
 * Domain Role Signals: isRoomOwner
 * Key Role Branches:
 *   - L438 [Host / Master / Slave]: if (roomModelUserInfo2 == null || !roomModelUserInfo2.isRoomOwner()) {
 *   - L461 [Host / Master / Slave]: if (roomModelUserInfo3 == null || !roomModelUserInfo3.isRoomOwner()) {
 *   - L475 [Host / Master / Slave]: if (roomModelUserInfo4 == null || !roomModelUserInfo4.isRoomOwner()) {
 */
public final class RoomModelDialog extends BaseMvpDialogFragment<IRoomModelView, RoomModelPresenter> implements IRoomModelView, View.OnClickListener, c1 {
    private boolean A;
    private final com.tongdaxing.erban.libcommon.ext.e l = new com.tongdaxing.erban.libcommon.ext.e(new f(this));
    private final kotlin.f m;
    private final kotlin.f n;
    private final kotlin.f o;
    private RoomModelInfo p;
    private int q;
    private RoomModelItemInfo r;
    private j0 s;
    private CountDownTimer t;
    private CountDownTimer u;
    private long v;
    private long w;
    private boolean x;
    private io.reactivex.disposables.b y;
    private RoomModelUserInfo z;
    static final /* synthetic */ j[] C = {u.i(new PropertyReference1Impl(RoomModelDialog.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/DialogLayoutRoomModelBinding;", 0))};
    public static final a B = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RoomModelDialog a(RoomModelUserInfo roomModelUserInfo) {
            r.h(roomModelUserInfo, "roomModelUserInfo");
            RoomModelDialog roomModelDialog = new RoomModelDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("userInfo", roomModelUserInfo);
            roomModelDialog.setArguments(bundle);
            return roomModelDialog;
        }

        private a() {
        }
    }

    public static final class b implements i1 {
        final /* synthetic */ int b;
        final /* synthetic */ int c;

        b(int i, int i2) {
            this.b = i;
            this.c = i2;
        }

        @Override // n9.i1
        public void a() {
            RoomModelUserInfo roomModelUserInfo = RoomModelDialog.this.z;
            if (roomModelUserInfo != null) {
                Number numberValueOf = Long.valueOf(roomModelUserInfo.getRoomId());
                if (numberValueOf.longValue() <= 0) {
                    numberValueOf = null;
                }
                if (numberValueOf != null) {
                    RoomModelDialog roomModelDialog = RoomModelDialog.this;
                    int i = this.b;
                    int i2 = this.c;
                    roomModelDialog.getMvpPresenter().purchaseRoomModel(numberValueOf.longValue(), i, i2);
                }
            }
        }
    }

    public static final class c implements i1 {
        final /* synthetic */ int b;
        final /* synthetic */ int c;

        c(int i, int i2) {
            this.b = i;
            this.c = i2;
        }

        @Override // n9.i1
        public void a() {
            RoomModelUserInfo roomModelUserInfo = RoomModelDialog.this.z;
            if (roomModelUserInfo != null) {
                Number numberValueOf = Long.valueOf(roomModelUserInfo.getRoomId());
                if (numberValueOf.longValue() <= 0) {
                    numberValueOf = null;
                }
                if (numberValueOf != null) {
                    int i = this.b;
                    RoomModelDialog roomModelDialog = RoomModelDialog.this;
                    int i2 = this.c;
                    long jLongValue = numberValueOf.longValue();
                    FirebaseStatisticManager.onFirebaseEvent("click_room_mode_" + i);
                    roomModelDialog.getMvpPresenter().selectRoomModel(jLongValue, i, i2);
                }
            }
        }
    }

    public static final class d extends CountDownTimer {
        d(long j) {
            super(j, 1000L);
        }

        public void onFinish() {
            RoomModelDialog.this.w = 0L;
            RoomModelDialog.this.T5();
        }

        public void onTick(long j) {
            String strSecondToTime = TimeUtils.secondToTime(j);
            RoomModelItemInfo roomModelItemInfo = RoomModelDialog.this.r;
            Integer numValueOf = roomModelItemInfo != null ? Integer.valueOf(roomModelItemInfo.roomMode) : null;
            RoomModelUserInfo roomModelUserInfo = RoomModelDialog.this.z;
            if (r.c(numValueOf, roomModelUserInfo != null ? Integer.valueOf(roomModelUserInfo.getRoomMode()) : null)) {
                RoomModelDialog.this.U5().tvRemain.setText(strSecondToTime);
            }
        }
    }

    public static final class e extends CountDownTimer {
        e(long j) {
            super(j, 1000L);
        }

        public void onFinish() {
            RoomModelDialog.this.v = 0L;
            RoomModelDialog.this.k6();
        }

        public void onTick(long j) {
            String strSecondToTime = TimeUtils.secondToTime(j);
            RoomModelItemInfo roomModelItemInfo = RoomModelDialog.this.r;
            Integer numValueOf = roomModelItemInfo != null ? Integer.valueOf(roomModelItemInfo.roomMode) : null;
            RoomModelUserInfo roomModelUserInfo = RoomModelDialog.this.z;
            if (r.c(numValueOf, roomModelUserInfo != null ? Integer.valueOf(roomModelUserInfo.getRoomMode()) : null)) {
                RoomModelDialog.this.U5().tvFreeTime.setText(strSecondToTime);
            }
        }
    }

    public static final class f implements vh.a {
        final /* synthetic */ Fragment a;

        public f(Fragment fragment) {
            this.a = fragment;
        }

        public final g2.a invoke() throws NullPointerException {
            View viewRequireView = this.a.requireView();
            r.g(viewRequireView, "requireView(...)");
            Object objInvoke = DialogLayoutRoomModelBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogLayoutRoomModelBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogLayoutRoomModelBinding");
        }
    }

    public RoomModelDialog() {
        vh.a aVar = new vh.a() { // from class: n9.g0
            public final Object invoke() {
                return RoomModelDialog.Y5();
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.m = g.a(lazyThreadSafetyMode, aVar);
        this.n = g.a(lazyThreadSafetyMode, new vh.a() { // from class: n9.h0
            public final Object invoke() {
                return RoomModelDialog.g6();
            }
        });
        this.o = g.a(lazyThreadSafetyMode, new vh.a() { // from class: n9.i0
            public final Object invoke() {
                return RoomModelDialog.f6();
            }
        });
    }

    public final DialogLayoutRoomModelBinding U5() {
        return (DialogLayoutRoomModelBinding) this.l.c(this, C[0]);
    }

    private final RoomModelListAdapter V5() {
        return (RoomModelListAdapter) this.m.getValue();
    }

    private final RoomModelRenewalAdapter W5() {
        return (RoomModelRenewalAdapter) this.o.getValue();
    }

    private final RoomModelSeatAdapter X5() {
        return (RoomModelSeatAdapter) this.n.getValue();
    }

    public static final RoomModelListAdapter Y5() {
        return new RoomModelListAdapter();
    }

    public static final q Z5(RoomModelDialog roomModelDialog, RoomEvent roomEvent) {
        if (roomEvent != null) {
            if (roomEvent.getEvent() != 123) {
                roomEvent = null;
            }
            if (roomEvent != null) {
                roomModelDialog.dismiss();
            }
        }
        return q.a;
    }

    public static final void a6(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void b6(boolean z, int i, int i2) {
        if (!z) {
            RoomModelUserInfo roomModelUserInfo = this.z;
            if (i2 > (roomModelUserInfo != null ? roomModelUserInfo.getSeatCount() : 0)) {
                RoomModelUserInfo roomModelUserInfo2 = this.z;
                if (roomModelUserInfo2 != null) {
                    Number numberValueOf = Long.valueOf(roomModelUserInfo2.getRoomId());
                    if (numberValueOf.longValue() <= 0) {
                        numberValueOf = null;
                    }
                    if (numberValueOf != null) {
                        long jLongValue = numberValueOf.longValue();
                        FirebaseStatisticManager.onFirebaseEvent("click_room_mode_" + i);
                        getMvpPresenter().selectRoomModel(jLongValue, i, i2);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        String string = getString(z ? R.string.room_model_update_model_tip : R.string.room_model_update_seat_tip);
        r.g(string, "getString(...)");
        RoomModelTipDialog roomModelTipDialogB = RoomModelTipDialog.a.b(RoomModelTipDialog.h, null, string, null, 5, null);
        roomModelTipDialogB.R5(new c(i, i2));
        showDialogFragment(roomModelTipDialogB);
    }

    public static final void c6(RoomModelDialog roomModelDialog, BaseQuickAdapter baseQuickAdapter, View view, int i) throws UnsupportedOperationException {
        roomModelDialog.q = i;
        roomModelDialog.r = (RoomModelItemInfo) roomModelDialog.V5().getData().get(i);
        roomModelDialog.l6();
        roomModelDialog.h6();
    }

    public static final void d6(RoomModelDialog roomModelDialog, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List list;
        RoomModelItemInfo roomModelItemInfo;
        Integer num;
        RoomModelInfo roomModelInfo = roomModelDialog.p;
        boolean z = false;
        if (roomModelInfo != null && (list = roomModelInfo.modeInfoList) != null && (roomModelItemInfo = (RoomModelItemInfo) list.get(roomModelDialog.q)) != null) {
            if (roomModelItemInfo.roomMode == 1 && (num = (Integer) roomModelItemInfo.seats.get(i)) != null && num.intValue() == 31 && !roomModelDialog.A) {
                z = true;
            }
            roomModelItemInfo.selectedSeatsIndex = i;
            roomModelDialog.r = roomModelItemInfo;
        }
        roomModelDialog.X5().g(i);
        roomModelDialog.h6();
        if (z) {
            DemoCache.click30Mic();
            roomModelDialog.A = true;
            roomModelDialog.V5().notifyDataSetChanged();
        }
    }

    public static final void e6(RoomModelDialog roomModelDialog, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List list;
        RoomModelItemInfo roomModelItemInfo;
        RoomModelInfo roomModelInfo = roomModelDialog.p;
        if (roomModelInfo != null && (list = roomModelInfo.modeInfoList) != null && (roomModelItemInfo = (RoomModelItemInfo) list.get(roomModelDialog.q)) != null) {
            roomModelItemInfo.selectedRenewalIndex = i;
            roomModelDialog.r = roomModelItemInfo;
        }
        roomModelDialog.W5().g(i);
        roomModelDialog.onRoomModelClickRenewalBtn((RoomModelRenewalInfo) roomModelDialog.W5().getData().get(i));
    }

    public static final RoomModelRenewalAdapter f6() {
        return new RoomModelRenewalAdapter();
    }

    public static final RoomModelSeatAdapter g6() {
        return new RoomModelSeatAdapter();
    }

    private final void h6() {
        Integer num;
        RoomModelItemInfo roomModelItemInfo = this.r;
        if (roomModelItemInfo != null) {
            RoomModelUserInfo roomModelUserInfo = this.z;
            int seatCount = roomModelUserInfo != null ? roomModelUserInfo.getSeatCount() : 0;
            if (roomModelItemInfo.monthFreeTimestamp == -1) {
                com.tongdaxing.erban.libcommon.ext.b.h(U5().btnFreeUse);
                RoomModelUserInfo roomModelUserInfo2 = this.z;
                if (roomModelUserInfo2 == null || roomModelItemInfo.roomMode != roomModelUserInfo2.getRoomMode() || (num = (Integer) roomModelItemInfo.seats.get(roomModelItemInfo.selectedSeatsIndex)) == null || seatCount != num.intValue()) {
                    com.tongdaxing.erban.libcommon.ext.b.l(U5().btnUse);
                    com.tongdaxing.erban.libcommon.ext.b.h(U5().btnInUse);
                    return;
                } else {
                    com.tongdaxing.erban.libcommon.ext.b.h(U5().btnUse);
                    com.tongdaxing.erban.libcommon.ext.b.l(U5().btnInUse);
                    return;
                }
            }
            RoomModelUserInfo roomModelUserInfo3 = this.z;
            if (roomModelUserInfo3 != null && roomModelItemInfo.roomMode == roomModelUserInfo3.getRoomMode()) {
                com.tongdaxing.erban.libcommon.ext.b.h(U5().btnFreeUse);
                Integer num2 = (Integer) roomModelItemInfo.seats.get(roomModelItemInfo.selectedSeatsIndex);
                if (num2 != null && seatCount == num2.intValue()) {
                    com.tongdaxing.erban.libcommon.ext.b.h(U5().btnUse);
                    com.tongdaxing.erban.libcommon.ext.b.l(U5().btnInUse);
                    return;
                } else {
                    com.tongdaxing.erban.libcommon.ext.b.l(U5().btnUse);
                    com.tongdaxing.erban.libcommon.ext.b.h(U5().btnInUse);
                    return;
                }
            }
            long j = roomModelItemInfo.monthFreeTimestamp;
            if (j == roomModelItemInfo.originalMonthFreeTimestamp) {
                com.tongdaxing.erban.libcommon.ext.b.h(U5().btnUse);
                com.tongdaxing.erban.libcommon.ext.b.h(U5().btnInUse);
                com.tongdaxing.erban.libcommon.ext.b.l(U5().btnFreeUse);
            } else if (j == 0 && roomModelItemInfo.extraTimestamp == 0) {
                com.tongdaxing.erban.libcommon.ext.b.h(U5().btnUse);
                com.tongdaxing.erban.libcommon.ext.b.h(U5().btnFreeUse);
                com.tongdaxing.erban.libcommon.ext.b.h(U5().btnInUse);
            } else {
                com.tongdaxing.erban.libcommon.ext.b.l(U5().btnUse);
                com.tongdaxing.erban.libcommon.ext.b.h(U5().btnFreeUse);
                com.tongdaxing.erban.libcommon.ext.b.h(U5().btnInUse);
            }
        }
    }

    private final void i6() {
        CountDownTimer countDownTimer = this.u;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.u = null;
        d dVar = new d(this.w);
        this.u = dVar;
        dVar.start();
    }

    private final void j6() {
        CountDownTimer countDownTimer = this.t;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.t = null;
        e eVar = new e(this.v);
        this.t = eVar;
        eVar.start();
    }

    private final void l6() throws UnsupportedOperationException {
        V5().g(this.q);
        RoomModelItemInfo roomModelItemInfo = this.r;
        if (roomModelItemInfo != null) {
            AnimationPlayerView.x(U5().icDetail, roomModelItemInfo.vapUrl, roomModelItemInfo.vggUrl, roomModelItemInfo.picUrl, null, null, 24, null);
            X5().j(roomModelItemInfo.roomMode);
            X5().setNewData(roomModelItemInfo.seats);
            X5().g(roomModelItemInfo.selectedSeatsIndex);
            if (roomModelItemInfo.monthFreeTimestamp == -1) {
                com.tongdaxing.erban.libcommon.ext.b.h(U5().gRuleFreeTime);
                com.tongdaxing.erban.libcommon.ext.b.h(U5().gRuleRemain);
                com.tongdaxing.erban.libcommon.ext.b.h(U5().icRenewal);
                com.tongdaxing.erban.libcommon.ext.b.h(U5().rvRenewal);
                return;
            }
            RoomModelUserInfo roomModelUserInfo = this.z;
            if (roomModelUserInfo != null && roomModelItemInfo.roomMode == roomModelUserInfo.getRoomMode()) {
                com.tongdaxing.erban.libcommon.ext.b.l(U5().gRuleFreeTime);
                com.tongdaxing.erban.libcommon.ext.b.l(U5().gRuleRemain);
                RoomModelUserInfo roomModelUserInfo2 = this.z;
                if (roomModelUserInfo2 == null || !roomModelUserInfo2.isRoomOwner()) { // [ROLE: Host / Master / Slave]
                    com.tongdaxing.erban.libcommon.ext.b.h(U5().icRenewal);
                } else {
                    com.tongdaxing.erban.libcommon.ext.b.l(U5().icRenewal);
                }
                com.tongdaxing.erban.libcommon.ext.b.h(U5().rvRenewal);
                U5().tvFreeTime.setText(TimeUtils.secondToTime(roomModelItemInfo.monthFreeTimestamp));
                U5().tvRemain.setText(TimeUtils.secondToTime(roomModelItemInfo.extraTimestamp));
                return;
            }
            long j = roomModelItemInfo.monthFreeTimestamp;
            if (j == roomModelItemInfo.originalMonthFreeTimestamp) {
                com.tongdaxing.erban.libcommon.ext.b.h(U5().gRuleFreeTime);
                com.tongdaxing.erban.libcommon.ext.b.h(U5().gRuleRemain);
                com.tongdaxing.erban.libcommon.ext.b.h(U5().icRenewal);
                com.tongdaxing.erban.libcommon.ext.b.h(U5().rvRenewal);
                U5().btnFreeUse.setText(e0.c(R.string.room_model_free_use, new Object[]{String.valueOf(roomModelItemInfo.originalMonthFreeTimestamp / ((long) 3600000))}));
                return;
            }
            if (j != 0 || roomModelItemInfo.extraTimestamp != 0) {
                com.tongdaxing.erban.libcommon.ext.b.l(U5().gRuleFreeTime);
                com.tongdaxing.erban.libcommon.ext.b.l(U5().gRuleRemain);
                RoomModelUserInfo roomModelUserInfo3 = this.z;
                if (roomModelUserInfo3 == null || !roomModelUserInfo3.isRoomOwner()) { // [ROLE: Host / Master / Slave]
                    com.tongdaxing.erban.libcommon.ext.b.h(U5().icRenewal);
                } else {
                    com.tongdaxing.erban.libcommon.ext.b.l(U5().icRenewal);
                }
                com.tongdaxing.erban.libcommon.ext.b.h(U5().rvRenewal);
                U5().tvFreeTime.setText(TimeUtils.secondToTime(roomModelItemInfo.monthFreeTimestamp));
                U5().tvRemain.setText(TimeUtils.secondToTime(roomModelItemInfo.extraTimestamp));
                return;
            }
            com.tongdaxing.erban.libcommon.ext.b.l(U5().gRuleFreeTime);
            com.tongdaxing.erban.libcommon.ext.b.l(U5().gRuleRemain);
            com.tongdaxing.erban.libcommon.ext.b.h(U5().icRenewal);
            RoomModelUserInfo roomModelUserInfo4 = this.z;
            if (roomModelUserInfo4 == null || !roomModelUserInfo4.isRoomOwner()) { // [ROLE: Host / Master / Slave]
                com.tongdaxing.erban.libcommon.ext.b.h(U5().rvRenewal);
            } else {
                com.tongdaxing.erban.libcommon.ext.b.l(U5().rvRenewal);
                W5().setNewData(roomModelItemInfo.roomModelRenewalInfos);
                W5().g(roomModelItemInfo.selectedRenewalIndex);
            }
            U5().tvFreeTime.setText(TimeUtils.secondToTime(roomModelItemInfo.monthFreeTimestamp));
            U5().tvRemain.setText(TimeUtils.secondToTime(roomModelItemInfo.extraTimestamp));
        }
    }

    private final void showDialogFragment(DialogFragment dialogFragment) {
        if (!UIUtils.checkActivityValid(getActivity()) || dialogFragment == null) {
            return;
        }
        dialogFragment.show(getChildFragmentManager(), dialogFragment.getClass().getSimpleName());
    }

    public final void S5(j0 j0Var) {
        r.h(j0Var, "delegate");
        this.s = j0Var;
    }

    public final void T5() {
        this.v = 0L;
        this.w = 0L;
        CountDownTimer countDownTimer = this.t;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.t = null;
        CountDownTimer countDownTimer2 = this.u;
        if (countDownTimer2 != null) {
            countDownTimer2.cancel();
        }
        this.u = null;
    }

    @Override // n9.c1
    public void X2(RoomModelRenewalInfo roomModelRenewalInfo) {
        onRoomModelClickRenewalBtn(roomModelRenewalInfo);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpDialogFragment
    public int getRootLayoutId() {
        return R.layout.dialog_layout_room_model;
    }

    public void initiate() {
        RecyclerView recyclerView = U5().rvModel;
        recyclerView.setHasFixedSize(true);
        recyclerView.addItemDecoration(new SpacingDecoration(recyclerView.getResources().getDimensionPixelOffset(R.dimen.dp_5), 0, false));
        recyclerView.setAdapter(V5());
        RecyclerView recyclerView2 = U5().rvSeats;
        recyclerView2.setHasFixedSize(true);
        recyclerView2.addItemDecoration(new SpacingDecoration(recyclerView2.getResources().getDimensionPixelOffset(R.dimen.dp_9), 0, false));
        recyclerView2.setAdapter(X5());
        RecyclerView recyclerView3 = U5().rvRenewal;
        recyclerView3.setHasFixedSize(true);
        recyclerView3.addItemDecoration(new SpacingDecoration(recyclerView3.getResources().getDimensionPixelOffset(R.dimen.dp_9), 0, false));
        recyclerView3.setAdapter(W5());
    }

    public final void k6() {
        if (this.v > 0) {
            j6();
        } else if (this.w > 0) {
            i6();
        } else {
            T5();
        }
    }

    public void onClick(View view) {
        int iIntValue;
        int i;
        if (r.c(view, U5().blankView)) {
            dismiss();
            return;
        }
        if (r.c(view, U5().icRule)) {
            j0 j0Var = this.s;
            if (j0Var != null) {
                j0Var.h5(BaseUrl.ROOM_MODEL_RULE_TYPE_NORMAL);
            }
            dismiss();
            return;
        }
        if (r.c(view, U5().ruleFreeTime)) {
            j0 j0Var2 = this.s;
            if (j0Var2 != null) {
                j0Var2.h5(BaseUrl.ROOM_MODEL_RULE_TYPE_FREE_TIME);
                return;
            }
            return;
        }
        if (r.c(view, U5().ruleRemain)) {
            j0 j0Var3 = this.s;
            if (j0Var3 != null) {
                j0Var3.h5(BaseUrl.ROOM_MODEL_RULE_TYPE_EXTRA_TIME);
                return;
            }
            return;
        }
        if (r.c(view, U5().icRenewal)) {
            RoomModelItemInfo roomModelItemInfo = this.r;
            if (roomModelItemInfo != null) {
                RoomModelRenewalDialog roomModelRenewalDialogA = RoomModelRenewalDialog.f.a(roomModelItemInfo);
                roomModelRenewalDialogA.S5(this);
                showDialogFragment(roomModelRenewalDialogA);
                return;
            }
            return;
        }
        if (r.c(view, U5().btnUse) || r.c(view, U5().btnFreeUse)) {
            RoomModelItemInfo roomModelItemInfo2 = this.r;
            boolean z = false;
            if (roomModelItemInfo2 != null) {
                i = roomModelItemInfo2.roomMode;
                Object obj = roomModelItemInfo2.seats.get(roomModelItemInfo2.selectedSeatsIndex);
                r.g(obj, "get(...)");
                iIntValue = ((Number) obj).intValue();
            } else {
                iIntValue = 0;
                i = 0;
            }
            RoomModelUserInfo roomModelUserInfo = this.z;
            if ((roomModelUserInfo != null ? roomModelUserInfo.getRoomId() : 0L) <= 0 || i <= 0 || iIntValue <= 0) {
                return;
            }
            RoomModelUserInfo roomModelUserInfo2 = this.z;
            if (roomModelUserInfo2 != null && !roomModelUserInfo2.isUpdate()) {
                j0 j0Var4 = this.s;
                if (j0Var4 != null) {
                    j0Var4.p(i, iIntValue);
                }
                dismiss();
                return;
            }
            RoomModelUserInfo roomModelUserInfo3 = this.z;
            if (roomModelUserInfo3 != null && i == roomModelUserInfo3.getRoomMode()) {
                z = true;
            }
            b6(!z, i, iIntValue);
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpDialogFragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        r.h(layoutInflater, "inflater");
        PublishSubject chatRoomEventObservable = IMNetEaseManager.get().getChatRoomEventObservable();
        final l lVar = new l() { // from class: n9.e0
            public final Object invoke(Object obj) {
                return RoomModelDialog.Z5(this.a, (RoomEvent) obj);
            }
        };
        this.y = chatRoomEventObservable.t(new ih.g() { // from class: n9.f0
            public final void accept(Object obj) {
                RoomModelDialog.a6(lVar, obj);
            }
        });
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpDialogFragment
    public void onDestroyView() {
        super.onDestroyView();
        io.reactivex.disposables.b bVar = this.y;
        if (bVar != null) {
            if (bVar.isDisposed()) {
                bVar = null;
            }
            if (bVar != null) {
                bVar.dispose();
            }
        }
        this.y = null;
        T5();
    }

    public void onGetRoomModelInfoResult(RoomModelInfo roomModelInfo) throws UnsupportedOperationException {
        List list;
        if (roomModelInfo != null) {
            List list2 = roomModelInfo.modeInfoList;
            r.g(list2, "modeInfoList");
            RoomModelItemInfo roomModelItemInfo = null;
            if ((!list2.isEmpty() ? roomModelInfo : null) != null) {
                RoomModelUserInfo roomModelUserInfo = this.z;
                if (roomModelUserInfo != null) {
                    if (roomModelUserInfo.getRoomMode() == -1) {
                        roomModelUserInfo.setRoomMode(roomModelInfo.selectedRoomMode);
                    }
                    if (roomModelUserInfo.getSeatCount() == -1) {
                        roomModelUserInfo.setSeatCount(roomModelInfo.seats);
                    }
                }
                this.p = roomModelInfo;
                r.e(roomModelInfo);
                List list3 = roomModelInfo.modeInfoList;
                r.g(list3, "modeInfoList");
                Iterator it = list3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    RoomModelItemInfo roomModelItemInfo2 = (RoomModelItemInfo) it.next();
                    roomModelItemInfo2.dealData();
                    RoomModelUserInfo roomModelUserInfo2 = this.z;
                    if (roomModelUserInfo2 != null && roomModelUserInfo2.getRoomMode() == roomModelItemInfo2.roomMode) {
                        long j = roomModelItemInfo2.monthFreeTimestamp;
                        if (j == -1) {
                            T5();
                        } else {
                            this.v = j;
                            this.w = roomModelItemInfo2.extraTimestamp;
                        }
                        if (!this.x) {
                            this.q = roomModelInfo.modeInfoList.indexOf(roomModelItemInfo2);
                            List list4 = roomModelItemInfo2.seats;
                            RoomModelUserInfo roomModelUserInfo3 = this.z;
                            int iIndexOf = list4.indexOf(Integer.valueOf(roomModelUserInfo3 != null ? roomModelUserInfo3.getSeatCount() : 0));
                            roomModelItemInfo2.selectedSeatsIndex = iIndexOf >= 0 ? iIndexOf : 0;
                            this.r = roomModelItemInfo2;
                        }
                    }
                }
                if (this.x) {
                    RoomModelItemInfo roomModelItemInfo3 = this.r;
                    int selectedSeatsIndex = roomModelItemInfo3 != null ? roomModelItemInfo3.getSelectedSeatsIndex() : 0;
                    RoomModelItemInfo roomModelItemInfo4 = this.r;
                    int selectedRenewalIndex = roomModelItemInfo4 != null ? roomModelItemInfo4.getSelectedRenewalIndex() : 0;
                    RoomModelItemInfo roomModelItemInfo5 = (RoomModelItemInfo) roomModelInfo.modeInfoList.get(this.q);
                    this.r = roomModelItemInfo5;
                    if (roomModelItemInfo5 != null) {
                        roomModelItemInfo5.selectedSeatsIndex = selectedSeatsIndex;
                    }
                    if (roomModelItemInfo5 != null) {
                        roomModelItemInfo5.selectedRenewalIndex = selectedRenewalIndex;
                    }
                }
                if (this.r == null) {
                    RoomModelInfo roomModelInfo2 = this.p;
                    if (roomModelInfo2 != null && (list = roomModelInfo2.modeInfoList) != null) {
                        roomModelItemInfo = (RoomModelItemInfo) list.get(0);
                    }
                    this.r = roomModelItemInfo;
                }
                this.x = false;
                V5().setNewData(roomModelInfo.modeInfoList);
                V5().g(this.q);
                com.tongdaxing.erban.libcommon.ext.b.h(U5().loading);
                com.tongdaxing.erban.libcommon.ext.b.l(U5().cDetail);
                com.tongdaxing.erban.libcommon.ext.b.l(U5().rvModel);
                com.tongdaxing.erban.libcommon.ext.b.l(U5().rvSeats);
                l6();
                h6();
                RoomModelUserInfo roomModelUserInfo4 = this.z;
                if (roomModelUserInfo4 == null || !roomModelUserInfo4.isRoomOpen()) {
                    return;
                }
                k6();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003c  */
    @Override // com.kiyo.mobile.base.fragment.BaseMvpDialogFragment
    protected void onInitArguments(Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            RoomModelUserInfo serializable = arguments.getSerializable("userInfo");
            RoomModelUserInfo roomModelUserInfo = serializable instanceof RoomModelUserInfo ? serializable : null;
            this.z = roomModelUserInfo;
            if (roomModelUserInfo != null) {
                Number numberValueOf = Long.valueOf(roomModelUserInfo.getRoomId());
                Number number = numberValueOf.longValue() > 0 ? numberValueOf : null;
                if (number != null) {
                    getMvpPresenter().getRoomModelInfo(number.longValue());
                } else {
                    dismiss();
                }
            } else {
                dismiss();
            }
        }
        this.A = DemoCache.readHasClick30Mic();
    }

    public void onRoomModelClickRenewalBtn(RoomModelRenewalInfo roomModelRenewalInfo) {
        if (roomModelRenewalInfo != null) {
            x xVar = x.a;
            Locale locale = Locale.US;
            String string = this.d.getString(R.string.room_model_buy_content);
            r.g(string, "getString(...)");
            String str = String.format(locale, string, Arrays.copyOf(new Object[]{String.valueOf(roomModelRenewalInfo.price), roomModelRenewalInfo.roomModeName, roomModelRenewalInfo.name}, 3));
            r.g(str, "format(...)");
            Spanned spannedFromHtml = Html.fromHtml(str);
            RoomModelTipDialog roomModelTipDialogB = RoomModelTipDialog.a.b(RoomModelTipDialog.h, null, null, getString(R.string.buy_for_myself), 3, null);
            r.e(spannedFromHtml);
            roomModelTipDialogB.T5(spannedFromHtml);
            roomModelTipDialogB.R5(new b(roomModelRenewalInfo.roomMode, roomModelRenewalInfo.purchaseType));
            showDialogFragment(roomModelTipDialogB);
        }
    }

    public void onRoomModelPurchaseSuccess() {
        RoomModelUserInfo roomModelUserInfo = this.z;
        if (roomModelUserInfo != null) {
            Number numberValueOf = Long.valueOf(roomModelUserInfo.getRoomId());
            if (numberValueOf.longValue() <= 0) {
                numberValueOf = null;
            }
            if (numberValueOf != null) {
                long jLongValue = numberValueOf.longValue();
                this.x = true;
                getMvpPresenter().getRoomModelInfo(jLongValue);
            }
        }
    }

    public void onSetListener() {
        U5().blankView.setOnClickListener(this);
        U5().icRule.setOnClickListener(this);
        U5().ruleFreeTime.setOnClickListener(this);
        U5().ruleRemain.setOnClickListener(this);
        U5().icRenewal.setOnClickListener(this);
        U5().btnUse.setOnClickListener(this);
        U5().btnFreeUse.setOnClickListener(this);
        V5().setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: n9.b0
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) throws UnsupportedOperationException {
                RoomModelDialog.c6(this.a, baseQuickAdapter, view, i);
            }
        });
        X5().setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: n9.c0
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                RoomModelDialog.d6(this.a, baseQuickAdapter, view, i);
            }
        });
        W5().setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: n9.d0
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                RoomModelDialog.e6(this.a, baseQuickAdapter, view, i);
            }
        });
    }

    public void showRoomModelRechargeTipDialog() {
        WalletHalfScreenActivity.a aVar = WalletHalfScreenActivity.r;
        Context context = this.d;
        r.g(context, "mContext");
        WalletHalfScreenActivity.a.b(aVar, context, false, true, 2, null);
    }
}