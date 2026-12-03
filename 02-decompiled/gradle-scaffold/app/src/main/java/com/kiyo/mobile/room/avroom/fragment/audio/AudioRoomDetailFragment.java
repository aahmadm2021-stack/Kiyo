package com.kiyo.mobile.room.avroom.fragment.audio;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import androidx.core.content.a;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.room.audio.widget.MusicPlayerView;
import com.kiyo.mobile.room.avroom.activity.RoomFinishedActivity;
import com.kiyo.mobile.room.avroom.activity.RoomInviteActivity;
import com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog;
import com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity;
import com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity;
import com.kiyo.mobile.room.avroom.activity.RoomTopicActivity;
import com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment;
import com.kiyo.mobile.room.avroom.other.ButtonItemFactory;
import com.kiyo.mobile.room.avroom.widget.dialog.RoomFunctionDialog;
import com.kiyo.mobile.room.avroom.widget.dialog.RoomTopicDetailDialog;
import com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView;
import com.kiyo.mobile.room.avroom.widget.msg.InputMsgView;
import com.kiyo.mobile.room.avroom.widget.msg.MessageView;
import com.kiyo.mobile.room.gift.widget.GiftPagerSelector;
import com.kiyo.mobile.room.presenter.audio.AudioRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity;
import com.netease.nim.uikit.common.ui.dialog.EasyAlertDialogHelper;
import com.tongdaxing.erban.databinding.FragmentAudioRoomDetailBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.widget.dialog.CommonSelectPopupDialog;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionBean;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.ChatUtil;
import e9.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.t;
import kotlin.ranges.l;
import n9.a;
import o6.a0;
import o6.a;
import o6.b;
import o6.c;
import o6.d;
import o6.e;
import o6.f;
import o6.g;
import o6.h;
import o6.i;
import o6.j;
import o6.k;
import o6.l;
import o6.m;
import o6.n;
import o6.o;
import o6.p;
import o6.q;
import o6.r;
import o6.s;
import o6.t;
import o6.u;
import o6.v;
import o6.w;
import o6.x;
import o6.y;
import o6.z;
import z4.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/room/avroom/fragment/base/BaseRoomDetailFragment<Lcom/kiyo/mobile/room/presenter/audio/a;Lcom/kiyo/mobile/room/presenter/audio/AudioRoomDetailPresenter;>;Lcom/kiyo/mobile/room/presenter/audio/a;Lcom/kiyo/mobile/room/avroom/widget/micro/l;
@b("Lcom/kiyo/mobile/room/presenter/audio/AudioRoomDetailPresenter;")
public final class AudioRoomDetailFragment extends com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment implements com.kiyo.mobile.room.presenter.audio.a, com.kiyo.mobile.room.avroom.widget.micro.l {
    public static final com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment$a p;
    private com.tongdaxing.erban.databinding.FragmentAudioRoomDetailBinding o;

    static {
        AudioRoomDetailFragment$a v0 = new AudioRoomDetailFragment$a(0);
        AudioRoomDetailFragment.p = v0;
    }

    public AudioRoomDetailFragment() {
        super();
    }

    private static final void A7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, int p1, com.tongdaxing.xchat_core.bean.RoomMicInfo p2) {
        t.f(p0, "this$0");
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        boolean p2 = p2.isMicMute();
        ((AudioRoomDetailPresenter) p0).o0(p1, p2);
    }

    private static final void B7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, int p1, com.tongdaxing.xchat_core.bean.RoomMicInfo p2) {
        t.f(p0, "this$0");
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        boolean p2 = p2.isMicMute();
        ((AudioRoomDetailPresenter) p0).o0(p1, p2);
    }

    private static final void C7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        t.f(p0, "this$0");
        t.f(p1, "$finalChatRoomMember");
        long v0 = p1.getLongAccount();
        p0.G6(v0, v1);
    }

    private static final void D7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        t.f(p0, "this$0");
        t.f(p1, "$finalChatRoomMember");
        long v0 = p1.getLongAccount();
        p0.s6(v0, v1);
    }

    private static final void E7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        t.f(p0, "this$0");
        t.f(p1, "$finalChatRoomMember");
        long v0 = p1.getLongAccount();
        p0.G6(v0, v1);
    }

    private static final void F7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, int p1, com.tongdaxing.xchat_core.bean.RoomMicInfo p2) {
        t.f(p0, "this$0");
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        boolean p2 = p2.isMicMute();
        ((AudioRoomDetailPresenter) p0).o0(p1, p2);
    }

    private static final void G7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, int p1, com.tongdaxing.xchat_core.bean.RoomMicInfo p2) {
        t.f(p0, "this$0");
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        boolean p2 = p2.isMicMute();
        ((AudioRoomDetailPresenter) p0).o0(p1, p2);
    }

    private static final void H7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        t.f(p0, "this$0");
        t.f(p1, "$finalChatRoomMember");
        long v0 = p1.getLongAccount();
        p0.s6(v0, v1);
    }

    private static final void I7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        t.f(p0, "this$0");
        t.f(p1, "$finalChatRoomMember");
        long v0 = p1.getLongAccount();
        p0.G6(v0, v1);
    }

    private static final void J7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, int p1) {
        t.f(p0, "this$0");
        FragmentActivity p0 = p0.getActivity();
        RoomInviteActivity.f2(p0, p1);
    }

    private static final void K7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, int p1, com.tongdaxing.xchat_core.bean.RoomQueueInfo p2) {
        t.f(p0, "this$0");
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        boolean p2 = p2.mRoomMicInfo.isMicMute();
        ((AudioRoomDetailPresenter) p0).o0(p1, p2);
    }

    private static final void L7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, int p1, com.tongdaxing.xchat_core.bean.RoomQueueInfo p2) {
        t.f(p0, "this$0");
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        boolean p2 = p2.mRoomMicInfo.isMicLock();
        ((AudioRoomDetailPresenter) p0).n0(p1, (p2 ^ 1));
    }

    public static void M6(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, int p1, com.tongdaxing.xchat_core.bean.RoomMicInfo p2) {
        AudioRoomDetailFragment.A7(p0, p1, p2);
    }

    private static final void M7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, int p1) {
        t.f(p0, "this$0");
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        ((AudioRoomDetailPresenter) p0).q0(p1, 0);
    }

    public static void N6(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
        AudioRoomDetailFragment.p7(p0, p1);
    }

    private static final void N7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        AbstractMvpPresenter p1 = p0.getMvpPresenter();
        ((AudioRoomDetailPresenter) p1).E(0);
        p0.finish();
    }

    public static void O6(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0) {
        AudioRoomDetailFragment.v7(p0);
    }

    private static final void O7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        AbstractMvpPresenter p1 = p0.getMvpPresenter();
        ((AudioRoomDetailPresenter) p1).E(0);
        p0.finish();
    }

    public static void P6(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
        AudioRoomDetailFragment.z7(p0, p1);
    }

    private final void P7(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        i v0 = this.getDialogManager();
        String v1 = this.getString(R.string.outer_warn_anchor);
        r v2 = new r(this, p0);
        v0.x(v1, 1, v2);
    }

    public static void Q6(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        AudioRoomDetailFragment.E7(p0, p1);
    }

    private static final void Q7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
        t.f(p0, "this$0");
        t.f(p1, "$currRoomInfo");
        i v0 = p0.getDialogManager();
        v0.y();
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        long v0 = p1.getRoomId();
        ((AudioRoomDetailPresenter) p0).G0(v0, v1);
    }

    public static void R6(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0) {
        AudioRoomDetailFragment.s7(p0);
    }

    public static void S6(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0) {
        AudioRoomDetailFragment.n7(p0);
    }

    public static void T6(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, int p1, com.tongdaxing.xchat_core.bean.RoomQueueInfo p2) {
        AudioRoomDetailFragment.L7(p0, p1, p2);
    }

    public static void U6(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, int p1, com.tongdaxing.xchat_core.bean.RoomMicInfo p2) {
        AudioRoomDetailFragment.G7(p0, p1, p2);
    }

    public static void V6(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        AudioRoomDetailFragment.C7(p0, p1);
    }

    public static void W6(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0) {
        AudioRoomDetailFragment.w7(p0);
    }

    public static void X6(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
        AudioRoomDetailFragment.t7(p0, p1);
    }

    public static void Y6(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, android.view.View p1) {
        AudioRoomDetailFragment.N7(p0, p1);
    }

    public static void Z6(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        AudioRoomDetailFragment.I7(p0, p1);
    }

    public static void a7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
        AudioRoomDetailFragment.q7(p0, p1);
    }

    public static void b7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, android.view.View p1) {
        AudioRoomDetailFragment.O7(p0, p1);
    }

    public static void c7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, int p1) {
        AudioRoomDetailFragment.J7(p0, p1);
    }

    public static void d7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        AudioRoomDetailFragment.H7(p0, p1);
    }

    public static void e7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, int p1, com.tongdaxing.xchat_core.bean.RoomQueueInfo p2) {
        AudioRoomDetailFragment.K7(p0, p1, p2);
    }

    public static void f7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        AudioRoomDetailFragment.D7(p0, p1);
    }

    public static void g7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, int p1, com.tongdaxing.xchat_core.bean.RoomMicInfo p2) {
        AudioRoomDetailFragment.B7(p0, p1, p2);
    }

    public static void h7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0) {
        AudioRoomDetailFragment.o7(p0);
    }

    public static void i7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
        AudioRoomDetailFragment.Q7(p0, p1);
    }

    public static void j7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0) {
        AudioRoomDetailFragment.u7(p0);
    }

    public static void k7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0) {
        AudioRoomDetailFragment.r7(p0);
    }

    public static void l7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, int p1, com.tongdaxing.xchat_core.bean.RoomMicInfo p2) {
        AudioRoomDetailFragment.F7(p0, p1, p2);
    }

    public static void m7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, int p1) {
        AudioRoomDetailFragment.M7(p0, p1);
    }

    private static final void n7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0) {
        t.f(p0, "this$0");
        AbstractMvpPresenter v0 = p0.getMvpPresenter();
        ((AudioRoomDetailPresenter) v0).E(0);
        p0.finish();
    }

    private static final void o7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0) {
        t.f(p0, "this$0");
        AvRoomDataManager v0 = AvRoomDataManager.get();
        v0.setMinimize(1);
        p0.finish();
    }

    private static final void p7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
        t.f(p0, "this$0");
        t.f(p1, "$currRoomInfo");
        p0.P7(p1);
    }

    private static final void q7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
        t.f(p0, "this$0");
        t.f(p1, "$currRoomInfo");
        p0.y7(p1);
    }

    private static final void r7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0) {
        t.f(p0, "this$0");
        AbstractMvpPresenter v0 = p0.getMvpPresenter();
        ((AudioRoomDetailPresenter) v0).i0(p0.d, v2, 6);
    }

    private static final void s7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0) {
        t.f(p0, "this$0");
        AbstractMvpPresenter v0 = p0.getMvpPresenter();
        ((AudioRoomDetailPresenter) v0).i0(p0.d, v2, 7);
    }

    private static final void t7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
        t.f(p0, "this$0");
        t.f(p1, "$currRoomInfo");
        p0.x7(p1);
    }

    private static final void u7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0) {
        t.f(p0, "this$0");
        AbstractMvpPresenter v0 = p0.getMvpPresenter();
        ((AudioRoomDetailPresenter) v0).E(0);
        p0.finish();
    }

    private static final void v7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0) {
        t.f(p0, "this$0");
        AvRoomDataManager v0 = AvRoomDataManager.get();
        v0.setMinimize(1);
        p0.finish();
    }

    private static final void w7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0) {
        t.f(p0, "this$0");
        p0.x6(2, p0.d, v1);
    }

    private final void x7(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        AudioRoomDetailFragment$c v1 = new AudioRoomDetailFragment$c(this, p0);
        BottomSheetDialogFragment p0 = CommonSelectPopupDialog.h.a(v1);
        this.c = p0;
        this.showDialogFragment(p0);
    }

    private final void y7(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        i v0 = this.getDialogManager();
        String v1 = this.getString(R.string.official_kick_out_anchor_tip);
        s v2 = new s(this, p0);
        v0.x(v1, 1, v2);
    }

    private static final void z7(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
        t.f(p0, "this$0");
        t.f(p1, "$currRoomInfo");
        i v0 = p0.getDialogManager();
        v0.y();
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        long v0 = p1.getRoomId();
        ((AudioRoomDetailPresenter) p0).F0(v0, v1);
    }

    public void D6() {
        Context v1 = this.requireContext();
        t.e(v1, "requireContext(...)");
        RoomFunctionDialog v0 = new RoomFunctionDialog(v1);
        AvRoomDataManager v1 = AvRoomDataManager.get();
        boolean v1 = v1.isRoomOwner();
        if (v1 != 0) {
            v0.h(0);
        } else {
            AvRoomDataManager v1 = AvRoomDataManager.get();
            boolean v1 = v1.isRoomAdmin();
            if (v1 != 0) {
                v0.h(1);
            } else {
                v0.h(2);
            }
        }
        v0.b(this);
        v0.show();
        v0.f();
    }

    public void E2() {
        this.z6();
    }

    public void M2() {
        this.y6();
    }

    public void O() {
        this.o6();
    }

    protected void Q4() {
        c v6 = new c();
        if (this.o == 0) {
            t.x("mBinding");
        }
        v6.g(0.clMasterRoot);
        if (this.o == 0) {
            t.x("mBinding");
        }
        int v3 = 0.clMasterRoot.getId();
        Context v0 = this.requireContext();
        int v5 = DisplayUtils.getStatusBarH(v0);
        v6.h(R.id.space_top, 3, v3, 3, v5);
        if (this.o == 0) {
            t.x("mBinding");
        } else {
        }
        v6.c(this.o.clMasterRoot);
    }

    protected com.kiyo.mobile.room.avroom.widget.room.RoomBannerViewPager R4() {
        if (this.o == 0) {
            t.x("mBinding");
        }
        t.e(0.icRoomBanner, "icRoomBanner");
        return 0.icRoomBanner;
    }

    protected com.kiyo.mobile.room.avroom.widget.bottom.a S4() {
        if (this.o == 0) {
            t.x("mBinding");
        }
        t.e(0.bottomView, "bottomView");
        return 0.bottomView;
    }

    public void T0(int p0) {
        this.T0(p0);
        if (this.o == 0) {
            t.x("mBinding");
        }
        ViewGroup$LayoutParams v0 = 0.spMsgTop.getLayoutParams();
        t.d(v0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        if (this.o == 0) {
            t.x("mBinding");
        }
        int v4 = 0.spMsgTop.getBottom();
        int v6 = Dimens.INSTANCE.getMarginTopHeight();
        int v5 = Dimens.INSTANCE.getStatusBarHeight();
        int v4 = l.f((v4 - (v6 + v5)), p0);
        ((ConstraintLayout$b) v0).bottomMargin = v4;
        if (this.o == 0) {
            t.x("mBinding");
        }
        0.spMsgTop.setLayoutParams(((ConstraintLayout$b) v0));
        if (this.o == 0) {
            t.x("mBinding");
        }
        ViewGroup$LayoutParams v0 = 0.spMsgBottom.getLayoutParams();
        t.d(v0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout$b) v0).bottomMargin = p0;
        if (this.o == 0) {
            t.x("mBinding");
        } else {
        }
        this.o.spMsgBottom.setLayoutParams(((ConstraintLayout$b) v0));
    }

    protected com.kiyo.mobile.room.avroom.widget.enter.ComingMsgView T4() {
        if (this.o == 0) {
            t.x("mBinding");
        }
        t.e(0.cmvMsg, "cmvMsg");
        return 0.cmvMsg;
    }

    protected android.view.View U4() {
        if (this.o == 0) {
            t.x("mBinding");
        }
        t.e(0.icRoomYouxi, "icRoomYouxi");
        return 0.icRoomYouxi;
    }

    protected com.kiyo.mobile.room.gift.widget.GiftPagerSelector V4() {
        if (this.o == 0) {
            t.x("mBinding");
        }
        t.e(0.giftSelector, "giftSelector");
        return 0.giftSelector;
    }

    protected com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView W4() {
        if (this.o == 0) {
            t.x("mBinding");
        }
        t.e(0.giftView, "giftView");
        return 0.giftView;
    }

    protected com.kiyo.mobile.room.avroom.widget.msg.InputMsgView X4() {
        if (this.o == 0) {
            t.x("mBinding");
        }
        t.e(0.inputLayout, "inputLayout");
        return 0.inputLayout;
    }

    public void Y1(com.tongdaxing.xchat_core.bean.IMChatRoomMember p0) {
        this.w6(p0);
    }

    protected com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView Y4() {
        if (this.o == 0) {
            t.x("mBinding");
        }
        t.e(0.luckyBag, "luckyBag");
        return 0.luckyBag;
    }

    protected com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView Z4() {
        if (this.o == 0) {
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
                return 1;
            }
        }
        AvRoomDataManager v0 = AvRoomDataManager.get();
        v0.setMinimize(1);
        this.finish();
        return 1;
    }

    public void a0(int p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        AbstractMvpPresenter v2 = this.getMvpPresenter();
        RoomInfo v2 = ((AudioRoomDetailPresenter) v2).H();
        if (v2 != 0) {
            AbstractMvpPresenter v3 = this.getMvpPresenter();
            if (v3 == 0) {
            } else {
                AbstractMvpPresenter v3 = this.getMvpPresenter();
                RoomQueueInfo v3 = ((AudioRoomDetailPresenter) v3).J(p0);
                if (v3 != 0) {
                } else {
                }
                if (p1 == 0) {
                    if (p0 == -1) {
                        AbstractMvpPresenter v4 = this.getMvpPresenter();
                        IMChatRoomMember v4 = ((AudioRoomDetailPresenter) v4).Q();
                    } else {
                    }
                    if (p1 != 0) {
                        if (0 == 0) {
                        } else {
                            p1.setDefaultInfo(1);
                            IBaseCore v6 = CoreManager.getCore(IAuthCore.class);
                            long v6 = ((IAuthCore) v6).getCurrentUid();
                            String v6 = String.valueOf(v6, v7);
                            String v7 = p1.getAccount();
                            boolean v6 = t.a(v6, v7);
                            AbstractMvpPresenter v7 = this.getMvpPresenter();
                            long v8 = p1.getLongAccount();
                            boolean v7 = ((AudioRoomDetailPresenter) v7).d0(v8, v9);
                            AbstractMvpPresenter v8 = this.getMvpPresenter();
                            long v9 = p1.getLongAccount();
                            boolean v8 = ((AudioRoomDetailPresenter) v8).f0(v9, v10);
                            AbstractMvpPresenter v9 = this.getMvpPresenter();
                            boolean v9 = ((AudioRoomDetailPresenter) v9).g0();
                            if (v9 != 0) {
                                if (v6 != 0) {
                                long v1 = p1.getLongAccount();
                                this.G6(v1, v2);
                                } else {
                                ArrayList v6 = new ArrayList();
                                String v9 = this.getString(R.string.gift_action);
                                v v12 = new v(this, p1);
                                a v8 = new a(v9, v12);
                                v6.add(v8);
                                String v9 = this.getString(R.string.see_data);
                                w v12 = new w(this, p1);
                                a v8 = new a(v9, v12);
                                v6.add(v8);
                                long v8 = p1.getLongAccount();
                                a v8 = ButtonItemFactory.r(v8, v9);
                                t.e(v8, "createKickDownMicItem(...)");
                                v6.add(v8);
                                boolean v8 = 0.isMicMute();
                                x v9 = new x(this, v1, 0);
                                a v1 = ButtonItemFactory.q(v8, v9);
                                t.e(v1, "createForbidMicroOrNotItem(...)");
                                v6.add(v1);
                                Context v1 = this.requireContext();
                                String v3 = p1.getAccount();
                                String v8 = p1.getNick();
                                a v1 = ButtonItemFactory.s(v1, v3, v8);
                                t.e(v1, "createKickOutRoomItem(...)");
                                v6.add(v1);
                                long v1 = v2.getRoomId();
                                String v1 = String.valueOf(v1, v2);
                                String v2 = p1.getAccount();
                                a v1 = ButtonItemFactory.t(v1, v2, (v7 ^ 1));
                                t.e(v1, "createMarkManagerListItem(...)");
                                v6.add(v1);
                                Context v1 = this.requireContext();
                                a v1 = ButtonItemFactory.n(v1, p1, 1);
                                t.e(v1, "createAddRoomBlackListItem(...)");
                                v6.add(v1);
                                i v1 = this.getDialogManager();
                                String v2 = this.getString(R.string.cancel);
                                v1.p(v6, v2);
                                AbstractMvpPresenter v5 = this.getMvpPresenter();
                                boolean v5 = ((AudioRoomDetailPresenter) v5).e0();
                                if (v5 != 0) {
                                ArrayList v5 = new ArrayList();
                                if (v6 == 0) { /* -> :cond_167 */ }
                                a v2 = ButtonItemFactory.p();
                                t.e(v2, "createDownMicItem(...)");
                                v5.add(v2);
                                boolean v2 = (v7 ^ 1).isMicMute();
                                y v4 = new y(this, v1, (v7 ^ 1));
                                a v1 = ButtonItemFactory.q(v2, v4);
                                t.e(v1, "createForbidMicroOrNotItem(...)");
                                v5.add(v1);
                                String v9 = this.getString(v12);
                                z v12 = new z(this, v4);
                                a v6 = new a(v9, v12);
                                v5.add(v6);
                                String v9 = this.getString(R.string.see_data);
                                a0 v12 = new a0(this, v4);
                                a v6 = new a(v9, v12);
                                v5.add(v6);
                                if (v7 != 0) { /* -> :cond_1ec */ }
                                if (v8 != 0) { /* -> :cond_1ec */ }
                                long v6 = v4.getLongAccount();
                                a v6 = ButtonItemFactory.r(v6, v7);
                                t.e(v6, "createKickDownMicItem(...)");
                                v5.add(v6);
                                boolean v6 = (v7 ^ 1).isMicMute();
                                b v7 = new b(this, v1, (v7 ^ 1));
                                a v1 = ButtonItemFactory.q(v6, v7);
                                t.e(v1, "createForbidMicroOrNotItem(...)");
                                v5.add(v1);
                                Context v1 = this.requireContext();
                                String v3 = v4.getAccount();
                                String v6 = v4.getNick();
                                a v1 = ButtonItemFactory.s(v1, v3, v6);
                                t.e(v1, "createKickOutRoomItem(...)");
                                v5.add(v1);
                                Context v1 = this.requireContext();
                                a v1 = ButtonItemFactory.n(v1, v4, 0);
                                t.e(v1, "createAddRoomBlackListItem(...)");
                                v5.add(v1);
                                Context v1 = this.requireContext();
                                long v2 = v2.getRoomId();
                                String v2 = String.valueOf(v2, 0);
                                a v1 = ButtonItemFactory.o(v1, v4, v2);
                                t.e(v1, "createAddUserBlackListItem(...)");
                                v5.add(v1);
                                if (v8 != 0) { /* -> :cond_20f */ }
                                boolean v2 = 0.isMicMute();
                                c v6 = new c(this, v1, 0);
                                a v1 = ButtonItemFactory.q(v2, v6);
                                t.e(v1, "createForbidMicroOrNotItem(...)");
                                v5.add(v1);
                                long v1 = v4.getLongAccount();
                                a v1 = ButtonItemFactory.r(v1, v2);
                                t.e(v1, "createKickDownMicItem(...)");
                                v5.add(v1);
                                i v1 = this.getDialogManager();
                                String v2 = this.getString(R.string.cancel);
                                v1.p(v5, v2);
                                } else {
                                if (v6 == 0) { /* -> :cond_24f */ }
                                ArrayList v1 = new ArrayList();
                                String v3 = this.getString(R.string.see_data);
                                d v5 = new d(this, v4);
                                a v2 = new a(v3, v5);
                                v1.add(v2);
                                a v2 = ButtonItemFactory.p();
                                t.e(v2, v9);
                                v1.add(v2);
                                i v2 = this.getDialogManager();
                                String v3 = this.getString(R.string.cancel);
                                v2.p(v1, v3);
                                long v1 = v4.getLongAccount();
                                this.G6(v1, v2);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    protected com.kiyo.mobile.room.avroom.widget.game.LudoGameFloatView a5() {
        if (this.o == 0) {
            t.x("mBinding");
        }
        t.e(0.ludoGame, "ludoGame");
        return 0.ludoGame;
    }

    public void a6(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        t.f(p0, "roomInfo");
        this.a6(p0);
        this.b6(p0);
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        long v1 = p0.getUid();
        int p0 = p0.getRoomType();
        ((AudioRoomDetailPresenter) v0).S(v1, v2, p0);
    }

    public void b3(int p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomQueueInfo v0 = ((AudioRoomDetailPresenter) v0).J(p0);
        if (v0 != 0) {
        } else {
        }
        if (0 != 0) {
            AbstractMvpPresenter v1 = this.getMvpPresenter();
            if (v1 != 0) {
                AbstractMvpPresenter v1 = this.getMvpPresenter();
                boolean v1 = ((AudioRoomDetailPresenter) v1).g0();
                if (v1 == 0) {
                    AbstractMvpPresenter v1 = this.getMvpPresenter();
                    boolean v1 = ((AudioRoomDetailPresenter) v1).e0();
                    if (v1 != 0) {
                    } else {
                        AbstractMvpPresenter v0 = this.getMvpPresenter();
                        ((AudioRoomDetailPresenter) v0).q0(p0, 0);
                    } else {
                        ArrayList v1 = new ArrayList(4);
                        String v3 = this.getString(R.string.invite_text);
                        a v4 = new a(this, p0);
                        a v2 = new a(v3, v4);
                        v1.add(v2);
                        boolean v2 = ((AudioRoomDetailPresenter) v0).mRoomMicInfo.isMicMute();
                        l v3 = new l(this, p0, ((AudioRoomDetailPresenter) v0));
                        a v2 = ButtonItemFactory.q(v2, v3);
                        t.e(v2, "createForbidMicroOrNotItem(...)");
                        v1.add(v2);
                        boolean v2 = ((AudioRoomDetailPresenter) v0).mRoomMicInfo.isMicLock();
                        t v3 = new t(this, p0, ((AudioRoomDetailPresenter) v0));
                        a v0 = ButtonItemFactory.u(v2, v3);
                        t.e(v0, "createMicroLockOrUnLockItem(...)");
                        v1.add(v0);
                        AbstractMvpPresenter v0 = this.getMvpPresenter();
                        boolean v0 = ((AudioRoomDetailPresenter) v0).g0();
                        if (v0 == 0) {
                            String v2 = this.getString(R.string.move_to_mic);
                            u v3 = new u(this, p0);
                            a v0 = new a(v2, v3);
                            v1.add(v0);
                        }
                        i p0 = this.getDialogManager();
                        String v0 = this.getString(R.string.cancel);
                        p0.p(v1, v0);
                    }
                }
            }
        }
    }

    protected com.kiyo.mobile.room.avroom.widget.game.LudoGameView b5() {
        if (this.o == 0) {
            t.x("mBinding");
        }
        t.e(0.ludoView, "ludoView");
        return 0.ludoView;
    }

    public void b6(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        t.f(p0, "roomInfo");
        this.b6(p0);
        if (this.o == 0) {
            t.x("mBinding");
        }
        0.microContainer.H(p0);
        MessageView v0 = this.c5();
        v0.o(p0);
    }

    protected com.kiyo.mobile.room.avroom.widget.msg.MessageView c5() {
        if (this.o == 0) {
            t.x("mBinding");
        }
        t.e(0.messageView, "messageView");
        return 0.messageView;
    }

    public void c6(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        t.f(p0, "roomEvent");
        this.c6(p0);
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        if (v0 != 0) {
            int v0 = p0.getEvent();
            if (v0 != 2) {
                if (v0 != 9) {
                    if (v0 != 41) {
                        if (v0 != 64) {
                        } else {
                            Context v3 = this.requireContext();
                            String v5 = p0.getReason_msg();
                            String v6 = this.getString(R.string.confirm);
                            f v8 = new f(this);
                            EasyAlertDialogHelper.showOneButtonDiolag(v3, 0, v5, v6, 0, v8);
                            AbstractMvpPresenter p0 = this.getMvpPresenter();
                            ((AudioRoomDetailPresenter) p0).t0();
                            AbstractMvpPresenter v0 = this.getMvpPresenter();
                            String v1 = ((AudioRoomDetailPresenter) p0).getAccount();
                            t.e(v1, "getAccount(...)");
                            boolean p0 = ((AudioRoomDetailPresenter) p0).getSwitchMicroPosState();
                            ((AudioRoomDetailPresenter) v0).E0(v1, p0);
                            AvRoomDataManager v0 = AvRoomDataManager.get();
                            boolean v0 = v0.isRoomOwner();
                            if (v0 != 0) {
                                Context v3 = this.requireContext();
                                String v5 = p0.getReason_msg();
                                String v6 = this.getString("getAccount(...)");
                                e v8 = new e(this);
                                EasyAlertDialogHelper.showOneButtonDiolag(v3, 0, v5, v6, 0, v8);
                            } else {
                                int v0 = p0.getReason_no();
                                if (v0 == 5) {
                                Context v1 = this.requireContext();
                                t.e(v1, "requireContext(...)");
                                RoomFinishedActivity.f.a(v1, this.d, v3, this.e);
                                }
                                int v0 = p0.getReason_no();
                                String p0 = p0.getReason_msg();
                                StringBuilder v1 = new StringBuilder();
                                v1.append(v0);
                                v1.append(":");
                                v1.append(p0);
                                String p0 = v1.toString();
                                this.toast(p0);
                                this.finish();
                            }
                        }
                    }
                }
            }
        }
    }

    public android.view.View createRootView(android.view.LayoutInflater p0, android.view.ViewGroup p1) {
        t.f(p0, "inflater");
        FragmentAudioRoomDetailBinding p0 = FragmentAudioRoomDetailBinding.inflate(p0, p1, 0);
        t.e(p0, "inflate(...)");
        this.o = p0;
        if (p0 == 0) {
            t.x("mBinding");
        }
        ConstraintLayout p0 = 0.getRoot();
        t.e(p0, "getRoot(...)");
        return p0;
    }

    protected com.kiyo.mobile.room.avroom.widget.micro.m d5() {
        if (this.o == 0) {
            t.x("mBinding");
        }
        t.e(0.microContainer, "microContainer");
        return 0.microContainer;
    }

    protected com.kiyo.mobile.room.avroom.widget.level.RoomLevelTaskFloatView e5() {
        if (this.o == 0) {
            t.x("mBinding");
        }
        t.e(0.roomLevelTask, "roomLevelTask");
        return 0.roomLevelTask;
    }

    protected com.kiyo.mobile.room.avroom.widget.room.RoomMissionUpdateView f5() {
        if (this.o == 0) {
            t.x("mBinding");
        }
        t.e(0.roomMissionView, "roomMissionView");
        return 0.roomMissionView;
    }

    protected com.kiyo.mobile.room.avroom.widget.turntable.TurntableFloatView g5() {
        if (this.o == 0) {
            t.x("mBinding");
        }
        return 0.turntable;
    }

    public int getRootLayoutId() {
        return -1;
    }

    protected void i6(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        t.f(p0, "roomInfo");
        this.i6(p0);
        if (this.o == 0) {
            t.x("mBinding");
        }
        this.n6(p0, 0.ivRoomBg);
    }

    public void j0(int p0) {
        boolean v0 = ChatUtil.checkBanned();
        if (v0 == 0) {
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            if (v0 == 0) {
            } else {
                AbstractMvpPresenter v0 = this.getMvpPresenter();
                RoomQueueInfo p0 = ((AudioRoomDetailPresenter) v0).J(p0);
                if (p0 == 0) {
                    return;
                }
                if (p0.mChatRoomMember == 0) {
                    return;
                }
                String p0 = p0.mChatRoomMember.getNick();
                StringBuilder v0 = new StringBuilder();
                v0.append("@");
                v0.append(p0);
                v0.append(" ");
                String p0 = v0.toString();
                InputMsgView v0 = this.X4();
                int v0 = v0.getVisibility();
                if (v0 == 0) {
                    InputMsgView v0 = this.X4();
                    String v0 = v0.getInputText();
                    boolean v0 = TextUtils.isEmpty(v0);
                    if (v0 == 0) {
                        InputMsgView v0 = this.X4();
                        String v0 = v0.getInputText();
                        StringBuilder v1 = new StringBuilder();
                        v1.append(v0);
                        v1.append(p0);
                        String p0 = v1.toString();
                    }
                    InputMsgView v0 = this.X4();
                    v0.setInputText(p0);
                } else {
                    InputMsgView v0 = this.X4();
                    v0.setVisibility(0);
                    InputMsgView v0 = this.X4();
                    v0.setInputText(p0);
                    InputMsgView p0 = this.X4();
                    p0.t();
                }
            }
        }
    }

    public void n(com.tongdaxing.xchat_core.bean.room.RoomFunctionBean p0) {
        t.f(p0, "bean");
        RoomFunctionEnum p0 = p0.getFunctionType();
        if (p0 == 0) {
        } else {
            int p0 = -1.ordinal();
        }
        switch (AudioRoomDetailFragment$b.a[p0]) {
            case 1: /* branch -> @0xc3 */ break;
            case 2: /* branch -> @0xb8 */ break;
            case 3: /* branch -> @0xb4 */ break;
            case 4: /* branch -> @0xa7 */ break;
            case 5: /* branch -> @0x9a */ break;
            case 6: /* branch -> @0x66 */ break;
            case 7: /* branch -> @0x55 */ break;
            case 8: /* branch -> @0x47 */ break;
            case 9: /* branch -> @0x3d */ break;
            case 10: /* branch -> @0x1e */ break;
        }
        AvRoomDataManager p0 = AvRoomDataManager.get();
        RoomInfo p0 = p0.getCurrentRoomInfo();
        if (p0 != 0) {
            boolean v0 = p0.isClosedPublicChatSwitch();
            if (v0 != 0) {
            }
            if (p0 != 0) {
                ToastUtils.u(R.string.public_screen_room_turned_off);
                return;
            }
        }
        this.E6();
        boolean p0 = DemoCache.readRoomPublicGiftInfo();
        DemoCache.saveRoomPublicGiftInfo((p0 ^ v0));
        Context v0 = this.requireContext();
        t.e(v0, "requireContext(...)");
        RoomPersonalChatDialog.c.a(v0);
        if (this.o == 0) {
            t.x("mBinding");
        } else {
        }
        "mBinding".musicView.s();
        AvRoomDataManager p0 = AvRoomDataManager.get();
        boolean p0 = p0.isRoomOwner();
        if (p0 == 0) {
            AvRoomDataManager p0 = AvRoomDataManager.get();
            boolean p0 = p0.isRoomAdmin();
            if (p0 != 0) {
            } else {
                b.c("click_room_setting");
                Context v0 = this.requireContext();
                t.e(v0, "requireContext(...)");
                RoomSettingsByAudienceActivity.c.a(v0);
            } else {
                Context v0 = this.requireContext();
                t.e(v0, "requireContext(...)");
                RoomSettingsActivity.h.a(v0);
                AbstractMvpPresenter p0 = this.getMvpPresenter();
                ((AudioRoomDetailPresenter) p0).E("mBinding");
                this.finish();
                Context v0 = this.requireContext();
                t.e(v0, "requireContext(...)");
                FeedbackActivity.b.a(v0);
                this.F6();
                AvRoomDataManager p0 = AvRoomDataManager.get();
                p0.setMinimize(v0);
                this.finish();
                this.x6(2, this.d, "mBinding");
            }
            return;
        }
    }

    public void onResume() {
        this.onResume();
        if (this.o == 0) {
            t.x("mBinding");
        }
        0.musicView.u();
    }

    public void onSetListener() {
        this.onSetListener();
        if (this.o == 0) {
            t.x("mBinding");
        }
        0.microContainer.y(this);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/room/IRoomCoreClient;")
    public final void onShowGiftSelector() {
        this.t6();
    }

    public void q3(int p0) {
        this.q3(p0);
        if (this.o == 0) {
            t.x("mBinding");
        }
        ViewGroup$LayoutParams p0 = 0.spMsgTop.getLayoutParams();
        t.d(p0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout$b) p0).bottomMargin = 0;
        if (this.o == 0) {
            t.x("mBinding");
        }
        0.spMsgTop.setLayoutParams(((ConstraintLayout$b) p0));
        if (this.o == 0) {
            t.x("mBinding");
        }
        ViewGroup$LayoutParams p0 = 0.spMsgBottom.getLayoutParams();
        t.d(p0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout$b) p0).bottomMargin = 0;
        if (this.o == 0) {
            t.x("mBinding");
        } else {
        }
        this.o.spMsgBottom.setLayoutParams(((ConstraintLayout$b) p0));
    }

    public void r1(int p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((AudioRoomDetailPresenter) v0).n0(p0, 0);
    }

    public void s1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((AudioRoomDetailPresenter) v0).H();
        if (v0 == 0) {
            return;
        }
        AvRoomDataManager v2 = AvRoomDataManager.get();
        boolean v2 = v2.isRoomOwner();
        if (v2 != 0) {
        } else {
            AbstractMvpPresenter v2 = this.getMvpPresenter();
            boolean v2 = ((AudioRoomDetailPresenter) v2).isOuterTube();
            if (v2 != 0) {
            } else {
            }
        }
        ArrayList v1 = new ArrayList(3);
        AvRoomDataManager v2 = AvRoomDataManager.get();
        boolean v2 = v2.isRoomOwner();
        if (v2 != 0) {
            String v2 = this.getString(R.string.exit_the_room);
            g v4 = new g(this);
            a v0 = new a(v2, v4);
            v1.add(v0);
            String v2 = this.getString(R.string.minimize_text);
            h v3 = new h(this);
            a v0 = new a(v2, v3);
            v1.add(v0);
        } else {
            AbstractMvpPresenter v2 = this.getMvpPresenter();
            boolean v2 = ((AudioRoomDetailPresenter) v2).isOuterTube();
            if (v2 != 0) {
                Context v2 = this.requireContext();
                int v2 = a.getColor(v2, R.color.color_D8281F);
                String v6 = this.getString(R.string.warn_anchor);
                i v7 = new i(this, v0);
                a v5 = new a(v2, v6, v7);
                v1.add(v5);
                String v6 = this.getString(R.string.official_kick_out_anchor);
                j v7 = new j(this, v0);
                a v5 = new a(v2, v6, v7);
                v1.add(v5);
                Context v5 = this.getContext();
                String v6 = this.getString(R.string.official_reset_room_name);
                String v7 = this.getString(R.string.official_reset_room_name_tip);
                k v8 = new k(this);
                a v5 = ButtonItemFactory.v(v5, v2, v6, v7, v8);
                t.e(v5, "createResetItem(...)");
                v1.add(v5);
                Context v5 = this.getContext();
                String v7 = this.getString(R.string.official_reset_room_avater);
                String v8 = this.getString(R.string.official_reset_room_avater_tip);
                m v9 = new m(this);
                a v5 = ButtonItemFactory.v(v5, v2, v7, v8, v9);
                t.e(v5, "createResetItem(...)");
                v1.add(v5);
                String v6 = this.getString(R.string.user_block);
                n v7 = new n(this, v0);
                a v5 = new a(v2, v6, v7);
                v1.add(v5);
            }
            String v2 = this.getString(v4);
            o v4 = new o(this);
            a v0 = new a(v2, v4);
            v1.add(v0);
            String v2 = this.getString(v3);
            p v3 = new p(this);
            a v0 = new a(v2, v3);
            v1.add(v0);
            String v2 = this.getString(R.string.dialog_user_info_report_text);
            q v3 = new q(this);
            a v0 = new a(v2, v3);
            v1.add(v0);
        }
        i v0 = this.getDialogManager();
        String v2 = this.getString(R.string.cancel);
        v0.q(v1, v2, 1);
    }

    public void s6(long p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        boolean v0 = ((AudioRoomDetailPresenter) v0).f0(p0, p1);
        if (v0 == 0) {
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            boolean v0 = ((AudioRoomDetailPresenter) v0).a0(p0, p1);
            if (v0 != 0) {
            } else {
                GiftPagerSelector v0 = this.V4();
                v0.setupView(p0, p1);
            } else {
                GiftPagerSelector v0 = this.V4();
                AvRoomDataManager v1 = AvRoomDataManager.get();
                t.e(v1.mMicQueueMemberMap, "mMicQueueMemberMap");
                v0.K(v1.mMicQueueMemberMap, p0, p1);
            }
            GiftPagerSelector p0 = this.V4();
            p0.p(this);
            GiftPagerSelector p0 = this.V4();
            p0.L();
        }
    }

    public void u1() {
        this.B6();
    }

    public void v3() {
        this.F6();
    }

    public void z() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.isRoomOwner();
        if (v0 != 0) {
            Context v1 = this.requireContext();
            t.e(v1, "requireContext(...)");
            RoomTopicActivity.f.a(v1);
        } else {
            RoomTopicDetailDialog v0 = RoomTopicDetailDialog.c.a();
            this.showDialogFragment(v0);
        }
    }

    // === Inner / Anonymous Class: AudioRoomDetailFragment$a ===
    // Source file: SourceFile
    public final class AudioRoomDetailFragment$a {
        private AudioRoomDetailFragment$a() {
            super();
        }

        public AudioRoomDetailFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment a(long p0, int p1) {
            AudioRoomDetailFragment v0 = new AudioRoomDetailFragment();
            Bundle v1 = new Bundle();
            v1.putLong("ROOM_UID", p0, p1);
            v1.putInt("ROOM_TYPE", p2);
            v0.setArguments(v1);
            return v0;
        }

    }

    // === Inner / Anonymous Class: AudioRoomDetailFragment$b ===
    // Source file: SourceFile
    public abstract class AudioRoomDetailFragment$b {
        public static final int[] a;

        static {
            RoomFunctionEnum[] v0 = RoomFunctionEnum.values();
            try {
                int v1 = RoomFunctionEnum.ROOM_REPORT.ordinal();
                new int[][v0.length][v1] = 1;
            }
            catch (NoSuchFieldError e) {
                try {
                    int v1 = RoomFunctionEnum.ROOM_MINIMIZE.ordinal();
                    new int[][v0.length][v1] = 2;
                }
                catch (NoSuchFieldError e) {
                    try {
                        int v1 = RoomFunctionEnum.ROOM_SHARE.ordinal();
                        new int[][v0.length][v1] = 3;
                    }
                    catch (NoSuchFieldError e) {
                        try {
                            int v1 = RoomFunctionEnum.ROOM_FEEDBACK.ordinal();
                            new int[][v0.length][v1] = 4;
                        }
                        catch (NoSuchFieldError e) {
                            try {
                                int v1 = RoomFunctionEnum.ROOM_QUIT.ordinal();
                                new int[][v0.length][v1] = 5;
                            }
                            catch (NoSuchFieldError e) {
                                try {
                                    int v1 = RoomFunctionEnum.ROOM_SETTING.ordinal();
                                    new int[][v0.length][v1] = 6;
                                }
                                catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = RoomFunctionEnum.ROOM_PLAY_MUSIC.ordinal();
                                    new int[][v0.length][v1] = 7;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = RoomFunctionEnum.ROOM_PRIVATE_CHAT.ordinal();
                                    new int[][v0.length][v1] = 8;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = RoomFunctionEnum.ROOM_PUBLIC_GIFT_INFO.ordinal();
                                    new int[][v0.length][v1] = 9;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = RoomFunctionEnum.ROOM_PHOTO.ordinal();
                                    new int[][v0.length][v1] = 10;
                                    }
                                    catch (NoSuchFieldError e) {
                                    AudioRoomDetailFragment$b.a = new int[][v0.length];
                                    }
                                    }
                                    }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: AudioRoomDetailFragment$c ===
    // Source file: SourceFile
    public final class AudioRoomDetailFragment$c implements com.tongdaxing.erban.libcommon.widget.dialog.CommonSelectPopupDialog$a {
        final com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment a;
        final com.tongdaxing.xchat_core.bean.room.RoomInfo b;

        AudioRoomDetailFragment$c(com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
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
            ((AudioRoomDetailPresenter) p0).D0(v0, v1, p1);
        }

    }
}
