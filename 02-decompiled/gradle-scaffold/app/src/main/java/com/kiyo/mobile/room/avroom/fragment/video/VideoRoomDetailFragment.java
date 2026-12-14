package com.kiyo.mobile.room.avroom.fragment.video;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import b9.e;
import c9.y;
import com.juxiao.androidx.widget.DrawableTextView;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.room.avroom.activity.RoomFinishedActivity;
import com.kiyo.mobile.room.avroom.activity.VideoRoomMasterFinishedActivity;
import com.kiyo.mobile.room.avroom.dialog.check.LiveCheckWarnDialog;
import com.kiyo.mobile.room.avroom.dialog.contribute.RoomContributeListDialog;
import com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment;
import com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment;
import com.kiyo.mobile.room.avroom.widget.link.MicroUserInfoView;
import com.kiyo.mobile.room.avroom.widget.micro.VideoMicroView;
import com.kiyo.mobile.room.avroom.widget.micro.i1;
import com.kiyo.mobile.room.avroom.widget.online.VideoOnlineMembersView;
import com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView;
import com.kiyo.mobile.room.dialog.UserInfoDialog;
import com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.video.c;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.BlockInfo;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.room.HourCharmRankInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.attention.IRoomAttentionCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import kotlin.jvm.internal.r;
import of.h;
import t7.b;
import vf.g;
import x8.n;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Moderator / Ban / Blacklist Control
 * Detected Roles: Self / Owner View, Video Live Room (Camera / Stream), Host / Room Owner vs Audience, Room Moderator / Banned / Blacklisted
 * Self / Owner View Signals: getCurrentUserId
 * Domain Role Signals: isRoomOwner, LiveCheckWarnDialog, liveCheckWarnDialogA
 * Key Role Branches:
 *   - L411 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner() || (roomInfoT = getMvpPresenter().T()) == null || (cor
 */

public abstract class VideoRoomDetailFragment extends BaseRoomDetailFragment<c, VideoRoomDetailPresenter> implements c, n, e, b, y {
    private LiveCheckWarnDialog n;

    public static final class a implements ja.b {
        final /* synthetic */ RoomEvent b;

        a(RoomEvent roomEvent) {
            this.b = roomEvent;
        }

        @Override // ja.b
        public void onClick() {
            VideoRoomDetailFragment videoRoomDetailFragment = VideoRoomDetailFragment.this;
            String roomId = this.b.getRoomId();
            long j = roomId != null ? Long.parseLong(roomId) : 0L;
            String account = this.b.getAccount();
            videoRoomDetailFragment.q8(j, account != null ? Long.parseLong(account) : 0L, "");
        }
    }

    public static final void A8(VideoRoomDetailFragment videoRoomDetailFragment, View view) {
        videoRoomDetailFragment.T7();
    }

    public static final void B8(VideoRoomDetailFragment videoRoomDetailFragment, View view) {
        videoRoomDetailFragment.R7();
    }

    private final void C8(RoomEvent roomEvent) {
        IMChatRoomMember imChatRoomMember = roomEvent.getChatRoomMessage().getImChatRoomMember();
        if (imChatRoomMember == null) {
            return;
        }
        VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
        String account = imChatRoomMember.getAccount();
        r.g(account, "getAccount(...)");
        if (mvpPresenter.w0(Long.parseLong(account))) {
            I8();
        }
    }

    public static final void D8(VideoRoomDetailFragment videoRoomDetailFragment, RoomEvent roomEvent) {
        String roomId = roomEvent.getRoomId();
        long j = roomId != null ? Long.parseLong(roomId) : 0L;
        String account = roomEvent.getAccount();
        videoRoomDetailFragment.q8(j, account != null ? Long.parseLong(account) : 0L, "");
    }

    public static final void E8(VideoRoomDetailFragment videoRoomDetailFragment, RoomEvent roomEvent) {
        String roomId = roomEvent.getRoomId();
        long j = roomId != null ? Long.parseLong(roomId) : 0L;
        String account = roomEvent.getAccount();
        videoRoomDetailFragment.q8(j, account != null ? Long.parseLong(account) : 0L, "");
    }

    private final void F8(String str) {
        if (str == null || str.length() == 0 || this.c == 7) {
            x8().setImageDrawable((Drawable) null);
            x8().setVisibility(8);
        } else {
            h.t(x8(), str);
            x8().setVisibility(0);
        }
    }

    private final void G8(RoomInfo roomInfo) {
        v8().setText(roomInfo != null ? roomInfo.getReceiveSumStr() : null);
    }

    private final void H8(RoomInfo roomInfo) {
        int rank;
        HourCharmRankInfo hourCharmRank = roomInfo.getHourCharmRank();
        String strValueOf = "50+";
        if (hourCharmRank != null && (rank = hourCharmRank.getRank()) <= 50 && rank >= 0) {
            strValueOf = rank > 1 ? String.valueOf(rank) : "1";
        }
        r8().setText(strValueOf);
    }

    private final void o8(RoomInfo roomInfo) {
        F8(roomInfo.getAnchorMissionLvInRoomIcon());
        s8().D();
        H8(roomInfo);
        t8().i(roomInfo);
        G8(getMvpPresenter().T());
        z7(-2);
    }

    public final void q8(long j, long j2, String str) {
        VideoRoomMasterFinishedActivity.a aVar = VideoRoomMasterFinishedActivity.b;
        Context context = this.mContext;
        r.g(context, "mContext");
        aVar.a(context, j, j2, str);
        finish();
    }

    public static final void y8(VideoRoomDetailFragment videoRoomDetailFragment, View view) {
        videoRoomDetailFragment.K7();
    }

    public static final void z8(VideoRoomDetailFragment videoRoomDetailFragment, View view) {
        videoRoomDetailFragment.H7();
    }

    public void I8() {
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        if (roomInfo == null) {
            Log.e(((AbstractMvpFragment) this).TAG, "showFinishRoomView: roomInfo is null");
            return;
        }
        LogUtil.i("room_log ---> IM", "exit room -- showFinishRoomView exit room");
        RoomFinishedActivity.a aVar = RoomFinishedActivity.f;
        Context context = this.mContext;
        r.g(context, "mContext");
        aVar.a(context, roomInfo.getUid(), roomInfo.getType());
        getMvpPresenter().Q(null);
        finish();
    }

    @Override // x8.n
    public void J1() {
        W7();
    }

    @Override // x8.n
    public void J3() {
        RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null) {
            return;
        }
        b8(roomInfoT.getUid());
    }

    protected final void J8(IMChatRoomMember iMChatRoomMember) {
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        if (roomInfo == null || iMChatRoomMember == null) {
            return;
        }
        showDialogFragment((DialogFragment) RoomContributeListDialog.r.a(String.valueOf(roomInfo.getRoomId()), iMChatRoomMember.getAccount()));
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void L7(long j, String str) {
        r.h(str, "avater");
        z6().B0(j, str);
        z6().N(this);
        z6().C0();
    }

    @Override // c9.y
    public void M0(IMChatRoomMember iMChatRoomMember, boolean z) {
        r.h(iMChatRoomMember, "chatRoomMember");
        UserInfoDialog userInfoDialogB = UserInfoDialog.q.b(iMChatRoomMember.getLongAccount(), z);
        userInfoDialogB.m6(this);
        showDialogFragment((DialogFragment) userInfoDialogB);
    }

    @Override // t7.b
    public void R() {
        this.n = null;
    }

    @Override // com.kiyo.mobile.room.avroom.other.n
    public void c0(int i) {
        LogUtil.i("room_log ---> POLL", "OnMicroItemClickListener onDownMicBtnClick --> CURRENT : " + getMvpPresenter().getCurrentUserId());
        getMvpPresenter().L0(i);
    }

    @Override // com.kiyo.mobile.room.avroom.other.n
    public void g3(int i, IMChatRoomMember iMChatRoomMember) {
        if (iMChatRoomMember == null) {
            return;
        }
        String account = iMChatRoomMember.getAccount();
        r.g(account, "getAccount(...)");
        b8(Integer.parseInt(account));
    }

    @Override // com.kiyo.mobile.room.avroom.other.n
    public void k4(int i) {
        IMChatRoomMember iMChatRoomMember;
        RoomQueueInfo roomQueueMemberInfoByMicPosition = AvRoomDataManager.get().getRoomQueueMemberInfoByMicPosition(i);
        if ((roomQueueMemberInfoByMicPosition != null ? roomQueueMemberInfoByMicPosition.mRoomMicInfo : null) == null || (iMChatRoomMember = roomQueueMemberInfoByMicPosition.mChatRoomMember) == null) {
            return;
        }
        r.e(iMChatRoomMember);
        String account = iMChatRoomMember.getAccount();
        r.g(account, "getAccount(...)");
        b8(Integer.parseInt(account));
    }

    @Override // b9.e
    public void m0(IMChatRoomMember iMChatRoomMember) {
        P7(iMChatRoomMember);
    }

    @Override // x8.n
    public void m4() {
        RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null) {
            return;
        }
        if (s8().getAttentionState()) {
            IRoomAttentionCore core = CoreManager.getCore(IRoomAttentionCore.class);
            if (core != null) {
                core.deleteRoomAttention(roomInfoT.getRoomId());
                return;
            }
            return;
        }
        FirebaseStatisticManager.onFirebaseEvent("room_click_follow");
        IRoomAttentionCore core2 = CoreManager.getCore(IRoomAttentionCore.class);
        if (core2 != null) {
            core2.roomAttention(roomInfoT.getRoomId());
        }
    }

    @Override // t7.b
    public void n1() {
        getMvpPresenter().u1();
        p8();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void onSetListener() {
        super.onSetListener();
        s8().C(this);
        RecycledImageView recycledImageViewW8 = w8();
        if (recycledImageViewW8 != null) {
            recycledImageViewW8.setOnClickListener(new View.OnClickListener() { // from class: j8.b
                public final void onClick(View view) {
                    VideoRoomDetailFragment.y8(this.a, view);
                }
            });
        }
        x8().setOnClickListener(new View.OnClickListener() { // from class: j8.c
            public final void onClick(View view) {
                VideoRoomDetailFragment.z8(this.a, view);
            }
        });
        PkPageDetailView pkPageDetailViewU8 = u8();
        if (pkPageDetailViewU8 != null) {
            pkPageDetailViewU8.E(this);
        }
        r8().setOnClickListener(new View.OnClickListener() { // from class: j8.d
            public final void onClick(View view) {
                VideoRoomDetailFragment.A8(this.a, view);
            }
        });
        t8().h(this);
        v8().setOnClickListener(new View.OnClickListener() { // from class: j8.e
            public final void onClick(View view) {
                VideoRoomDetailFragment.B8(this.a, view);
            }
        });
    }

    protected final void p8() {
        String avatar;
        long j;
        long j2;
        RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT != null) {
            long roomId = roomInfoT.getRoomId();
            long uid = roomInfoT.getUid();
            avatar = roomInfoT.getAvatar();
            j2 = uid;
            j = roomId;
        } else {
            avatar = "";
            j = 0;
            j2 = 0;
        }
        String str = avatar;
        getMvpPresenter().Q(null);
        if (j <= 0 || j2 <= 0) {
            finish();
        } else {
            q8(j, j2, str);
        }
    }

    protected abstract DrawableTextView r8();

    protected abstract MicroUserInfoView s8();

    protected abstract VideoOnlineMembersView t8();

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void u7(RoomInfo roomInfo) {
        r.h(roomInfo, "roomInfo");
        super.u7(roomInfo);
        o8(roomInfo);
    }

    protected PkPageDetailView u8() {
        return null;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void v7(final RoomEvent roomEvent) {
        r.h(roomEvent, "roomEvent");
        if (getMvpPresenter() != null) {
            int event = roomEvent.getEvent();
            if (event == 2) {
                BlockInfo blockInfo = roomEvent.getBlockInfo();
                if (blockInfo != null) {
                    Z4(true, blockInfo, new a(roomEvent));
                } else {
                    getDialogManager().A(roomEvent.getReason_msg(), new g.d() { // from class: j8.f
                        public final void a() {
                            VideoRoomDetailFragment.E8(this.a, roomEvent);
                        }
                    });
                }
            } else if (event == 4 || event == 6) {
                getMvpPresenter().W0(false);
                D1();
            } else if (event == 10) {
                s8().D();
                F8(roomEvent.getRoomInfo().getAnchorMissionLvInRoomIcon());
            } else if (event == 35) {
                C8(roomEvent);
            } else if (event == 115) {
                RoomInfo roomInfo = roomEvent.getRoomInfo();
                r.g(roomInfo, "getRoomInfo(...)");
                H8(roomInfo);
            } else if (event != 125) {
                switch (event) {
                    case 64:
                        getDialogManager().A(roomEvent.getReason_msg(), new g.d() { // from class: j8.g
                            public final void a() {
                                VideoRoomDetailFragment.D8(this.a, roomEvent);
                            }
                        });
                        break;
                    case 65:
                        v8().setText(roomEvent.getReceiveSumStr());
                        break;
                    case 66:
                        if (I6() instanceof VideoMicroView) {
                            i1 i1VarI6 = I6();
                            r.f(i1VarI6, "null cannot be cast to non-null type com.kiyo.mobile.room.avroom.widget.micro.VideoMicroView");
                            Bundle renderBundle = roomEvent.getRenderBundle();
                            r.g(renderBundle, "getRenderBundle(...)");
                            ((VideoMicroView) i1VarI6).x(renderBundle);
                        }
                        break;
                }
            } else if (AvRoomDataManager.get().isRoomOwner() && this.n == null) {
                LiveCheckWarnDialog liveCheckWarnDialogA = LiveCheckWarnDialog.f.a();
                this.n = liveCheckWarnDialogA;
                r.e(liveCheckWarnDialogA);
                liveCheckWarnDialogA.S5(this);
                showDialogFragment((DialogFragment) this.n);
            }
        }
        super.v7(roomEvent);
    }

    protected abstract DrawableTextView v8();

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void w7() {
        RoomInfo roomInfoT;
        IRoomAttentionCore core;
        if (AvRoomDataManager.get().isRoomOwner() || (roomInfoT = getMvpPresenter().T()) == null || (core = CoreManager.getCore(IRoomAttentionCore.class)) == null) { // [ROLE: Host / Master / Slave]
            return;
        }
        core.checkAttention(roomInfoT.getRoomId());
    }

    protected RecycledImageView w8() {
        return null;
    }

    protected abstract RecycledImageView x8();
}