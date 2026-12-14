package com.kiyo.mobile.room.avroom.dialog.apply;

import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.kiyo.mobile.room.avroom.adapter.multi.MultiMicroApplyAdapter;
import com.kiyo.mobile.room.avroom.dialog.apply.MicroAudioApplyListDialog;
import com.kiyo.mobile.room.presenter.applyMicro.RoomApplyMicroPresenter;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.DialogAudioMicroApplyListBinding;
import com.tongdaxing.xchat_core.bean.room.MicroApplyInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.q;
import kotlin.reflect.j;
import lf.b;
import vf.g;
import vh.l;

@b(RoomApplyMicroPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Self / Owner View, Host / Room Owner vs Audience
 * Self / Owner View Signals: isOwner
 * Domain Role Signals: MultiMicroApplyAdapter
 * Key Role Branches:
 *   - L204 [Host / Master / Slave]: if (baseQuickAdapter2 == null || tf.a.a(((MultiMicroApplyAdapter) baseQuickAdapter2).getData()))
 *   - L263 [Self vs Other]: if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) {
 */
public final class MicroAudioApplyListDialog extends BaseMvpListStatusDialogFragment<MultiMicroApplyAdapter, com.kiyo.mobile.room.presenter.applyMicro.a, RoomApplyMicroPresenter> implements com.kiyo.mobile.room.presenter.applyMicro.a, BaseQuickAdapter.OnItemChildClickListener {
    private boolean p;
    private long s;
    static final /* synthetic */ j[] u = {u.i(new PropertyReference1Impl(MicroAudioApplyListDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogAudioMicroApplyListBinding;", 0))};
    public static final a t = new a(null);
    private final com.hi.dhl.binding.databind.b n = new com.hi.dhl.binding.databind.b(DialogAudioMicroApplyListBinding.class, this, (l) null, 4, (k) null);
    private String o = "";
    private long q = -1;
    private int r = -1;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final MicroAudioApplyListDialog a() {
            return new MicroAudioApplyListDialog();
        }

        private a() {
        }
    }

    private final void m6(boolean z) {
        this.p = z;
        n6().switchMicro.setImageResource(this.p ? R.mipmap.ic_multi_free_micro_open : R.mipmap.ic_multi_free_micro_close);
        String string = getString(this.p ? R.string.audio_micro_apply_list_empty : R.string.audio_micro_apply_list_can_not);
        r.g(string, "getString(...)");
        this.o = string;
    }

    private final DialogAudioMicroApplyListBinding n6() {
        return (DialogAudioMicroApplyListBinding) this.n.g(this, u[0]);
    }

    public static final void p6(MicroAudioApplyListDialog microAudioApplyListDialog, View view) {
        boolean z = microAudioApplyListDialog.p;
        boolean z2 = !z;
        FirebaseStatisticManager.onFirebaseEvent(!z ? "audio_room_open_apply_mic" : "audio_room_close_apply_mic");
        microAudioApplyListDialog.getMvpPresenter().e(z2);
    }

    public static final void q6(MicroAudioApplyListDialog microAudioApplyListDialog, View view) {
        microAudioApplyListDialog.getDialogManager().u(microAudioApplyListDialog.getString(R.string.medal_rule_title), microAudioApplyListDialog.getString(R.string.audio_micro_apply_rule_tip), true, (g.d) null);
    }

    public static final void r6(MicroAudioApplyListDialog microAudioApplyListDialog, View view) {
        microAudioApplyListDialog.dismiss();
    }

    public static final void s6(MicroAudioApplyListDialog microAudioApplyListDialog, RoomEvent roomEvent) {
        microAudioApplyListDialog.u6(roomEvent);
    }

    private final void t6(MicroApplyInfo microApplyInfo, int i, boolean z) {
        FirebaseStatisticManager.onFirebaseEvent(z ? "audio_room_agree_apply_mic" : "audio_room_reject_apply_mic");
        if (!z || AvRoomDataManager.get().isHaveEmptyMicroOnAudioRoom()) {
            getMvpPresenter().d(microApplyInfo, i, z);
        } else {
            toast(getString(R.string.audio_micro_no_empty_mic));
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.dialog_audio_micro_apply_list;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int M5() {
        return 80;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected boolean O5() {
        return true;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void Q5(Window window) {
        WindowManager.LayoutParams attributes;
        super.Q5(window);
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.dimAmount = 0.0f;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void Y5() {
        getMvpPresenter().c(W5());
    }

    @Override // com.kiyo.mobile.room.presenter.applyMicro.a
    public void a5(boolean z) {
        m6(z);
        f6(1);
        getMvpPresenter().c(W5());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void a6() {
        ((MultiMicroApplyAdapter) this.i).setOnItemChildClickListener(this);
        n6().switchMicro.setOnClickListener(new View.OnClickListener() { // from class: r7.n
            public final void onClick(View view) {
                MicroAudioApplyListDialog.p6(this.a, view);
            }
        });
        n6().icRule.setOnClickListener(new View.OnClickListener() { // from class: r7.o
            public final void onClick(View view) {
                MicroAudioApplyListDialog.q6(this.a, view);
            }
        });
        n6().blankClose.setOnClickListener(new View.OnClickListener() { // from class: r7.p
            public final void onClick(View view) {
                MicroAudioApplyListDialog.r6(this.a, view);
            }
        });
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void b6(View view) {
        r.h(view, "view");
        n6().tvNum.setText(getString(R.string.link_to_micro_member_count, new Object[]{0}));
        m6(AvRoomDataManager.get().getIsCanConnectMic());
        getMvpPresenter().c(1);
        IMNetEaseManager.get().subscribeChatRoomEventObservable(new ih.g() { // from class: r7.m
            public final void accept(Object obj) {
                MicroAudioApplyListDialog.s6(this.a, (RoomEvent) obj);
            }
        }, this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void d6() {
        getMvpPresenter().c(W5());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void e6() {
        getMvpPresenter().c(W5());
    }

    @Override // com.kiyo.mobile.room.presenter.applyMicro.a
    public void f3(int i) {
        ((MultiMicroApplyAdapter) this.i).h(i);
        List data = ((MultiMicroApplyAdapter) this.i).getData();
        if (data.size() > 0) {
            data = null;
        }
        if (data != null) {
            PublishSubject chatRoomEventObservable = IMNetEaseManager.get().getChatRoomEventObservable();
            RoomEvent event = new RoomEvent().setEvent(57);
            RoomMicroApplyInfo roomMicroApplyInfo = new RoomMicroApplyInfo();
            roomMicroApplyInfo.setTotal(0);
            q qVar = q.a;
            chatRoomEventObservable.onNext(event.setRoomMicroApplyInfo(roomMicroApplyInfo));
            showNoData(R.mipmap.ic_multi_video_no_people_apply, getString(R.string.no_people_apply_connect));
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public MultiMicroApplyAdapter X5() {
        return new MultiMicroApplyAdapter(2);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        MicroApplyInfo microApplyInfo;
        int i2;
        BaseQuickAdapter baseQuickAdapter2 = this.i;
        if (baseQuickAdapter2 == null || tf.a.a(((MultiMicroApplyAdapter) baseQuickAdapter2).getData())) { // [ROLE: Host / Master / Slave]
            return;
        }
        List data = ((MultiMicroApplyAdapter) this.i).getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (microApplyInfo = (MicroApplyInfo) data.get(i)) == null) {
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_connect) {
            i2 = 1;
        } else {
            i2 = (numValueOf != null && numValueOf.intValue() == R.id.tv_reject) ? 2 : -1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (microApplyInfo.getUid() != this.q || i2 != this.r || jCurrentTimeMillis - this.s >= 500) {
            Integer numValueOf2 = view != null ? Integer.valueOf(view.getId()) : null;
            if (numValueOf2 != null && numValueOf2.intValue() == R.id.tv_connect) {
                t6(microApplyInfo, i, true);
            } else if (numValueOf2 != null && numValueOf2.intValue() == R.id.tv_reject) {
                t6(microApplyInfo, i, false);
            }
        }
        this.q = microApplyInfo.getUid();
        this.r = i2;
        this.s = jCurrentTimeMillis;
    }

    @Override // com.kiyo.mobile.room.presenter.applyMicro.a
    public void s5(List list) {
        T5(list, this.o, R.drawable.icon_micro_apply_default);
        String string = getString(R.string.link_to_micro_member_count, new Object[]{Integer.valueOf(((MultiMicroApplyAdapter) this.i).getData().size())});
        r.g(string, "getString(...)");
        n6().tvNum.setText(string);
    }

    public final void u6(RoomEvent roomEvent) {
        if (roomEvent == null) {
            return;
        }
        int event = roomEvent.getEvent();
        if (event == 9) {
            f6(1);
            getMvpPresenter().c(W5());
            return;
        }
        if (event == 10) {
            RoomInfo roomInfo = roomEvent.getRoomInfo();
            boolean z = roomInfo != null && roomInfo.getIsCanConnectMic() == 1;
            if (z != this.p) {
                a5(z);
                return;
            }
            return;
        }
        if (event == 12) {
            if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) { // [ROLE: Self vs Other]
                dismiss();
            }
        } else if (event == 55 || event == 56) {
            s5(roomEvent.getRoomMicroApplyInfo().getApplyList());
        }
    }
}