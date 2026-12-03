package com.kiyo.mobile.room.avroom.widget.link;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kiyo.mobile.ui.widget.PrettyIDView;
import com.kiyo.mobile.ui.widget.WearPreviewView;
import com.tongdaxing.erban.databinding.LayoutMicroUserInfoBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.user.VipDetailInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import h9.h;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.v;

// Source file: SourceFile
public final class MicroUserInfoView extends androidx.constraintlayout.widget.ConstraintLayout {
    static final kotlin.reflect.j[] c;
    private final com.tongdaxing.erban.libcommon.ext.n a;
    private final com.tongdaxing.erban.databinding.LayoutMicroUserInfoBinding b;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(MicroUserInfoView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/link/MicroUserInfoViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        MicroUserInfoView.c = new j[][1];
    }

    public MicroUserInfoView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public MicroUserInfoView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        n p1 = new n();
        this.a = p1;
        LayoutInflater p0 = LayoutInflater.from(p0);
        LayoutMicroUserInfoBinding p0 = LayoutMicroUserInfoBinding.inflate(p0, this, 1);
        t.e(p0, "inflate(...)");
        this.b = p0;
        MicroUserInfoView$1 p2 = new MicroUserInfoView$1(this);
        c.l(p0.avatar, p2);
        MicroUserInfoView$2 p2 = new MicroUserInfoView$2(this);
        c.l(p0.ivFollow, p2);
        MicroUserInfoView$3 p2 = new MicroUserInfoView$3(this);
        c.l(p0.tvNick, p2);
        MicroUserInfoView$4 p1 = new MicroUserInfoView$4(this);
        c.l(p0.tvId, p1);
        MicroUserInfoView$5 p0 = new MicroUserInfoView$5(this);
        c.l(this, p0);
    }

    public MicroUserInfoView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    private final com.kiyo.mobile.room.avroom.widget.link.c get_delegate() {
        Object v0 = this.a.a(this, MicroUserInfoView.c[0]);
        return ((c) v0);
    }

    public static final com.kiyo.mobile.room.avroom.widget.link.c k(com.kiyo.mobile.room.avroom.widget.link.MicroUserInfoView p0) {
        c p0 = p0.get_delegate();
        return p0;
    }

    private final void set_delegate(com.kiyo.mobile.room.avroom.widget.link.c p0) {
        this.a.b(this, MicroUserInfoView.c[0], p0);
    }

    public final boolean getAttentionState() {
        boolean v0 = this.b.ivFollow.isSelected();
        return v0;
    }

    public final void l(com.kiyo.mobile.room.avroom.widget.link.c p0) {
        this.set_delegate(p0);
    }

    public final void m() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 == 0) {
            return;
        }
        AvRoomDataManager v1 = AvRoomDataManager.get();
        long v2 = v0.getUid();
        String v2 = String.valueOf(v2, v3);
        RoomQueueInfo v1 = v1.getRoomQueueMemberInfoByAccount(v2);
        if (v1 != 0) {
            if (v1.mChatRoomMember == 0) {
            } else {
                String v4 = v1.mChatRoomMember.getAvatar();
                String v5 = v1.mChatRoomMember.getHeadwearUrl();
                String v6 = v1.mChatRoomMember.getHeadwearVggUrl();
                int v7 = v1.mChatRoomMember.getGender();
                List v8 = v1.mChatRoomMember.getHeadwearCustomize();
                this.b.avatar.k(v4, v5, v6, v7, v8);
                boolean v2 = v0.isVideoRoom();
                if (v2 != 0) {
                    String v3 = v0.getNick();
                    this.b.tvNick.setText(v3);
                } else {
                    String v3 = v0.getTitle();
                    boolean v3 = StringUtils.isNotEmpty(v3);
                    if (v3 != 0) {
                        String v3 = v0.getTitle();
                    } else {
                        String v3 = v0.getNick();
                    }
                    this.b.tvNick.setText(v3);
                }
                long v3 = v1.mChatRoomMember.getErbanNo();
                Long v3 = Long.valueOf(v3, v4);
                boolean v4 = v1.mChatRoomMember.isHasPrettyErbanNo();
                int v5 = v1.mChatRoomMember.getNoLevel();
                Integer v5 = Integer.valueOf(v5);
                this.b.tvId.h(v3, v4, v5);
                VipDetailInfo v1 = v1.mChatRoomMember.getVip();
                if (v1 != 0) {
                    String v1 = v1.getVipPic();
                } else {
                }
                f.f(this.b.ivNobleFrame, 0);
                String v0 = v0.getRoomLvSmallIcon();
                if (v0 != 0) {
                    int v1 = v0.length();
                    if (v1 > 0) {
                    } else {
                    }
                    if (0 != 0) {
                    }
                    if (v0 != 0) {
                        c.n(this.b.ivRoomLevel);
                        Object v0 = h.n(this.b.ivRoomLevel, v0);
                        if (v0 == 0) {
                            c.i(this.b.ivRoomLevel);
                        }
                    }
                }
            }
        }
    }

    protected void onAttachedToWindow() {
        CoreManager.addClient(this);
        this.onAttachedToWindow();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/praise/IPraiseClient;")
    public final void onCanceledPraise(String p0, boolean p1) {
        AvRoomDataManager p1 = AvRoomDataManager.get();
        boolean p0 = p1.isRoomOwner(p0);
        if (p0 != 0) {
            this.setAttention(0);
        }
    }

    protected void onDetachedFromWindow() {
        CoreManager.removeClient(this);
        this.onDetachedFromWindow();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/praise/IPraiseClient;")
    public final void onPraise(String p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean p0 = v0.isRoomOwner(p0);
        if (p0 != 0) {
            this.setAttention(1);
        }
    }

    public final void setAttention(boolean p0) {
        this.b.ivFollow.setSelected(p0);
        if (p0 != 0) {
        } else {
        }
        this.b.ivFollow.setVisibility(0);
    }

}