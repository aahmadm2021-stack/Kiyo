package com.kiyo.mobile.room.avroom.fragment.video;

import android.content.Context;
import android.content.res.Resources;
import android.os.BaseBundle;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.constraintlayout.widget.c;
import androidx.core.content.a;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.juxiao.library_utils.DisplayUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.juxiao.screen.ConstraintRootView;
import com.juxiao.screen.a;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseDialogFragment;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog;
import com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity;
import com.kiyo.mobile.room.avroom.dialog.paid.SendFeeRoomGiftDialog;
import com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment;
import com.kiyo.mobile.room.avroom.widget.bottom.VideoSlaveBottomView;
import com.kiyo.mobile.room.avroom.widget.dialog.RoomFunctionDialog;
import com.kiyo.mobile.room.avroom.widget.enter.ClearScreenPointView;
import com.kiyo.mobile.room.avroom.widget.enter.EnterTransitionView;
import com.kiyo.mobile.room.avroom.widget.enter.LoadTransitionView;
import com.kiyo.mobile.room.avroom.widget.game.LudoGameFloatView;
import com.kiyo.mobile.room.avroom.widget.link.MicroUserInfoView;
import com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView;
import com.kiyo.mobile.room.avroom.widget.micro.VideoMicroView;
import com.kiyo.mobile.room.avroom.widget.online.VideoOnlineMembersView;
import com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView;
import com.kiyo.mobile.room.dialog.c;
import com.kiyo.mobile.room.gift.widget.GiftPagerSelector;
import com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity;
import com.kiyo.mobile.ui.wallet.activity.WalletActivity;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.databinding.FragmentVideoSlaveRoomDetailBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.widget.dialog.CommonSelectPopupDialog;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_core.bean.gift.IGiftCore;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionBean;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import e9.b;
import j9.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.t;
import n9.a;
import r6.r;
import r6.s;
import r6.t;
import r6.u;
import r6.v;
import r6.w;
import z4.b;

// Source file: SourceFile
@b("Lcom/kiyo/mobile/room/presenter/video/VideoRoomDetailPresenter;")
public class VideoRoomSlaveDetailFragment extends com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment implements com.kiyo.mobile.room.avroom.widget.micro.d0, m6.k {
    public static final com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment$a w;
    private com.kiyo.mobile.base.fragment.BaseDialogFragment p;
    private com.juxiao.screen.a q;
    private int r;
    private int s;
    private String t;
    private com.tongdaxing.erban.databinding.FragmentVideoSlaveRoomDetailBinding u;
    private final com.kiyo.mobile.room.dialog.c$a v;

    static {
        VideoRoomSlaveDetailFragment$a v0 = new VideoRoomSlaveDetailFragment$a(0);
        VideoRoomSlaveDetailFragment.w = v0;
    }

    public VideoRoomSlaveDetailFragment() {
        super();
        VideoRoomSlaveDetailFragment$d v0 = new VideoRoomSlaveDetailFragment$d(this);
        this.v = v0;
    }

    private static final void A7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
        t.f(p0, "this$0");
        t.f(p1, "$roomInfo");
        i v0 = p0.getDialogManager();
        v0.y();
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        long v0 = p1.getRoomId();
        ((VideoRoomDetailPresenter) p0).a1(v0, v1);
    }

    private final void B7(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        Bundle p0 = p0.getRenderBundle();
        t.e(p0, "getRenderBundle(...)");
        long v0 = p0.getLong("KEY_UID", 0, v2);
        int v2 = p0.getInt("KEY_FRAME_TYPE", 1);
        int p0 = p0.getInt("KEY_RENDER_RESOURCE", 1);
        AvRoomDataManager v3 = AvRoomDataManager.get();
        boolean v0 = v3.isRoomOwner(v0, 0);
        if (v0 != 0) {
            if (v2 == 2) {
                if (p0 != 2) {
                } else {
                    if (this.u == 0) {
                        t.x("mBinding");
                    }
                    0.enterTransitionView.setupEnterTransitionView(0);
                    if (this.u == 0) {
                        t.x("mBinding");
                    } else {
                    }
                    t.e(this.u.ltView, "ltView");
                    Context v2 = this.requireContext();
                    t.e(v2, "requireContext(...)");
                    LoadTransitionView.p(this.u.ltView, v2, 0, 0, 4, 0);
                }
            }
        }
    }

    private final void C7(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        UserInfo v0 = ((VideoRoomDetailPresenter) v0).getCurrentUserInfo();
        if (v0 != 0) {
            boolean v0 = v0.isOuterTube();
            if (v0 != 0) {
                return;
            }
        }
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
                boolean p0 = v0.isOpenFeeRoom();
                if (p0 != 0) {
                    AbstractMvpPresenter p0 = this.getMvpPresenter();
                    ((VideoRoomDetailPresenter) p0).M0(v0, v1);
                }
            }
        }
    }

    private static final void D7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment p0) {
        t.f(p0, "this$0");
        p0.I7();
    }

    private static final void E7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment p0) {
        t.f(p0, "this$0");
        p0.z7();
    }

    private static final void F7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment p0) {
        t.f(p0, "this$0");
        p0.w7();
    }

    private static final void G7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment p0) {
        t.f(p0, "this$0");
        LogUtil.i("room_log ---> IM", "Room guest exit room.");
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        ((VideoRoomDetailPresenter) p0).F();
    }

    private final void H7() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        Context v1 = this.requireContext();
        t.e(v1, "requireContext(...)");
        0.ltView.o(v1, 1, this.t);
    }

    private final void I7() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((VideoRoomDetailPresenter) v0).H();
        if (v0 == 0) {
            return;
        }
        i v1 = this.getDialogManager();
        String v2 = this.getString(R.string.outer_warn_anchor);
        v v3 = new v(this, v0);
        v1.x(v2, 1, v3);
    }

    private static final void J7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
        t.f(p0, "this$0");
        t.f(p1, "$roomInfo");
        i v0 = p0.getDialogManager();
        v0.y();
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        long v0 = p1.getRoomId();
        ((VideoRoomDetailPresenter) p0).r1(v0, v1);
    }

    public static void m7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment p0) {
        VideoRoomSlaveDetailFragment.F7(p0);
    }

    public static void n7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment p0) {
        VideoRoomSlaveDetailFragment.E7(p0);
    }

    public static void o7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment p0) {
        VideoRoomSlaveDetailFragment.D7(p0);
    }

    public static void p7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
        VideoRoomSlaveDetailFragment.A7(p0, p1);
    }

    public static void q7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment p0) {
        VideoRoomSlaveDetailFragment.G7(p0);
    }

    public static void r7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
        VideoRoomSlaveDetailFragment.J7(p0, p1);
    }

    public static final com.tongdaxing.erban.databinding.FragmentVideoSlaveRoomDetailBinding s7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment p0) {
        return p0.u;
    }

    public static final int t7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment p0) {
        return p0.s;
    }

    public static final int u7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment p0) {
        return p0.r;
    }

    public static final void v7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment p0) {
        p0.t6();
    }

    private final void w7() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((VideoRoomDetailPresenter) v0).H();
        if (v0 == 0) {
            return;
        }
        VideoRoomSlaveDetailFragment$b v2 = new VideoRoomSlaveDetailFragment$b(this, v0);
        BottomSheetDialogFragment v0 = CommonSelectPopupDialog.h.a(v2);
        this.c = v0;
        this.showDialogFragment(v0);
    }

    private final void x7(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        boolean v0 = ((VideoRoomDetailPresenter) v0).isOuterTube();
        StringBuilder v1 = new StringBuilder();
        v1.append("checkFeeRoomStatus --> outerTube : ");
        v1.append(v0);
        String v1 = v1.toString();
        LogUtil.i("room_log ---> IM", v1);
        boolean v1 = p0.isOpenFeeRoom();
        StringBuilder v3 = new StringBuilder();
        v3.append("checkFeeRoomStatus --> isOpenFeeRoom : ");
        v3.append(v1);
        String v1 = v3.toString();
        LogUtil.i("room_log ---> IM", v1);
        GiftInfo v1 = p0.getEnterRoomGift();
        if (v1 != 0) {
        } else {
        }
        StringBuilder v4 = new StringBuilder();
        v4.append("checkFeeRoomStatus --> enterRoomGiftInfo != null : ");
        v4.append(0);
        String v1 = v4.toString();
        LogUtil.i("room_log ---> IM", v1);
        AvRoomDataManager v1 = AvRoomDataManager.get();
        boolean v1 = v1.getPaidRoomTicketsState();
        StringBuilder v4 = new StringBuilder();
        v4.append("checkFeeRoomStatus --> getPaidRoomTicketsState : ");
        v4.append(v1);
        String v1 = v4.toString();
        LogUtil.i("room_log ---> IM", v1);
        if (v0 == 0) {
            boolean v0 = p0.isPaidRoomTicketState();
            if (v0 == 0) {
            } else {
                if (this.u == 0) {
                    t.x("mBinding");
                }
                Context v1 = this.requireContext();
                t.e(v1, "requireContext(...)");
                0.ltView.q(v1, 1);
                RtcEngineManager v0 = RtcEngineManager.get();
                v0.setRemoteMute(1);
                GiftInfo p0 = p0.getEnterRoomGift();
                int v1 = p0.getGiftId();
                String v2 = p0.getGiftUrl();
                t.e(v2, "getGiftUrl(...)");
                int p0 = p0.getGoldPrice();
                SendFeeRoomGiftDialog p0 = SendFeeRoomGiftDialog.n.a(v1, v2, p0);
                p0.b4(this);
                this.showDialogFragment(p0);
            }
        }
    }

    private final android.view.View[] y7() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.bottomView, "bottomView");
        new View[][10][0] = 0.bottomView;
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.mivInfo, "mivInfo");
        new View[][10][1] = 0.mivInfo;
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.onlineView, "onlineView");
        new View[][10][2] = 0.onlineView;
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.tvContributeNum, "tvContributeNum");
        new View[][10][3] = 0.tvContributeNum;
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.icRoomBanner, "icRoomBanner");
        new View[][10][4] = 0.icRoomBanner;
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.messageView, "messageView");
        new View[][10][5] = 0.messageView;
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.tvHour, "tvHour");
        new View[][10][6] = 0.tvHour;
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.clearScreenView, "clearScreenView");
        new View[][10][7] = 0.clearScreenView;
        if (this.u == 0) {
            t.x("mBinding");
        } else {
        }
        t.e(this.u.ivMission, "ivMission");
        new View[][10][8] = this.u.ivMission;
        LuckyPoundView v2 = this.Z4();
        new View[][10][9] = v2;
        return new View[][10];
    }

    private final void z7() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((VideoRoomDetailPresenter) v0).H();
        if (v0 == 0) {
            return;
        }
        i v1 = this.getDialogManager();
        String v2 = this.getString(R.string.official_kick_out_anchor_tip);
        w v3 = new w(this, v0);
        v1.x(v2, 1, v3);
    }

    public void C0() {
        i v0 = this.getDialogManager();
        String v1 = this.getString(R.string.no_money_tip);
        String v2 = this.getString(R.string.to_recharge);
        String v3 = this.getString(R.string.next_time);
        VideoRoomSlaveDetailFragment$f v4 = new VideoRoomSlaveDetailFragment$f(this);
        v0.u(v1, v2, v3, v4);
    }

    public void D6() {
        Context v1 = this.requireContext();
        t.e(v1, "requireContext(...)");
        RoomFunctionDialog v0 = new RoomFunctionDialog(v1);
        v0.h(3);
        v0.b(this);
        v0.show();
        v0.f();
    }

    public void P() {
        this.H7();
    }

    protected void Q4() {
        c v6 = new c();
        if (this.u == 0) {
            t.x("mBinding");
        }
        v6.g(0.rlScreenClear);
        if (this.u == 0) {
            t.x("mBinding");
        }
        int v3 = 0.rlScreenClear.getId();
        Context v0 = this.requireContext();
        int v5 = DisplayUtils.getStatusBarH(v0);
        v6.h(R.id.space_top, 3, v3, 3, v5);
        if (this.u == 0) {
            t.x("mBinding");
        } else {
        }
        v6.c(this.u.rlScreenClear);
    }

    protected com.kiyo.mobile.room.avroom.widget.room.RoomBannerViewPager R4() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.icRoomBanner, "icRoomBanner");
        return 0.icRoomBanner;
    }

    protected com.kiyo.mobile.room.avroom.widget.bottom.a S4() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.bottomView, "bottomView");
        return 0.bottomView;
    }

    protected com.kiyo.mobile.room.avroom.widget.enter.ComingMsgView T4() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.cmvMsg, "cmvMsg");
        return 0.cmvMsg;
    }

    protected android.view.View U4() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.icRoomYouxi, "icRoomYouxi");
        return 0.icRoomYouxi;
    }

    protected com.juxiao.androidx.widget.DrawableTextView U6() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.tvHour, "tvHour");
        return 0.tvHour;
    }

    protected com.kiyo.mobile.room.gift.widget.GiftPagerSelector V4() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.giftSelector, "giftSelector");
        return 0.giftSelector;
    }

    protected com.kiyo.mobile.room.avroom.widget.link.MicroUserInfoView V6() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.mivInfo, "mivInfo");
        return 0.mivInfo;
    }

    protected com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView W4() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.giftView, "giftView");
        return 0.giftView;
    }

    protected com.kiyo.mobile.room.avroom.widget.online.VideoOnlineMembersView W6() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.onlineView, "onlineView");
        return 0.onlineView;
    }

    protected com.kiyo.mobile.room.avroom.widget.msg.InputMsgView X4() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.inputLayout, "inputLayout");
        return 0.inputLayout;
    }

    protected com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView X6() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        return 0.pkPageInfo;
    }

    public void Y(String p0) {
        t.f(p0, "userId");
        if (this.u == 0) {
            t.x("mBinding");
        }
        0.enterTransitionView.setupEnterTransitionView(0);
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.ltView, "ltView");
        Context v4 = this.requireContext();
        t.e(v4, "requireContext(...)");
        LoadTransitionView.p(0.ltView, v4, 0, 0, 4, 0);
        if (this.u == 0) {
            t.x("mBinding");
        } else {
        }
        this.u.pkPageInfo.E(p0);
    }

    protected com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView Y4() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.luckyBag, "luckyBag");
        return 0.luckyBag;
    }

    protected com.juxiao.androidx.widget.DrawableTextView Y6() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.tvContributeNum, "tvContributeNum");
        return 0.tvContributeNum;
    }

    protected com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView Z4() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.luckyPound, "luckyPound");
        return 0.luckyPound;
    }

    public boolean Z5() {
        boolean v0 = this.isResumed();
        if (v0 != 0) {
            GiftPagerSelector v0 = this.V4();
            boolean v0 = v0.y();
            if (v0 != 0) {
                GiftPagerSelector v0 = this.V4();
                v0.u();
            } else {
                this.r6();
            }
        } else {
        }
        return 0;
    }

    protected com.tongdaxing.erban.libcommon.widget.image.RecycledImageView Z6() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.ivClose, "ivClose");
        return 0.ivClose;
    }

    protected com.kiyo.mobile.room.avroom.widget.game.LudoGameFloatView a5() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.ludoGame, "ludoGame");
        return 0.ludoGame;
    }

    protected com.tongdaxing.erban.libcommon.widget.image.RecycledImageView a7() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.ivMission, "ivMission");
        return 0.ivMission;
    }

    public void b0(int p0) {
        i v0 = this.getDialogManager();
        v0.y();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((VideoRoomDetailPresenter) v0).w0(p0, this.d, v2);
    }

    public com.kiyo.mobile.room.avroom.widget.game.LudoGameView b5() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.ludoView, "ludoView");
        return 0.ludoView;
    }

    public void b6(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        t.f(p0, "roomInfo");
        this.b6(p0);
        this.x7(p0);
        if (this.u == 0) {
            t.x("mBinding");
        }
        0.clearScreenView.o();
        this.p2();
        AvRoomDataManager p0 = AvRoomDataManager.get();
        boolean p0 = p0.isRoomOwnerBackground();
        if (p0 != 0) {
            if (this.u == 0) {
                t.x("mBinding");
            } else {
            }
            this.u.enterTransitionView.setupEnterTransitionView(0);
        }
    }

    protected com.kiyo.mobile.room.avroom.widget.msg.MessageView c5() {
        if (this.u == 0) {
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
            if (v0 != 2) {
                if (v0 != 4) {
                    if (v0 != 6) {
                        if (v0 != 41) {
                            if (v0 != 54) {
                                if (v0 != 66) {
                                if (v0 != 86) {
                                if (v0 == 101) { /* -> :cond_2f */ }
                                LogUtil.i("room_log ---> IM", "exit room -- AGORA_VIDEO_RENDER_ERROR");
                                String v0 = this.getString(R.string.loading_failed);
                                this.toast(v0);
                                AbstractMvpPresenter v0 = this.getMvpPresenter();
                                ((VideoRoomDetailPresenter) v0).F();
                                } else {
                                this.C7(p0);
                                this.B7(p0);
                                boolean v0 = p0.isLianMicroAgree();
                                String v1 = p0.getReason_msg();
                                AbstractMvpPresenter v3 = this.getMvpPresenter();
                                ((VideoRoomDetailPresenter) v3).l1(0);
                                AbstractMvpPresenter v2 = this.getMvpPresenter();
                                ((VideoRoomDetailPresenter) v2).m1(v0);
                                this.v0();
                                this.p2();
                                this.toast(v1);
                                AbstractMvpPresenter v0 = this.getMvpPresenter();
                                if (this.p == 0) { /* -> :cond_8a */ }
                                t.c(this.p);
                                boolean v1 = this.p.P3();
                                if (v1 == 0) { /* -> :cond_8a */ }
                                ((VideoRoomDetailPresenter) v0).P0(1);
                                AbstractMvpPresenter v0 = this.getMvpPresenter();
                                ((VideoRoomDetailPresenter) v0).l1(1);
                                String v0 = p0.getReason_msg();
                                this.toast(v0);
                                this.finish();
                                }
                                this.c6(p0);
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
        FragmentVideoSlaveRoomDetailBinding p0 = FragmentVideoSlaveRoomDetailBinding.inflate(p0, p1, 0);
        t.e(p0, "inflate(...)");
        this.u = p0;
        if (p0 == 0) {
            t.x("mBinding");
        }
        ConstraintRootView p0 = 0.getRoot();
        t.e(p0, "getRoot(...)");
        return p0;
    }

    public void d3() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        Context v1 = this.requireContext();
        t.e(v1, "requireContext(...)");
        0.ltView.q(v1, 0);
        RtcEngineManager v0 = RtcEngineManager.get();
        v0.setRemoteMute(0);
    }

    protected com.kiyo.mobile.room.avroom.widget.micro.m d5() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.microContainer, "microContainer");
        return 0.microContainer;
    }

    protected com.kiyo.mobile.room.avroom.widget.level.RoomLevelTaskFloatView e5() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        return 0.roomLevelTask;
    }

    protected com.kiyo.mobile.room.avroom.widget.room.RoomMissionUpdateView f5() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.roomMissionView, "roomMissionView");
        return 0.roomMissionView;
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/room/IRoomCoreClient;")
    public final void feeRoomRecharged(boolean p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((VideoRoomDetailPresenter) v0).H();
        if (v0 != 0) {
            boolean v1 = v0.isOpenFeeRoom();
            if (v1 != 0) {
                GiftInfo v1 = v0.getEnterRoomGift();
                if (v1 == 0) {
                } else {
                    GiftInfo v0 = v0.getEnterRoomGift();
                    if (p0 != 0) {
                        int v1 = v0.getGiftId();
                        String v2 = v0.getGiftUrl();
                        t.e(v2, "getGiftUrl(...)");
                        int v0 = v0.getGoldPrice();
                        SendFeeRoomGiftDialog p0 = SendFeeRoomGiftDialog.n.a(v1, v2, v0);
                        p0.b4(this);
                        this.showDialogFragment(p0);
                    } else {
                        this.C0();
                    }
                    return;
                }
            }
        }
        LogUtil.i("room_log ---> IM", "exit room -- feeRoomRecharged isRecharged");
        AbstractMvpPresenter p0 = this.getMvpPresenter();
        ((VideoRoomDetailPresenter) p0).F();
    }

    protected com.kiyo.mobile.room.avroom.widget.turntable.TurntableFloatView g5() {
        if (this.u == 0) {
            t.x("mBinding");
        }
        t.e(0.turntable, "turntable");
        return 0.turntable;
    }

    public int getRootLayoutId() {
        return -1;
    }

    public void initiate() {
        this.initiate();
        Context v0 = this.requireContext();
        int v0 = DisplayUtils.dip2px(v0, 1090519040);
        this.r = v0;
        Resources v0 = this.getResources();
        DisplayMetrics v0 = v0.getDisplayMetrics();
        this.s = v0.widthPixels;
        Context v1 = this.requireContext();
        t.e(v1, "requireContext(...)");
        if (this.u == 0) {
            t.x("mBinding");
        }
        a v0 = new a(v1, 0.rlScreenClear);
        this.q = v0;
        t.c(v0);
        v0.i(1);
        t.c(this.q);
        View[] v1 = this.y7();
        Object[] v1 = Arrays.copyOf(v1, v1.length);
        this.q.c(((View[]) v1));
        t.c(this.q);
        VideoRoomSlaveDetailFragment$c v1 = new VideoRoomSlaveDetailFragment$c(this);
        this.q.h(v1);
    }

    protected void j6() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((VideoRoomDetailPresenter) v0).P0(1);
    }

    public void l3(com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo p0) {
        t.f(p0, "statusInfo");
        this.v0();
        BaseDialogFragment p0 = c.a(p0, this.v);
        this.showDialog(p0);
        this.p = p0;
    }

    public void m0(int p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.isRoomOwnerBackground();
        if (v0 != 0) {
            return;
        }
        LogUtil.i("room_log ---> IM", "exit room -- onRtcRenderError。");
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.hasMemberInPk();
        AbstractMvpPresenter v1 = this.getMvpPresenter();
        ((VideoRoomDetailPresenter) v1).N0(v0);
        String v1 = this.getString(R.string.loading_failed);
        this.toast(v1);
        if (v0 != 0) {
            if (p0 == -1) {
                AbstractMvpPresenter p0 = this.getMvpPresenter();
                ((VideoRoomDetailPresenter) p0).F();
                AbstractMvpPresenter p0 = this.getMvpPresenter();
                ((VideoRoomDetailPresenter) p0).F();
            }
        }
    }

    public void n(com.tongdaxing.xchat_core.bean.room.RoomFunctionBean p0) {
        t.f(p0, "bean");
        RoomFunctionEnum v0 = p0.getFunctionType();
        if (v0 == RoomFunctionEnum.ROOM_REPORT) {
            this.x6(2, this.d, RoomFunctionEnum.ROOM_REPORT);
        } else {
            RoomFunctionEnum v0 = 2.getFunctionType();
            if (v0 == RoomFunctionEnum.ROOM_FEEDBACK) {
                Context v0 = this.requireContext();
                t.e(v0, "requireContext(...)");
                FeedbackActivity.b.a(v0);
            } else {
                RoomFunctionEnum v0 = FeedbackActivity.b.getFunctionType();
                if (v0 == RoomFunctionEnum.ROOM_SHARE) {
                    this.F6();
                } else {
                    RoomFunctionEnum v0 = FeedbackActivity.b.getFunctionType();
                    if (v0 == RoomFunctionEnum.ROOM_QUIT) {
                        LogUtil.i("room_log ---> IM", "exit room -- VideoRoomSlaveDetailFragment ROOM_QUIT");
                        AbstractMvpPresenter p0 = this.getMvpPresenter();
                        ((VideoRoomDetailPresenter) p0).F();
                    } else {
                        RoomFunctionEnum v1 = ((VideoRoomDetailPresenter) p0).getFunctionType();
                        if (RoomFunctionEnum.ROOM_PRIVATE_CHAT == v1) {
                            Context v0 = this.requireContext();
                            t.e(v0, "requireContext(...)");
                            RoomPersonalChatDialog.c.a(v0);
                        } else {
                            RoomFunctionEnum p0 = RoomPersonalChatDialog.c.getFunctionType();
                            if (RoomFunctionEnum.ROOM_SETTING == p0) {
                                b.c("click_room_setting");
                                Context v0 = this.requireContext();
                                t.e(v0, "requireContext(...)");
                                RoomSettingsByAudienceActivity.c.a(v0);
                            }
                        }
                    }
                }
            }
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/room/attention/IRoomAttentionClient;")
    public final void onAttentionRoom(boolean p0) {
        MicroUserInfoView v0 = this.V6();
        v0.setAttention(p0);
    }

    public void onDestroyView() {
        if (this.q != 0) {
            t.c(this.q);
            this.q.d();
            this.q = 0;
        }
        i v0 = this.getDialogManager();
        v0.e();
        this.v0();
        this.onDestroyView();
    }

    public void onFindViews() {
        this.onFindViews();
        if (this.u == 0) {
            t.x("mBinding");
        }
        0.enterTransitionView.setupEnterTransitionView(1);
        this.H7();
    }

    protected void onInitArguments(android.os.Bundle p0) {
        this.onInitArguments(p0);
        if (p0 == 0) {
            return;
        }
        String p0 = p0.getString("ROOM_COVER");
        this.t = p0;
    }

    public void onSetListener() {
        this.onSetListener();
        if (this.u == 0) {
            t.x("mBinding");
        }
        0.microContainer.g(this);
        if (this.u == 0) {
            t.x("mBinding");
        } else {
        }
        VideoRoomSlaveDetailFragment$e v1 = new VideoRoomSlaveDetailFragment$e(this);
        this.u.icRoomSendGift.setOnClickListener(v1);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/room/IRoomCoreClient;")
    public final void onShowGiftSelector() {
        this.t6();
    }

    public void p2() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((VideoRoomDetailPresenter) v0).H();
        if (v0 == 0) {
            return;
        }
        if (this.u == 0) {
            t.x("mBinding");
        }
        0.bottomView.s();
    }

    protected void r6() {
        ArrayList v0 = new ArrayList();
        AbstractMvpPresenter v1 = this.getMvpPresenter();
        t.c(v1);
        boolean v1 = ((VideoRoomDetailPresenter) v1).isOuterTube();
        if (v1 != 0) {
            Context v1 = this.requireContext();
            int v1 = a.getColor(v1, R.color.color_D8281F);
            String v3 = this.getString(R.string.warn_anchor);
            r v4 = new r(this);
            a v2 = new a(v1, v3, v4);
            v0.add(v2);
            String v3 = this.getString(R.string.official_kick_out_anchor);
            s v4 = new s(this);
            a v2 = new a(v1, v3, v4);
            v0.add(v2);
            String v3 = this.getString(R.string.user_block);
            t v4 = new t(this);
            a v2 = new a(v1, v3, v4);
            v0.add(v2);
        }
        String v2 = this.getString(R.string.exit_the_room);
        u v3 = new u(this);
        a v1 = new a(v2, v3);
        v0.add(v1);
        i v1 = this.getDialogManager();
        String v2 = this.getString(R.string.cancel);
        v1.q(v0, v2, 1);
    }

    public void v(long p0, com.tongdaxing.xchat_core.bean.gift.GiftInfo p1) {
        t.f(p2, "enterRoomGift");
        if (this.u == 0) {
            t.x("mBinding");
        }
        Context p1 = this.requireContext();
        t.e(p1, "requireContext(...)");
        0.ltView.q(p1, 1);
        RtcEngineManager p0 = RtcEngineManager.get();
        p0.setRemoteMute(1);
        int p1 = p2.getGiftId();
        String v0 = p2.getGiftUrl();
        t.e(v0, "getGiftUrl(...)");
        int p2 = p2.getGoldPrice();
        SendFeeRoomGiftDialog p0 = SendFeeRoomGiftDialog.n.a(p1, v0, p2);
        p0.b4(this);
        this.showDialogFragment(p0);
    }

    public void v0() {
        if (this.p != 0) {
            t.c(this.p);
            this.p.dismiss();
            this.p = 0;
        }
    }

    public void y0() {
        LogUtil.i("room_log ---> IM", "exit room -- feeRoomRecharged onExitRoom");
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((VideoRoomDetailPresenter) v0).F();
    }

    // === Inner / Anonymous Class: VideoRoomSlaveDetailFragment$a ===
    // Source file: SourceFile
    public final class VideoRoomSlaveDetailFragment$a {
        private VideoRoomSlaveDetailFragment$a() {
            super();
        }

        public VideoRoomSlaveDetailFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment a(long p0, int p1, String p2) {
            Bundle v0 = new Bundle();
            VideoRoomSlaveDetailFragment v1 = new VideoRoomSlaveDetailFragment();
            v0.putLong("ROOM_UID", p0, p1);
            v0.putInt("ROOM_TYPE", p2);
            v0.putString("ROOM_COVER", p3);
            v1.setArguments(v0);
            return v1;
        }

    }

    // === Inner / Anonymous Class: VideoRoomSlaveDetailFragment$b ===
    // Source file: SourceFile
    public final class VideoRoomSlaveDetailFragment$b implements com.tongdaxing.erban.libcommon.widget.dialog.CommonSelectPopupDialog$a {
        final com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment a;
        final com.tongdaxing.xchat_core.bean.room.RoomInfo b;

        VideoRoomSlaveDetailFragment$b(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public void a(com.google.android.material.bottomsheet.BottomSheetDialogFragment p0, String p1) {
            t.f(p0, "dialog");
            t.f(p1, "type");
            i p0 = this.a.getDialogManager();
            p0.y();
            AbstractMvpPresenter p0 = this.a.getMvpPresenter();
            long v0 = this.b.getRoomId();
            ((VideoRoomDetailPresenter) p0).G0(v0, v1, p1);
        }

    }

    // === Inner / Anonymous Class: VideoRoomSlaveDetailFragment$c ===
    // Source file: SourceFile
    public final class VideoRoomSlaveDetailFragment$c implements com.juxiao.screen.b {
        final com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment a;

        VideoRoomSlaveDetailFragment$c(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment p0) {
            this.a = p0;
            super();
        }

        public void a() {
            FragmentVideoSlaveRoomDetailBinding v0 = VideoRoomSlaveDetailFragment.s7(this.a);
            if (v0 == 0) {
                t.x("mBinding");
            }
            0.clearScreenView.m();
            AvRoomDataManager v0 = AvRoomDataManager.get();
            v0.setNotClearScreen(0);
            FragmentVideoSlaveRoomDetailBinding v0 = VideoRoomSlaveDetailFragment.s7(this.a);
            if (v0 == 0) {
                t.x("mBinding");
            }
            0.icRoomSendGift.setVisibility(0);
            FragmentVideoSlaveRoomDetailBinding v0 = VideoRoomSlaveDetailFragment.s7(this.a);
            if (v0 == 0) {
                t.x("mBinding");
            } else {
            }
            v0.icRoomSendGift.w();
        }

        public void b(int p0) {
            int v0 = VideoRoomSlaveDetailFragment.t7(this.a);
            int v1 = VideoRoomSlaveDetailFragment.u7(this.a);
            if (p0 >= ((v0 - v1) + -50)) {
            } else {
            }
            if (0 != 0) {
                FragmentVideoSlaveRoomDetailBinding p0 = VideoRoomSlaveDetailFragment.s7(this.a);
                if (p0 == 0) {
                    t.x("mBinding");
                }
                0.icRoomSendGift.setVisibility(0);
                FragmentVideoSlaveRoomDetailBinding p0 = VideoRoomSlaveDetailFragment.s7(this.a);
                if (p0 == 0) {
                    t.x("mBinding");
                } else {
                }
                p0.icRoomSendGift.w();
            } else {
                FragmentVideoSlaveRoomDetailBinding p0 = VideoRoomSlaveDetailFragment.s7(this.a);
                if (p0 == 0) {
                    t.x("mBinding");
                }
                p0.icRoomSendGift.setVisibility(8);
                FragmentVideoSlaveRoomDetailBinding p0 = VideoRoomSlaveDetailFragment.s7(this.a);
                if (p0 == 0) {
                    t.x("mBinding");
                } else {
                }
                p0.icRoomSendGift.B();
            }
        }

        public boolean c() {
            GiftPagerSelector v0 = this.a.V4();
            boolean v0 = v0.y();
            if (v0 == 0) {
                LuckyPoundView v0 = this.a.Z4();
                boolean v0 = v0.A();
                if (v0 == 0) {
                    LudoGameFloatView v0 = this.a.a5();
                    boolean v0 = v0.d();
                    if (v0 == 0) {
                        VideoOnlineMembersView v0 = this.a.W6();
                        boolean v0 = v0.h();
                        if (v0 != 0) {
                        } else {
                        } else {
                        }
                        return 1;
                    }
                }
            }
        }

        public void d() {
            AvRoomDataManager v0 = AvRoomDataManager.get();
            v0.setNotClearScreen(1);
        }

    }

    // === Inner / Anonymous Class: VideoRoomSlaveDetailFragment$d ===
    // Source file: SourceFile
    public final class VideoRoomSlaveDetailFragment$d implements com.kiyo.mobile.room.dialog.c$a {
        final com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment a;

        VideoRoomSlaveDetailFragment$d(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment p0) {
            this.a = p0;
            super();
        }

        public void a() {
            i v0 = this.a.getDialogManager();
            v0.y();
            AbstractMvpPresenter v0 = this.a.getMvpPresenter();
            ((VideoRoomDetailPresenter) v0).F0(1);
        }

        public void b() {
            i v0 = this.a.getDialogManager();
            v0.y();
            AbstractMvpPresenter v0 = this.a.getMvpPresenter();
            ((VideoRoomDetailPresenter) v0).H0();
        }

        public void c() {
            i v0 = this.a.getDialogManager();
            v0.y();
            AbstractMvpPresenter v0 = this.a.getMvpPresenter();
            ((VideoRoomDetailPresenter) v0).F0(0);
        }

    }

    // === Inner / Anonymous Class: VideoRoomSlaveDetailFragment$e ===
    // Source file: SourceFile
    public final class VideoRoomSlaveDetailFragment$e extends j9.c {
        final com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment a;

        VideoRoomSlaveDetailFragment$e(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            t.f(p0, "v");
            VideoRoomSlaveDetailFragment.v7(this.a);
        }

    }

    // === Inner / Anonymous Class: VideoRoomSlaveDetailFragment$f ===
    // Source file: SourceFile
    public final class VideoRoomSlaveDetailFragment$f implements com.tongdaxing.erban.libcommon.widget.dialog.i$c {
        final com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment a;

        VideoRoomSlaveDetailFragment$f(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment p0) {
            this.a = p0;
            super();
        }

        public void a() {
            Context v1 = this.a.requireContext();
            t.e(v1, "requireContext(...)");
            WalletActivity.n.b(v1, 1);
        }

        public void onCancel() {
            AbstractMvpPresenter v0 = this.a.getMvpPresenter();
            ((VideoRoomDetailPresenter) v0).F();
        }

    }
}
