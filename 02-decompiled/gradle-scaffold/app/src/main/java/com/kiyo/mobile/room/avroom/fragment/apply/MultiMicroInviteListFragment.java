package com.kiyo.mobile.room.avroom.fragment.apply;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.room.avroom.adapter.multi.MultiRoomInviteAdapter;
import com.kiyo.mobile.room.avroom.fragment.apply.MultiMicroInviteListFragment;
import com.kiyo.mobile.ui.ban.BanBehaviorDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.bean.BlockInfo;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.room.presenter.RoomInvitePresenter;
import com.tongdaxing.xchat_core.room.view.IRoomInviteView;
import ih.g;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;

@b(RoomInvitePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 */
public final class MultiMicroInviteListFragment extends BaseMvpListFragment<MultiRoomInviteAdapter, IRoomInviteView, RoomInvitePresenter> implements IRoomInviteView, BaseQuickAdapter.OnItemChildClickListener {
    public static final a h = new a(null);
    private int g = -2;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public static /* synthetic */ MultiMicroInviteListFragment b(a aVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = -2;
            }
            return aVar.a(i);
        }

        public final MultiMicroInviteListFragment a(int i) {
            MultiMicroInviteListFragment multiMicroInviteListFragment = new MultiMicroInviteListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("INVITE_MICRO_POSITION", i);
            multiMicroInviteListFragment.setArguments(bundle);
            return multiMicroInviteListFragment;
        }

        private a() {
        }
    }

    public static final void c6(MultiMicroInviteListFragment multiMicroInviteListFragment, RoomEvent roomEvent) {
        multiMicroInviteListFragment.e6(roomEvent);
    }

    private final void d6(IMChatRoomMember iMChatRoomMember, int i) {
        BlockInfo blockUpMicInfo = iMChatRoomMember.getBlockUpMicInfo();
        if (blockUpMicInfo != null) {
            showDialogFragment((DialogFragment) BanBehaviorDialog.f.a(false, blockUpMicInfo));
            return;
        }
        if (AvRoomDataManager.get().isOnMic(iMChatRoomMember.getAccount())) {
            toast(getString(R.string.user_already_on_micro));
            return;
        }
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo != null) {
            if (this.g != -2 && AvRoomDataManager.get().isHaveMemberOnMultiVideoRoomMicroPosition(this.g)) {
                getMvpPresenter().notifyUserOperator(iMChatRoomMember, this.g, currentRoomInfo, i);
                return;
            }
            Number numberValueOf = Integer.valueOf(AvRoomDataManager.get().findMultiMicroFreePosition());
            if (numberValueOf.intValue() == Integer.MIN_VALUE) {
                numberValueOf = null;
            }
            if (numberValueOf == null) {
                toast(getString(R.string.no_empty_mic));
            } else {
                getMvpPresenter().notifyUserOperator(iMChatRoomMember, numberValueOf.intValue(), currentRoomInfo, i);
            }
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void O5() {
        ((MultiRoomInviteAdapter) this.c).setOnItemChildClickListener(this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void R5() {
        IMNetEaseManager.get().subscribeChatRoomEventObservable(new g() { // from class: c8.b
            public final void accept(Object obj) {
                MultiMicroInviteListFragment.c6(this.a, (RoomEvent) obj);
            }
        }, this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void W5(boolean z) {
        int size = 0;
        if (z) {
            getMvpPresenter().requestChatMemberByPage(0);
            return;
        }
        RoomInvitePresenter mvpPresenter = getMvpPresenter();
        BaseQuickAdapter baseQuickAdapter = this.c;
        if (baseQuickAdapter != null && !tf.a.a(((MultiRoomInviteAdapter) baseQuickAdapter).getData())) {
            size = ((MultiRoomInviteAdapter) this.c).getData().size() + 1;
        }
        mvpPresenter.requestChatMemberByPage(size);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public MultiRoomInviteAdapter N5() {
        return new MultiRoomInviteAdapter();
    }

    public final void e6(RoomEvent roomEvent) {
        if (roomEvent == null) {
            return;
        }
        int event = roomEvent.getEvent();
        if (event == 6 || event == 9) {
            MultiRoomInviteAdapter multiRoomInviteAdapter = (MultiRoomInviteAdapter) this.c;
            if (multiRoomInviteAdapter != null) {
                RoomQueueInfo roomQueueMemberInfoByMicPosition = AvRoomDataManager.get().getRoomQueueMemberInfoByMicPosition(roomEvent.getMicPosition());
                multiRoomInviteAdapter.g(roomQueueMemberInfoByMicPosition != null ? roomQueueMemberInfoByMicPosition.mChatRoomMember : null);
            }
            W5(true);
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        Bundle arguments = getArguments();
        this.g = arguments != null ? arguments.getInt("INVITE_MICRO_POSITION", -2) : -2;
    }

    public void onInviteUserUpMicroStateChanged(IMChatRoomMember iMChatRoomMember, int i) {
        r.h(iMChatRoomMember, "imChatRoomMember");
        MultiRoomInviteAdapter multiRoomInviteAdapter = (MultiRoomInviteAdapter) this.c;
        if (multiRoomInviteAdapter != null) {
            multiRoomInviteAdapter.j(iMChatRoomMember, i);
        }
    }

    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        IMChatRoomMember iMChatRoomMember;
        if (S5()) {
            return;
        }
        List data = ((MultiRoomInviteAdapter) this.c).getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (iMChatRoomMember = (IMChatRoomMember) data.get(i)) == null) {
            return;
        }
        d6(iMChatRoomMember, i);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        getMvpPresenter().requestChatMemberByPage(0);
    }

    public void onRequestMemberListResult(List list) {
        G5(list, getString(R.string.invite_mic_no_people));
    }
}