package com.kiyo.mobile.room.avroom.widget.msg;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import b6.b;
import c9.a;
import com.juxiao.androidx.international.utils.f;
import com.juxiao.androidx.international.widget.viewpager.RtlViewPager;
import com.kiyo.mobile.R;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.tongdaxing.erban.databinding.LayoutMessageTabViewBinding;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import d8.b;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import io.reactivex.processors.PublishProcessor;
import java.util.ArrayList;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import mb.l;
import wa.e;
import wa.m;

// Source file: SourceFile
public final class MessageView extends android.widget.FrameLayout {
    static final kotlin.reflect.j[] f;
    private final com.tongdaxing.erban.libcommon.ext.n a;
    private int b;
    private final com.tongdaxing.erban.databinding.LayoutMessageTabViewBinding c;
    private b6.b d;
    private final io.reactivex.disposables.a e;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(MessageView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/msg/MessageViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        MessageView.f = new j[][1];
    }

    public MessageView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public MessageView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        n v0 = new n();
        this.a = v0;
        this.b = 3;
        LayoutInflater v1 = LayoutInflater.from(p0);
        LayoutMessageTabViewBinding v1 = LayoutMessageTabViewBinding.inflate(v1, this, 1);
        t.e(v1, "inflate(...)");
        this.c = v1;
        a v2 = new a();
        this.e = v2;
        TypedArray p1 = p0.obtainStyledAttributes(p1, a.r1, p2, p2);
        t.e(p1, "obtainStyledAttributes(...)");
        int p2 = p1.getInt(0, 3);
        this.b = p2;
        p1.recycle();
        int p2 = this.g();
        FrameLayout$LayoutParams p1 = new FrameLayout$LayoutParams(-1, p2);
        boolean p2 = f.a(p0);
        if (p2 != 0) {
            int p2 = Dimens.INSTANCE.getMargin();
            p1.leftMargin = p2;
        } else {
            int p2 = Dimens.INSTANCE.getMargin();
            p1.rightMargin = p2;
        }
        v1.llBody.setLayoutParams(p1);
        ArrayList p1 = new ArrayList();
        Resources v3 = p0.getResources();
        String v3 = v3.getString(R.string.live_msg_all);
        TabInfo p2 = new TabInfo(-1, v3);
        p1.add(p2);
        Resources v2 = p0.getResources();
        String v2 = v2.getString(R.string.live_msg_chat);
        TabInfo p2 = new TabInfo(-2, v2);
        p1.add(p2);
        if (this.b == 3) {
            Resources v0 = p0.getResources();
            String v0 = v0.getString(R.string.live_msg_gift);
            TabInfo p2 = new TabInfo(-3, v0);
            p1.add(p2);
        }
        b p2 = new b(p0);
        m p0 = new m(p1);
        t.e(v1.messageViewpager, "messageViewpager");
        j v0 = new j(this);
        p0.j(v0);
        p2.setAdapter(p0);
        t.e(v1.messageIndicator, "messageIndicator");
        v1.messageIndicator.setNavigator(p2);
        b p2 = new b(this.b);
        this.d = p2;
        v1.messageViewpager.setOffscreenPageLimit(2);
        v1.messageViewpager.setAdapter(this.d);
        MessageView$a p2 = new MessageView$a(v1.messageIndicator, this);
        v1.messageViewpager.addOnPageChangeListener(p2);
    }

    public MessageView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static void a(mb.l p0, Object p1) {
        MessageView.j(p0, p1);
    }

    public static void b(mb.l p0, Object p1) {
        MessageView.k(p0, p1);
    }

    public static void c(com.kiyo.mobile.room.avroom.widget.msg.MessageView p0, int p1) {
        MessageView.d(p0, p1);
    }

    private static final void d(com.kiyo.mobile.room.avroom.widget.msg.MessageView p0, int p1) {
        t.f(p0, "this$0");
        p0.c.messageViewpager.setCurrentItem(p1);
    }

    public static final void e(com.kiyo.mobile.room.avroom.widget.msg.MessageView p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        p0.m(p1);
    }

    private final int g() {
        if (this.b != 3) {
            if (this.b != 8) {
            } else {
                int v2 = Dimens.INSTANCE.getMultiVideoMessageViewHeight();
            }
        }
        return v2;
    }

    private final com.kiyo.mobile.room.avroom.widget.msg.k get_delegate() {
        Object v0 = this.a.a(this, MessageView.f[0]);
        return ((k) v0);
    }

    private static final void j(mb.l p0, Object p1) {
        t.f(p0, "$tmp0");
        p0.invoke(p1);
    }

    private static final void k(mb.l p0, Object p1) {
        t.f(p0, "$tmp0");
        p0.invoke(p1);
    }

    private final void m(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getEvent();
            if (v0 == 0) {
            } else {
                int v0 = p0.getEvent();
                if (v0 != 3) {
                    if (v0 != 123) {
                    } else {
                        RoomInfo p0 = p0.getRoomInfo();
                        t.e(p0, "getRoomInfo(...)");
                        this.p(p0);
                        this.d.h(p0);
                    }
                }
            }
        }
    }

    private final void p(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        return;
    }

    private final void set_delegate(com.kiyo.mobile.room.avroom.widget.msg.k p0) {
        this.a.b(this, MessageView.f[0], p0);
    }

    public final void f(com.kiyo.mobile.room.avroom.widget.msg.k p0) {
        t.f(p0, "_delegate");
        this.set_delegate(p0);
        this.d.a(p0);
    }

    public final com.tongdaxing.erban.databinding.LayoutMessageTabViewBinding getBinding() {
        return this.c;
    }

    public final b6.b getLiveMessageTabAdapter() {
        return this.d;
    }

    public final void h(int p0) {
        if (this.b == 7) {
            return;
        }
        ViewGroup$LayoutParams p0 = this.getLayoutParams();
        t.d(p0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout$b) p0).bottomMargin = 0;
        this.setLayoutParams(((ConstraintLayout$b) p0));
        this.d.j();
    }

    public final void i(int p0) {
        if (this.b == 7) {
            return;
        }
        if (this.b == 3) {
            return;
        }
        ViewGroup$LayoutParams v0 = this.getLayoutParams();
        t.d(v0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout$b) v0).bottomMargin = p0;
        this.setLayoutParams(((ConstraintLayout$b) v0));
    }

    public final void l() {
        this.d.d();
    }

    public final void n() {
        this.d.f();
    }

    public final void o(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        t.f(p0, "roomInfo");
        this.p(p0);
    }

    protected void onAttachedToWindow() {
        IMNetEaseManager v1 = IMNetEaseManager.get();
        m v1 = v1.getChatRoomMsgFlowable();
        MessageView$onAttachedToWindow$1 v2 = new MessageView$onAttachedToWindow$1(this);
        h v3 = new h(v2);
        b v1 = v1.s(v3);
        this.e.b(v1);
        IMNetEaseManager v1 = IMNetEaseManager.get();
        PublishProcessor v1 = v1.getChatRoomEventObservable();
        MessageView$onAttachedToWindow$2 v2 = new MessageView$onAttachedToWindow$2(this);
        i v3 = new i(v2);
        b v1 = v1.m(v3);
        this.e.b(v1);
        this.onAttachedToWindow();
    }

    protected void onDetachedFromWindow() {
        boolean v1 = this.e.isDisposed();
        if (v1 == 0) {
        } else {
        }
        if (0 != 0) {
            0.dispose();
        }
        this.onDetachedFromWindow();
    }

    public final void setLiveMessageTabAdapter(b6.b p0) {
        t.f(p0, "<set-?>");
        this.d = p0;
    }

    // === Inner / Anonymous Class: MessageView$a ===
    // Source file: SourceFile
    public final class MessageView$a implements androidx.viewpager.widget.ViewPager$j {
        final com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator a;
        final com.kiyo.mobile.room.avroom.widget.msg.MessageView b;

        MessageView$a(com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator p0, com.kiyo.mobile.room.avroom.widget.msg.MessageView p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public void onPageScrollStateChanged(int p0) {
            this.a.a(p0);
        }

        public void onPageScrolled(int p0, float p1, int p2) {
            this.a.b(p0, p1, p2);
        }

        public void onPageSelected(int p0) {
            b v0 = this.b.getLiveMessageTabAdapter();
            v0.k(p0);
            this.a.c(p0);
        }

    }
}
