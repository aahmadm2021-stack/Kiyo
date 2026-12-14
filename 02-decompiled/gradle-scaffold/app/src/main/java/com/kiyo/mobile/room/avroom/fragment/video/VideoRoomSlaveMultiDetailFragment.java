package com.kiyo.mobile.room.avroom.fragment.video;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.DialogFragment;
import com.blankj.utilcode.util.ToastUtils;
import com.juxiao.androidx.widget.DrawableTextView;
import com.juxiao.androidx.widget.f;
import com.juxiao.library_utils.log.LogUtil;
import com.juxiao.screen.ConstraintRootView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.activity.AudioRoomBlackListActivity;
import com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity;
import com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity;
import com.kiyo.mobile.room.avroom.dialog.apply.InviteUpMicroWaitingDialog;
import com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyMasterDialog;
import com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog;
import com.kiyo.mobile.room.avroom.dialog.exit.RoomCommonTipDialog;
import com.kiyo.mobile.room.avroom.dialog.multi.MultiUserInfoDialog;
import com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment;
import com.kiyo.mobile.room.avroom.other.ButtonItemFactory;
import com.kiyo.mobile.room.avroom.widget.bottom.VideoSlaveBottomView;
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
import com.kiyo.mobile.room.avroom.widget.micro.VideoMultiMicroView;
import com.kiyo.mobile.room.avroom.widget.micro.i1;
import com.kiyo.mobile.room.avroom.widget.msg.InputMsgView;
import com.kiyo.mobile.room.avroom.widget.msg.MessageOperationView;
import com.kiyo.mobile.room.avroom.widget.msg.MessageView;
import com.kiyo.mobile.room.avroom.widget.online.VideoOnlineMembersView;
import com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView;
import com.kiyo.mobile.room.avroom.widget.room.RoomBannerViewPager;
import com.kiyo.mobile.room.avroom.widget.room.RoomMissionUpdateView;
import com.kiyo.mobile.room.avroom.widget.turntable.TurntableFloatView;
import com.kiyo.mobile.room.gift.widget.GiftPagerSelector;
import com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.FragmentVideoSlaveMultiRoomDetailBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.BlockInfo;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionBean;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo;
import com.tongdaxing.xchat_core.bean.room.pk.ContributeInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_core.room.attention.IRoomAttentionClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.JavaUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import n8.q;
import r7.t;
import vf.g;

@lf.b(VideoRoomDetailPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Co-Host / Slave
 * Detected Roles: Self / Owner View, Video Live Room (Camera / Stream), Room Slave / Co-Host / Audience Perspective
 * Self / Owner View Signals: isOwner
 * Domain Role Signals: MultiMicroApplyMasterDialog, MultiMicroApplySettingsDialog, multiMicroApplyMasterDialogB, micPosition, multiMicroApplyMasterDialogA, isRoomOwner
 * Key Role Branches:
 *   - L501 [Self vs Other]: if (((Boolean) objA).booleanValue() || !AvRoomDataManager.get().isOwner(roomEvent.getAccount()) 
 *   - L977 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner(iMChatRoomMember.getLongAccount())) {
 *   - L1333 [Self vs Other]: if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) {
 *   - L1338 [Self vs Other]: if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) {
 *   - L1354 [Self vs Other]: if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) {
 */
public class VideoRoomSlaveMultiDetailFragment extends VideoRoomDetailFragment implements r7.a, com.kiyo.mobile.room.avroom.dialog.apply.a.InterfaceC٠٠٠٩a, t, a8.b {
    public static final a v = new a(null);
    private com.juxiao.screen.a o;
    private int p;
    private int q;
    private boolean r;
    private FragmentVideoSlaveMultiRoomDetailBinding s;
    private BaseCustomDialogFragment t;
    private RoomCommonTipDialog u;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final VideoRoomSlaveMultiDetailFragment a(long j, int i, String str) {
            Bundle bundle = new Bundle();
            VideoRoomSlaveMultiDetailFragment videoRoomSlaveMultiDetailFragment = new VideoRoomSlaveMultiDetailFragment();
            bundle.putLong("ROOM_UID", j);
            bundle.putInt("ROOM_TYPE", i);
            bundle.putString("ROOM_COVER", str);
            videoRoomSlaveMultiDetailFragment.setArguments(bundle);
            return videoRoomSlaveMultiDetailFragment;
        }

        private a() {
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RoomFunctionEnum.values().length];
            try {
                iArr[RoomFunctionEnum.ROOM_MODEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_PLAY_MUSIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_PHOTO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_REVERSAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_SOUND.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_BEAUTY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_DOWN_MIC.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_SETTING.ordinal()] = 8;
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

    public static final class c implements com.juxiao.screen.b {
        c() {
        }

        @Override // com.juxiao.screen.b
        public void a() {
            FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = VideoRoomSlaveMultiDetailFragment.this.s;
            FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding2 = null;
            if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
                r.z("mBinding");
                fragmentVideoSlaveMultiRoomDetailBinding = null;
            }
            fragmentVideoSlaveMultiRoomDetailBinding.clearScreenView.o();
            AvRoomDataManager.get().setNotClearScreen(false);
            LogUtil.d("RelativeRootView", "onClearEnd");
            FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding3 = VideoRoomSlaveMultiDetailFragment.this.s;
            if (fragmentVideoSlaveMultiRoomDetailBinding3 == null) {
                r.z("mBinding");
                fragmentVideoSlaveMultiRoomDetailBinding3 = null;
            }
            fragmentVideoSlaveMultiRoomDetailBinding3.icRoomSendGift.setVisibility(0);
            FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding4 = VideoRoomSlaveMultiDetailFragment.this.s;
            if (fragmentVideoSlaveMultiRoomDetailBinding4 == null) {
                r.z("mBinding");
            } else {
                fragmentVideoSlaveMultiRoomDetailBinding2 = fragmentVideoSlaveMultiRoomDetailBinding4;
            }
            fragmentVideoSlaveMultiRoomDetailBinding2.icRoomSendGift.G();
        }

        @Override // com.juxiao.screen.b
        public void b(int i) {
            FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = null;
            if (i >= (VideoRoomSlaveMultiDetailFragment.this.q - VideoRoomSlaveMultiDetailFragment.this.p) - 50) {
                FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding2 = VideoRoomSlaveMultiDetailFragment.this.s;
                if (fragmentVideoSlaveMultiRoomDetailBinding2 == null) {
                    r.z("mBinding");
                    fragmentVideoSlaveMultiRoomDetailBinding2 = null;
                }
                fragmentVideoSlaveMultiRoomDetailBinding2.icRoomSendGift.setVisibility(0);
                FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding3 = VideoRoomSlaveMultiDetailFragment.this.s;
                if (fragmentVideoSlaveMultiRoomDetailBinding3 == null) {
                    r.z("mBinding");
                } else {
                    fragmentVideoSlaveMultiRoomDetailBinding = fragmentVideoSlaveMultiRoomDetailBinding3;
                }
                fragmentVideoSlaveMultiRoomDetailBinding.icRoomSendGift.G();
                return;
            }
            FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding4 = VideoRoomSlaveMultiDetailFragment.this.s;
            if (fragmentVideoSlaveMultiRoomDetailBinding4 == null) {
                r.z("mBinding");
                fragmentVideoSlaveMultiRoomDetailBinding4 = null;
            }
            fragmentVideoSlaveMultiRoomDetailBinding4.icRoomSendGift.setVisibility(8);
            FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding5 = VideoRoomSlaveMultiDetailFragment.this.s;
            if (fragmentVideoSlaveMultiRoomDetailBinding5 == null) {
                r.z("mBinding");
            } else {
                fragmentVideoSlaveMultiRoomDetailBinding = fragmentVideoSlaveMultiRoomDetailBinding5;
            }
            fragmentVideoSlaveMultiRoomDetailBinding.icRoomSendGift.M();
        }

        @Override // com.juxiao.screen.b
        public boolean c() {
            return VideoRoomSlaveMultiDetailFragment.this.z6().d0() || VideoRoomSlaveMultiDetailFragment.this.D6().E() || VideoRoomSlaveMultiDetailFragment.this.E6().d() || VideoRoomSlaveMultiDetailFragment.this.t8().j();
        }

        @Override // com.juxiao.screen.b
        public void d() {
            AvRoomDataManager.get().setNotClearScreen(true);
            LogUtil.d("RelativeRootView", "onRecovery");
        }
    }

    public static final class d extends qf.c {
        d() {
        }

        public void singleClick(View view) {
            r.h(view, "v");
            VideoRoomSlaveMultiDetailFragment.this.M7();
        }
    }

    public static final void A9(VideoRoomSlaveMultiDetailFragment videoRoomSlaveMultiDetailFragment) {
        videoRoomSlaveMultiDetailFragment.E9();
    }

    public static final void B9(VideoRoomSlaveMultiDetailFragment videoRoomSlaveMultiDetailFragment) {
        videoRoomSlaveMultiDetailFragment.k9();
    }

    private final void C9() {
        MultiMicroApplyMasterDialog multiMicroApplyMasterDialogB = MultiMicroApplyMasterDialog.a.b(MultiMicroApplyMasterDialog.h, 0, 0, 3, null);
        multiMicroApplyMasterDialogB.T5(this);
        showDialogFragment((DialogFragment) multiMicroApplyMasterDialogB);
    }

    private final void D9(LianMicroStatusInfo lianMicroStatusInfo) {
        e9();
        BlockInfo blockUpMicInfo = AvRoomDataManager.get().getBlockUpMicInfo();
        if (blockUpMicInfo != null) {
            Z4(true, blockUpMicInfo, null);
            return;
        }
        if (lianMicroStatusInfo == null) {
            lianMicroStatusInfo = new LianMicroStatusInfo();
        }
        BaseCustomDialogFragment baseCustomDialogFragmentA = com.kiyo.mobile.room.avroom.dialog.apply.a.a(lianMicroStatusInfo, this);
        showDialogFragment((DialogFragment) baseCustomDialogFragmentA);
        this.t = baseCustomDialogFragmentA;
    }

    private final void E9() {
        final RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null) {
            return;
        }
        getDialogManager().z(getString(R.string.outer_warn_anchor), true, new g.c() { // from class: j8.g0
            public final void a() {
                VideoRoomSlaveMultiDetailFragment.F9(this.a, roomInfoT);
            }
        });
    }

    public static final void F9(VideoRoomSlaveMultiDetailFragment videoRoomSlaveMultiDetailFragment, RoomInfo roomInfo) {
        videoRoomSlaveMultiDetailFragment.getDialogManager().D();
        videoRoomSlaveMultiDetailFragment.getMvpPresenter().F1(roomInfo.getRoomId());
    }

    private final void c9(final int i) {
        RoomQueueInfo roomQueueInfoW = getMvpPresenter().W(i);
        if (getMvpPresenter() == null || roomQueueInfoW == null || roomQueueInfoW.mRoomMicInfo == null || roomQueueInfoW.mChatRoomMember != null) {
            return;
        }
        final RoomInfo roomInfoT = getMvpPresenter().T();
        if (AvRoomDataManager.get().isOwnerOnMic()) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(new uf.a(getString(R.string.move_to_mic), new uf.a.a() { // from class: j8.k0
                public final void onClick() {
                    VideoRoomSlaveMultiDetailFragment.d9(i, roomInfoT, this);
                }
            }));
            getDialogManager().r(arrayList, getString(R.string.cancel));
            return;
        }
        LogUtil.i("room_log ---> IM", "do checkHasUpCurrentMicro -- micPosition : " + i + " ; isInviteUpMic : false ; roomType : " + (roomInfoT != null ? roomInfoT.getRoomType() : 0) + " ; roomId : " + (roomInfoT != null ? roomInfoT.getRoomId() : 0L));
        getMvpPresenter().J0(i, false);
    }

    public static final void d9(int i, RoomInfo roomInfo, VideoRoomSlaveMultiDetailFragment videoRoomSlaveMultiDetailFragment) {
        LogUtil.i("room_log ---> IM", "do checkHasUpCurrentMicro -- micPosition : " + i + " ; isInviteUpMic : false ; roomType : " + (roomInfo != null ? roomInfo.getRoomType() : 0) + " ; roomId : " + (roomInfo != null ? roomInfo.getRoomId() : 0L));
        videoRoomSlaveMultiDetailFragment.getMvpPresenter().J0(i, false);
    }

    private final void e9() {
        BaseCustomDialogFragment baseCustomDialogFragment = this.t;
        if (baseCustomDialogFragment != null) {
            r.e(baseCustomDialogFragment);
            baseCustomDialogFragment.dismiss();
            this.t = null;
        }
    }

    private final void f9() {
        RoomQueueInfo roomQueueMemberInfoMyself = AvRoomDataManager.get().getRoomQueueMemberInfoMyself();
        if ((roomQueueMemberInfoMyself != null ? roomQueueMemberInfoMyself.mRoomMicInfo : null) == null || roomQueueMemberInfoMyself.mChatRoomMember == null) {
            return;
        }
        getMvpPresenter().O(roomQueueMemberInfoMyself.mRoomMicInfo.getPosition(), null);
    }

    private final View[] g9() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding2 = null;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        View view = fragmentVideoSlaveMultiRoomDetailBinding.bottomView;
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding3 = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding3 == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding3 = null;
        }
        View view2 = fragmentVideoSlaveMultiRoomDetailBinding3.mivInfo;
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding4 = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding4 == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding4 = null;
        }
        View view3 = fragmentVideoSlaveMultiRoomDetailBinding4.onlineView;
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding5 = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding5 == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding5 = null;
        }
        View view4 = fragmentVideoSlaveMultiRoomDetailBinding5.tvContributeNum;
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding6 = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding6 == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding6 = null;
        }
        View view5 = fragmentVideoSlaveMultiRoomDetailBinding6.icRoomYouxi;
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding7 = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding7 == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding7 = null;
        }
        View view6 = fragmentVideoSlaveMultiRoomDetailBinding7.icRoomBanner;
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding8 = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding8 == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding8 = null;
        }
        View view7 = fragmentVideoSlaveMultiRoomDetailBinding8.messageView;
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding9 = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding9 == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding9 = null;
        }
        View view8 = fragmentVideoSlaveMultiRoomDetailBinding9.tvHour;
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding10 = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding10 == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding10 = null;
        }
        View view9 = fragmentVideoSlaveMultiRoomDetailBinding10.clearScreenView;
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding11 = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding11 == null) {
            r.z("mBinding");
        } else {
            fragmentVideoSlaveMultiRoomDetailBinding2 = fragmentVideoSlaveMultiRoomDetailBinding11;
        }
        return new View[]{view, view2, view3, view4, view5, view6, view7, view8, view9, fragmentVideoSlaveMultiRoomDetailBinding2.ivMission, D6(), E6(), C6()};
    }

    private final void j9(int i, IMChatRoomMember iMChatRoomMember) {
        RoomInfo roomInfo;
        if (!AvRoomDataManager.get().isOnMic(JavaUtil.str2long(iMChatRoomMember.getAccount())) || (roomInfo = AvRoomDataManager.get().getRoomInfo()) == null) {
            return;
        }
        IMNetEaseManager.get().kickMicroPhoneBySdk(i, JavaUtil.str2long(iMChatRoomMember.getAccount()), roomInfo.getRoomId());
    }

    private final void k9() {
        final RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null) {
            return;
        }
        getDialogManager().z(getString(R.string.official_kick_out_anchor_tip), true, new g.c() { // from class: j8.h0
            public final void a() {
                VideoRoomSlaveMultiDetailFragment.l9(this.a, roomInfoT);
            }
        });
    }

    public static final void l9(VideoRoomSlaveMultiDetailFragment videoRoomSlaveMultiDetailFragment, RoomInfo roomInfo) {
        videoRoomSlaveMultiDetailFragment.getDialogManager().D();
        videoRoomSlaveMultiDetailFragment.getMvpPresenter().s1(roomInfo.getRoomId());
    }

    public static final void m9(VideoRoomSlaveMultiDetailFragment videoRoomSlaveMultiDetailFragment) {
        LogUtil.i("room_log ---> IM", "exit room -- showExitTipDialog");
        videoRoomSlaveMultiDetailFragment.getMvpPresenter().Q(null);
        videoRoomSlaveMultiDetailFragment.finish();
    }

    private final void n9(final int i, boolean z) {
        final RoomQueueInfo roomQueueInfoW = getMvpPresenter().W(i);
        if (roomQueueInfoW == null || getMvpPresenter() == null || i == -1) {
            return;
        }
        ArrayList arrayList = new ArrayList(z ? 2 : 1);
        if (z) {
            arrayList.add(new uf.a(getString(R.string.invite_text), new uf.a.a() { // from class: j8.d0
                public final void onClick() {
                    VideoRoomSlaveMultiDetailFragment.o9(i, this);
                }
            }));
        }
        uf.a aVarT = ButtonItemFactory.t(roomQueueInfoW.mRoomMicInfo.isMicLock(), new uf.a.a() { // from class: j8.i0
            public final void onClick() {
                VideoRoomSlaveMultiDetailFragment.p9(this.a, i, roomQueueInfoW);
            }
        });
        r.g(aVarT, "createMicroLockOrUnLockItem(...)");
        arrayList.add(aVarT);
        arrayList.add(new uf.a(getString(R.string.move_to_mic), new uf.a.a() { // from class: j8.j0
            public final void onClick() {
                VideoRoomSlaveMultiDetailFragment.q9(this.a, i);
            }
        }));
        getDialogManager().r(arrayList, getString(R.string.cancel));
    }

    public static final void o9(int i, VideoRoomSlaveMultiDetailFragment videoRoomSlaveMultiDetailFragment) {
        MultiMicroApplyMasterDialog multiMicroApplyMasterDialogA = MultiMicroApplyMasterDialog.h.a(1, i);
        multiMicroApplyMasterDialogA.T5(videoRoomSlaveMultiDetailFragment);
        videoRoomSlaveMultiDetailFragment.showDialogFragment((DialogFragment) multiMicroApplyMasterDialogA);
    }

    public static final void p9(VideoRoomSlaveMultiDetailFragment videoRoomSlaveMultiDetailFragment, int i, RoomQueueInfo roomQueueInfo) {
        videoRoomSlaveMultiDetailFragment.getMvpPresenter().G0(i, !roomQueueInfo.mRoomMicInfo.isMicLock());
    }

    public static final void q9(VideoRoomSlaveMultiDetailFragment videoRoomSlaveMultiDetailFragment, int i) {
        videoRoomSlaveMultiDetailFragment.getMvpPresenter().J0(i, false);
    }

    private final void r9(int i) {
        RoomQueueInfo roomQueueInfoW = getMvpPresenter().W(i);
        if ((roomQueueInfoW != null ? roomQueueInfoW.mChatRoomMember : null) != null && roomQueueInfoW.mRoomMicInfo != null && getMvpPresenter() != null) {
            getMvpPresenter().H0(i, roomQueueInfoW.mRoomMicInfo.isMicMute());
            return;
        }
        LogUtil.d(((AbstractMvpFragment) this).TAG, "operatorMicroMuteState : microPosition : " + i + " ; roomQueueInfo == null");
    }

    private final void s9(RoomEvent roomEvent) {
        InviteUpMicroWaitingDialog inviteUpMicroWaitingDialogA = InviteUpMicroWaitingDialog.h.a();
        inviteUpMicroWaitingDialogA.T5(this);
        showDialogFragment((DialogFragment) inviteUpMicroWaitingDialogA);
    }

    private final void t9() {
        e9();
    }

    private final void u9(RoomEvent roomEvent) {
        Object objA = tf.b.a("multi_room_guest_tip", Boolean.FALSE);
        r.f(objA, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) objA).booleanValue() || !AvRoomDataManager.get().isOwner(roomEvent.getAccount()) || roomEvent.getSwitchMicroPosState()) { // [ROLE: Self vs Other]
            return;
        }
        VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
        r.e(mvpPresenter);
        if (mvpPresenter.q1()) {
            return;
        }
        getDialogManager().u(getString(R.string.tip_tips), getString(R.string.multi_guest_up_micro_tips), false, new g.d() { // from class: j8.f0
            public final void a() {
                VideoRoomSlaveMultiDetailFragment.v9();
            }
        });
    }

    public static final void v9() {
        tf.b.b("multi_room_guest_tip", Boolean.TRUE);
    }

    public static final void w9(VideoRoomSlaveMultiDetailFragment videoRoomSlaveMultiDetailFragment) {
        videoRoomSlaveMultiDetailFragment.getMvpPresenter().C0(videoRoomSlaveMultiDetailFragment.b, 6);
    }

    public static final void x9(VideoRoomSlaveMultiDetailFragment videoRoomSlaveMultiDetailFragment) {
        videoRoomSlaveMultiDetailFragment.getMvpPresenter().C0(videoRoomSlaveMultiDetailFragment.b, 7);
    }

    public static final void y9(VideoRoomSlaveMultiDetailFragment videoRoomSlaveMultiDetailFragment) {
        videoRoomSlaveMultiDetailFragment.m6();
    }

    public static final void z9(VideoRoomSlaveMultiDetailFragment videoRoomSlaveMultiDetailFragment) {
        LogUtil.i("room_log ---> IM", "exit room -- showExitTipDialog");
        videoRoomSlaveMultiDetailFragment.getMvpPresenter().Q(null);
        videoRoomSlaveMultiDetailFragment.finish();
    }

    @Override // r7.t
    public void A0() {
        showDialogFragment((DialogFragment) MultiMicroApplySettingsDialog.q.a());
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected GiftLazyView A6() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        GiftLazyView giftLazyView = fragmentVideoSlaveMultiRoomDetailBinding.giftView;
        r.g(giftLazyView, "giftView");
        return giftLazyView;
    }

    @Override // a8.b
    public void B0(int i, IMChatRoomMember iMChatRoomMember) {
        r.h(iMChatRoomMember, "imChatRoomMember");
        j9(i, iMChatRoomMember);
    }

    @Override // com.kiyo.mobile.room.avroom.widget.dialog.w
    public void B2(RoomFunctionBean roomFunctionBean) {
        r.h(roomFunctionBean, "bean");
        RoomFunctionEnum functionType = roomFunctionBean.getFunctionType();
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = null;
        switch (functionType == null ? -1 : b.a[functionType.ordinal()]) {
            case 1:
                showDialogFragment((DialogFragment) MultiMicroApplySettingsDialog.q.a());
                break;
            case 2:
                if (AvRoomDataManager.get().isRoomAdmin()) {
                    FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding2 = this.s;
                    if (fragmentVideoSlaveMultiRoomDetailBinding2 == null) {
                        r.z("mBinding");
                    } else {
                        fragmentVideoSlaveMultiRoomDetailBinding = fragmentVideoSlaveMultiRoomDetailBinding2;
                    }
                    fragmentVideoSlaveMultiRoomDetailBinding.musicPlay.V();
                }
                break;
            case 3:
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
            case 4:
                if (roomFunctionBean.getImgRes() != R.mipmap.icon_room_reversal_close) {
                    FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding3 = this.s;
                    if (fragmentVideoSlaveMultiRoomDetailBinding3 == null) {
                        r.z("mBinding");
                    } else {
                        fragmentVideoSlaveMultiRoomDetailBinding = fragmentVideoSlaveMultiRoomDetailBinding3;
                    }
                    fragmentVideoSlaveMultiRoomDetailBinding.microContainer.D();
                    break;
                }
                break;
            case 5:
                Q1();
                break;
            case 6:
                S7();
                break;
            case 7:
                f9();
                break;
            case 8:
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
            case 9:
                AudioRoomBlackListActivity.a aVar3 = AudioRoomBlackListActivity.i;
                Context context = this.mContext;
                r.g(context, "mContext");
                aVar3.a(context);
                break;
            case 10:
                a8();
                break;
            case 11:
                FeedbackActivity.a aVar4 = FeedbackActivity.b;
                Context contextRequireContext3 = requireContext();
                r.g(contextRequireContext3, "requireContext(...)");
                aVar4.a(contextRequireContext3);
                break;
        }
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected InputMsgView B6() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        InputMsgView inputMsgView = fragmentVideoSlaveMultiRoomDetailBinding.inputLayout;
        r.g(inputMsgView, "inputLayout");
        return inputMsgView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected LuckyBagFloatView C6() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        LuckyBagFloatView luckyBagFloatView = fragmentVideoSlaveMultiRoomDetailBinding.luckyBag;
        r.g(luckyBagFloatView, "luckyBag");
        return luckyBagFloatView;
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void D1() {
        if (getMvpPresenter().T() == null || AvRoomDataManager.get().isRoomAdmin()) {
            return;
        }
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        fragmentVideoSlaveMultiRoomDetailBinding.bottomView.O();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected LuckyPoundView D6() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        LuckyPoundView luckyPoundView = fragmentVideoSlaveMultiRoomDetailBinding.luckyPound;
        r.g(luckyPoundView, "luckyPound");
        return luckyPoundView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void D7() {
        if (AvRoomDataManager.get().isRoomAdmin()) {
            FirebaseStatisticManager.onFirebaseEvent("room_click_linkmic");
            getMvpPresenter().Y();
            C9();
            return;
        }
        FirebaseStatisticManager.onFirebaseEvent("multi_video_room_click_linkmic");
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        if (roomInfo == null) {
            return;
        }
        if (AvRoomDataManager.get().isOwnerOnMic()) {
            toast(R.string.connecting_live);
            return;
        }
        if (!roomInfo.isFreeMicroState()) {
            getMvpPresenter().B0(true);
        } else if (AvRoomDataManager.get().findMultiMicroFreePosition() == Integer.MIN_VALUE) {
            toast(getString(R.string.no_empty_mic));
        } else {
            toast(getString(R.string.current_free_mic_mode));
        }
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected LudoGameFloatView E6() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        LudoGameFloatView ludoGameFloatView = fragmentVideoSlaveMultiRoomDetailBinding.ludoGame;
        r.g(ludoGameFloatView, "ludoGame");
        return ludoGameFloatView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public LudoGameView F6() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        LudoGameView ludoGameView = fragmentVideoSlaveMultiRoomDetailBinding.ludoView;
        r.g(ludoGameView, "ludoView");
        return ludoGameView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected MessageOperationView G6() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        MessageOperationView messageOperationView = fragmentVideoSlaveMultiRoomDetailBinding.messageOperationView;
        r.g(messageOperationView, "messageOperationView");
        return messageOperationView;
    }

    @Override // com.kiyo.mobile.room.avroom.dialog.apply.a.InterfaceC٠٠٠٩a
    public void H1() {
        getMvpPresenter().A0();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected MessageView H6() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        MessageView messageView = fragmentVideoSlaveMultiRoomDetailBinding.messageView;
        r.g(messageView, "messageView");
        return messageView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected i1 I6() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        VideoMultiMicroView videoMultiMicroView = fragmentVideoSlaveMultiRoomDetailBinding.microContainer;
        r.g(videoMultiMicroView, "microContainer");
        return videoMultiMicroView;
    }

    @Override // r7.a
    public void J0() {
        int iFindMultiMicroFreePosition = AvRoomDataManager.get().findMultiMicroFreePosition();
        if (iFindMultiMicroFreePosition == Integer.MIN_VALUE) {
            toast(getString(R.string.no_empty_mic));
            return;
        }
        RoomInfo roomInfoT = getMvpPresenter().T();
        LogUtil.i("room_log ---> IM", "do InviteUpMicroWaiting -- freePosition : " + iFindMultiMicroFreePosition + " ; isInviteUpMic : true ; roomType : " + (roomInfoT != null ? roomInfoT.getRoomType() : 0) + " ; roomId : " + (roomInfoT != null ? roomInfoT.getRoomId() : 0L));
        getMvpPresenter().J0(iFindMultiMicroFreePosition, true);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected RoomLevelTaskFloatView J6() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        return fragmentVideoSlaveMultiRoomDetailBinding.roomLevelTask;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected RoomMissionUpdateView K6() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        RoomMissionUpdateView roomMissionUpdateView = fragmentVideoSlaveMultiRoomDetailBinding.roomMissionView;
        r.g(roomMissionUpdateView, "roomMissionView");
        return roomMissionUpdateView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void K7() {
        ArrayList arrayList = new ArrayList();
        UserInfo currentUserInfo = getMvpPresenter().getCurrentUserInfo();
        if (currentUserInfo != null && currentUserInfo.isOuterTube()) {
            int color = androidx.core.content.a.getColor(requireContext(), R.color.color_D8281F);
            arrayList.add(new uf.a(color, getString(R.string.warn_anchor), new uf.a.a() { // from class: j8.m0
                public final void onClick() {
                    VideoRoomSlaveMultiDetailFragment.A9(this.a);
                }
            }));
            arrayList.add(new uf.a(color, getString(R.string.official_kick_out_anchor), new uf.a.a() { // from class: j8.n0
                public final void onClick() {
                    VideoRoomSlaveMultiDetailFragment.B9(this.a);
                }
            }));
            uf.a aVarU = ButtonItemFactory.u(getContext(), color, getString(R.string.official_reset_room_name), getString(R.string.official_reset_room_name_tip), new uf.a.a() { // from class: j8.o0
                public final void onClick() {
                    VideoRoomSlaveMultiDetailFragment.w9(this.a);
                }
            });
            r.g(aVarU, "createResetItem(...)");
            arrayList.add(aVarU);
            uf.a aVarU2 = ButtonItemFactory.u(getContext(), color, getString(R.string.official_reset_room_avater), getString(R.string.official_reset_room_avater_tip), new uf.a.a() { // from class: j8.p0
                public final void onClick() {
                    VideoRoomSlaveMultiDetailFragment.x9(this.a);
                }
            });
            r.g(aVarU2, "createResetItem(...)");
            arrayList.add(aVarU2);
            arrayList.add(new uf.a(color, getString(R.string.ban_type_anchor), new uf.a.a() { // from class: j8.q0
                public final void onClick() {
                    VideoRoomSlaveMultiDetailFragment.y9(this.a);
                }
            }));
        }
        arrayList.add(new uf.a(getString(R.string.exit_the_room), new uf.a.a() { // from class: j8.e0
            public final void onClick() {
                VideoRoomSlaveMultiDetailFragment.z9(this.a);
            }
        }));
        getDialogManager().s(arrayList, getString(R.string.cancel), true);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment, com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void L7(long j, String str) {
        r.h(str, "avater");
        z6().B0(j, str);
        z6().N(this);
        z6().C0();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected TurntableFloatView M6() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        TurntableFloatView turntableFloatView = fragmentVideoSlaveMultiRoomDetailBinding.turntable;
        r.g(turntableFloatView, "turntable");
        return turntableFloatView;
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void Q() {
        e9();
    }

    @Override // com.kiyo.mobile.room.avroom.other.n
    public void T0(int i) {
        if (AvRoomDataManager.get().isRoomAdmin()) {
            n9(i, false);
        } else {
            toast(getString(AvRoomDataManager.get().isOwnerOnMic() ? R.string.can_not_up_lock_mic : R.string.mic_has_locked));
        }
    }

    @Override // com.kiyo.mobile.room.avroom.other.n
    public void V2(ContributeInfo contributeInfo, IMChatRoomMember iMChatRoomMember) {
        r.h(contributeInfo, "pkContributeInfo");
        J8(iMChatRoomMember);
    }

    @Override // com.kiyo.mobile.room.avroom.other.n
    public void X4(int i) {
        if (AvRoomDataManager.get().isRoomAdmin()) {
            n9(i, true);
            return;
        }
        VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
        r.e(mvpPresenter);
        if (mvpPresenter.r1()) {
            c9(i);
        } else if (AvRoomDataManager.get().isOwnerOnMic()) {
            toast(getString(R.string.non_free_can_not_move_mic));
        } else {
            getMvpPresenter().B0(true);
        }
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void Y7() {
        RoomFunctionDialog roomFunctionDialog = new RoomFunctionDialog();
        roomFunctionDialog.e6(getMvpPresenter().v0() ? 7 : 8);
        roomFunctionDialog.Y5(this);
        showDialogFragment((DialogFragment) roomFunctionDialog);
    }

    @Override // com.kiyo.mobile.room.avroom.dialog.apply.a.InterfaceC٠٠٠٩a
    public void b2() {
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        r.h(layoutInflater, "inflater");
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBindingInflate = FragmentVideoSlaveMultiRoomDetailBinding.inflate(layoutInflater, viewGroup, false);
        this.s = fragmentVideoSlaveMultiRoomDetailBindingInflate;
        if (fragmentVideoSlaveMultiRoomDetailBindingInflate == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBindingInflate = null;
        }
        ConstraintRootView constraintRootView = fragmentVideoSlaveMultiRoomDetailBindingInflate.getRoot();
        r.g(constraintRootView, "getRoot(...)");
        return constraintRootView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment, com.kiyo.mobile.room.avroom.other.n
    public void g3(int i, IMChatRoomMember iMChatRoomMember) {
        if (getMvpPresenter().T() == null || getMvpPresenter() == null) {
            return;
        }
        RoomQueueInfo roomQueueInfoW = getMvpPresenter().W(i);
        r.e(roomQueueInfoW);
        RoomMicInfo roomMicInfo = roomQueueInfoW.mRoomMicInfo;
        if (iMChatRoomMember == null && i == -1) {
            iMChatRoomMember = getMvpPresenter().h0();
            r.e(iMChatRoomMember);
            iMChatRoomMember.setDefaultInfo(true);
        }
        if (iMChatRoomMember == null || roomMicInfo == null) {
            return;
        }
        VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
        r.e(mvpPresenter);
        if (mvpPresenter.isMyself(iMChatRoomMember.getAccount())) {
            Y7();
            return;
        }
        if (!getMvpPresenter().v0()) {
            b8(iMChatRoomMember.getLongAccount());
        } else {
            if (AvRoomDataManager.get().isRoomOwner(iMChatRoomMember.getLongAccount())) { // [ROLE: Host / Master / Slave]
                b8(iMChatRoomMember.getLongAccount());
                return;
            }
            MultiUserInfoDialog multiUserInfoDialogA = MultiUserInfoDialog.k.a(i, iMChatRoomMember);
            multiUserInfoDialogA.V5(this);
            showDialogFragment((DialogFragment) multiUserInfoDialogA);
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return -1;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public AppCompatImageView y6() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        AppCompatImageView appCompatImageView = fragmentVideoSlaveMultiRoomDetailBinding.icRoomYouxi;
        r.g(appCompatImageView, "icRoomYouxi");
        return appCompatImageView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public DrawableTextView L6() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        DrawableTextView drawableTextView = fragmentVideoSlaveMultiRoomDetailBinding.tvTopTime;
        r.g(drawableTextView, "tvTopTime");
        return drawableTextView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void initiate() {
        super.initiate();
        this.p = f.a(requireContext(), 8.0f);
        this.q = getResources().getDisplayMetrics().widthPixels;
        Context contextRequireContext = requireContext();
        r.g(contextRequireContext, "requireContext(...)");
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        com.juxiao.screen.a aVar = new com.juxiao.screen.a(contextRequireContext, fragmentVideoSlaveMultiRoomDetailBinding.rlScreenClear);
        this.o = aVar;
        r.e(aVar);
        aVar.i(1);
        com.juxiao.screen.a aVar2 = this.o;
        r.e(aVar2);
        View[] viewArrG9 = g9();
        aVar2.c((View[]) Arrays.copyOf(viewArrG9, viewArrG9.length));
        com.juxiao.screen.a aVar3 = this.o;
        r.e(aVar3);
        aVar3.h(new c());
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void j6() {
        super.j6();
        this.r = true;
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        fragmentVideoSlaveMultiRoomDetailBinding.microContainer.v();
        RoomCommonTipDialog roomCommonTipDialog = this.u;
        if (roomCommonTipDialog != null) {
            r.e(roomCommonTipDialog);
            roomCommonTipDialog.dismiss();
            this.u = null;
        }
        RoomQueueInfo roomQueueMemberInfoMyself = AvRoomDataManager.get().getRoomQueueMemberInfoMyself();
        if ((roomQueueMemberInfoMyself != null ? roomQueueMemberInfoMyself.mRoomMicInfo : null) == null || roomQueueMemberInfoMyself.mChatRoomMember == null) {
            return;
        }
        RoomCommonTipDialog roomCommonTipDialogB = RoomCommonTipDialog.a.b(RoomCommonTipDialog.f, 0, 1, null);
        this.u = roomCommonTipDialogB;
        showDialogFragment((DialogFragment) roomCommonTipDialogB);
        getMvpPresenter().t1(false, roomQueueMemberInfoMyself.mRoomMicInfo.getPosition());
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void k6() {
        super.k6();
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        fragmentVideoSlaveMultiRoomDetailBinding.microContainer.x();
        RoomQueueInfo roomQueueMemberInfoMyself = AvRoomDataManager.get().getRoomQueueMemberInfoMyself();
        if ((roomQueueMemberInfoMyself != null ? roomQueueMemberInfoMyself.mRoomMicInfo : null) == null || roomQueueMemberInfoMyself.mChatRoomMember == null) {
            return;
        }
        getMvpPresenter().t1(true, roomQueueMemberInfoMyself.mRoomMicInfo.getPosition());
    }

    @Override // a8.b
    public void l1(int i, IMChatRoomMember iMChatRoomMember) {
        r.h(iMChatRoomMember, "imChatRoomMember");
        r9(i);
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void n(RoomMicroApplyInfo roomMicroApplyInfo) {
        if (roomMicroApplyInfo != null) {
            FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
            if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
                r.z("mBinding");
                fragmentVideoSlaveMultiRoomDetailBinding = null;
            }
            fragmentVideoSlaveMultiRoomDetailBinding.bottomView.setupAdminLianMicroView(roomMicroApplyInfo.getTotal() > 0);
        }
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void o4(LianMicroStatusInfo lianMicroStatusInfo) {
        D9(lianMicroStatusInfo);
    }

    @CoreEvent(coreClientClass = IRoomAttentionClient.class)
    public final void onAttentionRoom(boolean z) {
        s8().setAttention(z);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onDestroyView() {
        com.juxiao.screen.a aVar = this.o;
        if (aVar != null) {
            r.e(aVar);
            aVar.d();
            this.o = null;
        }
        e9();
        getDialogManager().f();
        t3();
        super.onDestroyView();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void onResume() {
        super.onResume();
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = null;
        if (this.r) {
            FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding2 = this.s;
            if (fragmentVideoSlaveMultiRoomDetailBinding2 == null) {
                r.z("mBinding");
                fragmentVideoSlaveMultiRoomDetailBinding2 = null;
            }
            fragmentVideoSlaveMultiRoomDetailBinding2.microContainer.x();
        } else {
            this.r = true;
        }
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding3 = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding3 == null) {
            r.z("mBinding");
        } else {
            fragmentVideoSlaveMultiRoomDetailBinding = fragmentVideoSlaveMultiRoomDetailBinding3;
        }
        fragmentVideoSlaveMultiRoomDetailBinding.musicPlay.X();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment, com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void onSetListener() {
        super.onSetListener();
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        fragmentVideoSlaveMultiRoomDetailBinding.icRoomSendGift.setOnClickListener(new d());
    }

    @CoreEvent(coreClientClass = IRoomCoreClient.class)
    public final void onShowGiftSelector() {
        M7();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void r6() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding2 = null;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        cVar.p(fragmentVideoSlaveMultiRoomDetailBinding.rlScreenClear);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding3 = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding3 == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding3 = null;
        }
        cVar.r(R.id.space_top, 3, fragmentVideoSlaveMultiRoomDetailBinding3.rlScreenClear.getId(), 3, f.f(requireContext()));
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding4 = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding4 == null) {
            r.z("mBinding");
        } else {
            fragmentVideoSlaveMultiRoomDetailBinding2 = fragmentVideoSlaveMultiRoomDetailBinding4;
        }
        cVar.i(fragmentVideoSlaveMultiRoomDetailBinding2.rlScreenClear);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected DrawableTextView r8() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        DrawableTextView drawableTextView = fragmentVideoSlaveMultiRoomDetailBinding.tvHour;
        r.g(drawableTextView, "tvHour");
        return drawableTextView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected RoomBannerViewPager s6() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        RoomBannerViewPager roomBannerViewPager = fragmentVideoSlaveMultiRoomDetailBinding.icRoomBanner;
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
            arrayList.add(new uf.a(getString(R.string.exit_the_room), new uf.a.a() { // from class: j8.l0
                public final void onClick() {
                    VideoRoomSlaveMultiDetailFragment.m9(this.a);
                }
            }));
            getDialogManager().s(arrayList, getString(R.string.cancel), true);
        }
        return true;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected MicroUserInfoView s8() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        MicroUserInfoView microUserInfoView = fragmentVideoSlaveMultiRoomDetailBinding.mivInfo;
        r.g(microUserInfoView, "mivInfo");
        return microUserInfoView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected q t6() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        VideoSlaveBottomView videoSlaveBottomView = fragmentVideoSlaveMultiRoomDetailBinding.bottomView;
        r.g(videoSlaveBottomView, "bottomView");
        return videoSlaveBottomView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected VideoOnlineMembersView t8() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        VideoOnlineMembersView videoOnlineMembersView = fragmentVideoSlaveMultiRoomDetailBinding.onlineView;
        r.g(videoOnlineMembersView, "onlineView");
        return videoOnlineMembersView;
    }

    @Override // a8.b
    public void u(int i, long j, String str) {
        r.h(str, "avater");
        L7(j, str);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected CoinRainBannerView u6() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        CoinRainBannerView coinRainBannerView = fragmentVideoSlaveMultiRoomDetailBinding.coinRainBanner;
        r.g(coinRainBannerView, "coinRainBanner");
        return coinRainBannerView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment, com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void u7(RoomInfo roomInfo) {
        r.h(roomInfo, "roomInfo");
        super.u7(roomInfo);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding2 = null;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        fragmentVideoSlaveMultiRoomDetailBinding.clearScreenView.q();
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding3 = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding3 == null) {
            r.z("mBinding");
        } else {
            fragmentVideoSlaveMultiRoomDetailBinding2 = fragmentVideoSlaveMultiRoomDetailBinding3;
        }
        fragmentVideoSlaveMultiRoomDetailBinding2.microContainer.q(roomInfo.getSeats());
        n(new RoomMicroApplyInfo());
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected CoinRainSuccessView v6() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        CoinRainSuccessView coinRainSuccessView = fragmentVideoSlaveMultiRoomDetailBinding.coinRainSuccessView;
        r.g(coinRainSuccessView, "coinRainSuccessView");
        return coinRainSuccessView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment, com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void v7(RoomEvent roomEvent) {
        r.h(roomEvent, "roomEvent");
        if (getMvpPresenter() != null) {
            int event = roomEvent.getEvent();
            if (event == 2) {
                LogUtil.i(((AbstractMvpFragment) this).TAG, "KICK_OUT_ROOM");
                if (StringUtils.isNotEmpty(roomEvent.getReason_msg())) {
                    toast(roomEvent.getReason_msg());
                }
                finish();
            } else if (event == 4 || event == 6) {
                if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) { // [ROLE: Self vs Other]
                    AvRoomDataManager.get().setApplyMicroInMultiVideoRoom(false);
                    t9();
                }
            } else if (event == 9) {
                if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) { // [ROLE: Self vs Other]
                    e9();
                }
                u9(roomEvent);
            } else if (event == 41) {
                RoomQueueInfo roomQueueMemberInfoMyself = AvRoomDataManager.get().getRoomQueueMemberInfoMyself();
                if ((roomQueueMemberInfoMyself != null ? roomQueueMemberInfoMyself.mRoomMicInfo : null) == null || roomQueueMemberInfoMyself.mChatRoomMember == null) {
                    AvRoomDataManager.get().setApplyMicroInMultiVideoRoom(false);
                }
            } else if (event == 109) {
                s9(roomEvent);
            } else if (event == 119) {
                LogUtil.i("room_log ---> IM", "下麦 --VIDEO_ROOM_SWITCH_BACKGROUND_TIMEOUT -- 用户切换到后台超过两分钟导致的下麦处理。");
                f9();
            } else if (event == 11) {
                n(new RoomMicroApplyInfo());
                if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) { // [ROLE: Self vs Other]
                    e9();
                }
            } else if (event == 12) {
                n(new RoomMicroApplyInfo());
                if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) { // [ROLE: Self vs Other]
                    CoreManager.notifyClients(IRoomCoreClient.class, "onHideMicroApplyDialog", new Object[0]);
                }
            } else if (event == 111) {
                n(new RoomMicroApplyInfo());
                AvRoomDataManager.get().setApplyMicroInMultiVideoRoom(false);
                e9();
            } else if (event != 112) {
                switch (event) {
                    case 54:
                        boolean zIsLianMicroAgree = roomEvent.isLianMicroAgree();
                        String reason_msg = roomEvent.getReason_msg();
                        AvRoomDataManager.get().setApplyMicroInMultiVideoRoom(zIsLianMicroAgree);
                        if (!zIsLianMicroAgree) {
                            t9();
                        }
                        n(roomEvent.getRoomMicroApplyInfo());
                        toast(reason_msg);
                        break;
                    case 55:
                    case 56:
                    case 57:
                        n(roomEvent.getRoomMicroApplyInfo());
                        break;
                }
            } else {
                toast(getString(R.string.room_owner_forbid_user_mic_tip));
            }
        }
        super.v7(roomEvent);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected DrawableTextView v8() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        DrawableTextView drawableTextView = fragmentVideoSlaveMultiRoomDetailBinding.tvContributeNum;
        r.g(drawableTextView, "tvContributeNum");
        return drawableTextView;
    }

    @Override // com.kiyo.mobile.room.avroom.dialog.apply.a.InterfaceC٠٠٠٩a
    public void w3() {
        FirebaseStatisticManager.onFirebaseEvent("multi_video_room_apply_video_mic");
        BlockInfo blockUpMicInfo = AvRoomDataManager.get().getBlockUpMicInfo();
        if (blockUpMicInfo != null) {
            Z4(true, blockUpMicInfo, null);
        } else {
            getMvpPresenter().z0(true);
        }
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected CoinRainView w6() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        CoinRainView coinRainView = fragmentVideoSlaveMultiRoomDetailBinding.coinRainView;
        r.g(coinRainView, "coinRainView");
        return coinRainView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected RecycledImageView w8() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        RecycledImageView recycledImageView = fragmentVideoSlaveMultiRoomDetailBinding.ivClose;
        r.g(recycledImageView, "ivClose");
        return recycledImageView;
    }

    @Override // a8.b
    public void x4(int i, long j) {
        b8(j);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected ComingMsgView x6() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        ComingMsgView comingMsgView = fragmentVideoSlaveMultiRoomDetailBinding.cmvMsg;
        r.g(comingMsgView, "cmvMsg");
        return comingMsgView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected RecycledImageView x8() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        RecycledImageView recycledImageView = fragmentVideoSlaveMultiRoomDetailBinding.ivMission;
        r.g(recycledImageView, "ivMission");
        return recycledImageView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected GiftPagerSelector z6() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.s;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoSlaveMultiRoomDetailBinding = null;
        }
        GiftPagerSelector giftPagerSelector = fragmentVideoSlaveMultiRoomDetailBinding.giftSelector;
        r.g(giftPagerSelector, "giftSelector");
        return giftPagerSelector;
    }
}