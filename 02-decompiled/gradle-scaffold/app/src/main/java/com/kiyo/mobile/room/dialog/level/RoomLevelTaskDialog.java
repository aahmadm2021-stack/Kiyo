package com.kiyo.mobile.room.dialog.level;

import a6.b;
import a6.c;
import a8.c;
import android.view.View;
import android.view.Window;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.juxiao.androidx.international.widget.viewpager.RtlViewPager;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.fragment.level.RoomLevelRewardFragment;
import com.kiyo.mobile.room.avroom.fragment.level.RoomLevelTaskFragment;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import d8.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import w6.d;
import w6.e;
import w6.f;
import w6.g;
import w6.h;
import w6.i;
import w6.j;

// Source file: SourceFile
public final class RoomLevelTaskDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment implements com.kiyo.mobile.room.avroom.fragment.level.f, com.kiyo.mobile.room.avroom.fragment.level.g {
    public static final com.kiyo.mobile.room.dialog.level.RoomLevelTaskDialog$a m;
    static final kotlin.reflect.j[] n;
    private long b;
    private android.view.View c;
    private android.view.View d;
    private androidx.constraintlayout.widget.Group e;
    private com.tongdaxing.erban.libcommon.widget.image.RecycledImageView f;
    private androidx.constraintlayout.widget.Group g;
    private com.tongdaxing.erban.libcommon.widget.image.RecycledImageView h;
    private com.tongdaxing.erban.libcommon.widget.image.RecycledImageView i;
    private com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator j;
    private com.juxiao.androidx.international.widget.viewpager.RtlViewPager k;
    private final com.tongdaxing.erban.libcommon.ext.n l;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(RoomLevelTaskDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/level/RoomLevelTaskDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        RoomLevelTaskDialog.n = new j[][1];
        RoomLevelTaskDialog$a v0 = new RoomLevelTaskDialog$a(0);
        RoomLevelTaskDialog.m = v0;
    }

    public RoomLevelTaskDialog(long p0) {
        super();
        this.b = p0;
        n p0 = new n();
        this.l = p0;
    }

    public static void a4(com.kiyo.mobile.room.dialog.level.RoomLevelTaskDialog p0, int p1) {
        RoomLevelTaskDialog.k4(p0, p1);
    }

    public static void b4(com.kiyo.mobile.room.dialog.level.RoomLevelTaskDialog p0, android.view.View p1) {
        RoomLevelTaskDialog.m4(p0, p1);
    }

    public static void c4(com.kiyo.mobile.room.dialog.level.RoomLevelTaskDialog p0, android.view.View p1) {
        RoomLevelTaskDialog.p4(p0, p1);
    }

    public static void d4(com.kiyo.mobile.room.dialog.level.RoomLevelTaskDialog p0, android.view.View p1) {
        RoomLevelTaskDialog.n4(p0, p1);
    }

    public static void e4(com.kiyo.mobile.room.dialog.level.RoomLevelTaskDialog p0, android.view.View p1) {
        RoomLevelTaskDialog.o4(p0, p1);
    }

    public static void f4(com.kiyo.mobile.room.dialog.level.RoomLevelTaskDialog p0, android.view.View p1) {
        RoomLevelTaskDialog.q4(p0, p1);
    }

    private final java.util.List h4() {
        ArrayList v0 = new ArrayList(2);
        RoomLevelTaskFragment v1 = RoomLevelTaskFragment.h.a(this.b, v3);
        v1.S3(this);
        v0.add(v1);
        RoomLevelRewardFragment v1 = RoomLevelRewardFragment.g.a(this.b, v3);
        v1.V3(this);
        v0.add(v1);
        return v0;
    }

    private final java.util.List i4() {
        ArrayList v0 = new ArrayList();
        String v2 = this.getString(R.string.room_level_task_tab_upgrade);
        TabInfo v1 = new TabInfo(1, v2);
        v0.add(v1);
        String v2 = this.getString(R.string.room_level_task_tab_reward);
        TabInfo v1 = new TabInfo(2, v2);
        v0.add(v1);
        return v0;
    }

    private final w6.j j4() {
        Object v0 = this.l.a(this, RoomLevelTaskDialog.n[0]);
        return ((j) v0);
    }

    private static final void k4(com.kiyo.mobile.room.dialog.level.RoomLevelTaskDialog p0, int p1) {
        t.f(p0, "this$0");
        if (p0.k == 0) {
            t.x("viewPager");
        }
        0.setCurrentItem(p1);
    }

    public static final com.kiyo.mobile.room.dialog.level.RoomLevelTaskDialog l4(long p0) {
        RoomLevelTaskDialog p0 = RoomLevelTaskDialog.m.a(p0, p1);
        return p0;
    }

    private static final void m4(com.kiyo.mobile.room.dialog.level.RoomLevelTaskDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
    }

    private static final void n4(com.kiyo.mobile.room.dialog.level.RoomLevelTaskDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
    }

    private static final void o4(com.kiyo.mobile.room.dialog.level.RoomLevelTaskDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
    }

    private static final void p4(com.kiyo.mobile.room.dialog.level.RoomLevelTaskDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.e == 0) {
            t.x("ruleGroup");
        }
        0.setVisibility(0);
        if (p0.g == 0) {
            t.x("taskGroup");
        } else {
        }
        "taskGroup".setVisibility(8);
    }

    private static final void q4(com.kiyo.mobile.room.dialog.level.RoomLevelTaskDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.e == 0) {
            t.x("ruleGroup");
        }
        0.setVisibility(8);
        if (p0.g == 0) {
            t.x("taskGroup");
        } else {
        }
        "taskGroup".setVisibility(0);
    }

    private final void r4(w6.j p0) {
        this.l.b(this, RoomLevelTaskDialog.n[0], p0);
    }

    protected void R3(android.view.View p0) {
        t.f(p0, "view");
        View v0 = p0.findViewById(R.id.blank_rule);
        t.e(v0, "findViewById(...)");
        this.c = v0;
        View v0 = p0.findViewById(R.id.blank_task);
        t.e(v0, "findViewById(...)");
        this.d = v0;
        View v0 = p0.findViewById(R.id.group_rule);
        t.e(v0, "findViewById(...)");
        this.e = ((Group) v0);
        View v0 = p0.findViewById(R.id.btn_back);
        t.e(v0, "findViewById(...)");
        this.f = ((RecycledImageView) v0);
        View v0 = p0.findViewById(R.id.group_task);
        t.e(v0, "findViewById(...)");
        this.g = ((Group) v0);
        View v0 = p0.findViewById(R.id.btn_rule);
        t.e(v0, "findViewById(...)");
        this.h = ((RecycledImageView) v0);
        View v0 = p0.findViewById(R.id.btn_close);
        t.e(v0, "findViewById(...)");
        this.i = ((RecycledImageView) v0);
        View v0 = p0.findViewById(R.id.magic_indicator);
        t.e(v0, "findViewById(...)");
        this.j = ((MagicIndicator) v0);
        View p0 = p0.findViewById(R.id.viewpager);
        t.e(p0, "findViewById(...)");
        this.k = ((RtlViewPager) p0);
    }

    protected int U3() {
        return R.layout.dialog_layout_room_level_task;
    }

    protected int V3() {
        return 80;
    }

    protected void W3() {
        if (this.c == 0) {
            t.x("ruleBlank");
        }
        d v2 = new d(this);
        0.setOnClickListener(v2);
        if (this.d == 0) {
            t.x("taskBlank");
        }
        e v2 = new e(this);
        0.setOnClickListener(v2);
        if (this.i == 0) {
            t.x("taskClose");
        }
        f v2 = new f(this);
        0.setOnClickListener(v2);
        if (this.h == 0) {
            t.x("taskRule");
        }
        g v2 = new g(this);
        0.setOnClickListener(v2);
        if (this.f == 0) {
            t.x("ruleBack");
        } else {
        }
        h v0 = new h(this);
        "ruleBack".setOnClickListener(v0);
    }

    protected boolean X3() {
        return 1;
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            WindowManager$LayoutParams v0 = p0.getAttributes();
            if (v0 == 0) {
            } else {
                v0.dimAmount = 0;
            }
            p0.setLayout(-1, -1);
        }
    }

    public final void g4(w6.j p0) {
        this.r4(p0);
    }

    protected void initiate() {
        List v1 = this.i4();
        b v0 = new b(v1);
        b v1 = new b(this.a);
        i v2 = new i(this);
        v0.j(v2);
        v1.setAdapter(v0);
        if (this.j == 0) {
            t.x("indicator");
        }
        0.setNavigator(v1);
        FragmentManager v1 = this.getChildFragmentManager();
        t.e(v1, "getChildFragmentManager(...)");
        List v4 = this.h4();
        c v0 = new c(v1, v4);
        if (this.k == 0) {
            t.x("viewPager");
        }
        0.setAdapter(v0);
        if (this.j == 0) {
            t.x("indicator");
        }
        if (this.k == 0) {
            t.x("viewPager");
        }
        c.a(0, 0);
        if (this.k == 0) {
            t.x("viewPager");
        } else {
        }
        this.k.setOffscreenPageLimit(2);
    }

    public void p0(int p0) {
        j v0 = this.j4();
        if (v0 != 0) {
            v0.A0(p0);
        }
        this.dismiss();
    }

    public void z3() {
        t.e(this.a, "mContext");
        IBaseCore v5 = CoreManager.getCore(IAuthCore.class);
        long v5 = ((IAuthCore) v5).getCurrentUid();
        String v2 = BaseUrl.getRoomLevelReward(this.b, v3, v5, v6);
        CommonWebViewActivity.x.b(this.a, v2);
        IBaseCore v2 = CoreManager.getCore(IAuthCore.class);
        long v2 = ((IAuthCore) v2).getCurrentUid();
        String v0 = BaseUrl.getRoomLevelReward(this.b, this.a, v2, v3);
        StringBuilder v1 = new StringBuilder();
        v1.append("url:");
        v1.append(v0);
    }

    // === Inner / Anonymous Class: RoomLevelTaskDialog$a ===
    // Source file: SourceFile
    public final class RoomLevelTaskDialog$a {
        private RoomLevelTaskDialog$a() {
            super();
        }

        public RoomLevelTaskDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.dialog.level.RoomLevelTaskDialog a(long p0) {
            RoomLevelTaskDialog v0 = new RoomLevelTaskDialog(p0, p1);
            return v0;
        }

    }
}
