package com.kiyo.mobile.room.avroom.fragment.video;

import android.content.Context;
import android.os.BaseBundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import androidx.fragment.app.Fragment;
import com.juxiao.library_utils.DisplayUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.room.audio.widget.MusicPlayerView;
import com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog;
import com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyMasterDialog;
import com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog;
import com.kiyo.mobile.room.avroom.dialog.exit.VideoRoomMasterExitDialog;
import com.kiyo.mobile.room.avroom.dialog.foreground.RoomMasterBackgroundDialog;
import com.kiyo.mobile.room.avroom.dialog.multi.MultiUserInfoDialog;
import com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment;
import com.kiyo.mobile.room.avroom.other.ButtonItemFactory;
import com.kiyo.mobile.room.avroom.widget.bottom.VideoMasterBottomView;
import com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog;
import com.kiyo.mobile.room.avroom.widget.dialog.RoomFunctionDialog;
import com.kiyo.mobile.room.avroom.widget.micro.VideoMultiMicroView;
import com.kiyo.mobile.room.gift.widget.GiftPagerSelector;
import com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity;
import com.tongdaxing.erban.databinding.FragmentVideoMasterMultiRoomDetailBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionBean;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.util.util.JavaUtil;
import e9.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.t;
import n9.a;
import r6.o;
import r6.p;
import r6.q;

// Source file: SourceFile
@b("Lcom/kiyo/mobile/room/presenter/video/VideoRoomDetailPresenter;")
public final class VideoRoomMasterMultiDetailFragment extends com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment implements com.kiyo.mobile.room.avroom.dialog.apply.i, com.kiyo.mobile.room.avroom.dialog.apply.b, l6.a, g6.d {
    public static final com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterMultiDetailFragment$a t;
    private boolean p;
    private int q;
    private com.tongdaxing.erban.databinding.FragmentVideoMasterMultiRoomDetailBinding r;
    private com.kiyo.mobile.room.avroom.dialog.foreground.RoomMasterBackgroundDialog s;

    static {
        VideoRoomMasterMultiDetailFragment$a v0 = new VideoRoomMasterMultiDetailFragment$a(0);
        VideoRoomMasterMultiDetailFragment.t = v0;
    }

    public VideoRoomMasterMultiDetailFragment() {
        super();
        this.q = 4;
    }

    public static void m7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterMultiDetailFragment p0, int p1, boolean p2) {
        VideoRoomMasterMultiDetailFragment.s7(p0, p1, p2);
    }

    public static void n7(int p0, com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterMultiDetailFragment p1) {
        VideoRoomMasterMultiDetailFragment.u7(p0, p1);
    }

    public static void o7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterMultiDetailFragment p0, int p1, com.tongdaxing.xchat_core.bean.RoomQueueInfo p2) {
        VideoRoomMasterMultiDetailFragment.v7(p0, p1, p2);
    }

    private final void p7(com.tongdaxing.xchat_core.bean.room.RoomFunctionBean p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((VideoRoomDetailPresenter) v0).H();
        if (v0 != 0) {
            IMNetEaseManager v0 = IMNetEaseManager.get();
            boolean v0 = v0.isImRoomConnection();
            if (v0 != 0) {
                int p0 = p0.getImgRes();
                if (p0 == R.mipmap.ic_room_video_close) {
                } else {
                }
                AbstractMvpPresenter v0 = this.getMvpPresenter();
                ((VideoRoomDetailPresenter) v0).K0(0, -1);
            }
        }
    }

    private final void q7(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        boolean v0 = p0.isOpenFeeRoom();
        if (v0 != 0) {
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            ((VideoRoomDetailPresenter) v0).U0(p0);
        }
    }

    private final void r7(int p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        String v1 = p1.getAccount();
        long v1 = JavaUtil.str2long(v1);
        boolean v0 = v0.isOnMic(v1, v2);
        if (v0 != 0) {
            AvRoomDataManager v0 = AvRoomDataManager.get();
            RoomInfo v0 = v0.getRoomInfo();
            if (v0 == 0) {
                return;
            }
            IMNetEaseManager v1 = IMNetEaseManager.get();
            String p1 = p1.getAccount();
            long v3 = JavaUtil.str2long(p1);
            long v5 = v0.getRoomId();
            v1.kickMicroPhoneBySdk(p0, v3, v4, v5, v6);
        }
    }

    private static final void s7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterMultiDetailFragment p0, int p1, boolean p2) {
        t.f(p0, "this$0");
        i v0 = p0.getDialogManager();
        v0.y();
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        ((VideoRoomDetailPresenter) p0).J0(p1, p2);
    }

    private final void t7(int p0, boolean p1) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomQueueInfo v0 = ((VideoRoomDetailPresenter) v0).J(p0);
        if (v0 != 0) {
            AbstractMvpPresenter v1 = this.getMvpPresenter();
            if (v1 != 0) {
                if (p0 == -1) {
                } else {
                    if (p1 != 0) {
                    } else {
                    }
                    ArrayList v1 = new ArrayList(1);
                    if (p1 != 0) {
                        String v2 = this.getString(R.string.invite_text);
                        o v3 = new o(p0, this);
                        a p1 = new a(v2, v3);
                        v1.add(p1);
                    }
                    boolean p1 = v0.mRoomMicInfo.isMicLock();
                    p v2 = new p(this, p0, v0);
                    a p0 = ButtonItemFactory.u(p1, v2);
                    t.e(p0, "createMicroLockOrUnLockItem(...)");
                    v1.add(p0);
                    i p0 = this.getDialogManager();
                    String p1 = this.getString(R.string.cancel);
                    p0.p(v1, p1);
                }
            }
        }
    }

    private static final void u7(int p0, com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterMultiDetailFragment p1) {
        t.f(p1, "this$0");
        MultiMicroApplyMasterDialog p0 = MultiMicroApplyMasterDialog.h.a(1, p0);
        p0.b4(p1);
        p1.showDialogFragment(p0);
    }

    private static final void v7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterMultiDetailFragment p0, int p1, com.tongdaxing.xchat_core.bean.RoomQueueInfo p2) {
        t.f(p0, "this$0");
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        boolean p2 = p2.mRoomMicInfo.isMicLock();
        ((VideoRoomDetailPresenter) p0).n0(p1, (p2 ^ 1));
    }

    private final void w7(int p0) {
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
        v1.append("operatorMicroMuteState : microPosition : ");
        v1.append(p0);
        v1.append(" ; roomQueueInfo == null");
        String p0 = v1.toString();
        LogUtil.d(this.TAG, p0);
    }

    private final void x7() {
        MultiMicroApplyMasterDialog v0 = MultiMicroApplyMasterDialog$a.b(MultiMicroApplyMasterDialog.h, 0, 0, 3, 0);
        v0.b4(this);
        this.showDialogFragment(v0);
    }

    public void C1(int p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        t.f(p1, "imChatRoomMember");
        GiftPagerSelector p0 = this.V4();
        p0.setupView(p1);
        GiftPagerSelector p0 = this.V4();
        p0.p(this);
        GiftPagerSelector p0 = this.V4();
        p0.L();
    }

    public void D6() {
        Context v1 = this.requireContext();
        t.e(v1, "requireContext(...)");
        RoomFunctionDialog v0 = new RoomFunctionDialog(v1);
        v0.h(5);
        v0.b(this);
        v0.show();
        v0.f();
    }

    public void H0() {
        MultiMicroApplySettingsDialog v0 = MultiMicroApplySettingsDialog.h.a();
        v0.g4(this);
        this.showDialogFragment(v0);
    }

    public void I0(int p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        t.f(p1, "imChatRoomMember");
        this.r7(p0, p1);
    }

    protected void I4() {
        this.I4();
        this.p = 1;
        if (this.r == 0) {
            t.x("mBinding");
        }
        0.microContainer.o();
        if (this.s != 0) {
            t.c(this.s);
            this.s.dismiss();
            this.s = 0;
        }
        RoomMasterBackgroundDialog v0 = RoomMasterBackgroundDialog.c.a();
        this.s = v0;
        this.showDialogFragment(v0);
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((VideoRoomDetailPresenter) v0).b1(0, -1);
    }

    protected void J4() {
        this.J4();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((VideoRoomDetailPresenter) v0).b1(1, -1);
    }

    public void M(com.tongdaxing.xchat_core.bean.room.pk.ContributeInfo p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        t.f(p0, "pkContributeInfo");
        this.l7(p1);
    }

    public void O1(int p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        t.f(p1, "imChatRoomMember");
        this.w7(p0);
    }

    protected void Q4() {
        c v6 = new c();
        if (this.r == 0) {
            t.x("mBinding");
        }
        v6.g(0.clMasterRoot);
        if (this.r == 0) {
            t.x("mBinding");
        }
        int v3 = 0.clMasterRoot.getId();
        Context v0 = this.requireContext();
        int v5 = DisplayUtils.getStatusBarH(v0);
        v6.h(R.id.space_top, 3, v3, 3, v5);
        if (this.r == 0) {
            t.x("mBinding");
        } else {
        }
        v6.c(this.r.clMasterRoot);
    }

    protected com.kiyo.mobile.room.avroom.widget.room.RoomBannerViewPager R4() {
        if (this.r == 0) {
            t.x("mBinding");
        }
        t.e(0.icRoomBanner, "icRoomBanner");
        return 0.icRoomBanner;
    }

    protected com.kiyo.mobile.room.avroom.widget.bottom.a S4() {
        if (this.r == 0) {
            t.x("mBinding");
        }
        t.e(0.bottomView, "bottomView");
        return 0.bottomView;
    }

    protected com.kiyo.mobile.room.avroom.widget.enter.ComingMsgView T4() {
        if (this.r == 0) {
            t.x("mBinding");
        }
        t.e(0.cmvMsg, "cmvMsg");
        return 0.cmvMsg;
    }

    protected android.view.View U4() {
        return 0;
    }

    protected com.juxiao.androidx.widget.DrawableTextView U6() {
        if (this.r == 0) {
            t.x("mBinding");
        }
        t.e(0.tvHour, "tvHour");
        return 0.tvHour;
    }

    protected com.kiyo.mobile.room.gift.widget.GiftPagerSelector V4() {
        if (this.r == 0) {
            t.x("mBinding");
        }
        t.e(0.giftSelector, "giftSelector");
        return 0.giftSelector;
    }

    protected com.kiyo.mobile.room.avroom.widget.link.MicroUserInfoView V6() {
        if (this.r == 0) {
            t.x("mBinding");
        }
        t.e(0.mivInfo, "mivInfo");
        return 0.mivInfo;
    }

    protected com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView W4() {
        if (this.r == 0) {
            t.x("mBinding");
        }
        t.e(0.giftView, "giftView");
        return 0.giftView;
    }

    protected com.kiyo.mobile.room.avroom.widget.online.VideoOnlineMembersView W6() {
        if (this.r == 0) {
            t.x("mBinding");
        }
        t.e(0.onlineView, "onlineView");
        return 0.onlineView;
    }

    protected com.kiyo.mobile.room.avroom.widget.msg.InputMsgView X4() {
        if (this.r == 0) {
            t.x("mBinding");
        }
        t.e(0.inputLayout, "inputLayout");
        return 0.inputLayout;
    }

    protected com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView Y4() {
        if (this.r == 0) {
            t.x("mBinding");
        }
        t.e(0.luckyBag, "luckyBag");
        return 0.luckyBag;
    }

    protected com.juxiao.androidx.widget.DrawableTextView Y6() {
        if (this.r == 0) {
            t.x("mBinding");
        }
        t.e(0.tvContributeNum, "tvContributeNum");
        return 0.tvContributeNum;
    }

    protected com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView Z4() {
        if (this.r == 0) {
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

    public void a0(int p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((VideoRoomDetailPresenter) v0).H();
        if (v0 != 0) {
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            if (v0 == 0) {
            } else {
                AbstractMvpPresenter v0 = this.getMvpPresenter();
                RoomQueueInfo v0 = ((VideoRoomDetailPresenter) v0).J(p0);
                t.c(v0);
                if (p1 == 0) {
                    if (p0 == -1) {
                        AbstractMvpPresenter p1 = this.getMvpPresenter();
                        IMChatRoomMember p1 = ((VideoRoomDetailPresenter) p1).Q();
                        t.c(p1);
                        p1.setDefaultInfo(1);
                    }
                }
                if (p1 != 0) {
                    if (v0.mRoomMicInfo == 0) {
                    } else {
                        AbstractMvpPresenter v0 = this.getMvpPresenter();
                        String v1 = p1.getAccount();
                        boolean v0 = ((VideoRoomDetailPresenter) v0).isMyself(v1);
                        if (v0 != 0) {
                            this.D6();
                        } else {
                            MultiUserInfoDialog p0 = MultiUserInfoDialog.j.a(p0, p1);
                            p0.f4(this);
                            this.showDialogFragment(p0);
                        }
                    }
                }
            }
        }
    }

    public void a3(int p0, boolean p1, boolean p2) {
        if (p2 != 0) {
            i p2 = this.getDialogManager();
            Integer v1 = Integer.valueOf(p0);
            new Object[][1][0] = v1;
            String v0 = this.getString(R.string.changed_multi_seats_count_tips, new Object[][1]);
            q v1 = new q(this, p0, p1);
            p2.x(v0, 0, v1);
        } else {
            i p2 = this.getDialogManager();
            p2.y();
            AbstractMvpPresenter p2 = this.getMvpPresenter();
            ((VideoRoomDetailPresenter) p2).J0(p0, p1);
        }
    }

    protected com.kiyo.mobile.room.avroom.widget.game.LudoGameFloatView a5() {
        if (this.r == 0) {
            t.x("mBinding");
        }
        t.e(0.ludoGame, "ludoGame");
        return 0.ludoGame;
    }

    protected com.tongdaxing.erban.libcommon.widget.image.RecycledImageView a7() {
        if (this.r == 0) {
            t.x("mBinding");
        }
        t.e(0.ivMission, "ivMission");
        return 0.ivMission;
    }

    public void b3(int p0) {
        this.t7(p0, 1);
    }

    protected com.kiyo.mobile.room.avroom.widget.game.LudoGameView b5() {
        if (this.r == 0) {
            t.x("mBinding");
        }
        t.e(0.ludoView, "ludoView");
        return 0.ludoView;
    }

    public void b6(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        t.f(p0, "roomInfo");
        this.b6(p0);
        this.q7(p0);
        if (this.r == 0) {
            t.x("mBinding");
        }
        0.bottomView.s();
        this.p2();
        AbstractMvpPresenter p0 = this.getMvpPresenter();
        ((VideoRoomDetailPresenter) p0).S0();
    }

    protected com.kiyo.mobile.room.avroom.widget.msg.MessageView c5() {
        if (this.r == 0) {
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
            if (v0 != 6) {
                if (v0 != 41) {
                    if (v0 != 67) {
                        switch (v0) {
                            case 55: /* branch -> @0x1e */ break;
                            case 56: /* branch -> @0x1e */ break;
                            case 57: /* branch -> @0x1e */ break;
                        }
                        RoomMicroApplyInfo v0 = p0.getRoomMicroApplyInfo();
                        this.m(v0);
                    } else {
                        String v0 = p0.getRoomId();
                        String v1 = p0.getClientType();
                        AbstractMvpPresenter v2 = this.getMvpPresenter();
                        RoomInfo v2 = ((VideoRoomDetailPresenter) v2).H();
                        if (v2 != 0) {
                            t.c(v0);
                            long v3 = Long.parseLong(v0);
                            long v5 = v2.getRoomId();
                            if (Double.compare(v3, v5) == 0) {
                                t.c(v1);
                                int v0 = Integer.parseInt(v1);
                                if (v0 == 1) {
                                StringBuilder v2 = new StringBuilder();
                                v2.append("exit room -- CODE_FORCE_ON_LIVE clientType : ");
                                v2.append(v1);
                                String v1 = v2.toString();
                                LogUtil.i(this.TAG, v1);
                                AbstractMvpPresenter v0 = this.getMvpPresenter();
                                ((VideoRoomDetailPresenter) v0).E(0);
                                this.finish();
                                AbstractMvpPresenter v0 = this.getMvpPresenter();
                                ((VideoRoomDetailPresenter) v0).S0();
                                }
                            }
                        }
                    }
                    this.c6(p0);
                    return;
                }
            }
        }
    }

    public android.view.View createRootView(android.view.LayoutInflater p0, android.view.ViewGroup p1) {
        t.f(p0, "inflater");
        FragmentVideoMasterMultiRoomDetailBinding p0 = FragmentVideoMasterMultiRoomDetailBinding.inflate(p0, p1, 0);
        t.e(p0, "inflate(...)");
        this.r = p0;
        if (p0 == 0) {
            t.x("mBinding");
        }
        ConstraintLayout p0 = 0.getRoot();
        t.e(p0, "getRoot(...)");
        return p0;
    }

    protected com.kiyo.mobile.room.avroom.widget.micro.m d5() {
        if (this.r == 0) {
            t.x("mBinding");
        }
        t.e(0.microContainer, "microContainer");
        return 0.microContainer;
    }

    protected com.kiyo.mobile.room.avroom.widget.level.RoomLevelTaskFloatView e5() {
        if (this.r == 0) {
            t.x("mBinding");
        }
        return 0.roomLevelTask;
    }

    protected com.kiyo.mobile.room.avroom.widget.room.RoomMissionUpdateView f5() {
        if (this.r == 0) {
            t.x("mBinding");
        }
        t.e(0.roomMissionView, "roomMissionView");
        return 0.roomMissionView;
    }

    protected com.kiyo.mobile.room.avroom.widget.turntable.TurntableFloatView g5() {
        if (this.r == 0) {
            t.x("mBinding");
        }
        t.e(0.turntable, "turntable");
        return 0.turntable;
    }

    public int getRootLayoutId() {
        return -1;
    }

    public void h2() {
        LogUtil.i("room_log ---> IM", "exit room -- 用户主动退出房间。");
        this.S6();
    }

    protected void j6() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((VideoRoomDetailPresenter) v0).S0();
        this.x7();
    }

    public void k2(int p0, long p1) {
        this.G6(p1, p2);
    }

    public void m(com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo p0) {
        if (p0 == 0) {
            return;
        }
        if (this.r == 0) {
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
                AbstractMvpPresenter p0 = this.getMvpPresenter();
                ((VideoRoomDetailPresenter) p0).E(0);
                this.finish();
            } else {
                RoomFunctionEnum v0 = ((VideoRoomDetailPresenter) p0).getFunctionType();
                if (v0 == RoomFunctionEnum.ROOM_REVERSAL) {
                    int p0 = ((VideoRoomDetailPresenter) p0).getImgRes();
                    if (p0 == R.mipmap.icon_room_reversal_close) {
                        return;
                    }
                    if (this.r == 0) {
                        t.x("mBinding");
                    } else {
                    }
                    this.r.microContainer.x();
                } else {
                    RoomFunctionEnum v0 = this.r.microContainer.getFunctionType();
                    if (v0 == RoomFunctionEnum.ROOM_SOUND) {
                        AbstractMvpPresenter p0 = this.getMvpPresenter();
                        ((VideoRoomDetailPresenter) p0).C0();
                        if (this.r == 0) {
                            t.x("mBinding");
                        } else {
                        }
                        this.r.microContainer.u();
                    } else {
                        RoomFunctionEnum v1 = this.r.microContainer.getFunctionType();
                        if (RoomFunctionEnum.ROOM_SHARE == v1) {
                            this.F6();
                        } else {
                            RoomFunctionEnum v1 = this.r.microContainer.getFunctionType();
                            if (RoomFunctionEnum.ROOM_PRIVATE_CHAT == v1) {
                                Context v0 = this.requireContext();
                                t.e(v0, "requireContext(...)");
                                RoomPersonalChatDialog.c.a(v0);
                            } else {
                                RoomFunctionEnum v1 = RoomPersonalChatDialog.c.getFunctionType();
                                if (RoomFunctionEnum.ROOM_PLAY_MUSIC == v1) {
                                this.p = 0;
                                if (this.r == 0) {
                                t.x("mBinding");
                                } else {
                                }
                                this.r.musicPlay.s();
                                } else {
                                RoomFunctionEnum v1 = this.r.musicPlay.getFunctionType();
                                if (RoomFunctionEnum.ROOM_VIDEO == v1) {
                                this.p7(this.r.musicPlay);
                                } else {
                                RoomFunctionEnum p0 = this.r.musicPlay.getFunctionType();
                                if (RoomFunctionEnum.ROOM_BEAUTY != p0) { /* -> :cond_d1 */ }
                                this.y7();
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void onFindViews() {
        this.onFindViews();
        if (this.r == 0) {
            t.x("mBinding");
        }
        0.microContainer.l(this.q);
    }

    protected void onInitArguments(android.os.Bundle p0) {
        this.onInitArguments(p0);
        if (p0 == 0) {
            return;
        }
        int p0 = p0.getInt("ROOM_SEAT_COUNT", 4);
        this.q = p0;
    }

    public void onResume() {
        this.onResume();
        if (this.p != 0) {
            if (this.r == 0) {
                t.x("mBinding");
            }
            0.microContainer.q();
        } else {
            this.p = 1;
        }
        if (this.r == 0) {
            t.x("mBinding");
        } else {
        }
        this.r.musicPlay.u();
    }

    public void r1(int p0) {
        this.t7(p0, 0);
    }

    protected void r6() {
        VideoRoomMasterExitDialog v0 = VideoRoomMasterExitDialog.d.a();
        v0.d4(this);
        this.showDialogFragment(v0);
    }

    protected void y7() {
        LiveRoomFaceUnityDialog v0 = LiveRoomFaceUnityDialog.h.a();
        this.showDialogFragment(v0);
    }

    // === Inner / Anonymous Class: VideoRoomMasterMultiDetailFragment$a ===
    // Source file: SourceFile
    public final class VideoRoomMasterMultiDetailFragment$a {
        private VideoRoomMasterMultiDetailFragment$a() {
            super();
        }

        public VideoRoomMasterMultiDetailFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }
}
