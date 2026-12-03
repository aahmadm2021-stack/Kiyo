package com.kiyo.mobile.room.avroom.widget.micro;

import android.os.Handler;
import android.view.ViewGroup;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.faceu.surface.SurfaceSource;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_core.manager.rtc.VideoDisplayCanvas;
import com.tongdaxing.xchat_core.room.view.RtcDisplayView;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;

// Source file: SourceFile
public final class VideoOwnerMicroView {
    public static final com.kiyo.mobile.room.avroom.widget.micro.VideoOwnerMicroView$a j;
    static final kotlin.reflect.j[] k;
    private final android.view.ViewGroup a;
    private final int b;
    private com.tongdaxing.xchat_core.room.view.RtcDisplayView c;
    private final com.tongdaxing.erban.libcommon.ext.n d;
    private final kotlin.f e;
    private long f;
    private int g;
    private Runnable h;
    private Runnable i;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(VideoOwnerMicroView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/micro/VideoOwnerMicroViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        VideoOwnerMicroView.k = new j[][1];
        VideoOwnerMicroView$a v0 = new VideoOwnerMicroView$a(0);
        VideoOwnerMicroView.j = v0;
    }

    public VideoOwnerMicroView(android.view.ViewGroup p0, int p1) {
        t.f(p0, "viewGroup");
        super();
        this.a = p0;
        this.b = p1;
        n p0 = new n();
        this.d = p0;
        f p0 = g.a(LazyThreadSafetyMode.NONE, VideoOwnerMicroView$mainHandler$2.INSTANCE);
        this.e = p0;
        this.f = 10000;
        this.g = 1;
        x p0 = new x(this);
        this.h = p0;
        y p0 = new y(this);
        this.i = p0;
    }

    private static final void B(com.kiyo.mobile.room.avroom.widget.micro.VideoOwnerMicroView p0) {
        t.f(p0, "this$0");
        p0.p();
    }

    private static final void C(com.kiyo.mobile.room.avroom.widget.micro.VideoOwnerMicroView p0) {
        t.f(p0, "this$0");
        d0 v0 = p0.m();
        if (v0 != 0) {
            v0.m0(p0.b);
        }
    }

    private final void E(com.kiyo.mobile.room.avroom.widget.micro.d0 p0) {
        this.d.b(this, VideoOwnerMicroView.k[0], p0);
    }

    public static void a(com.kiyo.mobile.room.avroom.widget.micro.VideoOwnerMicroView p0, String p1) {
        VideoOwnerMicroView.u(p0, p1);
    }

    public static void b(com.kiyo.mobile.room.avroom.widget.micro.VideoOwnerMicroView p0, String p1, int p2) {
        VideoOwnerMicroView.j(p0, p1, p2);
    }

    public static void c(com.kiyo.mobile.room.avroom.widget.micro.VideoOwnerMicroView p0, boolean p1, String p2) {
        VideoOwnerMicroView.t(p0, p1, p2);
    }

    public static void d(com.kiyo.mobile.room.avroom.widget.micro.VideoOwnerMicroView p0) {
        VideoOwnerMicroView.B(p0);
    }

    public static void e(com.kiyo.mobile.room.avroom.widget.micro.VideoOwnerMicroView p0) {
        VideoOwnerMicroView.C(p0);
    }

    public static void f(com.kiyo.mobile.room.avroom.widget.micro.VideoOwnerMicroView p0) {
        VideoOwnerMicroView.z(p0);
    }

    private final void h(boolean p0, boolean p1) {
        if (p1 != 0) {
            RtcDisplayView p0 = SurfaceSource.INSTANCE.renderOwnerSurfaceView(this.a);
            this.c = p0;
        } else {
            AvRoomDataManager p1 = AvRoomDataManager.get();
            RoomQueueInfo p1 = p1.getRoomQueueMemberInfoByMicPosition(this.b);
            if (p1 != 0) {
            } else {
            }
            if (0 != 0) {
                String v4 = 0.getAccount();
                boolean p0 = this.n(p0);
                if (p0 != 0) {
                    RtcEngineManager p0 = RtcEngineManager.get();
                    int p0 = p0.getAudioOrganization();
                    if (p0 == 0) {
                        RtcEngineManager p0 = RtcEngineManager.get();
                        p0.muteAllRemoteAudioAndVideoStreams(0);
                    }
                    RtcEngineManager v0 = RtcEngineManager.get();
                    RtcDisplayView p0 = v0.addRtcDisplayView(0, R.id.video_surface_id_room_owner, 0, v4, Boolean.FALSE, this.a, 0, 0);
                    this.c = p0;
                } else {
                    RtcEngineManager p0 = RtcEngineManager.get();
                    int p0 = p0.getAudioOrganization();
                    if (p0 == 0) {
                        RtcEngineManager p0 = RtcEngineManager.get();
                        p0.muteAllRemoteAudioAndVideoStreams(1);
                    }
                    t.c(v4);
                    this.i(v4);
                }
            }
        }
    }

    private final void i(String p0) {
        RtcEngineManager v0 = RtcEngineManager.get();
        RtcDisplayView v0 = v0.addRtcDisplayView(0, 0, 0, p0, Boolean.FALSE, this.a, 1, 0);
        b0 v1 = new b0(this, p0);
        v0.setOnPlayListener(v1);
        this.c = v0;
        Handler p0 = this.k();
        p0.postDelayed(this.h, this.f, 0);
    }

    private static final void j(com.kiyo.mobile.room.avroom.widget.micro.VideoOwnerMicroView p0, String p1, int p2) {
        t.f(p0, "this$0");
        t.f(p1, "$userId");
        if (p2 == 2) {
            Handler p2 = p0.k();
            p2.removeCallbacks(p0.h);
            d0 p0 = p0.m();
            if (p0 != 0) {
                p0.Y(p1);
            }
        }
    }

    private final android.os.Handler k() {
        Object v0 = this.e.getValue();
        return ((Handler) v0);
    }

    private final com.kiyo.mobile.room.avroom.widget.micro.d0 m() {
        Object v0 = this.d.a(this, VideoOwnerMicroView.k[0]);
        return ((d0) v0);
    }

    private final boolean n(boolean p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoByMicPosition(0);
        if (v0 != 0) {
        } else {
        }
        if (0 != 0) {
        } else {
        }
        if (0 != 0) {
            if (0 != 0) {
                String v6 = 0.getAccount();
            } else {
            }
            IBaseCore v7 = CoreManager.getCore(IAuthCore.class);
            long v7 = ((IAuthCore) v7).getCurrentUid();
            String v7 = String.valueOf(v7, v8);
            boolean v6 = t.a(0, v7);
            if (v6 != 0) {
            } else {
            }
            StringBuilder v7 = new StringBuilder();
            v7.append(" isCdn --  ");
            v7.append(p0);
            v7.append(" , -- ");
            v7.append(0);
            String v6 = v7.toString();
            LogUtil.d("room_log ---> IM", v6);
            if (p0 == 0) {
                RtcEngineManager p0 = RtcEngineManager.get();
                int p0 = p0.getAudioOrganization();
                if (p0 == 0) {
                    AvRoomDataManager p0 = AvRoomDataManager.get();
                    String p0 = p0.getPullRtmpUrl();
                    boolean p0 = StringUtils.isEmpty(p0);
                    if (p0 == 0) {
                        if (0 == 0) {
                            if (0 != 0) {
                                IBaseCore p0 = CoreManager.getCore(IAuthCore.class);
                                if (0 != 0) {
                                String v2 = 0.getAccount();
                                }
                                boolean p0 = ((IAuthCore) p0).isMySelf(v2);
                                if (p0 != 0) {
                                }
                            }
                            return 1;
                        }
                    }
                }
            }
        }
    }

    private final void q() {
        LogUtil.d("room_log ---> IM", "operatorCdnVideoViewError--");
        this.x();
        this.v(1);
    }

    private final void r(boolean p0, String p1) {
        LogUtil.d("room_log ---> IM", "processAgoraRender-- >> processAgoraRender : ");
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.isForceAgoraRtc();
        if (v0 != 0) {
            LogUtil.d("room_log ---> IM", "processAgoraRender -- >> isForceAgoraRtc : ");
            if (this.c != 0) {
                t.c(this.c);
                boolean p0 = this.c.isRtcRender();
                if (p0 != 0) {
                    LogUtil.d("room_log ---> IM", "processAgoraRender -- >> isRtcRender : ");
                    return;
                }
            }
            this.x();
            LogUtil.d("room_log ---> IM", "processAgoraRender -- >> releaseView and createRoomOwnerView ");
            this.h(1, 0);
            if (this.c == 0) {
                return;
            }
            RtcEngineManager p0 = RtcEngineManager.get();
            RtcEngineManager v0 = RtcEngineManager.get();
            int p1 = Integer.parseInt(p1);
            VideoDisplayCanvas p1 = v0.createVideoDisplayCanvas(p1, this.c);
            p0.setupRemoteVideo(p1);
            Handler p0 = this.k();
            p0.postDelayed(this.i, this.f, this.c);
        } else {
            LogUtil.d(this.c, "processAgoraRender -- >> processAgoraRender and processLinkVRender");
            this.s(p0, this.i);
        }
    }

    private final void s(boolean p0, String p1) {
        boolean v0 = this.n(p0);
        if (v0 != 0) {
            if (this.g == 0) {
                this.g = 1;
                d0 v0 = this.m();
                if (v0 != 0) {
                    v0.P();
                }
                Handler v0 = this.k();
                z v2 = new z(this, p0, p1);
                v0.postDelayed(v2, ((long) 0), p1);
                if (this.g == v2) {
                    this.g = 0;
                    d0 p0 = this.m();
                    if (p0 != 0) {
                        p0.P();
                    }
                    Handler p0 = this.k();
                    a0 v0 = new a0(this, p1);
                    p0.postDelayed(v0, ((long) 0), v2);
                }
            }
        }
    }

    private static final void t(com.kiyo.mobile.room.avroom.widget.micro.VideoOwnerMicroView p0, boolean p1, String p2) {
        t.f(p0, "this$0");
        t.f(p2, "$queueAccount");
        p0.x();
        p0.h(p1, 0);
        if (p0.c == 0) {
            return;
        }
        RtcEngineManager p1 = RtcEngineManager.get();
        RtcEngineManager v0 = RtcEngineManager.get();
        int p2 = Integer.parseInt(p2);
        VideoDisplayCanvas p2 = v0.createVideoDisplayCanvas(p2, p0.c);
        p1.setupRemoteVideo(p2);
        Handler p1 = p0.k();
        p1.postDelayed(p0.i, p0.f, p0.c);
    }

    private static final void u(com.kiyo.mobile.room.avroom.widget.micro.VideoOwnerMicroView p0, String p1) {
        t.f(p0, "this$0");
        t.f(p1, "$queueAccount");
        p0.x();
        p0.h(0, 0);
        if (p0.c == 0) {
            return;
        }
        RtcEngineManager v0 = RtcEngineManager.get();
        RtcEngineManager v1 = RtcEngineManager.get();
        int p1 = Integer.parseInt(p1);
        VideoDisplayCanvas p0 = v1.createVideoDisplayCanvas(p1, p0.c);
        v0.setupRemoteVideo(p0);
    }

    private final void x() {
        LogUtil.d("room_log ---> IM", "releaseOwnerView--");
        if (this.c != 0) {
            if (this.c != 0) {
                this.c.release();
            }
            this.c = 0;
        }
    }

    private static final void z(com.kiyo.mobile.room.avroom.widget.micro.VideoOwnerMicroView p0) {
        t.f(p0, "this$0");
        p0.q();
    }

    public final void A() {
        Handler v0 = this.k();
        w v1 = new w(this);
        v0.postDelayed(v1, 1000, v3);
    }

    public final void D(long p0) {
        this.f = p0;
    }

    public final void F() {
        this.y();
    }

    public final void g(com.kiyo.mobile.room.avroom.widget.micro.d0 p0) {
        this.E(p0);
    }

    public final android.view.ViewGroup l() {
        return this.a;
    }

    public final void o() {
        SurfaceSource.INSTANCE.stopCapture();
        LogUtil.d("VideoOwnerMicroView", "stopCapture");
    }

    public final void p() {
        SurfaceSource.INSTANCE.startCapture();
        LogUtil.d("VideoOwnerMicroView", "startCapture");
    }

    public final void v(boolean p0) {
        StringBuilder v0 = new StringBuilder();
        v0.append("refreshCustomRoomOwnerView-- >> isForceRTC : ");
        v0.append(p0);
        String v0 = v0.toString();
        LogUtil.d("room_log ---> IM", v0);
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoByMicPosition(this.b);
        if (v0 != 0) {
        } else {
        }
        if (0 == 0) {
            LogUtil.d("room_log ---> IM", "refreshCustomRoomOwnerView-- >> releaseView : ");
            this.x();
            return;
        }
        t.c(v0.mChatRoomMember);
        String v0 = v0.mChatRoomMember.getAccount();
        AvRoomDataManager v2 = AvRoomDataManager.get();
        boolean v2 = v2.isOwner(v0);
        if (v2 != 0) {
            if (this.c == 0) {
                LogUtil.d("room_log ---> IM", "refreshCustomRoomOwnerView-- >> createRoomOwnerView : ");
                this.h("refreshCustomRoomOwnerView-- >> releaseView : ", 1);
            } else {
                LogUtil.d("room_log ---> IM", "refreshCustomRoomOwnerView-- >> RoomOwnerView");
                RtcEngineManager v1 = RtcEngineManager.get();
                int v1 = v1.getAudioOrganization();
                if (v1 == 0) {
                    t.c(1);
                    this.r("refreshCustomRoomOwnerView-- >> RoomOwnerView", 1);
                } else {
                    t.c(1);
                    this.s("refreshCustomRoomOwnerView-- >> RoomOwnerView", 1);
                }
            }
        }
    }

    public final void w() {
        this.x();
        this.y();
        this.a.removeAllViews();
    }

    public final void y() {
        Handler v0 = this.k();
        v0.removeCallbacksAndMessages(0);
    }

    // === Inner / Anonymous Class: VideoOwnerMicroView$a ===
    // Source file: SourceFile
    public final class VideoOwnerMicroView$a {
        private VideoOwnerMicroView$a() {
            super();
        }

        public VideoOwnerMicroView$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }
}
