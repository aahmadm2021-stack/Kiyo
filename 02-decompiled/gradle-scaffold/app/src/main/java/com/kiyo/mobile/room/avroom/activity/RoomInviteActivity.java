package com.kiyo.mobile.room.avroom.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.activity.ComponentActivity;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.room.avroom.adapter.func.RoomInviteAdapter;
import com.kiyo.mobile.room.model.RoomModel;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.room.presenter.RoomInvitePresenter;
import e9.b;
import f9.a;
import java.util.List;
import m9.a;
import v9.a;
import v9.d;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpListActivity<Lcom/kiyo/mobile/room/avroom/adapter/func/RoomInviteAdapter;Lcom/tongdaxing/xchat_core/room/view/IRoomInviteView;Lcom/tongdaxing/xchat_core/room/presenter/RoomInvitePresenter;>;Lcom/tongdaxing/xchat_core/room/view/IRoomInviteView;Lcom/kiyo/mobile/room/avroom/adapter/func/RoomInviteAdapter$a;
@b("Lcom/tongdaxing/xchat_core/room/presenter/RoomInvitePresenter;")
public class RoomInviteActivity extends com.kiyo.mobile.base.activity.BaseMvpListActivity implements com.tongdaxing.xchat_core.room.view.IRoomInviteView, com.kiyo.mobile.room.avroom.adapter.func.RoomInviteAdapter$a {
    private int h;

    public RoomInviteActivity() {
        super();
    }

    public static void f2(androidx.fragment.app.FragmentActivity p0, int p1) {
        Intent v0 = new Intent(p0, RoomInviteActivity.class);
        v0.putExtra("position", p1);
        p0.startActivityForResult(v0, 200);
    }

    protected com.chad.library.adapter.base.BaseQuickAdapter E1() {
        RoomInviteAdapter v0 = this.d2();
        return v0;
    }

    protected void H1() {
        ((RoomInviteAdapter) this.a).setOnItemClickListener(this);
    }

    protected void M1(android.content.Intent p0) {
        if (p0 == 0) {
            return;
        }
        int p0 = p0.getIntExtra("position", -2147483648);
        this.h = p0;
    }

    protected void N1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((RoomInvitePresenter) v0).requestChatMemberByPage(0);
    }

    public void P(int p0) {
        if (p0 == 0) {
            this.showNoData();
        }
    }

    protected void P1(boolean p0) {
        if (p0 != 0) {
            AbstractMvpPresenter p0 = this.getMvpPresenter();
            ((RoomInvitePresenter) p0).requestChatMemberByPage(0);
        } else {
            AbstractMvpPresenter p0 = this.getMvpPresenter();
            if (this.a != 0) {
                List v1 = ((RoomInviteAdapter) this.a).getData();
                boolean v1 = a.a(v1);
                if (v1 != 0) {
                } else {
                    List v0 = ((RoomInviteAdapter) this.a).getData();
                    int v0 = v0.size();
                }
            }
            ((RoomInvitePresenter) p0).requestChatMemberByPage((v0 + 1));
        }
    }

    protected String Q1() {
        String v0 = this.getString(R.string.title_online);
        return v0;
    }

    protected com.kiyo.mobile.room.avroom.adapter.func.RoomInviteAdapter d2() {
        RoomInviteAdapter v0 = new RoomInviteAdapter();
        v0.k(this);
        return v0;
    }

    protected void onDestroy() {
        if (this.a != 0) {
            ((RoomInviteAdapter) this.a).j();
        }
        this.onDestroy();
    }

    public void onGetVideoRoomMembersListResult(java.util.List p0, int p1) {
        a.a(this, p0, p1);
    }

    public void onInviteUserUpMicroStateChanged(com.tongdaxing.xchat_core.bean.IMChatRoomMember p0, int p1) {
        d.a(this, p0, p1);
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean p0 = this.p1();
        if (p0 != 0) {
            return;
        }
        List p0 = ((RoomInviteAdapter) this.a).getData();
        Object p0 = p0.get(p2);
        if (((IMChatRoomMember) p0) == 0) {
            return;
        }
        AvRoomDataManager p1 = AvRoomDataManager.get();
        String p2 = ((IMChatRoomMember) p0).getAccount();
        boolean p1 = p1.isOwner(p2);
        if (p1 != 0) {
            AvRoomDataManager p0 = AvRoomDataManager.get();
            RoomInfo p0 = p0.getCurrentRoomInfo();
            StringBuilder p1 = new StringBuilder();
            p1.append("RoomInviteActivity do operateUpMicro -- micPosition : ");
            p1.append(this.h);
            p1.append(" ; roomType : ");
            if (p0 == 0) {
            } else {
                int v0 = p0.getRoomType();
            }
            p1.append(v0);
            p1.append(" ; roomId : ");
            if (p0 == 0) {
            } else {
                long v0 = p0.getRoomId();
            }
            p1.append(v0, v1);
            String p0 = p1.toString();
            LogUtil.i("room_log ---> IM", p0);
            RoomModel p0 = new RoomModel();
            p0.Q(this.h, 0, 0);
        } else {
            IMNetEaseManager p1 = IMNetEaseManager.get();
            String p0 = p0.getAccount();
            long v0 = Long.parseLong(p0);
            p1.inviteMicroPhoneBySdk(v0, v1, this.h);
        }
        this.finish();
    }

    public void onRequestMemberListResult(java.util.List p0) {
        String v0 = this.getString(R.string.invite_mic_no_people);
        this.r1(p0, v0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

}