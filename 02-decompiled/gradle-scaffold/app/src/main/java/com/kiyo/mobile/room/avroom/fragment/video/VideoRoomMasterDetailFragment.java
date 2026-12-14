package com.kiyo.mobile.room.avroom.fragment.video;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import b8.d;
import b8.h;
import c9.l;
import com.blankj.utilcode.util.ToastUtils;
import com.juxiao.androidx.widget.DrawableTextView;
import com.juxiao.androidx.widget.f;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.room.avroom.activity.AudioRoomBlackListActivity;
import com.kiyo.mobile.room.avroom.activity.RoomManagerListActivity;
import com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity;
import com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity;
import com.kiyo.mobile.room.avroom.dialog.apply.MicroApplyListDialog;
import com.kiyo.mobile.room.avroom.dialog.exit.RoomCommonTipDialog;
import com.kiyo.mobile.room.avroom.dialog.exit.VideoRoomMasterExitDialog;
import com.kiyo.mobile.room.avroom.dialog.paid.PaidLiveDetailDialog;
import com.kiyo.mobile.room.avroom.dialog.paid.PaidLiveListDetailDialog;
import com.kiyo.mobile.room.avroom.dialog.paid.PaidLivePrepareDialog;
import com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterDetailFragment;
import com.kiyo.mobile.room.avroom.widget.bottom.VideoMasterBottomView;
import com.kiyo.mobile.room.avroom.widget.coinRain.CoinRainBannerView;
import com.kiyo.mobile.room.avroom.widget.coinRain.CoinRainSuccessView;
import com.kiyo.mobile.room.avroom.widget.coinRain.CoinRainView;
import com.kiyo.mobile.room.avroom.widget.dialog.RoomFunctionDialog;
import com.kiyo.mobile.room.avroom.widget.enter.ComingMsgView;
import com.kiyo.mobile.room.avroom.widget.game.LudoGameFloatView;
import com.kiyo.mobile.room.avroom.widget.game.LudoGameView;
import com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView;
import com.kiyo.mobile.room.avroom.widget.level.RoomLevelTaskFloatView;
import com.kiyo.mobile.room.avroom.widget.link.MicroUserInfoView;
import com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView;
import com.kiyo.mobile.room.avroom.widget.micro.VideoMicroView;
import com.kiyo.mobile.room.avroom.widget.micro.c2;
import com.kiyo.mobile.room.avroom.widget.msg.InputMsgView;
import com.kiyo.mobile.room.avroom.widget.msg.MessageOperationView;
import com.kiyo.mobile.room.avroom.widget.msg.MessageView;
import com.kiyo.mobile.room.avroom.widget.online.VideoOnlineMembersView;
import com.kiyo.mobile.room.avroom.widget.pk.PkConnectWaitView;
import com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView;
import com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView;
import com.kiyo.mobile.room.avroom.widget.room.RoomBannerViewPager;
import com.kiyo.mobile.room.avroom.widget.room.RoomMissionUpdateView;
import com.kiyo.mobile.room.avroom.widget.turntable.TurntableFloatView;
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
import com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.FragmentVideoMasterRoomDetailBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.BlockInfo;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_core.bean.gift.IGiftCore;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.MicroApplyInfo;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionBean;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo;
import com.tongdaxing.xchat_core.bean.room.RoomTicketInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.sticker.StickerGiftManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import l9.c;
import v7.g;

@lf.b(VideoRoomDetailPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Host / Master
 * Detected Roles: Video Live Room (Camera / Stream), Room Master / Host Perspective, Room Moderator / Banned / Blacklisted, PK Team Leader vs Challenger, VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: PaidLiveDetailDialog, PaidLiveListDetailDialog, PaidLivePrepareDialog, paidLivePrepareDialogA, paidLiveDetailDialogA, isRoomOwner, RoomManagerListActivity, PkInviteRejectDialog
 * Key Role Branches:
 *   - L212 [PK Role]: if (pkPreparedStartDialog != null) {
 *   - L505 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) {
 *   - L557 [PK Role]: if (pkInviteWaitDialog != null) {
 */
public final class VideoRoomMasterDetailFragment extends VideoRoomDetailFragment implements l9.a, l, c9.a, c, c2, g, d, h {
    public static final a w = new a(null);
    private boolean o;
    private boolean p;
    private FragmentVideoMasterRoomDetailBinding q;
    private PkInviteWaitDialog r;
    private PkPreparedStartDialog s;
    private Runnable t = new Runnable() { // from class: j8.i
        public final void run() {
            VideoRoomMasterDetailFragment.U8(this.a);
        }
    };
    private PkPrepareConnectDialog u;
    private RoomCommonTipDialog v;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final VideoRoomMasterDetailFragment a(long j, int i) {
            VideoRoomMasterDetailFragment videoRoomMasterDetailFragment = new VideoRoomMasterDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putLong("ROOM_UID", j);
            bundle.putInt("ROOM_TYPE", i);
            videoRoomMasterDetailFragment.setArguments(bundle);
            return videoRoomMasterDetailFragment;
        }

        private a() {
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RoomFunctionEnum.values().length];
            try {
                iArr[RoomFunctionEnum.ROOM_PLAY_MUSIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_PHOTO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_REVERSAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_SOUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_BEAUTY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_TICKET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_SETTING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_MANAGER_LIST.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_BLACK_LIST.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_SHARE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_FEEDBACK.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            a = iArr;
        }
    }

    private final void S8(RoomInfo roomInfo) {
        if (roomInfo.isOpenFeeRoom()) {
            getMvpPresenter().m1(roomInfo);
        }
    }

    private final boolean T8(boolean z, int i) {
        if (z) {
            toast(getString(i));
        }
        return z;
    }

    public static final void U8(VideoRoomMasterDetailFragment videoRoomMasterDetailFragment) {
        HomeRoom staredPkInviteInfo = AvRoomDataManager.get().getStaredPkInviteInfo();
        AvRoomDataManager.get().setStaredPkInviteInfo((HomeRoom) null);
        videoRoomMasterDetailFragment.l9(staredPkInviteInfo);
    }

    private final void V8() {
        AvRoomDataManager.get().setStaredPkInviteInfo((HomeRoom) null);
        if (this.t != null) {
            Handler delayHandler = AvRoomDataManager.get().getDelayHandler();
            Runnable runnable = this.t;
            r.e(runnable);
            delayHandler.removeCallbacks(runnable);
        }
        C3();
    }

    private final void W8() {
        PkPreparedStartDialog pkPreparedStartDialog = this.s;
        if (pkPreparedStartDialog != null) { // [ROLE: PK Role]
            r.e(pkPreparedStartDialog);
            pkPreparedStartDialog.dismiss();
            this.s = null;
        }
    }

    private final void X8() {
        getMvpPresenter().Q(null);
        finish();
    }

    public static final void c9(VideoRoomMasterDetailFragment videoRoomMasterDetailFragment, View view) {
        videoRoomMasterDetailFragment.u9();
    }

    public static final void d9(VideoRoomMasterDetailFragment videoRoomMasterDetailFragment, GiftInfo giftInfo, RoomInfo roomInfo) {
        videoRoomMasterDetailFragment.getDialogManager().D();
        videoRoomMasterDetailFragment.getMvpPresenter().f1(true, giftInfo.getGiftId(), roomInfo);
    }

    private final void e9(Bundle bundle) {
        LogUtil.i("room_log ---> IM", "parseFirstFrameEvent --> START");
        int i = bundle.getInt("KEY_FRAME_TYPE", 1);
        int i2 = bundle.getInt("KEY_RENDER_RESOURCE", 1);
        LogUtil.i("room_log ---> IM", "parseFirstFrameEvent --> frameType : " + i + " ; renderResource : " + i2);
        if (i == 2 && i2 == 2) {
            long j = bundle.getLong("KEY_UID", 0L);
            LogUtil.i("room_log ---> IM", "parseFirstFrameEvent --> uid : " + j);
            RoomQueueInfo roomQueueMemberInfoByMicPosition = AvRoomDataManager.get().getRoomQueueMemberInfoByMicPosition(1);
            if ((roomQueueMemberInfoByMicPosition != null ? roomQueueMemberInfoByMicPosition.mChatRoomMember : null) != null) {
                IMChatRoomMember iMChatRoomMember = roomQueueMemberInfoByMicPosition.mChatRoomMember;
                r.e(iMChatRoomMember);
                if (r.c(iMChatRoomMember.getAccount(), String.valueOf(j))) {
                    LogUtil.i("room_log ---> IM", "parseFirstFrameEvent --> roomPkMatchReady : roomPkMatchReady");
                    getMvpPresenter().z1();
                }
            }
        }
    }

    private final void f9(RoomEvent roomEvent) {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        fragmentVideoMasterRoomDetailBinding.rtdView.m(roomEvent.getFeeRoomReceiveSum(), getMvpPresenter().i1());
    }

    private final void g9(RoomEvent roomEvent) {
        RoomInfo roomInfoT = getMvpPresenter().T();
        GiftInfo giftInfoFindGiftInfoById = CoreManager.getCore(IGiftCore.class).findGiftInfoById(roomEvent.getGiftId());
        if (giftInfoFindGiftInfoById == null || roomInfoT == null) {
            return;
        }
        roomInfoT.setEnterRoomGift(giftInfoFindGiftInfoById);
        roomInfoT.setFeeRoomStatus(roomEvent.getStatus());
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        fragmentVideoMasterRoomDetailBinding.rtdView.m(0, roomInfoT.isOpenFeeRoom());
    }

    private final void h9() {
        if (AvRoomDataManager.get().isStaredPkState() || AvRoomDataManager.get().hasMemberInPk()) {
            PkPrepareConnectDialog pkPrepareConnectDialog = this.u;
            if (pkPrepareConnectDialog != null) {
                r.e(pkPrepareConnectDialog);
                pkPrepareConnectDialog.dismiss();
                this.u = null;
            }
            FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
            if (fragmentVideoMasterRoomDetailBinding == null) {
                r.z("mBinding");
                fragmentVideoMasterRoomDetailBinding = null;
            }
            PkConnectWaitView.u(fragmentVideoMasterRoomDetailBinding.pkConnectWait, 0, 1, null);
        }
    }

    public static final void i9(VideoRoomMasterDetailFragment videoRoomMasterDetailFragment) {
        videoRoomMasterDetailFragment.getDialogManager().D();
        videoRoomMasterDetailFragment.getMvpPresenter().e1();
    }

    public static final void j9(VideoRoomMasterDetailFragment videoRoomMasterDetailFragment) {
        LogUtil.i("room_log ---> IM", "pkConnectWaitViewDelegateStopPk --> stopCurrentPk : true.");
        videoRoomMasterDetailFragment.getDialogManager().D();
        videoRoomMasterDetailFragment.getMvpPresenter().D1(true);
    }

    private final void k9(RoomEvent roomEvent) {
        PkInvitedInfoDialog.a aVar = PkInvitedInfoDialog.k;
        HomeRoom homeRoom = roomEvent.getHomeRoom();
        r.g(homeRoom, "getHomeRoom(...)");
        PkInvitedInfoDialog pkInvitedInfoDialogA = aVar.a(homeRoom);
        pkInvitedInfoDialogA.U5(this);
        showDialogFragment((DialogFragment) pkInvitedInfoDialogA);
        W8();
    }

    private final void l9(HomeRoom homeRoom) {
        V8();
        if (homeRoom == null) {
            return;
        }
        showDialogFragment((DialogFragment) PkInviteRejectDialog.e.a(homeRoom.getNick()));
    }

    private final void m9() {
        PkPreparedStartDialog pkPreparedStartDialogA = PkPreparedStartDialog.s.a();
        this.s = pkPreparedStartDialogA;
        r.e(pkPreparedStartDialogA);
        pkPreparedStartDialogA.l6(this);
        showDialogFragment((DialogFragment) this.s);
    }

    private final void n9() {
        PkPreparedStartFriendDialog pkPreparedStartFriendDialogA = PkPreparedStartFriendDialog.i.a();
        pkPreparedStartFriendDialogA.T5(this);
        showDialogFragment((DialogFragment) pkPreparedStartFriendDialogA);
    }

    private final void o9() {
        PkPrepareRuleDialog pkPrepareRuleDialogA = PkPrepareRuleDialog.c.a();
        pkPrepareRuleDialogA.Q5(this);
        showDialogFragment((DialogFragment) pkPrepareRuleDialogA);
    }

    private final void p9() {
        PkPreparedStartSearchDialog pkPreparedStartSearchDialogA = PkPreparedStartSearchDialog.s.a();
        pkPreparedStartSearchDialogA.o6(this);
        showDialogFragment((DialogFragment) pkPreparedStartSearchDialogA);
    }

    private final void q9() {
        RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null) {
            return;
        }
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        if (fragmentVideoMasterRoomDetailBinding.pkConnectWait.s() || AvRoomDataManager.get().isStaredPkState()) {
            toast(getString(R.string.current_in_pk_during_can_not_open_ticket));
        } else {
            if (roomInfoT.isOpenFeeRoom()) {
                u9();
                return;
            }
            PaidLivePrepareDialog paidLivePrepareDialogA = PaidLivePrepareDialog.q.a();
            paidLivePrepareDialogA.k6(this);
            showDialogFragment((DialogFragment) paidLivePrepareDialogA);
        }
    }

    private final void r9(RoomMicroApplyInfo roomMicroApplyInfo) {
        if (roomMicroApplyInfo == null || roomMicroApplyInfo.getUserInfo() == null) {
            return;
        }
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding2 = null;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        fragmentVideoMasterRoomDetailBinding.micContainerView.setOnClickListener(new View.OnClickListener() { // from class: j8.o
            public final void onClick(View view) {
                VideoRoomMasterDetailFragment.s9(this.a, view);
            }
        });
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding3 = this.q;
        if (fragmentVideoMasterRoomDetailBinding3 == null) {
            r.z("mBinding");
        } else {
            fragmentVideoMasterRoomDetailBinding2 = fragmentVideoMasterRoomDetailBinding3;
        }
        fragmentVideoMasterRoomDetailBinding2.micContainerView.setupMicContainerView(roomMicroApplyInfo.getUserInfo().getAvatar());
    }

    public static final void s9(VideoRoomMasterDetailFragment videoRoomMasterDetailFragment, View view) {
        videoRoomMasterDetailFragment.t9();
    }

    private final void t9() {
        showDialogFragment((DialogFragment) MicroApplyListDialog.s.a());
    }

    private final void u9() {
        PaidLiveDetailDialog paidLiveDetailDialogA = PaidLiveDetailDialog.v.a();
        paidLiveDetailDialogA.l6(this);
        showDialogFragment((DialogFragment) paidLiveDetailDialogA);
    }

    private final void v9(HomeRoom homeRoom) {
        PkInviteWaitDialog pkInviteWaitDialogA = PkInviteWaitDialog.g.a(homeRoom);
        this.r = pkInviteWaitDialogA;
        r.e(pkInviteWaitDialogA);
        pkInviteWaitDialogA.Q5(this);
        showDialogFragment((DialogFragment) this.r);
    }

    private final void w9() {
        final RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null || !roomInfoT.isOpenFeeRoom() || roomInfoT.getEnterRoomGift() == null) {
            return;
        }
        getDialogManager().z(getString(R.string.please_confirm_stop_fee_room), true, new vf.g.c() { // from class: j8.n
            public final void a() {
                VideoRoomMasterDetailFragment.x9(this.a, roomInfoT);
            }
        });
    }

    public static final void x9(VideoRoomMasterDetailFragment videoRoomMasterDetailFragment, RoomInfo roomInfo) {
        videoRoomMasterDetailFragment.getDialogManager().D();
        videoRoomMasterDetailFragment.getMvpPresenter().f1(false, roomInfo.getEnterRoomGift().getGiftId(), roomInfo);
    }

    public static final void y9(VideoRoomMasterDetailFragment videoRoomMasterDetailFragment) {
        LogUtil.i("room_log ---> IM", "exit room -- 用户主动退出房间。");
        videoRoomMasterDetailFragment.p8();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected GiftLazyView A6() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        GiftLazyView giftLazyView = fragmentVideoMasterRoomDetailBinding.giftView;
        r.g(giftLazyView, "giftView");
        return giftLazyView;
    }

    @Override // com.kiyo.mobile.room.avroom.widget.dialog.w
    public void B2(RoomFunctionBean roomFunctionBean) {
        r.h(roomFunctionBean, "bean");
        RoomFunctionEnum functionType = roomFunctionBean.getFunctionType();
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = null;
        switch (functionType == null ? -1 : b.a[functionType.ordinal()]) {
            case 1:
                this.o = false;
                FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding2 = this.q;
                if (fragmentVideoMasterRoomDetailBinding2 == null) {
                    r.z("mBinding");
                } else {
                    fragmentVideoMasterRoomDetailBinding = fragmentVideoMasterRoomDetailBinding2;
                }
                fragmentVideoMasterRoomDetailBinding.musicPlay.V();
                break;
            case 2:
                RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                if (currentRoomInfo != null) {
                    if (!currentRoomInfo.isClosedPublicChatSwitch()) {
                        currentRoomInfo = null;
                    }
                    if (currentRoomInfo != null) {
                        ToastUtils.u(R.string.public_screen_room_turned_off);
                    }
                }
                BlockInfo blockPublicChatInfo = AvRoomDataManager.get().getBlockPublicChatInfo();
                if (blockPublicChatInfo == null) {
                    Z7();
                } else {
                    Z4(true, blockPublicChatInfo, null);
                }
                break;
            case 3:
                FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding3 = this.q;
                if (fragmentVideoMasterRoomDetailBinding3 == null) {
                    r.z("mBinding");
                } else {
                    fragmentVideoMasterRoomDetailBinding = fragmentVideoMasterRoomDetailBinding3;
                }
                fragmentVideoMasterRoomDetailBinding.microContainer.y();
                break;
            case 4:
                Q1();
                break;
            case 5:
                S7();
                break;
            case 6:
                q9();
                break;
            case 7:
                if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) { // [ROLE: Host / Master / Slave]
                    RoomSettingsActivity.a aVar = RoomSettingsActivity.i;
                    Context contextRequireContext = requireContext();
                    r.g(contextRequireContext, "requireContext(...)");
                    aVar.a(contextRequireContext);
                } else {
                    FirebaseStatisticManager.onFirebaseEvent("click_room_setting");
                    RoomSettingsByAudienceActivity.a aVar2 = RoomSettingsByAudienceActivity.c;
                    Context contextRequireContext2 = requireContext();
                    r.g(contextRequireContext2, "requireContext(...)");
                    aVar2.a(contextRequireContext2);
                }
                break;
            case 8:
                RoomManagerListActivity.a aVar3 = RoomManagerListActivity.h;
                Context context = this.mContext;
                r.g(context, "mContext");
                aVar3.a(context);
                break;
            case 9:
                AudioRoomBlackListActivity.a aVar4 = AudioRoomBlackListActivity.i;
                Context context2 = this.mContext;
                r.g(context2, "mContext");
                aVar4.a(context2);
                break;
            case 10:
                a8();
                break;
            case 11:
                FeedbackActivity.a aVar5 = FeedbackActivity.b;
                Context contextRequireContext3 = requireContext();
                r.g(contextRequireContext3, "requireContext(...)");
                aVar5.a(contextRequireContext3);
                break;
        }
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected InputMsgView B6() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        InputMsgView inputMsgView = fragmentVideoMasterRoomDetailBinding.inputLayout;
        r.g(inputMsgView, "inputLayout");
        return inputMsgView;
    }

    @Override // l9.c
    public void C3() {
        PkInviteWaitDialog pkInviteWaitDialog = this.r;
        if (pkInviteWaitDialog != null) { // [ROLE: PK Role]
            r.e(pkInviteWaitDialog);
            pkInviteWaitDialog.Q5(null);
            PkInviteWaitDialog pkInviteWaitDialog2 = this.r;
            r.e(pkInviteWaitDialog2);
            pkInviteWaitDialog2.dismiss();
            this.r = null;
        }
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected LuckyBagFloatView C6() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        LuckyBagFloatView luckyBagFloatView = fragmentVideoMasterRoomDetailBinding.luckyBag;
        r.g(luckyBagFloatView, "luckyBag");
        return luckyBagFloatView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected LuckyPoundView D6() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        LuckyPoundView luckyPoundView = fragmentVideoMasterRoomDetailBinding.luckyPound;
        r.g(luckyPoundView, "luckyPound");
        return luckyPoundView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void D7() {
        FirebaseStatisticManager.onFirebaseEvent("room_click_linkmic");
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        if (fragmentVideoMasterRoomDetailBinding.pkConnectWait.s()) {
            toast(R.string.current_in_pk_during_can_not_open_link);
        } else {
            t9();
        }
    }

    @Override // c9.a
    public void E3() {
        m9();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected LudoGameFloatView E6() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        LudoGameFloatView ludoGameFloatView = fragmentVideoMasterRoomDetailBinding.ludoGame;
        r.g(ludoGameFloatView, "ludoGame");
        return ludoGameFloatView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void E7() {
        if (T8(AvRoomDataManager.get().isInLianMicro(), R.string.current_in_link_during_can_not_open_pk) || T8(AvRoomDataManager.get().isRoomTicketMode(), R.string.current_in_ticket_during_can_not_open_pk)) {
            return;
        }
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        if (T8(fragmentVideoMasterRoomDetailBinding.pkConnectWait.s(), R.string.pk_wait)) {
            return;
        }
        if (AvRoomDataManager.get().isStaredPkState()) {
            PkMatchingDialog pkMatchingDialogA = PkMatchingDialog.h.a();
            pkMatchingDialogA.T5(this);
            showDialogFragment((DialogFragment) pkMatchingDialogA);
        } else {
            HomeRoom staredPkInviteInfo = AvRoomDataManager.get().getStaredPkInviteInfo();
            if (staredPkInviteInfo != null) {
                v9(staredPkInviteInfo);
            } else {
                m9();
            }
        }
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected LudoGameView F6() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        LudoGameView ludoGameView = fragmentVideoMasterRoomDetailBinding.ludoView;
        r.g(ludoGameView, "ludoView");
        return ludoGameView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected MessageOperationView G6() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        MessageOperationView messageOperationView = fragmentVideoMasterRoomDetailBinding.messageOperationView;
        r.g(messageOperationView, "messageOperationView");
        return messageOperationView;
    }

    @Override // c9.a
    public void H0() {
        p9();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected MessageView H6() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        MessageView messageView = fragmentVideoMasterRoomDetailBinding.messageView;
        r.g(messageView, "messageView");
        return messageView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected RoomLevelTaskFloatView J6() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        RoomLevelTaskFloatView roomLevelTaskFloatView = fragmentVideoMasterRoomDetailBinding.roomLevelTask;
        r.g(roomLevelTaskFloatView, "roomLevelTask");
        return roomLevelTaskFloatView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected RoomMissionUpdateView K6() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        RoomMissionUpdateView roomMissionUpdateView = fragmentVideoMasterRoomDetailBinding.roomMissionView;
        r.g(roomMissionUpdateView, "roomMissionView");
        return roomMissionUpdateView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void K7() {
        VideoRoomMasterExitDialog videoRoomMasterExitDialogA = VideoRoomMasterExitDialog.d.a();
        videoRoomMasterExitDialogA.T5(this);
        showDialogFragment((DialogFragment) videoRoomMasterExitDialogA);
    }

    @Override // l9.a
    public void L3() {
        getDialogManager().u(getString(R.string.tip_tips), getString(R.string.failed_to_find_opponent), true, (vf.g.d) null);
    }

    @Override // l9.a
    public void M(int i) {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        fragmentVideoMasterRoomDetailBinding.pkConnectWait.setupPkConnectWaitView(i);
    }

    @Override // c9.a
    public void M2() {
        getDialogManager().D();
        getMvpPresenter().C1();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected TurntableFloatView M6() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        TurntableFloatView turntableFloatView = fragmentVideoMasterRoomDetailBinding.turntable;
        r.g(turntableFloatView, "turntable");
        return turntableFloatView;
    }

    @Override // b8.d
    public void N0() {
        showDialogFragment((DialogFragment) PaidLiveListDetailDialog.o.a());
    }

    @Override // com.kiyo.mobile.room.presenter.video.c
    public void P0() {
        PkPrepareConnectDialog pkPrepareConnectDialogA = PkPrepareConnectDialog.j.a();
        this.u = pkPrepareConnectDialogA;
        r.e(pkPrepareConnectDialogA);
        pkPrepareConnectDialogA.V5(this);
        showDialogFragment((DialogFragment) this.u);
    }

    @Override // c9.a
    public void Q0(HomeRoom homeRoom) {
        r.h(homeRoom, "homeRoom");
        getDialogManager().D();
        getMvpPresenter().v1(homeRoom);
    }

    @Override // com.kiyo.mobile.room.presenter.video.c
    public void S4(RoomTicketInfo roomTicketInfo) {
        if (roomTicketInfo == null) {
            return;
        }
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        fragmentVideoMasterRoomDetailBinding.rtdView.m(roomTicketInfo.getTotalCount(), getMvpPresenter().i1());
    }

    @Override // b8.d
    public void V3() {
        w9();
    }

    @Override // b8.h
    public void Y(final GiftInfo giftInfo) {
        r.h(giftInfo, "giftInfo");
        final RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null) {
            return;
        }
        getDialogManager().z(getString(R.string.please_confirm_start_fee_room), true, new vf.g.c() { // from class: j8.k
            public final void a() {
                VideoRoomMasterDetailFragment.d9(this.a, giftInfo, roomInfoT);
            }
        });
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void Y7() {
        RoomFunctionDialog roomFunctionDialog = new RoomFunctionDialog();
        roomFunctionDialog.e6(3);
        roomFunctionDialog.Y5(this);
        showDialogFragment((DialogFragment) roomFunctionDialog);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public VideoMasterBottomView t6() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        VideoMasterBottomView videoMasterBottomView = fragmentVideoMasterRoomDetailBinding.bottomView;
        r.g(videoMasterBottomView, "bottomView");
        return videoMasterBottomView;
    }

    @Override // l9.a
    public void Z() {
        getDialogManager().z(getString(R.string.confirm_to_cancel_pk), true, new vf.g.c() { // from class: j8.l
            public final void a() {
                VideoRoomMasterDetailFragment.i9(this.a);
            }
        });
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public AppCompatImageView y6() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        AppCompatImageView appCompatImageView = fragmentVideoMasterRoomDetailBinding.icRoomYouxi;
        r.g(appCompatImageView, "icRoomYouxi");
        return appCompatImageView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public VideoMicroView I6() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        VideoMicroView videoMicroView = fragmentVideoMasterRoomDetailBinding.microContainer;
        r.g(videoMicroView, "microContainer");
        return videoMicroView;
    }

    @Override // b8.d
    public void b5(int i) {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        fragmentVideoMasterRoomDetailBinding.rtdView.m(i, getMvpPresenter().i1());
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public DrawableTextView L6() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        DrawableTextView drawableTextView = fragmentVideoMasterRoomDetailBinding.tvTopTime;
        r.g(drawableTextView, "tvTopTime");
        return drawableTextView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        r.h(layoutInflater, "inflater");
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBindingInflate = FragmentVideoMasterRoomDetailBinding.inflate(layoutInflater, viewGroup, false);
        this.q = fragmentVideoMasterRoomDetailBindingInflate;
        this.p = true;
        if (fragmentVideoMasterRoomDetailBindingInflate == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBindingInflate = null;
        }
        ConstraintLayout constraintLayout = fragmentVideoMasterRoomDetailBindingInflate.getRoot();
        r.g(constraintLayout, "getRoot(...)");
        return constraintLayout;
    }

    @Override // c9.l
    public void d2(int i) {
        RoomQueueInfo roomQueueInfoW = getMvpPresenter().W(i);
        if ((roomQueueInfoW != null ? roomQueueInfoW.mChatRoomMember : null) != null && roomQueueInfoW.mRoomMicInfo != null && getMvpPresenter() != null) {
            getMvpPresenter().H0(i, roomQueueInfoW.mRoomMicInfo.isMicMute());
            return;
        }
        LogUtil.d(((AbstractMvpFragment) this).TAG, "OnMicroStateChangedListener : microPosition : " + i + " ; roomQueueInfo == null");
    }

    @Override // c9.a
    public void d3() {
        o9();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return -1;
    }

    @Override // c9.a
    public void i0() {
        n9();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void j6() {
        super.j6();
        this.o = true;
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        fragmentVideoMasterRoomDetailBinding.microContainer.m();
        RoomCommonTipDialog roomCommonTipDialog = this.v;
        if (roomCommonTipDialog != null) {
            r.e(roomCommonTipDialog);
            roomCommonTipDialog.dismiss();
            this.v = null;
        }
        RoomCommonTipDialog roomCommonTipDialogB = RoomCommonTipDialog.a.b(RoomCommonTipDialog.f, 0, 1, null);
        this.v = roomCommonTipDialogB;
        showDialogFragment((DialogFragment) roomCommonTipDialogB);
        getMvpPresenter().t1(false, -1);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void k6() {
        super.k6();
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        fragmentVideoMasterRoomDetailBinding.microContainer.n();
        getMvpPresenter().t1(true, -1);
    }

    @Override // com.kiyo.mobile.room.avroom.widget.micro.c2
    public void l0(int i) {
        LogUtil.i("room_log ---> IM", "videoOwnerMicroViewDelegateRtcRenderError --> microPosition : " + i + " ; stopCurrentPk : false.");
        toast(getString(R.string.pk_render_video_error));
        getMvpPresenter().D1(false);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onDestroyView() {
        W8();
        V8();
        StickerGiftManager.clearStickerGiftQueue();
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = null;
        if (this.t != null) {
            Handler delayHandler = AvRoomDataManager.get().getDelayHandler();
            Runnable runnable = this.t;
            r.e(runnable);
            delayHandler.removeCallbacks(runnable);
            this.t = null;
        }
        if (this.p) {
            mc.b bVarH = mc.b.h();
            FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding2 = this.q;
            if (fragmentVideoMasterRoomDetailBinding2 == null) {
                r.z("mBinding");
            } else {
                fragmentVideoMasterRoomDetailBinding = fragmentVideoMasterRoomDetailBinding2;
            }
            bVarH.g(fragmentVideoMasterRoomDetailBinding.lianMicFrame);
        }
        super.onDestroyView();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void onResume() {
        super.onResume();
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = null;
        if (this.o) {
            FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding2 = this.q;
            if (fragmentVideoMasterRoomDetailBinding2 == null) {
                r.z("mBinding");
                fragmentVideoMasterRoomDetailBinding2 = null;
            }
            fragmentVideoMasterRoomDetailBinding2.microContainer.n();
        } else {
            this.o = true;
        }
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding3 = this.q;
        if (fragmentVideoMasterRoomDetailBinding3 == null) {
            r.z("mBinding");
        } else {
            fragmentVideoMasterRoomDetailBinding = fragmentVideoMasterRoomDetailBinding3;
        }
        fragmentVideoMasterRoomDetailBinding.musicPlay.X();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment, com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void onSetListener() {
        super.onSetListener();
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding2 = null;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        fragmentVideoMasterRoomDetailBinding.rtdView.setOnClickListener(new View.OnClickListener() { // from class: j8.h
            public final void onClick(View view) {
                VideoRoomMasterDetailFragment.c9(this.a, view);
            }
        });
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding3 = this.q;
        if (fragmentVideoMasterRoomDetailBinding3 == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding3 = null;
        }
        fragmentVideoMasterRoomDetailBinding3.pkConnectWait.q(this);
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding4 = this.q;
        if (fragmentVideoMasterRoomDetailBinding4 == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding4 = null;
        }
        fragmentVideoMasterRoomDetailBinding4.microContainer.h(this);
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding5 = this.q;
        if (fragmentVideoMasterRoomDetailBinding5 == null) {
            r.z("mBinding");
        } else {
            fragmentVideoMasterRoomDetailBinding2 = fragmentVideoMasterRoomDetailBinding5;
        }
        fragmentVideoMasterRoomDetailBinding2.pkPageInfo.D(this);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onViewCreated(View view, Bundle bundle) {
        r.h(view, "view");
        super.onViewCreated(view, bundle);
        if (this.p) {
            mc.b bVarH = mc.b.h();
            FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
            if (fragmentVideoMasterRoomDetailBinding == null) {
                r.z("mBinding");
                fragmentVideoMasterRoomDetailBinding = null;
            }
            bVarH.f(fragmentVideoMasterRoomDetailBinding.lianMicFrame);
        }
    }

    @Override // com.kiyo.mobile.room.presenter.video.c
    public void p1() {
        PkPrepareConnectDialog pkPrepareConnectDialog = this.u;
        if (pkPrepareConnectDialog != null) {
            r.e(pkPrepareConnectDialog);
            pkPrepareConnectDialog.dismiss();
            this.u = null;
        }
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        PkConnectWaitView.u(fragmentVideoMasterRoomDetailBinding.pkConnectWait, 0, 1, null);
    }

    @Override // l9.a
    public void r() {
        getDialogManager().z(getString(R.string.confirm_stop_pk), true, new vf.g.c() { // from class: j8.j
            public final void a() {
                VideoRoomMasterDetailFragment.j9(this.a);
            }
        });
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void r6() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding2 = null;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        cVar.p(fragmentVideoMasterRoomDetailBinding.clMasterRoot);
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding3 = this.q;
        if (fragmentVideoMasterRoomDetailBinding3 == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding3 = null;
        }
        cVar.r(R.id.space_top, 3, fragmentVideoMasterRoomDetailBinding3.clMasterRoot.getId(), 3, f.f(requireContext()));
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding4 = this.q;
        if (fragmentVideoMasterRoomDetailBinding4 == null) {
            r.z("mBinding");
        } else {
            fragmentVideoMasterRoomDetailBinding2 = fragmentVideoMasterRoomDetailBinding4;
        }
        cVar.i(fragmentVideoMasterRoomDetailBinding2.clMasterRoot);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected DrawableTextView r8() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        DrawableTextView drawableTextView = fragmentVideoMasterRoomDetailBinding.tvHour;
        r.g(drawableTextView, "tvHour");
        return drawableTextView;
    }

    @Override // com.kiyo.mobile.room.presenter.video.c
    public void s(HomeRoom homeRoom) {
        r.h(homeRoom, "homeRoom");
        AvRoomDataManager.get().setStaredPkInviteInfo(homeRoom);
        Handler delayHandler = AvRoomDataManager.get().getDelayHandler();
        Runnable runnable = this.t;
        r.e(runnable);
        delayHandler.postDelayed(runnable, 20000L);
        v9(homeRoom);
    }

    @Override // c9.a
    public void s3() {
        this.s = null;
    }

    @Override // c9.a
    public void s4(HomeRoom homeRoom) {
        r.h(homeRoom, "homeRoom");
        getDialogManager().D();
        getMvpPresenter().x1(homeRoom);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected RoomBannerViewPager s6() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        RoomBannerViewPager roomBannerViewPager = fragmentVideoMasterRoomDetailBinding.icRoomBanner;
        r.g(roomBannerViewPager, "icRoomBanner");
        return roomBannerViewPager;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public boolean s7() {
        if (!isResumed()) {
            return false;
        }
        GiftPagerSelector giftPagerSelectorZ6 = z6();
        if (giftPagerSelectorZ6 == null) {
            K7();
            return true;
        }
        if (giftPagerSelectorZ6.d0()) {
            giftPagerSelectorZ6.W();
            return true;
        }
        K7();
        return true;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected MicroUserInfoView s8() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        MicroUserInfoView microUserInfoView = fragmentVideoMasterRoomDetailBinding.mivInfo;
        r.g(microUserInfoView, "mivInfo");
        return microUserInfoView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected VideoOnlineMembersView t8() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        VideoOnlineMembersView videoOnlineMembersView = fragmentVideoMasterRoomDetailBinding.onlineView;
        r.g(videoOnlineMembersView, "onlineView");
        return videoOnlineMembersView;
    }

    @Override // v7.g
    public void u4() {
        if (AvRoomDataManager.get().isStaredPkState()) {
            getDialogManager().z(getString(R.string.pk_during_quit_room_tip), true, new vf.g.c() { // from class: j8.m
                public final void a() {
                    VideoRoomMasterDetailFragment.y9(this.a);
                }
            });
        } else {
            LogUtil.i("room_log ---> IM", "exit room -- 用户主动退出房间。");
            p8();
        }
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected CoinRainBannerView u6() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        CoinRainBannerView coinRainBannerView = fragmentVideoMasterRoomDetailBinding.coinRainBanner;
        r.g(coinRainBannerView, "coinRainBanner");
        return coinRainBannerView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment, com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void u7(RoomInfo roomInfo) {
        r.h(roomInfo, "roomInfo");
        super.u7(roomInfo);
        S8(roomInfo);
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        fragmentVideoMasterRoomDetailBinding.bottomView.M();
        D1();
        getMvpPresenter().k1();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected PkPageDetailView u8() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        return fragmentVideoMasterRoomDetailBinding.pkPageInfo;
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void v3(RoomMicroApplyInfo roomMicroApplyInfo) {
        SparseArray sparseArray;
        r.h(roomMicroApplyInfo, "roomMicroApplyInfo");
        int total = roomMicroApplyInfo.getTotal();
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = null;
        if (total > 0 && (sparseArray = AvRoomDataManager.get().mMicQueueMemberMap) != null) {
            if (sparseArray.size() <= 0) {
                sparseArray = null;
            }
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    IMChatRoomMember iMChatRoomMember = ((RoomQueueInfo) sparseArray.valueAt(i)).mChatRoomMember;
                    if (iMChatRoomMember != null) {
                        Number numberValueOf = Long.valueOf(iMChatRoomMember.getLongAccount());
                        if (numberValueOf.longValue() <= 0) {
                            numberValueOf = null;
                        }
                        if (numberValueOf != null) {
                            long jLongValue = numberValueOf.longValue();
                            int size2 = roomMicroApplyInfo.getApplyList().size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                if (jLongValue == ((MicroApplyInfo) roomMicroApplyInfo.getApplyList().get(i2)).getUid()) {
                                    total--;
                                }
                            }
                        }
                    }
                }
            }
        }
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding2 = this.q;
        if (fragmentVideoMasterRoomDetailBinding2 == null) {
            r.z("mBinding");
        } else {
            fragmentVideoMasterRoomDetailBinding = fragmentVideoMasterRoomDetailBinding2;
        }
        fragmentVideoMasterRoomDetailBinding.bottomView.N(!getMvpPresenter().s0(), total > 0);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected CoinRainSuccessView v6() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        CoinRainSuccessView coinRainSuccessView = fragmentVideoMasterRoomDetailBinding.coinRainSuccessView;
        r.g(coinRainSuccessView, "coinRainSuccessView");
        return coinRainSuccessView;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x010e  */
    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment, com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void v7(RoomEvent roomEvent) {
        r.h(roomEvent, "roomEvent");
        if (getMvpPresenter() != null) {
            int event = roomEvent.getEvent();
            if (event != 1) {
                if (event == 6) {
                    getMvpPresenter().k1();
                    V8();
                } else if (event == 9) {
                    V8();
                    h9();
                } else if (event == 41) {
                    getMvpPresenter().k1();
                    V8();
                    if (AvRoomDataManager.get().hasMemberInPk()) {
                        h9();
                    }
                } else if (event == 119) {
                    LogUtil.i("room_log ---> IM", "exit room --VIDEO_ROOM_SWITCH_BACKGROUND_TIMEOUT -- 用户切换到后台超过两分钟导致的退房处理。");
                    p8();
                } else if (event == 66) {
                    Bundle renderBundle = roomEvent.getRenderBundle();
                    r.g(renderBundle, "getRenderBundle(...)");
                    e9(renderBundle);
                } else if (event == 67) {
                    String roomId = roomEvent.getRoomId();
                    String clientType = roomEvent.getClientType();
                    RoomInfo roomInfoT = getMvpPresenter().T();
                    if (roomInfoT != null) {
                        r.e(roomId);
                        if (Long.parseLong(roomId) == roomInfoT.getRoomId()) {
                            r.e(clientType);
                            if (Integer.parseInt(clientType) == 1) {
                                LogUtil.i("room_log ---> IM", "exit room -- CODE_FORCE_ON_LIVE clientType : " + clientType);
                                X8();
                            }
                        }
                    }
                } else if (event == 86) {
                    g9(roomEvent);
                } else if (event == 87) {
                    f9(roomEvent);
                } else if (event == 104 || event == 105) {
                    V8();
                    h9();
                } else if (event == 113) {
                    k9(roomEvent);
                } else if (event != 114) {
                    switch (event) {
                        case 54:
                            boolean zIsLianMicroAgree = roomEvent.isLianMicroAgree();
                            getMvpPresenter().V0(false);
                            getMvpPresenter().W0(zIsLianMicroAgree);
                            break;
                        case 55:
                            r9(roomEvent.getRoomMicroApplyInfo());
                            RoomMicroApplyInfo roomMicroApplyInfo = roomEvent.getRoomMicroApplyInfo();
                            r.g(roomMicroApplyInfo, "getRoomMicroApplyInfo(...)");
                            v3(roomMicroApplyInfo);
                            break;
                        case 56:
                        case 57:
                            RoomMicroApplyInfo roomMicroApplyInfo2 = roomEvent.getRoomMicroApplyInfo();
                            r.g(roomMicroApplyInfo2, "getRoomMicroApplyInfo(...)");
                            v3(roomMicroApplyInfo2);
                            break;
                    }
                } else {
                    l9(roomEvent.getHomeRoom());
                }
            } else if (AvRoomDataManager.get().hasMemberInPk()) {
                h9();
            }
        }
        super.v7(roomEvent);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected DrawableTextView v8() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        DrawableTextView drawableTextView = fragmentVideoMasterRoomDetailBinding.tvContributeNum;
        r.g(drawableTextView, "tvContributeNum");
        return drawableTextView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected CoinRainView w6() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        CoinRainView coinRainView = fragmentVideoMasterRoomDetailBinding.coinRainView;
        r.g(coinRainView, "coinRainView");
        return coinRainView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected ComingMsgView x6() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        ComingMsgView comingMsgView = fragmentVideoMasterRoomDetailBinding.cmvMsg;
        r.g(comingMsgView, "cmvMsg");
        return comingMsgView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected RecycledImageView x8() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        RecycledImageView recycledImageView = fragmentVideoMasterRoomDetailBinding.ivMission;
        r.g(recycledImageView, "ivMission");
        return recycledImageView;
    }

    @Override // c9.a
    public void y4(HomeRoom homeRoom) {
        r.h(homeRoom, "homeRoom");
        getDialogManager().D();
        getMvpPresenter().w1(homeRoom);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected GiftPagerSelector z6() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.q;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterRoomDetailBinding = null;
        }
        GiftPagerSelector giftPagerSelector = fragmentVideoMasterRoomDetailBinding.giftSelector;
        r.g(giftPagerSelector, "giftSelector");
        return giftPagerSelector;
    }
}