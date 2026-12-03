package com.kiyo.mobile.room.avroom.widget.micro;

import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.faceu.surface.SurfaceSource;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_core.manager.rtc.VideoDisplayCanvas;
import com.tongdaxing.xchat_core.room.view.RtcDisplayView;
import kotlin.jvm.internal.t;
import kotlin.v;

// Source file: SourceFile
public final class n {
    public static final com.kiyo.mobile.room.avroom.widget.micro.n$a i;
    private int a;
    private String b;
    private int c;
    private com.tongdaxing.xchat_core.room.view.RtcDisplayView d;
    private android.view.ViewGroup e;
    private boolean f;
    private boolean g;
    private boolean h;

    static {
        n$a v0 = new n$a(0);
        n.i = v0;
    }

    public n(int p0, String p1, int p2) {
        t.f(p1, "account");
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.f = 1;
    }

    private final void a(boolean p0) {
        StringBuilder v0 = new StringBuilder();
        v0.append("createRoomOwnerView refreshView roomOwner : ");
        v0.append(p0);
        String v0 = v0.toString();
        LogUtil.i("room_log ---> IM", v0);
        if (p0 != 0) {
            RtcDisplayView p0 = SurfaceSource.INSTANCE.renderOwnerSurfaceView(this.e);
            this.d = p0;
            boolean p0 = this.c();
            if (p0 != 0) {
                LogUtil.i("room_log ---> IM", "muteLocalVideoStream --> createRoomOwnerView -- muteLocalVideoStream -- mute = true");
                this.g(1);
            } else {
                LogUtil.i("room_log ---> IM", "muteLocalVideoStream --> createRoomOwnerView -- muteLocalVideoStream -- mute = false");
                this.g(0);
            }
            this.g = 1;
        } else {
            AvRoomDataManager p0 = AvRoomDataManager.get();
            RoomQueueInfo p0 = p0.getRoomQueueMemberInfoByMicPosition(this.a);
            if (p0 != 0) {
            } else {
            }
            if (0 != 0) {
                if (p0.mRoomMicInfo == 0) {
                } else {
                    t.c(p0.mChatRoomMember);
                    String v6 = p0.mChatRoomMember.getAccount();
                    RtcEngineManager p0 = RtcEngineManager.get();
                    int p0 = p0.getAudioOrganization();
                    if (p0 == 0) {
                        RtcEngineManager p0 = RtcEngineManager.get();
                        p0.muteAllRemoteAudioAndVideoStreams(0);
                    }
                    LogUtil.i("room_log ---> IM", "MultiVideoMicroItemView : refreshView roomQueueInfo addRtcDisplayView11");
                    RtcEngineManager v2 = RtcEngineManager.get();
                    RtcDisplayView p0 = v2.addRtcDisplayView(0, R.id.video_surface_id_room_owner, 0, v6, Boolean.TRUE, this.e, 0, 0);
                    this.d = p0;
                    return;
                }
            }
            LogUtil.i("room_log ---> IM", "MultiVideoMicroItemView : refreshView roomQueueInfo == null");
        }
    }

    private final void l() {
        LogUtil.i("room_log ---> IM", "releaseOwnerView--");
        if (this.d != 0) {
            this.d.release();
        }
        this.d = 0;
    }

    private final void m(String p0) {
        if (this.d != 0) {
            StringBuilder v1 = new StringBuilder();
            v1.append("renderRoomOwnerByRemote -- queueAccount : ");
            v1.append(p0);
            String v1 = v1.toString();
            LogUtil.i("room_log ---> IM", v1);
            RtcEngineManager v1 = RtcEngineManager.get();
            RtcEngineManager v2 = RtcEngineManager.get();
            int p0 = Integer.parseInt(p0);
            VideoDisplayCanvas p0 = v2.createVideoDisplayCanvas(p0, this.d);
            v1.setupRemoteVideo(p0);
            this.g = 1;
        }
    }

    public final boolean b(String p0) {
        t.f(p0, "account");
        boolean p0 = t.a(this.b, p0);
        return (p0 ^ 1);
    }

    public final boolean c() {
        if (this.c == 1) {
        } else {
        }
        return 0;
    }

    public final boolean d() {
        if (this.c == 0) {
        } else {
        }
        return 0;
    }

    public final boolean e(String p0) {
        t.f(p0, "account");
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoByMicPosition(this.a);
        if (v0 != 0) {
        } else {
        }
        if (0 != 0) {
            if (v0.mRoomMicInfo == 0) {
            } else {
                if (this.g != 0) {
                    t.c(v0.mChatRoomMember);
                    String v0 = v0.mChatRoomMember.getAccount();
                    boolean p0 = t.a(p0, v0);
                    if (p0 != 0) {
                    }
                }
            }
        }
        return 1;
    }

    public final boolean f() {
        return this.h;
    }

    public final int g(boolean p0) {
        RtcEngineManager v0 = RtcEngineManager.get();
        int p0 = v0.muteLocalVideoStream(p0);
        return p0;
    }

    public final void h() {
        SurfaceSource.INSTANCE.stopCapture();
    }

    public final void i() {
        SurfaceSource.INSTANCE.startCapture();
    }

    public final void j() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoByMicPosition(this.a);
        StringBuilder v1 = new StringBuilder();
        v1.append("MultiVideoMicroItemView : refreshView roomQueueInfo == ");
        v1.append(v0);
        String v1 = v1.toString();
        LogUtil.d("room_log ---> IM", v1);
        if (v0 != 0) {
        } else {
        }
        if (0 != 0) {
            if (v0.mRoomMicInfo == 0) {
            } else {
                t.c(v0.mChatRoomMember);
                String v0 = v0.mChatRoomMember.getAccount();
                AvRoomDataManager v3 = AvRoomDataManager.get();
                boolean v3 = v3.isOwner(v0);
                if (v3 != 0) {
                    LogUtil.d("room_log ---> IM", "refreshView isOwner true");
                    if (this.d != 0) {
                        LogUtil.i("room_log ---> IM", "refreshView isOwner true has init");
                    }
                    if (v.a == 0) {
                        this.a(1);
                        if (this.d != 0) {
                            LogUtil.i("room_log ---> IM", "refreshView isOwner false has init");
                        }
                        if (v.a == 0) {
                            LogUtil.d("room_log ---> IM", "refreshView isOwner false");
                            this.a(0);
                            t.c(1);
                            this.m(1);
                        }
                    }
                    return;
                    LogUtil.i("room_log ---> IM", "MultiVideoMicroItemView : refreshView roomQueueInfo == null");
                }
            }
        }
    }

    public final void k() {
        LogUtil.i("room_log ---> IM", "MultiVideoMicroItemView -- release");
        this.l();
        this.g = 0;
        this.h = 0;
        this.f = 0;
    }

    public final void n(int p0) {
        this.c = p0;
    }

    public final void o(boolean p0) {
        this.h = p0;
    }

    public final void p(android.view.ViewGroup p0) {
        this.e = p0;
    }

    // === Inner / Anonymous Class: n$a ===
    // Source file: SourceFile
    public final class n$a {
        private n$a() {
            super();
        }

        public n$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }
}
