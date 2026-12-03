package com.kiyo.mobile.room.presenter.base;

import android.text.TextUtils;
import com.blankj.utilcode.util.b0;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.model.redpackage.RedPacketModel;
import com.kiyo.mobile.presenter.redpackage.IRedPackageView;
import com.kiyo.mobile.room.model.RoomModel;
import com.netease.nim.uikit.ait.AitBlock;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.CheckImageInfo;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomManagers;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.UserExperienceUpdateInfo;
import com.tongdaxing.xchat_core.bean.room.LuckyPoundGiftInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.barrage.BarrageCountInfo;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelInfo;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelRewardInfo;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelTaskInfo;
import com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo;
import com.tongdaxing.xchat_core.bean.room.turntable.TurntableCreateInfo;
import com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_core.room.model.RoomTurntableModel;
import com.tongdaxing.xchat_core.user.VersionsCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.im.entity.IMReportBean;
import com.tongdaxing.xchat_framework.im.entity.IMReportResult;
import com.tongdaxing.xchat_framework.im.entity.ReportData;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import j9.a;
import java.util.List;
import l7.b;
import z4.b;

// Source file: SourceFile
// Generic Signature: <V::Lcom/kiyo/mobile/room/presenter/base/b;>Lcom/tongdaxing/xchat_core/BaseMvpPresenter<TV;>;
public class BaseRoomDetailPresenter extends com.tongdaxing.xchat_core.BaseMvpPresenter {
    protected com.kiyo.mobile.room.model.RoomModel a;
    private l7.b b;
    protected com.tongdaxing.xchat_core.room.model.RoomTurntableModel c;
    private boolean d;
    private com.kiyo.mobile.model.redpackage.RedPacketModel e;

    public BaseRoomDetailPresenter() {
        super();
        this.d = 0;
        RoomModel v0 = new RoomModel();
        this.a = v0;
        b v0 = new b();
        this.b = v0;
    }

    private void A0(com.tongdaxing.xchat_core.bean.RoomQueueInfo p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getRoomInfo();
        int v1 = p0.getOnMicType();
        if (v0 == 0) {
            LogUtil.i("room_log ---> IM", "setMicStatusByMyself -- roomInfo == null");
            return;
        }
        boolean v0 = v0.isVideoRoom();
        boolean v3 = "setMicStatusByMyself -- roomInfo == null".mRoomMicInfo.isMicMute();
        if (v3 == 0) {
            RtcEngineManager v3 = RtcEngineManager.get();
            boolean v3 = v3.isMute();
            if (v3 != 0) {
            } else {
                RtcEngineManager v3 = RtcEngineManager.get();
                v3.setRole(v0, 1);
                AvRoomDataManager v3 = AvRoomDataManager.get();
                boolean v3 = v3.isVideoLiveRoom();
                if (v3 != 0) {
                    if (v1 == 0) {
                        AvRoomDataManager p0 = AvRoomDataManager.get();
                        boolean p0 = p0.isRoomOwner();
                        if (p0 != 0) {
                            LogUtil.i("room_log ---> IM", "muteLocalVideoStream --> setMicStatusByMyself -- isRoomOwner : true -> muteLocalVideoStream");
                            RtcEngineManager p0 = RtcEngineManager.get();
                            p0.muteLocalVideoStream(0);
                        } else {
                            AvRoomDataManager p0 = AvRoomDataManager.get();
                            boolean p0 = p0.hasMemberOnLinkMic();
                            StringBuilder v1 = new StringBuilder();
                            v1.append("muteLocalVideoStream --> setMicStatusByMyself -- isRoomOwner : false -> muteLocalVideoStream : ");
                            v1.append(p0);
                            String p0 = v1.toString();
                            LogUtil.i("room_log ---> IM", p0);
                            RtcEngineManager p0 = RtcEngineManager.get();
                            AvRoomDataManager v1 = AvRoomDataManager.get();
                            boolean v1 = v1.hasMemberOnLinkMic();
                            p0.muteLocalVideoStream(v1);
                            if (v0 != 0) {
                                StringBuilder v3 = new StringBuilder();
                                v3.append("setMicStatusByMyself ---> setRole isVideoRoom : isMicMute : ");
                                boolean p0 = p0.mRoomMicInfo.isMicMute();
                                v3.append(p0);
                                v3.append(" ; isMute : ");
                                RtcEngineManager p0 = RtcEngineManager.get();
                                boolean p0 = p0.isMute();
                                v3.append(p0);
                                String p0 = v3.toString();
                                LogUtil.d("room_log ---> IM", p0);
                                RtcEngineManager p0 = RtcEngineManager.get();
                                p0.setMute(1, 0);
                            }
                            if (v1 != 1) {
                                if (v1 == 3) {
                                StringBuilder p0 = new StringBuilder();
                                p0.append("muteLocalVideoStream --> setMicStatusByMyself -- isRoomOwner : true -> muteLocalVideoStream -> micType : ");
                                p0.append(v1);
                                String p0 = p0.toString();
                                LogUtil.i("room_log ---> IM", p0);
                                RtcEngineManager p0 = RtcEngineManager.get();
                                p0.muteLocalVideoStream(0);
                                RtcEngineManager p0 = RtcEngineManager.get();
                                p0.setRole(0, 1);
                                RtcEngineManager p0 = RtcEngineManager.get();
                                p0.setBeMuted(0);
                                RtcEngineManager p0 = RtcEngineManager.get();
                                p0.setMute(v0, 0);
                                }
                                AvRoomDataManager p0 = AvRoomDataManager.get();
                                if (p0.mIsNeedOpenMic == 0) {
                                RtcEngineManager p0 = RtcEngineManager.get();
                                p0.setMute(v0, 1);
                                AvRoomDataManager p0 = AvRoomDataManager.get();
                                p0.mIsNeedOpenMic = 1;
                                if (v0 != 0) {
                                StringBuilder v0 = new StringBuilder();
                                v0.append("setMicStatusByMyself ---> setRole isVideoRoom : isMicMute : ");
                                boolean v1 = p0.mRoomMicInfo.isMicMute();
                                v0.append(v1);
                                v0.append(" ; isMute : ");
                                RtcEngineManager v1 = RtcEngineManager.get();
                                boolean v1 = v1.isMute();
                                v0.append(v1);
                                String v0 = v0.toString();
                                LogUtil.d("room_log ---> IM", v0);
                                RtcEngineManager v0 = RtcEngineManager.get();
                                v0.setRole(1, 1);
                                boolean v0 = p0.mRoomMicInfo.isMicMute();
                                if (v0 == 0) { /* -> :cond_157 */ }
                                RtcEngineManager v0 = RtcEngineManager.get();
                                boolean v0 = v0.isMute();
                                if (v0 == 0) { /* -> :cond_157 */ }
                                RtcEngineManager p0 = RtcEngineManager.get();
                                p0.setBeMuted(1);
                                RtcEngineManager p0 = RtcEngineManager.get();
                                p0.setMute(1, 1);
                                boolean p0 = p0.mRoomMicInfo.isMicMute();
                                if (p0 == 0) { /* -> :cond_167 */ }
                                RtcEngineManager p0 = RtcEngineManager.get();
                                p0.setBeMutedByRemoter(1, 1);
                                RtcEngineManager p0 = RtcEngineManager.get();
                                boolean p0 = p0.isMute();
                                if (p0 == 0) { /* -> :cond_1a5 */ }
                                RtcEngineManager p0 = RtcEngineManager.get();
                                p0.setMute(1, 1);
                                } else {
                                boolean p0 = p0.mRoomMicInfo.isMicMute();
                                if (p0 == 0) { /* -> :cond_190 */ }
                                RtcEngineManager p0 = RtcEngineManager.get();
                                p0.setRole(0, 1);
                                RtcEngineManager p0 = RtcEngineManager.get();
                                p0.setBeMutedByRemoter(0, 1);
                                RtcEngineManager p0 = RtcEngineManager.get();
                                p0.setRole(0, 1);
                                RtcEngineManager p0 = RtcEngineManager.get();
                                p0.setBeMuted(0);
                                RtcEngineManager p0 = RtcEngineManager.get();
                                p0.setMute(0, 1);
                                }
                                }
                                RtcEngineManager p0 = RtcEngineManager.get();
                                p0.setEnableSpeakerphone(1);
                            }
                        }
                    }
                }
            }
        }
    }

    private com.tongdaxing.xchat_core.bean.RoomQueueInfo R() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoMyself();
        if (v0 != 0) {
            if (v0.mRoomMicInfo != 0) {
            } else {
            }
            return 0;
        }
    }

    static void a(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0, boolean p1) {
        p0.d = p1;
    }

    static com.tongdaxing.erban.libcommon.base.a b(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a c(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a d(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a e(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a f(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a g(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a h(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a i(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a j(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a k(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a l(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a m(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a n(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a o(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a p(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a q(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
        return p0.mMvpView;
    }

    static com.tongdaxing.erban.libcommon.base.a r(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
        return p0.mMvpView;
    }

    public void A(String p0, String p1, boolean p2) {
        RoomInfo v0 = this.H();
        if (v0 == 0) {
            return;
        }
        RedPacketModel v1 = this.M();
        long v2 = v0.getRoomId();
        BaseRoomDetailPresenter$21 v7 = new BaseRoomDetailPresenter$21(this);
        v1.a(v2, v3, p0, p1, p2, v7);
    }

    public void B(String p0) {
        this.A(p0, "", 0);
    }

    public void B0(long p0, long p1) {
        RoomTurntableModel v0 = this.T();
        BaseRoomDetailPresenter$34 v5 = new BaseRoomDetailPresenter$34(this);
        v0.startTurntable(p0, v2, p2, v4, v5);
    }

    public void C(int p0, j9.a p1) {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        v0.downMicroPhoneBySdk(p0, p1);
    }

    public void C0() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getRoomInfo();
        if (v0 == 0) {
            return;
        }
        RtcEngineManager v1 = RtcEngineManager.get();
        boolean v0 = v0.isVideoRoom();
        RtcEngineManager v2 = RtcEngineManager.get();
        boolean v2 = v2.isMute();
        v1.setMute(v0, (v2 ^ 1));
    }

    public void D() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 == 0) {
            a v0 = this.getMvpView();
            if (v0 != 0) {
                a v0 = this.getMvpView();
                ((b) v0).dismissDialog();
            }
            return;
        }
        BaseRoomDetailPresenter$19 v2 = new BaseRoomDetailPresenter$19(this);
        this.a.m(((b) v0), v2);
    }

    public void E(j9.a p0) {
        this.a.o(p0);
    }

    public void F() {
        this.E(0);
        a v0 = this.getMvpView();
        if (v0 != 0) {
            a v0 = this.getMvpView();
            ((b) v0).finish();
        }
    }

    public void G() {
        BaseRoomDetailPresenter$16 v1 = new BaseRoomDetailPresenter$16(this);
        this.a.p(2, v1);
    }

    public com.tongdaxing.xchat_core.bean.room.RoomInfo H() {
        RoomInfo v0 = this.a.q();
        return v0;
    }

    public long I() {
        long v0 = this.a.s();
        return v0;
    }

    public com.tongdaxing.xchat_core.bean.RoomQueueInfo J(int p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo p0 = v0.getRoomQueueMemberInfoByMicPosition(p0);
        return p0;
    }

    public com.tongdaxing.xchat_core.bean.RoomQueueInfo K() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoMyself();
        return v0;
    }

    public com.tongdaxing.xchat_core.bean.IMChatRoomMember L() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        IMChatRoomMember v0 = v0.getOwnerMember();
        return v0;
    }

    public com.kiyo.mobile.model.redpackage.RedPacketModel M() {
        if (this.e == 0) {
            RedPacketModel v0 = new RedPacketModel();
            this.e = v0;
        }
        return this.e;
    }

    public void N(long p0) {
        BaseRoomDetailPresenter$27 v1 = new BaseRoomDetailPresenter$27(this);
        this.a.B(p0, p1, v1);
    }

    public void O(long p0) {
        BaseRoomDetailPresenter$26 v1 = new BaseRoomDetailPresenter$26(this);
        this.a.C(p0, p1, v1);
    }

    public void P(long p0) {
        BaseRoomDetailPresenter$28 v1 = new BaseRoomDetailPresenter$28(this);
        this.a.D(p0, p1, v1);
    }

    public com.tongdaxing.xchat_core.bean.IMChatRoomMember Q() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        IMChatRoomMember v0 = v0.getRoomOwnerDefaultMemberInfo();
        return v0;
    }

    public void S(long p0, int p1) {
        BaseRoomDetailPresenter$25 v1 = new BaseRoomDetailPresenter$25(this);
        this.a.E(p0, p1, p2, v1);
    }

    public com.tongdaxing.xchat_core.room.model.RoomTurntableModel T() {
        if (this.c == 0) {
            RoomTurntableModel v0 = new RoomTurntableModel();
            this.c = v0;
        }
        return this.c;
    }

    public void U(long p0) {
        RoomTurntableModel v0 = this.T();
        BaseRoomDetailPresenter$35 v1 = new BaseRoomDetailPresenter$35(this);
        v0.getTurntableInfo(p0, p1, v1);
    }

    public void V() {
        RoomTurntableModel v0 = this.T();
        BaseRoomDetailPresenter$30 v1 = new BaseRoomDetailPresenter$30(this);
        v0.getTurntableInit(v1);
    }

    public void W(com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p0) {
        RoomInfo v0 = this.H();
        if (v0 == 0) {
            return;
        }
        RedPacketModel v1 = this.M();
        long v2 = v0.getRoomId();
        BaseRoomDetailPresenter$22 v0 = new BaseRoomDetailPresenter$22(this);
        v1.c(v2, v3, p0, v0);
    }

    public void X() {
        RoomInfo v0 = this.H();
        if (v0 == 0) {
            return;
        }
        RedPacketModel v1 = this.M();
        long v2 = v0.getRoomId();
        BaseRoomDetailPresenter$20 v0 = new BaseRoomDetailPresenter$20(this);
        v1.d(v2, v3, v0);
    }

    public void Y() {
        BaseRoomDetailPresenter$17 v1 = new BaseRoomDetailPresenter$17(this);
        this.a.A(v1);
    }

    public boolean Z() {
        RtcEngineManager v0 = RtcEngineManager.get();
        boolean v0 = v0.isAudienceRole();
        return v0;
    }

    public boolean a0(long p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean p0 = v0.isOnMic(p0, p1);
        return p0;
    }

    public boolean b0() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        IBaseCore v1 = CoreManager.getCore(IAuthCore.class);
        long v1 = ((IAuthCore) v1).getCurrentUid();
        boolean v0 = v0.isOnMic(v1, v2);
        return v0;
    }

    public boolean c0() {
        RtcEngineManager v0 = RtcEngineManager.get();
        boolean v0 = v0.isRemoteMute();
        return v0;
    }

    public void checkImages(String p0) {
        BaseRoomDetailPresenter$36 v1 = new BaseRoomDetailPresenter$36(this, p0);
        this.a.checkImages(p0, v1);
    }

    public boolean d0(long p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        String p0 = String.valueOf(p0, p1);
        boolean p0 = v0.isRoomAdmin(p0);
        return p0;
    }

    public boolean e0() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.isRoomAdmin();
        return v0;
    }

    public boolean f0(long p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        String p0 = String.valueOf(p0, p1);
        boolean p0 = v0.isRoomOwner(p0);
        return p0;
    }

    public boolean g0() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.isRoomOwner();
        return v0;
    }

    public void h0(long p0) {
        RoomTurntableModel v0 = this.T();
        BaseRoomDetailPresenter$33 v1 = new BaseRoomDetailPresenter$33(this);
        v0.joinTurntable(p0, p1, v1);
    }

    public void i0(long p0, int p1) {
        BaseRoomDetailPresenter$24 v1 = new BaseRoomDetailPresenter$24(this);
        this.b.A(p0, p1, p2, v1);
    }

    public void j0() {
        this.u();
        this.Y();
        this.G();
        this.X();
    }

    public void k0(boolean p0, long p1) {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        String p1 = String.valueOf(p1, p2);
        v0.markManager(p1, p0, 0);
    }

    public void l0(long p0) {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        String p0 = String.valueOf(p0, p1);
        BaseRoomDetailPresenter$7 p1 = new BaseRoomDetailPresenter$7(this);
        v0.kickMember(p0, p1);
    }

    public void m0(String p0, int p1) {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        BaseRoomDetailPresenter$8 v1 = new BaseRoomDetailPresenter$8(this);
        v0.markChatRoomMute(p0, p1, v1);
    }

    public void n0(int p0, boolean p1) {
        if (this.d != 0) {
            return;
        }
        this.d = 1;
        BaseRoomDetailPresenter$10 v1 = new BaseRoomDetailPresenter$10(this);
        this.a.O(p0, p1, v1);
    }

    public void o0(int p0, boolean p1) {
        BaseRoomDetailPresenter$9 v1 = new BaseRoomDetailPresenter$9(this);
        this.a.P(p0, p1, v1);
    }

    public void p0(long p0, boolean p1, boolean p2) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getRoomInfo();
        long v0 = v0.getRoomId();
        IMNetEaseManager v2 = IMNetEaseManager.get();
        String v3 = String.valueOf(v0, v1);
        String v4 = String.valueOf(p0, p1);
        BaseRoomDetailPresenter$3 v7 = new BaseRoomDetailPresenter$3(this, p2);
        v2.addRoomBlackList(v3, v4, p2, p3, v7);
    }

    public void q0(int p0, boolean p1) {
        BaseRoomDetailPresenter$d v1 = new BaseRoomDetailPresenter$d(this);
        this.a.Q(p0, p1, v1);
    }

    public void r0(boolean p0, long p1) {
        if (p0 != 0) {
            IMNetEaseManager p0 = IMNetEaseManager.get();
            String p1 = String.valueOf(p1, p2);
            BaseRoomDetailPresenter$4 p2 = new BaseRoomDetailPresenter$4(this);
            p0.addUserBlackList(p1, p2);
        } else {
            IMNetEaseManager p0 = IMNetEaseManager.get();
            BaseRoomDetailPresenter$5 v0 = new BaseRoomDetailPresenter$5(this);
            p0.removeUserBlackList(p1, p2, v0);
        }
    }

    public void s(String p0, String p1, boolean p2, long p3, long p4) {
        RoomTurntableModel v0 = this.T();
        BaseRoomDetailPresenter$31 v8 = new BaseRoomDetailPresenter$31(this);
        v0.addTurntable(p0, p1, p2, p3, v5, p5, v7, v8);
    }

    public void s0(int p0) {
        BaseRoomDetailPresenter$29 v1 = new BaseRoomDetailPresenter$29(this, p0);
        this.a.R(v1);
    }

    public void t(long p0, String p1) {
        BaseRoomDetailPresenter$23 v1 = new BaseRoomDetailPresenter$23(this);
        this.b.d(p0, p1, p2, v1);
    }

    public void t0() {
        BaseRoomDetailPresenter$18 v1 = new BaseRoomDetailPresenter$18(this);
        this.a.A(v1);
    }

    public void u() {
        RoomQueueInfo v0 = this.R();
        if (v0 != 0) {
            this.A0(v0);
        } else {
            boolean v0 = this.g0();
            if (v0 != 0) {
                this.q0(-1, 1);
            }
        }
    }

    public void u0(boolean p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        v0.setMinimize(p0);
    }

    public void v(long p0, com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack p1) {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        v0.fetchChatRoomMuteList(p0, p1, p2);
    }

    public void v0(String p0) {
        RoomInfo v0 = this.H();
        if (v0 != 0) {
            boolean v1 = TextUtils.isEmpty(p0);
            if (v1 == 0) {
                a v1 = this.getMvpView();
                if (v1 == 0) {
                } else {
                    boolean v1 = v0.isClosedPublicChatSwitch();
                    if (v1 != 0) {
                        a p0 = this.getMvpView();
                        String v0 = this.getString(R.string.owner_forbid_send_msg);
                        ((b) p0).toast(v0);
                        return;
                    }
                    int v1 = ((b) p0).length();
                    if (v1 > 40) {
                        a v0 = this.getMvpView();
                        int p0 = ((b) p0).length();
                        Integer p0 = Integer.valueOf(p0);
                        new Object[][1][0] = p0;
                        String p0 = this.getString(R.string.barrage_more_than_max, new Object[][1]);
                        ((b) v0).toast(p0);
                        return;
                    }
                    IBaseCore v1 = CoreManager.getCore(VersionsCore.class);
                    String v1 = ((VersionsCore) v1).getSensitiveWordData();
                    boolean v2 = b0.e(v1);
                    if (v2 == 0) {
                        boolean v1 = p0.matches(v1);
                        if (v1 != 0) {
                            a p0 = this.getMvpView();
                            ((b) p0).toast(R.string.sensitive_word_data);
                            return;
                        }
                    }
                    long v2 = R.string.sensitive_word_data.getRoomId();
                    BaseRoomDetailPresenter$12 v0 = new BaseRoomDetailPresenter$12(this);
                    this.a.Y(v2, v3, ((b) p0), v0);
                }
            }
        }
    }

    public void w(long p0, com.tongdaxing.xchat_core.bean.user.UserInfo p1, com.tongdaxing.xchat_core.bean.room.RoomInfo p2) {
        new BaseRoomDetailPresenter$6().<init>(this, p3, p0, v5, p2);
        this.a.j(p0, p1, new BaseRoomDetailPresenter$6());
    }

    public void w0(int p0, long p1) {
        long v7 = System.currentTimeMillis();
        BaseRoomDetailPresenter$b v13 = new BaseRoomDetailPresenter$b(this);
        this.a.Z(p0, p1, v4, 0, 1, v7, v8, 1, v10, 1, v12, v13);
    }

    public void x(long p0) {
        BaseRoomDetailPresenter$1 v1 = new BaseRoomDetailPresenter$1(this);
        this.a.k(p0, p1, v1);
    }

    public void x0(int p0, long p1, java.util.List p2, int p3, long p4, long p5, long p6) {
        BaseRoomDetailPresenter$c v13 = new BaseRoomDetailPresenter$c(this);
        this.a.Z(p0, p1, v4, p3, p4, p5, v8, p7, v10, p9, v12, v13);
    }

    public void y(long p0, long p1) {
        RoomTurntableModel v0 = this.T();
        BaseRoomDetailPresenter$32 v5 = new BaseRoomDetailPresenter$32(this);
        v0.closeTurntable(p0, v2, p2, v4, v5);
    }

    public void y0(String p0, com.netease.nim.uikit.ait.AitBlock p1) {
        RoomInfo v0 = this.H();
        if (v0 != 0) {
            boolean v1 = TextUtils.isEmpty(p0);
            if (v1 == 0) {
                a v1 = this.getMvpView();
                if (v1 == 0) {
                } else {
                    boolean v1 = v0.isClosedPublicChatSwitch();
                    if (v1 != 0) {
                        a p0 = this.getMvpView();
                        String p1 = this.getString(R.string.owner_forbid_send_msg);
                        ((b) p0).toast(p1);
                        return;
                    }
                    int v1 = ((b) p0).length();
                    if (Double.compare(((long) v1), 500) > 0) {
                        a p1 = this.getMvpView();
                        int p0 = ((b) p0).length();
                        Integer p0 = Integer.valueOf(p0);
                        new Object[][2][0] = p0;
                        Integer p0 = Integer.valueOf(500);
                        new Object[][2][1] = p0;
                        String p0 = this.getString(R.string.text_more_than_max, new Object[][2]);
                        ((b) p1).toast(p0);
                        return;
                    }
                    IBaseCore v1 = CoreManager.getCore(VersionsCore.class);
                    String v1 = ((VersionsCore) v1).getSensitiveWordData();
                    boolean v2 = b0.e(v1);
                    if (v2 == 0) {
                        boolean v1 = p0.matches(v1);
                        if (v1 != 0) {
                            a p0 = this.getMvpView();
                            ((b) p0).toast(R.string.sensitive_word_data);
                            return;
                        }
                    }
                    BaseRoomDetailPresenter$a v7 = new BaseRoomDetailPresenter$a(this);
                    if (R.string.sensitive_word_data != 0) {
                        boolean v1 = R.string.sensitive_word_data.isIncompleteness(((b) p0));
                        if (v1 != 0) {
                        } else {
                            IMNetEaseManager v1 = IMNetEaseManager.get();
                            long v2 = new Object[][2].getRoomId();
                            String v4 = R.string.sensitive_word_data.getAccount();
                            String v5 = R.string.sensitive_word_data.getText();
                            int v6 = R.string.sensitive_word_data.getMatchIndex();
                            v1.sendTextMsg(v2, v2, ((b) p0), v4, v5, v6, v7);
                        } else {
                            IMNetEaseManager p1 = IMNetEaseManager.get();
                            long v0 = v1.getRoomId();
                            p1.sendTextMsg(v0, v2, ((b) p0), v7);
                        }
                    }
                }
            }
        }
    }

    public void z(int p0, long p1, int p2) {
        BaseRoomDetailPresenter$15 v5 = new BaseRoomDetailPresenter$15(this);
        this.a.l(p0, p1, v3, p3, v5);
    }

    public void z0(com.tongdaxing.xchat_core.bean.UserExperienceUpdateInfo p0) {
        IMChatRoomMember v0 = this.L();
        int v1 = p0.getVideoRoomLevelSeq();
        v0.setVideoRoomExperLevel(v1);
        String v1 = p0.getVideoRoomLevelPic();
        v0.setVideoRoomExperLevelPic(v1);
        int v1 = p0.getExperienceLevelSeq();
        v0.setExperLevel(v1);
        String v1 = p0.getExperienceLevelPic();
        v0.setExperLevelPic(v1);
        int v1 = p0.getCharmLevelSeq();
        v0.setCharmLevel(v1);
        String p0 = p0.getCharmLevelPic();
        v0.setCharmLevelPic(p0);
        AvRoomDataManager p0 = AvRoomDataManager.get();
        p0.setOwnerMember(v0);
    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_framework/util/util/json/Json;>;
    class BaseRoomDetailPresenter$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$1(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((b) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((b) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, com.tongdaxing.xchat_framework.util.util.json.Json p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((b) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((b) p0).f0();
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((Json) p1));
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$10 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/String;>;
    class BaseRoomDetailPresenter$10 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$10(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            return;
        }

        public void onFinish() {
            BaseRoomDetailPresenter.a(this.a, 0);
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((String) p1));
        }

        public void onSuccess(String p0, String p1) {
            return;
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$12 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/MyCallBack<Lcom/tongdaxing/xchat_framework/im/entity/IMReportResult<Lcom/tongdaxing/xchat_core/bean/room/barrage/BarrageCountInfo;>;>;
    class BaseRoomDetailPresenter$12 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$12(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onError(Exception p0) {
            StringBuilder v0 = new StringBuilder();
            v0.append("sendBarrage onFailure: ");
            String p0 = p0.toString();
            v0.append(p0);
            String p0 = v0.toString();
            LogUtil.d(p0);
        }

        public void onResponse(com.tongdaxing.xchat_framework.im.entity.IMReportResult p0) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                boolean v0 = p0.isSuccess();
                if (v0 != 0) {
                    Object v0 = p0.getData();
                    if (v0 != 0) {
                        a v0 = this.a.getMvpView();
                        Object p0 = p0.getData();
                        int p0 = ((BarrageCountInfo) p0).getBarrageNum();
                        ((b) v0).y3(200, "", p0);
                    } else {
                        a v0 = this.a.getMvpView();
                        int v1 = p0.getErrno();
                        String p0 = p0.getErrmsg();
                        ((b) v0).y3(v1, p0, 0);
                    }
                }
            }
        }

        public void onResponse(Object p0) {
            this.onResponse(((IMReportResult) p0));
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$15 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class BaseRoomDetailPresenter$15 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$15(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((b) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                String p1 = b0.b(R.string.report_success_tip);
                ((b) p0).toast(p1);
            }
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$16 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/redpacket/ActionDialogInfo;>;>;
    class BaseRoomDetailPresenter$16 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$16(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((b) p0).L0(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((b) p0).L0(p1);
            }
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$17 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/MyCallBack<Lcom/tongdaxing/xchat_framework/im/entity/IMReportResult<Lcom/tongdaxing/xchat_core/bean/RoomManagers;>;>;
    class BaseRoomDetailPresenter$17 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$17(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onError(Exception p0) {
            return;
        }

        public void onResponse(com.tongdaxing.xchat_framework.im.entity.IMReportResult p0) {
            boolean v0 = p0.isSuccess();
            if (v0 != 0) {
                Object v0 = p0.getData();
                if (v0 != 0) {
                    Object p0 = p0.getData();
                    AvRoomDataManager v0 = AvRoomDataManager.get();
                    List v1 = ((RoomManagers) p0).getManagerAccounts();
                    long v2 = ((RoomManagers) p0).getRoomManagerVersion();
                    v0.addAdminMembers(v1, v2, v3);
                    a p0 = this.a.getMvpView();
                    if (p0 != 0) {
                        a p0 = this.a.getMvpView();
                        ((b) p0).x2();
                    }
                }
            }
        }

        public void onResponse(Object p0) {
            this.onResponse(((IMReportResult) p0));
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$18 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/MyCallBack<Lcom/tongdaxing/xchat_framework/im/entity/IMReportResult<Lcom/tongdaxing/xchat_core/bean/RoomManagers;>;>;
    class BaseRoomDetailPresenter$18 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$18(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onError(Exception p0) {
            return;
        }

        public void onResponse(com.tongdaxing.xchat_framework.im.entity.IMReportResult p0) {
            boolean v0 = p0.isSuccess();
            if (v0 != 0) {
                Object v0 = p0.getData();
                if (v0 != 0) {
                    Object p0 = p0.getData();
                    long v0 = ((RoomManagers) p0).getRoomManagerVersion();
                    AvRoomDataManager v2 = AvRoomDataManager.get();
                    long v2 = v2.readRoomManagersVersion();
                    if (Double.compare(v0, v2) != 0) {
                        AvRoomDataManager v0 = AvRoomDataManager.get();
                        List v1 = ((RoomManagers) p0).getManagerAccounts();
                        long v2 = ((RoomManagers) p0).getRoomManagerVersion();
                        v0.addAdminMembers(v1, v2, v3);
                        a p0 = this.a.getMvpView();
                        if (p0 != 0) {
                            a p0 = this.a.getMvpView();
                            ((b) p0).x2();
                        }
                    }
                }
            }
        }

        public void onResponse(Object p0) {
            this.onResponse(((IMReportResult) p0));
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$19 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/LuckyPoundGiftInfo;>;
    class BaseRoomDetailPresenter$19 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$19(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.room.LuckyPoundGiftInfo p1) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                ((b) v0).dismissDialog();
                if (p1 == 0) {
                    a p1 = this.a.getMvpView();
                    ((b) p1).toast(p0);
                } else {
                    a p0 = this.a.getMvpView();
                    ((b) p0).Z1(((b) p1));
                }
            }
        }

        public void onFailure(int p0, String p1) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                ((b) v0).dismissDialog();
                if (p0 == 182) {
                    a p0 = this.a.getMvpView();
                    LuckyPoundGiftInfo p1 = LuckyPoundGiftInfo.createError();
                    ((b) p0).Z1(p1);
                } else {
                    a p0 = this.a.getMvpView();
                    ((b) p0).toast(p1);
                }
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((LuckyPoundGiftInfo) p1));
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$20 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/lucky/LuckyBagInfo;>;
    class BaseRoomDetailPresenter$20 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$20(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((b) p0).onInitRoomLuckyBagResult(p1);
            }
        }

        public void onFailure(int p0, String p1) {
            StringBuilder v0 = new StringBuilder();
            v0.append("onFailure >> code : ");
            v0.append(p0);
            v0.append(" ; msg : ");
            v0.append(p1);
            String p0 = v0.toString();
            LogUtil.d("initRoomLuckyBag", p0);
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((LuckyBagInfo) p1));
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$21 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class BaseRoomDetailPresenter$21 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$21(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((b) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((b) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((b) p0).dismissDialog();
            }
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$22 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Integer;>;
    class BaseRoomDetailPresenter$22 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$22(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, Integer p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                int p1 = p1.intValue();
                ((b) p0).onGrabRoomLuckyBagResult(p1);
            }
        }

        public void onFailure(int p0, String p1) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                if (p0 == 10119) {
                    a p0 = this.a.getMvpView();
                    ((b) p0).onGrabRoomLuckyBagResult(0);
                } else {
                    if (((b) p0) == 10121) {
                        a p0 = this.a.getMvpView();
                        ((b) p0).toast(0);
                        a p0 = this.a.getMvpView();
                        ((b) p0).onGrabRoomLuckyBagAlreadyReceived();
                    } else {
                        a p0 = this.a.getMvpView();
                        ((b) p0).toast(0);
                        a p0 = this.a.getMvpView();
                        ((b) p0).onGrabRoomLuckyBagReset();
                    }
                }
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((Integer) p1));
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$23 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class BaseRoomDetailPresenter$23 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$23(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = BaseRoomDetailPresenter.m(this.a);
            if (p0 == 0) {
                return;
            }
            a p0 = BaseRoomDetailPresenter.n(this.a);
            ((b) p0).dismissDialog();
            a p0 = BaseRoomDetailPresenter.o(this.a);
            ((b) p0).toast(p1);
        }

        public void onSuccess(String p0, Object p1) {
            a p1 = BaseRoomDetailPresenter.b(this.a);
            if (p1 == 0) {
                return;
            }
            a p1 = BaseRoomDetailPresenter.c(this.a);
            ((b) p1).dismissDialog();
            a p1 = BaseRoomDetailPresenter.k(this.a);
            ((b) p1).h();
            a p1 = BaseRoomDetailPresenter.l(this.a);
            ((b) p1).toast(p0);
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$24 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class BaseRoomDetailPresenter$24 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$24(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = BaseRoomDetailPresenter.r(this.a);
            if (p0 == 0) {
                return;
            }
            a p0 = BaseRoomDetailPresenter.d(this.a);
            ((b) p0).toast(p1);
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = BaseRoomDetailPresenter.p(this.a);
            if (p0 == 0) {
                return;
            }
            a p0 = BaseRoomDetailPresenter.q(this.a);
            ((b) p0).toast("重置成功");
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$25 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class BaseRoomDetailPresenter$25 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$25(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            return;
        }

        public void onSuccess(String p0, Object p1) {
            return;
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$26 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/level/RoomLevelInfo;>;
    class BaseRoomDetailPresenter$26 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$26(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.room.level.RoomLevelInfo p1) {
            if (p1 != 0) {
                a p0 = this.a.getMvpView();
                if (p0 != 0) {
                    a p0 = this.a.getMvpView();
                    ((b) p0).U(p1);
                }
            }
        }

        public void onFailure(int p0, String p1) {
            a p0 = BaseRoomDetailPresenter.e(this.a);
            if (p0 == 0) {
                return;
            }
            a p0 = BaseRoomDetailPresenter.f(this.a);
            ((b) p0).toast(p1);
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((RoomLevelInfo) p1));
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$27 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/level/RoomLevelTaskInfo;>;
    class BaseRoomDetailPresenter$27 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$27(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.room.level.RoomLevelTaskInfo p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((b) p0).M0(p1);
            }
        }

        public void onFailure(int p0, String p1) {
            a p0 = BaseRoomDetailPresenter.g(this.a);
            if (p0 == 0) {
                return;
            }
            a p0 = BaseRoomDetailPresenter.h(this.a);
            ((b) p0).toast(p1);
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((RoomLevelTaskInfo) p1));
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$28 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/level/RoomLevelRewardInfo;>;
    class BaseRoomDetailPresenter$28 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$28(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.room.level.RoomLevelRewardInfo p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((b) p0).N(p1);
            }
        }

        public void onFailure(int p0, String p1) {
            a p0 = BaseRoomDetailPresenter.i(this.a);
            if (p0 == 0) {
                return;
            }
            a p0 = BaseRoomDetailPresenter.j(this.a);
            ((b) p0).toast(p1);
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((RoomLevelRewardInfo) p1));
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$29 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class BaseRoomDetailPresenter$29 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final int a;
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter b;

        BaseRoomDetailPresenter$29(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0, int p1) {
            this.b = p0;
            this.a = p1;
            super();
        }

        public void onFailure(int p0, String p1) {
            return;
        }

        public void onSuccess(String p0, Object p1) {
            this.b.C(this.a, 0);
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$3 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/MyCallBack<Lcom/tongdaxing/xchat_framework/im/entity/IMReportResult<Ljava/lang/Object;>;>;
    class BaseRoomDetailPresenter$3 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack {
        final boolean a;
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter b;

        BaseRoomDetailPresenter$3(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0, boolean p1) {
            this.b = p0;
            this.a = p1;
            super();
        }

        public void onError(Exception p0) {
            a v0 = this.b.getMvpView();
            if (v0 != 0) {
                a v0 = this.b.getMvpView();
                String p0 = p0.getMessage();
                ((b) v0).toast(p0);
            }
        }

        public void onResponse(com.tongdaxing.xchat_framework.im.entity.IMReportResult p0) {
            a v0 = this.b.getMvpView();
            if (v0 != 0) {
                boolean v0 = p0.isSuccess();
                if (v0 != 0) {
                    if (this.a != 0) {
                        a p0 = this.b.getMvpView();
                        String v0 = this.b.getString(R.string.add_to_room_black_list_success);
                        ((b) p0).toast(v0);
                    } else {
                        a p0 = this.b.getMvpView();
                        String v0 = this.b.getString(R.string.black_operate_success);
                        ((b) p0).toast(v0);
                        a v0 = this.b.getMvpView();
                        StringBuilder v1 = new StringBuilder();
                        int v2 = ((b) p0).getErrno();
                        v1.append(v2);
                        v1.append(" : ");
                        String p0 = ((b) p0).getErrmsg();
                        v1.append(p0);
                        String p0 = v1.toString();
                        ((b) v0).toast(p0);
                    }
                }
            }
        }

        public void onResponse(Object p0) {
            this.onResponse(((IMReportResult) p0));
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$30 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/turntable/TurntableCreateInfo;>;
    class BaseRoomDetailPresenter$30 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$30(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.room.turntable.TurntableCreateInfo p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((b) p0).dismissDialog();
                if (p1 == 0) {
                    a p0 = this.a.getMvpView();
                    ((b) p0).toast(R.string.turntable_game_in);
                } else {
                    a p0 = this.a.getMvpView();
                    ((b) p0).o2(R.string.turntable_game_in);
                }
            }
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((b) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((b) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((TurntableCreateInfo) p1));
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$31 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/turntable/TurntableDetails;>;
    class BaseRoomDetailPresenter$31 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$31(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p1) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                ((b) v0).dismissDialog();
                if (p1 == 0) {
                    a p1 = this.a.getMvpView();
                    ((b) p1).toast(p0);
                } else {
                    a p0 = this.a.getMvpView();
                    ((b) p0).u2(((b) p1));
                }
            }
        }

        public void onFailure(int p0, String p1) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                ((b) v0).dismissDialog();
                if (p0 == 10062) {
                    a p0 = this.a.getMvpView();
                    ((b) p0).h0();
                } else {
                    a p0 = this.a.getMvpView();
                    ((b) p0).toast(p1);
                }
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((TurntableDetails) p1));
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$32 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class BaseRoomDetailPresenter$32 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$32(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((b) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((b) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((b) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((b) p0).O0();
            }
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$33 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/turntable/TurntableDetails;>;
    class BaseRoomDetailPresenter$33 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$33(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p1) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                ((b) v0).dismissDialog();
                if (p1 == 0) {
                    a p1 = this.a.getMvpView();
                    ((b) p1).toast(p0);
                } else {
                    a p0 = this.a.getMvpView();
                    ((b) p0).c1(((b) p1));
                }
            }
        }

        public void onFailure(int p0, String p1) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                ((b) v0).dismissDialog();
                if (p0 == 10062) {
                    a p0 = this.a.getMvpView();
                    ((b) p0).h0();
                } else {
                    a p0 = this.a.getMvpView();
                    ((b) p0).toast(p1);
                }
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((TurntableDetails) p1));
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$34 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class BaseRoomDetailPresenter$34 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$34(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                ((b) v0).dismissDialog();
                if (p0 == 10062) {
                    a p0 = this.a.getMvpView();
                    ((b) p0).h0();
                } else {
                    a p0 = this.a.getMvpView();
                    ((b) p0).toast(p1);
                }
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((b) p0).dismissDialog();
            }
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$35 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/turntable/TurntableDetails;>;
    class BaseRoomDetailPresenter$35 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$35(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p1) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                if (p1 == 0) {
                    a p1 = this.a.getMvpView();
                    ((b) p1).toast(p0);
                } else {
                    a p0 = this.a.getMvpView();
                    ((b) p0).c1(((b) p1));
                }
            }
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((b) p0).O0();
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((TurntableDetails) p1));
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$36 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/CheckImageInfo;>;
    class BaseRoomDetailPresenter$36 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final String a;
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter b;

        BaseRoomDetailPresenter$36(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0, String p1) {
            this.b = p0;
            this.a = p1;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.b.getMvpView();
            if (p0 != 0) {
                CheckImageInfo p0 = new CheckImageInfo();
                p0.setErrmsg(p1);
                a p1 = this.b.getMvpView();
                ((b) p1).checkImagesResult(this.a, p0);
            }
        }

        public void onSuccess(String p0, com.tongdaxing.xchat_core.bean.CheckImageInfo p1) {
            a p0 = this.b.getMvpView();
            if (p0 != 0) {
                if (p1 == 0) {
                    CheckImageInfo p1 = new CheckImageInfo();
                }
                a p0 = this.b.getMvpView();
                ((b) p0).checkImagesResult(this.a, p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((CheckImageInfo) p1));
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$4 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class BaseRoomDetailPresenter$4 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$4(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                StringBuilder v1 = new StringBuilder();
                v1.append(p0);
                v1.append(" : ");
                v1.append(p1);
                String p0 = v1.toString();
                ((b) v0).toast(p0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                String p1 = this.a.getString(R.string.ad_to_personal_black_list_success);
                ((b) p0).toast(p1);
            }
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$5 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class BaseRoomDetailPresenter$5 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$5(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                StringBuilder v1 = new StringBuilder();
                v1.append(p0);
                v1.append(" : ");
                v1.append(p1);
                String p0 = v1.toString();
                ((b) v0).toast(p0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                String p1 = this.a.getString(R.string.remove_to_personal_black_list);
                ((b) p0).toast(p1);
            }
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$6 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_framework/util/util/json/Json;>;
    class BaseRoomDetailPresenter$6 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.tongdaxing.xchat_core.bean.room.RoomInfo a;
        final long b;
        final com.tongdaxing.xchat_core.bean.user.UserInfo c;
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter d;

        BaseRoomDetailPresenter$6(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1, long p2, com.tongdaxing.xchat_core.bean.user.UserInfo p3) {
            this.d = p0;
            this.a = p1;
            this.b = p2;
            this.c = p4;
            super();
        }

        public void onFailure(int p0, String p1) {
            a v0 = this.d.getMvpView();
            if (v0 != 0) {
                a v0 = this.d.getMvpView();
                StringBuilder v1 = new StringBuilder();
                v1.append(p0);
                v1.append(" ");
                v1.append(p1);
                String p0 = v1.toString();
                ((b) v0).toast(p0);
            }
        }

        public void onSuccess(String p0, com.tongdaxing.xchat_framework.util.util.json.Json p1) {
            a p0 = this.d.getMvpView();
            if (p0 != 0) {
                boolean p0 = p1.boo("inBlacklist");
                boolean p1 = this.a.isVideoRoom();
                if (p1 != 0) {
                    a p1 = this.d.getMvpView();
                    ((b) p1).W2(this.b, v1, p0);
                } else {
                    a p1 = this.d.getMvpView();
                    ((b) p1).s2(this.b, v1, p0, this.c);
                }
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((Json) p1));
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$7 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/MyCallBack<Lcom/tongdaxing/xchat_framework/util/util/json/Json;>;
    class BaseRoomDetailPresenter$7 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$7(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onError(Exception p0) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                String p0 = p0.getMessage();
                ((b) v0).toast(p0);
            }
        }

        public void onResponse(com.tongdaxing.xchat_framework.util.util.json.Json p0) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                if (p0 != 0) {
                    int v0 = p0.num("errno");
                    if (v0 != 0) {
                        a v0 = this.a.getMvpView();
                        String p0 = p0.str("errmsg");
                        ((b) v0).toast(p0);
                    }
                }
            }
        }

        public void onResponse(Object p0) {
            this.onResponse(((Json) p0));
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$8 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/MyCallBack<Lcom/tongdaxing/xchat_framework/util/util/json/Json;>;
    class BaseRoomDetailPresenter$8 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$8(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onError(Exception p0) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                String p0 = p0.toString();
                ((b) v0).toast(p0);
            }
        }

        public void onResponse(com.tongdaxing.xchat_framework.util.util.json.Json p0) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                if (p0 != 0) {
                    int v0 = p0.num("errno");
                    if (v0 == 0) {
                    } else {
                        a v0 = this.a.getMvpView();
                        String p0 = p0.str("errmsg");
                        ((b) v0).toast(p0);
                    }
                }
            }
        }

        public void onResponse(Object p0) {
            this.onResponse(((Json) p0));
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$9 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class BaseRoomDetailPresenter$9 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$9(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((b) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            return;
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$a ===
    // Source file: SourceFile
    class BaseRoomDetailPresenter$a extends j9.a {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$a(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(com.tongdaxing.xchat_framework.util.util.json.Json p0) {
            b.c("room_send_gift");
            a v0 = this.a.getMvpView();
            if (v0 == 0) {
                return;
            }
            IMReportBean v0 = new IMReportBean(p0);
            ReportData p0 = v0.getReportData();
            if (p0.errno != 0) {
                ReportData p0 = v0.getReportData();
                if (p0.errno == 100406) {
                    a p0 = this.a.getMvpView();
                    String v0 = this.a.getString(R.string.you_have_been_muted);
                    ((b) p0).toast(v0);
                } else {
                    if (((b) p0) == 100407) {
                        a p0 = this.a.getMvpView();
                        ReportData v0 = v0.getReportData();
                        ((b) p0).toast(v0.errmsg);
                    }
                }
            }
        }

        public void onFail(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((b) p0).toast(p1);
            }
        }

        public void onSuccess(Object p0) {
            this.a(((Json) p0));
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$b ===
    // Source file: SourceFile
    class BaseRoomDetailPresenter$b extends j9.a {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$b(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(Boolean p0) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((b) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((b) p0).d3();
            }
        }

        public void onFail(int p0, String p1) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                ((b) v0).dismissDialog();
                if (p0 != 2103) {
                    if (p0 != 8018) {
                        a p0 = this.a.getMvpView();
                        ((b) p0).toast(p1);
                    } else {
                        a p0 = this.a.getMvpView();
                        ((b) p0).S1();
                        a p0 = this.a.getMvpView();
                        ((b) p0).C0();
                    }
                }
            }
        }

        public void onSuccess(Object p0) {
            this.a(((Boolean) p0));
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$c ===
    // Source file: SourceFile
    class BaseRoomDetailPresenter$c extends j9.a {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$c(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(Boolean p0) {
            if (p0 != 0) {
                boolean p0 = p0.booleanValue();
                if (p0 != 0) {
                    this.a.getMvpView();
                }
            }
        }

        public void onFail(int p0, String p1) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                if (p0 != 2103) {
                    if (p0 != 8018) {
                        a p0 = this.a.getMvpView();
                        ((b) p0).toast(p1);
                    } else {
                        a p0 = this.a.getMvpView();
                        ((b) p0).S1();
                        a p0 = this.a.getMvpView();
                        ((b) p0).h0();
                    }
                }
            }
        }

        public void onSuccess(Object p0) {
            this.a(((Boolean) p0));
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailPresenter$d ===
    // Source file: SourceFile
    class BaseRoomDetailPresenter$d extends j9.a {
        final com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter a;

        BaseRoomDetailPresenter$d(com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0) {
            return;
        }

        public void onFail(int p0, String p1) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                ((b) v0).dismissDialog();
                if (p0 == 2103) {
                    a p0 = this.a.getMvpView();
                    ((b) p0).h0();
                } else {
                    a p0 = this.a.getMvpView();
                    ((b) p0).toast(p1);
                }
            }
        }

        public void onSuccess(Object p0) {
            this.a(((String) p0));
        }

    }
}
