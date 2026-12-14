package com.kiyo.mobile.room.avroom.fragment.video;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import androidx.fragment.app.DialogFragment;
import com.blankj.utilcode.util.ToastUtils;
import com.juxiao.androidx.widget.DrawableTextView;
import com.juxiao.androidx.widget.f;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.room.avroom.activity.AudioRoomBlackListActivity;
import com.kiyo.mobile.room.avroom.activity.RoomManagerListActivity;
import com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity;
import com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyMasterDialog;
import com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog;
import com.kiyo.mobile.room.avroom.dialog.exit.RoomCommonTipDialog;
import com.kiyo.mobile.room.avroom.dialog.exit.VideoRoomMasterExitDialog;
import com.kiyo.mobile.room.avroom.dialog.multi.MultiUserInfoDialog;
import com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterMultiDetailFragment;
import com.kiyo.mobile.room.avroom.other.ButtonItemFactory;
import com.kiyo.mobile.room.avroom.widget.bottom.VideoMultiMasterBottomView;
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
import com.tongdaxing.erban.databinding.FragmentVideoMasterMultiRoomDetailBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.BlockInfo;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionBean;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo;
import com.tongdaxing.xchat_core.bean.room.pk.ContributeInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.JavaUtil;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import n8.q;
import r7.t;
import v7.g;

@lf.b(VideoRoomDetailPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Host / Master
 * Detected Roles: Video Live Room (Camera / Stream), Room Master / Host Perspective, Room Moderator / Banned / Blacklisted
 * Domain Role Signals: MultiMicroApplyMasterDialog, MultiMicroApplySettingsDialog, multiMicroApplyMasterDialogA, multiMicroApplyMasterDialogB, RoomManagerListActivity
 */
public final class VideoRoomMasterMultiDetailFragment extends VideoRoomDetailFragment implements t, a8.b, g {
    public static final a s = new a(null);
    private boolean o;
    private int p = 4;
    private FragmentVideoMasterMultiRoomDetailBinding q;
    private RoomCommonTipDialog r;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final VideoRoomMasterMultiDetailFragment a(long j, int i, int i2) {
            VideoRoomMasterMultiDetailFragment videoRoomMasterMultiDetailFragment = new VideoRoomMasterMultiDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("ROOM_SEAT_COUNT", i2);
            bundle.putLong("ROOM_UID", j);
            bundle.putInt("ROOM_TYPE", i);
            videoRoomMasterMultiDetailFragment.setArguments(bundle);
            return videoRoomMasterMultiDetailFragment;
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

    private final void M8(RoomInfo roomInfo) {
        if (roomInfo.isOpenFeeRoom()) {
            getMvpPresenter().m1(roomInfo);
        }
    }

    private final void P8(int i, IMChatRoomMember iMChatRoomMember) {
        RoomInfo roomInfo;
        if (!AvRoomDataManager.get().isOnMic(JavaUtil.str2long(iMChatRoomMember.getAccount())) || (roomInfo = AvRoomDataManager.get().getRoomInfo()) == null) {
            return;
        }
        IMNetEaseManager.get().kickMicroPhoneBySdk(i, JavaUtil.str2long(iMChatRoomMember.getAccount()), roomInfo.getRoomId());
    }

    private final void Q8(final int i, boolean z) {
        final RoomQueueInfo roomQueueInfoW = getMvpPresenter().W(i);
        if (roomQueueInfoW == null || getMvpPresenter() == null || i == -1) {
            return;
        }
        ArrayList arrayList = new ArrayList(z ? 2 : 1);
        if (z) {
            arrayList.add(new uf.a(getString(R.string.invite_text), new uf.a.a() { // from class: j8.p
                public final void onClick() {
                    VideoRoomMasterMultiDetailFragment.R8(i, this);
                }
            }));
        }
        uf.a aVarT = ButtonItemFactory.t(roomQueueInfoW.mRoomMicInfo.isMicLock(), new uf.a.a() { // from class: j8.q
            public final void onClick() {
                VideoRoomMasterMultiDetailFragment.S8(this.a, i, roomQueueInfoW);
            }
        });
        r.g(aVarT, "createMicroLockOrUnLockItem(...)");
        arrayList.add(aVarT);
        getDialogManager().r(arrayList, getString(R.string.cancel));
    }

    public static final void R8(int i, VideoRoomMasterMultiDetailFragment videoRoomMasterMultiDetailFragment) {
        MultiMicroApplyMasterDialog multiMicroApplyMasterDialogA = MultiMicroApplyMasterDialog.h.a(1, i);
        multiMicroApplyMasterDialogA.T5(videoRoomMasterMultiDetailFragment);
        videoRoomMasterMultiDetailFragment.showDialogFragment((DialogFragment) multiMicroApplyMasterDialogA);
    }

    public static final void S8(VideoRoomMasterMultiDetailFragment videoRoomMasterMultiDetailFragment, int i, RoomQueueInfo roomQueueInfo) {
        videoRoomMasterMultiDetailFragment.getMvpPresenter().G0(i, !roomQueueInfo.mRoomMicInfo.isMicLock());
    }

    private final void T8(int i) {
        RoomQueueInfo roomQueueInfoW = getMvpPresenter().W(i);
        if ((roomQueueInfoW != null ? roomQueueInfoW.mChatRoomMember : null) != null && roomQueueInfoW.mRoomMicInfo != null && getMvpPresenter() != null) {
            getMvpPresenter().H0(i, roomQueueInfoW.mRoomMicInfo.isMicMute());
            return;
        }
        LogUtil.d(((AbstractMvpFragment) this).TAG, "operatorMicroMuteState : microPosition : " + i + " ; roomQueueInfo == null");
    }

    private final void U8() {
        MultiMicroApplyMasterDialog multiMicroApplyMasterDialogB = MultiMicroApplyMasterDialog.a.b(MultiMicroApplyMasterDialog.h, 0, 0, 3, null);
        multiMicroApplyMasterDialogB.T5(this);
        showDialogFragment((DialogFragment) multiMicroApplyMasterDialogB);
    }

    @Override // r7.t
    public void A0() {
        showDialogFragment((DialogFragment) MultiMicroApplySettingsDialog.q.a());
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected GiftLazyView A6() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        GiftLazyView giftLazyView = fragmentVideoMasterMultiRoomDetailBinding.giftView;
        r.g(giftLazyView, "giftView");
        return giftLazyView;
    }

    @Override // a8.b
    public void B0(int i, IMChatRoomMember iMChatRoomMember) {
        r.h(iMChatRoomMember, "imChatRoomMember");
        P8(i, iMChatRoomMember);
    }

    @Override // com.kiyo.mobile.room.avroom.widget.dialog.w
    public void B2(RoomFunctionBean roomFunctionBean) {
        r.h(roomFunctionBean, "bean");
        RoomFunctionEnum functionType = roomFunctionBean.getFunctionType();
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = null;
        switch (functionType == null ? -1 : b.a[functionType.ordinal()]) {
            case 1:
                showDialogFragment((DialogFragment) MultiMicroApplySettingsDialog.q.a());
                break;
            case 2:
                this.o = false;
                FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding2 = this.q;
                if (fragmentVideoMasterMultiRoomDetailBinding2 == null) {
                    r.z("mBinding");
                } else {
                    fragmentVideoMasterMultiRoomDetailBinding = fragmentVideoMasterMultiRoomDetailBinding2;
                }
                fragmentVideoMasterMultiRoomDetailBinding.musicPlay.V();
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
                    FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding3 = this.q;
                    if (fragmentVideoMasterMultiRoomDetailBinding3 == null) {
                        r.z("mBinding");
                    } else {
                        fragmentVideoMasterMultiRoomDetailBinding = fragmentVideoMasterMultiRoomDetailBinding3;
                    }
                    fragmentVideoMasterMultiRoomDetailBinding.microContainer.D();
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
                RoomSettingsActivity.a aVar = RoomSettingsActivity.i;
                Context contextRequireContext = requireContext();
                r.g(contextRequireContext, "requireContext(...)");
                aVar.a(contextRequireContext);
                break;
            case 8:
                RoomManagerListActivity.a aVar2 = RoomManagerListActivity.h;
                Context context = this.mContext;
                r.g(context, "mContext");
                aVar2.a(context);
                break;
            case 9:
                AudioRoomBlackListActivity.a aVar3 = AudioRoomBlackListActivity.i;
                Context context2 = this.mContext;
                r.g(context2, "mContext");
                aVar3.a(context2);
                break;
            case 10:
                a8();
                break;
            case 11:
                FeedbackActivity.a aVar4 = FeedbackActivity.b;
                Context contextRequireContext2 = requireContext();
                r.g(contextRequireContext2, "requireContext(...)");
                aVar4.a(contextRequireContext2);
                break;
        }
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected InputMsgView B6() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        InputMsgView inputMsgView = fragmentVideoMasterMultiRoomDetailBinding.inputLayout;
        r.g(inputMsgView, "inputLayout");
        return inputMsgView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected LuckyBagFloatView C6() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        LuckyBagFloatView luckyBagFloatView = fragmentVideoMasterMultiRoomDetailBinding.luckyBag;
        r.g(luckyBagFloatView, "luckyBag");
        return luckyBagFloatView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected LuckyPoundView D6() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        LuckyPoundView luckyPoundView = fragmentVideoMasterMultiRoomDetailBinding.luckyPound;
        r.g(luckyPoundView, "luckyPound");
        return luckyPoundView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void D7() {
        FirebaseStatisticManager.onFirebaseEvent("room_click_linkmic");
        getMvpPresenter().Y();
        U8();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected LudoGameFloatView E6() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        LudoGameFloatView ludoGameFloatView = fragmentVideoMasterMultiRoomDetailBinding.ludoGame;
        r.g(ludoGameFloatView, "ludoGame");
        return ludoGameFloatView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected LudoGameView F6() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        LudoGameView ludoGameView = fragmentVideoMasterMultiRoomDetailBinding.ludoView;
        r.g(ludoGameView, "ludoView");
        return ludoGameView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected MessageOperationView G6() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        MessageOperationView messageOperationView = fragmentVideoMasterMultiRoomDetailBinding.messageOperationView;
        r.g(messageOperationView, "messageOperationView");
        return messageOperationView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected MessageView H6() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        MessageView messageView = fragmentVideoMasterMultiRoomDetailBinding.messageView;
        r.g(messageView, "messageView");
        return messageView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected i1 I6() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        VideoMultiMicroView videoMultiMicroView = fragmentVideoMasterMultiRoomDetailBinding.microContainer;
        r.g(videoMultiMicroView, "microContainer");
        return videoMultiMicroView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected RoomLevelTaskFloatView J6() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        return fragmentVideoMasterMultiRoomDetailBinding.roomLevelTask;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected RoomMissionUpdateView K6() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        RoomMissionUpdateView roomMissionUpdateView = fragmentVideoMasterMultiRoomDetailBinding.roomMissionView;
        r.g(roomMissionUpdateView, "roomMissionView");
        return roomMissionUpdateView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void K7() {
        VideoRoomMasterExitDialog videoRoomMasterExitDialogA = VideoRoomMasterExitDialog.d.a();
        videoRoomMasterExitDialogA.T5(this);
        showDialogFragment((DialogFragment) videoRoomMasterExitDialogA);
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
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        TurntableFloatView turntableFloatView = fragmentVideoMasterMultiRoomDetailBinding.turntable;
        r.g(turntableFloatView, "turntable");
        return turntableFloatView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public AppCompatImageView y6() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        AppCompatImageView appCompatImageView = fragmentVideoMasterMultiRoomDetailBinding.icRoomYouxi;
        r.g(appCompatImageView, "icRoomYouxi");
        return appCompatImageView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public DrawableTextView L6() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        DrawableTextView drawableTextView = fragmentVideoMasterMultiRoomDetailBinding.tvTopTime;
        r.g(drawableTextView, "tvTopTime");
        return drawableTextView;
    }

    @Override // com.kiyo.mobile.room.avroom.other.n
    public void T0(int i) {
        Q8(i, false);
    }

    @Override // com.kiyo.mobile.room.avroom.other.n
    public void V2(ContributeInfo contributeInfo, IMChatRoomMember iMChatRoomMember) {
        r.h(contributeInfo, "pkContributeInfo");
        J8(iMChatRoomMember);
    }

    @Override // com.kiyo.mobile.room.avroom.other.n
    public void X4(int i) {
        Q8(i, true);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void Y7() {
        RoomFunctionDialog roomFunctionDialog = new RoomFunctionDialog();
        roomFunctionDialog.e6(6);
        roomFunctionDialog.Y5(this);
        showDialogFragment((DialogFragment) roomFunctionDialog);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        r.h(layoutInflater, "inflater");
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBindingInflate = FragmentVideoMasterMultiRoomDetailBinding.inflate(layoutInflater, viewGroup, false);
        this.q = fragmentVideoMasterMultiRoomDetailBindingInflate;
        if (fragmentVideoMasterMultiRoomDetailBindingInflate == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBindingInflate = null;
        }
        ConstraintLayout constraintLayout = fragmentVideoMasterMultiRoomDetailBindingInflate.getRoot();
        r.g(constraintLayout, "getRoot(...)");
        return constraintLayout;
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
        if (getMvpPresenter().isMyself(iMChatRoomMember.getAccount())) {
            Y7();
            return;
        }
        MultiUserInfoDialog multiUserInfoDialogA = MultiUserInfoDialog.k.a(i, iMChatRoomMember);
        multiUserInfoDialogA.V5(this);
        showDialogFragment((DialogFragment) multiUserInfoDialogA);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return -1;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void j6() {
        super.j6();
        this.o = true;
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        fragmentVideoMasterMultiRoomDetailBinding.microContainer.v();
        RoomCommonTipDialog roomCommonTipDialog = this.r;
        if (roomCommonTipDialog != null) {
            r.e(roomCommonTipDialog);
            roomCommonTipDialog.dismiss();
            this.r = null;
        }
        RoomCommonTipDialog roomCommonTipDialogB = RoomCommonTipDialog.a.b(RoomCommonTipDialog.f, 0, 1, null);
        this.r = roomCommonTipDialogB;
        showDialogFragment((DialogFragment) roomCommonTipDialogB);
        getMvpPresenter().t1(false, -1);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void k6() {
        super.k6();
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        fragmentVideoMasterMultiRoomDetailBinding.microContainer.x();
        getMvpPresenter().t1(true, -1);
    }

    @Override // a8.b
    public void l1(int i, IMChatRoomMember iMChatRoomMember) {
        r.h(iMChatRoomMember, "imChatRoomMember");
        T8(i);
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void n(RoomMicroApplyInfo roomMicroApplyInfo) {
        if (roomMicroApplyInfo == null) {
            return;
        }
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        fragmentVideoMasterMultiRoomDetailBinding.bottomView.N(!getMvpPresenter().s0(), roomMicroApplyInfo.getTotal() > 0);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void onFindViews() {
        super.onFindViews();
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        fragmentVideoMasterMultiRoomDetailBinding.microContainer.q(this.p);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        super.onInitArguments(bundle);
        if (bundle == null) {
            return;
        }
        this.p = bundle.getInt("ROOM_SEAT_COUNT", 4);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void onResume() {
        super.onResume();
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = null;
        if (this.o) {
            FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding2 = this.q;
            if (fragmentVideoMasterMultiRoomDetailBinding2 == null) {
                r.z("mBinding");
                fragmentVideoMasterMultiRoomDetailBinding2 = null;
            }
            fragmentVideoMasterMultiRoomDetailBinding2.microContainer.x();
        } else {
            this.o = true;
        }
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding3 = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding3 == null) {
            r.z("mBinding");
        } else {
            fragmentVideoMasterMultiRoomDetailBinding = fragmentVideoMasterMultiRoomDetailBinding3;
        }
        fragmentVideoMasterMultiRoomDetailBinding.musicPlay.X();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void r6() {
        c cVar = new c();
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding2 = null;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        cVar.p(fragmentVideoMasterMultiRoomDetailBinding.clMasterRoot);
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding3 = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding3 == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding3 = null;
        }
        cVar.r(R.id.space_top, 3, fragmentVideoMasterMultiRoomDetailBinding3.clMasterRoot.getId(), 3, f.f(requireContext()));
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding4 = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding4 == null) {
            r.z("mBinding");
        } else {
            fragmentVideoMasterMultiRoomDetailBinding2 = fragmentVideoMasterMultiRoomDetailBinding4;
        }
        cVar.i(fragmentVideoMasterMultiRoomDetailBinding2.clMasterRoot);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected DrawableTextView r8() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        DrawableTextView drawableTextView = fragmentVideoMasterMultiRoomDetailBinding.tvHour;
        r.g(drawableTextView, "tvHour");
        return drawableTextView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected RoomBannerViewPager s6() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        RoomBannerViewPager roomBannerViewPager = fragmentVideoMasterMultiRoomDetailBinding.icRoomBanner;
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
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        MicroUserInfoView microUserInfoView = fragmentVideoMasterMultiRoomDetailBinding.mivInfo;
        r.g(microUserInfoView, "mivInfo");
        return microUserInfoView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected q t6() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        VideoMultiMasterBottomView videoMultiMasterBottomView = fragmentVideoMasterMultiRoomDetailBinding.bottomView;
        r.g(videoMultiMasterBottomView, "bottomView");
        return videoMultiMasterBottomView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected VideoOnlineMembersView t8() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        VideoOnlineMembersView videoOnlineMembersView = fragmentVideoMasterMultiRoomDetailBinding.onlineView;
        r.g(videoOnlineMembersView, "onlineView");
        return videoOnlineMembersView;
    }

    @Override // a8.b
    public void u(int i, long j, String str) {
        r.h(str, "avater");
        L7(j, str);
    }

    @Override // v7.g
    public void u4() {
        LogUtil.i("room_log ---> IM", "exit room -- 用户主动退出房间。");
        p8();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected CoinRainBannerView u6() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        CoinRainBannerView coinRainBannerView = fragmentVideoMasterMultiRoomDetailBinding.coinRainBanner;
        r.g(coinRainBannerView, "coinRainBanner");
        return coinRainBannerView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment, com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void u7(RoomInfo roomInfo) {
        r.h(roomInfo, "roomInfo");
        super.u7(roomInfo);
        M8(roomInfo);
        D1();
        getMvpPresenter().Y();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected CoinRainSuccessView v6() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        CoinRainSuccessView coinRainSuccessView = fragmentVideoMasterMultiRoomDetailBinding.coinRainSuccessView;
        r.g(coinRainSuccessView, "coinRainSuccessView");
        return coinRainSuccessView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment, com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void v7(RoomEvent roomEvent) {
        r.h(roomEvent, "roomEvent");
        if (getMvpPresenter() != null) {
            int event = roomEvent.getEvent();
            if (event == 6 || event == 41) {
                getMvpPresenter().Y();
            } else if (event == 67) {
                String roomId = roomEvent.getRoomId();
                String clientType = roomEvent.getClientType();
                RoomInfo roomInfoT = getMvpPresenter().T();
                if (roomInfoT != null) {
                    r.e(roomId);
                    if (Long.parseLong(roomId) == roomInfoT.getRoomId()) {
                        r.e(clientType);
                        if (Integer.parseInt(clientType) == 1) {
                            LogUtil.i(((AbstractMvpFragment) this).TAG, "exit room -- CODE_FORCE_ON_LIVE clientType : " + clientType);
                            getMvpPresenter().Q(null);
                            finish();
                        }
                    }
                }
            } else if (event == 111) {
                n(new RoomMicroApplyInfo());
            } else if (event != 119) {
                switch (event) {
                    case 55:
                    case 56:
                    case 57:
                        n(roomEvent.getRoomMicroApplyInfo());
                        break;
                }
            } else {
                LogUtil.i("room_log ---> IM", "exit room --VIDEO_ROOM_SWITCH_BACKGROUND_TIMEOUT -- 用户切换到后台超过两分钟导致的退房处理。");
                p8();
            }
        }
        super.v7(roomEvent);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected DrawableTextView v8() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        DrawableTextView drawableTextView = fragmentVideoMasterMultiRoomDetailBinding.tvContributeNum;
        r.g(drawableTextView, "tvContributeNum");
        return drawableTextView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected CoinRainView w6() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        CoinRainView coinRainView = fragmentVideoMasterMultiRoomDetailBinding.coinRainView;
        r.g(coinRainView, "coinRainView");
        return coinRainView;
    }

    @Override // a8.b
    public void x4(int i, long j) {
        b8(j);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected ComingMsgView x6() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        ComingMsgView comingMsgView = fragmentVideoMasterMultiRoomDetailBinding.cmvMsg;
        r.g(comingMsgView, "cmvMsg");
        return comingMsgView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected RecycledImageView x8() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        RecycledImageView recycledImageView = fragmentVideoMasterMultiRoomDetailBinding.ivMission;
        r.g(recycledImageView, "ivMission");
        return recycledImageView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected GiftPagerSelector z6() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.q;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentVideoMasterMultiRoomDetailBinding = null;
        }
        GiftPagerSelector giftPagerSelector = fragmentVideoMasterMultiRoomDetailBinding.giftSelector;
        r.g(giftPagerSelector, "giftSelector");
        return giftPagerSelector;
    }
}