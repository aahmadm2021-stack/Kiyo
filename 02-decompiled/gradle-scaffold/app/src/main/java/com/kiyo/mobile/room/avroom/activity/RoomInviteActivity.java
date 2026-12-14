package com.kiyo.mobile.room.avroom.activity;

import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.room.avroom.adapter.func.RoomInviteAdapter;
import com.kiyo.mobile.ui.ban.BanBehaviorDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.bean.BlockInfo;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_core.room.presenter.RoomInvitePresenter;
import com.tongdaxing.xchat_core.room.view.IRoomInviteView;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.util.List;
import lf.b;
import tf.a;

@b(RoomInvitePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: isOwner
 */
public class RoomInviteActivity extends BaseMvpListActivity<RoomInviteAdapter, IRoomInviteView, RoomInvitePresenter> implements IRoomInviteView, RoomInviteAdapter.a {
    private int h;

    public static void w2(FragmentActivity fragmentActivity, int i) {
        Intent intent = new Intent(fragmentActivity, RoomInviteActivity.class);
        intent.putExtra("position", i);
        fragmentActivity.startActivity(intent);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void Q1() {
        ((RoomInviteAdapter) this.a).setOnItemClickListener(this);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void d2(Intent intent) {
        if (intent == null) {
            return;
        }
        this.h = intent.getIntExtra("position", Integer.MIN_VALUE);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void e2() {
        getMvpPresenter().requestChatMemberByPage(0);
    }

    @Override // com.kiyo.mobile.room.avroom.adapter.func.RoomInviteAdapter.a
    public void h0(int i) {
        if (i == 0) {
            showNoData();
        }
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void k2(boolean z) {
        int size = 0;
        if (z) {
            getMvpPresenter().requestChatMemberByPage(0);
            return;
        }
        RoomInvitePresenter mvpPresenter = getMvpPresenter();
        BaseQuickAdapter baseQuickAdapter = this.a;
        if (baseQuickAdapter != null && !a.a(((RoomInviteAdapter) baseQuickAdapter).getData())) {
            size = ((RoomInviteAdapter) this.a).getData().size() + 1;
        }
        mvpPresenter.requestChatMemberByPage(size);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected String l2() {
        return getString(R.string.title_online);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void onDestroy() {
        BaseQuickAdapter baseQuickAdapter = this.a;
        if (baseQuickAdapter != null) {
            ((RoomInviteAdapter) baseQuickAdapter).j();
        }
        super.onDestroy();
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        IMChatRoomMember iMChatRoomMember;
        if (m1() || (iMChatRoomMember = (IMChatRoomMember) ((RoomInviteAdapter) this.a).getData().get(i)) == null) {
            return;
        }
        BlockInfo blockUpMicInfo = iMChatRoomMember.getBlockUpMicInfo();
        boolean zIsOwner = AvRoomDataManager.get().isOwner(iMChatRoomMember.getAccount());
        if (blockUpMicInfo != null) {
            showDialogFragment(BanBehaviorDialog.T5(zIsOwner, blockUpMicInfo));
        } else {
            CoreManager.notifyClients(IRoomCoreClient.class, "onInviteUserUpMic", new Object[]{Boolean.valueOf(zIsOwner), Integer.valueOf(this.h), iMChatRoomMember.getAccount()});
            finish();
        }
    }

    public void onRequestMemberListResult(List list) {
        r1(list, getString(R.string.invite_mic_no_people));
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public RoomInviteAdapter J1() {
        RoomInviteAdapter roomInviteAdapter = new RoomInviteAdapter();
        roomInviteAdapter.k(this);
        return roomInviteAdapter;
    }
}