package com.kiyo.mobile.utils;

import android.content.Context;
import android.content.Intent;
import com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity;
import com.kiyo.mobile.ui.me.setting.activity.SettingActivity;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.tongdaxing.xchat_core.constant.BaseUrl;

// Source file: SourceFile
public abstract class j {
    public static void a(android.content.Context p0) {
        Intent v0 = new Intent(p0, ForgetPasswordActivity.class);
        p0.startActivity(v0);
    }

    public static void b(android.content.Context p0) {
        Intent v0 = new Intent(p0, SettingActivity.class);
        p0.startActivity(v0);
    }

    public static void c(android.content.Context p0, long p1) {
        UserInfoActivity.H3(p0, p1, p2);
    }

    public static void d(android.content.Context p0, long p1) {
        UserInfoModifyActivity.a3(p0, p1, p2);
    }

    public static void e(android.content.Context p0) {
        CommonWebViewActivity.start(p0, BaseUrl.USER_AGREEMENT);
    }

}