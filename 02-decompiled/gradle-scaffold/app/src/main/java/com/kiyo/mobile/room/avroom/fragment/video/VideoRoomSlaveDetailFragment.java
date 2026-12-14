package com.kiyo.mobile.room.avroom.fragment.video;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.DialogFragment;
import b8.h;
import b8.k;
import com.blankj.utilcode.util.ToastUtils;
import com.juxiao.androidx.widget.DrawableTextView;
import com.juxiao.library_utils.log.LogUtil;
import com.juxiao.screen.ConstraintRootView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.activity.AudioRoomBlackListActivity;
import com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity;
import com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity;
import com.kiyo.mobile.room.avroom.dialog.paid.PaidLiveDetailDialog;
import com.kiyo.mobile.room.avroom.dialog.paid.PaidLiveListDetailDialog;
import com.kiyo.mobile.room.avroom.dialog.paid.PaidLivePrepareDialog;
import com.kiyo.mobile.room.avroom.dialog.paid.SendFeeRoomGiftDialog;
import com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment;
import com.kiyo.mobile.room.avroom.other.ButtonItemFactory;
import com.kiyo.mobile.room.avroom.widget.bottom.VideoSlaveBottomView;
import com.kiyo.mobile.room.avroom.widget.coinRain.CoinRainBannerView;
import com.kiyo.mobile.room.avroom.widget.coinRain.CoinRainSuccessView;
import com.kiyo.mobile.room.avroom.widget.coinRain.CoinRainView;
import com.kiyo.mobile.room.avroom.widget.dialog.RoomFunctionDialog;
import com.kiyo.mobile.room.avroom.widget.enter.ComingMsgView;
import com.kiyo.mobile.room.avroom.widget.enter.LoadTransitionView;
import com.kiyo.mobile.room.avroom.widget.game.LudoGameFloatView;
import com.kiyo.mobile.room.avroom.widget.game.LudoGameView;
import com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView;
import com.kiyo.mobile.room.avroom.widget.level.RoomLevelTaskFloatView;
import com.kiyo.mobile.room.avroom.widget.link.MicroUserInfoView;
import com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView;
import com.kiyo.mobile.room.avroom.widget.micro.VideoMicroView;
import com.kiyo.mobile.room.avroom.widget.micro.c2;
import com.kiyo.mobile.room.avroom.widget.micro.i1;
import com.kiyo.mobile.room.avroom.widget.msg.InputMsgView;
import com.kiyo.mobile.room.avroom.widget.msg.MessageOperationView;
import com.kiyo.mobile.room.avroom.widget.msg.MessageView;
import com.kiyo.mobile.room.avroom.widget.online.VideoOnlineMembersView;
import com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView;
import com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView;
import com.kiyo.mobile.room.avroom.widget.room.RoomBannerViewPager;
import com.kiyo.mobile.room.avroom.widget.room.RoomMissionUpdateView;
import com.kiyo.mobile.room.avroom.widget.turntable.TurntableFloatView;
import com.kiyo.mobile.room.gift.widget.GiftPagerSelector;
import com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity;
import com.kiyo.mobile.ui.wallet.activity.WalletHalfScreenActivity;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.FragmentVideoSlaveRoomDetailBinding;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.BlockInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_core.bean.gift.IGiftCore;
import com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionBean;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.RoomTicketInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_core.room.attention.IRoomAttentionClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.r;
import n8.q;
import vf.g;

@lf.b(VideoRoomDetailPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Co-Host / Slave
 * Detected Roles: Self / Owner View, Video Live Room (Camera / Stream), Room Slave / Co-Host / Audience Perspective, VIP / Noble / CP Couple / Paid Access
 * Self / Owner View Signals: isOwner, wallet, WalletHalfScreenActivity
 * Domain Role Signals: PaidLiveDetailDialog, PaidLiveListDetailDialog, PaidLivePrepareDialog, isRoomOwner, paidLivePrepareDialogA, paidLiveDetailDialogA
 * Key Role Branches:
 *   - L424 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner(j) && i == 2 && i2 == 2) {
 *   - L1428 [Host / Master / Slave]: if (micPosition != 999) {
 */
public class VideoRoomSlaveDetailFragment extends VideoRoomDetailFragment implements c2, k, h, b8.d {
    public static final a w = new a(null);
    private BaseCustomDialogFragment o;
    private com.juxiao.screen.a p;
    private int q;
    private int r;
    private String s;
    private boolean t;
    private FragmentVideoSlaveRoomDetailBinding u;
    private final com.kiyo.mobile.room.avroom.dialog.apply.a.InterfaceC٠٠٠٩a v = new d();

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final VideoRoomSlaveDetailFragment a(long j, int i, String str) {
            Bundle bundle = new Bundle();
            VideoRoomSlaveDetailFragment videoRoomSlaveDetailFragment = new VideoRoomSlaveDetailFragment();
            bundle.putLong("ROOM_UID", j);
            bundle.putInt("ROOM_TYPE", i);
            bundle.putString("ROOM_COVER", str);
            videoRoomSlaveDetailFragment.setArguments(bundle);
            return videoRoomSlaveDetailFragment;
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
                iArr[RoomFunctionEnum.ROOM_BEAUTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_TICKET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_SETTING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_BLACK_LIST.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_SHARE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_FEEDBACK.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            a = iArr;
        }
    }

    public static final class c implements com.juxiao.screen.b {
        c() {
        }

        @Override // com.juxiao.screen.b
        public void a() {
            FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = VideoRoomSlaveDetailFragment.this.u;
            FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding2 = null;
            if (fragmentVideoSlaveRoomDetailBinding == null) {
                r.z("mBinding");
                fragmentVideoSlaveRoomDetailBinding = null;
            }
            fragmentVideoSlaveRoomDetailBinding.clearScreenView.o();
            AvRoomDataManager.get().setNotClearScreen(false);
            FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding3 = VideoRoomSlaveDetailFragment.this.u;
            if (fragmentVideoSlaveRoomDetailBinding3 == null) {
                r.z("mBinding");
                fragmentVideoSlaveRoomDetailBinding3 = null;
            }
            fragmentVideoSlaveRoomDetailBinding3.icRoomSendGift.setVisibility(0);
            FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding4 = VideoRoomSlaveDetailFragment.this.u;
            if (fragmentVideoSlaveRoomDetailBinding4 == null) {
                r.z("mBinding");
            } else {
                fragmentVideoSlaveRoomDetailBinding2 = fragmentVideoSlaveRoomDetailBinding4;
            }
            fragmentVideoSlaveRoomDetailBinding2.icRoomSendGift.G();
        }

        @Override // com.juxiao.screen.b
        public void b(int i) {
            FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = null;
            if (i >= (VideoRoomSlaveDetailFragment.this.r - VideoRoomSlaveDetailFragment.this.q) - 50) {
                FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding2 = VideoRoomSlaveDetailFragment.this.u;
                if (fragmentVideoSlaveRoomDetailBinding2 == null) {
                    r.z("mBinding");
                    fragmentVideoSlaveRoomDetailBinding2 = null;
                }
                fragmentVideoSlaveRoomDetailBinding2.icRoomSendGift.setVisibility(0);
                FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding3 = VideoRoomSlaveDetailFragment.this.u;
                if (fragmentVideoSlaveRoomDetailBinding3 == null) {
                    r.z("mBinding");
                } else {
                    fragmentVideoSlaveRoomDetailBinding = fragmentVideoSlaveRoomDetailBinding3;
                }
                fragmentVideoSlaveRoomDetailBinding.icRoomSendGift.G();
                return;
            }
            FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding4 = VideoRoomSlaveDetailFragment.this.u;
            if (fragmentVideoSlaveRoomDetailBinding4 == null) {
                r.z("mBinding");
                fragmentVideoSlaveRoomDetailBinding4 = null;
            }
            fragmentVideoSlaveRoomDetailBinding4.icRoomSendGift.setVisibility(8);
            FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding5 = VideoRoomSlaveDetailFragment.this.u;
            if (fragmentVideoSlaveRoomDetailBinding5 == null) {
                r.z("mBinding");
            } else {
                fragmentVideoSlaveRoomDetailBinding = fragmentVideoSlaveRoomDetailBinding5;
            }
            fragmentVideoSlaveRoomDetailBinding.icRoomSendGift.M();
        }

        @Override // com.juxiao.screen.b
        public boolean c() {
            return VideoRoomSlaveDetailFragment.this.z6().d0() || VideoRoomSlaveDetailFragment.this.D6().E() || VideoRoomSlaveDetailFragment.this.E6().d() || VideoRoomSlaveDetailFragment.this.t8().j();
        }

        @Override // com.juxiao.screen.b
        public void d() {
            AvRoomDataManager.get().setNotClearScreen(true);
        }
    }

    public static final class d implements com.kiyo.mobile.room.avroom.dialog.apply.a.InterfaceC٠٠٠٩a {
        d() {
        }

        @Override // com.kiyo.mobile.room.avroom.dialog.apply.a.InterfaceC٠٠٠٩a
        public void H1() {
            VideoRoomSlaveDetailFragment.this.getDialogManager().D();
            VideoRoomSlaveDetailFragment.this.getMvpPresenter().d1();
        }

        @Override // com.kiyo.mobile.room.avroom.dialog.apply.a.InterfaceC٠٠٠٩a
        public void b2() {
            FirebaseStatisticManager.onFirebaseEvent("video_room_apply_audio_mic");
            BlockInfo blockUpMicInfo = AvRoomDataManager.get().getBlockUpMicInfo();
            if (blockUpMicInfo != null) {
                VideoRoomSlaveDetailFragment.this.Z4(true, blockUpMicInfo, null);
                return;
            }
            VideoRoomSlaveDetailFragment videoRoomSlaveDetailFragment = VideoRoomSlaveDetailFragment.this;
            videoRoomSlaveDetailFragment.getDialogManager().D();
            videoRoomSlaveDetailFragment.getMvpPresenter().c1(0);
        }

        @Override // com.kiyo.mobile.room.avroom.dialog.apply.a.InterfaceC٠٠٠٩a
        public void w3() {
            FirebaseStatisticManager.onFirebaseEvent("video_room_apply_video_mic");
            BlockInfo blockUpMicInfo = AvRoomDataManager.get().getBlockUpMicInfo();
            if (blockUpMicInfo != null) {
                VideoRoomSlaveDetailFragment.this.Z4(true, blockUpMicInfo, null);
                return;
            }
            VideoRoomSlaveDetailFragment videoRoomSlaveDetailFragment = VideoRoomSlaveDetailFragment.this;
            videoRoomSlaveDetailFragment.getDialogManager().D();
            videoRoomSlaveDetailFragment.getMvpPresenter().c1(1);
        }
    }

    public static final class e extends qf.c {
        e() {
        }

        public void singleClick(View view) {
            r.h(view, "v");
            VideoRoomSlaveDetailFragment.this.M7();
        }
    }

    public static final class f implements g.c {
        f() {
        }

        public void a() {
            WalletHalfScreenActivity.a aVar = WalletHalfScreenActivity.r;
            Context contextRequireContext = VideoRoomSlaveDetailFragment.this.requireContext();
            r.g(contextRequireContext, "requireContext(...)");
            WalletHalfScreenActivity.a.b(aVar, contextRequireContext, true, false, 4, null);
        }

        public void onCancel() {
            VideoRoomSlaveDetailFragment.this.getMvpPresenter().R();
        }
    }

    private final void a9(RoomInfo roomInfo) {
        if (roomInfo.isOpenFeeRoom()) {
            getMvpPresenter().m1(roomInfo);
        }
    }

    private final void b9(RoomInfo roomInfo) {
        boolean zIsOuterTube = getMvpPresenter().isOuterTube();
        LogUtil.i("room_log ---> IM", "checkFeeRoomStatus --> outerTube : " + zIsOuterTube);
        LogUtil.i("room_log ---> IM", "checkFeeRoomStatus --> isOpenFeeRoom : " + roomInfo.isOpenFeeRoom());
        LogUtil.i("room_log ---> IM", "checkFeeRoomStatus --> enterRoomGiftInfo != null : " + (roomInfo.getEnterRoomGift() != null));
        LogUtil.i("room_log ---> IM", "checkFeeRoomStatus --> getPaidRoomTicketsState : " + AvRoomDataManager.get().getPaidRoomTicketsState());
        if (zIsOuterTube || !roomInfo.isPaidRoomTicketState()) {
            return;
        }
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        LoadTransitionView loadTransitionView = fragmentVideoSlaveRoomDetailBinding.ltView;
        Context contextRequireContext = requireContext();
        r.g(contextRequireContext, "requireContext(...)");
        loadTransitionView.u(contextRequireContext, true);
        RtcEngineManager.get().setRemoteMute(true);
        GiftInfo enterRoomGift = roomInfo.getEnterRoomGift();
        SendFeeRoomGiftDialog.a aVar = SendFeeRoomGiftDialog.n;
        int giftId = enterRoomGift.getGiftId();
        String giftUrl = enterRoomGift.getGiftUrl();
        r.g(giftUrl, "getGiftUrl(...)");
        SendFeeRoomGiftDialog sendFeeRoomGiftDialogA = aVar.a(giftId, giftUrl, enterRoomGift.getGoldPrice());
        sendFeeRoomGiftDialogA.P5(this);
        showDialogFragment((DialogFragment) sendFeeRoomGiftDialogA);
    }

    private final View[] c9() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding2 = null;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        View view = fragmentVideoSlaveRoomDetailBinding.bottomView;
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding3 = this.u;
        if (fragmentVideoSlaveRoomDetailBinding3 == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding3 = null;
        }
        View view2 = fragmentVideoSlaveRoomDetailBinding3.mivInfo;
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding4 = this.u;
        if (fragmentVideoSlaveRoomDetailBinding4 == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding4 = null;
        }
        View view3 = fragmentVideoSlaveRoomDetailBinding4.onlineView;
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding5 = this.u;
        if (fragmentVideoSlaveRoomDetailBinding5 == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding5 = null;
        }
        View view4 = fragmentVideoSlaveRoomDetailBinding5.tvContributeNum;
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding6 = this.u;
        if (fragmentVideoSlaveRoomDetailBinding6 == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding6 = null;
        }
        View view5 = fragmentVideoSlaveRoomDetailBinding6.icRoomBanner;
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding7 = this.u;
        if (fragmentVideoSlaveRoomDetailBinding7 == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding7 = null;
        }
        View view6 = fragmentVideoSlaveRoomDetailBinding7.messageView;
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding8 = this.u;
        if (fragmentVideoSlaveRoomDetailBinding8 == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding8 = null;
        }
        View view7 = fragmentVideoSlaveRoomDetailBinding8.tvHour;
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding9 = this.u;
        if (fragmentVideoSlaveRoomDetailBinding9 == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding9 = null;
        }
        View view8 = fragmentVideoSlaveRoomDetailBinding9.clearScreenView;
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding10 = this.u;
        if (fragmentVideoSlaveRoomDetailBinding10 == null) {
            r.z("mBinding");
        } else {
            fragmentVideoSlaveRoomDetailBinding2 = fragmentVideoSlaveRoomDetailBinding10;
        }
        return new View[]{view, view2, view3, view4, view5, view6, view7, view8, fragmentVideoSlaveRoomDetailBinding2.ivMission, D6()};
    }

    private final void e9() {
        final RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null) {
            return;
        }
        getDialogManager().z(getString(R.string.official_kick_out_anchor_tip), true, new g.c() { // from class: j8.t
            public final void a() {
                VideoRoomSlaveDetailFragment.f9(this.a, roomInfoT);
            }
        });
    }

    public static final void f9(VideoRoomSlaveDetailFragment videoRoomSlaveDetailFragment, RoomInfo roomInfo) {
        videoRoomSlaveDetailFragment.getDialogManager().D();
        videoRoomSlaveDetailFragment.getMvpPresenter().s1(roomInfo.getRoomId());
    }

    public static final void g9(VideoRoomSlaveDetailFragment videoRoomSlaveDetailFragment) {
        LogUtil.i("room_log ---> IM", "Room guest exit room.");
        videoRoomSlaveDetailFragment.getMvpPresenter().R();
    }

    public static final void h9(VideoRoomSlaveDetailFragment videoRoomSlaveDetailFragment, View view) {
        videoRoomSlaveDetailFragment.u9();
    }

    public static final void i9(VideoRoomSlaveDetailFragment videoRoomSlaveDetailFragment, GiftInfo giftInfo, RoomInfo roomInfo) {
        videoRoomSlaveDetailFragment.getDialogManager().D();
        videoRoomSlaveDetailFragment.getMvpPresenter().f1(true, giftInfo.getGiftId(), roomInfo);
    }

    private final void j9(RoomEvent roomEvent) {
        Bundle renderBundle = roomEvent.getRenderBundle();
        r.g(renderBundle, "getRenderBundle(...)");
        long j = renderBundle.getLong("KEY_UID", 0L);
        int i = renderBundle.getInt("KEY_FRAME_TYPE", 1);
        int i2 = renderBundle.getInt("KEY_RENDER_RESOURCE", 1);
        if (AvRoomDataManager.get().isRoomOwner(j) && i == 2 && i2 == 2) { // [ROLE: Host / Master / Slave]
            FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
            FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding2 = null;
            if (fragmentVideoSlaveRoomDetailBinding == null) {
                r.z("mBinding");
                fragmentVideoSlaveRoomDetailBinding = null;
            }
            fragmentVideoSlaveRoomDetailBinding.enterTransitionView.setupEnterTransitionView(false);
            FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding3 = this.u;
            if (fragmentVideoSlaveRoomDetailBinding3 == null) {
                r.z("mBinding");
            } else {
                fragmentVideoSlaveRoomDetailBinding2 = fragmentVideoSlaveRoomDetailBinding3;
            }
            LoadTransitionView loadTransitionView = fragmentVideoSlaveRoomDetailBinding2.ltView;
            Context contextRequireContext = requireContext();
            r.g(contextRequireContext, "requireContext(...)");
            LoadTransitionView.s(loadTransitionView, contextRequireContext, false, null, 4, null);
        }
    }

    private final void k9(RoomEvent roomEvent) {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        fragmentVideoSlaveRoomDetailBinding.rtdView.m(roomEvent.getFeeRoomReceiveSum(), getMvpPresenter().i1());
    }

    private final void l9(RoomEvent roomEvent) {
        if (AvRoomDataManager.get().isRoomAdmin()) {
            RoomInfo roomInfoT = getMvpPresenter().T();
            GiftInfo giftInfoFindGiftInfoById = CoreManager.getCore(IGiftCore.class).findGiftInfoById(roomEvent.getGiftId());
            if (giftInfoFindGiftInfoById == null || roomInfoT == null) {
                return;
            }
            roomInfoT.setEnterRoomGift(giftInfoFindGiftInfoById);
            roomInfoT.setFeeRoomStatus(roomEvent.getStatus());
            FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
            if (fragmentVideoSlaveRoomDetailBinding == null) {
                r.z("mBinding");
                fragmentVideoSlaveRoomDetailBinding = null;
            }
            fragmentVideoSlaveRoomDetailBinding.rtdView.m(0, roomInfoT.isOpenFeeRoom());
            return;
        }
        UserInfo currentUserInfo = getMvpPresenter().getCurrentUserInfo();
        if (currentUserInfo == null || !currentUserInfo.isOuterTube()) {
            RoomInfo roomInfoT2 = getMvpPresenter().T();
            GiftInfo giftInfoFindGiftInfoById2 = CoreManager.getCore(IGiftCore.class).findGiftInfoById(roomEvent.getGiftId());
            if (giftInfoFindGiftInfoById2 == null || roomInfoT2 == null) {
                return;
            }
            roomInfoT2.setEnterRoomGift(giftInfoFindGiftInfoById2);
            roomInfoT2.setFeeRoomStatus(roomEvent.getStatus());
            if (roomInfoT2.isOpenFeeRoom()) {
                getMvpPresenter().g1(roomInfoT2, giftInfoFindGiftInfoById2);
            }
        }
    }

    private final void m9() {
        RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null) {
            return;
        }
        if (AvRoomDataManager.get().isStaredPkState()) {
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

    public static final void n9(VideoRoomSlaveDetailFragment videoRoomSlaveDetailFragment) {
        videoRoomSlaveDetailFragment.getMvpPresenter().C0(videoRoomSlaveDetailFragment.b, 7);
    }

    public static final void o9(VideoRoomSlaveDetailFragment videoRoomSlaveDetailFragment) {
        videoRoomSlaveDetailFragment.m6();
    }

    public static final void p9(VideoRoomSlaveDetailFragment videoRoomSlaveDetailFragment) {
        LogUtil.i("room_log ---> IM", "Room guest exit room.");
        videoRoomSlaveDetailFragment.getMvpPresenter().R();
    }

    public static final void q9(VideoRoomSlaveDetailFragment videoRoomSlaveDetailFragment) {
        videoRoomSlaveDetailFragment.x9();
    }

    public static final void r9(VideoRoomSlaveDetailFragment videoRoomSlaveDetailFragment) {
        videoRoomSlaveDetailFragment.e9();
    }

    public static final void s9(VideoRoomSlaveDetailFragment videoRoomSlaveDetailFragment) {
        videoRoomSlaveDetailFragment.getMvpPresenter().C0(videoRoomSlaveDetailFragment.b, 6);
    }

    private final void t9() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        LoadTransitionView loadTransitionView = fragmentVideoSlaveRoomDetailBinding.ltView;
        Context contextRequireContext = requireContext();
        r.g(contextRequireContext, "requireContext(...)");
        loadTransitionView.r(contextRequireContext, true, this.s);
    }

    private final void u9() {
        PaidLiveDetailDialog paidLiveDetailDialogA = PaidLiveDetailDialog.v.a();
        paidLiveDetailDialogA.l6(this);
        showDialogFragment((DialogFragment) paidLiveDetailDialogA);
    }

    private final void v9() {
        final RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null || !roomInfoT.isOpenFeeRoom() || roomInfoT.getEnterRoomGift() == null) {
            return;
        }
        getDialogManager().z(getString(R.string.please_confirm_stop_fee_room), true, new g.c() { // from class: j8.v
            public final void a() {
                VideoRoomSlaveDetailFragment.w9(this.a, roomInfoT);
            }
        });
    }

    public static final void w9(VideoRoomSlaveDetailFragment videoRoomSlaveDetailFragment, RoomInfo roomInfo) {
        videoRoomSlaveDetailFragment.getDialogManager().D();
        videoRoomSlaveDetailFragment.getMvpPresenter().f1(false, roomInfo.getEnterRoomGift().getGiftId(), roomInfo);
    }

    private final void x9() {
        final RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null) {
            return;
        }
        getDialogManager().z(getString(R.string.outer_warn_anchor), true, new g.c() { // from class: j8.s
            public final void a() {
                VideoRoomSlaveDetailFragment.y9(this.a, roomInfoT);
            }
        });
    }

    public static final void y9(VideoRoomSlaveDetailFragment videoRoomSlaveDetailFragment, RoomInfo roomInfo) {
        videoRoomSlaveDetailFragment.getDialogManager().D();
        videoRoomSlaveDetailFragment.getMvpPresenter().F1(roomInfo.getRoomId());
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected GiftLazyView A6() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        GiftLazyView giftLazyView = fragmentVideoSlaveRoomDetailBinding.giftView;
        r.g(giftLazyView, "giftView");
        return giftLazyView;
    }

    @Override // com.kiyo.mobile.room.avroom.widget.dialog.w
    public void B2(RoomFunctionBean roomFunctionBean) {
        r.h(roomFunctionBean, "bean");
        RoomFunctionEnum functionType = roomFunctionBean.getFunctionType();
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = null;
        switch (functionType == null ? -1 : b.a[functionType.ordinal()]) {
            case 1:
                FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding2 = this.u;
                if (fragmentVideoSlaveRoomDetailBinding2 == null) {
                    r.z("mBinding");
                } else {
                    fragmentVideoSlaveRoomDetailBinding = fragmentVideoSlaveRoomDetailBinding2;
                }
                fragmentVideoSlaveRoomDetailBinding.musicPlay.V();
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
                S7();
                break;
            case 4:
                if (AvRoomDataManager.get().isRoomAdmin()) {
                    m9();
                }
                break;
            case 5:
                if (!AvRoomDataManager.get().isRoomAdmin()) {
                    FirebaseStatisticManager.onFirebaseEvent("click_room_setting");
                    RoomSettingsByAudienceActivity.a aVar = RoomSettingsByAudienceActivity.c;
                    Context contextRequireContext = requireContext();
                    r.g(contextRequireContext, "requireContext(...)");
                    aVar.a(contextRequireContext);
                } else {
                    RoomSettingsActivity.a aVar2 = RoomSettingsActivity.i;
                    Context contextRequireContext2 = requireContext();
                    r.g(contextRequireContext2, "requireContext(...)");
                    aVar2.a(contextRequireContext2);
                }
                break;
            case 6:
                AudioRoomBlackListActivity.a aVar3 = AudioRoomBlackListActivity.i;
                Context context = this.mContext;
                r.g(context, "mContext");
                aVar3.a(context);
                break;
            case 7:
                a8();
                break;
            case 8:
                FeedbackActivity.a aVar4 = FeedbackActivity.b;
                Context contextRequireContext3 = requireContext();
                r.g(contextRequireContext3, "requireContext(...)");
                aVar4.a(contextRequireContext3);
                break;
        }
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected InputMsgView B6() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        InputMsgView inputMsgView = fragmentVideoSlaveRoomDetailBinding.inputLayout;
        r.g(inputMsgView, "inputLayout");
        return inputMsgView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected LuckyBagFloatView C6() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        LuckyBagFloatView luckyBagFloatView = fragmentVideoSlaveRoomDetailBinding.luckyBag;
        r.g(luckyBagFloatView, "luckyBag");
        return luckyBagFloatView;
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void D1() {
        if (getMvpPresenter().T() == null) {
            return;
        }
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        fragmentVideoSlaveRoomDetailBinding.bottomView.O();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected LuckyPoundView D6() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        LuckyPoundView luckyPoundView = fragmentVideoSlaveRoomDetailBinding.luckyPound;
        r.g(luckyPoundView, "luckyPound");
        return luckyPoundView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void D7() {
        FirebaseStatisticManager.onFirebaseEvent("video_room_click_linkmic");
        getMvpPresenter().j1(true);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected LudoGameFloatView E6() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        LudoGameFloatView ludoGameFloatView = fragmentVideoSlaveRoomDetailBinding.ludoGame;
        r.g(ludoGameFloatView, "ludoGame");
        return ludoGameFloatView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public LudoGameView F6() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        LudoGameView ludoGameView = fragmentVideoSlaveRoomDetailBinding.ludoView;
        r.g(ludoGameView, "ludoView");
        return ludoGameView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected MessageOperationView G6() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        MessageOperationView messageOperationView = fragmentVideoSlaveRoomDetailBinding.messageOperationView;
        r.g(messageOperationView, "messageOperationView");
        return messageOperationView;
    }

    @Override // com.kiyo.mobile.room.presenter.video.c
    public void H2(long j, GiftInfo giftInfo) {
        r.h(giftInfo, "enterRoomGift");
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        LoadTransitionView loadTransitionView = fragmentVideoSlaveRoomDetailBinding.ltView;
        Context contextRequireContext = requireContext();
        r.g(contextRequireContext, "requireContext(...)");
        loadTransitionView.u(contextRequireContext, true);
        RtcEngineManager.get().setRemoteMute(true);
        SendFeeRoomGiftDialog.a aVar = SendFeeRoomGiftDialog.n;
        int giftId = giftInfo.getGiftId();
        String giftUrl = giftInfo.getGiftUrl();
        r.g(giftUrl, "getGiftUrl(...)");
        SendFeeRoomGiftDialog sendFeeRoomGiftDialogA = aVar.a(giftId, giftUrl, giftInfo.getGoldPrice());
        sendFeeRoomGiftDialogA.P5(this);
        showDialogFragment((DialogFragment) sendFeeRoomGiftDialogA);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected MessageView H6() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        MessageView messageView = fragmentVideoSlaveRoomDetailBinding.messageView;
        r.g(messageView, "messageView");
        return messageView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected i1 I6() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        VideoMicroView videoMicroView = fragmentVideoSlaveRoomDetailBinding.microContainer;
        r.g(videoMicroView, "microContainer");
        return videoMicroView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected RoomLevelTaskFloatView J6() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        return fragmentVideoSlaveRoomDetailBinding.roomLevelTask;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected RoomMissionUpdateView K6() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        RoomMissionUpdateView roomMissionUpdateView = fragmentVideoSlaveRoomDetailBinding.roomMissionView;
        r.g(roomMissionUpdateView, "roomMissionView");
        return roomMissionUpdateView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void K7() {
        ArrayList arrayList = new ArrayList();
        VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
        r.e(mvpPresenter);
        if (mvpPresenter.isOuterTube()) {
            int color = androidx.core.content.a.getColor(requireContext(), R.color.color_D8281F);
            arrayList.add(new uf.a(color, getString(R.string.warn_anchor), new uf.a.a() { // from class: j8.x
                public final void onClick() {
                    VideoRoomSlaveDetailFragment.q9(this.a);
                }
            }));
            arrayList.add(new uf.a(color, getString(R.string.official_kick_out_anchor), new uf.a.a() { // from class: j8.y
                public final void onClick() {
                    VideoRoomSlaveDetailFragment.r9(this.a);
                }
            }));
            uf.a aVarU = ButtonItemFactory.u(getContext(), color, getString(R.string.official_reset_room_name), getString(R.string.official_reset_room_name_tip), new uf.a.a() { // from class: j8.z
                public final void onClick() {
                    VideoRoomSlaveDetailFragment.s9(this.a);
                }
            });
            r.g(aVarU, "createResetItem(...)");
            arrayList.add(aVarU);
            uf.a aVarU2 = ButtonItemFactory.u(getContext(), color, getString(R.string.official_reset_room_avater), getString(R.string.official_reset_room_avater_tip), new uf.a.a() { // from class: j8.a0
                public final void onClick() {
                    VideoRoomSlaveDetailFragment.n9(this.a);
                }
            });
            r.g(aVarU2, "createResetItem(...)");
            arrayList.add(aVarU2);
            arrayList.add(new uf.a(color, getString(R.string.ban_type_anchor), new uf.a.a() { // from class: j8.b0
                public final void onClick() {
                    VideoRoomSlaveDetailFragment.o9(this.a);
                }
            }));
        }
        arrayList.add(new uf.a(getString(R.string.exit_the_room), new uf.a.a() { // from class: j8.c0
            public final void onClick() {
                VideoRoomSlaveDetailFragment.p9(this.a);
            }
        }));
        getDialogManager().s(arrayList, getString(R.string.cancel), true);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected TurntableFloatView M6() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        TurntableFloatView turntableFloatView = fragmentVideoSlaveRoomDetailBinding.turntable;
        r.g(turntableFloatView, "turntable");
        return turntableFloatView;
    }

    @Override // b8.d
    public void N0() {
        showDialogFragment((DialogFragment) PaidLiveListDetailDialog.o.a());
    }

    @Override // com.kiyo.mobile.room.presenter.video.c
    public void S4(RoomTicketInfo roomTicketInfo) {
        if (roomTicketInfo == null) {
            return;
        }
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        fragmentVideoSlaveRoomDetailBinding.rtdView.m(roomTicketInfo.getTotalCount(), getMvpPresenter().i1());
    }

    @Override // b8.d
    public void V3() {
        v9();
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void W1() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        LoadTransitionView loadTransitionView = fragmentVideoSlaveRoomDetailBinding.ltView;
        Context contextRequireContext = requireContext();
        r.g(contextRequireContext, "requireContext(...)");
        loadTransitionView.u(contextRequireContext, false);
        RtcEngineManager.get().setRemoteMute(false);
    }

    @Override // b8.h
    public void Y(final GiftInfo giftInfo) {
        r.h(giftInfo, "giftInfo");
        final RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null) {
            return;
        }
        getDialogManager().z(getString(R.string.please_confirm_start_fee_room), true, new g.c() { // from class: j8.w
            public final void a() {
                VideoRoomSlaveDetailFragment.i9(this.a, giftInfo, roomInfoT);
            }
        });
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void Y7() {
        RoomFunctionDialog roomFunctionDialog = new RoomFunctionDialog();
        roomFunctionDialog.e6(getMvpPresenter().v0() ? 4 : 5);
        roomFunctionDialog.Y5(this);
        showDialogFragment((DialogFragment) roomFunctionDialog);
    }

    @Override // b8.k
    public void a0(int i) {
        getDialogManager().D();
        getMvpPresenter().S0(i, this.b);
    }

    @Override // b8.d
    public void b5(int i) {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        fragmentVideoSlaveRoomDetailBinding.rtdView.m(i, getMvpPresenter().i1());
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        r.h(layoutInflater, "inflater");
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBindingInflate = FragmentVideoSlaveRoomDetailBinding.inflate(layoutInflater, viewGroup, false);
        this.u = fragmentVideoSlaveRoomDetailBindingInflate;
        this.t = true;
        if (fragmentVideoSlaveRoomDetailBindingInflate == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBindingInflate = null;
        }
        ConstraintRootView constraintRootView = fragmentVideoSlaveRoomDetailBindingInflate.getRoot();
        r.g(constraintRootView, "getRoot(...)");
        return constraintRootView;
    }

    @Override // com.kiyo.mobile.room.presenter.video.c
    public void d5(LianMicroStatusInfo lianMicroStatusInfo) {
        r.h(lianMicroStatusInfo, "statusInfo");
        t3();
        BaseCustomDialogFragment baseCustomDialogFragmentA = com.kiyo.mobile.room.avroom.dialog.apply.a.a(lianMicroStatusInfo, this.v);
        showDialogFragment((DialogFragment) baseCustomDialogFragmentA);
        this.o = baseCustomDialogFragmentA;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public DrawableTextView L6() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        DrawableTextView drawableTextView = fragmentVideoSlaveRoomDetailBinding.tvTopTime;
        r.g(drawableTextView, "tvTopTime");
        return drawableTextView;
    }

    @CoreEvent(coreClientClass = IRoomCoreClient.class)
    public final void feeRoomRecharged(boolean z) {
        RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null || !roomInfoT.isOpenFeeRoom() || roomInfoT.getEnterRoomGift() == null) {
            LogUtil.i("room_log ---> IM", "exit room -- feeRoomRecharged isRecharged");
            getMvpPresenter().R();
            return;
        }
        GiftInfo enterRoomGift = roomInfoT.getEnterRoomGift();
        if (!z) {
            showRechargeDialog();
            return;
        }
        SendFeeRoomGiftDialog.a aVar = SendFeeRoomGiftDialog.n;
        int giftId = enterRoomGift.getGiftId();
        String giftUrl = enterRoomGift.getGiftUrl();
        r.g(giftUrl, "getGiftUrl(...)");
        SendFeeRoomGiftDialog sendFeeRoomGiftDialogA = aVar.a(giftId, giftUrl, enterRoomGift.getGoldPrice());
        sendFeeRoomGiftDialogA.P5(this);
        showDialogFragment((DialogFragment) sendFeeRoomGiftDialogA);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return -1;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void initiate() {
        super.initiate();
        this.q = com.juxiao.androidx.widget.f.a(requireContext(), 8.0f);
        this.r = getResources().getDisplayMetrics().widthPixels;
        Context contextRequireContext = requireContext();
        r.g(contextRequireContext, "requireContext(...)");
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        com.juxiao.screen.a aVar = new com.juxiao.screen.a(contextRequireContext, fragmentVideoSlaveRoomDetailBinding.rlScreenClear);
        this.p = aVar;
        r.e(aVar);
        aVar.i(1);
        com.juxiao.screen.a aVar2 = this.p;
        r.e(aVar2);
        View[] viewArrC9 = c9();
        aVar2.c((View[]) Arrays.copyOf(viewArrC9, viewArrC9.length));
        com.juxiao.screen.a aVar3 = this.p;
        r.e(aVar3);
        aVar3.h(new c());
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void j6() {
        super.j6();
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        fragmentVideoSlaveRoomDetailBinding.microContainer.m();
        RoomQueueInfo roomQueueMemberInfoMyself = AvRoomDataManager.get().getRoomQueueMemberInfoMyself();
        if ((roomQueueMemberInfoMyself != null ? roomQueueMemberInfoMyself.mRoomMicInfo : null) == null || roomQueueMemberInfoMyself.mChatRoomMember == null || AvRoomDataManager.get().getMicroType() == 0) {
            return;
        }
        getMvpPresenter().t1(false, roomQueueMemberInfoMyself.mRoomMicInfo.getPosition());
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void k6() {
        super.k6();
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        fragmentVideoSlaveRoomDetailBinding.microContainer.n();
        RoomQueueInfo roomQueueMemberInfoMyself = AvRoomDataManager.get().getRoomQueueMemberInfoMyself();
        if ((roomQueueMemberInfoMyself != null ? roomQueueMemberInfoMyself.mRoomMicInfo : null) == null || roomQueueMemberInfoMyself.mChatRoomMember == null || AvRoomDataManager.get().getMicroType() == 0) {
            return;
        }
        getMvpPresenter().t1(true, roomQueueMemberInfoMyself.mRoomMicInfo.getPosition());
    }

    @Override // com.kiyo.mobile.room.avroom.widget.micro.c2
    public void l0(int i) {
        if (AvRoomDataManager.get().isRoomOwnerBackground()) {
            return;
        }
        LogUtil.i("room_log ---> IM", "exit room -- onRtcRenderError。");
        boolean zHasMemberInPk = AvRoomDataManager.get().hasMemberInPk();
        getMvpPresenter().h1(zHasMemberInPk);
        toast(getString(R.string.loading_failed));
        if (!zHasMemberInPk) {
            getMvpPresenter().R();
        } else if (i == -1) {
            getMvpPresenter().R();
        }
    }

    @CoreEvent(coreClientClass = IRoomAttentionClient.class)
    public final void onAttentionRoom(boolean z) {
        s8().setAttention(z);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onDestroyView() {
        com.juxiao.screen.a aVar = this.p;
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = null;
        if (aVar != null) {
            r.e(aVar);
            aVar.d();
            this.p = null;
        }
        getDialogManager().f();
        t3();
        if (this.t) {
            mc.b bVarH = mc.b.h();
            FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding2 = this.u;
            if (fragmentVideoSlaveRoomDetailBinding2 == null) {
                r.z("mBinding");
            } else {
                fragmentVideoSlaveRoomDetailBinding = fragmentVideoSlaveRoomDetailBinding2;
            }
            bVarH.g(fragmentVideoSlaveRoomDetailBinding.lianMicFrame);
        }
        super.onDestroyView();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void onFindViews() {
        super.onFindViews();
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        fragmentVideoSlaveRoomDetailBinding.enterTransitionView.setupEnterTransitionView(true);
        t9();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        super.onInitArguments(bundle);
        if (bundle == null) {
            return;
        }
        this.s = bundle.getString("ROOM_COVER");
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void onResume() {
        super.onResume();
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        fragmentVideoSlaveRoomDetailBinding.musicPlay.X();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment, com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void onSetListener() {
        super.onSetListener();
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding2 = null;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        fragmentVideoSlaveRoomDetailBinding.rtdView.setOnClickListener(new View.OnClickListener() { // from class: j8.u
            public final void onClick(View view) {
                VideoRoomSlaveDetailFragment.h9(this.a, view);
            }
        });
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding3 = this.u;
        if (fragmentVideoSlaveRoomDetailBinding3 == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding3 = null;
        }
        fragmentVideoSlaveRoomDetailBinding3.microContainer.h(this);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding4 = this.u;
        if (fragmentVideoSlaveRoomDetailBinding4 == null) {
            r.z("mBinding");
        } else {
            fragmentVideoSlaveRoomDetailBinding2 = fragmentVideoSlaveRoomDetailBinding4;
        }
        fragmentVideoSlaveRoomDetailBinding2.icRoomSendGift.setOnClickListener(new e());
    }

    @CoreEvent(coreClientClass = IRoomCoreClient.class)
    public final void onShowGiftSelector() {
        M7();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onViewCreated(View view, Bundle bundle) {
        r.h(view, "view");
        super.onViewCreated(view, bundle);
        if (this.t) {
            mc.b bVarH = mc.b.h();
            FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
            if (fragmentVideoSlaveRoomDetailBinding == null) {
                r.z("mBinding");
                fragmentVideoSlaveRoomDetailBinding = null;
            }
            bVarH.f(fragmentVideoSlaveRoomDetailBinding.lianMicFrame);
        }
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void r6() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding2 = null;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        cVar.p(fragmentVideoSlaveRoomDetailBinding.rlScreenClear);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding3 = this.u;
        if (fragmentVideoSlaveRoomDetailBinding3 == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding3 = null;
        }
        cVar.r(R.id.space_top, 3, fragmentVideoSlaveRoomDetailBinding3.rlScreenClear.getId(), 3, com.juxiao.androidx.widget.f.f(requireContext()));
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding4 = this.u;
        if (fragmentVideoSlaveRoomDetailBinding4 == null) {
            r.z("mBinding");
        } else {
            fragmentVideoSlaveRoomDetailBinding2 = fragmentVideoSlaveRoomDetailBinding4;
        }
        cVar.i(fragmentVideoSlaveRoomDetailBinding2.rlScreenClear);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected DrawableTextView r8() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        DrawableTextView drawableTextView = fragmentVideoSlaveRoomDetailBinding.tvHour;
        r.g(drawableTextView, "tvHour");
        return drawableTextView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected RoomBannerViewPager s6() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        RoomBannerViewPager roomBannerViewPager = fragmentVideoSlaveRoomDetailBinding.icRoomBanner;
        r.g(roomBannerViewPager, "icRoomBanner");
        return roomBannerViewPager;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public boolean s7() {
        if (!isResumed()) {
            return false;
        }
        if (z6().d0()) {
            z6().W();
        } else if (AvRoomDataManager.get().hasJoinAgoraChannelSuccess) {
            K7();
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new uf.a(getString(R.string.exit_the_room), new uf.a.a() { // from class: j8.r
                public final void onClick() {
                    VideoRoomSlaveDetailFragment.g9(this.a);
                }
            }));
            getDialogManager().s(arrayList, getString(R.string.cancel), true);
        }
        return true;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected MicroUserInfoView s8() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        MicroUserInfoView microUserInfoView = fragmentVideoSlaveRoomDetailBinding.mivInfo;
        r.g(microUserInfoView, "mivInfo");
        return microUserInfoView;
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void showRechargeDialog() {
        getDialogManager().x(getString(R.string.no_money_tip) + DemoCache.readFirstChargeActiveMessage(), getString(R.string.to_recharge), getString(R.string.next_time), false, new f());
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void t3() {
        BaseCustomDialogFragment baseCustomDialogFragment = this.o;
        if (baseCustomDialogFragment != null) {
            r.e(baseCustomDialogFragment);
            baseCustomDialogFragment.dismiss();
            this.o = null;
        }
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected q t6() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        VideoSlaveBottomView videoSlaveBottomView = fragmentVideoSlaveRoomDetailBinding.bottomView;
        r.g(videoSlaveBottomView, "bottomView");
        return videoSlaveBottomView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected VideoOnlineMembersView t8() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        VideoOnlineMembersView videoOnlineMembersView = fragmentVideoSlaveRoomDetailBinding.onlineView;
        r.g(videoOnlineMembersView, "onlineView");
        return videoOnlineMembersView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected CoinRainBannerView u6() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        CoinRainBannerView coinRainBannerView = fragmentVideoSlaveRoomDetailBinding.coinRainBanner;
        r.g(coinRainBannerView, "coinRainBanner");
        return coinRainBannerView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment, com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void u7(RoomInfo roomInfo) {
        r.h(roomInfo, "roomInfo");
        super.u7(roomInfo);
        if (AvRoomDataManager.get().isRoomAdmin()) {
            a9(roomInfo);
        } else {
            b9(roomInfo);
        }
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding2 = null;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        fragmentVideoSlaveRoomDetailBinding.clearScreenView.q();
        D1();
        if (AvRoomDataManager.get().isRoomOwnerBackground()) {
            FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding3 = this.u;
            if (fragmentVideoSlaveRoomDetailBinding3 == null) {
                r.z("mBinding");
            } else {
                fragmentVideoSlaveRoomDetailBinding2 = fragmentVideoSlaveRoomDetailBinding3;
            }
            fragmentVideoSlaveRoomDetailBinding2.enterTransitionView.setupEnterTransitionView(false);
        }
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected PkPageDetailView u8() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        return fragmentVideoSlaveRoomDetailBinding.pkPageInfo;
    }

    @Override // b8.k
    public void v0() {
        LogUtil.i("room_log ---> IM", "exit room -- feeRoomRecharged onExitRoom");
        getMvpPresenter().R();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected CoinRainSuccessView v6() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        CoinRainSuccessView coinRainSuccessView = fragmentVideoSlaveRoomDetailBinding.coinRainSuccessView;
        r.g(coinRainSuccessView, "coinRainSuccessView");
        return coinRainSuccessView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment, com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void v7(RoomEvent roomEvent) {
        RoomInfo currentRoomInfo;
        r.h(roomEvent, "roomEvent");
        if (getMvpPresenter() != null) {
            int event = roomEvent.getEvent();
            if (event != 2) {
                boolean z = false;
                if (event == 4 || event == 6) {
                    getMvpPresenter().V0(false);
                } else if (event == 41) {
                    VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
                    BaseCustomDialogFragment baseCustomDialogFragment = this.o;
                    if (baseCustomDialogFragment != null) {
                        r.e(baseCustomDialogFragment);
                        if (baseCustomDialogFragment.H5()) {
                            z = true;
                        }
                    }
                    mvpPresenter.j1(z);
                } else if (event == 54) {
                    boolean zIsLianMicroAgree = roomEvent.isLianMicroAgree();
                    String reason_msg = roomEvent.getReason_msg();
                    getMvpPresenter().V0(false);
                    getMvpPresenter().W0(zIsLianMicroAgree);
                    t3();
                    D1();
                    toast(reason_msg);
                } else if (event == 66) {
                    j9(roomEvent);
                } else if (event == 101) {
                    LogUtil.i("room_log ---> IM", "exit room -- AGORA_VIDEO_RENDER_ERROR");
                    toast(getString(R.string.loading_failed));
                    getMvpPresenter().R();
                } else if (event == 119) {
                    LogUtil.i("room_log ---> IM", "下麦 --VIDEO_ROOM_SWITCH_BACKGROUND_TIMEOUT -- 用户切换到后台超过两分钟导致的下麦处理。");
                    int micPosition = AvRoomDataManager.get().getMicPosition(CoreManager.getCore(IAuthCore.class).getCurrentUid());
                    if (micPosition != 999) { // [ROLE: Host / Master / Slave]
                        getMvpPresenter().L0(micPosition);
                    }
                } else if (event != 11) {
                    if (event != 12) {
                        if (event == 86) {
                            l9(roomEvent);
                        } else if (event == 87) {
                            k9(roomEvent);
                        }
                    } else if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) {
                        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
                        if (fragmentVideoSlaveRoomDetailBinding == null) {
                            r.z("mBinding");
                            fragmentVideoSlaveRoomDetailBinding = null;
                        }
                        com.tongdaxing.erban.libcommon.ext.b.h(fragmentVideoSlaveRoomDetailBinding.rtdView);
                    }
                } else if (AvRoomDataManager.get().isOwner(roomEvent.getAccount()) && (currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo()) != null) {
                    a9(currentRoomInfo);
                }
            } else {
                toast(roomEvent.getReason_msg());
                finish();
            }
        }
        super.v7(roomEvent);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected DrawableTextView v8() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        DrawableTextView drawableTextView = fragmentVideoSlaveRoomDetailBinding.tvContributeNum;
        r.g(drawableTextView, "tvContributeNum");
        return drawableTextView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected CoinRainView w6() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        CoinRainView coinRainView = fragmentVideoSlaveRoomDetailBinding.coinRainView;
        r.g(coinRainView, "coinRainView");
        return coinRainView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected RecycledImageView w8() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        RecycledImageView recycledImageView = fragmentVideoSlaveRoomDetailBinding.ivClose;
        r.g(recycledImageView, "ivClose");
        return recycledImageView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected ComingMsgView x6() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        ComingMsgView comingMsgView = fragmentVideoSlaveRoomDetailBinding.cmvMsg;
        r.g(comingMsgView, "cmvMsg");
        return comingMsgView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected RecycledImageView x8() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        RecycledImageView recycledImageView = fragmentVideoSlaveRoomDetailBinding.ivMission;
        r.g(recycledImageView, "ivMission");
        return recycledImageView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected View y6() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        AppCompatImageView appCompatImageView = fragmentVideoSlaveRoomDetailBinding.icRoomYouxi;
        r.g(appCompatImageView, "icRoomYouxi");
        return appCompatImageView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected GiftPagerSelector z6() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.u;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveRoomDetailBinding = null;
        }
        GiftPagerSelector giftPagerSelector = fragmentVideoSlaveRoomDetailBinding.giftSelector;
        r.g(giftPagerSelector, "giftSelector");
        return giftPagerSelector;
    }
}