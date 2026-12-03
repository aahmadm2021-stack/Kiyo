package com.kiyo.mobile.room.avroom.fragment.video;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.juxiao.androidx.widget.DrawableTextView;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.room.avroom.activity.RoomFinishedActivity;
import com.kiyo.mobile.room.avroom.activity.VideoRoomMasterFinishedActivity;
import com.kiyo.mobile.room.avroom.dialog.check.LiveCheckWarnDialog;
import com.kiyo.mobile.room.avroom.dialog.contribute.RoomContributeListDialog;
import com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment;
import com.kiyo.mobile.room.avroom.widget.bottom.a;
import com.kiyo.mobile.room.avroom.widget.link.MicroUserInfoView;
import com.kiyo.mobile.room.avroom.widget.micro.VideoMicroView;
import com.kiyo.mobile.room.avroom.widget.micro.m;
import com.kiyo.mobile.room.avroom.widget.online.VideoOnlineMembersView;
import com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView;
import com.kiyo.mobile.room.dialog.UserInfoDialog;
import com.kiyo.mobile.room.gift.widget.GiftPagerSelector;
import com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.video.d;
import com.netease.nim.uikit.common.ui.dialog.EasyAlertDialogHelper;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.ChatRoomMessage;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.room.HourCharmRankInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.attention.IRoomAttentionCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import h9.h;
import kotlin.jvm.internal.t;
import r6.b;
import r6.c;
import r6.d;
import r6.e;
import r6.f;
import y7.b;
import z4.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/room/avroom/fragment/base/BaseRoomDetailFragment<Lcom/kiyo/mobile/room/presenter/video/e;Lcom/kiyo/mobile/room/presenter/video/VideoRoomDetailPresenter;>;Lcom/kiyo/mobile/room/presenter/video/e;Lcom/kiyo/mobile/room/avroom/widget/link/c;Lcom/kiyo/mobile/room/avroom/widget/bottom/c;Lcom/kiyo/mobile/room/avroom/widget/online/c;Lf6/b;Lcom/kiyo/mobile/room/avroom/widget/pk/m;
public abstract class VideoRoomDetailFragment extends com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment implements com.kiyo.mobile.room.presenter.video.e, com.kiyo.mobile.room.avroom.widget.link.c, com.kiyo.mobile.room.avroom.widget.bottom.c, com.kiyo.mobile.room.avroom.widget.online.c, f6.b, com.kiyo.mobile.room.avroom.widget.pk.m {
    private com.kiyo.mobile.room.avroom.dialog.check.LiveCheckWarnDialog o;

    public VideoRoomDetailFragment() {
        super();
    }

    public static void M6(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment p0, android.view.View p1) {
        VideoRoomDetailFragment.e7(p0, p1);
    }

    public static void N6(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1, android.view.View p2) {
        VideoRoomDetailFragment.g7(p0, p1, p2);
    }

    public static void O6(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment p0, android.view.View p1) {
        VideoRoomDetailFragment.c7(p0, p1);
    }

    public static void P6(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment p0, android.view.View p1) {
        VideoRoomDetailFragment.d7(p0, p1);
    }

    public static void Q6(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment p0, android.view.View p1) {
        VideoRoomDetailFragment.b7(p0, p1);
    }

    private final void R6(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        String v0 = p0.getAnchorMissionLvInRoomIcon();
        this.h7(v0);
        MicroUserInfoView v0 = this.V6();
        v0.m();
        this.j7(p0);
        VideoOnlineMembersView v0 = this.W6();
        v0.g(p0);
        AbstractMvpPresenter p0 = this.getMvpPresenter();
        RoomInfo p0 = ((VideoRoomDetailPresenter) p0).H();
        this.i7(p0);
        this.g6(-2);
    }

    private final void T6(long p0, long p1, String p2) {
        t.e(this.mContext, "mContext");
        VideoRoomMasterFinishedActivity.b.a(this.mContext, p0, v3, p2, v5, p4);
        this.finish();
    }

    private static final void b7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.r6();
    }

    private static final void c7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.o6();
    }

    private static final void d7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.z6();
    }

    private static final void e7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.y6();
    }

    private final void f7(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        ChatRoomMessage p0 = p0.getChatRoomMessage();
        IMChatRoomMember p0 = p0.getImChatRoomMember();
        if (p0 == 0) {
            return;
        }
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        String p0 = p0.getAccount();
        t.e(p0, "getAccount(...)");
        long v1 = Long.parseLong(p0);
        boolean p0 = ((VideoRoomDetailPresenter) v0).f0(v1, v2);
        if (p0 != 0) {
            this.k7();
        }
    }

    private static final void g7(com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1, android.view.View p2) {
        t.f(p0, "this$0");
        t.f(p1, "$roomEvent");
        String p2 = p1.getRoomId();
        if (p2 != 0) {
            long v2 = Long.parseLong(p2);
        } else {
        }
        String p1 = p1.getAccount();
        if (p1 != 0) {
            long v0 = Long.parseLong(p1);
        }
        p0.T6(0, v6, v0, v8, "");
    }

    private final void h7(String p0) {
        if (p0 != 0) {
            int v1 = p0.length();
            if (v1 == 0) {
            } else {
            } else {
            }
            if (1 == 0) {
                if (this.e == 7) {
                } else {
                    RecycledImageView v1 = this.a7();
                    h.n(v1, p0);
                    RecycledImageView p0 = this.a7();
                    p0.setVisibility(0);
                } else {
                    RecycledImageView p0 = this.a7();
                    p0.setImageDrawable(0);
                    RecycledImageView p0 = this.a7();
                    p0.setVisibility(8);
                }
            }
        }
    }

    private final void i7(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        DrawableTextView v0 = this.Y6();
        if (p0 != 0) {
            String p0 = p0.getReceiveSumStr();
        } else {
        }
        v0.setText(0);
    }

    private final void j7(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        HourCharmRankInfo p0 = p0.getHourCharmRank();
        if (p0 != 0) {
            int p0 = p0.getRank();
            if (p0 <= 50) {
                if (p0 < 0) {
                } else {
                    if (p0 > 1) {
                        String p0 = String.valueOf(p0);
                    } else {
                    }
                }
            }
        }
        DrawableTextView p0 = this.U6();
        p0.setText("1");
    }

    public void D3(java.util.List p0) {
        d.c(this, p0);
    }

    public void F0(com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo p0) {
        d.r(this, p0);
    }

    public void G2() {
        d.i(this);
    }

    public void J1() {
        d.n(this);
    }

    public void L1() {
        b.c("room_click_linkmic");
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        boolean v0 = ((VideoRoomDetailPresenter) v0).Z0();
        if (v0 == 0) {
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            ((VideoRoomDetailPresenter) v0).n1(1);
        }
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.isVideoLiveRoom();
        if (v0 != 0) {
            AvRoomDataManager v0 = AvRoomDataManager.get();
            boolean v0 = v0.isStaredPkState();
            if (v0 != 0) {
                String v0 = this.getString(R.string.current_in_pk_during_can_not_open_link);
                this.toast(v0);
                return;
            }
        }
        this.j6();
    }

    public void M1(int p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo p0 = v0.getRoomQueueMemberInfoByMicPosition(p0);
        if (p0 != 0) {
        } else {
        }
        if (0 != 0) {
            if (p0.mChatRoomMember == 0) {
            } else {
                t.c(p0.mChatRoomMember);
                String p0 = p0.mChatRoomMember.getAccount();
                t.e(p0, "getAccount(...)");
                int p0 = Integer.parseInt(p0);
                this.G6(((long) p0), v1);
            }
        }
    }

    public void Q() {
        this.o = 0;
    }

    public void Q1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((VideoRoomDetailPresenter) v0).f1();
        this.S6();
    }

    public void R1() {
        d.d(this);
    }

    protected final void S6() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((VideoRoomDetailPresenter) v0).H();
        if (v0 != 0) {
            long v3 = v0.getRoomId();
            long v5 = v0.getUid();
            String v0 = v0.getAvatar();
        } else {
        }
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((VideoRoomDetailPresenter) v0).E(0);
        if (Double.compare(0, 0) > 0) {
            if (Double.compare(0, 0) > 0) {
                this.T6(0, v5, 0, v7, "");
            } else {
                this.finish();
            }
        }
    }

    public void U2(com.tongdaxing.xchat_core.bean.room.RoomTicketInfo p0) {
        d.g(this, p0);
    }

    protected abstract com.juxiao.androidx.widget.DrawableTextView U6();

    public void V1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((VideoRoomDetailPresenter) v0).H();
        if (v0 == 0) {
            return;
        }
        MicroUserInfoView v1 = this.V6();
        boolean v1 = v1.getAttentionState();
        if (v1 != 0) {
            IBaseCore v1 = CoreManager.getCore(IRoomAttentionCore.class);
            if (((IRoomAttentionCore) v1) != 0) {
                long v2 = v0.getRoomId();
                ((IRoomAttentionCore) v1).deleteRoomAttention(v2, v3);
                b.c("room_click_follow");
                IBaseCore v1 = CoreManager.getCore(v2);
                if (((IRoomAttentionCore) v1) != 0) {
                    long v2 = v0.getRoomId();
                    ((IRoomAttentionCore) v1).roomAttention(v2, v3);
                }
            }
        }
    }

    protected abstract com.kiyo.mobile.room.avroom.widget.link.MicroUserInfoView V6();

    protected abstract com.kiyo.mobile.room.avroom.widget.online.VideoOnlineMembersView W6();

    public void X2() {
        d.u(this);
    }

    protected com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView X6() {
        return 0;
    }

    public void Y0() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((VideoRoomDetailPresenter) v0).H();
        if (v0 == 0) {
            return;
        }
        long v0 = v0.getUid();
        this.G6(v0, v1);
    }

    protected abstract com.juxiao.androidx.widget.DrawableTextView Y6();

    public void Z(int p0) {
        d.a(this, p0);
    }

    protected com.tongdaxing.erban.libcommon.widget.image.RecycledImageView Z6() {
        return 0;
    }

    public void a0(int p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        if (p1 == 0) {
            return;
        }
        String p0 = p1.getAccount();
        t.e(p0, "getAccount(...)");
        int p0 = Integer.parseInt(p0);
        this.G6(((long) p0), "getAccount(...)");
    }

    protected abstract com.tongdaxing.erban.libcommon.widget.image.RecycledImageView a7();

    public void b1(java.util.List p0) {
        d.f(this, p0);
    }

    public void b6(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        t.f(p0, "roomInfo");
        this.b6(p0);
        this.R6(p0);
    }

    public void c6(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        t.f(p0, "roomEvent");
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        if (v0 != 0) {
            int v0 = p0.getEvent();
            if (v0 != 2) {
                if (v0 != 4) {
                    if (v0 != 6) {
                        if (v0 != 10) {
                            if (v0 != 35) {
                                if (v0 != 115) {
                                if (v0 != 125) {
                                switch (v0) {
                                    case 64: /* branch -> @0xae */ break;
                                    case 65: /* branch -> @0x4e */ break;
                                    case 66: /* branch -> @0x2d */ break;
                                }
                                m v0 = this.d5();
                                if ((v0 instanceof VideoMicroView) == 0) { /* -> :cond_c7 */ }
                                m v0 = this.d5();
                                t.d(v0, "null cannot be cast to non-null type com.kiyo.mobile.room.avroom.widget.micro.VideoMicroView");
                                Bundle v1 = p0.getRenderBundle();
                                t.e(v1, "getRenderBundle(...)");
                                ((VideoMicroView) v0).u(v1);
                                DrawableTextView v0 = this.Y6();
                                String v1 = p0.getReceiveSumStr();
                                v0.setText(v1);
                                } else {
                                AvRoomDataManager v0 = AvRoomDataManager.get();
                                boolean v0 = v0.isRoomOwner();
                                if (v0 == 0) { /* -> :cond_c7 */ }
                                if (this.o != 0) { /* -> :cond_c7 */ }
                                LiveCheckWarnDialog v0 = LiveCheckWarnDialog.f.a();
                                this.o = v0;
                                t.c(v0);
                                v0.b4(this);
                                this.showDialogFragment(this.o);
                                RoomInfo v0 = p0.getRoomInfo();
                                t.e(v0, "getRoomInfo(...)");
                                this.j7(v0);
                                this.f7(p0);
                                MicroUserInfoView v0 = this.V6();
                                v0.m();
                                RoomInfo v0 = p0.getRoomInfo();
                                String v0 = v0.getAnchorMissionLvInRoomIcon();
                                this.h7(v0);
                                AbstractMvpPresenter v0 = this.getMvpPresenter();
                                ((VideoRoomDetailPresenter) v0).m1(0);
                                this.p2();
                                Context v2 = this.getContext();
                                String v4 = p0.getReason_msg();
                                String v5 = this.getString(R.string.confirm);
                                f v7 = new f(this, p0);
                                EasyAlertDialogHelper.showOneButtonDiolag(v2, 0, v4, v5, 0, v7);
                                }
                                this.c6(p0);
                                return;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void d0(int p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        long v0 = ((VideoRoomDetailPresenter) v0).getCurrentUserId();
        StringBuilder v2 = new StringBuilder();
        v2.append("OnMicroItemClickListener onDownMicBtnClick --> CURRENT : ");
        v2.append(v0, v1);
        String v0 = v2.toString();
        LogUtil.i("room_log ---> POLL", v0);
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((VideoRoomDetailPresenter) v0).s0(p0);
    }

    protected void d6() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.isRoomOwner();
        if (v0 != 0) {
            return;
        }
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((VideoRoomDetailPresenter) v0).H();
        if (v0 == 0) {
            return;
        }
        IBaseCore v1 = CoreManager.getCore(IRoomAttentionCore.class);
        if (((IRoomAttentionCore) v1) != 0) {
            long v2 = v0.getRoomId();
            ((IRoomAttentionCore) v1).checkAttention(v2, v3);
        }
    }

    public void e2(Long p0) {
        d.k(this, p0);
    }

    public void g1(com.tongdaxing.xchat_core.bean.IMChatRoomMember p0, boolean p1) {
        t.f(p0, "chatRoomMember");
        long v1 = p0.getLongAccount();
        UserInfoDialog p0 = UserInfoDialog.p.b(v1, v2, p1);
        p0.k4(this);
        this.showDialogFragment(p0);
    }

    public void j3(int p0) {
        d.t(this, p0);
    }

    public void k(java.util.List p0) {
        d.h(this, p0);
    }

    public void k7() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getRoomInfo();
        if (v0 != 0) {
            LogUtil.i("room_log ---> IM", "exit room -- showFinishRoomView exit room");
            t.e(this.mContext, "mContext");
            long v3 = v0.getUid();
            int v0 = v0.getType();
            RoomFinishedActivity.f.a(this.mContext, v3, v4, v0);
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            ((VideoRoomDetailPresenter) v0).E(0);
            this.finish();
        }
    }

    public void l0() {
        d.j(this);
    }

    public void l3(com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo p0) {
        d.w(this, p0);
    }

    protected final void l7(com.tongdaxing.xchat_core.bean.IMChatRoomMember p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getRoomInfo();
        if (v0 != 0) {
            if (p0 == 0) {
            } else {
                long v2 = v0.getRoomId();
                String v0 = String.valueOf(v2, v3);
                String p0 = p0.getAccount();
                RoomContributeListDialog p0 = RoomContributeListDialog.p.a(v0, p0);
                this.showDialogFragment(p0);
            }
        }
    }

    public void m(com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo p0) {
        d.s(this, p0);
    }

    public void m1() {
        d.p(this);
    }

    public void n0(com.tongdaxing.xchat_core.bean.IMChatRoomMember p0) {
        this.w6(p0);
    }

    public void onSetListener() {
        this.onSetListener();
        MicroUserInfoView v0 = this.V6();
        v0.l(this);
        RecycledImageView v0 = this.Z6();
        if (v0 != 0) {
            b v1 = new b(this);
            v0.setOnClickListener(v1);
        }
        RecycledImageView v0 = this.a7();
        c v1 = new c(this);
        v0.setOnClickListener(v1);
        PkPageDetailView v0 = this.X6();
        if (v0 != 0) {
            v0.w(this);
        }
        DrawableTextView v0 = this.U6();
        d v1 = new d(this);
        v0.setOnClickListener(v1);
        VideoOnlineMembersView v0 = this.W6();
        v0.f(this);
        DrawableTextView v0 = this.Y6();
        e v1 = new e(this);
        v0.setOnClickListener(v1);
        a v0 = this.S4();
        v0.k(this);
    }

    public void onStart() {
        this.onStart();
        b v0 = b.i();
        FragmentActivity v1 = this.getActivity();
        v0.f(v1);
    }

    public void onStop() {
        this.onStop();
        b v0 = b.i();
        FragmentActivity v1 = this.getActivity();
        v0.h(v1);
    }

    public void p(String p0) {
        d.l(this, p0);
    }

    public void p2() {
        d.q(this);
    }

    public void r(com.tongdaxing.xchat_core.bean.home.HomeRoom p0) {
        d.o(this, p0);
    }

    public void r2(java.util.List p0) {
        d.v(this, p0);
    }

    public void s3() {
        d.m(this);
    }

    public void s6(long p0) {
        GiftPagerSelector v0 = this.V4();
        v0.setupView(p0, p1);
        GiftPagerSelector p0 = this.V4();
        p0.p(this);
        GiftPagerSelector p0 = this.V4();
        p0.L();
    }

    public void v(long p0, com.tongdaxing.xchat_core.bean.gift.GiftInfo p1) {
        d.e(this, p0, p1, p2);
    }

    public void v0() {
        d.b(this);
    }

    public void v2() {
        this.B6();
    }

}