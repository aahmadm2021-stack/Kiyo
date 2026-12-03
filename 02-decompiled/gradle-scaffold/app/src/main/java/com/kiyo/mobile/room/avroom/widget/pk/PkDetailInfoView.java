package com.kiyo.mobile.room.avroom.widget.pk;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import c9.a;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.databinding.LayoutWidgetPkMicroItemBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.room.pk.PkResultInfo;
import com.tongdaxing.xchat_core.bean.room.pk.PkValueInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.praise.IPraiseCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import h9.h;
import io.reactivex.processors.PublishProcessor;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.text.k;
import kotlin.v;

// Source file: SourceFile
public final class PkDetailInfoView extends androidx.constraintlayout.widget.ConstraintLayout implements com.kiyo.mobile.room.avroom.widget.pk.c {
    public static final com.kiyo.mobile.room.avroom.widget.pk.PkDetailInfoView$a h;
    static final kotlin.reflect.j[] i;
    private final com.tongdaxing.erban.databinding.LayoutWidgetPkMicroItemBinding a;
    private final com.tongdaxing.erban.libcommon.ext.n b;
    private long c;
    private int d;
    private java.util.List e;
    private int f;
    private String g;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(PkDetailInfoView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/pk/PkDetailInfoViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        PkDetailInfoView.i = new j[][1];
        PkDetailInfoView$a v0 = new PkDetailInfoView$a(0);
        PkDetailInfoView.h = v0;
    }

    public PkDetailInfoView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public PkDetailInfoView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater v0 = LayoutInflater.from(p0);
        LayoutWidgetPkMicroItemBinding v0 = LayoutWidgetPkMicroItemBinding.inflate(v0, this, 1);
        t.e(v0, "inflate(...)");
        this.a = v0;
        n v1 = new n();
        this.b = v1;
        this.f = -2;
        this.g = "";
        TypedArray p0 = p0.obtainStyledAttributes(p1, a.J1, p2, 0);
        int p1 = p0.getInt(0, -2);
        this.f = p1;
        p0.recycle();
        v0.rvLeftList.c(this);
        v0.rvRightList.c(this);
        f p1 = new f(this);
        v0.ivFollow.setOnClickListener(p1);
        g p1 = new g(this);
        v0.ivMicroState.setOnClickListener(p1);
    }

    public PkDetailInfoView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    private final com.kiyo.mobile.room.avroom.widget.pk.h get_delegate() {
        Object v0 = this.b.a(this, PkDetailInfoView.i[0]);
        return ((h) v0);
    }

    public static void k(com.kiyo.mobile.room.avroom.widget.pk.PkDetailInfoView p0, android.view.View p1) {
        PkDetailInfoView.n(p0, p1);
    }

    public static void l(com.kiyo.mobile.room.avroom.widget.pk.PkDetailInfoView p0, android.view.View p1) {
        PkDetailInfoView.m(p0, p1);
    }

    private static final void m(com.kiyo.mobile.room.avroom.widget.pk.PkDetailInfoView p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.g != 0) {
            int v0 = p0.g.length();
            if (v0 > 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                boolean v0 = p0.isSelected();
                if (v0 != 0) {
                    IBaseCore v0 = CoreManager.getCore(IPraiseCore.class);
                    ((IPraiseCore) v0).cancelPraise(0, 0);
                } else {
                    IBaseCore v0 = CoreManager.getCore(IPraiseCore.class);
                    ((IPraiseCore) v0).praise(0);
                }
                p0.setEnabled(0);
            }
        }
    }

    private static final void n(com.kiyo.mobile.room.avroom.widget.pk.PkDetailInfoView p0, android.view.View p1) {
        t.f(p0, "this$0");
        h p1 = p0.get_delegate();
        if (p1 != 0) {
            p1.m3(p0.f);
        }
    }

    private final void p() {
        this.e = 0;
    }

    private final void q() {
        c.i(this.a.ivResultRight);
        c.i(this.a.ivResultLeft);
        this.d = 0;
    }

    private final void setPkResultInfo(int p0) {
        if (this.f == -1) {
        } else {
        }
        if (0 != 0) {
        } else {
        }
        this.a.ivResultLeft.setImageResource(0);
        if (0 != 0) {
        } else {
        }
        this.a.ivResultLeft.setVisibility(8);
        if (0 != 0) {
        }
        this.a.ivResultRight.setImageResource(0);
        if (0 != 0) {
        }
        this.a.ivResultRight.setVisibility(8);
    }

    private final void set_delegate(com.kiyo.mobile.room.avroom.widget.pk.h p0) {
        this.b.b(this, PkDetailInfoView.i[0], p0);
    }

    private final void t() {
        if (this.f == -1) {
        } else {
        }
        if (0 != 0) {
        } else {
        }
        this.a.rvLeftList.setVisibility(8);
        if (0 != 0) {
        } else {
        }
        this.a.rvLeftList.d(0, 0, this.f);
        if (0 != 0) {
        }
        this.a.rvRightList.setVisibility(8);
        if (0 != 0) {
        } else {
        }
        this.a.rvRightList.d(this.e, (0 ^ 1), this.f);
    }

    private final void u(String p0, boolean p1) {
        boolean p0 = k.s(p0, this.g, 1);
        if (p0 != 0) {
            this.a.ivFollow.setSelected(p1);
            this.a.ivFollow.setEnabled(1);
        }
    }

    private final void v() {
        if (this.d == 0) {
            this.q();
        } else {
            if (this.d == 1) {
            } else {
            }
            this.setPkResultInfo(R.mipmap.ic_pk_result_lose_small);
        }
    }

    public static void y(com.kiyo.mobile.room.avroom.widget.pk.PkDetailInfoView p0, String p1, String p2, String p3, int p4, int p5, Object p6) {
        if ((p5 & 8) != 0) {
        }
        p0.x(p1, p2, p3, 1);
    }

    public void d(com.tongdaxing.xchat_core.bean.room.pk.ContributeInfo p0) {
        t.f(p0, "pkContributeInfo");
        if (Double.compare(this.c, 0) <= 0) {
            StringBuilder p0 = new StringBuilder();
            p0.append("PkDetailInfoView onItemClick roomId == ");
            p0.append(this.c, v1);
            String p0 = p0.toString();
            LogUtil.i("room_log ---> IM", p0);
            return;
        }
        IMNetEaseManager p0 = IMNetEaseManager.get();
        PublishProcessor p0 = p0.getChatRoomEventObservable();
        RoomEvent v0 = new RoomEvent();
        RoomEvent v0 = v0.setEvent(120);
        String v1 = String.valueOf(this.c, "PkDetailInfoView onItemClick roomId == ");
        RoomEvent v0 = v0.setRoomId(v1);
        p0.onNext(v0);
    }

    public final int getPkResult() {
        return this.d;
    }

    public final long getPkRoomId() {
        return this.c;
    }

    // Signature: ()Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/room/pk/ContributeInfo;>;
    public final java.util.List getPkRoomSenders() {
        return this.e;
    }

    public final void o(com.kiyo.mobile.room.avroom.widget.pk.h p0) {
        this.set_delegate(p0);
    }

    protected void onAttachedToWindow() {
        this.onAttachedToWindow();
        CoreManager.addClient(this);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/praise/IPraiseClient;")
    public final void onCanceledPraise(String p0, boolean p1) {
        t.f(p0, "canceledUid");
        this.u(p0, 0);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/praise/IPraiseClient;")
    public final void onCanceledPraiseFaith(String p0, String p1) {
        t.f(p0, "error");
        t.f(p1, "canceledUid");
        this.u(p1, 0);
    }

    protected void onDetachedFromWindow() {
        this.f = -2;
        this.d = 0;
        CoreManager.removeClient(this);
        this.e = 0;
        this.onDetachedFromWindow();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/praise/IPraiseClient;")
    public final void onIsLiked(boolean p0, String p1) {
        t.f(p1, "uid");
        this.u(p1, p0);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/praise/IPraiseClient;")
    public final void onIsLikedFail(String p0, String p1) {
        t.f(p1, "uid");
        this.u(p1, 0);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/praise/IPraiseClient;")
    public final void onPraise(String p0) {
        t.f(p0, "likeUid");
        this.u(p0, 1);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/praise/IPraiseClient;")
    public final void onPraiseFaith(String p0, String p1) {
        t.f(p0, "error");
        t.f(p1, "likeUid");
        this.u(p1, 0);
    }

    public final void r() {
        this.p();
        this.c = 0;
        this.q();
    }

    public final void s(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        t.f(p0, "roomEvent");
        int v0 = p0.getEvent();
        if (v0 != 106) {
            if (v0 != 107) {
            } else {
                PkResultInfo p0 = p0.getPkResultInfo();
                int v0 = p0.getResult();
                if (v0 == 0) {
                } else {
                }
                if (0 == 0) {
                } else {
                }
                if (0 != 0) {
                    AvRoomDataManager v0 = AvRoomDataManager.get();
                    RoomQueueInfo v0 = v0.getRoomQueueMemberInfoByMicPosition(this.f);
                    if (v0 != 0) {
                        if (v0.mChatRoomMember != 0) {
                        } else {
                        }
                        if (0 != 0) {
                        }
                        if (v0 != 0) {
                            t.c(v0.mChatRoomMember);
                            String v0 = v0.mChatRoomMember.getAccount();
                            long v1 = 0.getLoseUid();
                            String p0 = String.valueOf(v1, 0);
                            boolean p0 = t.a(v0, p0);
                            if (p0 != 0) {
                            } else {
                            }
                            this.setPkResultInfo(R.mipmap.ic_pk_result_win_small);
                            PkValueInfo p0 = R.mipmap.ic_pk_result_win_small.getPkValueInfo();
                            t.e(p0, "getPkValueInfo(...)");
                            if (this.f == -1) {
                                List p0 = p0.getRoomSenders();
                            } else {
                                List p0 = p0.getOtherRoomSenders();
                            }
                            this.e = p0;
                            this.t();
                        }
                    }
                }
            }
        }
    }

    public final void setPkResult(int p0) {
        this.d = p0;
    }

    public final void setPkRoomId(long p0) {
        this.c = p0;
    }

    // Signature: (Ljava/util/List<Lcom/tongdaxing/xchat_core/bean/room/pk/ContributeInfo;>;)V
    public final void setPkRoomSenders(java.util.List p0) {
        this.e = p0;
    }

    public final void w() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        if (this.f == 1) {
        } else {
        }
        if (0 != 0) {
        } else {
        }
        if (0 != 0) {
            RoomQueueInfo v0 = 0.getRoomQueueMemberInfoByMicPosition(1);
            if (v0 != 0) {
                if (v0.mChatRoomMember != 0) {
                    if (v0.mRoomMicInfo != 0) {
                    } else {
                    }
                    if (0 != 0) {
                    } else {
                    }
                    if (0 != 0) {
                        boolean v0 = 0.mRoomMicInfo.isMicMute();
                        if (v0 != 0) {
                        } else {
                        }
                        this.a.ivMicroState.setImageResource(R.mipmap.ic_solo_room_pk_open_mic);
                        c.n(this.a.ivMicroState);
                    }
                    if (v.a == 0) {
                        this.a.ivMicroState.setImageResource(0);
                        c.i(this.a.ivMicroState);
                    }
                }
            }
        }
    }

    public final void x(String p0, String p1, String p2, int p3) {
        t.f(p0, "account");
        this.g = p0;
        this.v();
        this.t();
        if (this.f == -1) {
            c.i(this.a.groupDetail);
            this.a.ivDetailAvatar.setImageDrawable(0);
            this.a.tvDetailNick.setText("");
        } else {
            c.n(this.a.groupDetail);
            if (p2 != 0) {
            } else {
            }
            this.a.tvDetailNick.setText("");
            h.h(this.a.ivDetailAvatar, p1, 1, 0, 0, 12, 0);
        }
        if (1 == p3) {
            c.n(this.a.groupInfo);
            c.i(this.a.ivMicroState);
            c.n(this.a.ivBlurAvatar);
            if (p2 != 0) {
            } else {
            }
            this.a.tvNick.setText("");
            this.a.ivDetailAvatar.setImageDrawable(0);
            h.h(this.a.ivAvatar, p1, 0, 0, 0, 14, 0);
            h.z(this.a.ivBlurAvatar, p1, 0, 2, 0);
        } else {
            this.w();
            c.i(this.a.groupInfo);
            c.i(this.a.ivBlurAvatar);
            this.a.ivBlurAvatar.setImageDrawable(0);
        }
        if (this.f == 1) {
            AvRoomDataManager p1 = AvRoomDataManager.get();
            boolean p1 = p1.isOwner(p0);
            if (p1 == 0) {
                IBaseCore p1 = CoreManager.getCore(IPraiseCore.class);
                ((IPraiseCore) p1).isPraised(p0);
            }
        }
    }

    public final void z(boolean p0, String p1) {
        f.h(this.a.ivAvatarBackground, p0);
        f.h(this.a.ivBackgroundState, p0);
        if (p0 != 0) {
        } else {
        }
        this.a.groupBackground.setVisibility(8);
        if (p0 != 0) {
            h.z(this.a.ivAvatarBackground, p1, 0, 2, 0);
        } else {
            this.a.ivAvatarBackground.setImageDrawable(0);
        }
    }

    // === Inner / Anonymous Class: PkDetailInfoView$a ===
    // Source file: SourceFile
    public final class PkDetailInfoView$a {
        private PkDetailInfoView$a() {
            super();
        }

        public PkDetailInfoView$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }
}
