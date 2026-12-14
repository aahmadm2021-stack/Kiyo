package com.kiyo.mobile.room.avroom.fragment.base;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.DialogFragment;
import ca.m;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.e0;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog;
import com.kiyo.mobile.room.avroom.activity.redpackage.RoomLuckyBagRecordActivity;
import com.kiyo.mobile.room.avroom.dialog.contribute.RoomContributeListDialog;
import com.kiyo.mobile.room.avroom.dialog.exit.RoomCommonTipDialog;
import com.kiyo.mobile.room.avroom.dialog.game.RoomGameFuncDialog;
import com.kiyo.mobile.room.avroom.dialog.game.RoomGameLevelDialog;
import com.kiyo.mobile.room.avroom.dialog.game.l;
import com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog;
import com.kiyo.mobile.room.avroom.other.ButtonItemFactory;
import com.kiyo.mobile.room.avroom.other.s;
import com.kiyo.mobile.room.avroom.widget.coinRain.CoinRainBannerView;
import com.kiyo.mobile.room.avroom.widget.coinRain.CoinRainSuccessView;
import com.kiyo.mobile.room.avroom.widget.coinRain.CoinRainView;
import com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog;
import com.kiyo.mobile.room.avroom.widget.dialog.w;
import com.kiyo.mobile.room.avroom.widget.enter.ComingMsgView;
import com.kiyo.mobile.room.avroom.widget.game.LudoGameFloatView;
import com.kiyo.mobile.room.avroom.widget.game.LudoGameView;
import com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView;
import com.kiyo.mobile.room.avroom.widget.level.RoomLevelTaskFloatView;
import com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView;
import com.kiyo.mobile.room.avroom.widget.lucky.o0;
import com.kiyo.mobile.room.avroom.widget.micro.i1;
import com.kiyo.mobile.room.avroom.widget.msg.InputMsgView;
import com.kiyo.mobile.room.avroom.widget.msg.MessageOperationView;
import com.kiyo.mobile.room.avroom.widget.msg.MessageView;
import com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView;
import com.kiyo.mobile.room.avroom.widget.room.RoomBannerViewPager;
import com.kiyo.mobile.room.avroom.widget.room.RoomMissionUpdateView;
import com.kiyo.mobile.room.avroom.widget.turntable.TurntableFloatView;
import com.kiyo.mobile.room.dialog.RoomBannerDialog;
import com.kiyo.mobile.room.dialog.RoomHourRankListDialog;
import com.kiyo.mobile.room.dialog.RoomHourRankRuleDialog;
import com.kiyo.mobile.room.dialog.UserInfoDialog;
import com.kiyo.mobile.room.dialog.VideoRoomOnlineDialog;
import com.kiyo.mobile.room.dialog.coinRain.CoinRainNonDialog;
import com.kiyo.mobile.room.dialog.g0;
import com.kiyo.mobile.room.dialog.level.RoomLevelContributionRankDialog;
import com.kiyo.mobile.room.dialog.level.RoomLevelInfoDialog;
import com.kiyo.mobile.room.dialog.level.RoomLevelRankRuleDialog;
import com.kiyo.mobile.room.dialog.level.RoomLevelTaskDialog;
import com.kiyo.mobile.room.dialog.packet.LuckyBagReceiveDetailDialog;
import com.kiyo.mobile.room.dialog.packet.LuckyBagReceiveDialog;
import com.kiyo.mobile.room.dialog.packet.RoomLuckyBagDialog;
import com.kiyo.mobile.room.dialog.q0;
import com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog;
import com.kiyo.mobile.room.dialog.turntable.TurntableGameDialog;
import com.kiyo.mobile.room.dialog.turntable.TurntableOutDialog;
import com.kiyo.mobile.room.dialog.turntable.TurntableWinDialog;
import com.kiyo.mobile.room.egg.PlantBeansDialog;
import com.kiyo.mobile.room.face.DynamicFaceDialog;
import com.kiyo.mobile.room.gift.dialog.LackOfCandyDialog;
import com.kiyo.mobile.room.gift.widget.GiftPagerSelector;
import com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.base.a;
import com.kiyo.mobile.ui.ban.BanBehaviorDialog;
import com.kiyo.mobile.ui.ban.BanSelectReasonDialog;
import com.kiyo.mobile.ui.me.user.activity.ShareToFansActivity;
import com.kiyo.mobile.ui.me.user.activity.ShareToFriendsActivity;
import com.kiyo.mobile.ui.rank.activity.RankingChatListActivity;
import com.kiyo.mobile.ui.rank.activity.VideoRankListActivity;
import com.kiyo.mobile.ui.wallet.activity.WalletHalfScreenActivity;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.ui.web.dialog.WebViewGameDialog;
import com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog;
import com.kiyo.mobile.ui.widget.dialog.CommonSelectPopupDialog;
import com.kiyo.mobile.ui.widget.dialog.ShareDialog;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.permissions.PermissionConfig;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.ait.AitBlock;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.permission.PermissionActivity;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.BlockInfo;
import com.tongdaxing.xchat_core.bean.CheckImageInfo;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMemberComeInfo;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.barrage.BarrageInfo;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_core.bean.gift.IGiftCore;
import com.tongdaxing.xchat_core.bean.im.RoomTurntableAttachment;
import com.tongdaxing.xchat_core.bean.redpacket.ActionDialogInfo;
import com.tongdaxing.xchat_core.bean.room.LuckyPoundGiftInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.coinRain.CoinRainResultInfo;
import com.tongdaxing.xchat_core.bean.room.game.GameCocosConfigInfo;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelInfo;
import com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo;
import com.tongdaxing.xchat_core.bean.room.turntable.TurntableCreateInfo;
import com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.listener.SkipRoomInterceptorDelegate;
import com.tongdaxing.xchat_core.manager.game.GameManager;
import com.tongdaxing.xchat_core.manager.game.GameManagerDelegate;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_core.manager.socket.ReUsedSocketFactory;
import com.tongdaxing.xchat_core.photo.IPhotoCore;
import com.tongdaxing.xchat_core.photo.IPhotoCoreClient;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_core.share.IShareCore;
import com.tongdaxing.xchat_core.share.PlatformName;
import com.tongdaxing.xchat_core.share.ShareInfo;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.SaveToAlbumUtil;
import com.tongdaxing.xchat_framework.UriConfig;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.ChatUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import j9.q;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import k9.e;
import k9.j;
import lc.n;
import n8.r;
import o8.f;
import o9.a0;
import o9.o;
import o9.v;
import q8.k;
import r8.i;
import r8.t;
import vf.g;
import z8.j0;
import z8.p0;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Dual-Mode (Self/Owner vs Other-User/Visitor)
 * Detected Roles: Self vs Other User (Owner vs Visitor), Host / Room Owner vs Audience, Bomb / LuckyBox / Red-Packet Mechanics
 * Self / Owner View Signals: getCurrentUserId, wallet, WalletHalfScreenActivity
 * Other-User / Visitor Signals: targetUid
 * Domain Role Signals: isRoomOwner, micPosition, redpacket
 * Key Role Branches:
 *   - L1377 [Host / Master / Slave]: if (AvRoomDataManager.get().isOnMic(CoreManager.getCore(IAuthCore.class).getCurrentUid()) || AvR
 */

public abstract class BaseRoomDetailFragment<V extends com.kiyo.mobile.room.presenter.base.a, P extends BaseRoomDetailPresenter<V>> extends BaseMvpFragment<V, P> implements com.kiyo.mobile.room.presenter.base.a, n, p0, k, m, e, g0, o0, l, j, q0, d9.j, com.kiyo.mobile.room.dialog.l, com.kiyo.mobile.room.dialog.n, SkipRoomInterceptorDelegate, r, s, com.kiyo.mobile.room.avroom.other.n, z8.l, w, i, t, w8.a, j9.i, q, g9.a, o, v, a0, e9.a, j0, f, o8.t, GameManagerDelegate {
    protected long b;
    protected int c;
    private TurntableDetails d;
    private TurntableGameDialog e;
    private TurntableWinDialog f;
    private TurntableOutDialog g;
    private PermissionActivity.a h;
    private LuckyBagReceiveDialog l;
    private w7.b m;
    protected DialogFragment a = null;
    public boolean i = false;
    protected boolean j = true;
    private Runnable k = new a();

    class a implements Runnable {
        a() {
        }

        public void run() {
            if (BaseRoomDetailFragment.this.L6() != null) {
                BaseRoomDetailFragment.this.L6().setText(TimeUtils.getDateTimeStringWithZone(System.currentTimeMillis(), "yyyy-MM-dd HH:mm:ss", "GMT+3") + " GMT+3");
                AvRoomDataManager.get().getDelayHandler().postDelayed(this, 1000L);
            }
        }
    }

    class b implements v7.a {
        b() {
        }

        @Override // v7.a
        public void a() {
            LogUtil.i("room_log ---> IM", "exit room -- JOIN_CHANNEL_FAIL_EXIT");
            BaseRoomDetailFragment.this.getMvpPresenter().Q(null);
            BaseRoomDetailFragment.this.finish();
        }
    }

    class c implements x7.d {
        c() {
        }

        @Override // x7.d
        public void a(Bitmap bitmap) {
            BaseRoomDetailFragment.this.F7(bitmap);
        }
    }

    class d implements PermissionActivity.a {
        final /* synthetic */ Bitmap a;

        d(Bitmap bitmap) {
            this.a = bitmap;
        }

        public void a() {
            if (SaveToAlbumUtil.saveBitmap(((BaseMvpFragment) BaseRoomDetailFragment.this).mContext, this.a)) {
                ToastUtils.u(R.string.picture_save_to);
            } else {
                ToastUtils.u(R.string.picture_save_fail);
            }
        }
    }

    public void F7(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT < 33) {
            if (this.h == null) {
                this.h = new d(bitmap);
            }
            checkPermission(this.h, R.string.ask_camera, PermissionConfig.WRITE_EXTERNAL_STORAGE, PermissionConfig.READ_EXTERNAL_STORAGE);
        } else if (SaveToAlbumUtil.saveBitmap(this.mContext, bitmap)) {
            ToastUtils.u(R.string.picture_save_to);
        } else {
            ToastUtils.u(R.string.picture_save_fail);
        }
    }

    private void G7(boolean z) {
        t6().setInputMsgBtnEnable(z);
    }

    private void J7(RoomEvent roomEvent) {
        IMChatRoomMember chatRoomMember = roomEvent.getChatRoomMember();
        if (chatRoomMember != null) {
            BarrageInfo barrageInfo = new BarrageInfo();
            barrageInfo.setMessage(roomEvent.getBarrageMsg());
            barrageInfo.setAvatar(chatRoomMember.getAvatar());
            barrageInfo.setName(chatRoomMember.getNick());
            A6().g(barrageInfo);
        }
    }

    private boolean N6() {
        return getActivity() == null || requireActivity().isFinishing();
    }

    private void N7() {
        RoomLuckyBagDialog roomLuckyBagDialogZ5 = RoomLuckyBagDialog.Z5();
        roomLuckyBagDialogZ5.T5(this);
        showDialogFragment((DialogFragment) roomLuckyBagDialogZ5);
    }

    public /* synthetic */ void O6(RoomInfo roomInfo, String str, int i) {
        getDialogManager().D();
        getMvpPresenter().E(roomInfo.getRoomId(), str, i);
    }

    private void O7(LuckyBagInfo luckyBagInfo) {
        if (this.l != null) {
            return;
        }
        LuckyBagReceiveDialog luckyBagReceiveDialogU5 = LuckyBagReceiveDialog.U5(luckyBagInfo);
        this.l = luckyBagReceiveDialogU5;
        luckyBagReceiveDialogU5.R5(this);
        showDialogFragment((DialogFragment) this.l);
    }

    public /* synthetic */ void P6(final RoomInfo roomInfo, final String str, final int i) {
        getDialogManager().z(getString(R.string.ban_type_anchor_hint), true, new g.c() { // from class: e8.v
            public final void a() {
                this.a.O6(roomInfo, str, i);
            }
        });
    }

    public /* synthetic */ void Q6(int i, long j, String str, int i2) {
        getDialogManager().D();
        getMvpPresenter().F(i, j, str, i2);
    }

    public /* synthetic */ void R6(final int i, final long j, final String str, final int i2) {
        getDialogManager().z(BanSelectReasonDialog.h.a(this.mContext, i), true, new g.c() { // from class: e8.x
            public final void a() {
                this.a.Q6(i, j, str, i2);
            }
        });
    }

    public /* synthetic */ void S6(View view) {
        l6();
    }

    public /* synthetic */ void U6(boolean z) {
        FirebaseStatisticManager.onFirebaseEvent(z ? "coin_rain_play_close" : "coin_rain_count_down_close");
        w6().H();
    }

    private void U7() {
        RoomHourRankRuleDialog roomHourRankRuleDialogU5 = RoomHourRankRuleDialog.U5();
        roomHourRankRuleDialogU5.R5(this);
        showDialogFragment((DialogFragment) roomHourRankRuleDialogU5);
    }

    public /* synthetic */ void V6() {
        CommonWebViewActivity.start(this.mContext, BaseUrl.getHallFameUrl());
    }

    public /* synthetic */ void W6(long j, int i) {
        com.kiyo.mobile.room.avroom.other.o.j(this.mContext, j, i);
    }

    public /* synthetic */ void X6() {
        getDialogManager().D();
        getMvpPresenter().y0(getMvpPresenter().T().getRoomId());
    }

    public /* synthetic */ void Y6() {
        FirebaseStatisticManager.onFirebaseEvent("room_message_clear");
        getMvpPresenter().O0("-1");
    }

    public /* synthetic */ void Z6(int i, long j) {
        getMvpPresenter().L(i, j, 1);
    }

    public /* synthetic */ void a7(int i, long j) {
        getMvpPresenter().L(i, j, 2);
    }

    public /* synthetic */ void b7(int i, long j) {
        getMvpPresenter().L(i, j, 3);
    }

    public /* synthetic */ void c7(int i, long j) {
        getMvpPresenter().L(i, j, 4);
    }

    public /* synthetic */ void d7() {
        CoreManager.getCore(IPhotoCore.class).pickFromCamera(this.mContext, ((AbstractMvpFragment) this).TAG);
    }

    private void d8() {
        if (this.e.H5() && UIUtils.checkActivityValid(getActivity())) {
            this.e.i6();
        }
    }

    public /* synthetic */ void e7() {
        CoreManager.getCore(IPhotoCore.class).pickFromGallery(this.mContext, ((AbstractMvpFragment) this).TAG);
    }

    public /* synthetic */ void f7(long j, boolean z) {
        getMvpPresenter().F0(j + "", !z ? 1 : 0);
    }

    private void f8(RoomTurntableAttachment roomTurntableAttachment) {
        TurntableDetails turntableDetails = roomTurntableAttachment.getTurntableDetails();
        try {
            switch (roomTurntableAttachment.getFirst()) {
                case 100022:
                    K0(turntableDetails);
                    break;
                case 100023:
                    TurntableGameDialog turntableGameDialog = this.e;
                    if (turntableGameDialog != null && turntableGameDialog.H5()) {
                        K0(turntableDetails);
                    } else {
                        this.d = turntableDetails;
                        M6().setupTurntableFloatView(turntableDetails);
                    }
                    break;
                case 100024:
                    d8();
                    M6().setupTurntableFloatView(turntableDetails);
                    break;
                case 100025:
                    B3();
                    break;
                case 100026:
                    if (this.e.H5() && UIUtils.checkActivityValid(getActivity())) {
                        this.e.Z5(turntableDetails.getNick(), turntableDetails.getAvatar(), turntableDetails.getUid());
                        break;
                    }
                    break;
                case 100027:
                    if (this.e.H5() && UIUtils.checkActivityValid(getActivity())) {
                        g8(turntableDetails);
                    }
                    B3();
                    break;
                default:
                    break;
            }
        } catch (Exception unused) {
        }
    }

    public /* synthetic */ void g7(long j) {
        getMvpPresenter().I0(j, true, false);
    }

    private void g8(TurntableDetails turntableDetails) {
        if (N6()) {
            return;
        }
        TurntableWinDialog turntableWinDialog = this.f;
        if (turntableWinDialog == null) {
            TurntableWinDialog turntableWinDialogV5 = TurntableWinDialog.V5(turntableDetails);
            this.f = turntableWinDialogV5;
            turntableWinDialogV5.T5(this);
        } else {
            turntableWinDialog.W5(turntableDetails);
        }
        if (this.f.D5() && UIUtils.checkActivityValid(getActivity())) {
            this.f.a6(getChildFragmentManager());
        }
    }

    public /* synthetic */ void h7(final long j) {
        getDialogManager().z(getString(R.string.add_to_personal_black_list_has_no_enter_room), true, new g.c() { // from class: e8.t
            public final void a() {
                this.a.g7(j);
            }
        });
    }

    public /* synthetic */ void i7(long j) {
        getMvpPresenter().K0(true, j);
    }

    public /* synthetic */ void j7(boolean z, final long j) {
        if (z) {
            getMvpPresenter().K0(false, j);
        } else {
            getDialogManager().z(getString(R.string.add_to_personal_black_list_has_no_chat), true, new g.c() { // from class: e8.s
                public final void a() {
                    this.a.i7(j);
                }
            });
        }
    }

    public /* synthetic */ void k7(long j) {
        Q7(1, j);
    }

    public /* synthetic */ void l7(long j) {
        n6(2, j);
    }

    public /* synthetic */ void m7(long j) {
        n6(3, j);
    }

    public /* synthetic */ void n7(long j) {
        n6(4, j);
    }

    private void o6() {
        if (y6() == null) {
            return;
        }
        y6().setOnClickListener(new View.OnClickListener() { // from class: e8.c
            public final void onClick(View view) {
                this.a.S6(view);
            }
        });
        GameManager.doRequestGameConfig(this);
    }

    public /* synthetic */ void o7(long j, boolean z) {
        getMvpPresenter().F0(j + "", !z ? 1 : 0);
    }

    private void p6() {
        LuckyBagReceiveDialog luckyBagReceiveDialog = this.l;
        if (luckyBagReceiveDialog != null) {
            luckyBagReceiveDialog.R5(null);
            this.l.dismiss();
            this.l = null;
        }
    }

    public /* synthetic */ void p7(boolean z, long j) {
        getMvpPresenter().E0(!z, j);
    }

    public /* synthetic */ void q7(long j) {
        getMvpPresenter().I0(j, true, false);
    }

    public /* synthetic */ void r7(final long j) {
        getDialogManager().z(getString(R.string.add_to_personal_black_list_has_no_enter_room), true, new g.c() { // from class: e8.q
            public final void a() {
                this.a.q7(j);
            }
        });
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void A4(TurntableCreateInfo turntableCreateInfo) {
        if (N6()) {
            return;
        }
        TurntableCreateDialog turntableCreateDialogM6 = TurntableCreateDialog.m6(turntableCreateInfo);
        turntableCreateDialogM6.d6(this);
        showDialogFragment((DialogFragment) turntableCreateDialogM6);
    }

    protected abstract GiftLazyView A6();

    public void A7() {
        t6().setRemoteMuteOpen(!getMvpPresenter().u0());
    }

    @Override // e9.a
    public void B(List list, int i) {
        showDialogFragment(RoomBannerDialog.o6(list, i));
    }

    @Override // k9.e
    public void B1() {
        p6();
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void B3() {
        M6().setupTurntableFloatView(false);
        TurntableGameDialog turntableGameDialog = this.e;
        if (turntableGameDialog != null) {
            turntableGameDialog.dismiss();
            this.e = null;
        }
        this.d = null;
    }

    protected abstract InputMsgView B6();

    public void B7() {
        J6().setupRoomLevelTaskFloatView(getMvpPresenter().x0() || getMvpPresenter().v0());
    }

    protected abstract LuckyBagFloatView C6();

    protected void C7(RoomInfo roomInfo) {
        x7();
    }

    protected abstract LuckyPoundView D6();

    protected void D7() {
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void E0(List list) {
        s6().S(getLifecycle(), list);
    }

    protected LudoGameFloatView E6() {
        return null;
    }

    protected void E7() {
    }

    protected LudoGameView F6() {
        return null;
    }

    @Override // ca.m
    public void G(GiftInfo giftInfo, List list, long j, int i, long j2, long j3, long j4, boolean z) {
        getMvpPresenter().T0(giftInfo.getGiftId(), j, list, i, j2, j3, j4, z);
    }

    public void G0(int i) {
        InputMsgView inputMsgViewB6 = B6();
        if (inputMsgViewB6 != null) {
            inputMsgViewB6.M(i);
        }
        MessageView messageViewH6 = H6();
        if (messageViewH6 != null) {
            messageViewH6.i(i);
        }
        GiftPagerSelector giftPagerSelectorZ6 = z6();
        if (giftPagerSelectorZ6 != null) {
            giftPagerSelectorZ6.e0(i);
        }
    }

    protected abstract MessageOperationView G6();

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void H4(final long j, final boolean z, final boolean z2, final boolean z3, String str) {
        ArrayList arrayList = new ArrayList();
        String string = getString(z3 ? R.string.room_unmute_chat : R.string.room_mute_chat);
        String string2 = getString(z ? R.string.remove_to_personal_black_list : R.string.add_to_personal_black_list);
        if (getMvpPresenter().x0()) {
            arrayList.add(ButtonItemFactory.r(this.mContext, String.valueOf(j), str));
            arrayList.add(new uf.a(string, new uf.a.a() { // from class: e8.a
                public final void onClick() {
                    this.a.o7(j, z3);
                }
            }));
            arrayList.add(new uf.a(getString(z2 ? R.string.remove_manager : R.string.set_manager), new uf.a.a() { // from class: e8.l
                public final void onClick() {
                    this.a.p7(z2, j);
                }
            }));
            arrayList.add(new uf.a(getString(R.string.add_to_room_black_list), new uf.a.a() { // from class: e8.w
                public final void onClick() {
                    this.a.r7(j);
                }
            }));
        } else if (getMvpPresenter().v0() && !getMvpPresenter().w0(j) && !z2) {
            arrayList.add(ButtonItemFactory.r(this.mContext, String.valueOf(j), str));
            arrayList.add(new uf.a(string, new uf.a.a() { // from class: e8.y
                public final void onClick() {
                    this.a.f7(j, z3);
                }
            }));
            arrayList.add(new uf.a(getString(R.string.add_to_room_black_list), new uf.a.a() { // from class: e8.z
                public final void onClick() {
                    this.a.h7(j);
                }
            }));
        }
        arrayList.add(new uf.a(string2, new uf.a.a() { // from class: e8.a0
            public final void onClick() {
                this.a.j7(z, j);
            }
        }));
        arrayList.add(new uf.a(getString(R.string.report_user), new uf.a.a() { // from class: e8.b0
            public final void onClick() {
                this.a.k7(j);
            }
        }));
        if (getMvpPresenter().isOuterTube()) {
            arrayList.add(new uf.a(getString(R.string.ban_type_account), new uf.a.a() { // from class: e8.c0
                public final void onClick() {
                    this.a.l7(j);
                }
            }));
            arrayList.add(new uf.a(getString(R.string.ban_type_upmic), new uf.a.a() { // from class: e8.d0
                public final void onClick() {
                    this.a.m7(j);
                }
            }));
            arrayList.add(new uf.a(getString(R.string.ban_type_public_chat), new uf.a.a() { // from class: e8.e0
                public final void onClick() {
                    this.a.n7(j);
                }
            }));
        }
        getDialogManager().r(arrayList, getString(R.string.cancel));
    }

    protected abstract MessageView H6();

    public void H7() {
        showDialogFragment(WebViewStatusDialog.S5(BaseUrl.getAnchorStarTaskUrl(AvRoomDataManager.get().isRoomOwner(), AvRoomDataManager.get().isVideoRoom(this.c), this.b)));
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void I1(TurntableDetails turntableDetails) {
        if (N6()) {
            return;
        }
        this.d = turntableDetails;
        TurntableGameDialog turntableGameDialog = this.e;
        if (turntableGameDialog == null) {
            TurntableGameDialog turntableGameDialogY5 = TurntableGameDialog.Y5(turntableDetails);
            this.e = turntableGameDialogY5;
            turntableGameDialogY5.W5(this);
        } else {
            turntableGameDialog.b6(turntableDetails);
        }
        if (this.e.D5() && UIUtils.checkActivityValid(getActivity())) {
            this.e.h6(getChildFragmentManager());
        }
        M6().setupTurntableFloatView(false);
        M6().setupTurntableFloatView(this.d);
    }

    protected abstract i1 I6();

    public void I7() {
        if (AvRoomDataManager.get().getIntercept().get()) {
            return;
        }
        K6().T();
    }

    @Override // z8.j0
    public void J4() {
        getDialogManager().z(getString(R.string.room_message_clear_hint), true, new g.c() { // from class: e8.u
            public final void a() {
                this.a.Y6();
            }
        });
    }

    protected RoomLevelTaskFloatView J6() {
        return null;
    }

    @Override // com.kiyo.mobile.room.dialog.l
    public void K() {
        U7();
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void K0(TurntableDetails turntableDetails) {
        I1(turntableDetails);
    }

    protected abstract RoomMissionUpdateView K6();

    protected void K7() {
    }

    protected abstract AppCompatTextView L6();

    public abstract void L7(long j, String str);

    @Override // n8.r
    public void M4() {
        K7();
    }

    protected TurntableFloatView M6() {
        return null;
    }

    public void M7() {
        L7(getMvpPresenter().U(), "");
    }

    @Override // n8.r
    public void N2() {
        if (ChatUtil.checkBanned()) {
            return;
        }
        BlockInfo blockPublicChatInfo = AvRoomDataManager.get().getBlockPublicChatInfo();
        if (blockPublicChatInfo != null) {
            Z4(true, blockPublicChatInfo, null);
            return;
        }
        B6().setVisibility(0);
        B6().setInputText("");
        B6().T();
    }

    @Override // o8.t
    public void O2() {
        getMvpPresenter().p0();
    }

    @Override // com.kiyo.mobile.room.avroom.dialog.game.l
    public void O3() {
        if (getMvpPresenter().x0() || getMvpPresenter().v0()) {
            getMvpPresenter().m0();
        } else {
            toast(getString(R.string.home_truntable_tip));
        }
    }

    protected void P7(IMChatRoomMember iMChatRoomMember) {
        if (iMChatRoomMember != null) {
            b8(iMChatRoomMember.getLongAccount());
            return;
        }
        VideoRoomOnlineDialog videoRoomOnlineDialogD6 = VideoRoomOnlineDialog.d6();
        videoRoomOnlineDialogD6.V5(this);
        showDialogFragment((DialogFragment) videoRoomOnlineDialogD6);
    }

    @Override // n8.r
    public void Q1() {
        RoomMicInfo roomMicInfo;
        if (ReUsedSocketFactory.isDisConnect()) {
            toast(getString(R.string.network_bad));
            return;
        }
        RoomQueueInfo roomQueueInfoX = getMvpPresenter().X();
        if (getMvpPresenter().T() == null || roomQueueInfoX == null || (roomMicInfo = roomQueueInfoX.mRoomMicInfo) == null || roomMicInfo.isMicMute() || getMvpPresenter().r0()) {
            return;
        }
        LogUtil.i("room_log ---> IM", "switchMicroMuteStatus -- ");
        getMvpPresenter().b1(this.c);
        int i = this.c;
        if (i == 3) {
            y7("onOpenMicBtnClick");
        } else if (i != 6 && i == 8) {
            z7(roomQueueInfoX.mRoomMicInfo.getPosition());
        }
    }

    @Override // o9.o
    public void Q2(String str, String str2, boolean z) {
        if (getMvpPresenter().T() == null) {
            return;
        }
        getDialogManager().D();
        getMvpPresenter().D(str, str2, z, this.b, getMvpPresenter().T().getRoomId());
    }

    public void Q7(final int i, final long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new uf.a(getString(R.string.report_rule_political), new uf.a.a() { // from class: e8.h
            public final void onClick() {
                this.a.Z6(i, j);
            }
        }));
        arrayList.add(new uf.a(getString(R.string.report_rule_vulgar), new uf.a.a() { // from class: e8.i
            public final void onClick() {
                this.a.a7(i, j);
            }
        }));
        arrayList.add(new uf.a(getString(R.string.report_rule_adv), new uf.a.a() { // from class: e8.j
            public final void onClick() {
                this.a.b7(i, j);
            }
        }));
        arrayList.add(new uf.a(getString(R.string.report_rule_attack), new uf.a.a() { // from class: e8.k
            public final void onClick() {
                this.a.c7(i, j);
            }
        }));
        getDialogManager().r(arrayList, getString(R.string.cancel));
    }

    @Override // o8.t
    public void R0(final boolean z) {
        getDialogManager().z(getString(R.string.coin_rain_close_hint), true, new g.c() { // from class: e8.r
            public final void a() {
                this.a.U6(z);
            }
        });
    }

    @Override // com.kiyo.mobile.room.dialog.g0
    public void R3(UserInfo userInfo) {
        if (AvRoomDataManager.get().isBanSendMsg()) {
            toast(getString(R.string.you_have_been_muted));
            return;
        }
        if (B6().getVisibility() != 8 || ChatUtil.checkBanned()) {
            return;
        }
        B6().K(String.valueOf(userInfo.getUid()), userInfo.getNick());
        B6().setVisibility(0);
        B6().R();
        B6().T();
    }

    protected void R7() {
        FirebaseStatisticManager.onFirebaseEvent("room_click_hostrank");
        RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null) {
            return;
        }
        if (roomInfoT.isAudioLiveRoom() || roomInfoT.isMultiVideoRoom()) {
            RankingChatListActivity.y1(this.mContext);
        } else {
            VideoRankListActivity.s1(this.mContext, getMvpPresenter().getCurrentUserId(), roomInfoT.getUid());
        }
    }

    @Override // o9.v
    public void S0(String str, String str2) {
        if (N6()) {
            return;
        }
        TurntableOutDialog turntableOutDialog = this.g;
        if (turntableOutDialog == null) {
            this.g = TurntableOutDialog.Q5(str, str2);
        } else {
            turntableOutDialog.R5(str, str2);
        }
        if (this.g.D5() && UIUtils.checkActivityValid(getActivity())) {
            this.g.U5(getChildFragmentManager());
        }
    }

    @Override // lc.n
    public void S2() {
        ShareToFansActivity.B1(this.mContext);
    }

    public void S7() {
        showDialogFragment((DialogFragment) LiveRoomFaceUnityDialog.x6());
    }

    @Override // lc.n
    public void T2(PlatformName platformName, ShareInfo shareInfo) {
        if (getMvpPresenter().T() == null || shareInfo == null) {
            return;
        }
        CoreManager.getCore(IShareCore.class).shareInfo(requireActivity(), shareInfo, platformName);
    }

    @Override // o9.v
    public void T3() {
        TurntableDetails turntableDetails = this.d;
        if (turntableDetails == null || !tf.a.b(turntableDetails.getParticipate())) {
            T6();
        } else {
            getDialogManager().z(String.format(getString(R.string.turntable_close_tips), new Object[]{String.valueOf(this.d.getPeople())}), true, new g.c() { // from class: e8.f
                public final void a() {
                    this.a.T6();
                }
            });
        }
    }

    protected void T7() {
        FirebaseStatisticManager.onFirebaseEvent("room_click_hourrank");
        RoomHourRankListDialog roomHourRankListDialogS6 = RoomHourRankListDialog.s6();
        roomHourRankListDialogS6.o6(this);
        showDialogFragment((DialogFragment) roomHourRankListDialogS6);
    }

    @Override // k9.j
    public void U4(String str) {
        getDialogManager().D();
        getMvpPresenter().N(str);
    }

    @Override // k9.e
    public void V(LuckyBagInfo luckyBagInfo) {
        getMvpPresenter().o0(luckyBagInfo);
    }

    public void V7() {
        if (AvRoomDataManager.get().getRoomInfo() == null) {
            return;
        }
        RoomLevelContributionRankDialog roomLevelContributionRankDialogZ5 = RoomLevelContributionRankDialog.Z5(AvRoomDataManager.get().getRoomInfo().getRoomId());
        roomLevelContributionRankDialogZ5.U5(this);
        showDialogFragment((DialogFragment) roomLevelContributionRankDialogZ5);
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void W(RoomLevelInfo roomLevelInfo) {
        RoomLevelInfoDialog roomLevelInfoDialogY5 = RoomLevelInfoDialog.Y5(roomLevelInfo);
        roomLevelInfoDialogY5.S5(this);
        showDialogFragment((DialogFragment) roomLevelInfoDialogY5);
    }

    public void W7() {
        if (AvRoomDataManager.get().getRoomInfo() == null) {
            return;
        }
        FirebaseStatisticManager.onFirebaseEvent("click_room_card");
        getMvpPresenter().c0(AvRoomDataManager.get().getRoomInfo().getRoomId());
    }

    public void X7() {
        if (AvRoomDataManager.get().getRoomInfo() == null) {
            return;
        }
        RoomLevelTaskDialog roomLevelTaskDialogA6 = RoomLevelTaskDialog.a6(AvRoomDataManager.get().getRoomInfo().getRoomId());
        roomLevelTaskDialogA6.V5(this);
        showDialogFragment((DialogFragment) roomLevelTaskDialogA6);
    }

    public abstract void Y7();

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void Z4(boolean z, BlockInfo blockInfo, ja.b bVar) {
        if (blockInfo == null) {
            return;
        }
        BanBehaviorDialog banBehaviorDialogT5 = BanBehaviorDialog.T5(z, blockInfo);
        banBehaviorDialogT5.Q5(bVar);
        showDialogFragment((DialogFragment) banBehaviorDialogT5);
    }

    public void Z7() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new uf.a(getString(R.string.take_pic_upload), new uf.a.a() { // from class: e8.m
            public final void onClick() {
                this.a.d7();
            }
        }));
        arrayList.add(new uf.a(getString(R.string.local_album), new uf.a.a() { // from class: e8.n
            public final void onClick() {
                this.a.e7();
            }
        }));
        getDialogManager().r(arrayList, getString(R.string.cancel));
    }

    public void a8() {
        UserInfo cacheUserInfoByUid;
        if (!UIUtils.checkActivityValid(getActivity()) || getMvpPresenter().T() == null || (cacheUserInfoByUid = CoreManager.getCore(IUserCore.class).getCacheUserInfoByUid(this.b)) == null) {
            return;
        }
        String strValueOf = String.valueOf(this.b);
        String str = UriConfig.JAVA_WEB_CDN_URL + "front/share/share.html?uid=" + strValueOf + "&roomType=" + this.c + "&lang=" + g6.a.a.a();
        String strC = e0.c(R.string.invite_into_live_room, new Object[]{cacheUserInfoByUid.getNick()});
        ShareInfo shareInfo = new ShareInfo();
        shareInfo.text = strC;
        shareInfo.linkUrl = str;
        shareInfo.targetUid = strValueOf;
        ShareDialog shareDialogI6 = ShareDialog.i6(false, shareInfo);
        shareDialogI6.X5(this);
        showDialogFragment((DialogFragment) shareDialogI6);
    }

    public void b8(long j) {
        UserInfoDialog userInfoDialogA6 = UserInfoDialog.A6(j);
        userInfoDialogA6.m6(this);
        showDialogFragment((DialogFragment) userInfoDialogA6);
    }

    @Override // j9.i
    public void c() {
        V7();
    }

    @Override // j9.i
    public void c2() {
        showDialogFragment((DialogFragment) RoomLevelRankRuleDialog.Q5());
    }

    @Override // n8.r
    public void c5() {
        Y7();
    }

    public void c8(long j, String str) {
        RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null) {
            return;
        }
        getMvpPresenter().I(j, str, roomInfoT.getRoomId());
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void checkImagesResult(String str, CheckImageInfo checkImageInfo) {
        if (checkImageInfo.getSuggestion() == 0) {
            IMNetEaseManager.get().sendImageMsg(str);
        } else if (StringUtils.isNotEmpty(checkImageInfo.getErrmsg())) {
            toast(checkImageInfo.getErrmsg());
        } else {
            toast(R.string.check_image_error);
        }
        getDialogManager().f();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return null;
    }

    @Override // z8.p0
    public void d(long j) {
        b8(j);
    }

    @Override // com.kiyo.mobile.room.dialog.q0
    public void d4(IMChatRoomMember iMChatRoomMember) {
        b8(Integer.parseInt(iMChatRoomMember.getAccount()));
    }

    @Override // n8.r
    public void e1() {
        RtcEngineManager.get().setRemoteMute(!RtcEngineManager.get().isRemoteMute());
        A7();
    }

    @Override // com.kiyo.mobile.room.avroom.dialog.game.l
    public void e2() {
        N7();
    }

    @Override // r8.i
    public void e5() {
        if (F6() == null || !checkActivityValid()) {
            return;
        }
        F6().y(true);
    }

    public void e8() {
        IMNetEaseManager.get().subscribeChatRoomEventObservable(new ih.g() { // from class: e8.b
            public final void accept(Object obj) {
                this.a.v7((RoomEvent) obj);
            }
        }, this);
    }

    @Override // o9.o, o9.v
    public void f() {
        showDialogFragment(WebViewStatusDialog.S5(BaseUrl.getGameTurntableRankUrl()));
    }

    @Override // com.kiyo.mobile.room.avroom.dialog.game.l
    public void f1() {
        showDialogFragment((DialogFragment) PlantBeansDialog.c6());
    }

    public void f2(int i) {
        InputMsgView inputMsgViewB6 = B6();
        if (inputMsgViewB6 != null) {
            inputMsgViewB6.L(i);
        }
        MessageView messageViewH6 = H6();
        if (messageViewH6 != null) {
            messageViewH6.h(i);
        }
        GiftPagerSelector giftPagerSelectorZ6 = z6();
        if (giftPagerSelectorZ6 != null) {
            giftPagerSelectorZ6.e0(0);
        }
    }

    @Override // com.kiyo.mobile.room.dialog.n
    public void f4() {
        T7();
    }

    public void g(int i) {
    }

    @Override // z8.j0
    public void g1(String str) {
        FirebaseStatisticManager.onFirebaseEvent("room_message_delete");
        getMvpPresenter().O0(str);
    }

    @Override // z8.p0
    public void h(String str, String str2) {
        getMvpPresenter().V(String.valueOf(this.b), str, str2);
    }

    @Override // ca.m
    public void i3(String str) {
        int i;
        FirebaseStatisticManager.onFirebaseEvent("coin_rain_gift_banner_click");
        List<ActionDialogInfo> roomBannerViewData = s6().getRoomBannerViewData();
        if (roomBannerViewData != null && !roomBannerViewData.isEmpty()) {
            i = 0;
            while (true) {
                if (i >= roomBannerViewData.size()) {
                    i = -1;
                    break;
                } else if (((ActionDialogInfo) roomBannerViewData.get(i)).getSkipUrl().equals(str)) {
                    break;
                } else {
                    i++;
                }
            }
        } else {
            i = -1;
            break;
        }
        if (i == -1) {
            CommonWebViewActivity.start(this.mContext, str);
        } else {
            B(roomBannerViewData, i);
        }
    }

    public void initiate() {
        LogUtil.d("room_log ---> IM", "initiate -------- ");
        getMvpPresenter().P0(false);
        e8();
    }

    public void intercept(final long j, final int i) {
        LogUtil.d(((AbstractMvpFragment) this).TAG, "SkipRoomInterceptor --> roomUid : " + j + " ; roomType : " + i);
        getDialogManager().z(getString(R.string.sure_to_leave_room), true, new g.c() { // from class: e8.d
            public final void a() {
                this.a.W6(j, i);
            }
        });
    }

    @Override // j9.i
    public void j() {
        FirebaseStatisticManager.onFirebaseEvent("click_room_Progress_bar");
        X7();
    }

    @Override // j9.i
    public void j1(long j) {
        b8(j);
    }

    @Override // w8.a
    public void j4() {
        FirebaseStatisticManager.onFirebaseEvent("click_room_task");
        X7();
    }

    @Override // n8.r
    public void j5() {
        RoomPersonalChatDialog.J1(requireContext());
    }

    protected void j6() {
        LogUtil.i(((AbstractMvpFragment) this).TAG, "appOnBackground");
    }

    @Override // z8.p0
    public void k(ArrayList arrayList, int i) {
        MessageImagePreviewDialog messageImagePreviewDialogD6 = MessageImagePreviewDialog.d6(arrayList, i);
        messageImagePreviewDialogD6.Z5(new c());
        showDialogFragment((DialogFragment) messageImagePreviewDialogD6);
    }

    @Override // com.kiyo.mobile.room.avroom.dialog.game.l
    public void k0(String str, String str2, String str3, String str4) {
        if (F6() == null || !checkActivityValid()) {
            return;
        }
        long gameCocosRoomId = AvRoomDataManager.get().getGameCocosRoomId();
        if (gameCocosRoomId > 0) {
            F6().I(str, gameCocosRoomId, str2, str3, str4);
        }
    }

    @Override // com.kiyo.mobile.room.avroom.dialog.game.l
    public void k1(String str, String str2, String str3) {
        long gameCocosRoomId = AvRoomDataManager.get().getGameCocosRoomId();
        if (gameCocosRoomId > 0) {
            showDialogFragment(WebViewGameDialog.Q5(str, gameCocosRoomId, 0.0f, str2, str3));
        }
    }

    @Override // o9.v
    public void k2() {
        M6().setupTurntableFloatView(true);
        TurntableGameDialog turntableGameDialog = this.e;
        if (turntableGameDialog != null) {
            turntableGameDialog.dismiss();
        }
    }

    @Override // o9.o
    public void k3() {
        showDialogFragment(WebViewStatusDialog.S5(BaseUrl.getGameTurntableRuleUrl()));
    }

    protected void k6() {
        LogUtil.i(((AbstractMvpFragment) this).TAG, "appOnForeground");
    }

    @Override // z8.p0
    public void l(String str) {
        CommonWebViewActivity.start(this.mContext, str);
    }

    @Override // k9.j
    public void l4(String str, String str2) {
        getDialogManager().D();
        getMvpPresenter().M(str, str2, true);
    }

    @Override // r8.t
    public void l5() {
        if (F6() == null || E6() == null || !checkActivityValid()) {
            return;
        }
        E6().h(false, F6().getLuduGameIcon());
    }

    public void l6() {
        if (UIUtils.checkActivityValid(getActivity())) {
            RoomGameFuncDialog roomGameFuncDialogM6 = RoomGameFuncDialog.m6();
            List gameCocosConfigList = AvRoomDataManager.get().getGameCocosConfigList();
            if (gameCocosConfigList != null && !gameCocosConfigList.isEmpty()) {
                roomGameFuncDialogM6.o6(gameCocosConfigList);
            }
            roomGameFuncDialogM6.b6(this);
            showDialogFragment((DialogFragment) roomGameFuncDialogM6);
        }
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void m() {
        DialogFragment dialogFragment = this.a;
        if (dialogFragment == null || !dialogFragment.isAdded()) {
            return;
        }
        this.a.dismissAllowingStateLoss();
    }

    @Override // r8.t
    public void m1() {
        if (F6() == null || E6() == null || !checkActivityValid()) {
            return;
        }
        E6().h(F6().D(), F6().getLuduGameIcon());
    }

    @Override // q8.k
    public void m3(RoomMemberComeInfo roomMemberComeInfo) {
        try {
            A6().k(roomMemberComeInfo);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void m6() {
        final RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null) {
            return;
        }
        CommonSelectPopupDialog commonSelectPopupDialogB = BanSelectReasonDialog.h.b(new lc.a() { // from class: e8.o
            @Override // lc.a
            public final void a(String str, int i) {
                this.a.P6(roomInfoT, str, i);
            }
        });
        this.a = commonSelectPopupDialogB;
        showDialogFragment((DialogFragment) commonSelectPopupDialogB);
    }

    @Override // g9.a
    public void n4() {
        if (this.d == null || getMvpPresenter().T() == null || DemoCache.readIsHideRiskContent()) {
            return;
        }
        getMvpPresenter().l0(getMvpPresenter().T().getRoomId());
        K0(this.d);
    }

    @Override // n8.r
    public void n5() {
        if (!getMvpPresenter().s0()) {
            getMvpPresenter().X0(true);
        }
        if (AvRoomDataManager.get().isVideoLiveRoom() && AvRoomDataManager.get().isStaredPkState()) {
            toast(getString(R.string.current_in_pk_during_can_not_open_link));
        } else if (AvRoomDataManager.get().getBlockUpMicInfo() == null) {
            D7();
        } else {
            showDialogFragment((DialogFragment) BanBehaviorDialog.T5(true, AvRoomDataManager.get().getBlockUpMicInfo()));
        }
    }

    public void n6(final int i, final long j) {
        CommonSelectPopupDialog commonSelectPopupDialogC = BanSelectReasonDialog.h.c(new lc.a() { // from class: e8.p
            @Override // lc.a
            public final void a(String str, int i2) {
                this.a.R6(i, j, str, i2);
            }
        });
        this.a = commonSelectPopupDialogC;
        showDialogFragment((DialogFragment) commonSelectPopupDialogC);
    }

    @Override // ca.m
    public void o2() {
        getDialogManager().x(getString(R.string.honor_gift_hint), getString(R.string.honor_gift_next), getString(R.string.cancel), true, new g.c() { // from class: e8.e
            public final void a() {
                this.a.V6();
            }
        });
    }

    @Override // z8.l
    public void o3() {
        if (UIUtils.checkActivityValid(getActivity())) {
            if (AvRoomDataManager.get().isOnMic(CoreManager.getCore(IAuthCore.class).getCurrentUid()) || AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
                showDialogFragment((DialogFragment) DynamicFaceDialog.U5());
            } else {
                toast(getString(R.string.speak_must_on_mic_tip));
            }
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    public void onDestroy() {
        super.onDestroy();
        AvRoomDataManager.get().getDelayHandler().removeCallbacks(this.k);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    public void onFindViews() {
        r6();
    }

    public void onGameManagerGetConfig(GameCocosConfigInfo gameCocosConfigInfo) {
        AvRoomDataManager.get().setGameCocosConfig(gameCocosConfigInfo);
        com.tongdaxing.erban.libcommon.ext.b.m(y6(), (gameCocosConfigInfo == null || gameCocosConfigInfo.getGameList() == null || gameCocosConfigInfo.getGameList().isEmpty()) ? false : true);
    }

    @Override // com.kiyo.mobile.presenter.redpackage.IRedPackageView
    public void onGrabRoomLuckyBagAlreadyReceived() {
        p6();
        C6().K();
    }

    @Override // com.kiyo.mobile.presenter.redpackage.IRedPackageView
    public void onGrabRoomLuckyBagReset() {
        LuckyBagReceiveDialog luckyBagReceiveDialog = this.l;
        if (luckyBagReceiveDialog != null) {
            luckyBagReceiveDialog.V5();
        }
    }

    @Override // com.kiyo.mobile.presenter.redpackage.IRedPackageView
    public void onGrabRoomLuckyBagResult(int i) {
        p6();
        LuckyBagInfo luckyBagInfo = C6().getLuckyBagInfo();
        if (luckyBagInfo == null) {
            return;
        }
        showDialogFragment((DialogFragment) LuckyBagReceiveDetailDialog.R5(luckyBagInfo, i));
        C6().K();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        this.b = bundle.getLong("ROOM_UID", 0L);
        this.c = bundle.getInt("ROOM_TYPE", 0);
    }

    @Override // com.kiyo.mobile.presenter.redpackage.IRedPackageView
    public void onInitRoomLuckyBagResult(LuckyBagInfo luckyBagInfo) {
        C6().setupLuckyBagFloatView(luckyBagInfo);
    }

    public void onPause() {
        super.onPause();
        MessageView messageViewH6 = H6();
        if (messageViewH6 != null) {
            messageViewH6.n();
        }
    }

    @CoreEvent(coreClientClass = IPhotoCoreClient.class)
    public void onPhotoCancel(String str) {
    }

    @CoreEvent(coreClientClass = IPhotoCoreClient.class)
    public void onPhotoResult(String str, ArrayList<LocalMedia> arrayList) {
        if (str.equals(((AbstractMvpFragment) this).TAG)) {
            if (arrayList.isEmpty() || arrayList.size() == 0 || arrayList.get(0) == null) {
                toast(getString(R.string.picker_image_error));
                return;
            }
            LocalMedia localMedia = (LocalMedia) arrayList.get(0);
            String path = localMedia.getPath();
            String availablePath = localMedia.getAvailablePath();
            if (!availablePath.equals(localMedia.getPath())) {
                path = availablePath;
            } else if (StringUtils.isNotEmpty(localMedia.getRealPath())) {
                path = localMedia.getRealPath();
            }
            getDialogManager().D();
            CoreManager.getCore(IFileCore.class).upload(new File(path), (String) null, ((AbstractMvpFragment) this).TAG, 1);
        }
    }

    public void onResume() {
        super.onResume();
        AvRoomDataManager.get().setIntercept(false);
        MessageView messageViewH6 = H6();
        if (messageViewH6 != null) {
            messageViewH6.p();
        }
        if (this.j) {
            this.j = false;
        }
    }

    public void onSetListener() {
        B6().G(this);
        H6().g(this);
        x6().k(this);
        t6().m(this);
        D6().z(this);
        com.kiyo.mobile.room.avroom.other.r.f(getActivity(), this);
        C6().x(this);
        F6().x(this);
        E6().a(this);
        J6().m(this);
        M6().m(this);
        s6().Q(this);
        G6().k(this);
        u6().C(this);
        w6().E(this);
    }

    public void onStop() {
        super.onStop();
        AvRoomDataManager.get().setIntercept(true);
    }

    @CoreEvent(coreClientClass = IRoomCoreClient.class)
    public void onUpdateRoomGame() {
        if (AvRoomDataManager.get().getCurrentRoomInfo() != null) {
            o6();
        }
    }

    @CoreEvent(coreClientClass = IFileCoreClient.class)
    public void onUpload(String str, String str2, int i) {
        if (str.equals(((AbstractMvpFragment) this).TAG)) {
            if (StringUtils.isNotEmpty(str2)) {
                getMvpPresenter().checkImages(str2);
            } else {
                getDialogManager().f();
            }
        }
    }

    @CoreEvent(coreClientClass = IFileCoreClient.class)
    public void onUploadFail(String str, int i) {
        if (str.equals(((AbstractMvpFragment) this).TAG)) {
            toast(getString(R.string.upload_failed));
            getDialogManager().f();
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        AvRoomDataManager.get().getDelayHandler().post(this.k);
    }

    @Override // com.kiyo.mobile.room.avroom.widget.lucky.o0
    public void p3(String str) {
        A6().j(str);
    }

    @Override // o9.v
    public void p4() {
        if (getMvpPresenter().T() == null) {
            return;
        }
        getDialogManager().D();
        getMvpPresenter().a1(this.b, getMvpPresenter().T().getRoomId());
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void q2(int i, String str, int i2) {
        if (i == 200) {
            B6().setInputText("");
            B6().setFreeBarrages(i2);
        } else if (i != 2103 && i != 100702) {
            toast(str);
        } else {
            toast(str);
            showRechargeTipDialog();
        }
    }

    public void T6() {
        if (getMvpPresenter().T() == null) {
            return;
        }
        getDialogManager().D();
        getMvpPresenter().K(this.b, getMvpPresenter().T().getRoomId());
    }

    @Override // z8.l
    public void r1(boolean z, String str, AitBlock aitBlock) {
        if (!z) {
            getMvpPresenter().U0(str, aitBlock);
            B6().setInputText("");
            B6().H();
        } else if (aitBlock != null) {
            toast(getString(R.string.barrage_not_support_ait_msg));
            B6().H();
        } else {
            getMvpPresenter().R0(str);
            B6().J();
        }
    }

    @Override // d9.j
    public void r4(LuckyBagInfo luckyBagInfo) {
        if (!luckyBagInfo.isHadGrab()) {
            O7(luckyBagInfo);
            return;
        }
        RoomLuckyBagRecordActivity.w2(this.mContext, "" + luckyBagInfo.getLuckyBagsId(), luckyBagInfo.getBagType());
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void r5(String str, String str2, String str3) {
        MessageView messageViewH6 = H6();
        if (messageViewH6 != null) {
            messageViewH6.t(str, str2, str3);
        }
    }

    protected abstract void r6();

    protected abstract RoomBannerViewPager s6();

    public abstract boolean s7();

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void showLackOfCandyDialog() {
        showDialogFragment((DialogFragment) LackOfCandyDialog.N5());
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void showRechargeTipDialog() {
        WalletHalfScreenActivity.w2(this.mContext, false, true);
    }

    @Override // o8.f
    public void t0(String str) {
        FirebaseStatisticManager.onFirebaseEvent("coin_rain_banner_click");
        i3(str);
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void t1(LuckyPoundGiftInfo luckyPoundGiftInfo) {
        if (this.m == null) {
            this.m = new w7.b(this.mContext);
        }
        this.m.f(luckyPoundGiftInfo);
        if (this.m.isShowing() || !UIUtils.checkActivityValid(getActivity())) {
            return;
        }
        this.m.show();
    }

    @Override // n8.r
    public void t2() {
        M7();
    }

    protected abstract n8.q t6();

    public void t7(RoomInfo roomInfo) {
        this.i = true;
    }

    @Override // j9.q
    public void u3(int i) {
        if (i == 0) {
            M7();
            return;
        }
        if (i == 1) {
            a8();
        } else if (i == 2) {
            E7();
        } else {
            if (i != 3) {
                return;
            }
            D7();
        }
    }

    protected abstract CoinRainBannerView u6();

    public void u7(RoomInfo roomInfo) {
        if (roomInfo != null && roomInfo.getRoomId() != 0) {
            o6();
        }
        if (DemoCache.readIsHideRiskContent()) {
            CoreManager.getCore(IAuthCore.class).getUserClientConfigure();
        }
        C7(roomInfo);
        w7();
        CoreManager.getCore(IGiftCore.class).updateGiftInfo();
        t6().p();
        getMvpPresenter().D0();
        D6().setupLuckyPoundView(roomInfo);
        I6().a(this);
        y7("onRoomEnter");
        AvRoomDataManager.get().bindSkipRoomInterceptorDelegate(this);
        B7();
    }

    @Override // lc.n
    public void v4() {
        ShareToFriendsActivity.B1(this.mContext);
    }

    protected abstract CoinRainSuccessView v6();

    public void v7(RoomEvent roomEvent) {
        if (roomEvent == null || roomEvent.getEvent() == 0 || getMvpPresenter() == null) {
            return;
        }
        int event = roomEvent.getEvent();
        if (event == 4) {
            toast(R.string.kick_mic);
            return;
        }
        if (event == 5) {
            getDialogManager().u(getString(R.string.tip_tips), getString(R.string.embrace_on_mic), true, (g.d) null);
            RoomInfo roomInfoT = getMvpPresenter().T();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("do invite up mic -- micPosition : ");
            sb2.append(roomEvent.getMicPosition());
            sb2.append(" ; roomType : ");
            sb2.append(roomInfoT != null ? roomInfoT.getRoomType() : 0);
            sb2.append(" ; roomId : ");
            sb2.append(roomInfoT != null ? roomInfoT.getRoomId() : 0L);
            LogUtil.i("room_log ---> IM", sb2.toString());
            getMvpPresenter().J0(roomEvent.getMicPosition(), true);
            return;
        }
        if (event != 6) {
            if (event == 7) {
                z7(roomEvent.getMicPosition());
                y7("MIC_QUEUE_STATE_CHANGE");
                return;
            }
            if (event == 82) {
                getMvpPresenter().Y0(roomEvent.getUserExperienceUpdateInfo());
                CoreManager.getCore(IUserCore.class).updateCurrentUserInfo();
                return;
            }
            if (event == 83) {
                G7(roomEvent.getPublicChatSwitch() == 0);
                if (roomEvent.getPublicChatSwitch() == 1) {
                    B6().I();
                    return;
                }
                return;
            }
            if (event == 88) {
                k6();
                return;
            }
            if (event == 89) {
                j6();
                return;
            }
            if (event == 126) {
                if (roomEvent.getChatRoomMessage() == null || roomEvent.getChatRoomMessage().getAttachment() == null) {
                    return;
                }
                RoomTurntableAttachment attachment = roomEvent.getChatRoomMessage().getAttachment();
                if (attachment instanceof RoomTurntableAttachment) {
                    f8(attachment);
                    return;
                }
                return;
            }
            if (event == 127) {
                if (M6() == null || getMvpPresenter().T() == null || DemoCache.readIsHideRiskContent()) {
                    return;
                }
                getMvpPresenter().l0(getMvpPresenter().T().getRoomId());
                return;
            }
            switch (event) {
                case 9:
                    break;
                case 10:
                    C7(roomEvent.getRoomInfo());
                    break;
                case 11:
                case 12:
                    if (getMvpPresenter() != null && getMvpPresenter().isMyself(roomEvent.getAccount())) {
                        if (roomEvent.getEvent() == 11) {
                            toast(R.string.set_room_manager);
                        } else if (roomEvent.getEvent() == 12) {
                            toast(R.string.remove_room_manager);
                        }
                        z7(-2);
                        x7();
                        B7();
                        break;
                    }
                    break;
                default:
                    switch (event) {
                        case 34:
                            x6().m();
                            break;
                        case 41:
                            getMvpPresenter().G();
                            z7(-2);
                            y7("ROOM_RECONNECT");
                            if (DemoCache.readIsHideRiskContent()) {
                                CoreManager.getCore(IAuthCore.class).getUserClientConfigure();
                            }
                            if (AvRoomDataManager.get().getGameCocosConfig() == null) {
                                GameManager.doRequestGameConfig(this);
                                break;
                            } else if (M6() != null && getMvpPresenter().T() != null && AvRoomDataManager.get().hasTurnTableGame()) {
                                getMvpPresenter().l0(getMvpPresenter().T().getRoomId());
                                break;
                            }
                            break;
                        case 53:
                            if (getMvpPresenter().isMyself(roomEvent.getAccount())) {
                                toast(roomEvent.isBanSendMsg() ? R.string.you_have_been_muted : R.string.you_have_been_unbanned);
                                AvRoomDataManager.get().setBanSendMsg(roomEvent.isBanSendMsg());
                            }
                            break;
                        case 68:
                            getDialogManager().B(roomEvent.getReason_msg(), true, (g.d) null);
                            break;
                        case 72:
                            J7(roomEvent);
                            break;
                        case 96:
                            I7();
                            break;
                        case 102:
                            if (getMvpPresenter() != null) {
                                LogUtil.i("room_log ---> IM", "exit room -- RTC_FAIL_EXIT");
                                getMvpPresenter().Q(null);
                                finish();
                            }
                            break;
                        case 120:
                            showDialogFragment((DialogFragment) RoomContributeListDialog.l6(roomEvent.getRoomId(), roomEvent.getAccount()));
                            break;
                        case 130:
                            if (getMvpPresenter() != null) {
                                RoomCommonTipDialog roomCommonTipDialogR5 = RoomCommonTipDialog.R5(1);
                                roomCommonTipDialogR5.Q5(new b());
                                showDialogFragment((DialogFragment) roomCommonTipDialogR5);
                            }
                            break;
                        case 132:
                            BlockInfo blockInfo = roomEvent.getBlockInfo();
                            if (blockInfo != null && blockInfo.getBlockEndTimeStamp() > System.currentTimeMillis()) {
                                Z4(true, blockInfo, null);
                                break;
                            }
                            break;
                        case 137:
                            z7(-2);
                            y7("MIC_QUEUE_STATE_CHANGE_ALL");
                            break;
                        default:
                            switch (event) {
                                case 160:
                                    CoreManager.notifyClients(IRoomCoreClient.class, "onCoinRainStart", new Object[0]);
                                    v6().w();
                                    w6().L();
                                    break;
                                case 161:
                                    w6().H();
                                    CoinRainResultInfo coinRainResultInfo = (CoinRainResultInfo) com.blankj.utilcode.util.m.c(roomEvent.getJson(), CoinRainResultInfo.class);
                                    if (coinRainResultInfo != null) {
                                        if (coinRainResultInfo.getDivideGold() <= 0) {
                                            showDialogFragment((DialogFragment) CoinRainNonDialog.W5(coinRainResultInfo));
                                        } else {
                                            v6().x(coinRainResultInfo);
                                        }
                                    }
                                    break;
                                case 162:
                                    o6();
                                    break;
                                case 163:
                                    x7();
                                    break;
                            }
                            break;
                    }
                    break;
            }
            return;
        }
        Log.d("测试底部按钮", "上麦/下麦");
        x7();
        z7(-2);
    }

    @Override // ca.m
    public void w() {
    }

    @Override // com.kiyo.mobile.room.dialog.g0
    public void w1(long j, String str) {
        L7(j, str);
    }

    @Override // o9.v
    public void w2(int i) {
        if (getMvpPresenter().T() == null) {
            return;
        }
        getDialogManager().z(String.format(getString(R.string.turntable_join_tips), new Object[]{String.valueOf(i)}), true, new g.c() { // from class: e8.g
            public final void a() {
                this.a.X6();
            }
        });
    }

    protected abstract CoinRainView w6();

    protected void w7() {
    }

    @Override // o9.a0
    public void x0() {
        B3();
        getMvpPresenter().m0();
    }

    protected abstract ComingMsgView x6();

    public void x7() {
        t6().n();
        if (getMvpPresenter().t0()) {
            t6().s();
        } else {
            t6().r();
        }
        y7("refreshBottomView");
        A7();
    }

    @Override // n8.r
    public void y0() {
        E7();
    }

    @Override // com.kiyo.mobile.room.dialog.g0
    public void y1(String str, String str2) {
        FirebaseStatisticManager.onFirebaseEvent("label_game_click");
        showDialogFragment((DialogFragment) RoomGameLevelDialog.c6(str, str2));
    }

    @Override // com.kiyo.mobile.room.avroom.widget.lucky.o0
    public void y3(boolean z) {
        RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null) {
            return;
        }
        if (!z) {
            showDialogFragment(WebViewStatusDialog.S5(BaseUrl.getLuckyPoundHalfRuleUrl(roomInfoT.getUid(), roomInfoT.getRoomType())));
        } else {
            getDialogManager().D();
            getMvpPresenter().P();
        }
    }

    protected abstract View y6();

    public void y7(String str) {
        LogUtil.i("room_log ---> IM", "refreshMicBtnStatus : " + str);
        t6().q();
    }

    @Override // com.kiyo.mobile.room.dialog.g0
    public void z3(long j, String str) {
        c8(j, str);
    }

    protected abstract GiftPagerSelector z6();

    public void z7(int i) {
        I6().b(i);
    }
}