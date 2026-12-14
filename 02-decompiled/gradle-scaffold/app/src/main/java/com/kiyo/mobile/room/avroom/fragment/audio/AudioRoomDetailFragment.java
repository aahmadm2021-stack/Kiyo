package com.kiyo.mobile.room.avroom.fragment.audio;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import com.blankj.utilcode.util.ThreadUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.a0;
import com.juxiao.androidx.widget.DrawableTextView;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.activity.AudioRoomBlackListActivity;
import com.kiyo.mobile.room.avroom.activity.RoomFinishedActivity;
import com.kiyo.mobile.room.avroom.activity.RoomInviteActivity;
import com.kiyo.mobile.room.avroom.activity.RoomManagerListActivity;
import com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog;
import com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity;
import com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity;
import com.kiyo.mobile.room.avroom.activity.RoomTopicActivity;
import com.kiyo.mobile.room.avroom.dialog.apply.MicroAudioApplyListDialog;
import com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog;
import com.kiyo.mobile.room.avroom.dialog.check.RoomExceptionUserDialog;
import com.kiyo.mobile.room.avroom.dialog.movie.MovieListDialog;
import com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment;
import com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment;
import com.kiyo.mobile.room.avroom.other.ButtonItemFactory;
import com.kiyo.mobile.room.avroom.widget.audioPk.AudioPkPanelView;
import com.kiyo.mobile.room.avroom.widget.bottom.AudioBottomView;
import com.kiyo.mobile.room.avroom.widget.coinRain.CoinRainBannerView;
import com.kiyo.mobile.room.avroom.widget.coinRain.CoinRainSuccessView;
import com.kiyo.mobile.room.avroom.widget.coinRain.CoinRainView;
import com.kiyo.mobile.room.avroom.widget.dialog.RoomFunctionDialog;
import com.kiyo.mobile.room.avroom.widget.dialog.RoomTopicDetailDialog;
import com.kiyo.mobile.room.avroom.widget.enter.ComingMsgView;
import com.kiyo.mobile.room.avroom.widget.game.LudoGameFloatView;
import com.kiyo.mobile.room.avroom.widget.game.LudoGameView;
import com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView;
import com.kiyo.mobile.room.avroom.widget.level.RoomLevelTaskFloatView;
import com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView;
import com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView;
import com.kiyo.mobile.room.avroom.widget.micro.e1;
import com.kiyo.mobile.room.avroom.widget.movie.YoutubeView;
import com.kiyo.mobile.room.avroom.widget.msg.InputMsgView;
import com.kiyo.mobile.room.avroom.widget.msg.MessageOperationView;
import com.kiyo.mobile.room.avroom.widget.msg.MessageView;
import com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView;
import com.kiyo.mobile.room.avroom.widget.room.AudioRoomSlideLayout;
import com.kiyo.mobile.room.avroom.widget.room.RoomBannerViewPager;
import com.kiyo.mobile.room.avroom.widget.room.RoomConstraintLayout;
import com.kiyo.mobile.room.avroom.widget.room.RoomMissionUpdateView;
import com.kiyo.mobile.room.avroom.widget.turntable.TurntableFloatView;
import com.kiyo.mobile.room.dialog.audioPk.AudioPkCreatePkDialogFragment;
import com.kiyo.mobile.room.dialog.audioPk.AudioPkInviteFriendsListDialog;
import com.kiyo.mobile.room.dialog.audioPk.AudioPkInvitedUserDialog;
import com.kiyo.mobile.room.dialog.audioPk.AudioPkMatchSuccessDialog;
import com.kiyo.mobile.room.dialog.audioPk.AudioPkMatchWaitingDialog;
import com.kiyo.mobile.room.dialog.audioPk.AudioPkPickFailDialog;
import com.kiyo.mobile.room.dialog.audioPk.AudioPkResultDialog;
import com.kiyo.mobile.room.dialog.audioPk.AudioPkResultWithRewardDialog;
import com.kiyo.mobile.room.dialog.audioPk.AudioPkWaitUserAcceptDialog;
import com.kiyo.mobile.room.dialog.pk.PkInviteRejectDialog;
import com.kiyo.mobile.room.dialog.roomModel.RoomModeBirthdayGiftDialog;
import com.kiyo.mobile.room.dialog.roomModel.RoomModeBirthdayProgressDialog;
import com.kiyo.mobile.room.dialog.roomModel.RoomModeMusicListDialog;
import com.kiyo.mobile.room.dialog.roomModel.RoomModelDialog;
import com.kiyo.mobile.room.dialog.roomModel.RoomModelMusicModeDialog;
import com.kiyo.mobile.room.dialog.roomModel.RoomModelPairFailDialog;
import com.kiyo.mobile.room.dialog.roomModel.RoomModelPairSuccessDialog;
import com.kiyo.mobile.room.dialog.roomModel.RoomModelRuleDialog;
import com.kiyo.mobile.room.dialog.roomModel.RoomModelTipDialog;
import com.kiyo.mobile.room.gift.widget.GiftPagerSelector;
import com.kiyo.mobile.room.presenter.audio.AudioRoomDetailPresenter;
import com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.ui.widget.AnimationPlayerView;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.FragmentAudioRoomDetailBinding;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.BlockInfo;
import com.tongdaxing.xchat_core.bean.ChatRoomMessage;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.im.AudioPKInviteAttachment;
import com.tongdaxing.xchat_core.bean.im.AudioPKPanelInfoAttachment;
import com.tongdaxing.xchat_core.bean.im.AudioPkRejectedAttachment;
import com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionBean;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo;
import com.tongdaxing.xchat_core.bean.room.RoomPairResultInfo;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPKStateEnum;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkHelper;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkInfoDTO;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkInviteFriendEntity;
import com.tongdaxing.xchat_core.bean.room.audioPk.IAudioPkCoreClient;
import com.tongdaxing.xchat_core.bean.room.movie.RoomMovieInfo;
import com.tongdaxing.xchat_core.bean.room.prepare.RoomPreviewInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.IAudioRoomModeCoreClient;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelBirthdayProgressInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelUserInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.ChatUtil;
import com.tongdaxing.xchat_framework.util.util.JavaUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import h9.r;
import h9.w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.x;
import kotlin.ranges.n;
import l8.g;
import n8.q;
import n9.f1;
import n9.i1;
import n9.j0;
import of.h;
import r7.t;

@lf.b(AudioRoomDetailPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Self / Owner View, Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience, Room Moderator / Banned / Blacklisted, PK Team Leader vs Challenger
 * Self / Owner View Signals: isOwner
 * Domain Role Signals: MultiMicroApplySettingsDialog, isRoomOwner, micPosition, RoomManagerListActivity, isManager, PkInviteRejectDialog, pkInviteTime
 * Key Role Branches:
 *   - L310 [PK Role]: if (!TextUtils.equals(inviteData.getInviteUid(), String.valueOf(CoreManager.getCore(IAuthCore.cl
 *   - L364 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) {
 *   - L657 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) {
 *   - L746 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) {
 *   - L852 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) {
 */
public final class AudioRoomDetailFragment extends BaseRoomDetailFragment<com.kiyo.mobile.room.presenter.audio.b, AudioRoomDetailPresenter> implements com.kiyo.mobile.room.presenter.audio.b, e1, h9.a, r, w, g, com.kiyo.mobile.room.dialog.audioPk.a, l8.a, j0, t, com.kiyo.mobile.room.avroom.dialog.apply.a.InterfaceC٠٠٠٩a {
    public static final a p = new a(null);
    private FragmentAudioRoomDetailBinding n;
    private BaseCustomDialogFragment o;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final AudioRoomDetailFragment a(long j, int i) {
            AudioRoomDetailFragment audioRoomDetailFragment = new AudioRoomDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putLong("ROOM_UID", j);
            bundle.putInt("ROOM_TYPE", i);
            audioRoomDetailFragment.setArguments(bundle);
            return audioRoomDetailFragment;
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
                iArr[RoomFunctionEnum.ROOM_AUDIO_PK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_PLAY_MUSIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_PHOTO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_SETTING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_MANAGER_LIST.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_BLACK_LIST.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_FEEDBACK.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_PUBLIC_GIFT_INFO.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_SHARE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_ANOMALY_USER_DETECTION.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_REPORT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_MINIMIZE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_QUIT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[RoomFunctionEnum.ROOM_PRIVATE_CHAT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            a = iArr;
        }
    }

    public static final class c implements i1 {
        c() {
        }

        @Override // n9.i1
        public void a() {
            AudioRoomDetailFragment.this.showDialogFragment(RoomModelRuleDialog.a6(BaseUrl.ROOM_MODEL_RULE_TYPE_BIRTHDAY_GIFT));
        }
    }

    public static final class d implements i1 {
        final /* synthetic */ long b;

        d(long j) {
            this.b = j;
        }

        @Override // n9.i1
        public void a() {
            FirebaseStatisticManager.onFirebaseEvent("click_match_mode_cancel_confirm");
            AudioRoomDetailFragment.this.getMvpPresenter().k1(String.valueOf(this.b));
        }
    }

    public static final class e implements f1 {
        e() {
        }

        @Override // n9.f1
        public void a() {
            AudioRoomDetailFragment.this.F9();
        }
    }

    public static final class f implements ja.b {
        f() {
        }

        @Override // ja.b
        public void onClick() {
            AudioRoomDetailFragment.this.getMvpPresenter().Q(null);
            AudioRoomDetailFragment.this.finish();
        }
    }

    private final void A9(boolean z) {
        AudioPkCreatePkDialogFragment audioPkCreatePkDialogFragmentA = AudioPkCreatePkDialogFragment.o.a(z);
        audioPkCreatePkDialogFragmentA.f6(this);
        showDialogFragment((DialogFragment) audioPkCreatePkDialogFragmentA);
    }

    static /* synthetic */ void B9(AudioRoomDetailFragment audioRoomDetailFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        audioRoomDetailFragment.A9(z);
    }

    private final void C9(AudioPKPanelInfoAttachment audioPKPanelInfoAttachment) {
        if ((getMvpPresenter().x0() || getMvpPresenter().v0()) && audioPKPanelInfoAttachment != null) {
            if (audioPKPanelInfoAttachment.getUserInfo().getGoldReward() > 0.0d) {
                AudioPkResultWithRewardDialog audioPkResultWithRewardDialogA = AudioPkResultWithRewardDialog.e.a(audioPKPanelInfoAttachment);
                audioPkResultWithRewardDialogA.R5(this);
                showDialogFragment((DialogFragment) audioPkResultWithRewardDialogA);
            } else {
                AudioPkResultDialog audioPkResultDialogA = AudioPkResultDialog.e.a(audioPKPanelInfoAttachment);
                audioPkResultDialogA.R5(this);
                showDialogFragment((DialogFragment) audioPkResultDialogA);
            }
        }
    }

    private final void D9() {
        AudioPKInviteAttachment inviteData = AudioPkHelper.getInviteData();
        if ((getMvpPresenter().x0() || getMvpPresenter().v0()) && inviteData != null) {
            long pkInviteTime = AudioPkHelper.INSTANCE.getPkInviteTime() - System.currentTimeMillis();
            if (!TextUtils.equals(inviteData.getInviteUid(), String.valueOf(CoreManager.getCore(IAuthCore.class).getCurrentUid())) || pkInviteTime <= 0) { // [ROLE: PK Role]
                return;
            }
            inviteData.countdown = pkInviteTime;
            showDialogFragment((DialogFragment) AudioPkInvitedUserDialog.k.a(inviteData));
        }
    }

    private final void E9(LianMicroStatusInfo lianMicroStatusInfo) {
        q qVarT6 = t6();
        boolean z = false;
        if (lianMicroStatusInfo != null && lianMicroStatusInfo.getStatus() == 2) {
            z = true;
        }
        qVarT6.setApplyUpMicBtnStatus(z);
        b9();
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
        this.o = baseCustomDialogFragmentA;
    }

    public final void F9() {
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo != null) {
            Number numberValueOf = Long.valueOf(currentRoomInfo.getRoomId());
            if (numberValueOf.longValue() <= 0) {
                numberValueOf = null;
            }
            if (numberValueOf != null) {
                long jLongValue = numberValueOf.longValue();
                RoomModelDialog.a aVar = RoomModelDialog.B;
                RoomModelUserInfo roomModelUserInfo = new RoomModelUserInfo();
                roomModelUserInfo.setRoomId(jLongValue);
                roomModelUserInfo.setRoomMode(-1);
                roomModelUserInfo.setSeatCount(-1);
                roomModelUserInfo.setRoomOwner(AvRoomDataManager.get().isRoomOwner());
                roomModelUserInfo.setRoomOpen(true);
                roomModelUserInfo.setUpdate(true);
                RoomModelDialog roomModelDialogA = aVar.a(roomModelUserInfo);
                roomModelDialogA.S5(this);
                showDialogFragment((DialogFragment) roomModelDialogA);
            }
        }
    }

    private final void G9(AudioPKPanelInfoAttachment audioPKPanelInfoAttachment) {
        if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) { // [ROLE: Host / Master / Slave]
            AudioPkHelper audioPkHelper = AudioPkHelper.INSTANCE;
            audioPkHelper.updateState(AudioPKStateEnum.START_PK);
            CoreManager.notifyClients(IAudioPkCoreClient.class, "onAudioPkMatchSuccess", new Object[0]);
            if (audioPKPanelInfoAttachment == null) {
                return;
            }
            AudioPkInfoDTO userInfo = audioPKPanelInfoAttachment.getUserInfo();
            audioPkHelper.setInitiatorUid(userInfo != null ? userInfo.getInitiatorUid() : 0L);
            AudioPkMatchSuccessDialog audioPkMatchSuccessDialogA = AudioPkMatchSuccessDialog.f.a(audioPKPanelInfoAttachment);
            audioPkMatchSuccessDialogA.R5(this);
            showDialogFragment((DialogFragment) audioPkMatchSuccessDialogA);
        }
    }

    private final void I9(final RoomInfo roomInfo) {
        getDialogManager().z(getString(R.string.outer_warn_anchor), true, new vf.g.c() { // from class: d8.y
            public final void a() {
                AudioRoomDetailFragment.J9(this.a, roomInfo);
            }
        });
    }

    public static final void J9(AudioRoomDetailFragment audioRoomDetailFragment, RoomInfo roomInfo) {
        audioRoomDetailFragment.getDialogManager().D();
        audioRoomDetailFragment.getMvpPresenter().l1(roomInfo.getRoomId());
    }

    public static final void O8(AudioRoomDetailFragment audioRoomDetailFragment) {
        if (AudioPkHelper.hasInitiatePk()) {
            audioRoomDetailFragment.toast(R.string.audio_room_pk_in_pk_leave_hint);
        } else {
            audioRoomDetailFragment.getMvpPresenter().Q(null);
            audioRoomDetailFragment.finish();
        }
    }

    public static final void P8(AudioRoomDetailFragment audioRoomDetailFragment) {
        AvRoomDataManager.get().setMinimize(true);
        audioRoomDetailFragment.finish();
    }

    public static final void Q8(AudioRoomDetailFragment audioRoomDetailFragment, RoomInfo roomInfo) {
        audioRoomDetailFragment.I9(roomInfo);
    }

    public static final void R8(AudioRoomDetailFragment audioRoomDetailFragment, RoomInfo roomInfo) {
        audioRoomDetailFragment.d9(roomInfo);
    }

    public static final void S8(AudioRoomDetailFragment audioRoomDetailFragment) {
        audioRoomDetailFragment.getMvpPresenter().C0(audioRoomDetailFragment.b, 6);
    }

    public static final void T8(AudioRoomDetailFragment audioRoomDetailFragment) {
        audioRoomDetailFragment.getMvpPresenter().C0(audioRoomDetailFragment.b, 7);
    }

    public static final void U8(AudioRoomDetailFragment audioRoomDetailFragment) {
        audioRoomDetailFragment.m6();
    }

    public static final void V8(AudioRoomDetailFragment audioRoomDetailFragment) {
        if (AudioPkHelper.hasInitiatePk()) {
            audioRoomDetailFragment.toast(R.string.audio_room_pk_in_pk_leave_hint);
        } else {
            audioRoomDetailFragment.getMvpPresenter().Q(null);
            audioRoomDetailFragment.finish();
        }
    }

    public static final void W8(AudioRoomDetailFragment audioRoomDetailFragment) {
        AvRoomDataManager.get().setMinimize(true);
        audioRoomDetailFragment.finish();
    }

    public static final void X8(AudioRoomDetailFragment audioRoomDetailFragment) {
        audioRoomDetailFragment.Q7(2, audioRoomDetailFragment.b);
    }

    private final void Y8() {
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        long roomId = currentRoomInfo != null ? currentRoomInfo.getRoomId() : -1L;
        if (roomId > 0) {
            getMvpPresenter().d1(String.valueOf(roomId));
        }
    }

    private final void Z8(RoomPairResultInfo roomPairResultInfo) {
        if (roomPairResultInfo != null) {
            showDialogFragment((DialogFragment) RoomModelPairSuccessDialog.f.a(roomPairResultInfo));
        } else {
            showDialogFragment((DialogFragment) RoomModelPairFailDialog.c.a());
        }
    }

    private final void b9() {
        BaseCustomDialogFragment baseCustomDialogFragment = this.o;
        if (baseCustomDialogFragment != null) {
            kotlin.jvm.internal.r.e(baseCustomDialogFragment);
            baseCustomDialogFragment.dismiss();
            this.o = null;
        }
    }

    private final void d9(final RoomInfo roomInfo) {
        getDialogManager().z(getString(R.string.official_kick_out_anchor_tip), true, new vf.g.c() { // from class: d8.x
            public final void a() {
                AudioRoomDetailFragment.e9(this.a, roomInfo);
            }
        });
    }

    public static final void e9(AudioRoomDetailFragment audioRoomDetailFragment, RoomInfo roomInfo) {
        audioRoomDetailFragment.getDialogManager().D();
        audioRoomDetailFragment.getMvpPresenter().i1(roomInfo.getRoomId());
    }

    public static final void f9(AudioRoomDetailFragment audioRoomDetailFragment, IMChatRoomMember iMChatRoomMember) {
        audioRoomDetailFragment.b8(iMChatRoomMember.getLongAccount());
    }

    public static final void g9(AudioRoomDetailFragment audioRoomDetailFragment) {
        audioRoomDetailFragment.getMvpPresenter().J0(-1, false);
    }

    public static final void h9(AudioRoomDetailFragment audioRoomDetailFragment, IMChatRoomMember iMChatRoomMember, Ref.ObjectRef objectRef) {
        long longAccount = iMChatRoomMember.getLongAccount();
        String avatar = ((IMChatRoomMember) objectRef.element).getAvatar();
        kotlin.jvm.internal.r.g(avatar, "getAvatar(...)");
        audioRoomDetailFragment.L7(longAccount, avatar);
    }

    public static final void i9(AudioRoomDetailFragment audioRoomDetailFragment, IMChatRoomMember iMChatRoomMember) {
        audioRoomDetailFragment.b8(iMChatRoomMember.getLongAccount());
    }

    public static final void j9(AudioRoomDetailFragment audioRoomDetailFragment, int i, RoomMicInfo roomMicInfo) {
        audioRoomDetailFragment.getMvpPresenter().H0(i, roomMicInfo.isMicMute());
    }

    public static final void k9(AudioRoomDetailFragment audioRoomDetailFragment, int i, RoomMicInfo roomMicInfo) {
        audioRoomDetailFragment.getMvpPresenter().H0(i, roomMicInfo.isMicMute());
    }

    public static final void l9(AudioRoomDetailFragment audioRoomDetailFragment, IMChatRoomMember iMChatRoomMember, Ref.ObjectRef objectRef) {
        long longAccount = iMChatRoomMember.getLongAccount();
        String avatar = ((IMChatRoomMember) objectRef.element).getAvatar();
        kotlin.jvm.internal.r.g(avatar, "getAvatar(...)");
        audioRoomDetailFragment.L7(longAccount, avatar);
    }

    public static final void m9(AudioRoomDetailFragment audioRoomDetailFragment, IMChatRoomMember iMChatRoomMember) {
        audioRoomDetailFragment.b8(iMChatRoomMember.getLongAccount());
    }

    public static final void n9(AudioRoomDetailFragment audioRoomDetailFragment, int i, RoomMicInfo roomMicInfo) {
        audioRoomDetailFragment.getMvpPresenter().H0(i, roomMicInfo.isMicMute());
    }

    public static final void o9(AudioRoomDetailFragment audioRoomDetailFragment, int i, RoomMicInfo roomMicInfo) {
        audioRoomDetailFragment.getMvpPresenter().H0(i, roomMicInfo.isMicMute());
    }

    public static final void p9(AudioRoomDetailFragment audioRoomDetailFragment, IMChatRoomMember iMChatRoomMember) {
        audioRoomDetailFragment.b8(iMChatRoomMember.getLongAccount());
    }

    public static final void q9(AudioRoomDetailFragment audioRoomDetailFragment, int i) {
        RoomInviteActivity.w2(audioRoomDetailFragment.getActivity(), i);
    }

    public static final void r9(AudioRoomDetailFragment audioRoomDetailFragment, int i, RoomQueueInfo roomQueueInfo) {
        audioRoomDetailFragment.getMvpPresenter().H0(i, roomQueueInfo.mRoomMicInfo.isMicMute());
    }

    public static final void s9(AudioRoomDetailFragment audioRoomDetailFragment, int i, RoomQueueInfo roomQueueInfo) {
        audioRoomDetailFragment.getMvpPresenter().G0(i, !roomQueueInfo.mRoomMicInfo.isMicLock());
    }

    public static final void t9(AudioRoomDetailFragment audioRoomDetailFragment, int i) {
        audioRoomDetailFragment.getMvpPresenter().J0(i, false);
    }

    public static final void u9(AudioRoomDetailFragment audioRoomDetailFragment, int i) {
        audioRoomDetailFragment.getMvpPresenter().J0(i, false);
    }

    public static final void v9(AudioRoomDetailFragment audioRoomDetailFragment) {
        audioRoomDetailFragment.getMvpPresenter().Q(null);
        audioRoomDetailFragment.finish();
    }

    public static final void w9(AudioRoomDetailFragment audioRoomDetailFragment) {
        audioRoomDetailFragment.getMvpPresenter().Q(null);
        audioRoomDetailFragment.finish();
    }

    public static final void x9(AudioRoomDetailFragment audioRoomDetailFragment) {
        audioRoomDetailFragment.showDialogFragment((DialogFragment) MovieListDialog.p.a());
    }

    public static final void y9(AudioRoomDetailFragment audioRoomDetailFragment, boolean z) {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = audioRoomDetailFragment.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        fragmentAudioRoomDetailBinding.microContainer.setRoomApplyUpMic(z);
    }

    private final void z9(String str, String str2, String str3, String str4, AppCompatImageView appCompatImageView, AnimationPlayerView animationPlayerView) {
        if (StringUtils.isNotEmpty(str2) || StringUtils.isNotEmpty(str)) {
            animationPlayerView.setVisibility(0);
            appCompatImageView.setVisibility(8);
            animationPlayerView.w(str2, str, str3, null, null);
            kotlin.q qVar = kotlin.q.a;
            return;
        }
        animationPlayerView.setVisibility(8);
        appCompatImageView.setVisibility(0);
        if (StringUtils.isNotEmpty(str3)) {
            h.e(appCompatImageView, str3, Dimens.HD_360_W, Dimens.HD_640_H, R.mipmap.bg_room_audio_default);
        } else if (StringUtils.isNotEmpty(str4)) {
            h.e(appCompatImageView, str4, Dimens.HD_360_W, Dimens.HD_640_H, R.mipmap.bg_room_audio_default);
        } else {
            h.y(appCompatImageView, R.mipmap.bg_room_audio_default);
        }
    }

    @Override // com.kiyo.mobile.room.dialog.audioPk.a
    public void A(boolean z) {
        A9(z);
    }

    @Override // r7.t
    public void A0() {
        showDialogFragment((DialogFragment) MultiMicroApplySettingsDialog.q.a());
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected GiftLazyView A6() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        GiftLazyView giftLazyView = fragmentAudioRoomDetailBinding.giftView;
        kotlin.jvm.internal.r.g(giftLazyView, "giftView");
        return giftLazyView;
    }

    @Override // com.kiyo.mobile.room.avroom.widget.dialog.w
    public void B2(RoomFunctionBean roomFunctionBean) {
        kotlin.jvm.internal.r.h(roomFunctionBean, "bean");
        RoomFunctionEnum functionType = roomFunctionBean.getFunctionType();
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = null;
        switch (functionType == null ? -1 : b.a[functionType.ordinal()]) {
            case 1:
                FirebaseStatisticManager.onFirebaseEvent("click_room_mode_count");
                F9();
                break;
            case 2:
                FirebaseStatisticManager.onFirebaseEvent("click_PK_entry");
                B9(this, false, 1, null);
                break;
            case 3:
                FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = this.n;
                if (fragmentAudioRoomDetailBinding2 == null) {
                    kotlin.jvm.internal.r.z("mBinding");
                } else {
                    fragmentAudioRoomDetailBinding = fragmentAudioRoomDetailBinding2;
                }
                fragmentAudioRoomDetailBinding.musicView.V();
                break;
            case 4:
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
            case 5:
                if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) { // [ROLE: Host / Master / Slave]
                    RoomSettingsActivity.a aVar = RoomSettingsActivity.i;
                    Context contextRequireContext = requireContext();
                    kotlin.jvm.internal.r.g(contextRequireContext, "requireContext(...)");
                    aVar.a(contextRequireContext);
                } else {
                    FirebaseStatisticManager.onFirebaseEvent("click_room_setting");
                    RoomSettingsByAudienceActivity.a aVar2 = RoomSettingsByAudienceActivity.c;
                    Context contextRequireContext2 = requireContext();
                    kotlin.jvm.internal.r.g(contextRequireContext2, "requireContext(...)");
                    aVar2.a(contextRequireContext2);
                }
                break;
            case 6:
                RoomManagerListActivity.a aVar3 = RoomManagerListActivity.h;
                Context context = this.mContext;
                kotlin.jvm.internal.r.g(context, "mContext");
                aVar3.a(context);
                break;
            case 7:
                AudioRoomBlackListActivity.a aVar4 = AudioRoomBlackListActivity.i;
                Context context2 = this.mContext;
                kotlin.jvm.internal.r.g(context2, "mContext");
                aVar4.a(context2);
                break;
            case 8:
                FeedbackActivity.a aVar5 = FeedbackActivity.b;
                Context contextRequireContext3 = requireContext();
                kotlin.jvm.internal.r.g(contextRequireContext3, "requireContext(...)");
                aVar5.a(contextRequireContext3);
                break;
            case 9:
                DemoCache.saveRoomPublicGiftInfo(!DemoCache.readRoomPublicGiftInfo());
                break;
            case 10:
                a8();
                break;
            case 11:
                RoomInfo currentRoomInfo2 = AvRoomDataManager.get().getCurrentRoomInfo();
                long roomId = currentRoomInfo2 != null ? currentRoomInfo2.getRoomId() : -1L;
                if (roomId > 0) {
                    getDialogManager().D();
                    getMvpPresenter().N0(String.valueOf(roomId));
                }
                break;
            case 12:
                Q7(2, this.b);
                break;
            case 13:
                AvRoomDataManager.get().setMinimize(true);
                finish();
                break;
            case 14:
                getMvpPresenter().Q(null);
                finish();
                break;
            case 15:
                RoomPersonalChatDialog.a aVar6 = RoomPersonalChatDialog.c;
                Context contextRequireContext4 = requireContext();
                kotlin.jvm.internal.r.g(contextRequireContext4, "requireContext(...)");
                aVar6.a(contextRequireContext4);
                break;
        }
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected InputMsgView B6() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = null;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        fragmentAudioRoomDetailBinding.inputLayout.S(true);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding3 = this.n;
        if (fragmentAudioRoomDetailBinding3 == null) {
            kotlin.jvm.internal.r.z("mBinding");
        } else {
            fragmentAudioRoomDetailBinding2 = fragmentAudioRoomDetailBinding3;
        }
        InputMsgView inputMsgView = fragmentAudioRoomDetailBinding2.inputLayout;
        kotlin.jvm.internal.r.g(inputMsgView, "inputLayout");
        return inputMsgView;
    }

    @Override // h9.w
    public void C1(AudioPKPanelInfoAttachment audioPKPanelInfoAttachment) {
        H9(audioPKPanelInfoAttachment);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = null;
        if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) { // [ROLE: Host / Master / Slave]
            FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = this.n;
            if (fragmentAudioRoomDetailBinding2 == null) {
                kotlin.jvm.internal.r.z("mBinding");
                fragmentAudioRoomDetailBinding2 = null;
            }
            com.tongdaxing.erban.libcommon.ext.b.l(fragmentAudioRoomDetailBinding2.audioPkPanelView);
            FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding3 = this.n;
            if (fragmentAudioRoomDetailBinding3 == null) {
                kotlin.jvm.internal.r.z("mBinding");
            } else {
                fragmentAudioRoomDetailBinding = fragmentAudioRoomDetailBinding3;
            }
            com.tongdaxing.erban.libcommon.ext.b.h(fragmentAudioRoomDetailBinding.audioPkFloatView);
        } else {
            FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding4 = this.n;
            if (fragmentAudioRoomDetailBinding4 == null) {
                kotlin.jvm.internal.r.z("mBinding");
                fragmentAudioRoomDetailBinding4 = null;
            }
            com.tongdaxing.erban.libcommon.ext.b.h(fragmentAudioRoomDetailBinding4.audioPkPanelView);
            FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding5 = this.n;
            if (fragmentAudioRoomDetailBinding5 == null) {
                kotlin.jvm.internal.r.z("mBinding");
            } else {
                fragmentAudioRoomDetailBinding = fragmentAudioRoomDetailBinding5;
            }
            com.tongdaxing.erban.libcommon.ext.b.l(fragmentAudioRoomDetailBinding.audioPkFloatView);
        }
        Y8();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected LuckyBagFloatView C6() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        LuckyBagFloatView luckyBagFloatView = fragmentAudioRoomDetailBinding.luckyBag;
        kotlin.jvm.internal.r.g(luckyBagFloatView, "luckyBag");
        return luckyBagFloatView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void C7(RoomInfo roomInfo) {
        kotlin.jvm.internal.r.h(roomInfo, "roomInfo");
        super.C7(roomInfo);
        String roomModeVggUrl = roomInfo.getRoomModeVggUrl();
        String roomModeVapUrl = roomInfo.getRoomModeVapUrl();
        String roomModePicUrl = roomInfo.getRoomModePicUrl();
        String backPicUrl = roomInfo.getBackPicUrl();
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = null;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        RecycledImageView recycledImageView = fragmentAudioRoomDetailBinding.ivRoomBg;
        kotlin.jvm.internal.r.g(recycledImageView, "ivRoomBg");
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding3 = this.n;
        if (fragmentAudioRoomDetailBinding3 == null) {
            kotlin.jvm.internal.r.z("mBinding");
        } else {
            fragmentAudioRoomDetailBinding2 = fragmentAudioRoomDetailBinding3;
        }
        AnimationPlayerView animationPlayerView = fragmentAudioRoomDetailBinding2.animateRoomBg;
        kotlin.jvm.internal.r.g(animationPlayerView, "animateRoomBg");
        z9(roomModeVggUrl, roomModeVapUrl, roomModePicUrl, backPicUrl, recycledImageView, animationPlayerView);
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void D1() {
        if (getMvpPresenter().T() == null || AvRoomDataManager.get().isRoomAdmin()) {
            return;
        }
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = null;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        fragmentAudioRoomDetailBinding.bottomView.T();
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding3 = this.n;
        if (fragmentAudioRoomDetailBinding3 == null) {
            kotlin.jvm.internal.r.z("mBinding");
        } else {
            fragmentAudioRoomDetailBinding2 = fragmentAudioRoomDetailBinding3;
        }
        fragmentAudioRoomDetailBinding2.bottomView.setApplyUpMicBtnStatus(AvRoomDataManager.get().isApplyLianMicro());
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected LuckyPoundView D6() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        LuckyPoundView luckyPoundView = fragmentAudioRoomDetailBinding.luckyPound;
        kotlin.jvm.internal.r.g(luckyPoundView, "luckyPound");
        return luckyPoundView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void D7() {
        if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) { // [ROLE: Host / Master / Slave]
            return;
        }
        FirebaseStatisticManager.onFirebaseEvent("audio_room_click_linkmic");
        getMvpPresenter().B0(true);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected LudoGameFloatView E6() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        LudoGameFloatView ludoGameFloatView = fragmentAudioRoomDetailBinding.ludoGame;
        kotlin.jvm.internal.r.g(ludoGameFloatView, "ludoGame");
        return ludoGameFloatView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void E7() {
        FirebaseStatisticManager.onFirebaseEvent("click_PK_entry");
        B9(this, false, 1, null);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected LudoGameView F6() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        LudoGameView ludoGameView = fragmentAudioRoomDetailBinding.ludoView;
        kotlin.jvm.internal.r.g(ludoGameView, "ludoView");
        return ludoGameView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment, com.kiyo.mobile.room.avroom.other.s
    public void G0(int i) {
        super.G0(i);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = null;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        ConstraintLayout.b layoutParams = fragmentAudioRoomDetailBinding.spMsgTop.getLayoutParams();
        kotlin.jvm.internal.r.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = layoutParams;
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding3 = this.n;
        if (fragmentAudioRoomDetailBinding3 == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding3 = null;
        }
        int bottom = fragmentAudioRoomDetailBinding3.spMsgTop.getBottom();
        Dimens dimens = Dimens.INSTANCE;
        ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = n.g(bottom - (dimens.getMarginTopHeight() + dimens.getStatusBarHeight()), i);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding4 = this.n;
        if (fragmentAudioRoomDetailBinding4 == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding4 = null;
        }
        fragmentAudioRoomDetailBinding4.spMsgTop.setLayoutParams(bVar);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding5 = this.n;
        if (fragmentAudioRoomDetailBinding5 == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding5 = null;
        }
        ConstraintLayout.b layoutParams2 = fragmentAudioRoomDetailBinding5.spMsgBottom.getLayoutParams();
        kotlin.jvm.internal.r.f(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar2 = layoutParams2;
        ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin = i;
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding6 = this.n;
        if (fragmentAudioRoomDetailBinding6 == null) {
            kotlin.jvm.internal.r.z("mBinding");
        } else {
            fragmentAudioRoomDetailBinding2 = fragmentAudioRoomDetailBinding6;
        }
        fragmentAudioRoomDetailBinding2.spMsgBottom.setLayoutParams(bVar2);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected MessageOperationView G6() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        MessageOperationView messageOperationView = fragmentAudioRoomDetailBinding.messageOperationView;
        kotlin.jvm.internal.r.g(messageOperationView, "messageOperationView");
        return messageOperationView;
    }

    @Override // com.kiyo.mobile.room.avroom.dialog.apply.a.InterfaceC٠٠٠٩a
    public void H1() {
        getMvpPresenter().A0();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected MessageView H6() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        MessageView messageView = fragmentAudioRoomDetailBinding.messageView;
        kotlin.jvm.internal.r.g(messageView, "messageView");
        return messageView;
    }

    public final void H9(AudioPKPanelInfoAttachment audioPKPanelInfoAttachment) {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = null;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        fragmentAudioRoomDetailBinding.audioPkPanelView.I(audioPKPanelInfoAttachment);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding3 = this.n;
        if (fragmentAudioRoomDetailBinding3 == null) {
            kotlin.jvm.internal.r.z("mBinding");
        } else {
            fragmentAudioRoomDetailBinding2 = fragmentAudioRoomDetailBinding3;
        }
        fragmentAudioRoomDetailBinding2.audioPkFloatView.setupAudioPkFloatView(audioPKPanelInfoAttachment);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected com.kiyo.mobile.room.avroom.widget.micro.i1 I6() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        AudioMicroView audioMicroView = fragmentAudioRoomDetailBinding.microContainer;
        kotlin.jvm.internal.r.g(audioMicroView, "microContainer");
        return audioMicroView;
    }

    @Override // l8.g
    public void J2() {
        FirebaseStatisticManager.onFirebaseEvent("click_PK_rule2");
        CommonWebViewActivity.a aVar = CommonWebViewActivity.C;
        Context context = this.mContext;
        kotlin.jvm.internal.r.g(context, "mContext");
        aVar.b(context, BaseUrl.getAudioPkRuleUrl());
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected RoomLevelTaskFloatView J6() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        RoomLevelTaskFloatView roomLevelTaskFloatView = fragmentAudioRoomDetailBinding.roomLevelTask;
        kotlin.jvm.internal.r.g(roomLevelTaskFloatView, "roomLevelTask");
        return roomLevelTaskFloatView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected RoomMissionUpdateView K6() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        RoomMissionUpdateView roomMissionUpdateView = fragmentAudioRoomDetailBinding.roomMissionView;
        kotlin.jvm.internal.r.g(roomMissionUpdateView, "roomMissionView");
        return roomMissionUpdateView;
    }

    @Override // com.kiyo.mobile.room.avroom.other.n
    public void L2() {
        RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT != null) {
            Number numberValueOf = Long.valueOf(roomInfoT.getRoomId());
            if (numberValueOf.longValue() <= 0) {
                numberValueOf = null;
            }
            if (numberValueOf != null) {
                long jLongValue = numberValueOf.longValue();
                RoomModelTipDialog roomModelTipDialogB = RoomModelTipDialog.a.b(RoomModelTipDialog.h, null, getString(R.string.room_model_pair_stop_tip), null, 5, null);
                roomModelTipDialogB.R5(new d(jLongValue));
                showDialogFragment((DialogFragment) roomModelTipDialogB);
            }
        }
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void L7(long j, String str) {
        kotlin.jvm.internal.r.h(str, "avater");
        z6().B0(j, str);
        z6().N(this);
        z6().C0();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected TurntableFloatView M6() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        return fragmentAudioRoomDetailBinding.turntable;
    }

    @Override // n9.j0
    public void N1() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        fragmentAudioRoomDetailBinding.musicView.V();
    }

    @Override // com.kiyo.mobile.room.avroom.widget.micro.e1
    public void N4() {
        R7();
    }

    @Override // com.kiyo.mobile.room.avroom.widget.micro.e1
    public void O() {
        H7();
    }

    @Override // com.kiyo.mobile.room.avroom.widget.micro.e1
    public void O1() {
        T7();
    }

    @Override // com.kiyo.mobile.room.avroom.other.n
    public void P() {
        showDialogFragment((DialogFragment) RoomModelMusicModeDialog.p.a());
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void Q() {
        t6().setApplyUpMicBtnStatus(false);
        b9();
    }

    @Override // h9.a
    public void S() {
        AudioPkPickFailDialog audioPkPickFailDialogA = AudioPkPickFailDialog.d.a();
        audioPkPickFailDialogA.R5(this);
        showDialogFragment((DialogFragment) audioPkPickFailDialogA);
    }

    @Override // com.kiyo.mobile.room.avroom.other.n
    public void T(int i) {
        h5(i);
    }

    @Override // com.kiyo.mobile.room.avroom.other.n
    public void T0(int i) {
        getMvpPresenter().G0(i, false);
    }

    @Override // com.kiyo.mobile.room.avroom.widget.micro.e1
    public void U0() {
        int i;
        final RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null) {
            return;
        }
        if (AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
            i = 2;
        } else {
            i = getMvpPresenter().isOuterTube() ? 6 : 3;
        }
        ArrayList arrayList = new ArrayList(i);
        if (AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
            arrayList.add(new uf.a(getString(R.string.exit_the_room), new uf.a.a() { // from class: d8.m
                public final void onClick() {
                    AudioRoomDetailFragment.O8(this.a);
                }
            }));
            arrayList.add(new uf.a(getString(R.string.minimize_text), new uf.a.a() { // from class: d8.n
                public final void onClick() {
                    AudioRoomDetailFragment.P8(this.a);
                }
            }));
        } else {
            if (getMvpPresenter().isOuterTube()) {
                int color = androidx.core.content.a.getColor(requireContext(), R.color.color_D8281F);
                arrayList.add(new uf.a(color, getString(R.string.warn_anchor), new uf.a.a() { // from class: d8.o
                    public final void onClick() {
                        AudioRoomDetailFragment.Q8(this.a, roomInfoT);
                    }
                }));
                arrayList.add(new uf.a(color, getString(R.string.official_kick_out_anchor), new uf.a.a() { // from class: d8.p
                    public final void onClick() {
                        AudioRoomDetailFragment.R8(this.a, roomInfoT);
                    }
                }));
                uf.a aVarU = ButtonItemFactory.u(getContext(), color, getString(R.string.official_reset_room_name), getString(R.string.official_reset_room_name_tip), new uf.a.a() { // from class: d8.q
                    public final void onClick() {
                        AudioRoomDetailFragment.S8(this.a);
                    }
                });
                kotlin.jvm.internal.r.g(aVarU, "createResetItem(...)");
                arrayList.add(aVarU);
                uf.a aVarU2 = ButtonItemFactory.u(getContext(), color, getString(R.string.official_reset_room_avater), getString(R.string.official_reset_room_avater_tip), new uf.a.a() { // from class: d8.r
                    public final void onClick() {
                        AudioRoomDetailFragment.T8(this.a);
                    }
                });
                kotlin.jvm.internal.r.g(aVarU2, "createResetItem(...)");
                arrayList.add(aVarU2);
                arrayList.add(new uf.a(color, getString(R.string.ban_type_anchor), new uf.a.a() { // from class: d8.s
                    public final void onClick() {
                        AudioRoomDetailFragment.U8(this.a);
                    }
                }));
            }
            arrayList.add(new uf.a(getString(R.string.exit_the_room), new uf.a.a() { // from class: d8.t
                public final void onClick() {
                    AudioRoomDetailFragment.V8(this.a);
                }
            }));
            arrayList.add(new uf.a(getString(R.string.minimize_text), new uf.a.a() { // from class: d8.u
                public final void onClick() {
                    AudioRoomDetailFragment.W8(this.a);
                }
            }));
            arrayList.add(new uf.a(getString(R.string.dialog_user_info_report_text), new uf.a.a() { // from class: d8.v
                public final void onClick() {
                    AudioRoomDetailFragment.X8(this.a);
                }
            }));
        }
        getDialogManager().s(arrayList, getString(R.string.cancel), true);
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void U3(List list) {
        if (list == null || list.isEmpty()) {
            toast(R.string.room_anomaly_no_exception);
            return;
        }
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            showDialogFragment((DialogFragment) RoomExceptionUserDialog.e.a(currentRoomInfo.getRoomId(), arrayList));
        }
    }

    @Override // com.kiyo.mobile.room.avroom.widget.micro.e1
    public void W3() {
        W7();
    }

    @Override // com.kiyo.mobile.room.avroom.other.n
    public void X4(final int i) {
        final RoomQueueInfo roomQueueInfoW = getMvpPresenter().W(i);
        if ((roomQueueInfoW != null ? roomQueueInfoW.mRoomMicInfo : null) == null || getMvpPresenter() == null) {
            return;
        }
        if (!getMvpPresenter().x0() && !getMvpPresenter().v0()) {
            getMvpPresenter().J0(i, false);
            return;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new uf.a(getString(R.string.invite_text), new uf.a.a() { // from class: d8.a
            public final void onClick() {
                AudioRoomDetailFragment.q9(this.a, i);
            }
        }));
        uf.a aVarP = ButtonItemFactory.p(roomQueueInfoW.mRoomMicInfo.isMicMute(), new uf.a.a() { // from class: d8.l
            public final void onClick() {
                AudioRoomDetailFragment.r9(this.a, i, roomQueueInfoW);
            }
        });
        kotlin.jvm.internal.r.g(aVarP, "createForbidMicroOrNotItem(...)");
        arrayList.add(aVarP);
        uf.a aVarT = ButtonItemFactory.t(roomQueueInfoW.mRoomMicInfo.isMicLock(), new uf.a.a() { // from class: d8.w
            public final void onClick() {
                AudioRoomDetailFragment.s9(this.a, i, roomQueueInfoW);
            }
        });
        kotlin.jvm.internal.r.g(aVarT, "createMicroLockOrUnLockItem(...)");
        arrayList.add(aVarT);
        if (getMvpPresenter().x0() && AvRoomDataManager.get().isRoomOwnerFreeToMove()) {
            arrayList.add(new uf.a(getString(R.string.move_to_mic), new uf.a.a() { // from class: d8.z
                public final void onClick() {
                    AudioRoomDetailFragment.t9(this.a, i);
                }
            }));
        } else if (getMvpPresenter().v0()) {
            arrayList.add(new uf.a(getString(R.string.move_to_mic), new uf.a.a() { // from class: d8.a0
                public final void onClick() {
                    AudioRoomDetailFragment.u9(this.a, i);
                }
            }));
        }
        getDialogManager().r(arrayList, getString(R.string.cancel));
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void Y7() {
        RoomFunctionDialog roomFunctionDialog = new RoomFunctionDialog();
        if (AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
            roomFunctionDialog.e6(0);
        } else if (AvRoomDataManager.get().isRoomAdmin()) {
            roomFunctionDialog.e6(1);
        } else {
            roomFunctionDialog.e6(2);
        }
        roomFunctionDialog.Y5(this);
        showDialogFragment((DialogFragment) roomFunctionDialog);
    }

    public final void a9(RoomEvent roomEvent) {
        String invitedUserNick;
        kotlin.jvm.internal.r.h(roomEvent, "event");
        ChatRoomMessage chatRoomMessage = roomEvent.getChatRoomMessage();
        if (chatRoomMessage != null && roomEvent.getEvent() == 131) {
            RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
            long roomId = currentRoomInfo != null ? currentRoomInfo.getRoomId() : -1L;
            if (roomId < 0 || !TextUtils.equals(chatRoomMessage.getRoomId(), String.valueOf(roomId))) {
                return;
            }
            AudioPKPanelInfoAttachment audioPKPanelInfoAttachment = null;
            switch (chatRoomMessage.getAttachment().getSecond()) {
                case 1:
                    AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.SHOW_ACCEPT_INVITING);
                    D9();
                    break;
                case 2:
                    AudioPKPanelInfoAttachment attachment = chatRoomMessage.getAttachment();
                    G9(attachment instanceof AudioPKPanelInfoAttachment ? attachment : null);
                    break;
                case 3:
                    AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.INVITE_USER_REJECTED);
                    CoreManager.notifyClients(IAudioPkCoreClient.class, "onAudioPkInviteRejected", new Object[0]);
                    AudioPKPanelInfoAttachment attachment2 = chatRoomMessage.getAttachment();
                    AudioPKPanelInfoAttachment audioPKPanelInfoAttachment2 = attachment2 instanceof AudioPkRejectedAttachment ? (AudioPkRejectedAttachment) attachment2 : null;
                    if (audioPKPanelInfoAttachment2 != null) {
                        if (audioPKPanelInfoAttachment2.getInviteUid() == CoreManager.getCore(IAuthCore.class).getCurrentUid() && (invitedUserNick = audioPKPanelInfoAttachment2.getInvitedUserNick()) != null && invitedUserNick.length() != 0) {
                            audioPKPanelInfoAttachment = audioPKPanelInfoAttachment2;
                        }
                        if (audioPKPanelInfoAttachment != null) {
                            showDialogFragment((DialogFragment) PkInviteRejectDialog.e.a(audioPKPanelInfoAttachment.getInvitedUserNick()));
                        }
                    }
                    break;
                case 4:
                    AudioPKPanelInfoAttachment attachment3 = chatRoomMessage.getAttachment();
                    AudioPKPanelInfoAttachment audioPKPanelInfoAttachment3 = attachment3 instanceof AudioPKPanelInfoAttachment ? attachment3 : null;
                    if (audioPKPanelInfoAttachment3 != null) {
                        AudioPkHelper audioPkHelper = AudioPkHelper.INSTANCE;
                        AudioPkInfoDTO userInfo = audioPKPanelInfoAttachment3.getUserInfo();
                        audioPkHelper.setInitiatorUid(userInfo != null ? userInfo.getInitiatorUid() : 0L);
                        if (audioPkHelper.updateState(AudioPKStateEnum.STARTING)) {
                            FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
                            if (fragmentAudioRoomDetailBinding == null) {
                                kotlin.jvm.internal.r.z("mBinding");
                                fragmentAudioRoomDetailBinding = null;
                            }
                            fragmentAudioRoomDetailBinding.audioPkPanelView.I(audioPKPanelInfoAttachment3);
                            FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = this.n;
                            if (fragmentAudioRoomDetailBinding2 == null) {
                                kotlin.jvm.internal.r.z("mBinding");
                                fragmentAudioRoomDetailBinding2 = null;
                            }
                            fragmentAudioRoomDetailBinding2.audioPkFloatView.setupAudioPkFloatView(audioPKPanelInfoAttachment3);
                            FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding3 = this.n;
                            if (fragmentAudioRoomDetailBinding3 == null) {
                                kotlin.jvm.internal.r.z("mBinding");
                                fragmentAudioRoomDetailBinding3 = null;
                            }
                            AudioPkPanelView audioPkPanelView = fragmentAudioRoomDetailBinding3.audioPkPanelView;
                            kotlin.jvm.internal.r.g(audioPkPanelView, "audioPkPanelView");
                            if (audioPkPanelView.getVisibility() == 0) {
                                AudioPKPanelInfoAttachment audioPKPanelInfoAttachment4 = this.n;
                                if (audioPKPanelInfoAttachment4 == null) {
                                    kotlin.jvm.internal.r.z("mBinding");
                                } else {
                                    audioPKPanelInfoAttachment = audioPKPanelInfoAttachment4;
                                }
                                com.tongdaxing.erban.libcommon.ext.b.h(audioPKPanelInfoAttachment.audioPkFloatView);
                            }
                        }
                        CoreManager.notifyClients(IAudioPkCoreClient.class, "onAudioPkStatusUpdate", new Object[0]);
                    }
                    break;
                case 5:
                    AudioPkHelper audioPkHelper2 = AudioPkHelper.INSTANCE;
                    audioPkHelper2.updateState(AudioPKStateEnum.END);
                    CoreManager.notifyClients(IAudioPkCoreClient.class, "onAudioPkStatusUpdate", new Object[0]);
                    audioPkHelper2.setInitiatorUid(0L);
                    FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding4 = this.n;
                    if (fragmentAudioRoomDetailBinding4 == null) {
                        kotlin.jvm.internal.r.z("mBinding");
                        fragmentAudioRoomDetailBinding4 = null;
                    }
                    fragmentAudioRoomDetailBinding4.audioPkPanelView.release();
                    FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding5 = this.n;
                    if (fragmentAudioRoomDetailBinding5 == null) {
                        kotlin.jvm.internal.r.z("mBinding");
                        fragmentAudioRoomDetailBinding5 = null;
                    }
                    fragmentAudioRoomDetailBinding5.audioPkFloatView.release();
                    AudioPKPanelInfoAttachment attachment4 = chatRoomMessage.getAttachment();
                    C9(attachment4 instanceof AudioPKPanelInfoAttachment ? attachment4 : null);
                    break;
                case 6:
                    AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.MATCHING);
                    CoreManager.notifyClients(IAudioPkCoreClient.class, "onAudioPkUpdateAutoMatch", new Object[0]);
                    break;
                case 7:
                    AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.CANCEL_MATCH);
                    CoreManager.notifyClients(IAudioPkCoreClient.class, "onAudioPkUpdateAutoMatch", new Object[0]);
                    break;
                case 8:
                    String audioPkRoomId = DemoCache.getAudioPkRoomId();
                    if (audioPkRoomId != null && audioPkRoomId.length() > 0) {
                        ToastUtils.u(R.string.audio_room_pk_auto_match_fail);
                    }
                    AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.CANCEL_MATCH);
                    CoreManager.notifyClients(IAudioPkCoreClient.class, "onAudioPkUpdateAutoMatch", new Object[0]);
                    break;
            }
        }
    }

    @Override // com.kiyo.mobile.room.avroom.dialog.apply.a.InterfaceC٠٠٠٩a
    public void b2() {
        FirebaseStatisticManager.onFirebaseEvent("audio_room_apply_mic");
        BlockInfo blockUpMicInfo = AvRoomDataManager.get().getBlockUpMicInfo();
        if (blockUpMicInfo != null) {
            Z4(true, blockUpMicInfo, null);
        } else {
            getDialogManager().D();
            getMvpPresenter().z0(false);
        }
    }

    @Override // com.kiyo.mobile.room.avroom.dialog.game.l
    public void c3() {
        FirebaseStatisticManager.onFirebaseEvent("click_PK_entry");
        B9(this, false, 1, null);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public DrawableTextView L6() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        DrawableTextView drawableTextView = fragmentAudioRoomDetailBinding.tvTopTime;
        kotlin.jvm.internal.r.g(drawableTextView, "tvTopTime");
        return drawableTextView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        kotlin.jvm.internal.r.h(layoutInflater, "inflater");
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBindingInflate = FragmentAudioRoomDetailBinding.inflate(layoutInflater, viewGroup, false);
        this.n = fragmentAudioRoomDetailBindingInflate;
        if (fragmentAudioRoomDetailBindingInflate == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBindingInflate = null;
        }
        RoomConstraintLayout roomConstraintLayout = fragmentAudioRoomDetailBindingInflate.getRoot();
        kotlin.jvm.internal.r.g(roomConstraintLayout, "getRoot(...)");
        return roomConstraintLayout;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment, com.kiyo.mobile.room.avroom.other.s
    public void f2(int i) {
        super.f2(i);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = null;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        ConstraintLayout.b layoutParams = fragmentAudioRoomDetailBinding.spMsgTop.getLayoutParams();
        kotlin.jvm.internal.r.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = layoutParams;
        ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = 0;
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding3 = this.n;
        if (fragmentAudioRoomDetailBinding3 == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding3 = null;
        }
        fragmentAudioRoomDetailBinding3.spMsgTop.setLayoutParams(bVar);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding4 = this.n;
        if (fragmentAudioRoomDetailBinding4 == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding4 = null;
        }
        ConstraintLayout.b layoutParams2 = fragmentAudioRoomDetailBinding4.spMsgBottom.getLayoutParams();
        kotlin.jvm.internal.r.f(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar2 = layoutParams2;
        ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin = 0;
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding5 = this.n;
        if (fragmentAudioRoomDetailBinding5 == null) {
            kotlin.jvm.internal.r.z("mBinding");
        } else {
            fragmentAudioRoomDetailBinding2 = fragmentAudioRoomDetailBinding5;
        }
        fragmentAudioRoomDetailBinding2.spMsgBottom.setLayoutParams(bVar2);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment, z8.p0
    public void g(int i) {
        AudioPkHelper audioPkHelper = AudioPkHelper.INSTANCE;
        if (audioPkHelper.isStarting()) {
            ToastUtils.r(R.string.audio_room_pk_starting);
            return;
        }
        if (audioPkHelper.isMatching() || audioPkHelper.getState() == AudioPKStateEnum.WAIT_USER_ACCEPT_INVITING) {
            ToastUtils.r(R.string.audio_pk_pick_wait);
            return;
        }
        AudioPkMatchWaitingDialog audioPkMatchWaitingDialogA = AudioPkMatchWaitingDialog.l.a(i);
        audioPkMatchWaitingDialogA.U5(this);
        showDialogFragment((DialogFragment) audioPkMatchWaitingDialogA);
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void g2() {
        RoomModelBirthdayProgressInfo birthdayProgressInfo = AvRoomDataManager.get().getBirthdayProgressInfo();
        if (birthdayProgressInfo != null) {
            if (birthdayProgressInfo.isReceive() || !AvRoomDataManager.get().isOwnerOnBirthdayMic()) {
                birthdayProgressInfo = null;
            }
            if (birthdayProgressInfo != null) {
                RoomModeBirthdayProgressDialog roomModeBirthdayProgressDialogA = RoomModeBirthdayProgressDialog.e.a();
                roomModeBirthdayProgressDialogA.R5(this);
                showDialogFragment((DialogFragment) roomModeBirthdayProgressDialogA);
            }
        }
    }

    @Override // com.kiyo.mobile.room.avroom.other.n
    public void g3(final int i, IMChatRoomMember iMChatRoomMember) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = iMChatRoomMember;
        RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null || getMvpPresenter() == null) {
            return;
        }
        RoomQueueInfo roomQueueInfoW = getMvpPresenter().W(i);
        final RoomMicInfo roomMicInfo = roomQueueInfoW != null ? roomQueueInfoW.mRoomMicInfo : null;
        if (objectRef.element == null && i == -1) {
            objectRef.element = getMvpPresenter().h0();
        }
        Object obj = objectRef.element;
        if (obj == null || roomMicInfo == null) {
            return;
        }
        ((IMChatRoomMember) obj).setDefaultInfo(true);
        boolean zC = kotlin.jvm.internal.r.c(String.valueOf(CoreManager.getCore(IAuthCore.class).getCurrentUid()), ((IMChatRoomMember) objectRef.element).getAccount());
        boolean zIsManager = ((IMChatRoomMember) objectRef.element).isManager();
        boolean zW0 = getMvpPresenter().w0(((IMChatRoomMember) objectRef.element).getLongAccount());
        final IMChatRoomMember iMChatRoomMember2 = (IMChatRoomMember) objectRef.element;
        if (getMvpPresenter().x0()) {
            if (zC) {
                if (AvRoomDataManager.get().getRoomOwnerMicPosition() == -1) {
                    b8(((IMChatRoomMember) objectRef.element).getLongAccount());
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(new uf.a(getString(R.string.see_data), new uf.a.a() { // from class: d8.f0
                    public final void onClick() {
                        AudioRoomDetailFragment.f9(this.a, iMChatRoomMember2);
                    }
                }));
                arrayList.add(new uf.a(getString(R.string.audio_room_owner_back_mic), new uf.a.a() { // from class: d8.c
                    public final void onClick() {
                        AudioRoomDetailFragment.g9(this.a);
                    }
                }));
                getDialogManager().r(arrayList, getString(R.string.cancel));
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new uf.a(getString(R.string.gift_action), new uf.a.a() { // from class: d8.d
                public final void onClick() {
                    AudioRoomDetailFragment.h9(this.a, iMChatRoomMember2, objectRef);
                }
            }));
            arrayList2.add(new uf.a(getString(R.string.see_data), new uf.a.a() { // from class: d8.e
                public final void onClick() {
                    AudioRoomDetailFragment.i9(this.a, iMChatRoomMember2);
                }
            }));
            uf.a aVarQ = ButtonItemFactory.q(((IMChatRoomMember) objectRef.element).getLongAccount());
            kotlin.jvm.internal.r.g(aVarQ, "createKickDownMicItem(...)");
            arrayList2.add(aVarQ);
            uf.a aVarP = ButtonItemFactory.p(roomMicInfo.isMicMute(), new uf.a.a() { // from class: d8.f
                public final void onClick() {
                    AudioRoomDetailFragment.j9(this.a, i, roomMicInfo);
                }
            });
            kotlin.jvm.internal.r.g(aVarP, "createForbidMicroOrNotItem(...)");
            arrayList2.add(aVarP);
            uf.a aVarR = ButtonItemFactory.r(requireContext(), ((IMChatRoomMember) objectRef.element).getAccount(), ((IMChatRoomMember) objectRef.element).getNick());
            kotlin.jvm.internal.r.g(aVarR, "createKickOutRoomItem(...)");
            arrayList2.add(aVarR);
            uf.a aVarS = ButtonItemFactory.s(String.valueOf(roomInfoT.getRoomId()), ((IMChatRoomMember) objectRef.element).getAccount(), !zIsManager);
            kotlin.jvm.internal.r.g(aVarS, "createMarkManagerListItem(...)");
            arrayList2.add(aVarS);
            uf.a aVarM = ButtonItemFactory.m(requireContext(), (IMChatRoomMember) objectRef.element, true);
            kotlin.jvm.internal.r.g(aVarM, "createAddRoomBlackListItem(...)");
            arrayList2.add(aVarM);
            uf.a aVarN = ButtonItemFactory.n(requireContext(), (IMChatRoomMember) objectRef.element, String.valueOf(roomInfoT.getRoomId()));
            kotlin.jvm.internal.r.g(aVarN, "createAddUserBlackListItem(...)");
            arrayList2.add(aVarN);
            getDialogManager().r(arrayList2, getString(R.string.cancel));
            return;
        }
        if (!getMvpPresenter().v0()) {
            if (!zC) {
                b8(((IMChatRoomMember) objectRef.element).getLongAccount());
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(new uf.a(getString(R.string.see_data), new uf.a.a() { // from class: d8.b
                public final void onClick() {
                    AudioRoomDetailFragment.p9(this.a, iMChatRoomMember2);
                }
            }));
            uf.a aVarO = ButtonItemFactory.o();
            kotlin.jvm.internal.r.g(aVarO, "createDownMicItem(...)");
            arrayList3.add(aVarO);
            getDialogManager().r(arrayList3, getString(R.string.cancel));
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        if (zC) {
            uf.a aVarO2 = ButtonItemFactory.o();
            kotlin.jvm.internal.r.g(aVarO2, "createDownMicItem(...)");
            arrayList4.add(aVarO2);
            uf.a aVarP2 = ButtonItemFactory.p(roomMicInfo.isMicMute(), new uf.a.a() { // from class: d8.g
                public final void onClick() {
                    AudioRoomDetailFragment.k9(this.a, i, roomMicInfo);
                }
            });
            kotlin.jvm.internal.r.g(aVarP2, "createForbidMicroOrNotItem(...)");
            arrayList4.add(aVarP2);
        } else {
            arrayList4.add(new uf.a(getString(R.string.gift_action), new uf.a.a() { // from class: d8.h
                public final void onClick() {
                    AudioRoomDetailFragment.l9(this.a, iMChatRoomMember2, objectRef);
                }
            }));
            arrayList4.add(new uf.a(getString(R.string.see_data), new uf.a.a() { // from class: d8.i
                public final void onClick() {
                    AudioRoomDetailFragment.m9(this.a, iMChatRoomMember2);
                }
            }));
            if (!zIsManager && !zW0) {
                uf.a aVarQ2 = ButtonItemFactory.q(((IMChatRoomMember) objectRef.element).getLongAccount());
                kotlin.jvm.internal.r.g(aVarQ2, "createKickDownMicItem(...)");
                arrayList4.add(aVarQ2);
                uf.a aVarP3 = ButtonItemFactory.p(roomMicInfo.isMicMute(), new uf.a.a() { // from class: d8.j
                    public final void onClick() {
                        AudioRoomDetailFragment.n9(this.a, i, roomMicInfo);
                    }
                });
                kotlin.jvm.internal.r.g(aVarP3, "createForbidMicroOrNotItem(...)");
                arrayList4.add(aVarP3);
                uf.a aVarR2 = ButtonItemFactory.r(requireContext(), ((IMChatRoomMember) objectRef.element).getAccount(), ((IMChatRoomMember) objectRef.element).getNick());
                kotlin.jvm.internal.r.g(aVarR2, "createKickOutRoomItem(...)");
                arrayList4.add(aVarR2);
                uf.a aVarM2 = ButtonItemFactory.m(requireContext(), (IMChatRoomMember) objectRef.element, false);
                kotlin.jvm.internal.r.g(aVarM2, "createAddRoomBlackListItem(...)");
                arrayList4.add(aVarM2);
                uf.a aVarN2 = ButtonItemFactory.n(requireContext(), (IMChatRoomMember) objectRef.element, String.valueOf(roomInfoT.getRoomId()));
                kotlin.jvm.internal.r.g(aVarN2, "createAddUserBlackListItem(...)");
                arrayList4.add(aVarN2);
            } else if (!zW0) {
                uf.a aVarQ3 = ButtonItemFactory.q(((IMChatRoomMember) objectRef.element).getLongAccount());
                kotlin.jvm.internal.r.g(aVarQ3, "createKickDownMicItem(...)");
                arrayList4.add(aVarQ3);
                uf.a aVarP4 = ButtonItemFactory.p(roomMicInfo.isMicMute(), new uf.a.a() { // from class: d8.k
                    public final void onClick() {
                        AudioRoomDetailFragment.o9(this.a, i, roomMicInfo);
                    }
                });
                kotlin.jvm.internal.r.g(aVarP4, "createForbidMicroOrNotItem(...)");
                arrayList4.add(aVarP4);
            }
        }
        getDialogManager().r(arrayList4, getString(R.string.cancel));
    }

    @Override // h9.r
    public void g4(AudioPkInviteFriendEntity audioPkInviteFriendEntity) {
        kotlin.jvm.internal.r.h(audioPkInviteFriendEntity, "entity");
        AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.WAIT_USER_ACCEPT_INVITING);
        showDialogFragment((DialogFragment) AudioPkWaitUserAcceptDialog.e.a(audioPkInviteFriendEntity));
    }

    @Override // com.kiyo.mobile.room.avroom.other.n
    public void g5() {
        RoomModeMusicListDialog roomModeMusicListDialogA = RoomModeMusicListDialog.s.a();
        roomModeMusicListDialogA.a6(this);
        showDialogFragment((DialogFragment) roomModeMusicListDialogA);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return -1;
    }

    @Override // com.kiyo.mobile.room.avroom.other.n
    public void h0(int i) {
        RoomQueueInfo roomQueueInfoW;
        IMChatRoomMember iMChatRoomMember;
        if (ChatUtil.checkBanned() || getMvpPresenter() == null || (roomQueueInfoW = getMvpPresenter().W(i)) == null || (iMChatRoomMember = roomQueueInfoW.mChatRoomMember) == null) {
            return;
        }
        B6().K(iMChatRoomMember.getAccount(), iMChatRoomMember.getNick());
        B6().setVisibility(0);
        B6().R();
        B6().T();
    }

    @Override // h9.a
    public void h2() {
        AudioPkInviteFriendsListDialog audioPkInviteFriendsListDialogA = AudioPkInviteFriendsListDialog.q.a();
        audioPkInviteFriendsListDialogA.l6(this);
        showDialogFragment((DialogFragment) audioPkInviteFriendsListDialogA);
    }

    @Override // n9.j0
    public void h5(int i) {
        if (i != BaseUrl.ROOM_MODEL_RULE_TYPE_NORMAL) {
            showDialogFragment(RoomModelRuleDialog.a6(i));
            return;
        }
        RoomModelRuleDialog roomModelRuleDialogA6 = RoomModelRuleDialog.a6(i);
        roomModelRuleDialogA6.W5(new e());
        showDialogFragment(roomModelRuleDialogA6);
    }

    @Override // com.kiyo.mobile.room.avroom.other.n
    public void i1() {
        FirebaseStatisticManager.onFirebaseEvent("click_birthday_mode_giftbox_count");
        getMvpPresenter().e1(true);
    }

    @Override // com.kiyo.mobile.room.avroom.widget.micro.e1
    public void l3() {
        showDialogFragment((DialogFragment) MicroAudioApplyListDialog.t.a());
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void n(RoomMicroApplyInfo roomMicroApplyInfo) {
        final boolean z = (roomMicroApplyInfo != null ? roomMicroApplyInfo.getTotal() : 0) > 0;
        ThreadUtils.f(new Runnable() { // from class: d8.b0
            public final void run() {
                AudioRoomDetailFragment.y9(this.a, z);
            }
        });
    }

    @Override // l8.g
    public void n2() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = null;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        com.tongdaxing.erban.libcommon.ext.b.h(fragmentAudioRoomDetailBinding.audioPkPanelView);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding3 = this.n;
        if (fragmentAudioRoomDetailBinding3 == null) {
            kotlin.jvm.internal.r.z("mBinding");
        } else {
            fragmentAudioRoomDetailBinding2 = fragmentAudioRoomDetailBinding3;
        }
        com.tongdaxing.erban.libcommon.ext.b.l(fragmentAudioRoomDetailBinding2.audioPkFloatView);
    }

    @Override // com.kiyo.mobile.room.avroom.other.n
    public void o0() {
        RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT != null) {
            Number numberValueOf = Long.valueOf(roomInfoT.getRoomId());
            if (numberValueOf.longValue() <= 0) {
                numberValueOf = null;
            }
            if (numberValueOf != null) {
                long jLongValue = numberValueOf.longValue();
                FirebaseStatisticManager.onFirebaseEvent("click_match_mode_start_match_confirm");
                getMvpPresenter().j1(String.valueOf(jLongValue));
            }
        }
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void o4(LianMicroStatusInfo lianMicroStatusInfo) {
        E9(lianMicroStatusInfo);
    }

    @CoreEvent(coreClientClass = IAudioRoomModeCoreClient.class)
    public final void onAudioBirthdayShowGiftHint(Integer num) {
        x xVar = x.a;
        Locale locale = Locale.US;
        String string = this.mContext.getString(R.string.room_model_birthday_gift_lock);
        kotlin.jvm.internal.r.g(string, "getString(...)");
        String str = String.format(locale, string, Arrays.copyOf(new Object[]{Integer.valueOf(num != null ? num.intValue() : 0)}, 1));
        kotlin.jvm.internal.r.g(str, "format(...)");
        RoomModelTipDialog roomModelTipDialogB = RoomModelTipDialog.a.b(RoomModelTipDialog.h, null, str, getString(R.string.view_more), 1, null);
        roomModelTipDialogB.R5(new c());
        showDialogFragment((DialogFragment) roomModelTipDialogB);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void onDestroy() {
        super.onDestroy();
        b9();
    }

    @CoreEvent(coreClientClass = IRoomCoreClient.class)
    public final void onInviteUserUpMic(boolean z, int i, String str) {
        kotlin.jvm.internal.r.h(str, "micUid");
        if (!z) {
            long jStr2long = JavaUtil.str2long(str);
            if (jStr2long > 0) {
                IMNetEaseManager.get().inviteMicroPhoneBySdk(jStr2long, i);
                return;
            }
            return;
        }
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        LogUtil.i("room_log ---> IM", "RoomInviteActivity do operateUpMicro -- micPosition : " + i + " ; roomType : " + (currentRoomInfo != null ? currentRoomInfo.getRoomType() : 0) + " ; roomId : " + (currentRoomInfo != null ? currentRoomInfo.getRoomId() : 0L));
        getMvpPresenter().J0(i, false);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void onResume() {
        super.onResume();
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        fragmentAudioRoomDetailBinding.musicView.X();
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        if (roomInfo == null || roomInfo.getRoomMode() != 6 || this.j) {
            return;
        }
        getMvpPresenter().g0();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void onSetListener() {
        super.onSetListener();
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = null;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        fragmentAudioRoomDetailBinding.microContainer.W(this);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding3 = this.n;
        if (fragmentAudioRoomDetailBinding3 == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding3 = null;
        }
        fragmentAudioRoomDetailBinding3.audioPkPanelView.u(this);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding4 = this.n;
        if (fragmentAudioRoomDetailBinding4 == null) {
            kotlin.jvm.internal.r.z("mBinding");
        } else {
            fragmentAudioRoomDetailBinding2 = fragmentAudioRoomDetailBinding4;
        }
        fragmentAudioRoomDetailBinding2.audioPkFloatView.u(this);
    }

    @CoreEvent(coreClientClass = IRoomCoreClient.class)
    public final void onShowGiftSelector() {
        M7();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onViewCreated(View view, Bundle bundle) {
        RoomPreviewInfo preViewRoomInfo;
        kotlin.jvm.internal.r.h(view, "view");
        super.onViewCreated(view, bundle);
        if (this.i) {
            RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
            if (currentRoomInfo != null) {
                if (M6() != null && getMvpPresenter().T() != null && AvRoomDataManager.get().hasTurnTableGame()) {
                    getMvpPresenter().l0(currentRoomInfo.getRoomId());
                }
                u7(currentRoomInfo);
                getMvpPresenter().j0(currentRoomInfo.getUid(), currentRoomInfo.getRoomType());
                D9();
            }
            this.i = false;
        }
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        RoomConstraintLayout roomConstraintLayout = fragmentAudioRoomDetailBinding.clMasterRoot;
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = this.n;
        if (fragmentAudioRoomDetailBinding2 == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding2 = null;
        }
        AudioRoomSlideLayout audioRoomSlideLayout = fragmentAudioRoomDetailBinding2.slideLayout;
        kotlin.jvm.internal.r.g(audioRoomSlideLayout, "slideLayout");
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding3 = this.n;
        if (fragmentAudioRoomDetailBinding3 == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding3 = null;
        }
        MessageView messageView = fragmentAudioRoomDetailBinding3.messageView;
        kotlin.jvm.internal.r.g(messageView, "messageView");
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding4 = this.n;
        if (fragmentAudioRoomDetailBinding4 == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding4 = null;
        }
        AudioMicroView audioMicroView = fragmentAudioRoomDetailBinding4.microContainer;
        kotlin.jvm.internal.r.g(audioMicroView, "microContainer");
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding5 = this.n;
        if (fragmentAudioRoomDetailBinding5 == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding5 = null;
        }
        ConstraintLayout constraintLayout = fragmentAudioRoomDetailBinding5.clRightView;
        kotlin.jvm.internal.r.g(constraintLayout, "clRightView");
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding6 = this.n;
        if (fragmentAudioRoomDetailBinding6 == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding6 = null;
        }
        YoutubeView youtubeView = fragmentAudioRoomDetailBinding6.youtube;
        kotlin.jvm.internal.r.g(youtubeView, "youtube");
        roomConstraintLayout.m(audioRoomSlideLayout, messageView, audioMicroView, constraintLayout, youtubeView);
        if (AvRoomDataManager.get().getRoomInfo() != null) {
            RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
            if (roomInfo != null) {
                String roomModeVggUrl = roomInfo.getRoomModeVggUrl();
                String roomModeVapUrl = roomInfo.getRoomModeVapUrl();
                String roomModePicUrl = roomInfo.getRoomModePicUrl();
                String backPicUrl = roomInfo.getBackPicUrl();
                FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding7 = this.n;
                if (fragmentAudioRoomDetailBinding7 == null) {
                    kotlin.jvm.internal.r.z("mBinding");
                    fragmentAudioRoomDetailBinding7 = null;
                }
                RecycledImageView recycledImageView = fragmentAudioRoomDetailBinding7.ivRoomBg;
                kotlin.jvm.internal.r.g(recycledImageView, "ivRoomBg");
                FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding8 = this.n;
                if (fragmentAudioRoomDetailBinding8 == null) {
                    kotlin.jvm.internal.r.z("mBinding");
                    fragmentAudioRoomDetailBinding8 = null;
                }
                AnimationPlayerView animationPlayerView = fragmentAudioRoomDetailBinding8.animateRoomBg;
                kotlin.jvm.internal.r.g(animationPlayerView, "animateRoomBg");
                z9(roomModeVggUrl, roomModeVapUrl, roomModePicUrl, backPicUrl, recycledImageView, animationPlayerView);
                return;
            }
            return;
        }
        if (AvRoomDataManager.get().getPreViewRoomInfo() == null || (preViewRoomInfo = AvRoomDataManager.get().getPreViewRoomInfo()) == null) {
            return;
        }
        String roomModeVggUrl2 = preViewRoomInfo.getRoomModeVggUrl();
        String roomModeVapUrl2 = preViewRoomInfo.getRoomModeVapUrl();
        String roomModePicUrl2 = preViewRoomInfo.getRoomModePicUrl();
        String backPicUrl2 = preViewRoomInfo.getBackPicUrl();
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding9 = this.n;
        if (fragmentAudioRoomDetailBinding9 == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding9 = null;
        }
        RecycledImageView recycledImageView2 = fragmentAudioRoomDetailBinding9.ivRoomBg;
        kotlin.jvm.internal.r.g(recycledImageView2, "ivRoomBg");
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding10 = this.n;
        if (fragmentAudioRoomDetailBinding10 == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding10 = null;
        }
        AnimationPlayerView animationPlayerView2 = fragmentAudioRoomDetailBinding10.animateRoomBg;
        kotlin.jvm.internal.r.g(animationPlayerView2, "animateRoomBg");
        z9(roomModeVggUrl2, roomModeVapUrl2, roomModePicUrl2, backPicUrl2, recycledImageView2, animationPlayerView2);
    }

    @Override // n9.j0
    public void p(int i, int i2) {
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void r6() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = null;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        cVar.p(fragmentAudioRoomDetailBinding.clMasterRoot);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding3 = this.n;
        if (fragmentAudioRoomDetailBinding3 == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding3 = null;
        }
        cVar.r(R.id.space_top, 3, fragmentAudioRoomDetailBinding3.clMasterRoot.getId(), 3, com.juxiao.androidx.widget.f.f(requireContext()));
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding4 = this.n;
        if (fragmentAudioRoomDetailBinding4 == null) {
            kotlin.jvm.internal.r.z("mBinding");
        } else {
            fragmentAudioRoomDetailBinding2 = fragmentAudioRoomDetailBinding4;
        }
        cVar.i(fragmentAudioRoomDetailBinding2.clMasterRoot);
    }

    @Override // com.kiyo.mobile.room.avroom.widget.micro.e1
    public void s1(IMChatRoomMember iMChatRoomMember) {
        P7(iMChatRoomMember);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected RoomBannerViewPager s6() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        RoomBannerViewPager roomBannerViewPager = fragmentAudioRoomDetailBinding.icRoomBanner;
        kotlin.jvm.internal.r.g(roomBannerViewPager, "icRoomBanner");
        return roomBannerViewPager;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public boolean s7() {
        if (isResumed() && z6().d0()) {
            z6().W();
            return true;
        }
        if (AvRoomDataManager.get().hasJoinAgoraChannelSuccess) {
            AvRoomDataManager.get().setMinimize(true);
        } else {
            getMvpPresenter().Q(null);
        }
        finish();
        return true;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected q t6() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        AudioBottomView audioBottomView = fragmentAudioRoomDetailBinding.bottomView;
        kotlin.jvm.internal.r.g(audioBottomView, "bottomView");
        return audioBottomView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void t7(RoomInfo roomInfo) {
        kotlin.jvm.internal.r.h(roomInfo, "roomInfo");
        super.t7(roomInfo);
    }

    @Override // l8.g
    public void u0() {
        B9(this, false, 1, null);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected CoinRainBannerView u6() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        CoinRainBannerView coinRainBannerView = fragmentAudioRoomDetailBinding.coinRainBanner;
        kotlin.jvm.internal.r.g(coinRainBannerView, "coinRainBanner");
        return coinRainBannerView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void u7(RoomInfo roomInfo) {
        kotlin.jvm.internal.r.h(roomInfo, "roomInfo");
        super.u7(roomInfo);
        getMvpPresenter().h1(String.valueOf(roomInfo.getRoomId()));
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        fragmentAudioRoomDetailBinding.microContainer.i0(roomInfo);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = this.n;
        if (fragmentAudioRoomDetailBinding2 == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding2 = null;
        }
        boolean z = false;
        fragmentAudioRoomDetailBinding2.youtube.e0(roomInfo.getRoomMode() == 6);
        H6().q(roomInfo);
        I6().a(this);
        getMvpPresenter().d1(String.valueOf(roomInfo.getRoomId()));
        if (roomInfo.getRoomMode() == 3) {
            getMvpPresenter().g1(String.valueOf(roomInfo.getRoomId()));
        }
        if (roomInfo.getRoomMode() == 6) {
            getMvpPresenter().g0();
        }
        AudioRoomDetailPresenter.f1(getMvpPresenter(), false, 1, null);
        if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) { // [ROLE: Host / Master / Slave]
            getMvpPresenter().Y();
            return;
        }
        AudioRoomDetailPresenter mvpPresenter = getMvpPresenter();
        BaseCustomDialogFragment baseCustomDialogFragment = this.o;
        if (baseCustomDialogFragment != null) {
            kotlin.jvm.internal.r.e(baseCustomDialogFragment);
            if (baseCustomDialogFragment.H5()) {
                z = true;
            }
        }
        mvpPresenter.B0(z);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected CoinRainSuccessView v6() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        CoinRainSuccessView coinRainSuccessView = fragmentAudioRoomDetailBinding.coinRainSuccessView;
        kotlin.jvm.internal.r.g(coinRainSuccessView, "coinRainSuccessView");
        return coinRainSuccessView;
    }

    /* JADX WARN: Code duplicated, block: B:135:0x0241  */
    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void v7(RoomEvent roomEvent) {
        RoomInfo roomInfo;
        boolean z;
        long duration;
        kotlin.jvm.internal.r.h(roomEvent, "roomEvent");
        super.v7(roomEvent);
        if (getMvpPresenter() != null) {
            int event = roomEvent.getEvent();
            FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = null;
            if (event == 2) {
                if (AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
                    FragmentAudioRoomDetailBinding blockInfo = roomEvent.getBlockInfo();
                    if (blockInfo != null) {
                        fragmentAudioRoomDetailBinding = blockInfo.getBlockEndTimeStamp() > System.currentTimeMillis() ? blockInfo : null;
                        if (fragmentAudioRoomDetailBinding != null) {
                            Z4(true, fragmentAudioRoomDetailBinding, new f());
                            return;
                        }
                    }
                    getDialogManager().A(roomEvent.getReason_msg(), new vf.g.d() { // from class: d8.c0
                        public final void a() {
                            AudioRoomDetailFragment.v9(this.a);
                        }
                    });
                    return;
                }
                if (roomEvent.getReason_no() == 5) {
                    RoomFinishedActivity.a aVar = RoomFinishedActivity.f;
                    Context contextRequireContext = requireContext();
                    kotlin.jvm.internal.r.g(contextRequireContext, "requireContext(...)");
                    aVar.a(contextRequireContext, this.b, this.c);
                }
                toast(roomEvent.getReason_no() + ":" + roomEvent.getReason_msg());
                finish();
                return;
            }
            if (event == 6) {
                if (roomEvent.getMicPosition() == 0 && (roomInfo = AvRoomDataManager.get().getRoomInfo()) != null && roomInfo.getRoomMode() == 5 && kotlin.jvm.internal.r.c(String.valueOf(CoreManager.getCore(IAuthCore.class).getCurrentUid()), roomEvent.getAccount())) {
                    AvRoomDataManager.get().setBirthdayProgressInfo((RoomModelBirthdayProgressInfo) null);
                    CoreManager.notifyClients(IAudioRoomModeCoreClient.class, "onAudioBirthdayProgressUpdate", new Object[0]);
                    return;
                }
                return;
            }
            if (event == 41) {
                AudioRoomDetailPresenter mvpPresenter = getMvpPresenter();
                BaseCustomDialogFragment baseCustomDialogFragment = this.o;
                if (baseCustomDialogFragment != null) {
                    kotlin.jvm.internal.r.e(baseCustomDialogFragment);
                    z = baseCustomDialogFragment.H5();
                }
                mvpPresenter.B0(z);
                Y8();
                return;
            }
            if (event == 54) {
                boolean zIsLianMicroAgree = roomEvent.isLianMicroAgree();
                String reason_msg = roomEvent.getReason_msg();
                t6().setApplyUpMicBtnStatus(zIsLianMicroAgree);
                getMvpPresenter().V0(false);
                getMvpPresenter().W0(zIsLianMicroAgree);
                b9();
                D1();
                toast(reason_msg);
                return;
            }
            if (event == 64) {
                getDialogManager().A(roomEvent.getReason_msg(), new vf.g.d() { // from class: d8.d0
                    public final void a() {
                        AudioRoomDetailFragment.w9(this.a);
                    }
                });
                return;
            }
            if (event == 123) {
                FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = this.n;
                if (fragmentAudioRoomDetailBinding2 == null) {
                    kotlin.jvm.internal.r.z("mBinding");
                } else {
                    fragmentAudioRoomDetailBinding = fragmentAudioRoomDetailBinding2;
                }
                fragmentAudioRoomDetailBinding.youtube.e0(roomEvent.getRoomInfo().getRoomMode() == 6);
                if (roomEvent.getRoomInfo().getRoomMode() == 6) {
                    getMvpPresenter().g0();
                    return;
                }
                return;
            }
            if (event == 131) {
                a9(roomEvent);
                return;
            }
            if (event == 136) {
                Z8(roomEvent.getRoomPairResultInfo());
                return;
            }
            if (event == 149) {
                duration = a0.c() ? 1000L : 0L;
                View view = getView();
                if (view != null) {
                    view.postDelayed(new Runnable() { // from class: d8.e0
                        public final void run() {
                            AudioRoomDetailFragment.x9(this.a);
                        }
                    }, duration);
                    return;
                }
                return;
            }
            if (event == 156) {
                AudioRoomDetailPresenter mvpPresenter2 = getMvpPresenter();
                if (mvpPresenter2 != null) {
                    mvpPresenter2.g0();
                    return;
                }
                return;
            }
            switch (event) {
                case 9:
                    AudioRoomDetailPresenter mvpPresenter3 = getMvpPresenter();
                    String account = roomEvent.getAccount();
                    kotlin.jvm.internal.r.g(account, "getAccount(...)");
                    mvpPresenter3.c1(account, roomEvent.getSwitchMicroPosState());
                    if (roomEvent.getMicPosition() == 0) {
                        AudioRoomDetailPresenter.f1(getMvpPresenter(), false, 1, null);
                    }
                    if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) { // [ROLE: Self vs Other]
                        b9();
                    }
                    break;
                case 10:
                    if (!roomEvent.getRoomInfo().isCanApllyAudioMic()) {
                        b9();
                    }
                    break;
                case 11:
                    if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) { // [ROLE: Self vs Other]
                        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding3 = this.n;
                        if (fragmentAudioRoomDetailBinding3 == null) {
                            kotlin.jvm.internal.r.z("mBinding");
                        } else {
                            fragmentAudioRoomDetailBinding = fragmentAudioRoomDetailBinding3;
                        }
                        fragmentAudioRoomDetailBinding.bottomView.S();
                        b9();
                    }
                    break;
                case 12:
                    if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) { // [ROLE: Self vs Other]
                        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding4 = this.n;
                        if (fragmentAudioRoomDetailBinding4 == null) {
                            kotlin.jvm.internal.r.z("mBinding");
                        } else {
                            fragmentAudioRoomDetailBinding = fragmentAudioRoomDetailBinding4;
                        }
                        fragmentAudioRoomDetailBinding.bottomView.S();
                    }
                    break;
                default:
                    switch (event) {
                        case 138:
                            showDialogFragment((DialogFragment) RoomModeBirthdayGiftDialog.e.a(roomEvent.getRoomModelBirthdayAwardInfo()));
                            break;
                        case 139:
                            a0.d(requireActivity());
                            a0.e(requireActivity());
                            break;
                        case 140:
                            a0.f(requireActivity());
                            a0.g(requireActivity());
                            break;
                        case 141:
                            Q1();
                            break;
                        case 142:
                            r1(false, roomEvent.getFullScreenText(), null);
                            break;
                        case 143:
                            showDialogFragment((DialogFragment) MovieListDialog.p.a());
                            break;
                        case 144:
                            RoomMovieInfo currentRoomMovieInfo = AvRoomDataManager.get().getCurrentRoomMovieInfo();
                            if (currentRoomMovieInfo != null) {
                                long id2 = currentRoomMovieInfo.getId();
                                AudioRoomDetailPresenter mvpPresenter4 = getMvpPresenter();
                                if (mvpPresenter4 != null) {
                                    mvpPresenter4.M0(roomEvent.isMovieRestartPlay() ? 1 : 2, id2, -1);
                                }
                            }
                            break;
                        case 145:
                            RoomMovieInfo currentRoomMovieInfo2 = AvRoomDataManager.get().getCurrentRoomMovieInfo();
                            if (currentRoomMovieInfo2 != null) {
                                long id3 = currentRoomMovieInfo2.getId();
                                int movieTotalProcess = roomEvent.getMovieTotalProcess();
                                RoomMovieInfo currentRoomMovieInfo3 = AvRoomDataManager.get().getCurrentRoomMovieInfo();
                                duration = currentRoomMovieInfo3 != null ? currentRoomMovieInfo3.getDuration() : 0L;
                                if (movieTotalProcess > duration) {
                                    movieTotalProcess = (int) duration;
                                }
                                AudioRoomDetailPresenter mvpPresenter5 = getMvpPresenter();
                                if (mvpPresenter5 != null) {
                                    mvpPresenter5.M0(3, id3, movieTotalProcess);
                                }
                            }
                            break;
                        case 146:
                            RoomMovieInfo currentRoomMovieInfo4 = AvRoomDataManager.get().getCurrentRoomMovieInfo();
                            if (currentRoomMovieInfo4 != null) {
                                long id4 = currentRoomMovieInfo4.getId();
                                long movieSeekProcess = (long) roomEvent.getMovieSeekProcess();
                                RoomMovieInfo currentRoomMovieInfo5 = AvRoomDataManager.get().getCurrentRoomMovieInfo();
                                duration = currentRoomMovieInfo5 != null ? currentRoomMovieInfo5.getDuration() : 0L;
                                if (movieSeekProcess > duration) {
                                    movieSeekProcess = duration;
                                }
                                AudioRoomDetailPresenter mvpPresenter6 = getMvpPresenter();
                                if (mvpPresenter6 != null) {
                                    mvpPresenter6.Q0(movieSeekProcess, id4);
                                }
                            }
                            break;
                    }
                    break;
            }
        }
    }

    @Override // h9.r
    public void w0() {
        B9(this, false, 1, null);
    }

    @Override // com.kiyo.mobile.room.avroom.dialog.apply.a.InterfaceC٠٠٠٩a
    public void w3() {
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected CoinRainView w6() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        CoinRainView coinRainView = fragmentAudioRoomDetailBinding.coinRainView;
        kotlin.jvm.internal.r.g(coinRainView, "coinRainView");
        return coinRainView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected ComingMsgView x6() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        ComingMsgView comingMsgView = fragmentAudioRoomDetailBinding.cmvMsg;
        kotlin.jvm.internal.r.g(comingMsgView, "cmvMsg");
        return comingMsgView;
    }

    @Override // com.kiyo.mobile.room.avroom.widget.micro.e1
    public void y() {
        if (!AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
            showDialogFragment((DialogFragment) RoomTopicDetailDialog.c.a());
            return;
        }
        RoomTopicActivity.a aVar = RoomTopicActivity.f;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.r.g(contextRequireContext, "requireContext(...)");
        aVar.a(contextRequireContext);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected View y6() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        AppCompatImageView appCompatImageView = fragmentAudioRoomDetailBinding.icRoomYouxi;
        kotlin.jvm.internal.r.g(appCompatImageView, "icRoomYouxi");
        return appCompatImageView;
    }

    @Override // l8.a
    public void z() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = null;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        com.tongdaxing.erban.libcommon.ext.b.h(fragmentAudioRoomDetailBinding.audioPkFloatView);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding3 = this.n;
        if (fragmentAudioRoomDetailBinding3 == null) {
            kotlin.jvm.internal.r.z("mBinding");
        } else {
            fragmentAudioRoomDetailBinding2 = fragmentAudioRoomDetailBinding3;
        }
        com.tongdaxing.erban.libcommon.ext.b.l(fragmentAudioRoomDetailBinding2.audioPkPanelView);
        Y8();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected GiftPagerSelector z6() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.n;
        if (fragmentAudioRoomDetailBinding == null) {
            kotlin.jvm.internal.r.z("mBinding");
            fragmentAudioRoomDetailBinding = null;
        }
        GiftPagerSelector giftPagerSelector = fragmentAudioRoomDetailBinding.giftSelector;
        kotlin.jvm.internal.r.g(giftPagerSelector, "giftSelector");
        return giftPagerSelector;
    }
}