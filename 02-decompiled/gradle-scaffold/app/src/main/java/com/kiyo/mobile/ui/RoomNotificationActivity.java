package com.kiyo.mobile.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.a;
import com.juxiao.library_utils.SystemUtil;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.room.avroom.other.p;
import com.kiyo.mobile.ui.launch.activity.SplashActivity;
import com.tongdaxing.erban.databinding.LayoutTransparentBinding;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.base.BaseMvvmActivity;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import kotlin.jvm.internal.t;
import p0.a;

// Source file: SourceFile
// Generic Signature: Lcom/tongdaxing/xchat_core/base/BaseMvvmActivity<Lcom/tongdaxing/erban/databinding/LayoutTransparentBinding;>;
public final class RoomNotificationActivity extends com.tongdaxing.xchat_core.base.BaseMvvmActivity {
    public static final com.kiyo.mobile.ui.RoomNotificationActivity$a e;
    private int a;
    private int b;
    private long c;
    private String d;

    static {
        RoomNotificationActivity$a v0 = new RoomNotificationActivity$a(0);
        RoomNotificationActivity.e = v0;
    }

    public RoomNotificationActivity() {
        super();
        this.b = 3;
    }

    public static boolean i1(com.kiyo.mobile.ui.RoomNotificationActivity p0, android.view.View p1, android.view.MotionEvent p2) {
        boolean p0 = RoomNotificationActivity.l1(p0, p1, p2);
        return p0;
    }

    private final void k1() {
        try {
            Intent v1 = this.getIntent();
            Uri v1 = v1.getData();
            StringBuilder v2 = new StringBuilder();
            v2.append("huaweiDispose: ");
            v2.append(v1);
            String v1 = v2.toString();
            LogUtil.i("EmptyActivity", v1);
            Intent v1 = this.getIntent();
            Uri v1 = v1.getData();
            String v1 = String.valueOf(v1);
            Json v0 = Json.Companion.parse(v1);
            Json v0 = v0.json_ok("n_extras");
            int v1 = Json.num$default(v0, "roomType", 0, 2, 0);
            this.b = v1;
            int v0 = Json.num$default(v0, "roomUid", 0, 2, 0);
            this.c = ((long) v0);
            this.a = 1;
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static final boolean l1(com.kiyo.mobile.ui.RoomNotificationActivity p0, android.view.View p1, android.view.MotionEvent p2) {
        t.f(p0, "this$0");
        p0.finish();
        return 0;
    }

    private final void n1() {
        Intent v0 = this.getIntent();
        Bundle v0 = v0.getExtras();
        if (v0 == 0) {
            return;
        }
        String v0 = v0.getString("JMessageExtra");
        StringBuilder v1 = new StringBuilder();
        v1.append("JMessageExtra: ");
        v1.append(v0);
        String v1 = v1.toString();
        LogUtil.i("EmptyActivity", v1);
        try {
            Json v0 = Json.Companion.parse(v0);
            Json v0 = v0.json_ok("n_extras");
            int v1 = Json.num$default(v0, "roomType", 0, 2, 0);
            this.b = v1;
            int v0 = Json.num$default(v0, "roomUid", 0, 2, 0);
            this.c = ((long) v0);
            this.a = 1;
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Class getBindingClass() {
        return LayoutTransparentBinding.class;
    }

    public void initiate() {
        a v0 = this.getMBinding();
        g v1 = new g(this);
        ((LayoutTransparentBinding) v0).contentLayout.setOnTouchListener(v1);
        Intent v0 = this.getIntent();
        int v0 = v0.getIntExtra("TYPE", 0);
        this.a = v0;
        Intent v0 = this.getIntent();
        int v0 = v0.getIntExtra("ROOM_TYPE", 3);
        this.b = v0;
        Intent v0 = this.getIntent();
        long v0 = v0.getLongExtra("ROOM_UID", 0, v3);
        this.c = v0;
        Intent v0 = this.getIntent();
        String v0 = v0.getStringExtra("ROOM_COVER");
        this.d = v0;
        if (Double.compare(this.c, 0) == 0) {
            this.n1();
        }
        if (Double.compare(this.c, 0) == 0) {
            this.k1();
        }
        String v0 = this.getPackageName();
        int v0 = SystemUtil.getAppAliveStatus(this, v0);
        IBaseCore v2 = CoreManager.getCore(IAuthCore.class);
        boolean v2 = ((IAuthCore) v2).isLogin();
        StringBuilder v3 = new StringBuilder();
        v3.append("appStatus: ");
        v3.append(v0);
        v3.append("\t");
        v3.append(v2);
        String v2 = v3.toString();
        LogUtil.i("EmptyActivity", v2);
        if (v0 != 0) {
            if (v0 != 1) {
                if (v0 != 2) {
                } else {
                    boolean v0 = a.i(MainActivity.class);
                    IBaseCore v1 = CoreManager.getCore(IAuthCore.class);
                    boolean v1 = ((IAuthCore) v1).isLogin();
                    if (v1 != 0) {
                        if (v0 != 0) {
                            if (this.a == 1) {
                                p.n(this, this.c, v5, this.b, this.d, 0, 0, 48, 0);
                            } else {
                                MainActivity.i.b(this);
                                SplashActivity.m.a(this);
                                SplashActivity.m.a(this);
                            }
                        }
                    }
                }
            }
        }
    }

    protected void onActivityResult(int p0, int p1, android.content.Intent p2) {
        this.onActivityResult(p0, p1, p2);
        this.finish();
    }

    // === Inner / Anonymous Class: RoomNotificationActivity$a ===
    // Source file: SourceFile
    public final class RoomNotificationActivity$a {
        private RoomNotificationActivity$a() {
            super();
        }

        public RoomNotificationActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0, long p1, int p2, String p3) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, RoomNotificationActivity.class);
            v0.addFlags(268435456);
            v0.putExtra("TYPE", 1);
            v0.putExtra("ROOM_UID", p1, p2);
            v0.putExtra("ROOM_TYPE", p3);
            v0.putExtra("ROOM_COVER", p4);
            p0.startActivity(v0);
        }

    }
}
