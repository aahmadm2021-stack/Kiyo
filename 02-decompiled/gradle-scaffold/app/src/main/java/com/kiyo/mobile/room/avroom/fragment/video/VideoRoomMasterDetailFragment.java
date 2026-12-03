package com.kiyo.mobile.room.avroom.fragment.video;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import androidx.fragment.app.Fragment;
import com.juxiao.library_utils.DisplayUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.kiyo.mobile.room.audio.widget.MusicPlayerView;
import com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog;
import com.kiyo.mobile.room.avroom.dialog.exit.VideoRoomMasterExitDialog;
import com.kiyo.mobile.room.avroom.dialog.foreground.RoomMasterBackgroundDialog;
import com.kiyo.mobile.room.avroom.dialog.paid.PaidLiveDetailDialog;
import com.kiyo.mobile.room.avroom.dialog.paid.PaidLiveListDetailDialog;
import com.kiyo.mobile.room.avroom.dialog.paid.PaidLivePrepareDialog;
import com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment;
import com.kiyo.mobile.room.avroom.widget.bottom.VideoMasterBottomView;
import com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog;
import com.kiyo.mobile.room.avroom.widget.dialog.RoomFunctionDialog;
import com.kiyo.mobile.room.avroom.widget.link.MicContainerView;
import com.kiyo.mobile.room.avroom.widget.micro.VideoMicroView;
import com.kiyo.mobile.room.avroom.widget.micro.c0;
import com.kiyo.mobile.room.avroom.widget.pk.PkConnectWaitView;
import com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView;
import com.kiyo.mobile.room.avroom.widget.room.RoomTicketsDetailView;
import com.kiyo.mobile.room.dialog.pk.PkInviteRejectDialog;
import com.kiyo.mobile.room.dialog.pk.PkInviteWaitDialog;
import com.kiyo.mobile.room.dialog.pk.PkInvitedInfoDialog;
import com.kiyo.mobile.room.dialog.pk.PkMatchingDialog;
import com.kiyo.mobile.room.dialog.pk.PkPrepareConnectDialog;
import com.kiyo.mobile.room.dialog.pk.PkPrepareRuleDialog;
import com.kiyo.mobile.room.dialog.pk.PkPreparedStartDialog;
import com.kiyo.mobile.room.dialog.pk.PkPreparedStartFriendDialog;
import com.kiyo.mobile.room.dialog.pk.PkPreparedStartSearchDialog;
import com.kiyo.mobile.room.gift.widget.GiftPagerSelector;
import com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity;
import com.kiyo.mobile.ui.widget.dialog.MicroApplyListDialog;
import com.tongdaxing.erban.databinding.FragmentVideoMasterRoomDetailBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_core.bean.gift.IGiftCore;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionBean;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo;
import com.tongdaxing.xchat_core.bean.room.RoomTicketInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.sticker.StickerGiftManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import e9.b;
import kotlin.jvm.internal.t;
import r6.g;
import r6.h;
import r6.i;
import r6.j;
import r6.k;
import r6.l;
import r6.m;
import r6.n;

// Source file: SourceFile
@b("Lcom/kiyo/mobile/room/presenter/video/VideoRoomDetailPresenter;")
public final class VideoRoomMasterDetailFragment extends com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment implements com.kiyo.mobile.room.dialog.pk.a, com.kiyo.mobile.room.avroom.widget.pk.h, com.kiyo.mobile.room.avroom.widget.pk.a, com.kiyo.mobile.room.dialog.pk.b, com.kiyo.mobile.room.avroom.widget.micro.d0, g6.d, m6.d, m6.h {
    public static final com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterDetailFragment$a w;
    private boolean p;
    private com.tongdaxing.erban.databinding.FragmentVideoMasterRoomDetailBinding q;
    private com.kiyo.mobile.room.dialog.pk.PkInviteWaitDialog r;
    private com.kiyo.mobile.room.dialog.pk.PkPreparedStartDialog s;
    private Runnable t;
    private com.kiyo.mobile.room.dialog.pk.PkPrepareConnectDialog u;
    private com.kiyo.mobile.room.avroom.dialog.foreground.RoomMasterBackgroundDialog v;

    static {
        VideoRoomMasterDetailFragment$a v0 = new VideoRoomMasterDetailFragment$a(0);
        VideoRoomMasterDetailFragment.w = v0;
    }

    public VideoRoomMasterDetailFragment() {
        super();
        g v0 = new g(this);
        this.t = v0;
    }

    private static final void D7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterDetailFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.V7();
    }

    private static final void E7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterDetailFragment p0, com.tongdaxing.xchat_core.bean.gift.GiftInfo p1, com.tongdaxing.xchat_core.bean.room.RoomInfo p2) {
        t.f(p0, "this$0");
        t.f(p1, "$giftInfo");
        t.f(p2, "$currRoomInfo");
        i v0 = p0.getDialogManager();
        v0.y();
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        int p1 = p1.getGiftId();
        ((VideoRoomDetailPresenter) p0).L0(1, p1, p2);
    }

    private final void F7(android.os.Bundle p0) {
        LogUtil.i("room_log ---> IM", "parseFirstFrameEvent --> START");
        int v0 = p0.getInt("KEY_FRAME_TYPE", 1);
        int v3 = p0.getInt("KEY_RENDER_RESOURCE", 1);
        StringBuilder v4 = new StringBuilder();
        v4.append("parseFirstFrameEvent --> frameType : ");
        v4.append(v0);
        v4.append(" ; renderResource : ");
        v4.append(v3);
        String v4 = v4.toString();
        LogUtil.i("room_log ---> IM", v4);
        if (v0 == 2) {
            if (v3 == 2) {
                long v3 = p0.getLong("KEY_UID", 0, 2);
                StringBuilder p0 = new StringBuilder();
                p0.append("parseFirstFrameEvent --> uid : ");
                p0.append(v3, 2);
                String p0 = p0.toString();
                LogUtil.i("room_log ---> IM", p0);
                AvRoomDataManager p0 = AvRoomDataManager.get();
                RoomQueueInfo p0 = p0.getRoomQueueMemberInfoByMicPosition(1);
                if (p0 != 0) {
                } else {
                }
                if (0 != 0) {
                    t.c(p0.mChatRoomMember);
                    String p0 = p0.mChatRoomMember.getAccount();
                    String v0 = String.valueOf(v3, 2);
                    boolean p0 = t.a(p0, v0);
                    if (p0 != 0) {
                        LogUtil.i("room_log ---> IM", "parseFirstFrameEvent --> roomPkMatchReady : roomPkMatchReady");
                        AbstractMvpPresenter p0 = this.getMvpPresenter();
                        ((VideoRoomDetailPresenter) p0).k1();
                    }
                }
            }
        }
    }

    private final void G7(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (this.q == 0) {
            t.x("mBinding");
        }
        int p0 = p0.getFeeRoomReceiveSum();
        AbstractMvpPresenter v1 = this.getMvpPresenter();
        boolean v1 = ((VideoRoomDetailPresenter) v1).O0();
        0.rtdView.k(p0, v1);
    }

    private final void H7(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((VideoRoomDetailPresenter) v0).H();
        IBaseCore v1 = CoreManager.getCore(IGiftCore.class);
        int v2 = p0.getGiftId();
        GiftInfo v1 = ((IGiftCore) v1).findGiftInfoById(v2);
        if (v1 != 0) {
            if (v0 == 0) {
            } else {
                v0.setEnterRoomGift(v1);
                int p0 = p0.getStatus();
                v0.setFeeRoomStatus(p0);
                if (this.q == 0) {
                    t.x("mBinding");
                }
                boolean v0 = v0.isOpenFeeRoom();
                0.rtdView.k(0, v0);
            }
        }
    }

    private final void I7() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.isStaredPkState();
        if (v0 == 0) {
            AvRoomDataManager v0 = AvRoomDataManager.get();
            boolean v0 = v0.hasMemberInPk();
            if (v0 != 0) {
                if (this.u != 0) {
                    t.c(this.u);
                    this.u.dismiss();
                    this.u = 0;
                }
                if (this.q == 0) {
                    t.x("mBinding");
                }
                t.e(0.pkConnectWait, "pkConnectWait");
                PkConnectWaitView.r(0.pkConnectWait, 0, 1, 0);
            }
        }
    }

    private static final void J7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterDetailFragment p0) {
        t.f(p0, "this$0");
        i v0 = p0.getDialogManager();
        v0.y();
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        ((VideoRoomDetailPresenter) p0).I0();
    }

    private static final void K7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterDetailFragment p0) {
        t.f(p0, "this$0");
        LogUtil.i("room_log ---> IM", "pkConnectWaitViewDelegateStopPk --> stopCurrentPk : true.");
        i v0 = p0.getDialogManager();
        v0.y();
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        ((VideoRoomDetailPresenter) p0).q1(1);
    }

    private final void L7(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        HomeRoom p0 = p0.getHomeRoom();
        t.e(p0, "getHomeRoom(...)");
        PkInvitedInfoDialog p0 = PkInvitedInfoDialog.j.a(p0);
        p0.f4(this);
        this.showDialogFragment(p0);
        this.y7();
    }

    private final void M7(com.tongdaxing.xchat_core.bean.home.HomeRoom p0) {
        this.x7();
        if (p0 == 0) {
            return;
        }
        PkInviteRejectDialog p0 = PkInviteRejectDialog.e.a(p0);
        this.showDialogFragment(p0);
    }

    private final void N7() {
        PkPreparedStartDialog v0 = PkPreparedStartDialog.q.a();
        this.s = v0;
        t.c(v0);
        v0.v4(this);
        this.showDialogFragment(this.s);
    }

    private final void O7() {
        PkPreparedStartFriendDialog v0 = PkPreparedStartFriendDialog.h.a();
        v0.b4(this);
        this.showDialogFragment(v0);
    }

    private final void P7() {
        PkPrepareRuleDialog v0 = PkPrepareRuleDialog.c.a();
        v0.b4(this);
        this.showDialogFragment(v0);
    }

    private final void Q7() {
        PkPreparedStartSearchDialog v0 = PkPreparedStartSearchDialog.q.a();
        v0.x4(this);
        this.showDialogFragment(v0);
    }

    private final void R7() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((VideoRoomDetailPresenter) v0).H();
        if (v0 == 0) {
            return;
        }
        if (this.q == 0) {
            t.x("mBinding");
        }
        boolean v1 = 0.pkConnectWait.q();
        if (v1 == 0) {
            AvRoomDataManager v1 = AvRoomDataManager.get();
            boolean v1 = v1.isStaredPkState();
            if (v1 != 0) {
            } else {
                boolean v0 = v0.isOpenFeeRoom();
                if (v0 != 0) {
                    this.V7();
                } else {
                    PaidLivePrepareDialog v0 = PaidLivePrepareDialog.p.a();
                    v0.v4(this);
                    this.showDialogFragment(v0);
                }
                return;
            }
        }
        String v0 = this.getString(R.string.current_in_pk_during_can_not_open_ticket);
        this.toast(v0);
    }

    private final void S7(com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo p0) {
        if (p0 != 0) {
            UserInfo v0 = p0.getUserInfo();
            if (v0 == 0) {
            } else {
                if (this.q == 0) {
                    t.x("mBinding");
                }
                n v3 = new n(this);
                0.micContainerView.setOnClickListener(v3);
                if (this.q == 0) {
                    t.x("mBinding");
                } else {
                }
                UserInfo p0 = p0.getUserInfo();
                String p0 = p0.getAvatar();
                this.q.micContainerView.setupMicContainerView(p0);
            }
        }
    }

    private static final void T7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterDetailFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.U7();
    }

    private final void U7() {
        MicroApplyListDialog v0 = MicroApplyListDialog.o.a();
        this.showDialogFragment(v0);
    }

    private final void V7() {
        PaidLiveDetailDialog v0 = PaidLiveDetailDialog.u.a();
        v0.w4(this);
        this.showDialogFragment(v0);
    }

    private final void W7(com.tongdaxing.xchat_core.bean.home.HomeRoom p0) {
        PkInviteWaitDialog p0 = PkInviteWaitDialog.f.a(p0);
        this.r = p0;
        t.c(p0);
        p0.a4(this);
        this.showDialogFragment(this.r);
    }

    private final void Y7() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((VideoRoomDetailPresenter) v0).H();
        if (v0 != 0) {
            boolean v1 = v0.isOpenFeeRoom();
            if (v1 != 0) {
                GiftInfo v1 = v0.getEnterRoomGift();
                if (v1 == 0) {
                } else {
                    i v1 = this.getDialogManager();
                    String v2 = this.getString(R.string.please_confirm_stop_fee_room);
                    m v3 = new m(this, v0);
                    v1.x(v2, 1, v3);
                }
            }
        }
    }

    private static final void Z7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterDetailFragment p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
        t.f(p0, "this$0");
        i v0 = p0.getDialogManager();
        v0.y();
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        GiftInfo v0 = p1.getEnterRoomGift();
        int v0 = v0.getGiftId();
        ((VideoRoomDetailPresenter) p0).L0(0, v0, p1);
    }

    private static final void a8(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterDetailFragment p0) {
        t.f(p0, "this$0");
        LogUtil.i("room_log ---> IM", "exit room -- 用户主动退出房间。");
        p0.S6();
    }

    public static void m7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterDetailFragment p0) {
        VideoRoomMasterDetailFragment.K7(p0);
    }

    public static void n7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterDetailFragment p0, com.tongdaxing.xchat_core.bean.gift.GiftInfo p1, com.tongdaxing.xchat_core.bean.room.RoomInfo p2) {
        VideoRoomMasterDetailFragment.E7(p0, p1, p2);
    }

    public static void o7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterDetailFragment p0) {
        VideoRoomMasterDetailFragment.a8(p0);
    }

    public static void p7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterDetailFragment p0, android.view.View p1) {
        VideoRoomMasterDetailFragment.T7(p0, p1);
    }

    public static void q7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterDetailFragment p0, android.view.View p1) {
        VideoRoomMasterDetailFragment.D7(p0, p1);
    }

    public static void r7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterDetailFragment p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
        VideoRoomMasterDetailFragment.Z7(p0, p1);
    }

    public static void s7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterDetailFragment p0) {
        VideoRoomMasterDetailFragment.J7(p0);
    }

    public static void t7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterDetailFragment p0) {
        VideoRoomMasterDetailFragment.w7(p0);
    }

    private final void u7(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        boolean v0 = p0.isOpenFeeRoom();
        if (v0 != 0) {
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            ((VideoRoomDetailPresenter) v0).U0(p0);
        }
    }

    private final boolean v7(boolean p0, int p1) {
        if (p0 != 0) {
            String p1 = this.getString(p1);
            this.toast(p1);
        }
        return p0;
    }

    private static final void w7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterDetailFragment p0) {
        t.f(p0, "this$0");
        AvRoomDataManager v0 = AvRoomDataManager.get();
        HomeRoom v0 = v0.getStaredPkInviteInfo();
        AvRoomDataManager v1 = AvRoomDataManager.get();
        v1.setStaredPkInviteInfo(0);
        p0.M7(v0);
    }

    private final void x7() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        v0.setStaredPkInviteInfo(0);
        if (this.t != 0) {
            AvRoomDataManager v0 = AvRoomDataManager.get();
            Handler v0 = v0.getDelayHandler();
            t.c(this.t);
            v0.removeCallbacks(this.t);
        }
        this.Q0();
    }

    private final void y7() {
        if (this.s != 0) {
            t.c(this.s);
            this.s.dismiss();
            this.s = 0;
        }
    }

    private final void z7() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((VideoRoomDetailPresenter) v0).E(0);
        this.finish();
    }

    public void A() {
        i v0 = this.getDialogManager();
        v0.y();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((VideoRoomDetailPresenter) v0).p1();
    }

    protected com.kiyo.mobile.room.avroom.widget.bottom.VideoMasterBottomView A7() {
        if (this.q == 0) {
            t.x("mBinding");
        }
        t.e(0.bottomView, "bottomView");
        return 0.bottomView;
    }

    protected androidx.appcompat.widget.AppCompatImageView B7() {
        if (this.q == 0) {
            t.x("mBinding");
        }
        t.e(0.icRoomYouxi, "icRoomYouxi");
        return 0.icRoomYouxi;
    }

    protected com.kiyo.mobile.room.avroom.widget.micro.VideoMicroView C7() {
        if (this.q == 0) {
            t.x("mBinding");
        }
        t.e(0.microContainer, "microContainer");
        return 0.microContainer;
    }

    public void D6() {
        Context v1 = this.requireContext();
        t.e(v1, "requireContext(...)");
        RoomFunctionDialog v0 = new RoomFunctionDialog(v1);
        v0.h(4);
        v0.b(this);
        v0.show();
        v0.f();
    }

    public void F0(com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo p0) {
        t.f(p0, "roomMicroApplyInfo");
        if (this.q == 0) {
            t.x("mBinding");
        }
        AbstractMvpPresenter v1 = this.getMvpPresenter();
        boolean v1 = ((VideoRoomDetailPresenter) v1).Z0();
        int p0 = p0.getTotal();
        if (p0 > 0) {
        } else {
        }
        0.bottomView.t((v1 ^ 1), 0);
    }

    protected void I4() {
        this.I4();
        this.p = 1;
        if (this.q == 0) {
            t.x("mBinding");
        }
        0.microContainer.k();
        if (this.v != 0) {
            t.c(this.v);
            this.v.dismiss();
            this.v = 0;
        }
        RoomMasterBackgroundDialog v0 = RoomMasterBackgroundDialog.c.a();
        this.v = v0;
        this.showDialogFragment(v0);
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((VideoRoomDetailPresenter) v0).b1(0, -1);
    }

    protected void J4() {
        this.J4();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((VideoRoomDetailPresenter) v0).b1(1, -1);
    }

    public void L(int p0) {
        if (this.q == 0) {
            t.x("mBinding");
        }
        0.pkConnectWait.setupPkConnectWaitView(p0);
    }

    public void P() {
        c0.b(this);
    }

    public void Q0() {
        if (this.r != 0) {
            t.c(this.r);
            this.r.a4(0);
            t.c(this.r);
            this.r.dismiss();
            this.r = 0;
        }
    }

    protected void Q4() {
        c v6 = new c();
        if (this.q == 0) {
            t.x("mBinding");
        }
        v6.g(0.clMasterRoot);
        if (this.q == 0) {
            t.x("mBinding");
        }
        int v3 = 0.clMasterRoot.getId();
        Context v0 = this.requireContext();
        int v5 = DisplayUtils.getStatusBarH(v0);
        v6.h(R.id.space_top, 3, v3, 3, v5);
        if (this.q == 0) {
            t.x("mBinding");
        } else {
        }
        v6.c(this.q.clMasterRoot);
    }

    public void R1() {
        if (this.u != 0) {
            t.c(this.u);
            this.u.dismiss();
            this.u = 0;
        }
        if (this.q == 0) {
            t.x("mBinding");
        }
        t.e(0.pkConnectWait, "pkConnectWait");
        PkConnectWaitView.r(0.pkConnectWait, 0, 1, 0);
    }

    protected com.kiyo.mobile.room.avroom.widget.room.RoomBannerViewPager R4() {
        if (this.q == 0) {
            t.x("mBinding");
        }
        t.e(0.icRoomBanner, "icRoomBanner");
        return 0.icRoomBanner;
    }

    public void S0() {
        this.N7();
    }

    public com.kiyo.mobile.room.avroom.widget.bottom.a S4() {
        VideoMasterBottomView v0 = this.A7();
        return v0;
    }

    protected com.kiyo.mobile.room.avroom.widget.enter.ComingMsgView T4() {
        if (this.q == 0) {
            t.x("mBinding");
        }
        t.e(0.cmvMsg, "cmvMsg");
        return 0.cmvMsg;
    }

    public void U2(com.tongdaxing.xchat_core.bean.room.RoomTicketInfo p0) {
        if (p0 == 0) {
            return;
        }
        if (this.q == 0) {
            t.x("mBinding");
        }
        int p0 = p0.getTotalCount();
        AbstractMvpPresenter v1 = this.getMvpPresenter();
        boolean v1 = ((VideoRoomDetailPresenter) v1).O0();
        0.rtdView.k(p0, v1);
    }

    public android.view.View U4() {
        AppCompatImageView v0 = this.B7();
        return v0;
    }

    protected com.juxiao.androidx.widget.DrawableTextView U6() {
        if (this.q == 0) {
            t.x("mBinding");
        }
        t.e(0.tvHour, "tvHour");
        return 0.tvHour;
    }

    public void V(com.tongdaxing.xchat_core.bean.gift.GiftInfo p0) {
        t.f(p0, "giftInfo");
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((VideoRoomDetailPresenter) v0).H();
        if (v0 == 0) {
            return;
        }
        i v1 = this.getDialogManager();
        String v2 = this.getString(R.string.please_confirm_start_fee_room);
        k v3 = new k(this, p0, v0);
        v1.x(v2, 1, v3);
    }

    protected com.kiyo.mobile.room.gift.widget.GiftPagerSelector V4() {
        if (this.q == 0) {
            t.x("mBinding");
        }
        t.e(0.giftSelector, "giftSelector");
        return 0.giftSelector;
    }

    protected com.kiyo.mobile.room.avroom.widget.link.MicroUserInfoView V6() {
        if (this.q == 0) {
            t.x("mBinding");
        }
        t.e(0.mivInfo, "mivInfo");
        return 0.mivInfo;
    }

    public void W() {
        i v0 = this.getDialogManager();
        String v1 = this.getString(R.string.confirm_to_cancel_pk);
        i v2 = new i(this);
        v0.x(v1, 1, v2);
    }

    protected com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView W4() {
        if (this.q == 0) {
            t.x("mBinding");
        }
        t.e(0.giftView, "giftView");
        return 0.giftView;
    }

    protected com.kiyo.mobile.room.avroom.widget.online.VideoOnlineMembersView W6() {
        if (this.q == 0) {
            t.x("mBinding");
        }
        t.e(0.onlineView, "onlineView");
        return 0.onlineView;
    }

    public void X() {
        this.P7();
    }

    protected com.kiyo.mobile.room.avroom.widget.msg.InputMsgView X4() {
        if (this.q == 0) {
            t.x("mBinding");
        }
        t.e(0.inputLayout, "inputLayout");
        return 0.inputLayout;
    }

    protected com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView X6() {
        if (this.q == 0) {
            t.x("mBinding");
        }
        return 0.pkPageInfo;
    }

    protected void X7() {
        LiveRoomFaceUnityDialog v0 = LiveRoomFaceUnityDialog.h.a();
        this.showDialogFragment(v0);
    }

    public void Y(String p0) {
        c0.a(this, p0);
    }

    protected com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView Y4() {
        if (this.q == 0) {
            t.x("mBinding");
        }
        t.e(0.luckyBag, "luckyBag");
        return 0.luckyBag;
    }

    protected com.juxiao.androidx.widget.DrawableTextView Y6() {
        if (this.q == 0) {
            t.x("mBinding");
        }
        t.e(0.tvContributeNum, "tvContributeNum");
        return 0.tvContributeNum;
    }

    public void Z0() {
        this.Q7();
    }

    protected com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView Z4() {
        if (this.q == 0) {
            t.x("mBinding");
        }
        t.e(0.luckyPound, "luckyPound");
        return 0.luckyPound;
    }

    public boolean Z5() {
        boolean v0 = this.isResumed();
        if (v0 != 0) {
            GiftPagerSelector v0 = this.V4();
            if (v0 != 0) {
                boolean v1 = v0.y();
                if (v1 != 0) {
                    v0.u();
                } else {
                    this.r6();
                    this.r6();
                }
                return 0;
            }
        }
    }

    public void a1() {
        i v0 = this.getDialogManager();
        String v1 = this.getString(R.string.tip_tips);
        String v2 = this.getString(R.string.failed_to_find_opponent);
        v0.s(v1, v2, 1, 0);
    }

    protected com.kiyo.mobile.room.avroom.widget.game.LudoGameFloatView a5() {
        if (this.q == 0) {
            t.x("mBinding");
        }
        t.e(0.ludoGame, "ludoGame");
        return 0.ludoGame;
    }

    protected com.tongdaxing.erban.libcommon.widget.image.RecycledImageView a7() {
        if (this.q == 0) {
            t.x("mBinding");
        }
        t.e(0.ivMission, "ivMission");
        return 0.ivMission;
    }

    protected com.kiyo.mobile.room.avroom.widget.game.LudoGameView b5() {
        if (this.q == 0) {
            t.x("mBinding");
        }
        t.e(0.ludoView, "ludoView");
        return 0.ludoView;
    }

    public void b6(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        t.f(p0, "roomInfo");
        this.b6(p0);
        this.u7(p0);
        if (this.q == 0) {
            t.x("mBinding");
        }
        0.bottomView.s();
        this.p2();
        AbstractMvpPresenter p0 = this.getMvpPresenter();
        ((VideoRoomDetailPresenter) p0).Q0();
    }

    protected com.kiyo.mobile.room.avroom.widget.msg.MessageView c5() {
        if (this.q == 0) {
            t.x("mBinding");
        }
        t.e(0.messageView, "messageView");
        return 0.messageView;
    }

    public void c6(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        t.f(p0, "roomEvent");
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        if (v0 != 0) {
            int v0 = p0.getEvent();
            if (v0 != 1) {
                if (v0 != 6) {
                    if (v0 != 9) {
                        if (v0 != 41) {
                            if (v0 != 119) {
                                if (v0 != 66) {
                                if (v0 != 67) {
                                if (v0 == 86) { /* -> :cond_95 */ }
                                if (v0 == 87) { /* -> :cond_90 */ }
                                if (v0 == 104) { /* -> :cond_10e */ }
                                if (v0 == 105) { /* -> :cond_10e */ }
                                if (v0 == 113) { /* -> :cond_8b */ }
                                if (v0 == 114) { /* -> :cond_82 */ }
                                switch (v0) {
                                    case 54: /* branch -> @0x69 */ break;
                                    case 55: /* branch -> @0x56 */ break;
                                    case 56: /* branch -> @0x4a */ break;
                                    case 57: /* branch -> @0x4a */ break;
                                }
                                RoomMicroApplyInfo v0 = p0.getRoomMicroApplyInfo();
                                t.e(v0, "getRoomMicroApplyInfo(...)");
                                this.F0(v0);
                                RoomMicroApplyInfo v0 = p0.getRoomMicroApplyInfo();
                                this.S7(v0);
                                RoomMicroApplyInfo v0 = p0.getRoomMicroApplyInfo();
                                t.e(v0, "getRoomMicroApplyInfo(...)");
                                this.F0(v0);
                                boolean v0 = p0.isLianMicroAgree();
                                AbstractMvpPresenter v1 = this.getMvpPresenter();
                                ((VideoRoomDetailPresenter) v1).l1(0);
                                AbstractMvpPresenter v1 = this.getMvpPresenter();
                                ((VideoRoomDetailPresenter) v1).m1(v0);
                                HomeRoom v0 = p0.getHomeRoom();
                                this.M7(v0);
                                this.L7(p0);
                                this.G7(p0);
                                this.H7(p0);
                                } else {
                                String v0 = p0.getRoomId();
                                String v2 = p0.getClientType();
                                AbstractMvpPresenter v4 = this.getMvpPresenter();
                                RoomInfo v4 = ((VideoRoomDetailPresenter) v4).H();
                                if (v4 == 0) { /* -> :cond_12f */ }
                                t.c(v0);
                                long v5 = Long.parseLong(v0);
                                long v7 = v4.getRoomId();
                                if (Double.compare(v5, v7) != 0) { /* -> :cond_12f */ }
                                t.c(v2);
                                int v0 = Integer.parseInt(v2);
                                if (v0 != ((VideoRoomDetailPresenter) v1)) { /* -> :cond_12f */ }
                                StringBuilder v0 = new StringBuilder();
                                v0.append("exit room -- CODE_FORCE_ON_LIVE clientType : ");
                                v0.append(v2);
                                String v0 = v0.toString();
                                LogUtil.i("room_log ---> IM", v0);
                                this.z7();
                                Bundle v0 = p0.getRenderBundle();
                                t.e(v0, "getRenderBundle(...)");
                                this.F7(v0);
                                LogUtil.i("room_log ---> IM", "exit room --SOLO_ROOM_SWITCH_BACKGROUND_TIMEOUT -- 用户切换到后台超过两分钟导致的退房处理。");
                                this.S6();
                                AbstractMvpPresenter v0 = this.getMvpPresenter();
                                ((VideoRoomDetailPresenter) v0).Q0();
                                this.x7();
                                AvRoomDataManager v0 = AvRoomDataManager.get();
                                boolean v0 = v0.hasMemberInPk();
                                if (v0 == 0) { /* -> :cond_12f */ }
                                this.I7();
                                this.x7();
                                this.I7();
                                AbstractMvpPresenter v0 = this.getMvpPresenter();
                                ((VideoRoomDetailPresenter) v0).Q0();
                                this.x7();
                                AvRoomDataManager v0 = AvRoomDataManager.get();
                                boolean v0 = v0.hasMemberInPk();
                                if (v0 == 0) { /* -> :cond_12f */ }
                                this.I7();
                                }
                                this.c6(p0);
                                return;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public android.view.View createRootView(android.view.LayoutInflater p0, android.view.ViewGroup p1) {
        t.f(p0, "inflater");
        FragmentVideoMasterRoomDetailBinding p0 = FragmentVideoMasterRoomDetailBinding.inflate(p0, p1, 0);
        t.e(p0, "inflate(...)");
        this.q = p0;
        if (p0 == 0) {
            t.x("mBinding");
        }
        ConstraintLayout p0 = 0.getRoot();
        t.e(p0, "getRoot(...)");
        return p0;
    }

    public com.kiyo.mobile.room.avroom.widget.micro.m d5() {
        VideoMicroView v0 = this.C7();
        return v0;
    }

    protected com.kiyo.mobile.room.avroom.widget.level.RoomLevelTaskFloatView e5() {
        if (this.q == 0) {
            t.x("mBinding");
        }
        t.e(0.roomLevelTask, "roomLevelTask");
        return 0.roomLevelTask;
    }

    public void f2(com.tongdaxing.xchat_core.bean.home.HomeRoom p0) {
        t.f(p0, "homeRoom");
        i v0 = this.getDialogManager();
        v0.y();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((VideoRoomDetailPresenter) v0).i1(p0);
    }

    protected com.kiyo.mobile.room.avroom.widget.room.RoomMissionUpdateView f5() {
        if (this.q == 0) {
            t.x("mBinding");
        }
        t.e(0.roomMissionView, "roomMissionView");
        return 0.roomMissionView;
    }

    protected com.kiyo.mobile.room.avroom.widget.turntable.TurntableFloatView g5() {
        if (this.q == 0) {
            t.x("mBinding");
        }
        t.e(0.turntable, "turntable");
        return 0.turntable;
    }

    public int getRootLayoutId() {
        return -1;
    }

    public void h1() {
        PaidLiveListDetailDialog v0 = PaidLiveListDetailDialog.n.a();
        this.showDialogFragment(v0);
    }

    public void h2() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.isStaredPkState();
        if (v0 != 0) {
            i v0 = this.getDialogManager();
            String v1 = this.getString(R.string.pk_during_quit_room_tip);
            l v2 = new l(this);
            v0.x(v1, 1, v2);
        } else {
            LogUtil.i("room_log ---> IM", "exit room -- 用户主动退出房间。");
            this.S6();
        }
    }

    public void h3(int p0) {
        if (this.q == 0) {
            t.x("mBinding");
        }
        AbstractMvpPresenter v1 = this.getMvpPresenter();
        boolean v1 = ((VideoRoomDetailPresenter) v1).O0();
        0.rtdView.k(p0, v1);
    }

    protected void j6() {
        if (this.q == 0) {
            t.x("mBinding");
        }
        boolean v0 = 0.pkConnectWait.q();
        if (v0 != 0) {
            this.toast(R.string.current_in_pk_during_can_not_open_link);
            return;
        }
        this.U7();
    }

    public void k0() {
        this.O7();
    }

    protected void k6() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.isInLianMicro();
        boolean v0 = this.v7(v0, R.string.current_in_link_during_can_not_open_pk);
        if (v0 == 0) {
            AvRoomDataManager v0 = AvRoomDataManager.get();
            boolean v0 = v0.isRoomTicketMode();
            boolean v0 = this.v7(v0, R.string.current_in_ticket_during_can_not_open_pk);
            if (v0 == 0) {
                if (this.q == 0) {
                    t.x("mBinding");
                }
                boolean v0 = 0.pkConnectWait.q();
                boolean v0 = this.v7(v0, R.string.pk_wait);
                if (v0 != 0) {
                } else {
                    AvRoomDataManager v0 = AvRoomDataManager.get();
                    boolean v0 = v0.isStaredPkState();
                    if (v0 != 0) {
                        PkMatchingDialog v0 = PkMatchingDialog.g.a();
                        v0.c4(this);
                        this.showDialogFragment(v0);
                    } else {
                        AvRoomDataManager v0 = AvRoomDataManager.get();
                        HomeRoom v0 = v0.getStaredPkInviteInfo();
                        if (v0 != 0) {
                            this.W7(v0);
                        } else {
                            this.N7();
                        }
                    }
                }
            }
        }
    }

    public void l2(com.tongdaxing.xchat_core.bean.home.HomeRoom p0) {
        t.f(p0, "homeRoom");
        i v0 = this.getDialogManager();
        v0.y();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((VideoRoomDetailPresenter) v0).h1(p0);
    }

    public void m0(int p0) {
        StringBuilder v0 = new StringBuilder();
        v0.append("videoOwnerMicroViewDelegateRtcRenderError --> microPosition : ");
        v0.append(p0);
        v0.append(" ; stopCurrentPk : false.");
        String p0 = v0.toString();
        LogUtil.i("room_log ---> IM", p0);
        String p0 = this.getString(R.string.pk_render_video_error);
        this.toast(p0);
        AbstractMvpPresenter p0 = this.getMvpPresenter();
        ((VideoRoomDetailPresenter) p0).q1(0);
    }

    public void m1() {
        PkPrepareConnectDialog v0 = PkPrepareConnectDialog.i.a();
        this.u = v0;
        t.c(v0);
        v0.f4(this);
        this.showDialogFragment(this.u);
    }

    public void m3(int p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomQueueInfo v0 = ((VideoRoomDetailPresenter) v0).J(p0);
        if (v0 != 0) {
        } else {
        }
        if (0 != 0) {
            if (v0.mRoomMicInfo != 0) {
                AbstractMvpPresenter v1 = this.getMvpPresenter();
                if (v1 == 0) {
                } else {
                    AbstractMvpPresenter v1 = this.getMvpPresenter();
                    boolean v0 = v0.mRoomMicInfo.isMicMute();
                    ((VideoRoomDetailPresenter) v1).o0(p0, v0);
                    return;
                }
            }
        }
        StringBuilder v1 = new StringBuilder();
        v1.append("OnMicroStateChangedListener : microPosition : ");
        v1.append(p0);
        v1.append(" ; roomQueueInfo == null");
        String p0 = v1.toString();
        LogUtil.d(this.TAG, p0);
    }

    public void n(com.tongdaxing.xchat_core.bean.room.RoomFunctionBean p0) {
        t.f(p0, "bean");
        RoomFunctionEnum v0 = p0.getFunctionType();
        if (v0 == RoomFunctionEnum.ROOM_FEEDBACK) {
            Context v0 = this.requireContext();
            t.e(v0, "requireContext(...)");
            FeedbackActivity.b.a(v0);
        } else {
            RoomFunctionEnum v0 = FeedbackActivity.b.getFunctionType();
            if (v0 == RoomFunctionEnum.ROOM_QUIT) {
                LogUtil.i("room_log ---> IM", "exit room -- 用户主动退出房间。");
                this.z7();
            } else {
                RoomFunctionEnum v0 = "room_log ---> IM".getFunctionType();
                if (v0 == RoomFunctionEnum.ROOM_REVERSAL) {
                    if (this.q == 0) {
                        t.x("mBinding");
                    } else {
                    }
                    this.q.microContainer.v();
                } else {
                    RoomFunctionEnum v0 = this.q.microContainer.getFunctionType();
                    if (v0 == RoomFunctionEnum.ROOM_SOUND) {
                        AbstractMvpPresenter p0 = this.getMvpPresenter();
                        ((VideoRoomDetailPresenter) p0).C0();
                    } else {
                        RoomFunctionEnum v1 = ((VideoRoomDetailPresenter) p0).getFunctionType();
                        if (RoomFunctionEnum.ROOM_SHARE == v1) {
                            this.F6();
                        } else {
                            RoomFunctionEnum v1 = ((VideoRoomDetailPresenter) p0).getFunctionType();
                            if (RoomFunctionEnum.ROOM_PRIVATE_CHAT == v1) {
                                Context v0 = this.requireContext();
                                t.e(v0, "requireContext(...)");
                                RoomPersonalChatDialog.c.a(v0);
                            } else {
                                RoomFunctionEnum v1 = RoomPersonalChatDialog.c.getFunctionType();
                                if (RoomFunctionEnum.ROOM_TICKET == v1) {
                                this.R7();
                                } else {
                                RoomFunctionEnum v1 = RoomPersonalChatDialog.c.getFunctionType();
                                if (RoomFunctionEnum.ROOM_PLAY_MUSIC == v1) {
                                this.p = 0;
                                if (this.q != 0) { /* -> :cond_9d */ }
                                t.x("mBinding");
                                this.q.musicPlay.s();
                                } else {
                                RoomFunctionEnum p0 = this.q.musicPlay.getFunctionType();
                                if (RoomFunctionEnum.ROOM_BEAUTY != p0) { /* -> :cond_af */ }
                                this.X7();
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void n1(com.tongdaxing.xchat_core.bean.home.HomeRoom p0) {
        t.f(p0, "homeRoom");
        i v0 = this.getDialogManager();
        v0.y();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((VideoRoomDetailPresenter) v0).g1(p0);
    }

    public void onDestroyView() {
        this.y7();
        this.x7();
        StickerGiftManager.clearStickerGiftQueue();
        if (this.t != 0) {
            AvRoomDataManager v0 = AvRoomDataManager.get();
            Handler v0 = v0.getDelayHandler();
            t.c(this.t);
            v0.removeCallbacks(this.t);
            this.t = 0;
        }
        this.onDestroyView();
    }

    public void onResume() {
        this.onResume();
        if (this.p != 0) {
            if (this.q == 0) {
                t.x("mBinding");
            }
            0.microContainer.l();
        } else {
            this.p = 1;
        }
        if (this.q == 0) {
            t.x("mBinding");
        } else {
        }
        this.q.musicPlay.u();
    }

    public void onSetListener() {
        this.onSetListener();
        if (this.q == 0) {
            t.x("mBinding");
        }
        h v3 = new h(this);
        0.rtdView.setOnClickListener(v3);
        if (this.q == 0) {
            t.x("mBinding");
        }
        0.pkConnectWait.o(this);
        if (this.q == 0) {
            t.x("mBinding");
        }
        0.microContainer.g(this);
        if (this.q == 0) {
            t.x("mBinding");
        } else {
        }
        this.q.pkPageInfo.v(this);
    }

    public void q() {
        i v0 = this.getDialogManager();
        String v1 = this.getString(R.string.confirm_stop_pk);
        j v2 = new j(this);
        v0.x(v1, 1, v2);
    }

    public void r(com.tongdaxing.xchat_core.bean.home.HomeRoom p0) {
        t.f(p0, "homeRoom");
        AvRoomDataManager v0 = AvRoomDataManager.get();
        v0.setStaredPkInviteInfo(p0);
        AvRoomDataManager v0 = AvRoomDataManager.get();
        Handler v0 = v0.getDelayHandler();
        t.c(this.t);
        v0.postDelayed(this.t, 20000, v3);
        this.W7(p0);
    }

    protected void r6() {
        VideoRoomMasterExitDialog v0 = VideoRoomMasterExitDialog.d.a();
        v0.d4(this);
        this.showDialogFragment(v0);
    }

    public void t1() {
        this.Y7();
    }

    public void u0() {
        this.s = 0;
    }

    // === Inner / Anonymous Class: VideoRoomMasterDetailFragment$a ===
    // Source file: SourceFile
    public final class VideoRoomMasterDetailFragment$a {
        private VideoRoomMasterDetailFragment$a() {
            super();
        }

        public VideoRoomMasterDetailFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterDetailFragment a(long p0, int p1) {
            VideoRoomMasterDetailFragment v0 = new VideoRoomMasterDetailFragment();
            Bundle v1 = new Bundle();
            v1.putLong("ROOM_UID", p0, p1);
            v1.putInt("ROOM_TYPE", p2);
            v0.setArguments(v1);
            return v0;
        }

    }
}
