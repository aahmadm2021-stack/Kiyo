package com.kiyo.mobile.room.avroom.widget.bottom;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.ToastUtils;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import z4.b;

// Source file: SourceFile
public abstract class a extends androidx.constraintlayout.widget.ConstraintLayout implements com.kiyo.mobile.room.avroom.widget.bottom.b {
    static final kotlin.reflect.j[] d;
    private boolean a;
    private final com.tongdaxing.erban.libcommon.ext.n b;
    private final com.tongdaxing.erban.libcommon.ext.n c;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(a.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/bottom/BaseBottomViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][2][0] = v1;
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(a.class, "_connectMicroDelegate", "get_connectMicroDelegate()Lcom/kiyo/mobile/room/avroom/widget/bottom/VideoBottomViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][2][1] = v1;
        a.d = new j[][2];
    }

    public a(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        this.a = 1;
        n p0 = new n();
        this.b = p0;
        n p0 = new n();
        this.c = p0;
    }

    private final com.kiyo.mobile.room.avroom.widget.bottom.b get_delegate() {
        Object v0 = this.b.a(this, a.d[0]);
        return ((b) v0);
    }

    private final void set_delegate(com.kiyo.mobile.room.avroom.widget.bottom.b p0) {
        this.b.b(this, a.d[0], p0);
    }

    public void A3() {
        b.c("room_click_gift");
        b v0 = this.get_delegate();
        if (v0 != 0) {
            v0.A3();
        }
    }

    public void D() {
        if (this.a == 0) {
            ToastUtils.u(R.string.public_screen_room_turned_off);
            return;
        }
        b.c("room_click_message");
        b v0 = this.get_delegate();
        if (v0 != 0) {
            v0.D();
        }
    }

    public void E0() {
        b v0 = this.get_delegate();
        if (v0 != 0) {
            v0.E0();
        }
    }

    public void F1() {
        b v0 = this.get_delegate();
        if (v0 != 0) {
            v0.F1();
        }
    }

    public void I2() {
        b v0 = this.get_delegate();
        if (v0 != 0) {
            v0.I2();
        }
    }

    public void J2() {
        b v0 = this.get_delegate();
        if (v0 != 0) {
            v0.J2();
        }
    }

    protected final com.kiyo.mobile.room.avroom.widget.bottom.c get_connectMicroDelegate() {
        Object v0 = this.c.a(this, a.d[1]);
        return ((c) v0);
    }

    public final void k(com.kiyo.mobile.room.avroom.widget.bottom.c p0) {
        this.set_connectMicroDelegate(p0);
    }

    public void k3() {
        b.c("room_click_tool");
        b v0 = this.get_delegate();
        if (v0 != 0) {
            v0.k3();
        }
    }

    public final void l(com.kiyo.mobile.room.avroom.widget.bottom.b p0) {
        this.set_delegate(p0);
    }

    public abstract void m();

    public abstract void n();

    public final void o() {
        RtcEngineManager v0 = RtcEngineManager.get();
        boolean v0 = v0.isAudienceRole();
        if (v0 != 0) {
            this.setMicBtnEnable(0);
            this.setMicBtnOpen(0);
        } else {
            RtcEngineManager v0 = RtcEngineManager.get();
            boolean v0 = v0.isMute();
            if (v0 != 0) {
                this.setMicBtnEnable(1);
                this.setMicBtnOpen(0);
            } else {
                this.setMicBtnEnable(1);
                this.setMicBtnOpen(1);
            }
        }
    }

    protected void onAttachedToWindow() {
        CoreManager.addClient(this);
        this.onAttachedToWindow();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/IUserClient;")
    public final void onCurrentUserInfoUpdate(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        this.m();
    }

    protected void onDetachedFromWindow() {
        CoreManager.removeClient(this);
        this.onDetachedFromWindow();
    }

    // Signature: (Ljava/util/List<+Lcom/netease/nimlib/sdk/msg/model/RecentContact;>;)V
    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/im/message/IIMMessageCoreClient;")
    public final void onReceiveRecentContactChanged(java.util.List p0) {
        this.m();
    }

    public void p() {
        return;
    }

    public void q() {
        return;
    }

    public void setInputMsgBtnEnable(boolean p0) {
        this.a = p0;
    }

    public void setMicBtnEnable(boolean p0) {
        return;
    }

    public void setMicBtnOpen(boolean p0) {
        return;
    }

    public void setRemoteMuteOpen(boolean p0) {
        return;
    }

    protected final void set_connectMicroDelegate(com.kiyo.mobile.room.avroom.widget.bottom.c p0) {
        this.c.b(this, a.d[1], p0);
    }

    public void x0() {
        b v0 = this.get_delegate();
        if (v0 != 0) {
            v0.x0();
        }
    }

}