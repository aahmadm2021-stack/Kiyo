package com.kiyo.mobile.room.avroom.widget.micro;

import android.content.Context;
import android.os.BaseBundle;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.juxiao.library_utils.DisplayUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.avroom.other.o;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import io.reactivex.disposables.b;
import io.reactivex.processors.PublishProcessor;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import mb.l;
import wa.e;
import y7.b;

// Source file: SourceFile
public final class VideoMicroView extends com.kiyo.mobile.room.avroom.widget.micro.m implements com.kiyo.mobile.room.avroom.widget.micro.d0 {
    static final kotlin.reflect.j[] h;
    private final android.util.SparseArray d;
    private com.kiyo.mobile.room.avroom.widget.micro.r e;
    private final com.tongdaxing.erban.libcommon.ext.n f;
    private io.reactivex.disposables.b g;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(VideoMicroView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/micro/VideoOwnerMicroViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        VideoMicroView.h = new j[][1];
    }

    public VideoMicroView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public VideoMicroView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        SparseArray p0 = new SparseArray(0);
        this.d = p0;
        n p0 = new n();
        this.f = p0;
    }

    public VideoMicroView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static void d(com.kiyo.mobile.room.avroom.widget.micro.VideoMicroView p0, android.view.View p1) {
        VideoMicroView.q(p0, p1);
    }

    public static void e(mb.l p0, Object p1) {
        VideoMicroView.j(p0, p1);
    }

    public static final int f(com.kiyo.mobile.room.avroom.widget.micro.VideoMicroView p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        int p0 = p0.m(p1);
        return p0;
    }

    private final com.kiyo.mobile.room.avroom.widget.micro.d0 get_delegate() {
        Object v0 = this.f.a(this, VideoMicroView.h[0]);
        return ((d0) v0);
    }

    private final android.widget.RelativeLayout$LayoutParams h(int p0) {
        if (p0 != -1) {
            if (p0 != 1) {
                RelativeLayout$LayoutParams p0 = this.i();
                StringBuilder v2 = new StringBuilder();
                v2.append("refreshCustomRoomOwnerView final -- buildMicroParams micPosition : MIC_POSITION_BY_OWNER -- width : ");
                v2.append(p0.width);
                v2.append(" ; height : ");
                v2.append(p0.height);
                String v0 = v2.toString();
                LogUtil.i("room_log ---> IM", v0);
                return p0;
            }
            LogUtil.i("room_log ---> IM", "refreshCustomRoomOwnerView -- buildMicroParams micPosition : MIC_POSITION_BY_VIDEO_GUEST_PK");
            Context p0 = this.getContext();
            int p0 = DisplayUtils.getScreenWidth(p0);
            double v0 = Math.ceil((((double) (((float) p0) / "refreshCustomRoomOwnerView final -- buildMicroParams micPosition : MIC_POSITION_BY_OWNER -- width : ")) * p0.height), " ; height : ");
            StringBuilder v0 = new StringBuilder();
            v0.append("refreshCustomRoomOwnerView -- buildMicroParams micPosition : MIC_POSITION_BY_VIDEO_GUEST_PK ; height : ");
            v0.append(((int) v0));
            String v0 = v0.toString();
            LogUtil.i("room_log ---> IM", v0);
            Context v0 = this.getContext();
            int v0 = DisplayUtils.getScreenWidth(v0);
            StringBuilder v1 = new StringBuilder();
            v1.append("refreshCustomRoomOwnerView -- buildMicroParams micPosition : MIC_POSITION_BY_VIDEO_GUEST_PK ; width : ");
            v1.append((v0 / 2));
            String v1 = v1.toString();
            LogUtil.i("room_log ---> IM", v1);
            RelativeLayout$LayoutParams v1 = new RelativeLayout$LayoutParams((v0 / 2), ((int) v0));
            int p0 = Dimens.getVideoRoomPkLayoutMargin();
            v1.setMargins(0, p0, 0, 0);
            v1.addRule(21);
        } else {
            AvRoomDataManager p0 = AvRoomDataManager.get();
            RoomQueueInfo p0 = p0.getRoomQueueMemberInfoByMicPosition(1);
            if (p0 != 0) {
            } else {
            }
            if (0 == 0) {
                RelativeLayout$LayoutParams p0 = this.i();
                StringBuilder v2 = new StringBuilder();
                v2.append("refreshCustomRoomOwnerView -- buildMicroParams micPosition : MIC_POSITION_BY_OWNER -- width : ");
                v2.append(p0.width);
                v2.append(" ; height : ");
                v2.append(p0.height);
                String v0 = v2.toString();
                LogUtil.i("room_log ---> IM", v0);
                this.setBackgroundResource(0);
                return p0;
            }
            this.setBackgroundResource(R.drawable.bitmap_ic_room_pk_background);
            LogUtil.i("room_log ---> IM", "refreshCustomRoomOwnerView -- buildMicroParams micPosition : MIC_POSITION_BY_OWNER");
            Context p0 = this.getContext();
            int p0 = DisplayUtils.getScreenWidth(p0);
            double v0 = Math.ceil((((double) (((float) p0) / "refreshCustomRoomOwnerView -- buildMicroParams micPosition : MIC_POSITION_BY_OWNER -- width : ")) * p0.height), " ; height : ");
            StringBuilder v0 = new StringBuilder();
            v0.append("refreshCustomRoomOwnerView -- buildMicroParams micPosition : MIC_POSITION_BY_OWNER ; height : ");
            v0.append(((int) v0));
            String v0 = v0.toString();
            LogUtil.i("room_log ---> IM", v0);
            Context v0 = this.getContext();
            int v0 = DisplayUtils.getScreenWidth(v0);
            StringBuilder v1 = new StringBuilder();
            v1.append("refreshCustomRoomOwnerView -- buildMicroParams micPosition : MIC_POSITION_BY_OWNER ; width : ");
            v1.append((v0 / 2));
            String v1 = v1.toString();
            LogUtil.i("room_log ---> IM", v1);
            RelativeLayout$LayoutParams v1 = new RelativeLayout$LayoutParams((v0 / 2), ((int) v0));
            int p0 = Dimens.getVideoRoomPkLayoutMargin();
            v1.setMargins(0, p0, 0, 0);
            v1.addRule(20);
        }
        return v1;
    }

    private final android.widget.RelativeLayout$LayoutParams i() {
        RelativeLayout$LayoutParams v0 = new RelativeLayout$LayoutParams(-1, -1);
        v0.addRule(20);
        v0.addRule(21);
        v0.addRule(10);
        v0.addRule(12);
        return v0;
    }

    private static final void j(mb.l p0, Object p1) {
        t.f(p0, "$tmp0");
        p0.invoke(p1);
    }

    private final int m(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        String p0 = p0.getAccount();
        boolean v0 = StringUtils.isEmpty(p0);
        if (v0 != 0) {
            StringBuilder v0 = new StringBuilder();
            v0.append("VideoMicroView RTC_LINK_ADD_REMOTE_REMEDY -- parseAddRemoteRemedy -- account : ");
            v0.append(p0);
            String p0 = v0.toString();
            LogUtil.i("room_log ---> IM", p0);
            return -2;
        }
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo p0 = v0.getRoomQueueMemberInfoByAccount(p0);
        if (p0 != 0) {
        } else {
        }
        if (0 != 0) {
            if (p0.mChatRoomMember == 0) {
            } else {
                int p0 = 0.getPosition();
                StringBuilder v1 = new StringBuilder();
                v1.append("VideoMicroView RTC_LINK_ADD_REMOTE_REMEDY -- parseAddRemoteRemedy -- roomMicInfo micPos : ");
                v1.append(p0);
                String p0 = v1.toString();
                LogUtil.i("room_log ---> IM", p0);
                int p0 = 0.getPosition();
                return p0;
            }
        }
        StringBuilder v0 = new StringBuilder();
        v0.append("VideoMicroView RTC_LINK_ADD_REMOTE_REMEDY -- parseAddRemoteRemedy -- roomQueueInfo : ");
        v0.append(p0);
        String p0 = v0.toString();
        LogUtil.i("room_log ---> IM", p0);
        return v1;
    }

    private final void n(int p0) {
        if (p0 == -1) {
            StringBuilder v0 = new StringBuilder();
            v0.append("refreshCustomRoomOwnerMicroState -- micPosition : ");
            v0.append(p0);
            String p0 = v0.toString();
            LogUtil.d("room_log ---> IM", p0);
            return;
        }
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoByMicPosition(p0);
        if (v0 != 0) {
        } else {
        }
        if (v0 != 0) {
        }
        if (v0.mChatRoomMember != 0) {
            if (0 == 0) {
            } else {
                Object p0 = this.d.get(p0);
                if (((VideoOwnerMicroView) p0) == 0) {
                    LogUtil.d("room_log ---> IM", "refreshCustomRoomOwnerMicroState -- ownerMicroView == null");
                    return;
                }
                RtcEngineManager p0 = RtcEngineManager.get();
                String v0 = v0.mChatRoomMember.getAccount();
                t.e(v0, "getAccount(...)");
                int v0 = Integer.parseInt(v0);
                boolean v1 = 0.isMicMute();
                p0.muteRemoteAudioStream(v0, v1);
                return;
            }
        }
        StringBuilder p0 = new StringBuilder();
        p0.append("refreshCustomRoomOwnerMicroState -- queueInfo error, detail : ");
        p0.append(v0);
        String p0 = p0.toString();
        LogUtil.d(v1, p0);
    }

    private final void o(int p0) {
        LogUtil.d("room_log ---> IM", "refreshCustomRoomOwnerView--");
        Object v0 = this.d.get(p0);
        if (((VideoOwnerMicroView) v0) == 0) {
            AvRoomDataManager v0 = AvRoomDataManager.get();
            RoomQueueInfo v0 = v0.getRoomQueueMemberInfoByMicPosition(p0);
            if (v0 != 0) {
            } else {
            }
            if (0 != 0) {
                if (v0.mChatRoomMember == 0) {
                } else {
                    Context v1 = this.getContext();
                    FrameLayout v0 = new FrameLayout(v1);
                    RelativeLayout$LayoutParams v1 = this.h(p0);
                    this.addView(v0, v1);
                    VideoOwnerMicroView v1 = new VideoOwnerMicroView(v0, p0);
                    v1.g(this);
                    AvRoomDataManager v0 = AvRoomDataManager.get();
                    boolean v0 = v0.isRoomOwner();
                    if (v0 != 0) {
                        if (p0 == 1) {
                        } else {
                        }
                        v1.D(10000, v5);
                        this.d.put(p0, v1);
                        if (p0 == 1) {
                            AvRoomDataManager p0 = AvRoomDataManager.get();
                            boolean p0 = p0.isOwnerOnMic();
                            if (p0 != 0) {
                            }
                        }
                        v1.v(1);
                        StringBuilder v2 = new StringBuilder();
                        v2.append("refreshCustomRoomOwnerView -- micPosition : ");
                        v2.append(p0);
                        v2.append(" ; queue is invalid : ");
                        v2.append(this.d);
                        String p0 = v2.toString();
                        LogUtil.i(v1, p0);
                        if (p0 != -1) {
                            if (p0 != "refreshCustomRoomOwnerView -- micPosition : ") {
                            } else {
                                ViewGroup v1 = this.d.l();
                                AvRoomDataManager v2 = AvRoomDataManager.get();
                                boolean v2 = v2.hasMemberInPk();
                                if (v2 != 0) {
                                RelativeLayout$LayoutParams p0 = this.h(p0);
                                v1.setLayoutParams(p0);
                                AvRoomDataManager p0 = AvRoomDataManager.get();
                                boolean p0 = p0.isOwnerOnMic();
                                this.d.v(p0);
                                this.n("refreshCustomRoomOwnerView -- micPosition : ");
                                } else {
                                this.d.w();
                                this.d.removeAt("refreshCustomRoomOwnerView -- micPosition : ");
                                AvRoomDataManager p0 = AvRoomDataManager.get();
                                boolean p0 = p0.isRoomOwner();
                                if (p0 != 0) {
                                this.t();
                                ViewGroup v3 = this.d.l();
                                RelativeLayout$LayoutParams p0 = this.h(p0);
                                StringBuilder v6 = new StringBuilder();
                                v6.append("microView.getViewGroup() -- setLayoutParams width : ");
                                v6.append(p0.width);
                                v6.append(" ; height : ");
                                v6.append(p0.height);
                                String v4 = v6.toString();
                                LogUtil.i(v1, v4);
                                v3.setLayoutParams(p0);
                                this.d.v(v2);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private final void p() {
        LogUtil.d("room_log ---> IM", "refreshGuestView--");
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoByMicPosition(0);
        if (v0 != 0) {
        } else {
        }
        if (0 != 0) {
            if (this.e == 0) {
                b v1 = b.i();
                Context v2 = this.getContext();
                b v1 = v1.b(v2);
                r v1 = v1.k();
                this.e = v1;
                if (v1 == 0) {
                    return;
                }
                if (v1 != 0) {
                    t v2 = new t(this);
                    v1.setOnMicroContentClickListener(v2);
                }
            }
            if (this.e != 0) {
                this.e.setupView(v0);
                if (this.e != 0) {
                    this.r();
                    b v0 = b.i();
                    v0.m();
                }
            }
        }
    }

    private static final void q(com.kiyo.mobile.room.avroom.widget.micro.VideoMicroView p0, android.view.View p1) {
        t.f(p0, "this$0");
        t.f(p1, "v");
        o p0 = p0.getOnMicroItemClickListener();
        int v0 = p1.getId();
        if (v0 == R.id.btn_room_video_micro_guest_down_mic) {
            if (p0 != 0) {
                p0.d0(0);
                int p1 = p1.getId();
                if (p1 == R.id.cl_video_micro_guest) {
                    if (p0 != 0) {
                        p0.M1(0);
                    }
                }
            }
        }
    }

    private final void r() {
        LogUtil.d("room_log ---> IM", "releaseGuestView--");
        if (this.e != 0) {
            this.e.m();
            ViewParent v2 = this.e.getParent();
            if ((v2 instanceof ViewGroup) != 0) {
            } else {
            }
            if (0 != 0) {
                0.removeView(this.e);
            }
            b v0 = b.i();
            v0.m();
        }
        this.e = 0;
    }

    private final void s() {
        LogUtil.d("room_log ---> IM", "releaseOwnerView--");
        int v0 = this.d.size();
        if (0 < v0) {
            Object v2 = this.d.valueAt(0);
            if (((VideoOwnerMicroView) v2) != 0) {
                ((VideoOwnerMicroView) v2).w();
            }
            // loop back -> :goto_e
        }
        this.d.clear();
    }

    private final void set_delegate(com.kiyo.mobile.room.avroom.widget.micro.d0 p0) {
        this.f.b(this, VideoMicroView.h[0], p0);
    }

    private final void t() {
        Object v0 = this.d.get(-1);
        if (((VideoOwnerMicroView) v0) != 0) {
            ((VideoOwnerMicroView) v0).A();
        }
    }

    public void P() {
        d0 v0 = this.get_delegate();
        if (v0 != 0) {
            v0.P();
        }
    }

    public void Y(String p0) {
        t.f(p0, "userId");
        d0 v0 = this.get_delegate();
        if (v0 != 0) {
            v0.Y(p0);
        }
    }

    public void b(int p0) {
        StringBuilder v0 = new StringBuilder();
        v0.append("refreshMicroView--");
        v0.append(p0);
        String v0 = v0.toString();
        LogUtil.d("room_log ---> IM", v0);
        if (p0 != -2) {
            if (p0 != -1) {
                if (p0 != 0) {
                    if (p0 != 1) {
                    } else {
                        if (p0 == 0) {
                            this.p();
                        } else {
                            this.n(p0);
                            this.o(-1);
                            this.o(1);
                            this.p();
                        }
                    }
                }
            }
        }
    }

    public void c() {
        this.s();
        this.r();
        this.removeAllViews();
    }

    public final void g(com.kiyo.mobile.room.avroom.widget.micro.d0 p0) {
        this.set_delegate(p0);
    }

    public final void k() {
        int v0 = this.d.size();
        if (0 < v0) {
            Object v2 = this.d.valueAt(0);
            if (((VideoOwnerMicroView) v2) != 0) {
                ((VideoOwnerMicroView) v2).o();
            }
            // loop back -> :goto_7
        }
    }

    public final void l() {
        int v0 = this.d.size();
        if (0 < v0) {
            Object v2 = this.d.valueAt(0);
            if (((VideoOwnerMicroView) v2) != 0) {
                ((VideoOwnerMicroView) v2).p();
            }
            // loop back -> :goto_7
        }
    }

    public void m0(int p0) {
        d0 v0 = this.get_delegate();
        if (v0 != 0) {
            v0.m0(p0);
        }
    }

    protected void onAttachedToWindow() {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        PublishProcessor v0 = v0.getChatRoomEventObservable();
        VideoMicroView$onAttachedToWindow$1 v1 = new VideoMicroView$onAttachedToWindow$1(this);
        s v2 = new s(v1);
        b v0 = v0.m(v2);
        this.g = v0;
        this.onAttachedToWindow();
    }

    protected void onDetachedFromWindow() {
        if (this.g != 0) {
            boolean v2 = this.g.isDisposed();
            if (v2 == 0) {
            } else {
            }
            if (0 != 0) {
                0.dispose();
            }
        }
        this.g = 0;
        this.c();
        this.onDetachedFromWindow();
    }

    public final void u(android.os.Bundle p0) {
        t.f(p0, "bundle");
        long v0 = p0.getLong("KEY_UID", 0, v2);
        int v2 = p0.getInt("KEY_FRAME_TYPE", 1);
        int p0 = p0.getInt("KEY_RENDER_RESOURCE", 1);
        AvRoomDataManager v4 = AvRoomDataManager.get();
        int v0 = v4.getMicPosition(v0, 0);
        if (-2147483648 == v0) {
            return;
        }
        if (v0 != -1) {
            if (v0 != 0) {
                if (v0 != 1) {
                    if (this.e != 0) {
                        this.e.n();
                        if (v2 == 2) {
                            if (this.e == 2) {
                                Object p0 = this.d.get(v0);
                                if (((VideoOwnerMicroView) p0) != 0) {
                                ((VideoOwnerMicroView) p0).F();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void v() {
        RtcEngineManager v0 = RtcEngineManager.get();
        v0.switchCameraFacing();
    }

}