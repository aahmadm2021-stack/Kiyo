package com.kiyo.mobile.room.avroom.widget.bottom;

import android.view.LayoutInflater;
import android.view.View;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.databinding.LayoutRoomVideoSlaveBottomViewBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.im.message.IIMMessageCore;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import kotlin.jvm.internal.t;
import m9.b;

// Source file: SourceFile
public final class VideoSlaveBottomView extends com.kiyo.mobile.room.avroom.widget.bottom.a {
    private final com.tongdaxing.erban.databinding.LayoutRoomVideoSlaveBottomViewBinding e;

    public VideoSlaveBottomView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public VideoSlaveBottomView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p0 = LayoutInflater.from(p0);
        LayoutRoomVideoSlaveBottomViewBinding p0 = LayoutRoomVideoSlaveBottomViewBinding.inflate(p0, this, 1);
        t.e(p0, "inflate(...)");
        this.e = p0;
    }

    public VideoSlaveBottomView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static void r(com.kiyo.mobile.room.avroom.widget.bottom.VideoSlaveBottomView p0, android.view.View p1) {
        VideoSlaveBottomView.t(p0, p1);
    }

    private static final void t(com.kiyo.mobile.room.avroom.widget.bottom.VideoSlaveBottomView p0, android.view.View p1) {
        t.f(p0, "this$0");
        c p0 = p0.get_connectMicroDelegate();
        if (p0 != 0) {
            p0.L1();
        }
    }

    public void m() {
        IBaseCore v1 = CoreManager.getCore(IIMMessageCore.class);
        if (((IIMMessageCore) v1) != 0) {
            int v1 = ((IIMMessageCore) v1).queryUnreadMsg();
        } else {
        }
        if (0 > 0) {
        }
        c.o(this.e.ivRoomMsgMark, 1);
    }

    public void n() {
        VideoSlaveBottomView$onEnterRoom$1 v1 = new VideoSlaveBottomView$onEnterRoom$1(this);
        c.l(this.e.iconRoomSendMsg, v1);
        VideoSlaveBottomView$onEnterRoom$2 v1 = new VideoSlaveBottomView$onEnterRoom$2(this);
        c.l(this.e.iconRoomSendGift, v1);
        VideoSlaveBottomView$onEnterRoom$3 v1 = new VideoSlaveBottomView$onEnterRoom$3(this);
        c.l(this.e.rlRoomOperate, v1);
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 != 0) {
            int v0 = v0.getPublicChatSwitch();
            if (v0 == 0) {
            } else {
            }
            this.setInputMsgBtnEnable(0);
        }
        this.m();
    }

    protected void onDetachedFromWindow() {
        this.e.svgaRoomLianMicro.k();
        this.e.svgaRoomLianMicro.B();
        this.e.svgaRoomLianMicro.clearAnimation();
        this.e.svgaRoomLianMicro.setVideoItem(0);
        this.e.iconRoomSendGift.k();
        this.e.iconRoomSendGift.B();
        this.e.iconRoomSendGift.clearAnimation();
        this.e.iconRoomSendGift.setVideoItem(0);
        this.onDetachedFromWindow();
    }

    public final void s() {
        Object v0 = b.a("room_is_lian_micro_used", Boolean.FALSE);
        t.d(v0, "null cannot be cast to non-null type kotlin.Boolean");
        boolean v0 = ((Boolean) v0).booleanValue();
        if (v0 != 0) {
        } else {
        }
        this.e.ivRoomLianMicroNew.setVisibility(8);
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.isApplyLianMicro();
        if (v0 == 0) {
            AvRoomDataManager v0 = AvRoomDataManager.get();
            boolean v0 = v0.isInLianMicro();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                this.e.ivRoomLianMicro.setSelected(1);
                this.e.svgaRoomLianMicro.w();
            } else {
                this.e.ivRoomLianMicro.setSelected(0);
                this.e.svgaRoomLianMicro.B();
            }
            e v1 = new e(this);
            this.e.rlRoomLianMicro.setOnClickListener(v1);
        }
    }

}