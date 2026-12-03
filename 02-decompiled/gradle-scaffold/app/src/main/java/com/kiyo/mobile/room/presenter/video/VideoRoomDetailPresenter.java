package com.kiyo.mobile.room.presenter.video;

import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.presenter.redpackage.IRedPackageView;
import com.kiyo.mobile.room.model.EnterFailCode;
import com.kiyo.mobile.room.model.RoomModel;
import com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.base.b;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.ApiResponse;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack;
import com.tongdaxing.erban.libcommon.net.rxnet.client.OkHttpManager;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo;
import com.tongdaxing.xchat_core.bean.room.RoomTicketInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import java.util.List;
import m9.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/room/presenter/base/BaseRoomDetailPresenter<Lcom/kiyo/mobile/room/presenter/video/e;>;
public class VideoRoomDetailPresenter extends com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter {
    private com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo f;

    public VideoRoomDetailPresenter() {
        super();
    }

    static com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo D0(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
        return p0.f;
    }

    static void E0(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0, com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo p1) {
        p0.f = p1;
    }

    private void o1(int p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        v0.setMicroType(p0);
    }

    public void F0(int p0) {
        this.o1(p0);
        VideoRoomDetailPresenter$2 v1 = new VideoRoomDetailPresenter$2(this, p0);
        this.a.b(p0, v1);
    }

    public void G0(long p0, String p1) {
        VideoRoomDetailPresenter$7 v1 = new VideoRoomDetailPresenter$7(this);
        this.a.c(p0, p1, p2, v1);
    }

    public void H0() {
        VideoRoomDetailPresenter$3 v1 = new VideoRoomDetailPresenter$3(this);
        this.a.d(v1);
    }

    public void I0() {
        VideoRoomDetailPresenter$17 v1 = new VideoRoomDetailPresenter$17(this);
        this.a.e(v1);
    }

    public void J0(int p0, boolean p1) {
        VideoRoomDetailPresenter$23 v1 = new VideoRoomDetailPresenter$23(this);
        this.a.f(p0, p1, v1);
    }

    public void K0(boolean p0, int p1) {
        VideoRoomDetailPresenter$20 v1 = new VideoRoomDetailPresenter$20(this);
        this.a.g(p0, p1, v1);
    }

    public void L0(boolean p0, int p1, com.tongdaxing.xchat_core.bean.room.RoomInfo p2) {
        VideoRoomDetailPresenter$11 v1 = new VideoRoomDetailPresenter$11(this);
        this.a.h(p0, p1, p2, v1);
    }

    public void M0(com.tongdaxing.xchat_core.bean.room.RoomInfo p0, com.tongdaxing.xchat_core.bean.gift.GiftInfo p1) {
        VideoRoomDetailPresenter$12 v1 = new VideoRoomDetailPresenter$12(this, p0, p1);
        this.a.i(p0, v1);
    }

    public void N0(boolean p0) {
        RoomInfo v0 = this.H();
        if (v0 != 0) {
            if (p0 != 0) {
                AvRoomDataManager p0 = AvRoomDataManager.get();
                RoomQueueInfo p0 = p0.getRoomQueueMemberInfoByMicPosition(1);
                if (p0 != 0) {
                    IMChatRoomMember v4 = p0.getChatRoomMember();
                }
                StringBuilder p0 = new StringBuilder();
                p0.append("render pk customer is error, ");
                if (v4 == 0) {
                } else {
                    StringBuilder v1 = new StringBuilder();
                    v1.append(" micPosition is ");
                    String v3 = v4.getAccount();
                    v1.append(v3);
                    v1.append(" ; nick is ");
                    String v2 = v4.getNick();
                    v1.append(v2);
                    String v1 = v1.toString();
                }
                p0.append(v1);
                String p0 = p0.toString();
            } else {
                AvRoomDataManager p0 = AvRoomDataManager.get();
                RoomQueueInfo p0 = p0.getRoomQueueMemberInfoByMicPosition(-1);
                if (p0 != 0) {
                    IMChatRoomMember v4 = p0.getChatRoomMember();
                }
                StringBuilder p0 = new StringBuilder();
                p0.append("render roomOwner is error, ");
                if (v4 == 0) {
                } else {
                    StringBuilder v1 = new StringBuilder();
                    v1.append(v3);
                    String v3 = v4.getAccount();
                    v1.append(v3);
                    v1.append(v2);
                    String v2 = v4.getNick();
                    v1.append(v2);
                    String v1 = v1.toString();
                }
                p0.append(v1);
                String p0 = p0.toString();
            }
            long v2 = v0.getUid();
            int v4 = v0.getType();
            this.a.n(v2, v3, v4, EnterFailCode.RenderError, p0);
        }
    }

    public boolean O0() {
        RoomInfo v0 = this.H();
        if (v0 == 0) {
            return 0;
        }
        boolean v0 = 0.isOpenFeeRoom();
        return v0;
    }

    public void P0(boolean p0) {
        VideoRoomDetailPresenter$1 v1 = new VideoRoomDetailPresenter$1(this, p0);
        this.a.t(v1);
    }

    public void Q0() {
        VideoRoomDetailPresenter$4 v1 = new VideoRoomDetailPresenter$4(this);
        this.a.v(v1);
    }

    public void R0(int p0) {
        VideoRoomDetailPresenter$21 v1 = new VideoRoomDetailPresenter$21(this);
        this.a.w(p0, 20, v1);
    }

    public void S0() {
        VideoRoomDetailPresenter$22 v1 = new VideoRoomDetailPresenter$22(this);
        this.a.w(1, 0, v1);
    }

    public void T0() {
        VideoRoomDetailPresenter$8 v1 = new VideoRoomDetailPresenter$8(this);
        this.a.x(v1);
    }

    public void U0(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        VideoRoomDetailPresenter$9 v1 = new VideoRoomDetailPresenter$9(this);
        this.a.y(p0, 1, 3, v1);
    }

    public void V0(com.tongdaxing.xchat_core.bean.room.RoomInfo p0, int p1) {
        VideoRoomDetailPresenter$10 v1 = new VideoRoomDetailPresenter$10(this);
        this.a.y(p0, p1, 20, v1);
    }

    public void W0() {
        VideoRoomDetailPresenter$15 v1 = new VideoRoomDetailPresenter$15(this);
        this.a.G(v1);
    }

    public boolean X0() {
        UserInfo v0 = this.getCurrentUserInfo();
        if (v0 == 0) {
            return 0;
        }
        boolean v0 = 0.isAnchor();
        return v0;
    }

    public boolean Y0() {
        RoomInfo v0 = this.H();
        if (v0 == 0) {
            return 0;
        }
        boolean v0 = 0.isFreeMicroState();
        return v0;
    }

    public boolean Z0() {
        Object v0 = b.a("room_is_lian_micro_used", Boolean.FALSE);
        boolean v0 = ((Boolean) v0).booleanValue();
        return v0;
    }

    public void a1(long p0) {
        VideoRoomDetailPresenter$6 v1 = new VideoRoomDetailPresenter$6(this);
        this.a.I(p0, p1, v1);
    }

    public void b1(boolean p0, int p1) {
        VideoRoomDetailPresenter$13 v1 = new VideoRoomDetailPresenter$13(this);
        this.a.J(p0, p1, v1);
    }

    public void c1(boolean p0) {
        VideoRoomDetailPresenter$24 v1 = new VideoRoomDetailPresenter$24(this);
        this.a.L(p0, v1);
    }

    public void d1(int p0) {
        VideoRoomDetailPresenter$25 v1 = new VideoRoomDetailPresenter$25(this, p0);
        this.a.M(v1);
    }

    public void e1(com.tongdaxing.xchat_core.bean.room.MicroApplyInfo p0, int p1, boolean p2) {
        VideoRoomDetailPresenter$26 v1 = new VideoRoomDetailPresenter$26(this, p1);
        this.a.K(p0, p2, v1);
    }

    public void f1() {
        RoomInfo v0 = this.H();
        if (v0 != 0) {
            int v0 = v0.getType();
        } else {
        }
        VideoRoomDetailPresenter$30 v2 = new VideoRoomDetailPresenter$30(this);
        this.a.N(6, v2);
    }

    public void g1(com.tongdaxing.xchat_core.bean.home.HomeRoom p0) {
        VideoRoomDetailPresenter$29 v1 = new VideoRoomDetailPresenter$29(this);
        this.a.S(p0, v1);
    }

    public void h1(com.tongdaxing.xchat_core.bean.home.HomeRoom p0) {
        VideoRoomDetailPresenter$27 v1 = new VideoRoomDetailPresenter$27(this, p0);
        this.a.T(p0, v1);
    }

    public void i1(com.tongdaxing.xchat_core.bean.home.HomeRoom p0) {
        VideoRoomDetailPresenter$28 v1 = new VideoRoomDetailPresenter$28(this);
        this.a.U(p0, v1);
    }

    public void j1(String p0, int p1) {
        VideoRoomDetailPresenter$14 v1 = new VideoRoomDetailPresenter$14(this);
        this.a.W(p0, p1, v1);
    }

    public void k1() {
        VideoRoomDetailPresenter$19 v1 = new VideoRoomDetailPresenter$19(this);
        this.a.X(v1);
    }

    public void l1(boolean p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        v0.setApplyLianMicro(p0);
    }

    public void m1(boolean p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        v0.setInLianMicro(p0);
    }

    public void n1(boolean p0) {
        Boolean p0 = Boolean.valueOf(p0);
        b.b("room_is_lian_micro_used", p0);
    }

    public void p1() {
        VideoRoomDetailPresenter$16 v1 = new VideoRoomDetailPresenter$16(this);
        this.a.b0(v1);
    }

    public void q1(boolean p0) {
        VideoRoomDetailPresenter$18 v1 = new VideoRoomDetailPresenter$18(this);
        this.a.c0(p0, v1);
    }

    public void r1(long p0) {
        VideoRoomDetailPresenter$5 v1 = new VideoRoomDetailPresenter$5(this);
        this.a.d0(p0, p1, v1);
    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/LianMicroStatusInfo;>;
    class VideoRoomDetailPresenter$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final boolean a;
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter b;

        VideoRoomDetailPresenter$1(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0, boolean p1) {
            this.b = p0;
            this.a = p1;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo p1) {
            a p0 = this.b.getMvpView();
            if (p0 != 0) {
                if (p1 != 0) {
                    VideoRoomDetailPresenter.E0(this.b, p1);
                    int p0 = p1.getStatus();
                    if (p0 != 0) {
                        if (p0 != 1) {
                            if (p0 != 2) {
                                if (p0 != 3) {
                                } else {
                                    this.b.l1(0);
                                    this.b.m1(1);
                                    if (this.a != 0) {
                                    a p0 = this.b.getMvpView();
                                    ((e) p0).v0();
                                    a p0 = this.b.getMvpView();
                                    String p1 = this.b.getString(R.string.connecting_live);
                                    ((e) p0).toast(p1);
                                    this.b.l1(0);
                                    int p0 = p1.getStatus();
                                    if (p0 == R.string.connecting_live) {
                                    this.b.l1(1);
                                    }
                                    this.b.m1(0);
                                    if (this.a != 0) {
                                    a p0 = this.b.getMvpView();
                                    ((e) p0).l3(p1);
                                    }
                                    }
                                }
                                a p0 = this.b.getMvpView();
                                ((e) p0).p2();
                                this.onFailure(-1, OkHttpManager.DEFAULT_MSG_ERROR);
                            }
                        }
                    }
                }
            }
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.b.getMvpView();
            if (p0 != 0) {
                a p0 = this.b.getMvpView();
                ((e) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((LianMicroStatusInfo) p1));
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$10 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/RoomTicketInfo;>;
    class VideoRoomDetailPresenter$10 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter a;

        VideoRoomDetailPresenter$10(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.room.RoomTicketInfo p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                List p1 = p1.getRecords();
                ((e) p0).k(p1);
            }
        }

        public void onFailure(int p0, String p1) {
            this.a(p1, 0);
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((RoomTicketInfo) p1));
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$11 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class VideoRoomDetailPresenter$11 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter a;

        VideoRoomDetailPresenter$11(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((e) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).dismissDialog();
            }
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$12 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Boolean;>;
    class VideoRoomDetailPresenter$12 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.tongdaxing.xchat_core.bean.room.RoomInfo a;
        final com.tongdaxing.xchat_core.bean.gift.GiftInfo b;
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter c;

        VideoRoomDetailPresenter$12(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1, com.tongdaxing.xchat_core.bean.gift.GiftInfo p2) {
            this.c = p0;
            this.a = p1;
            this.b = p2;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.c.getMvpView();
            if (p0 != 0) {
                a p0 = this.c.getMvpView();
                long v0 = this.a.getUid();
                ((e) p0).v(v0, v1, this.b);
            }
        }

        public void onSuccess(String p0, Boolean p1) {
            a p0 = this.c.getMvpView();
            if (p0 != 0) {
                if (p1 != 0) {
                    boolean p0 = p1.booleanValue();
                    if (p0 == 0) {
                        a p0 = this.c.getMvpView();
                        long v0 = this.a.getUid();
                        ((e) p0).v(v0, v1, this.b);
                    }
                }
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((Boolean) p1));
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$13 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class VideoRoomDetailPresenter$13 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter a;

        VideoRoomDetailPresenter$13(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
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

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$14 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/MyCallBack<Lcom/tongdaxing/erban/libcommon/net/ApiResponse<Ljava/lang/Long;>;>;
    class VideoRoomDetailPresenter$14 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack {
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter a;

        VideoRoomDetailPresenter$14(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onError(Exception p0) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                ((e) v0).dismissDialog();
                a v0 = this.a.getMvpView();
                String p0 = p0.getMessage();
                ((e) v0).toast(p0);
            }
        }

        public void onResponse(com.tongdaxing.erban.libcommon.net.ApiResponse p0) {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                ((e) v0).dismissDialog();
                boolean v0 = p0.isSuccess();
                if (v0 != 0) {
                    a p0 = this.a.getMvpView();
                    ((e) p0).G2();
                } else {
                    Integer v0 = ((e) p0).getResponseCode();
                    int v0 = v0.intValue();
                    if (v0 != 10094) {
                        Integer v0 = ((e) p0).getResponseCode();
                        int v0 = v0.intValue();
                        if (v0 == 10573) {
                        } else {
                            Integer v0 = ((e) p0).getResponseCode();
                            int v0 = v0.intValue();
                            if (v0 == 10124) {
                                a v0 = this.a.getMvpView();
                                Object p0 = ((e) p0).getResponseData();
                                ((e) v0).e2(((Long) p0));
                            } else {
                                Integer v0 = ((Long) p0).getResponseCode();
                                int v0 = v0.intValue();
                                if (v0 == 10085) {
                                    a v0 = this.a.getMvpView();
                                    String p0 = ((Long) p0).getMessage();
                                    ((e) v0).p(p0);
                                } else {
                                    a v0 = this.a.getMvpView();
                                    String p0 = p0.getMessage();
                                    ((e) v0).toast(p0);
                                    a v0 = this.a.getMvpView();
                                    ((e) v0).l0();
                                    a v0 = this.a.getMvpView();
                                    String p0 = p0.getMessage();
                                    ((e) v0).toast(p0);
                                }
                            }
                        }
                    }
                }
            }
        }

        public void onResponse(Object p0) {
            this.onResponse(((ApiResponse) p0));
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$15 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/room/prepare/LivePrepareInfo;>;>;
    class VideoRoomDetailPresenter$15 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter a;

        VideoRoomDetailPresenter$15(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((e) p0).toast(p1);
                a p0 = this.a.getMvpView();
                ((e) p0).r2(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((e) p0).r2(p1);
            }
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$16 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class VideoRoomDetailPresenter$16 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter a;

        VideoRoomDetailPresenter$16(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((e) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((e) p0).m1();
            }
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$17 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class VideoRoomDetailPresenter$17 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter a;

        VideoRoomDetailPresenter$17(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((e) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((e) p0).R1();
            }
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$18 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class VideoRoomDetailPresenter$18 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter a;

        VideoRoomDetailPresenter$18(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((e) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).dismissDialog();
            }
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$19 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class VideoRoomDetailPresenter$19 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter a;

        VideoRoomDetailPresenter$19(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            StringBuilder v0 = new StringBuilder();
            v0.append("onFailure --> code : ");
            v0.append(p0);
            v0.append(" ; msg : ");
            v0.append(p1);
            String p0 = v0.toString();
            LogUtil.i("room_log ---> IM", p0);
        }

        public void onSuccess(String p0, Object p1) {
            LogUtil.i("room_log ---> IM", "onSuccess");
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$2 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class VideoRoomDetailPresenter$2 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final int a;
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter b;

        VideoRoomDetailPresenter$2(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0, int p1) {
            this.b = p0;
            this.a = p1;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.b.getMvpView();
            if (p0 != 0) {
                a p0 = this.b.getMvpView();
                ((e) p0).toast(p1);
                LianMicroStatusInfo p0 = VideoRoomDetailPresenter.D0(this.b);
                if (p0 == 0) {
                    LianMicroStatusInfo p1 = new LianMicroStatusInfo();
                    VideoRoomDetailPresenter.E0(this.b, p1);
                }
                LianMicroStatusInfo p0 = VideoRoomDetailPresenter.D0(this.b);
                p0.setStatus(0);
                a p0 = this.b.getMvpView();
                LianMicroStatusInfo p1 = VideoRoomDetailPresenter.D0(this.b);
                ((e) p0).l3(p1);
            }
        }

        public void onFinish() {
            a v0 = this.b.getMvpView();
            if (v0 != 0) {
                a v0 = this.b.getMvpView();
                ((e) v0).dismissDialog();
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.b.getMvpView();
            if (p0 != 0) {
                this.b.l1(1);
                a p0 = this.b.getMvpView();
                ((e) p0).p2();
                LianMicroStatusInfo p0 = VideoRoomDetailPresenter.D0(this.b);
                if (p0 == 0) {
                    LianMicroStatusInfo p1 = new LianMicroStatusInfo();
                    VideoRoomDetailPresenter.E0(this.b, p1);
                }
                LianMicroStatusInfo p0 = VideoRoomDetailPresenter.D0(this.b);
                p0.setStatus(2);
                LianMicroStatusInfo p0 = VideoRoomDetailPresenter.D0(this.b);
                p0.setType(this.a);
                a p0 = this.b.getMvpView();
                LianMicroStatusInfo p1 = VideoRoomDetailPresenter.D0(this.b);
                ((e) p0).l3(p1);
            }
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$20 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class VideoRoomDetailPresenter$20 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter a;

        VideoRoomDetailPresenter$20(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((e) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).dismissDialog();
            }
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$21 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/RoomMicroApplyInfo;>;
    class VideoRoomDetailPresenter$21 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter a;

        VideoRoomDetailPresenter$21(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                if (p1 == 0) {
                } else {
                    List p1 = 0.getApplyList();
                }
                ((e) p0).D3(p1);
            }
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).D3(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((RoomMicroApplyInfo) p1));
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$22 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/RoomMicroApplyInfo;>;
    class VideoRoomDetailPresenter$22 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter a;

        VideoRoomDetailPresenter$22(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).m(p1);
            }
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).D3(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((RoomMicroApplyInfo) p1));
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$23 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class VideoRoomDetailPresenter$23 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter a;

        VideoRoomDetailPresenter$23(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((e) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).dismissDialog();
            }
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$24 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class VideoRoomDetailPresenter$24 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter a;

        VideoRoomDetailPresenter$24(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((e) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).dismissDialog();
                AvRoomDataManager p0 = AvRoomDataManager.get();
                p0.setApplyMicroInMultiVideoRoom(1);
                a p0 = this.a.getMvpView();
                ((e) p0).X2();
            }
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$25 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class VideoRoomDetailPresenter$25 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final int a;
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter b;

        VideoRoomDetailPresenter$25(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0, int p1) {
            this.b = p0;
            this.a = p1;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.b.getMvpView();
            if (p0 != 0) {
                a p0 = this.b.getMvpView();
                ((e) p0).dismissDialog();
                a p0 = this.b.getMvpView();
                ((e) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.b.getMvpView();
            if (p0 != 0) {
                a p0 = this.b.getMvpView();
                ((e) p0).dismissDialog();
                AvRoomDataManager p0 = AvRoomDataManager.get();
                p0.setApplyMicroInMultiVideoRoom(0);
                a p0 = this.b.getMvpView();
                ((e) p0).j3(this.a);
            }
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$26 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class VideoRoomDetailPresenter$26 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final int a;
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter b;

        VideoRoomDetailPresenter$26(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0, int p1) {
            this.b = p0;
            this.a = p1;
            super();
        }

        public void onFailure(int p0, String p1) {
            a v0 = this.b.getMvpView();
            if (v0 != 0) {
                a v0 = this.b.getMvpView();
                ((e) v0).toast(p1);
                if (p0 != 603) {
                    if (p0 == 10114) {
                        a p0 = this.b.getMvpView();
                        ((e) p0).Z(this.a);
                    }
                }
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.b.getMvpView();
            if (p0 != 0) {
                a p0 = this.b.getMvpView();
                ((e) p0).Z(this.a);
            }
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$27 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class VideoRoomDetailPresenter$27 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.tongdaxing.xchat_core.bean.home.HomeRoom a;
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter b;

        VideoRoomDetailPresenter$27(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0, com.tongdaxing.xchat_core.bean.home.HomeRoom p1) {
            this.b = p0;
            this.a = p1;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.b.getMvpView();
            if (p0 != 0) {
                a p0 = this.b.getMvpView();
                ((e) p0).dismissDialog();
                a p0 = this.b.getMvpView();
                ((e) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.b.getMvpView();
            if (p0 != 0) {
                a p0 = this.b.getMvpView();
                ((e) p0).dismissDialog();
                a p0 = this.b.getMvpView();
                ((e) p0).r(this.a);
            }
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$28 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class VideoRoomDetailPresenter$28 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter a;

        VideoRoomDetailPresenter$28(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((e) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((e) p0).J1();
            }
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$29 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class VideoRoomDetailPresenter$29 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter a;

        VideoRoomDetailPresenter$29(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((e) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((e) p0).s3();
            }
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$3 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class VideoRoomDetailPresenter$3 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter a;

        VideoRoomDetailPresenter$3(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).toast(p1);
            }
        }

        public void onFinish() {
            a v0 = this.a.getMvpView();
            if (v0 != 0) {
                a v0 = this.a.getMvpView();
                ((e) v0).dismissDialog();
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a.l1(0);
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).v0();
                a p0 = this.a.getMvpView();
                ((e) p0).p2();
            }
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$30 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class VideoRoomDetailPresenter$30 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter a;

        VideoRoomDetailPresenter$30(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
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

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$4 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/RoomMicroApplyInfo;>;
    class VideoRoomDetailPresenter$4 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter a;

        VideoRoomDetailPresenter$4(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                if (p1 != 0) {
                    a p0 = this.a.getMvpView();
                    ((e) p0).F0(p1);
                }
            }
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((RoomMicroApplyInfo) p1));
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$5 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class VideoRoomDetailPresenter$5 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter a;

        VideoRoomDetailPresenter$5(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((e) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p1 = this.a.getMvpView();
            if (p1 != 0) {
                a p1 = this.a.getMvpView();
                ((e) p1).dismissDialog();
                a p1 = this.a.getMvpView();
                ((e) p1).toast(p0);
            }
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$6 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class VideoRoomDetailPresenter$6 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter a;

        VideoRoomDetailPresenter$6(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((e) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p1 = this.a.getMvpView();
            if (p1 != 0) {
                a p1 = this.a.getMvpView();
                ((e) p1).dismissDialog();
                a p1 = this.a.getMvpView();
                ((e) p1).toast(p0);
            }
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$7 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class VideoRoomDetailPresenter$7 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter a;

        VideoRoomDetailPresenter$7(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).dismissDialog();
                a p0 = this.a.getMvpView();
                ((e) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            a p1 = this.a.getMvpView();
            if (p1 != 0) {
                a p1 = this.a.getMvpView();
                ((e) p1).dismissDialog();
                a p1 = this.a.getMvpView();
                ((e) p1).h();
                a p1 = this.a.getMvpView();
                ((e) p1).toast(p0);
            }
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$8 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/gift/GiftInfo;>;>;
    class VideoRoomDetailPresenter$8 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter a;

        VideoRoomDetailPresenter$8(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            this.onSuccess(p1, 0);
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        public void onSuccess(String p0, java.util.List p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                a p0 = this.a.getMvpView();
                ((e) p0).b1(p1);
            }
        }

    }

    // === Inner / Anonymous Class: VideoRoomDetailPresenter$9 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/RoomTicketInfo;>;
    class VideoRoomDetailPresenter$9 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter a;

        VideoRoomDetailPresenter$9(com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.room.RoomTicketInfo p1) {
            a p0 = this.a.getMvpView();
            if (p0 != 0) {
                if (p1 != 0) {
                    a p0 = this.a.getMvpView();
                    ((e) p0).U2(p1);
                }
            }
        }

        public void onFailure(int p0, String p1) {
            this.a(p1, 0);
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((RoomTicketInfo) p1));
        }

    }
}
