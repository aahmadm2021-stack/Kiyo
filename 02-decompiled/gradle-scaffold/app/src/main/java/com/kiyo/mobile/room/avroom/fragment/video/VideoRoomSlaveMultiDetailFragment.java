package com.kiyo.mobile.room.avroom.fragment.video;

import android.content.Context;
import android.content.res.Resources;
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
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog;
import com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity;
import com.kiyo.mobile.room.avroom.dialog.apply.InviteUpMicroWaitingDialog;
import com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyListDialog;
import com.kiyo.mobile.room.avroom.dialog.foreground.RoomMasterBackgroundDialog;
import com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment;
import com.kiyo.mobile.room.avroom.widget.bottom.VideoSlaveBottomView;
import com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog;
import com.kiyo.mobile.room.avroom.widget.dialog.RoomFunctionDialog;
import com.kiyo.mobile.room.avroom.widget.enter.ClearScreenPointView;
import com.kiyo.mobile.room.avroom.widget.game.LudoGameFloatView;
import com.kiyo.mobile.room.avroom.widget.link.MicroUserInfoView;
import com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView;
import com.kiyo.mobile.room.avroom.widget.micro.VideoMultiMicroView;
import com.kiyo.mobile.room.avroom.widget.online.VideoOnlineMembersView;
import com.kiyo.mobile.room.gift.widget.GiftPagerSelector;
import com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.databinding.FragmentVideoSlaveMultiRoomDetailBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.widget.dialog.CommonSelectPopupDialog;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.im.NotifyInfo;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionBean;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import e9.b;
import j9.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.t;
import m9.b;
import n9.a;
import r6.a0;
import r6.b0;
import r6.c0;
import r6.d0;
import r6.e0;
import r6.f0;
import r6.x;
import r6.y;
import r6.z;
import z4.b;

// Source file: SourceFile
@b("Lcom/kiyo/mobile/room/presenter/video/VideoRoomDetailPresenter;")
public class VideoRoomSlaveMultiDetailFragment extends com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment implements com.kiyo.mobile.room.avroom.dialog.apply.a {
    public static final com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment$a w;
    private com.juxiao.screen.a p;
    private int q;
    private int r;
    private boolean s;
    private com.tongdaxing.erban.databinding.FragmentVideoSlaveMultiRoomDetailBinding t;
    private com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyListDialog u;
    private com.kiyo.mobile.room.avroom.dialog.foreground.RoomMasterBackgroundDialog v;

    static {
        VideoRoomSlaveMultiDetailFragment$a v0 = new VideoRoomSlaveMultiDetailFragment$a(0);
        VideoRoomSlaveMultiDetailFragment.w = v0;
    }

    public VideoRoomSlaveMultiDetailFragment() {
        super();
    }

    private final void A7(int p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomQueueInfo v0 = ((VideoRoomDetailPresenter) v0).J(p0);
        AbstractMvpPresenter v1 = this.getMvpPresenter();
        if (v1 != 0) {
            if (v0 != 0) {
                if (v0.mRoomMicInfo != 0) {
                    if (v0.mChatRoomMember != 0) {
                    } else {
                        AbstractMvpPresenter v0 = this.getMvpPresenter();
                        RoomInfo v0 = ((VideoRoomDetailPresenter) v0).H();
                        AvRoomDataManager v1 = AvRoomDataManager.get();
                        boolean v1 = v1.isOwnerOnMic();
                        if (v1 != 0) {
                            ArrayList v1 = new ArrayList(1);
                            String v3 = this.getString(R.string.move_to_mic);
                            x v4 = new x(p0, v0, this);
                            a v2 = new a(v3, v4);
                            v1.add(v2);
                            i p0 = this.getDialogManager();
                            String v0 = this.getString(R.string.cancel);
                            p0.p(v1, v0);
                        } else {
                            if (v0 != 0) {
                                int v2 = v0.getRoomType();
                            } else {
                            }
                            if (v0 != 0) {
                                long v3 = v0.getRoomId();
                            } else {
                            }
                            StringBuilder v0 = new StringBuilder();
                            v0.append("do checkHasUpCurrentMicro -- micPosition : ");
                            v0.append(p0);
                            v0.append(" ; isInviteUpMic : false ; roomType : ");
                            v0.append(0);
                            v0.append(" ; roomId : ");
                            v0.append(0, v4);
                            String v0 = v0.toString();
                            LogUtil.i("room_log ---> IM", v0);
                            AbstractMvpPresenter v0 = this.getMvpPresenter();
                            ((VideoRoomDetailPresenter) v0).q0(p0, 0);
                        }
                    }
                }
            }
        }
    }

    private static final void B7(int p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1, com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment p2) {
        t.f(p2, "this$0");
        if (p1 != 0) {
            int v1 = p1.getRoomType();
        } else {
        }
        if (p1 != 0) {
            long v2 = p1.getRoomId();
        } else {
        }
        StringBuilder p1 = new StringBuilder();
        p1.append("do checkHasUpCurrentMicro -- micPosition : ");
        p1.append(p0);
        p1.append(" ; isInviteUpMic : false ; roomType : ");
        p1.append(0);
        p1.append(" ; roomId : ");
        p1.append(0, v3);
        String p1 = p1.toString();
        LogUtil.i("room_log ---> IM", p1);
        AbstractMvpPresenter p1 = p2.getMvpPresenter();
        ((VideoRoomDetailPresenter) p1).q0(p0, 0);
    }

    private final void C7() {
        if (this.u != 0) {
            t.c(this.u);
            this.u.u4(0);
            t.c(this.u);
            this.u.dismiss();
            this.u = 0;
        }
    }

    private final void D7() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoMyself();
        if (v0 != 0) {
        } else {
        }
        if (0 != 0) {
            if (v0.mChatRoomMember == 0) {
            } else {
                AbstractMvpPresenter v2 = this.getMvpPresenter();
                int v0 = v0.mRoomMicInfo.getPosition();
                ((VideoRoomDetailPresenter) v2).C(v0, 0);
            }
        }
    }

    private final android.view.View[] E7() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.bottomView, "bottomView");
        new View[][11][0] = 0.bottomView;
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.mivInfo, "mivInfo");
        new View[][11][1] = 0.mivInfo;
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.onlineView, "onlineView");
        new View[][11][2] = 0.onlineView;
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.tvContributeNum, "tvContributeNum");
        new View[][11][3] = 0.tvContributeNum;
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.icRoomBanner, "icRoomBanner");
        new View[][11][4] = 0.icRoomBanner;
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.messageView, "messageView");
        new View[][11][5] = 0.messageView;
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.tvHour, "tvHour");
        new View[][11][6] = 0.tvHour;
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.clearScreenView, "clearScreenView");
        new View[][11][7] = 0.clearScreenView;
        if (this.t == 0) {
            t.x("mBinding");
        } else {
        }
        t.e(this.t.ivMission, "ivMission");
        new View[][11][8] = this.t.ivMission;
        LuckyPoundView v2 = this.Z4();
        new View[][11][9] = v2;
        LudoGameFloatView v2 = this.a5();
        new View[][11][10] = v2;
        return new View[][11];
    }

    private final void F7() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((VideoRoomDetailPresenter) v0).H();
        if (v0 == 0) {
            return;
        }
        i v1 = this.getDialogManager();
        String v2 = this.getString(R.string.official_kick_out_anchor_tip);
        e0 v3 = new e0(this, v0);
        v1.x(v2, 1, v3);
    }

    private static final void G7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
        t.f(p0, "this$0");
        t.f(p1, "$roomInfo");
        i v0 = p0.getDialogManager();
        v0.y();
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        long v0 = p1.getRoomId();
        ((VideoRoomDetailPresenter) p0).a1(v0, v1);
    }

    private final void H7(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        NotifyInfo p0 = p0.getNotifyInfo();
        t.c(p0);
        InviteUpMicroWaitingDialog p0 = InviteUpMicroWaitingDialog.h.a(p0);
        p0.f4(this);
        this.showDialogFragment(p0);
    }

    private final void I7() {
        if (this.u != 0) {
            t.c(this.u);
            boolean v0 = this.u.isVisible();
            if (v0 != 0) {
                t.c(this.u);
                this.u.v4();
            }
        }
    }

    private final void J7(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        Object v0 = b.a("multi_room_guest_tip", Boolean.FALSE);
        t.d(v0, "null cannot be cast to non-null type kotlin.Boolean");
        boolean v0 = ((Boolean) v0).booleanValue();
        if (v0 == 0) {
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            t.c(v0);
            String v1 = p0.getAccount();
            boolean v0 = ((VideoRoomDetailPresenter) v0).isMyself(v1);
            if (v0 != 0) {
                boolean p0 = p0.getSwitchMicroPosState();
                if (p0 != 0) {
                } else {
                    AbstractMvpPresenter p0 = this.getMvpPresenter();
                    t.c(p0);
                    boolean p0 = ((VideoRoomDetailPresenter) p0).X0();
                    if (p0 != 0) {
                        return;
                    }
                    i p0 = this.getDialogManager();
                    String v0 = this.getString(R.string.tip_tips);
                    String v1 = this.getString(R.string.multi_guest_up_micro_tips);
                    d0 v2 = new d0();
                    p0.s(v0, v1, 0, v2);
                }
            }
        }
    }

    private static final void K7() {
        b.b("multi_room_guest_tip", Boolean.TRUE);
    }

    private static final void L7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment p0) {
        t.f(p0, "this$0");
        p0.S7();
    }

    private static final void M7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment p0) {
        t.f(p0, "this$0");
        p0.F7();
    }

    private static final void N7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment p0) {
        t.f(p0, "this$0");
        p0.y7();
    }

    private static final void O7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment p0) {
        t.f(p0, "this$0");
        LogUtil.i("room_log ---> IM", "exit room -- showExitTipDialog");
        AbstractMvpPresenter v0 = p0.getMvpPresenter();
        ((VideoRoomDetailPresenter) v0).E(0);
        p0.finish();
    }

    private final void P7() {
        this.C7();
        MultiMicroApplyListDialog v0 = MultiMicroApplyListDialog.q.a();
        this.u = v0;
        t.c(v0);
        c0 v1 = new c0(this);
        v0.u4(v1);
        this.showDialogFragment(this.u);
    }

    private static final void Q7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment p0) {
        t.f(p0, "this$0");
        p0.C7();
    }

    private final void S7() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((VideoRoomDetailPresenter) v0).H();
        if (v0 == 0) {
            return;
        }
        i v1 = this.getDialogManager();
        String v2 = this.getString(R.string.outer_warn_anchor);
        f0 v3 = new f0(this, v0);
        v1.x(v2, 1, v3);
    }

    private static final void T7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
        t.f(p0, "this$0");
        t.f(p1, "$roomInfo");
        i v0 = p0.getDialogManager();
        v0.y();
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        long v0 = p1.getRoomId();
        ((VideoRoomDetailPresenter) p0).r1(v0, v1);
    }

    public static void m7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
        VideoRoomSlaveMultiDetailFragment.T7(p0, p1);
    }

    public static void n7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
        VideoRoomSlaveMultiDetailFragment.G7(p0, p1);
    }

    public static void o7(int p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1, com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment p2) {
        VideoRoomSlaveMultiDetailFragment.B7(p0, p1, p2);
    }

    public static void p7() {
        VideoRoomSlaveMultiDetailFragment.K7();
    }

    public static void q7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment p0) {
        VideoRoomSlaveMultiDetailFragment.L7(p0);
    }

    public static void r7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment p0) {
        VideoRoomSlaveMultiDetailFragment.O7(p0);
    }

    public static void s7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment p0) {
        VideoRoomSlaveMultiDetailFragment.Q7(p0);
    }

    public static void t7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment p0) {
        VideoRoomSlaveMultiDetailFragment.M7(p0);
    }

    public static void u7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment p0) {
        VideoRoomSlaveMultiDetailFragment.N7(p0);
    }

    public static final com.tongdaxing.erban.databinding.FragmentVideoSlaveMultiRoomDetailBinding v7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment p0) {
        return p0.t;
    }

    public static final int w7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment p0) {
        return p0.r;
    }

    public static final int x7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment p0) {
        return p0.q;
    }

    private final void y7() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((VideoRoomDetailPresenter) v0).H();
        if (v0 == 0) {
            return;
        }
        VideoRoomSlaveMultiDetailFragment$b v2 = new VideoRoomSlaveMultiDetailFragment$b(this, v0);
        BottomSheetDialogFragment v0 = CommonSelectPopupDialog.h.a(v2);
        this.c = v0;
        this.showDialogFragment(v0);
    }

    private final void z7(com.tongdaxing.xchat_core.bean.room.RoomFunctionBean p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((VideoRoomDetailPresenter) v0).H();
        if (v0 != 0) {
            IMNetEaseManager v0 = IMNetEaseManager.get();
            boolean v0 = v0.isImRoomConnection();
            if (v0 == 0) {
            } else {
                AvRoomDataManager v0 = AvRoomDataManager.get();
                RoomQueueInfo v0 = v0.getRoomQueueMemberInfoMyself();
                if (v0 != 0) {
                } else {
                }
                if (0 != 0) {
                    if (v0.mChatRoomMember == 0) {
                    } else {
                        int p0 = p0.getImgRes();
                        if (p0 == R.mipmap.ic_room_video_close) {
                        } else {
                        }
                        AbstractMvpPresenter v1 = this.getMvpPresenter();
                        int v0 = v0.mRoomMicInfo.getPosition();
                        ((VideoRoomDetailPresenter) v1).K0(0, v0);
                    }
                }
            }
        }
    }

    public void D6() {
        Context v1 = this.requireContext();
        t.e(v1, "requireContext(...)");
        RoomFunctionDialog v0 = new RoomFunctionDialog(v1);
        AvRoomDataManager v1 = AvRoomDataManager.get();
        boolean v1 = v1.isOwnerOnMic();
        if (v1 != 0) {
        } else {
        }
        v0.h(3);
        v0.b(this);
        v0.show();
        v0.f();
    }

    protected void I4() {
        this.I4();
        this.s = 1;
        if (this.t == 0) {
            t.x("mBinding");
        }
        0.microContainer.o();
        if (this.v != 0) {
            t.c(this.v);
            this.v.dismiss();
            this.v = 0;
        }
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoMyself();
        if (v0 != 0) {
        }
        if (v0.mRoomMicInfo != 0) {
            if (v0.mChatRoomMember == 0) {
            } else {
                RoomMasterBackgroundDialog v1 = RoomMasterBackgroundDialog.c.a();
                this.v = v1;
                this.showDialogFragment(v1);
                int v0 = v0.mRoomMicInfo.getPosition();
                AbstractMvpPresenter v1 = this.getMvpPresenter();
                ((VideoRoomDetailPresenter) v1).b1(0, v0);
            }
        }
    }

    protected void J4() {
        this.J4();
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoMyself();
        if (v0 != 0) {
        } else {
        }
        if (0 != 0) {
            if (v0.mChatRoomMember == 0) {
            } else {
                int v0 = v0.mRoomMicInfo.getPosition();
                AbstractMvpPresenter v1 = this.getMvpPresenter();
                ((VideoRoomDetailPresenter) v1).b1(1, v0);
            }
        }
    }

    public void M(com.tongdaxing.xchat_core.bean.room.pk.ContributeInfo p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        t.f(p0, "pkContributeInfo");
        this.l7(p1);
    }

    protected void Q4() {
        c v6 = new c();
        if (this.t == 0) {
            t.x("mBinding");
        }
        v6.g(0.rlScreenClear);
        if (this.t == 0) {
            t.x("mBinding");
        }
        int v3 = 0.rlScreenClear.getId();
        Context v0 = this.requireContext();
        int v5 = DisplayUtils.getStatusBarH(v0);
        v6.h(R.id.space_top, 3, v3, 3, v5);
        if (this.t == 0) {
            t.x("mBinding");
        } else {
        }
        v6.c(this.t.rlScreenClear);
    }

    protected com.kiyo.mobile.room.avroom.widget.room.RoomBannerViewPager R4() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.icRoomBanner, "icRoomBanner");
        return 0.icRoomBanner;
    }

    protected void R7() {
        LiveRoomFaceUnityDialog v0 = LiveRoomFaceUnityDialog.h.a();
        this.showDialogFragment(v0);
    }

    protected com.kiyo.mobile.room.avroom.widget.bottom.a S4() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.bottomView, "bottomView");
        return 0.bottomView;
    }

    protected com.kiyo.mobile.room.avroom.widget.enter.ComingMsgView T4() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.cmvMsg, "cmvMsg");
        return 0.cmvMsg;
    }

    protected android.view.View U4() {
        return 0;
    }

    protected com.juxiao.androidx.widget.DrawableTextView U6() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.tvHour, "tvHour");
        return 0.tvHour;
    }

    protected com.kiyo.mobile.room.gift.widget.GiftPagerSelector V4() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.giftSelector, "giftSelector");
        return 0.giftSelector;
    }

    protected com.kiyo.mobile.room.avroom.widget.link.MicroUserInfoView V6() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.mivInfo, "mivInfo");
        return 0.mivInfo;
    }

    protected com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView W4() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.giftView, "giftView");
        return 0.giftView;
    }

    protected com.kiyo.mobile.room.avroom.widget.online.VideoOnlineMembersView W6() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.onlineView, "onlineView");
        return 0.onlineView;
    }

    protected com.kiyo.mobile.room.avroom.widget.msg.InputMsgView X4() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.inputLayout, "inputLayout");
        return 0.inputLayout;
    }

    protected com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView Y4() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.luckyBag, "luckyBag");
        return 0.luckyBag;
    }

    protected com.juxiao.androidx.widget.DrawableTextView Y6() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.tvContributeNum, "tvContributeNum");
        return 0.tvContributeNum;
    }

    protected com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView Z4() {
        if (this.t == 0) {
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
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.ivClose, "ivClose");
        return 0.ivClose;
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
                        AbstractMvpPresenter p0 = this.getMvpPresenter();
                        IMChatRoomMember p1 = ((VideoRoomDetailPresenter) p0).Q();
                        t.c(p1);
                        p1.setDefaultInfo(1);
                    }
                }
                if (p1 != 0) {
                    if (v0.mRoomMicInfo == 0) {
                    } else {
                        AbstractMvpPresenter p0 = this.getMvpPresenter();
                        t.c(p0);
                        String v0 = p1.getAccount();
                        boolean p0 = ((VideoRoomDetailPresenter) p0).isMyself(v0);
                        if (p0 != 0) {
                            this.D6();
                        } else {
                            long p0 = p1.getLongAccount();
                            this.G6(p0, p1);
                        }
                    }
                }
            }
        }
    }

    protected com.kiyo.mobile.room.avroom.widget.game.LudoGameFloatView a5() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.ludoGame, "ludoGame");
        return 0.ludoGame;
    }

    protected com.tongdaxing.erban.libcommon.widget.image.RecycledImageView a7() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.ivMission, "ivMission");
        return 0.ivMission;
    }

    public void b3(int p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        t.c(v0);
        boolean v0 = ((VideoRoomDetailPresenter) v0).Y0();
        if (v0 != 0) {
            this.A7(p0);
        } else {
            AvRoomDataManager p0 = AvRoomDataManager.get();
            boolean p0 = p0.isOwnerOnMic();
            if (p0 != 0) {
                String p0 = this.getString(R.string.non_free_can_not_move_mic);
                this.toast(p0);
            } else {
                this.P7();
            }
        }
    }

    public com.kiyo.mobile.room.avroom.widget.game.LudoGameView b5() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.ludoView, "ludoView");
        return 0.ludoView;
    }

    public void b6(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        t.f(p0, "roomInfo");
        this.b6(p0);
        if (this.t == 0) {
            t.x("mBinding");
        }
        0.clearScreenView.o();
        if (this.t == 0) {
            t.x("mBinding");
        } else {
        }
        int p0 = p0.getSeats();
        this.t.microContainer.l(p0);
        this.p2();
    }

    protected com.kiyo.mobile.room.avroom.widget.msg.MessageView c5() {
        if (this.t == 0) {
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
                        if (v0 != 9) {
                            if (v0 != 41) {
                                if (v0 != 54) {
                                if (v0 != 109) {
                                if (v0 == 111) { /* -> :cond_3f */ }
                                if (v0 == 112) { /* -> :cond_33 */ }
                                String v0 = this.getString(R.string.room_owner_forbid_user_mic_tip);
                                this.toast(v0);
                                this.C7();
                                } else {
                                this.H7(p0);
                                boolean v0 = p0.isLianMicroAgree();
                                String v1 = p0.getReason_msg();
                                AvRoomDataManager v2 = AvRoomDataManager.get();
                                v2.setApplyMicroInMultiVideoRoom(v0);
                                if (v0 != 0) { /* -> :cond_5d */ }
                                this.I7();
                                this.p2();
                                this.toast(v1);
                                AvRoomDataManager v0 = AvRoomDataManager.get();
                                RoomQueueInfo v0 = v0.getRoomQueueMemberInfoMyself();
                                if (v0 == 0) { /* -> :cond_71 */ }
                                if (0 == 0) { /* -> :cond_78 */ }
                                if (v0.mChatRoomMember != 0) { /* -> :cond_c9 */ }
                                AvRoomDataManager v0 = AvRoomDataManager.get();
                                v0.setApplyMicroInMultiVideoRoom(v2);
                                AvRoomDataManager v0 = AvRoomDataManager.get();
                                String v1 = p0.getAccount();
                                boolean v0 = v0.isOwner(v1);
                                if (v0 == 0) { /* -> :cond_91 */ }
                                this.C7();
                                this.J7(p0);
                                AvRoomDataManager v0 = AvRoomDataManager.get();
                                String v1 = p0.getAccount();
                                boolean v0 = v0.isOwner(v1);
                                if (v0 == 0) { /* -> :cond_c9 */ }
                                AvRoomDataManager v0 = AvRoomDataManager.get();
                                v0.setApplyMicroInMultiVideoRoom(v2);
                                this.I7();
                                LogUtil.i(this.TAG, "KICK_OUT_ROOM");
                                String v0 = p0.getReason_msg();
                                boolean v0 = StringUtils.isNotEmpty(v0);
                                if (v0 == 0) { /* -> :cond_c6 */ }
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
        FragmentVideoSlaveMultiRoomDetailBinding p0 = FragmentVideoSlaveMultiRoomDetailBinding.inflate(p0, p1, 0);
        t.e(p0, "inflate(...)");
        this.t = p0;
        if (p0 == 0) {
            t.x("mBinding");
        }
        ConstraintRootView p0 = 0.getRoot();
        t.e(p0, "getRoot(...)");
        return p0;
    }

    protected com.kiyo.mobile.room.avroom.widget.micro.m d5() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.microContainer, "microContainer");
        return 0.microContainer;
    }

    protected com.kiyo.mobile.room.avroom.widget.level.RoomLevelTaskFloatView e5() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        return 0.roomLevelTask;
    }

    public void f3(com.tongdaxing.xchat_core.bean.im.NotifyInfo p0) {
        t.f(p0, "notifyInfo");
        AvRoomDataManager p0 = AvRoomDataManager.get();
        int p0 = p0.findMultiMicroFreePosition();
        if (p0 == -2147483648) {
            String p0 = this.getString(R.string.no_empty_mic);
            this.toast(p0);
            return;
        }
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((VideoRoomDetailPresenter) v0).H();
        if (v0 != 0) {
            int v1 = v0.getRoomType();
        } else {
        }
        if (v0 != 0) {
            long v2 = v0.getRoomId();
        } else {
        }
        StringBuilder v0 = new StringBuilder();
        v0.append("do InviteUpMicroWaiting -- freePosition : ");
        v0.append(p0);
        v0.append(" ; isInviteUpMic : true ; roomType : ");
        v0.append(0);
        v0.append(" ; roomId : ");
        v0.append(0, v3);
        String v0 = v0.toString();
        LogUtil.i("room_log ---> IM", v0);
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((VideoRoomDetailPresenter) v0).q0(p0, 1);
    }

    protected com.kiyo.mobile.room.avroom.widget.room.RoomMissionUpdateView f5() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.roomMissionView, "roomMissionView");
        return 0.roomMissionView;
    }

    protected com.kiyo.mobile.room.avroom.widget.turntable.TurntableFloatView g5() {
        if (this.t == 0) {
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
        this.q = v0;
        Resources v0 = this.getResources();
        DisplayMetrics v0 = v0.getDisplayMetrics();
        this.r = v0.widthPixels;
        Context v1 = this.requireContext();
        t.e(v1, "requireContext(...)");
        if (this.t == 0) {
            t.x("mBinding");
        }
        a v0 = new a(v1, 0.rlScreenClear);
        this.p = v0;
        t.c(v0);
        v0.i(1);
        t.c(this.p);
        View[] v1 = this.E7();
        Object[] v1 = Arrays.copyOf(v1, v1.length);
        this.p.c(((View[]) v1));
        t.c(this.p);
        VideoRoomSlaveMultiDetailFragment$c v1 = new VideoRoomSlaveMultiDetailFragment$c(this);
        this.p.h(v1);
    }

    protected void j6() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getRoomInfo();
        if (v0 == 0) {
            return;
        }
        boolean v0 = v0.isFreeMicroState();
        if (v0 != 0) {
            AvRoomDataManager v0 = AvRoomDataManager.get();
            int v0 = v0.findMultiMicroFreePosition();
            if (v0 == -2147483648) {
                String v0 = this.getString(R.string.no_empty_mic);
                this.toast(v0);
            } else {
                String v0 = this.getString(R.string.current_free_mic_mode);
                this.toast(v0);
                this.P7();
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
                        LogUtil.i("room_log ---> IM", "exit room -- ROOM_QUIT");
                        AbstractMvpPresenter p0 = this.getMvpPresenter();
                        ((VideoRoomDetailPresenter) p0).E(0);
                        this.finish();
                    } else {
                        RoomFunctionEnum v1 = ((VideoRoomDetailPresenter) p0).getFunctionType();
                        if (RoomFunctionEnum.ROOM_PRIVATE_CHAT == v1) {
                            Context v0 = this.requireContext();
                            t.e(v0, "requireContext(...)");
                            RoomPersonalChatDialog.c.a(v0);
                        } else {
                            RoomFunctionEnum v0 = RoomPersonalChatDialog.c.getFunctionType();
                            if (v0 == RoomFunctionEnum.ROOM_REVERSAL) {
                                int p0 = RoomPersonalChatDialog.c.getImgRes();
                                if (p0 == R.mipmap.icon_room_reversal_close) {
                                return;
                                }
                                if (this.t == 0) {
                                t.x("mBinding");
                                } else {
                                }
                                this.t.microContainer.x();
                            } else {
                                RoomFunctionEnum v0 = this.t.microContainer.getFunctionType();
                                if (v0 == RoomFunctionEnum.ROOM_SOUND) {
                                AbstractMvpPresenter p0 = this.getMvpPresenter();
                                ((VideoRoomDetailPresenter) p0).C0();
                                if (this.t == 0) {
                                t.x("mBinding");
                                } else {
                                }
                                this.t.microContainer.u();
                                } else {
                                RoomFunctionEnum v1 = this.t.microContainer.getFunctionType();
                                if (RoomFunctionEnum.ROOM_VIDEO == v1) {
                                this.z7(this.t.microContainer);
                                } else {
                                RoomFunctionEnum v1 = this.t.microContainer.getFunctionType();
                                if (RoomFunctionEnum.ROOM_DOWN_MIC != v1) { /* -> :cond_c9 */ }
                                this.D7();
                                RoomFunctionEnum v1 = this.t.microContainer.getFunctionType();
                                if (RoomFunctionEnum.ROOM_BEAUTY != v1) { /* -> :cond_d5 */ }
                                this.R7();
                                RoomFunctionEnum p0 = this.t.microContainer.getFunctionType();
                                if (RoomFunctionEnum.ROOM_SETTING != p0) { /* -> :cond_ee */ }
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
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/room/attention/IRoomAttentionClient;")
    public final void onAttentionRoom(boolean p0) {
        MicroUserInfoView v0 = this.V6();
        v0.setAttention(p0);
    }

    public void onDestroyView() {
        if (this.p != 0) {
            t.c(this.p);
            this.p.d();
            this.p = 0;
        }
        this.C7();
        i v0 = this.getDialogManager();
        v0.e();
        this.v0();
        this.onDestroyView();
    }

    public void onResume() {
        this.onResume();
        if (this.s != 0) {
            if (this.t == 0) {
                t.x("mBinding");
            }
            0.microContainer.q();
        } else {
            this.s = 1;
        }
    }

    public void onSetListener() {
        this.onSetListener();
        if (this.t == 0) {
            t.x("mBinding");
        }
        VideoRoomSlaveMultiDetailFragment$d v1 = new VideoRoomSlaveMultiDetailFragment$d(this);
        0.icRoomSendGift.setOnClickListener(v1);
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
        if (this.t == 0) {
            t.x("mBinding");
        }
        0.bottomView.s();
    }

    public void r1(int p0) {
        AvRoomDataManager p0 = AvRoomDataManager.get();
        boolean p0 = p0.isOwnerOnMic();
        if (p0 != 0) {
        } else {
        }
        String p0 = this.getString(R.string.mic_has_locked);
        this.toast(p0);
    }

    protected void r6() {
        ArrayList v0 = new ArrayList();
        AbstractMvpPresenter v1 = this.getMvpPresenter();
        UserInfo v1 = ((VideoRoomDetailPresenter) v1).getCurrentUserInfo();
        if (v1 != 0) {
            boolean v1 = v1.isOuterTube();
            if (v1 != 0) {
                Context v1 = this.requireContext();
                int v1 = a.getColor(v1, R.color.color_D8281F);
                String v3 = this.getString(R.string.warn_anchor);
                y v4 = new y(this);
                a v2 = new a(v1, v3, v4);
                v0.add(v2);
                String v3 = this.getString(R.string.official_kick_out_anchor);
                z v4 = new z(this);
                a v2 = new a(v1, v3, v4);
                v0.add(v2);
                String v3 = this.getString(R.string.user_block);
                a0 v4 = new a0(this);
                a v2 = new a(v1, v3, v4);
                v0.add(v2);
            }
        }
        String v2 = this.getString(R.string.exit_the_room);
        b0 v3 = new b0(this);
        a v1 = new a(v2, v3);
        v0.add(v1);
        i v1 = this.getDialogManager();
        String v2 = this.getString(R.string.cancel);
        v1.q(v0, v2, 1);
    }

    protected void t6() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoByMicPosition(-1);
        if (v0 != 0) {
            if (v0.mRoomMicInfo != 0) {
                if (v0.mChatRoomMember == 0) {
                } else {
                    GiftPagerSelector v1 = this.V4();
                    t.c(v0.mChatRoomMember);
                    v1.setupView(v0.mChatRoomMember);
                    GiftPagerSelector v0 = this.V4();
                    v0.p(this);
                    GiftPagerSelector v0 = this.V4();
                    v0.L();
                }
            }
        }
    }

    // === Inner / Anonymous Class: VideoRoomSlaveMultiDetailFragment$a ===
    // Source file: SourceFile
    public final class VideoRoomSlaveMultiDetailFragment$a {
        private VideoRoomSlaveMultiDetailFragment$a() {
            super();
        }

        public VideoRoomSlaveMultiDetailFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }

    // === Inner / Anonymous Class: VideoRoomSlaveMultiDetailFragment$b ===
    // Source file: SourceFile
    public final class VideoRoomSlaveMultiDetailFragment$b implements com.tongdaxing.erban.libcommon.widget.dialog.CommonSelectPopupDialog$a {
        final com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment a;
        final com.tongdaxing.xchat_core.bean.room.RoomInfo b;

        VideoRoomSlaveMultiDetailFragment$b(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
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

    // === Inner / Anonymous Class: VideoRoomSlaveMultiDetailFragment$c ===
    // Source file: SourceFile
    public final class VideoRoomSlaveMultiDetailFragment$c implements com.juxiao.screen.b {
        final com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment a;

        VideoRoomSlaveMultiDetailFragment$c(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment p0) {
            this.a = p0;
            super();
        }

        public void a() {
            FragmentVideoSlaveMultiRoomDetailBinding v0 = VideoRoomSlaveMultiDetailFragment.v7(this.a);
            if (v0 == 0) {
                t.x("mBinding");
            }
            0.clearScreenView.m();
            AvRoomDataManager v0 = AvRoomDataManager.get();
            v0.setNotClearScreen(0);
            LogUtil.d("RelativeRootView", "onClearEnd");
            FragmentVideoSlaveMultiRoomDetailBinding v0 = VideoRoomSlaveMultiDetailFragment.v7(this.a);
            if (v0 == 0) {
                t.x("mBinding");
            }
            0.icRoomSendGift.setVisibility(0);
            FragmentVideoSlaveMultiRoomDetailBinding v0 = VideoRoomSlaveMultiDetailFragment.v7(this.a);
            if (v0 == 0) {
                t.x("mBinding");
            } else {
            }
            v0.icRoomSendGift.w();
        }

        public void b(int p0) {
            int v0 = VideoRoomSlaveMultiDetailFragment.w7(this.a);
            int v1 = VideoRoomSlaveMultiDetailFragment.x7(this.a);
            if (p0 >= ((v0 - v1) + -50)) {
            } else {
            }
            if (0 != 0) {
                FragmentVideoSlaveMultiRoomDetailBinding p0 = VideoRoomSlaveMultiDetailFragment.v7(this.a);
                if (p0 == 0) {
                    t.x("mBinding");
                }
                0.icRoomSendGift.setVisibility(0);
                FragmentVideoSlaveMultiRoomDetailBinding p0 = VideoRoomSlaveMultiDetailFragment.v7(this.a);
                if (p0 == 0) {
                    t.x("mBinding");
                } else {
                }
                p0.icRoomSendGift.w();
            } else {
                FragmentVideoSlaveMultiRoomDetailBinding p0 = VideoRoomSlaveMultiDetailFragment.v7(this.a);
                if (p0 == 0) {
                    t.x("mBinding");
                }
                p0.icRoomSendGift.setVisibility(8);
                FragmentVideoSlaveMultiRoomDetailBinding p0 = VideoRoomSlaveMultiDetailFragment.v7(this.a);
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
            LogUtil.d("RelativeRootView", "onRecovery");
        }

    }

    // === Inner / Anonymous Class: VideoRoomSlaveMultiDetailFragment$d ===
    // Source file: SourceFile
    public final class VideoRoomSlaveMultiDetailFragment$d extends j9.c {
        final com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment a;

        VideoRoomSlaveMultiDetailFragment$d(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            t.f(p0, "v");
            this.a.t6();
        }

    }
}
