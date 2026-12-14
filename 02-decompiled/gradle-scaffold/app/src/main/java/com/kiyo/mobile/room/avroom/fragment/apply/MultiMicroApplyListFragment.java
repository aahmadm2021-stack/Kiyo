package com.kiyo.mobile.room.avroom.fragment.apply;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.room.avroom.adapter.multi.MultiMicroApplyAdapter;
import com.kiyo.mobile.room.avroom.fragment.apply.MultiMicroApplyListFragment;
import com.kiyo.mobile.room.presenter.applyMicro.RoomApplyMicroPresenter;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.bean.room.MicroApplyInfo;
import com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import ih.g;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.q;
import lf.b;

@b(RoomApplyMicroPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience
 * Domain Role Signals: MultiMicroApplyAdapter, MultiMicroApplyListFragment, multiMicroApplyListFragment
 */
public final class MultiMicroApplyListFragment extends BaseMvpListFragment<MultiMicroApplyAdapter, com.kiyo.mobile.room.presenter.applyMicro.a, RoomApplyMicroPresenter> implements com.kiyo.mobile.room.presenter.applyMicro.a, BaseQuickAdapter.OnItemChildClickListener {
    public static final a j = new a(null);
    private long g = -1;
    private int h = -1;
    private long i;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final MultiMicroApplyListFragment a() {
            return new MultiMicroApplyListFragment();
        }

        private a() {
        }
    }

    public static final void c6(MultiMicroApplyListFragment multiMicroApplyListFragment, RoomEvent roomEvent) {
        multiMicroApplyListFragment.e6(roomEvent);
    }

    private final void d6(MicroApplyInfo microApplyInfo, int i, boolean z) {
        if (!z || AvRoomDataManager.get().isHaveEmptyMicroOnMultiVideoRoom()) {
            getMvpPresenter().d(microApplyInfo, i, z);
        } else {
            toast(getString(R.string.no_empty_mic));
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void O5() {
        ((MultiMicroApplyAdapter) this.c).setOnItemChildClickListener(this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void P5() {
        getMvpPresenter().c(K5());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void R5() {
        IMNetEaseManager.get().subscribeChatRoomEventObservable(new g() { // from class: c8.a
            public final void accept(Object obj) {
                MultiMicroApplyListFragment.c6(this.a, (RoomEvent) obj);
            }
        }, this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void U5() {
        getMvpPresenter().c(K5());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void V5() {
        getMvpPresenter().c(K5());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public MultiMicroApplyAdapter N5() {
        return new MultiMicroApplyAdapter(2);
    }

    public final void e6(RoomEvent roomEvent) {
        if (roomEvent == null) {
            return;
        }
        int event = roomEvent.getEvent();
        if (event == 9) {
            X5(1);
            getMvpPresenter().c(K5());
        } else if (event == 55 || event == 56) {
            s5(roomEvent.getRoomMicroApplyInfo().getApplyList());
        }
    }

    @Override // com.kiyo.mobile.room.presenter.applyMicro.a
    public void f3(int i) {
        ((MultiMicroApplyAdapter) this.c).h(i);
        List data = ((MultiMicroApplyAdapter) this.c).getData();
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

    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        MicroApplyInfo microApplyInfo;
        int i2;
        if (S5()) {
            return;
        }
        List data = ((MultiMicroApplyAdapter) this.c).getData();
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
        if (microApplyInfo.getUid() != this.g || i2 != this.h || jCurrentTimeMillis - this.i >= 500) {
            Integer numValueOf2 = view != null ? Integer.valueOf(view.getId()) : null;
            if (numValueOf2 != null && numValueOf2.intValue() == R.id.tv_connect) {
                d6(microApplyInfo, i, true);
            } else if (numValueOf2 != null && numValueOf2.intValue() == R.id.tv_reject) {
                d6(microApplyInfo, i, false);
            }
        }
        this.g = microApplyInfo.getUid();
        this.h = i2;
        this.i = jCurrentTimeMillis;
    }

    @Override // com.kiyo.mobile.room.presenter.applyMicro.a
    public void s5(List list) {
        H5(list, getString(R.string.no_people_apply_connect), R.mipmap.ic_multi_video_no_people_apply);
    }
}