package com.kiyo.mobile.room.avroom.dialog.apply;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpDialogFragment;
import com.kiyo.mobile.room.avroom.adapter.video.MicroApplyListAdapter;
import com.kiyo.mobile.room.avroom.dialog.apply.MicroApplyListDialog;
import com.kiyo.mobile.room.presenter.video.MicroApplyListPresenter;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.DialogMicroApplyListBinding;
import com.tongdaxing.xchat_core.bean.room.MicroApplyInfo;
import com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import lf.b;
import vh.l;

@b(MicroApplyListPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Domain Role Signals: micPosition
 */
public final class MicroApplyListDialog extends BaseMvpDialogFragment<com.kiyo.mobile.room.presenter.video.a, MicroApplyListPresenter> implements com.kiyo.mobile.room.presenter.video.a, BaseQuickAdapter.OnItemChildClickListener {
    private AppCompatTextView n;
    private long q;
    private boolean r;
    static final /* synthetic */ j[] t = {u.i(new PropertyReference1Impl(MicroApplyListDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogMicroApplyListBinding;", 0))};
    public static final a s = new a(null);
    private final com.hi.dhl.binding.databind.b l = new com.hi.dhl.binding.databind.b(DialogMicroApplyListBinding.class, this, (l) null, 4, (k) null);
    private final f m = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: r7.l
        public final Object invoke() {
            return MicroApplyListDialog.J5();
        }
    });
    private long o = -1;
    private int p = -1;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final MicroApplyListDialog a() {
            return new MicroApplyListDialog();
        }

        private a() {
        }
    }

    public static final MicroApplyListAdapter J5() {
        return new MicroApplyListAdapter();
    }

    private final void K5(boolean z) {
        this.r = z;
        M5().switchMicro.setImageResource(this.r ? R.mipmap.ic_multi_free_micro_open : R.mipmap.ic_multi_free_micro_close);
        AppCompatTextView appCompatTextView = this.n;
        if (appCompatTextView != null) {
            appCompatTextView.setText(getString(this.r ? R.string.has_no_people_start_link_to_micro : R.string.can_not_link_to_micro));
        }
    }

    private final MicroApplyListAdapter L5() {
        return (MicroApplyListAdapter) this.m.getValue();
    }

    private final DialogMicroApplyListBinding M5() {
        return (DialogMicroApplyListBinding) this.l.g(this, t[0]);
    }

    public static final void N5(MicroApplyListDialog microApplyListDialog, RoomEvent roomEvent) {
        microApplyListDialog.Q5(roomEvent);
    }

    public static final void O5(MicroApplyListDialog microApplyListDialog, View view) {
        microApplyListDialog.dismiss();
    }

    public static final void P5(MicroApplyListDialog microApplyListDialog, View view) {
        microApplyListDialog.K5(!microApplyListDialog.r);
        microApplyListDialog.getMvpPresenter().f(microApplyListDialog.r);
    }

    @Override // com.kiyo.mobile.room.presenter.video.a
    public void N3(boolean z) {
        K5(z);
        if (z) {
            return;
        }
        getMvpPresenter().c();
    }

    public final void Q5(RoomEvent roomEvent) {
        if (roomEvent == null) {
            return;
        }
        int event = roomEvent.getEvent();
        if (event == 6) {
            getMvpPresenter().c();
        } else if (event == 55 || event == 56) {
            w4(roomEvent.getRoomMicroApplyInfo());
        }
    }

    @Override // com.kiyo.mobile.room.presenter.video.a
    public void b4(RoomMicroApplyInfo roomMicroApplyInfo) {
        IMNetEaseManager.get().getChatRoomEventObservable().onNext(new RoomEvent().setEvent(54).setLianMicroAgree(true));
        w4(roomMicroApplyInfo);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpDialogFragment
    public int getRootLayoutId() {
        return R.layout.dialog_micro_apply_list;
    }

    public void initiate() {
        M5().tvNum.setText(getString(R.string.link_to_micro_member_count, new Object[]{0}));
        RecyclerView recyclerView = M5().rvApplyList;
        DefaultItemAnimator itemAnimator = recyclerView.getItemAnimator();
        DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
        if (defaultItemAnimator != null) {
            defaultItemAnimator.setSupportsChangeAnimations(false);
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this.d));
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(L5());
        L5().setEmptyView(R.layout.layout_empty_micro_apply_list, M5().rvApplyList);
        this.n = L5().getEmptyView().findViewById(R.id.tv_micro_apply_default);
        K5(AvRoomDataManager.get().getIsCanConnectMic());
        getMvpPresenter().c();
        IMNetEaseManager.get().subscribeChatRoomEventObservable(new ih.g() { // from class: r7.i
            public final void accept(Object obj) {
                MicroApplyListDialog.N5(this.a, (RoomEvent) obj);
            }
        }, this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpDialogFragment
    public void onDestroyView() {
        L5().setOnItemChildClickListener((BaseQuickAdapter.OnItemChildClickListener) null);
        super.onDestroyView();
    }

    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        MicroApplyInfo microApplyInfo;
        int i2;
        int micPosition;
        r.h(baseQuickAdapter, "adapter");
        r.h(view, "view");
        List data = L5().getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (microApplyInfo = (MicroApplyInfo) data.get(i)) == null) {
            return;
        }
        int id2 = view.getId();
        if (id2 == R.id.iv_shut_down) {
            i2 = 3;
        } else if (id2 != R.id.tv_accept) {
            i2 = id2 != R.id.tv_reject ? -1 : 2;
        } else {
            i2 = 1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (microApplyInfo.getUid() != this.o || i2 != this.p || jCurrentTimeMillis - this.q >= 500) {
            int itemType = microApplyInfo.getItemType();
            if (itemType == 0) {
                int id3 = view.getId();
                if (id3 == R.id.tv_accept) {
                    FirebaseStatisticManager.onFirebaseEvent("video_room_agree_apply_mic");
                    getMvpPresenter().a(microApplyInfo);
                } else if (id3 == R.id.tv_reject) {
                    FirebaseStatisticManager.onFirebaseEvent("video_room_reject_apply_mic");
                    getMvpPresenter().e(microApplyInfo);
                }
            } else if (itemType == 1 && R.id.iv_shut_down == view.getId() && (micPosition = AvRoomDataManager.get().getMicPosition(microApplyInfo.getUid())) != 999) {
                getMvpPresenter().d(micPosition);
            }
        }
        this.o = microApplyInfo.getUid();
        this.p = i2;
        this.q = jCurrentTimeMillis;
    }

    public void onSetListener() {
        M5().blankClose.setOnClickListener(new View.OnClickListener() { // from class: r7.j
            public final void onClick(View view) {
                MicroApplyListDialog.O5(this.a, view);
            }
        });
        L5().setOnItemChildClickListener(this);
        M5().switchMicro.setOnClickListener(new View.OnClickListener() { // from class: r7.k
            public final void onClick(View view) {
                MicroApplyListDialog.P5(this.a, view);
            }
        });
    }

    @Override // com.kiyo.mobile.room.presenter.video.a
    public void w4(RoomMicroApplyInfo roomMicroApplyInfo) {
        IMNetEaseManager.get().getChatRoomEventObservable().onNext(new RoomEvent().setEvent(57).setRoomMicroApplyInfo(roomMicroApplyInfo));
        if (roomMicroApplyInfo == null) {
            return;
        }
        String string = getString(R.string.link_to_micro_member_count, new Object[]{Integer.valueOf(roomMicroApplyInfo.getTotal())});
        r.g(string, "getString(...)");
        M5().tvNum.setText(string);
        L5().setNewData(roomMicroApplyInfo.getApplyList());
    }
}