package com.kiyo.mobile.room.avroom.widget.bottom;

import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.databinding.LayoutRoomAudioBottomViewBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.im.message.IIMMessageCore;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class AudioBottomView extends com.kiyo.mobile.room.avroom.widget.bottom.a {
    private final com.tongdaxing.erban.databinding.LayoutRoomAudioBottomViewBinding e;

    public AudioBottomView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public AudioBottomView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p0 = LayoutInflater.from(p0);
        LayoutRoomAudioBottomViewBinding p0 = LayoutRoomAudioBottomViewBinding.inflate(p0, this, 1);
        t.e(p0, "inflate(...)");
        this.e = p0;
        AudioBottomView$1 p2 = new AudioBottomView$1(this);
        c.l(p0.rlRoomOperate, p2);
        AudioBottomView$2 p2 = new AudioBottomView$2(this);
        c.l(p0.iconRoomOpenMic, p2);
        AudioBottomView$3 p2 = new AudioBottomView$3(this);
        c.l(p0.ivRoomSendMsg, p2);
        AudioBottomView$4 p2 = new AudioBottomView$4(this);
        c.l(p0.iconRoomSendGift, p2);
        AudioBottomView$5 p2 = new AudioBottomView$5(this);
        c.l(p0.iconRoomFace, p2);
        AudioBottomView$6 p1 = new AudioBottomView$6(this);
        c.l(p0.iconRoomOpenRemoteMic, p1);
    }

    public AudioBottomView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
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

    public void p() {
        c.i(this.e.iconRoomOpenMic);
    }

    public void q() {
        c.n(this.e.iconRoomOpenMic);
    }

    public void setMicBtnEnable(boolean p0) {
        this.e.iconRoomOpenMic.setClickable(p0);
    }

    public void setMicBtnOpen(boolean p0) {
        if (p0 != 0) {
        } else {
        }
        this.e.iconRoomOpenMic.setImageResource(R.mipmap.icon_room_close_mic);
    }

    public void setRemoteMuteOpen(boolean p0) {
        if (p0 != 0) {
        } else {
        }
        this.e.iconRoomOpenRemoteMic.setImageResource(R.mipmap.icon_remote_mute_open);
    }

}