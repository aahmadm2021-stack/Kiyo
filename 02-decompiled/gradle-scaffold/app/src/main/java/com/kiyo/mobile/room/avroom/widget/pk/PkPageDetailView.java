package com.kiyo.mobile.room.avroom.widget.pk;

import android.graphics.Paint;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.ToastUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.d;
import com.opensource.svgaplayer.e;
import com.tongdaxing.erban.databinding.LayoutWidgetPkPageDetailBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.pk.PkReadyInfo;
import com.tongdaxing.xchat_core.bean.room.pk.PkResultInfo;
import com.tongdaxing.xchat_core.bean.room.pk.PkValueInfo;
import com.tongdaxing.xchat_core.faceu.repo.FaceBeautySource;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_core.manager.svg.SVGAParserManager;
import h9.k;
import io.reactivex.disposables.b;
import io.reactivex.processors.PublishProcessor;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.v;
import mb.l;
import wa.e;

// Source file: SourceFile
public final class PkPageDetailView extends androidx.constraintlayout.widget.ConstraintLayout implements com.kiyo.mobile.room.avroom.widget.pk.e {
    public static final com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView$b i;
    static final kotlin.reflect.j[] j;
    private boolean a;
    private final com.tongdaxing.erban.databinding.LayoutWidgetPkPageDetailBinding b;
    private io.reactivex.disposables.b c;
    private final kotlin.f d;
    private final com.tongdaxing.erban.libcommon.ext.n e;
    private com.kiyo.mobile.room.avroom.widget.pk.q f;
    private final kotlin.f g;
    private final kotlin.f h;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(PkPageDetailView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/pk/PkPageDetailViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        PkPageDetailView.j = new j[][1];
        PkPageDetailView$b v0 = new PkPageDetailView$b(0);
        PkPageDetailView.i = v0;
    }

    public PkPageDetailView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public PkPageDetailView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p0 = LayoutInflater.from(p0);
        LayoutWidgetPkPageDetailBinding p0 = LayoutWidgetPkPageDetailBinding.inflate(p0, this, 1);
        t.e(p0, "inflate(...)");
        this.b = p0;
        f p2 = g.a(LazyThreadSafetyMode.NONE, PkPageDetailView$delay$2.INSTANCE);
        this.d = p2;
        n p2 = new n();
        this.e = p2;
        f p2 = g.a(LazyThreadSafetyMode.NONE, PkPageDetailView$imageView2$2.INSTANCE);
        this.g = p2;
        f p2 = g.a(LazyThreadSafetyMode.NONE, PkPageDetailView$roundPic$2.INSTANCE);
        this.h = p2;
        p0.pkTimer.set_delegate(this);
        i v0 = new i(this);
        p0.pkDetailOwner.setOnClickListener(v0);
        j v0 = new j(this);
        p0.pkDetailInvitee.setOnClickListener(v0);
        p0.ivSvgaCountdown.setLoops(1);
        PkPageDetailView$a p2 = new PkPageDetailView$a(this);
        this.f = p2;
        p0.ivSvgaStart.setCallback(p2);
        p0.ivSvgaStart.setLoops(1);
    }

    public PkPageDetailView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    private final void A() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoByMicPosition(-1);
        if (v0 != 0) {
            if (v0.mChatRoomMember == 0) {
            } else {
                AvRoomDataManager v1 = AvRoomDataManager.get();
                RoomQueueInfo v1 = v1.getRoomQueueMemberInfoByMicPosition(1);
                if (v1 != 0) {
                    if (v1.mChatRoomMember == 0) {
                    } else {
                        String v2 = v1.mChatRoomMember.getNick();
                        t.e(v2, "getNick(...)");
                        String v1 = v1.mChatRoomMember.getAvatar();
                        String v4 = v0.mChatRoomMember.getNick();
                        t.e(v4, "getNick(...)");
                        String v0 = v0.mChatRoomMember.getAvatar();
                        this.U(v2, v1, v4, v0);
                    }
                }
            }
        }
    }

    private static final void B(mb.l p0, Object p1) {
        t.f(p0, "$tmp0");
        p0.invoke(p1);
    }

    private final void C(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getEvent();
            if (v0 == 0) {
            } else {
            }
            if (0 == 0) {
            } else {
            }
            if (0 != 0) {
                int v4 = 0.getEvent();
                if (v4 != 1) {
                    if (v4 != 9) {
                        if (v4 != 41) {
                            if (v4 != 66) {
                                if (v4 != 6) {
                                if (v4 != 7) {
                                switch (v4) {
                                    case 104: /* branch -> @0xd5 */ break;
                                    case 105: /* branch -> @0xfd */ break;
                                    case 106: /* branch -> @0xbb */ break;
                                    case 107: /* branch -> @0x32 */ break;
                                }
                                PkResultInfo p0 = 0.getPkResultInfo();
                                int p0 = p0.getResult();
                                if (p0 != 3) { /* -> :cond_4b */ }
                                LogUtil.i("PkPageDetailView", "onReceiveRoomEvent --> ROOM_PK_RESULT_CHANGED : PkResultInfo.RESULT_INVALID");
                                ToastUtils.u(R.string.pk_render_video_error);
                                return;
                                AvRoomDataManager p0 = AvRoomDataManager.get();
                                boolean p0 = p0.isRoomOwner();
                                if (p0 == 0) { /* -> :cond_60 */ }
                                PkResultInfo p0 = "onReceiveRoomEvent --> ROOM_PK_RESULT_CHANGED : PkResultInfo.RESULT_INVALID".getPkResultInfo();
                                int p0 = p0.getResultTips();
                                ToastUtils.r(p0);
                                this.b.pkDetailInvitee.s("onReceiveRoomEvent --> ROOM_PK_RESULT_CHANGED : PkResultInfo.RESULT_INVALID");
                                this.b.pkDetailOwner.s("onReceiveRoomEvent --> ROOM_PK_RESULT_CHANGED : PkResultInfo.RESULT_INVALID");
                                this.x(0);
                                PkResultInfo p0 = "onReceiveRoomEvent --> ROOM_PK_RESULT_CHANGED : PkResultInfo.RESULT_INVALID".getPkResultInfo();
                                int p0 = p0.getResult();
                                if (p0 != 0) { /* -> :cond_83 */ }
                                LogUtil.i("room_log ---> IM", "ROOM_PK_RESULT_CHANGED : result : RESULT_DRAW");
                                return;
                                PkResultInfo p0 = "onReceiveRoomEvent --> ROOM_PK_RESULT_CHANGED : PkResultInfo.RESULT_INVALID".getPkResultInfo();
                                int p0 = p0.getResult();
                                if (p0 != 1) { /* -> :cond_90 */ }
                                StringBuilder v5 = new StringBuilder();
                                v5.append("ROOM_PK_RESULT_CHANGED : result : ");
                                v5.append("RESULT_LOSE");
                                String p0 = v5.toString();
                                LogUtil.i("room_log ---> IM", p0);
                                t.e(this.b.pkTimer, "pkTimer");
                                PkResultInfo v0 = "onReceiveRoomEvent --> ROOM_PK_RESULT_CHANGED : PkResultInfo.RESULT_INVALID".getPkResultInfo();
                                int v0 = v0.getResult();
                                PkCountDownTimerView.h(this.b.pkTimer, 0, v0, 1, 0);
                                PkValueInfo p0 = this.b.pkTimer.getPkValueInfo();
                                this.b.pkProgress.c(1, p0);
                                this.b.pkDetailOwner.s(v0);
                                this.b.pkDetailInvitee.s(v0);
                                PkReadyInfo p0 = v0.getPkStartInfo();
                                t.e(p0, "getPkStartInfo(...)");
                                this.z(p0);
                                } else {
                                this.H("getPkStartInfo(...)");
                                this.y();
                                Bundle p0 = p0.getRenderBundle();
                                t.e(p0, "getRenderBundle(...)");
                                this.F(p0);
                                this.N("UP_MIC");
                                this.O("getRenderBundle(...)");
                                }
                                return;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private final void F(android.os.Bundle p0) {
        long v0 = p0.getLong("KEY_UID", 0, v2);
        int v2 = p0.getInt("KEY_FRAME_TYPE", 1);
        int p0 = p0.getInt("KEY_RENDER_RESOURCE", 1);
        if (v2 == 2) {
            if (p0 == 2) {
                RtcEngineManager p0 = RtcEngineManager.get();
                boolean p0 = p0.isAgoraAudioOrganization();
                if (p0 != 0) {
                    AvRoomDataManager p0 = AvRoomDataManager.get();
                    boolean p0 = p0.isRoomOwner();
                    if (p0 == 0) {
                        AvRoomDataManager p0 = AvRoomDataManager.get();
                        boolean p0 = p0.isRoomOwner(v0, 0);
                        if (p0 != 0) {
                            this.a = 1;
                            AvRoomDataManager p0 = AvRoomDataManager.get();
                            RoomQueueInfo p0 = p0.getRoomQueueMemberInfoByMicPosition(-1);
                            if (p0 != 0) {
                                if (p0.mChatRoomMember != 0) {
                                t.c(p0.mChatRoomMember);
                                String v7 = p0.mChatRoomMember.getAccount();
                                String v8 = String.valueOf(v0, 0);
                                boolean v7 = t.a(v7, v8);
                                if (v7 != 0) {
                                } else {
                                }
                                if (0 != 0) {
                                } else {
                                }
                                if (0 != 0) {
                                t.c(0.mChatRoomMember);
                                String v8 = 0.mChatRoomMember.getAccount();
                                t.e(v8, "getAccount(...)");
                                String v9 = 0.mChatRoomMember.getAvatar();
                                String p0 = 0.mChatRoomMember.getNick();
                                this.b.pkDetailOwner.x(v8, v9, p0, 2);
                                }
                                AvRoomDataManager p0 = AvRoomDataManager.get();
                                RoomQueueInfo p0 = p0.getRoomQueueMemberInfoByMicPosition(1);
                                if (p0 != 0) {
                                if (p0.mChatRoomMember == 0) { /* -> :cond_a2 */ }
                                t.c(p0.mChatRoomMember);
                                String v7 = p0.mChatRoomMember.getAccount();
                                String v0 = String.valueOf(v0, 0);
                                boolean v0 = t.a(v7, v0);
                                if (v0 == 0) { /* -> :cond_a2 */ }
                                if (0 == 0) { /* -> :cond_a6 */ }
                                if (p0 == 0) { /* -> :cond_c3 */ }
                                t.c(p0.mChatRoomMember);
                                String v1 = p0.mChatRoomMember.getAccount();
                                t.e(v1, "getAccount(...)");
                                String v2 = p0.mChatRoomMember.getAvatar();
                                String p0 = p0.mChatRoomMember.getNick();
                                this.b.pkDetailInvitee.x(v1, v2, p0, 2);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private final void G(com.tongdaxing.xchat_core.bean.room.pk.PkValueInfo p0) {
        if (p0 != 0) {
            AvRoomDataManager v0 = AvRoomDataManager.get();
            boolean v0 = v0.hasMemberInPk();
            if (v0 != 0) {
            } else {
            }
            if (0 != 0) {
                this.b.pkTimer.i();
                this.A();
                this.setVisibility(0);
                this.b.pkProgress.c(1, 0);
                AvRoomDataManager p0 = AvRoomDataManager.get();
                RoomQueueInfo p0 = p0.getRoomQueueMemberInfoByMicPosition(-1);
                if (p0 != 0) {
                    if (p0.mChatRoomMember != 0) {
                    } else {
                    }
                    if (0 != 0) {
                    } else {
                    }
                    if (0 != 0) {
                        t.c(0.mChatRoomMember);
                        AvRoomDataManager v4 = AvRoomDataManager.get();
                        boolean v4 = v4.isRoomOwner();
                        if (v4 != 0) {
                            String v5 = 0.mChatRoomMember.getAccount();
                            t.e(v5, "getAccount(...)");
                            String v6 = 0.mChatRoomMember.getAvatar();
                            String p0 = 0.mChatRoomMember.getNick();
                            this.b.pkDetailOwner.x(v5, v6, p0, 2);
                        } else {
                            t.e(this.b.pkDetailOwner, "pkDetailOwner");
                            String v6 = p0.getAccount();
                            t.e(v6, "getAccount(...)");
                            String v7 = p0.getAvatar();
                            String v8 = p0.getNick();
                            PkDetailInfoView.y(this.b.pkDetailOwner, v6, v7, v8, 0, 8, 0);
                        }
                    }
                }
                AvRoomDataManager p0 = AvRoomDataManager.get();
                RoomQueueInfo p0 = p0.getRoomQueueMemberInfoByMicPosition(1);
                if (p0 != 0) {
                    if (p0.mChatRoomMember != 0) {
                    }
                    if (1 != 0) {
                    }
                    if (p0 != 0) {
                        t.c(p0.mChatRoomMember);
                        t.e(this.b.pkDetailInvitee, "pkDetailInvitee");
                        String v4 = p0.mChatRoomMember.getAccount();
                        t.e(v4, "getAccount(...)");
                        String v5 = p0.mChatRoomMember.getAvatar();
                        String v6 = p0.mChatRoomMember.getNick();
                        PkDetailInfoView.y(this.b.pkDetailInvitee, v4, v5, v6, 0, 8, 0);
                    }
                }
            }
        }
    }

    private final void H(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.hasNoMemberInPk();
        if (v0 != 0) {
            LogUtil.i("PkPageDetailView", "parseMicQueueStateChanged -- event : MIC_QUEUE_STATE_CHANGE -- hasNoMemberInPk : true");
            return;
        }
        int v0 = "PkPageDetailView".getMicPosition();
        if (v0 != -1) {
            if (v0 != 1) {
            } else {
                RoomQueueInfo p0 = "PkPageDetailView".getRoomQueueInfo();
                this.L(p0);
                RoomQueueInfo p0 = p0.getRoomQueueInfo();
                this.Q(p0);
            }
        }
    }

    private final void I(com.tongdaxing.xchat_core.bean.room.pk.PkValueInfo p0, com.tongdaxing.xchat_core.bean.room.pk.PkReadyInfo p1) {
        if (p0 != 0) {
            List v2 = p0.getRoomSenders();
        } else {
        }
        this.b.pkDetailOwner.setPkRoomSenders(0);
        if (p0 != 0) {
            List v1 = p0.getOtherRoomSenders();
        }
        this.b.pkDetailInvitee.setPkRoomSenders(v1);
        if (p0 != 0) {
            long v3 = p0.getRoomId();
        } else {
            AvRoomDataManager v3 = AvRoomDataManager.get();
            RoomInfo v3 = v3.getCurrentRoomInfo();
            if (v3 != 0) {
                long v3 = v3.getRoomId();
            } else {
            }
        }
        this.b.pkDetailOwner.setPkRoomId(0, v4);
        if (p0 != 0) {
            long v1 = p0.getOtherRoomId();
        } else {
            if (p1 != 0) {
                long v1 = p1.getPkRoomId();
            }
        }
        this.b.pkDetailInvitee.setPkRoomId(v1, 0);
    }

    static void J(com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView p0, com.tongdaxing.xchat_core.bean.room.pk.PkValueInfo p1, com.tongdaxing.xchat_core.bean.room.pk.PkReadyInfo p2, int p3, Object p4) {
        if ((p3 & 2) != 0) {
        }
        p0.I(p1, 0);
    }

    private final void K(com.tongdaxing.xchat_core.bean.room.pk.PkValueInfo p0) {
        if (p0 != 0) {
            int v0 = p0.getPkResult();
            if (v0 == 0) {
            } else {
                int v0 = p0.getPkResult();
                StringBuilder v1 = new StringBuilder();
                v1.append("parsePkPenaltyResult -- pkResult : ");
                v1.append(v0);
                String v0 = v1.toString();
                LogUtil.d("PkPageDetail", v0);
                int v1 = p0.getPkResult();
                if (v1 == 1) {
                } else {
                }
                this.b.pkDetailOwner.setPkResult(2);
                int p0 = p0.getPkResult();
                if (p0 == 1) {
                } else {
                }
                this.b.pkDetailInvitee.setPkResult(1);
                return;
            }
        }
        this.b.pkDetailOwner.setPkResult(0);
        this.b.pkDetailInvitee.setPkResult(0);
    }

    private final void L(com.tongdaxing.xchat_core.bean.RoomQueueInfo p0) {
        if (p0 != 0) {
            if (p0.mChatRoomMember != 0) {
                if (p0.mRoomMicInfo != 0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    boolean v1 = 0.mRoomMicInfo.isBackgroundState();
                    t.c(0.mChatRoomMember);
                    String p0 = 0.mChatRoomMember.getAvatar();
                    this.b.pkDetailInvitee.z(v1, p0);
                    this.b.pkDetailInvitee.w();
                }
            }
        }
    }

    private final void M(com.tongdaxing.xchat_core.bean.room.pk.PkReadyInfo p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoByMicPosition(-1);
        if (v0 != 0) {
            if (v0.mChatRoomMember == 0) {
            } else {
                String v1 = p0.getNick();
                t.e(v1, "getNick(...)");
                String p0 = p0.getAvatar();
                String v3 = v0.mChatRoomMember.getNick();
                t.e(v3, "getNick(...)");
                String v0 = v0.mChatRoomMember.getAvatar();
                this.U(v1, p0, v3, v0);
            }
        }
    }

    private final void N(String p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.hasNoMemberInPk();
        if (v0 != 0) {
            StringBuilder v0 = new StringBuilder();
            v0.append("processMicroQueueStateChanged -- event : ");
            v0.append(p0);
            v0.append(" -- hasNoMemberInPk : true");
            String p0 = v0.toString();
            LogUtil.i("PkPageDetailView", p0);
            return;
        }
        AvRoomDataManager p0 = AvRoomDataManager.get();
        RoomQueueInfo p0 = p0.getRoomQueueMemberInfoByMicPosition(-1);
        this.Q(p0);
        AvRoomDataManager p0 = AvRoomDataManager.get();
        RoomQueueInfo p0 = p0.getRoomQueueMemberInfoByMicPosition(1);
        this.L(p0);
    }

    private final void O(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        int v0 = p0.getEvent();
        if (v0 != 105) {
            int v0 = p0.getEvent();
            if (v0 == 1) {
            } else {
                AvRoomDataManager p0 = AvRoomDataManager.get();
                boolean p0 = p0.hasNoMemberInPk();
                if (p0 != 0) {
                    this.y();
                    return;
                }
                AvRoomDataManager p0 = AvRoomDataManager.get();
                PkValueInfo p0 = p0.getPkInfo();
                PkPageDetailView.J(this, p0, 0, 2, 0);
                this.K(p0);
                this.T();
                this.N("ROOM_RECONNECT");
            } else {
                int v0 = "ROOM_RECONNECT".getEvent();
                if (v0 == 105) {
                    LogUtil.i("room_log ---> IM", "processPkStartStep --> ROOM_PK_START_CHANGED : startCountdown");
                    this.S();
                    Handler v0 = this.getDelay();
                    PkPageDetailView$c v1 = new PkPageDetailView$c(this);
                    v0.postDelayed(v1, 3000, 0);
                } else {
                    AvRoomDataManager v0 = AvRoomDataManager.get();
                    boolean v0 = v0.hasNoMemberInPk();
                    if (v0 != 0) {
                        this.y();
                        return;
                    }
                    AvRoomDataManager v0 = AvRoomDataManager.get();
                    PkValueInfo v0 = v0.getPkInfo();
                    if (v0 != 0) {
                        int v5 = v0.getDurationSecond();
                    } else {
                    }
                    c.n(this.b.ivPkContributeVs);
                    PkPageDetailView.J(this, v0, 0, v1, 0);
                    this.K(v0);
                    this.R();
                    if (-1 == 0) {
                        this.G(v0);
                    } else {
                        if (3000 <= -1) {
                            if (-1 < 3) {
                            } else {
                            }
                            if (0 != 0) {
                                Handler v0 = this.getDelay();
                                l v2 = new l(this);
                                v0.postDelayed(v2, (((long) (3 - -1)) * 1000), this.b.ivPkContributeVs);
                            } else {
                                if ((((long) (3 - -1)) * 1000) >= (3 - -1)) {
                                this.T();
                                }
                            }
                            int p0 = "ROOM_RECONNECT".getEvent();
                            if (p0 == 105) {
                            } else {
                            }
                            this.N("ENTER_ROOM");
                        }
                    }
                }
            }
        }
    }

    private static final void P(com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView p0) {
        t.f(p0, "this$0");
        p0.T();
    }

    private final void Q(com.tongdaxing.xchat_core.bean.RoomQueueInfo p0) {
        if (p0 != 0) {
            if (p0.mRoomMicInfo != 0) {
                if (p0.mChatRoomMember != 0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    boolean v1 = 0.mRoomMicInfo.isBackgroundState();
                    t.c(0.mChatRoomMember);
                    String p0 = 0.mChatRoomMember.getAvatar();
                    this.b.pkDetailOwner.z(v1, p0);
                }
            }
        }
    }

    private final void R() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoByMicPosition(-1);
        if (v0 != 0) {
            if (v0.mChatRoomMember != 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                t.c(0.mChatRoomMember);
                AvRoomDataManager v5 = AvRoomDataManager.get();
                boolean v5 = v5.isRoomOwner();
                if (v5 != 0) {
                    String v6 = 0.mChatRoomMember.getAccount();
                    t.e(v6, "getAccount(...)");
                    String v7 = 0.mChatRoomMember.getAvatar();
                    String v0 = 0.mChatRoomMember.getNick();
                    this.b.pkDetailOwner.x(v6, v7, v0, 2);
                } else {
                    t.e(this.b.pkDetailOwner, "pkDetailOwner");
                    String v7 = v0.getAccount();
                    t.e(v7, "getAccount(...)");
                    String v8 = v0.getAvatar();
                    String v9 = v0.getNick();
                    PkDetailInfoView.y(this.b.pkDetailOwner, v7, v8, v9, 0, 8, 0);
                }
            }
        }
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoByMicPosition(1);
        if (v0 != 0) {
            if (v0.mChatRoomMember != 0) {
            }
            if (1 != 0) {
            }
            if (v0 != 0) {
                t.c(v0.mChatRoomMember);
                t.e(this.b.pkDetailInvitee, "pkDetailInvitee");
                String v5 = v0.mChatRoomMember.getAccount();
                t.e(v5, "getAccount(...)");
                String v6 = v0.mChatRoomMember.getAvatar();
                String v7 = v0.mChatRoomMember.getNick();
                PkDetailInfoView.y(this.b.pkDetailInvitee, v5, v6, v7, 0, 8, 0);
            }
        }
    }

    private final void S() {
        PkPageDetailView$d v0 = new PkPageDetailView$d(this);
        SVGAParserManager.decodeFromAssets$default("roomPk/pk_approach_countdown.svga", v0, 0, 4, 0);
    }

    private final void T() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        PkValueInfo v0 = v0.getPkInfo();
        AvRoomDataManager v1 = AvRoomDataManager.get();
        boolean v1 = v1.hasMemberInPk();
        if (v1 != 0) {
        } else {
        }
        this.setVisibility(8);
        this.b.pkProgress.c(v1, v0);
        this.b.pkTimer.k(v1, v0);
        AvRoomDataManager v0 = AvRoomDataManager.get();
        v0.clearPkInfo();
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoByMicPosition(1);
        this.L(v0);
    }

    private final void U(String p0, String p1, String p2, String p3) {
        if (p1 != 0) {
            int v2 = p1.length();
            if (v2 == 0) {
            } else {
            } else {
            }
            if (1 == 0) {
                if (p3 != 0) {
                    int v2 = p3.length();
                    if (v2 == 0) {
                    }
                    if (1 != 0) {
                    } else {
                        new PkPageDetailView$e().<init>(this, p2, p0, p3, p1);
                        SVGAParserManager.decodeFromAssets$default("roomPk/pk_approach_start.svga", new PkPageDetailView$e(), 0, 4, 0);
                    }
                }
            }
        }
    }

    private final android.os.Handler getDelay() {
        Object v0 = this.d.getValue();
        return ((Handler) v0);
    }

    private final h9.i$a getImageView2() {
        Object v0 = this.g.getValue();
        return ((i$a) v0);
    }

    private final h9.l$b getRoundPic() {
        Object v0 = this.h.getValue();
        return ((l$b) v0);
    }

    private final com.kiyo.mobile.room.avroom.widget.pk.m get_delegate() {
        Object v0 = this.e.a(this, PkPageDetailView.j[0]);
        return ((m) v0);
    }

    public static void k(com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView p0, android.view.View p1) {
        PkPageDetailView.p(p0, p1);
    }

    public static void l(mb.l p0, Object p1) {
        PkPageDetailView.B(p0, p1);
    }

    public static void m(com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView p0) {
        PkPageDetailView.P(p0);
    }

    public static void n(com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView p0, android.view.View p1) {
        PkPageDetailView.o(p0, p1);
    }

    private static final void o(com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView p0, android.view.View p1) {
        t.f(p0, "this$0");
        AvRoomDataManager p1 = AvRoomDataManager.get();
        RoomQueueInfo p1 = p1.getRoomQueueMemberInfoByMicPosition(-1);
        if (p1 != 0) {
            if (p1.mChatRoomMember != 0) {
                m p0 = p0.get_delegate();
                if (p0 != 0) {
                    p0.g1(p1.mChatRoomMember, 0);
                }
            }
        }
    }

    private static final void p(com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView p0, android.view.View p1) {
        t.f(p0, "this$0");
        AvRoomDataManager p1 = AvRoomDataManager.get();
        RoomQueueInfo p1 = p1.getRoomQueueMemberInfoByMicPosition(1);
        if (p1 != 0) {
            if (p1.mChatRoomMember != 0) {
                m p0 = p0.get_delegate();
                if (p0 != 0) {
                    p0.g1(p1.mChatRoomMember, 1);
                }
            }
        }
    }

    public static final h9.i$a q(com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView p0) {
        i$a p0 = p0.getImageView2();
        return p0;
    }

    public static final h9.l$b r(com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView p0) {
        l$b p0 = p0.getRoundPic();
        return p0;
    }

    public static final com.tongdaxing.erban.databinding.LayoutWidgetPkPageDetailBinding s(com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView p0) {
        return p0.b;
    }

    private final void set_delegate(com.kiyo.mobile.room.avroom.widget.pk.m p0) {
        this.e.b(this, PkPageDetailView.j[0], p0);
    }

    public static final void t(com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        p0.C(p1);
    }

    public static final void u(com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView p0) {
        p0.T();
    }

    private final void x(boolean p0) {
        if (p0 != 0) {
        } else {
        }
        this.b.ivSvgaStart.setVisibility(8);
        if (p0 != 0) {
            this.b.ivSvgaStart.w();
        } else {
            this.b.ivSvgaStart.B();
        }
    }

    private final void y() {
        t.e(this.b.pkProgress, "pkProgress");
        PkProgressView.d(this.b.pkProgress, 0, 0, 2, 0);
        this.b.pkTimer.e();
        this.b.pkDetailInvitee.r();
        FaceBeautySource.clearPenaltySticker();
        AvRoomDataManager v0 = AvRoomDataManager.get();
        v0.clearPkInfo();
        this.b.pkDetailOwner.r();
        c.i(this.b.ivPkContributeVs);
        this.x(0);
        c.i(this);
    }

    private final void z(com.tongdaxing.xchat_core.bean.room.pk.PkReadyInfo p0) {
        this.b.pkTimer.i();
        this.M(p0);
        c.n(this);
        c.n(this.b.ivPkContributeVs);
        AvRoomDataManager v0 = AvRoomDataManager.get();
        PkValueInfo v0 = v0.getPkInfo();
        this.b.pkProgress.c(1, v0);
        this.I(v0, p0);
        this.K(v0);
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoByMicPosition(-1);
        if (v0 != 0) {
            if (v0.mChatRoomMember != 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                t.c(0.mChatRoomMember);
                AvRoomDataManager v1 = AvRoomDataManager.get();
                boolean v1 = v1.isRoomOwner();
                if (v1 != 0) {
                    String v5 = 0.mChatRoomMember.getAccount();
                    t.e(v5, "getAccount(...)");
                    String v4 = 0.mChatRoomMember.getAvatar();
                    String v0 = 0.mChatRoomMember.getNick();
                    this.b.pkDetailOwner.x(v5, v4, v0, 2);
                } else {
                    RtcEngineManager v1 = RtcEngineManager.get();
                    boolean v1 = v1.isAgoraAudioOrganization();
                    if (v1 != 0) {
                        if (this.a != 0) {
                            String v5 = v0.getAccount();
                            t.e(v5, v4);
                            String v4 = v0.getAvatar();
                            String v0 = v0.getNick();
                            this.b.pkDetailOwner.x(v5, v4, v0, 2);
                            t.e(this.b.pkDetailOwner, "pkDetailOwner");
                            String v6 = v0.getAccount();
                            t.e(v6, v4);
                            String v7 = v0.getAvatar();
                            String v8 = v0.getNick();
                            PkDetailInfoView.y(this.b.pkDetailOwner, v6, v7, v8, 0, 8, 0);
                        }
                        long v3 = p0.getPkRoomUid();
                        String v1 = String.valueOf(v3, v4);
                        String v3 = p0.getAvatar();
                        String p0 = p0.getNick();
                        this.b.pkDetailInvitee.x(v1, v3, p0, 1);
                    }
                }
            }
        }
    }

    public final void E(String p0) {
        if (p0 != 0) {
            int v2 = p0.length();
            if (v2 == 0) {
            } else {
            } else {
            }
            if (1 == 0) {
                AvRoomDataManager v2 = AvRoomDataManager.get();
                boolean v2 = v2.hasNoMemberInPk();
                if (v2 != 0) {
                } else {
                    AvRoomDataManager v2 = AvRoomDataManager.get();
                    RoomQueueInfo p0 = v2.getRoomQueueMemberInfoByAccount(p0);
                    if (p0 != 0) {
                        if (p0.mRoomMicInfo != 0) {
                            int v2 = p0.mRoomMicInfo.getPosition();
                            if (v2 != -1) {
                                int v2 = p0.mRoomMicInfo.getPosition();
                                if (v2 == 1) {
                                if (p0.mChatRoomMember != 0) {
                                }
                                }
                                if (1 != 0) {
                                } else {
                                }
                                if (0 != 0) {
                                t.c(0.mChatRoomMember);
                                int p0 = 0.mRoomMicInfo.getPosition();
                                if (p0 == -1) {
                                String v3 = 0.mChatRoomMember.getAccount();
                                t.e(v3, "getAccount(...)");
                                String v2 = 0.mChatRoomMember.getAvatar();
                                String v0 = 0.mChatRoomMember.getNick();
                                this.b.pkDetailOwner.x(v3, v2, v0, 2);
                                } else {
                                String v3 = v0.getAccount();
                                t.e(v3, v2);
                                String v2 = v0.getAvatar();
                                String v0 = v0.getNick();
                                this.b.pkDetailInvitee.x(v3, v2, v0, 2);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void b(int p0) {
        if (p0 == 1) {
        } else {
        }
        this.x(0);
    }

    public void c(int p0) {
        FaceBeautySource.INSTANCE.setupPenaltySticker(p0);
    }

    protected void onAttachedToWindow() {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        PublishProcessor v0 = v0.getChatRoomEventObservable();
        PkPageDetailView$onAttachedToWindow$1 v1 = new PkPageDetailView$onAttachedToWindow$1(this);
        k v2 = new k(v1);
        b v0 = v0.m(v2);
        this.c = v0;
        this.onAttachedToWindow();
    }

    protected void onDetachedFromWindow() {
        if (this.c != 0) {
            boolean v2 = this.c.isDisposed();
            if (v2 == 0) {
            } else {
            }
            if (0 != 0) {
                0.dispose();
            }
        }
        this.c = 0;
        this.b.ivSvgaCountdown.k();
        this.b.ivSvgaCountdown.B();
        this.b.ivSvgaCountdown.clearAnimation();
        this.b.ivSvgaCountdown.setVideoItem(0);
        this.b.ivSvgaStart.k();
        this.b.ivSvgaStart.setCallback(0);
        this.b.ivSvgaStart.B();
        this.b.ivSvgaStart.clearAnimation();
        this.b.ivSvgaStart.setVideoItem(0);
        this.f = 0;
        this.b.ivSvgaWait.k();
        this.b.ivSvgaWait.B();
        this.b.ivSvgaWait.clearAnimation();
        this.b.ivSvgaWait.setVideoItem(0);
        this.onDetachedFromWindow();
    }

    public final void v(com.kiyo.mobile.room.avroom.widget.pk.h p0) {
        this.b.pkDetailInvitee.o(p0);
    }

    public final void w(com.kiyo.mobile.room.avroom.widget.pk.m p0) {
        this.set_delegate(p0);
    }

    // === Inner / Anonymous Class: PkPageDetailView$a ===
    // Source file: SourceFile
    public final class PkPageDetailView$a extends com.kiyo.mobile.room.avroom.widget.pk.q {
        final com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView a;

        PkPageDetailView$a(com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView p0) {
            this.a = p0;
            super();
        }

        public void a() {
            LayoutWidgetPkPageDetailBinding v0 = PkPageDetailView.s(this.a);
            c.i(v0.ivSvgaStart);
            v0.ivSvgaStart.B();
            v0.ivSvgaStart.clearAnimation();
            v0.ivSvgaStart.setVideoItem(0);
            LogUtil.i("room_log ---> IM", "startCallback >> onFinished");
        }

    }

    // === Inner / Anonymous Class: PkPageDetailView$b ===
    // Source file: SourceFile
    public final class PkPageDetailView$b {
        private PkPageDetailView$b() {
            super();
        }

        public PkPageDetailView$b(kotlin.jvm.internal.o p0) {
            super();
        }

    }

    // === Inner / Anonymous Class: PkPageDetailView$c ===
    // Source file: SourceFile
    public final class PkPageDetailView$c implements Runnable {
        final com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView a;

        public PkPageDetailView$c(com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView p0) {
            this.a = p0;
            super();
        }

        public final void run() {
            LogUtil.i("room_log ---> IM", "processPkStartStep --> ROOM_PK_START_CHANGED postDelayed : startPk");
            PkPageDetailView.u(this.a);
        }

    }

    // === Inner / Anonymous Class: PkPageDetailView$d ===
    // Source file: SourceFile
    public final class PkPageDetailView$d implements com.opensource.svgaplayer.SVGAParser$c {
        final com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView a;

        PkPageDetailView$d(com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView p0) {
            this.a = p0;
            super();
        }

        public void onComplete(com.opensource.svgaplayer.SVGAVideoEntity p0) {
            t.f(p0, "videoItem");
            LayoutWidgetPkPageDetailBinding v0 = PkPageDetailView.s(this.a);
            LogUtil.i("room_log ---> IM", "decodeFromAssets --> onComplete");
            c.n(v0.ivSvgaCountdown);
            d v1 = new d(p0);
            v0.ivSvgaCountdown.setImageDrawable(v1);
            v0.ivSvgaCountdown.w();
        }

        public void onError() {
            LayoutWidgetPkPageDetailBinding v0 = PkPageDetailView.s(this.a);
            c.i(v0.ivSvgaCountdown);
            v0.ivSvgaCountdown.B();
            v0.ivSvgaCountdown.clearAnimation();
            v0.ivSvgaCountdown.setVideoItem(0);
        }

    }

    // === Inner / Anonymous Class: PkPageDetailView$e ===
    // Source file: SourceFile
    public final class PkPageDetailView$e implements com.opensource.svgaplayer.SVGAParser$c {
        final com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView a;
        final String b;
        final String c;
        final String d;
        final String e;

        PkPageDetailView$e(com.kiyo.mobile.room.avroom.widget.pk.PkPageDetailView p0, String p1, String p2, String p3, String p4) {
            this.a = p0;
            this.b = p1;
            this.c = p2;
            this.d = p3;
            this.e = p4;
            super();
        }

        public void onComplete(com.opensource.svgaplayer.SVGAVideoEntity p0) {
            t.f(p0, "videoItem");
            LayoutWidgetPkPageDetailBinding v0 = PkPageDetailView.s(this.a);
            e v6 = new e();
            k$a.e.c(this.d);
            i$a v3 = PkPageDetailView.q(this.a);
            k$a.e.b(v3);
            l$b v3 = PkPageDetailView.r(this.a);
            k$a.e.d(v3);
            String v3 = k$a.e.a();
            v6.m(v3, "moren");
            k$a.e.c(this.e);
            i$a v3 = PkPageDetailView.q(this.a);
            k$a.e.b(v3);
            l$b v3 = PkPageDetailView.r(this.a);
            k$a.e.d(v3);
            String v3 = k$a.e.a();
            v6.m(v3, "moren2");
            TextPaint v3 = new TextPaint();
            v3.setColor(-1);
            v3.setTextSize(1102053376);
            v6.o(this.b, v3, "mingzi01");
            v6.o(this.c, v3, "mingzi02");
            d v1 = new d(p0, v6);
            v0.ivSvgaStart.setImageDrawable(v1);
            v0.ivSvgaStart.setVisibility(0);
            v0.ivSvgaStart.w();
        }

        public void onError() {
            LogUtil.d("prepareStartValue", "startPkSvga onError --");
            LayoutWidgetPkPageDetailBinding v0 = PkPageDetailView.s(this.a);
            v0.ivSvgaStart.setVisibility(8);
            v0.ivSvgaStart.clearAnimation();
            v0.ivSvgaStart.B();
        }

    }
}
