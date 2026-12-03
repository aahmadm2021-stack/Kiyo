package com.kiyo.mobile.room.presenter.frame;

import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.room.model.EnterFailCode;
import com.kiyo.mobile.room.model.RoomModel;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.room.LiveRoomFinishInfo;
import com.tongdaxing.xchat_core.bean.room.RoomClosedInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_core.manager.socket.ReUsedSocketFactory;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.im.entity.IMReportBean;
import com.tongdaxing.xchat_framework.im.entity.ReportData;
import com.tongdaxing.xchat_framework.im.listener.IMCallBack;
import com.tongdaxing.xchat_framework.im.listener.IMProCallBack;
import com.tongdaxing.xchat_framework.im.manager.ReconnectState;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import io.reactivex.processors.PublishProcessor;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/BaseMvpPresenter<Lcom/kiyo/mobile/room/presenter/frame/b;>;
public final class RoomFramePresenter extends com.tongdaxing.xchat_core.BaseMvpPresenter {
    private boolean a;
    private boolean b;
    private int c;
    private boolean d;
    private final kotlin.f e;

    public RoomFramePresenter() {
        super();
        this.d = 1;
        f v0 = g.a(LazyThreadSafetyMode.NONE, RoomFramePresenter$model$2.INSTANCE);
        this.e = v0;
    }

    public static final int a(com.kiyo.mobile.room.presenter.frame.RoomFramePresenter p0) {
        return p0.c;
    }

    public static final void b(com.kiyo.mobile.room.presenter.frame.RoomFramePresenter p0, long p1, int p2, int p3, String p4) {
        p0.n(p1, p2, p3, p4, p5);
    }

    public static final void c(com.kiyo.mobile.room.presenter.frame.RoomFramePresenter p0, long p1, int p2, String p3) {
        p0.p(p1, p2, p3, p4);
    }

    public static final void d(com.kiyo.mobile.room.presenter.frame.RoomFramePresenter p0, boolean p1) {
        p0.a = p1;
    }

    private final void f(long p0, int p1, int p2, String p3) {
        RoomModel v0 = this.k();
        StringBuilder v1 = new StringBuilder();
        v1.append("errorCode: ");
        v1.append(p3);
        v1.append("\nerrorMsg: ");
        v1.append(p4);
        String v5 = v1.toString();
        v0.n(p0, "errorCode: ", p2, EnterFailCode.SocketError, v5);
    }

    private final com.kiyo.mobile.room.model.RoomModel k() {
        Object v0 = this.e.getValue();
        return ((RoomModel) v0);
    }

    private final boolean m(String p0) {
        LogUtil.i("room_log ---> IM", "enterRoom ---> joinRtcEngineChannel");
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getRoomInfo();
        if (v0 != 0) {
            RtcEngineManager v1 = RtcEngineManager.get();
            IBaseCore v2 = CoreManager.getCore(IAuthCore.class);
            long v2 = ((IAuthCore) v2).getCurrentUid();
            boolean p0 = v1.joinChannel(v2, v3, p0, v0);
        } else {
        }
        return 0;
    }

    private final void n(long p0, int p1, int p2, String p3) {
        StringBuilder v0 = new StringBuilder();
        v0.append("onEnterRoomFail ---> enterRoom fail code = ");
        v0.append(p3);
        v0.append(" ; errorMsg = ");
        v0.append(p3);
        String v0 = v0.toString();
        LogUtil.i("room_log ---> IM", v0);
        a v0 = this.getMvpView();
        if (v0 == 0) {
            return;
        }
        a v0 = this.getMvpView();
        if (((b) v0) != 0) {
            ((b) v0).dismissDialog();
        }
        switch (p3) {
            case -1102: /* branch -> @0x121 */ break;
            case -1101: /* branch -> @0x121 */ break;
            case 1501: /* branch -> @0x101 */ break;
            case 2508: /* branch -> @0xe1 */ break;
            case 2511: /* branch -> @0xcb */ break;
            case 100100: /* branch -> @0x121 */ break;
            case 100101: /* branch -> @0x121 */ break;
            case 100200: /* branch -> @0x121 */ break;
            case 100201: /* branch -> @0x121 */ break;
            case 100203: /* branch -> @0x101 */ break;
            case 100205: /* branch -> @0x93 */ break;
            case 100207: /* branch -> @0x67 */ break;
            case 100208: /* branch -> @0x67 */ break;
            case 100209: /* branch -> @0x121 */ break;
            case 100210: /* branch -> @0x46 */ break;
            case 100211: /* branch -> @0x46 */ break;
        }
        if (this.d != 0) {
            if (p3 == 10002) {
                this.d = 0;
                ReUsedSocketFactory.initIm();
                return;
                IMNetEaseManager p0 = IMNetEaseManager.get();
                PublishProcessor p0 = p0.getChatRoomEventObservable();
                RoomEvent p1 = new RoomEvent();
                RoomEvent p1 = p1.setEvent(10002);
                p0.onNext(p1);
                a p0 = this.getMvpView();
                if (((b) p0) != 0) {
                    ((b) p0).toast(p4);
                    IMNetEaseManager p0 = IMNetEaseManager.get();
                    PublishProcessor p0 = p0.getChatRoomEventObservable();
                    RoomEvent p1 = new RoomEvent();
                    RoomEvent p1 = p1.setEvent(10002);
                    p0.onNext(p1);
                    a p0 = this.getMvpView();
                    if (((b) p0) != 0) {
                        ((b) p0).Z2();
                    }
                    a p0 = this.getMvpView();
                    if (((b) p0) != 0) {
                        ((b) p0).toast(p4);
                        IMNetEaseManager p0 = IMNetEaseManager.get();
                        PublishProcessor p0 = p0.getChatRoomEventObservable();
                        RoomEvent p1 = new RoomEvent();
                        RoomEvent p1 = p1.setEvent(10002);
                        p0.onNext(p1);
                        AvRoomDataManager p0 = AvRoomDataManager.get();
                        boolean p0 = p0.isRoomOwner();
                        if (p0 != 0) {
                            a p0 = this.getMvpView();
                            if (((b) p0) != 0) {
                                ((b) p0).E();
                                a p0 = this.getMvpView();
                                if (((b) p0) != 0) {
                                ((b) p0).g2();
                                IMNetEaseManager p0 = IMNetEaseManager.get();
                                PublishProcessor p0 = p0.getChatRoomEventObservable();
                                RoomEvent p1 = new RoomEvent();
                                RoomEvent p1 = p1.setEvent(33);
                                p0.onNext(p1);
                                a p0 = this.getMvpView();
                                if (((b) p0) != 0) {
                                ((b) p0).toast(p4);
                                }
                                IMNetEaseManager p0 = IMNetEaseManager.get();
                                PublishProcessor p0 = p0.getChatRoomEventObservable();
                                RoomEvent p1 = new RoomEvent();
                                RoomEvent p1 = p1.setEvent(33);
                                p0.onNext(p1);
                                IMNetEaseManager p0 = IMNetEaseManager.get();
                                PublishProcessor p0 = p0.getChatRoomEventObservable();
                                RoomEvent p1 = new RoomEvent();
                                RoomEvent p1 = p1.setEvent(10002);
                                p0.onNext(p1);
                                a p0 = this.getMvpView();
                                if (((b) p0) != 0) {
                                ((b) p0).g2();
                                IMNetEaseManager p0 = IMNetEaseManager.get();
                                PublishProcessor p0 = p0.getChatRoomEventObservable();
                                RoomEvent p1 = new RoomEvent();
                                RoomEvent p1 = p1.setEvent(10002);
                                p0.onNext(p1);
                                a p0 = this.getMvpView();
                                if (((b) p0) == 0) { /* -> :cond_140 */ }
                                ((b) p0).toast(p4);
                                this.h(0);
                                this.f(0, p1, p2, p3, p4);
                                AvRoomDataManager p0 = AvRoomDataManager.get();
                                p0.release();
                                a p0 = this.getMvpView();
                                if (((b) p0) == 0) { /* -> :cond_15a */ }
                                ((b) p0).toast(p4);
                                IMNetEaseManager p0 = IMNetEaseManager.get();
                                PublishProcessor p0 = p0.getChatRoomEventObservable();
                                RoomEvent p1 = new RoomEvent();
                                RoomEvent p1 = p1.setEvent(33);
                                p0.onNext(p1);
                                }
                                }
                            }
                            return;
                        }
                    }
                }
            }
        }
    }

    private final void o() {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        PublishProcessor v0 = v0.getChatRoomEventObservable();
        RoomEvent v1 = new RoomEvent();
        RoomEvent v1 = v1.setEvent(127);
        v0.onNext(v1);
    }

    private final void p(long p0, int p1, String p2) {
        LogUtil.i("room_log ---> IM", "enterRoom success");
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getRoomInfo();
        if (v0 != 0) {
            RtcEngineManager v1 = RtcEngineManager.get();
            int v2 = v0.getType();
            int v3 = v0.getSeats();
            AvRoomDataManager v4 = AvRoomDataManager.get();
            boolean v4 = v4.isRoomOwner();
            v1.configEngine(v2, v3, v4);
            boolean v1 = this.m(p3);
            if (v1 != 0) {
                StringBuilder v1 = new StringBuilder();
                v1.append("agoraKey : ");
                v1.append(p3);
                String p3 = v1.toString();
                LogUtil.d("generatorAgoraToken", p3);
                this.o();
            } else {
                this.n(p0, v4, p2, 0, "Enter room initialization error");
            }
            if (0 == 0) {
                this.n(p0, p0, p2, 0, "Enter room error, roomInfo is null");
            }
        }
    }

    public final void e(long p0, int p1, String p2, String p3, String p4, boolean p5, int p6, boolean p7) {
        AvRoomDataManager v4 = AvRoomDataManager.get();
        RoomInfo v4 = v4.getCurrentRoomInfo();
        if (v4 != 0) {
            AvRoomDataManager v4 = AvRoomDataManager.get();
            v4.release(p8);
            IMNetEaseManager v4 = IMNetEaseManager.get();
            PublishProcessor v4 = v4.getChatRoomEventObservable();
            RoomEvent v5 = new RoomEvent();
            RoomEvent v5 = v5.setEvent(32);
            v4.onNext(v5);
        }
        this.a = 0;
        StringBuilder v4 = new StringBuilder();
        v4.append("enterWithOpenChatRoom, roomUid = ");
        v4.append(p0, p1);
        v4.append(" ; roomType = ");
        v4.append(p2);
        String v4 = v4.toString();
        LogUtil.i("room_log ---> IM", v4);
        RoomFramePresenter$a v10 = new RoomFramePresenter$a(p0, p1, p2, this);
        int v4 = v10.getCallbackId();
        this.c = v4;
        ReUsedSocketFactory.enterWithOpenChatRoom(p0, v2, p2, p3, ReconnectState.Connect, p4, p5, p6, p7, v10);
    }

    public final void g(long p0, int p1, String p2, String p3, String p4, boolean p5, int p6) {
        t.f(p3, "roomPwd");
        t.f(p4, "cover");
        t.f(p5, "title");
        boolean v0 = ReUsedSocketFactory.isDisConnect();
        if (v0 != 0) {
            this.b = 0;
            ReUsedSocketFactory.initIm();
        } else {
            this.e(p0, v3, p2, p3, p4, p5, p6, p7, 0);
        }
    }

    public final void h(j9.a p0) {
        RoomModel v0 = this.k();
        v0.o(p0);
    }

    public final com.tongdaxing.xchat_core.bean.room.RoomInfo i() {
        RoomModel v0 = this.k();
        RoomInfo v0 = v0.q();
        return v0;
    }

    public final void j(long p0, long p1) {
        RoomModel v0 = this.k();
        RoomFramePresenter$getLiveRoomFinishInfo$1 v5 = new RoomFramePresenter$getLiveRoomFinishInfo$1(this);
        v0.u(p0, v2, p2, v4, v5);
    }

    public final boolean l(long p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean p0 = v0.isOwner(p0, p1);
        return p0;
    }

    public final void q(long p0) {
        IBaseCore v0 = CoreManager.getCore(IUserCore.class);
        if (((IUserCore) v0) != 0) {
            ((IUserCore) v0).requestUserInfo(p0, p1, 0);
        }
    }

    public final void r(long p0, int p1) {
        RoomModel v0 = this.k();
        RoomFramePresenter$requestRoomGuestFinishInfo$1 v1 = new RoomFramePresenter$requestRoomGuestFinishInfo$1(this);
        v0.z(p0, p1, p2, v1);
    }

    // === Inner / Anonymous Class: RoomFramePresenter$a ===
    // Source file: SourceFile
    public final class RoomFramePresenter$a extends com.tongdaxing.xchat_framework.im.listener.IMProCallBack {
        final long a;
        final int b;
        final com.kiyo.mobile.room.presenter.frame.RoomFramePresenter c;

        RoomFramePresenter$a(long p0, int p1, com.kiyo.mobile.room.presenter.frame.RoomFramePresenter p2) {
            this.a = p0;
            this.b = p2;
            this.c = p3;
            super();
        }

        public void onError(int p0, String p1) {
            int v0 = RoomFramePresenter.a(this.c);
            int v1 = this.getCallbackId();
            if (v0 == v1) {
                boolean v0 = this.isReconnect();
                if (v0 != 0) {
                } else {
                    RoomFramePresenter.d(this.c, 1);
                    RoomFramePresenter.b(this.c, this.a, v4, this.b, p0, p1);
                }
            }
        }

        public void onSuccessPro(com.tongdaxing.xchat_framework.im.entity.IMReportBean p0) {
            t.f(p0, "imReportBean");
            int v5 = this.getCallbackId();
            int v6 = RoomFramePresenter.a(this.c);
            boolean v7 = this.isReconnect();
            StringBuilder v8 = new StringBuilder();
            v8.append("enterWithOpenChatRoom, roomUid = ");
            v8.append(this.a, v4);
            v8.append(" ; roomType = ");
            v8.append(this.b);
            v8.append(", onSuccessPro -> callbackId : ");
            v8.append(v5);
            v8.append(" ; currCallBackId : ");
            v8.append(v6);
            v8.append(" ; isReconnect : ");
            v8.append(v7);
            String v1 = v8.toString();
            LogUtil.i("room_log ---> IM", v1);
            int v1 = RoomFramePresenter.a(this.c);
            int v3 = this.getCallbackId();
            if (v1 == v3) {
                boolean v1 = this.isReconnect();
                if (v1 != 0) {
                } else {
                    RoomFramePresenter.d(this.c, 1);
                    if (this.b == 7) {
                        IMNetEaseManager v1 = IMNetEaseManager.get();
                        v1.joinAvRoom();
                    } else {
                        ReportData v1 = p0.getReportData();
                        boolean v3 = v1.data.has("agora");
                        if (v3 != 0) {
                            Json v1 = v1.data.json_ok("agora");
                            String v1 = Json.str$default(v1, "key", 0, 2, 0);
                            boolean v2 = StringUtils.isNotEmpty(v1);
                            if (v2 != 0) {
                                RoomFramePresenter.c(this.c, this.a, 0, this.b, v1);
                            } else {
                                RoomFramePresenter.b(this.c, this.a, v8, this.b, 0, "do request agora not contains key.");
                                RoomFramePresenter.b(this.c, this.a, v14, this.b, 0, "do request agora key is null.");
                            }
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: RoomFramePresenter$getLiveRoomFinishInfo$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/LiveRoomFinishInfo;>;
    public final class RoomFramePresenter$getLiveRoomFinishInfo$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.frame.RoomFramePresenter a;

        RoomFramePresenter$getLiveRoomFinishInfo$1(com.kiyo.mobile.room.presenter.frame.RoomFramePresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.room.LiveRoomFinishInfo p1) {
            a p0 = this.a.getMvpView();
            if (((b) p0) != 0) {
                ((b) p0).s0(p1);
            }
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (((b) p0) != 0) {
                ((b) p0).toast(p1);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((LiveRoomFinishInfo) p1));
        }

    }

    // === Inner / Anonymous Class: RoomFramePresenter$requestRoomGuestFinishInfo$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/RoomClosedInfo;>;
    public final class RoomFramePresenter$requestRoomGuestFinishInfo$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.presenter.frame.RoomFramePresenter a;

        RoomFramePresenter$requestRoomGuestFinishInfo$1(com.kiyo.mobile.room.presenter.frame.RoomFramePresenter p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.room.RoomClosedInfo p1) {
            a p0 = this.a.getMvpView();
            if (((b) p0) != 0) {
                ((b) p0).Q2(p1);
            }
        }

        public void onFailure(int p0, String p1) {
            a p0 = this.a.getMvpView();
            if (((b) p0) != 0) {
                ((b) p0).Q2(0);
            }
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((RoomClosedInfo) p1));
        }

    }
}
