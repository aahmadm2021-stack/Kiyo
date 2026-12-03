package com.kiyo.mobile.ui.widget.tab;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.databinding.LayoutWidgetTabBinding;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.im.message.IIMMessageCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import i8.a;
import i8.b;
import i8.c;
import i8.d;
import i8.e;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;

// Source file: SourceFile
public final class TabView extends androidx.constraintlayout.widget.ConstraintLayout {
    static final kotlin.reflect.j[] d;
    private final com.tongdaxing.erban.libcommon.ext.n a;
    private final com.tongdaxing.erban.databinding.LayoutWidgetTabBinding b;
    private int c;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(TabView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/ui/widget/tab/TabViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        TabView.d = new j[][1];
    }

    public TabView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public TabView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        n p1 = new n();
        this.a = p1;
        LayoutInflater p0 = LayoutInflater.from(p0);
        LayoutWidgetTabBinding p0 = LayoutWidgetTabBinding.inflate(p0, this, 1);
        t.e(p0, "inflate(...)");
        this.b = p0;
        this.c = -1;
        this.setBackgroundResource(R.mipmap.icon_main_tab_bg);
        a p2 = new a(this);
        p0.mainHomeTab.setOnClickListener(p2);
        b p2 = new b(this);
        p0.mainAttentionTab.setOnClickListener(p2);
        c p2 = new c(this);
        p0.mainMsgTab.setOnClickListener(p2);
        d p1 = new d(this);
        p0.mainMeTab.setOnClickListener(p1);
    }

    public TabView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static void k(com.kiyo.mobile.ui.widget.tab.TabView p0, android.view.View p1) {
        TabView.o(p0, p1);
    }

    public static void l(com.kiyo.mobile.ui.widget.tab.TabView p0, android.view.View p1) {
        TabView.q(p0, p1);
    }

    public static void m(com.kiyo.mobile.ui.widget.tab.TabView p0, android.view.View p1) {
        TabView.p(p0, p1);
    }

    public static void n(com.kiyo.mobile.ui.widget.tab.TabView p0, android.view.View p1) {
        TabView.r(p0, p1);
    }

    private static final void o(com.kiyo.mobile.ui.widget.tab.TabView p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.t(0);
    }

    private static final void p(com.kiyo.mobile.ui.widget.tab.TabView p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.t(1);
    }

    private static final void q(com.kiyo.mobile.ui.widget.tab.TabView p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.t(2);
    }

    private static final void r(com.kiyo.mobile.ui.widget.tab.TabView p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.t(3);
    }

    private final void s() {
        IBaseCore v1 = CoreManager.getCore(IIMMessageCore.class);
        if (((IIMMessageCore) v1) != 0) {
            int v1 = ((IIMMessageCore) v1).queryUnreadMsg();
        } else {
        }
        this.b.mainMsgTab.setTipCount(0);
    }

    public final i8.e get_delegate() {
        Object v0 = this.a.a(this, TabView.d[0]);
        return ((e) v0);
    }

    protected void onAttachedToWindow() {
        CoreManager.addClient(this);
        this.onAttachedToWindow();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/IUserClient;")
    public final void onCurrentUserInfoUpdate(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        this.s();
    }

    protected void onDetachedFromWindow() {
        CoreManager.removeClient(this);
        this.setBackgroundResource(0);
        this.onDetachedFromWindow();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/im/login/INetEaseLoginClient;")
    public final void onImLoginSuccess(com.netease.nimlib.sdk.auth.LoginInfo p0) {
        this.s();
    }

    // Signature: (Ljava/util/List<+Lcom/netease/nimlib/sdk/msg/model/RecentContact;>;)V
    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/im/message/IIMMessageCoreClient;")
    public final void onReceiveRecentContactChanged(java.util.List p0) {
        this.s();
    }

    public final void set_delegate(i8.e p0) {
        this.a.b(this, TabView.d[0], p0);
    }

    public final void t(int p0) {
        if (this.c == p0) {
            return;
        }
        if (p0 == 0) {
        } else {
        }
        this.b.mainHomeTab.k(0);
        if (p0 == 1) {
        } else {
        }
        this.b.mainAttentionTab.k(0);
        if (p0 == 2) {
        } else {
        }
        this.b.mainMsgTab.k(0);
        if (p0 == 3) {
        }
        this.b.mainMeTab.k(1);
        e v0 = this.get_delegate();
        if (v0 != 0) {
            v0.b(p0);
        }
        this.c = p0;
    }

}