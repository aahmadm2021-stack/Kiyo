package com.kiyo.mobile.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import com.juxiao.library_utils.SystemUtil;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.room.avroom.other.o;
import com.kiyo.mobile.ui.launch.activity.SplashActivity;
import com.tongdaxing.erban.databinding.LayoutTransparentBinding;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.base.BaseMvvmActivity;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import kotlin.jvm.internal.r;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Domain Role Signals: isLogin
 * Key Role Branches:
 *   - L115 [Auth / Verified / Guest]: if (!CoreManager.getCore(IAuthCore.class).isLogin() || !zG) {
 */

public final class RoomNotificationActivity extends BaseMvvmActivity<LayoutTransparentBinding> {
    public static final a e = new a(null);
    private int a;
    private int b = 3;
    private long c;
    private String d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final void a(Context context, long j, int i, String str) {
            r.h(context, "context");
            Intent intent = new Intent(context, RoomNotificationActivity.class);
            intent.addFlags(268435456);
            intent.putExtra("TYPE", 1);
            intent.putExtra("ROOM_UID", j);
            intent.putExtra("ROOM_TYPE", i);
            intent.putExtra("ROOM_COVER", str);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    private final void f1() {
        try {
            LogUtil.i("EmptyActivity", "huaweiDispose: " + getIntent().getData());
            Json jsonJson_ok = Json.Companion.parse(String.valueOf(getIntent().getData())).json_ok("n_extras");
            this.b = Json.num$default(jsonJson_ok, "roomType", 0, 2, (Object) null);
            this.c = (long) Json.num$default(jsonJson_ok, "roomUid", 0, 2, (Object) null);
            this.a = 1;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static final boolean g1(RoomNotificationActivity roomNotificationActivity, View view, MotionEvent motionEvent) {
        roomNotificationActivity.finish();
        return false;
    }

    private final void i1() {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return;
        }
        String string = extras.getString("JMessageExtra");
        LogUtil.i("EmptyActivity", "JMessageExtra: " + string);
        try {
            Json jsonJson_ok = Json.Companion.parse(string).json_ok("n_extras");
            this.b = Json.num$default(jsonJson_ok, "roomType", 0, 2, (Object) null);
            this.c = Json.num$default(jsonJson_ok, "roomUid", 0, 2, (Object) null);
            this.a = 1;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public Class getBindingClass() {
        return LayoutTransparentBinding.class;
    }

    public void initiate() {
        getMBinding().contentLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.kiyo.mobile.ui.g
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return RoomNotificationActivity.g1(this.a, view, motionEvent);
            }
        });
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo != null) {
            this.a = 1;
            this.b = currentRoomInfo.getType();
            this.c = currentRoomInfo.getUid();
            this.d = currentRoomInfo.getAvatar();
        }
        if (this.c == 0) {
            i1();
        }
        if (this.c == 0) {
            f1();
        }
        String packageName = getPackageName();
        r.g(packageName, "getPackageName(...)");
        int appAliveStatus = SystemUtil.getAppAliveStatus(this, packageName);
        LogUtil.i("EmptyActivity", "appStatus: " + appAliveStatus + "\t" + CoreManager.getCore(IAuthCore.class).isLogin());
        if (appAliveStatus == 0) {
            SplashActivity.m.a(this);
            return;
        }
        if (appAliveStatus == 1 || appAliveStatus == 2) {
            boolean zG = com.blankj.utilcode.util.a.g(MainActivity.class);
            if (!CoreManager.getCore(IAuthCore.class).isLogin() || !zG) { // [ROLE: Auth / Verified / Guest]
                SplashActivity.m.a(this);
            } else if (this.a == 1) {
                o.m(this, this.c, this.b, null, 0, false, 56, null);
            } else {
                MainActivity.j.b(this);
            }
        }
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i, i2, intent);
        finish();
    }
}