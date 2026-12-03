package com.kiyo.mobile.room.avroom.widget.bottom;

import android.view.LayoutInflater;
import android.view.View;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.databinding.LayoutWidgetVideoBottomBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.im.message.IIMMessageCore;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import kotlin.jvm.internal.t;
import kotlin.v;

// Source file: SourceFile
public final class VideoMasterBottomView extends com.kiyo.mobile.room.avroom.widget.bottom.a {
    private final com.tongdaxing.erban.databinding.LayoutWidgetVideoBottomBinding e;

    public VideoMasterBottomView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public VideoMasterBottomView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p0 = LayoutInflater.from(p0);
        LayoutWidgetVideoBottomBinding p0 = LayoutWidgetVideoBottomBinding.inflate(p0, this, 1);
        t.e(p0, "inflate(...)");
        this.e = p0;
        VideoMasterBottomView$1 p2 = new VideoMasterBottomView$1(this);
        c.l(p0.rlRoomOperate, p2);
        VideoMasterBottomView$2 p2 = new VideoMasterBottomView$2(this);
        c.l(p0.ivRoomMessage, p2);
        VideoMasterBottomView$3 p2 = new VideoMasterBottomView$3(this);
        c.l(p0.ivPk, p2);
        VideoMasterBottomView$4 p1 = new VideoMasterBottomView$4(this);
        c.l(p0.ivRoomClose, p1);
        this.m();
    }

    public VideoMasterBottomView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static void r(com.kiyo.mobile.room.avroom.widget.bottom.VideoMasterBottomView p0, android.view.View p1) {
        VideoMasterBottomView.u(p0, p1);
    }

    private static final void u(com.kiyo.mobile.room.avroom.widget.bottom.VideoMasterBottomView p0, android.view.View p1) {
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
        this.s();
    }

    protected void onDetachedFromWindow() {
        this.e.svgaRoomLianMicro.k();
        this.e.svgaRoomLianMicro.B();
        this.e.svgaRoomLianMicro.clearAnimation();
        this.e.svgaRoomLianMicro.setVideoItem(0);
        this.onDetachedFromWindow();
    }

    public final void s() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 != 0) {
            int v0 = v0.getType();
            if (v0 != 8) {
            } else {
            }
            this.e.ivPk.setVisibility(8);
        } else {
        }
        if (0 == 0) {
            this.e.ivPk.setVisibility(8);
        }
    }

    public final void t(boolean p0, boolean p1) {
        c.o(this.e.ivRoomLianMicroNew, p0);
        this.e.ivRoomLianMicro.setSelected(p1);
        if (p1 != 0) {
            this.e.svgaRoomLianMicro.w();
        } else {
            this.e.svgaRoomLianMicro.B();
        }
        d p1 = new d(this);
        this.e.svgaRoomLianMicro.setOnClickListener(p1);
    }

}