package com.kiyo.mobile.utils;

import android.content.Context;
import android.content.Intent;
import com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity;
import com.kiyo.mobile.ui.me.setting.activity.SettingActivity;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.tongdaxing.xchat_core.constant.BaseUrl;

public abstract class h {
    public static void a(Context context) {
        context.startActivity(new Intent(context, ForgetPasswordActivity.class));
    }

    public static void b(Context context) {
        context.startActivity(new Intent(context, SettingActivity.class));
    }

    public static void c(Context context, long j) {
        UserInfoActivity.i5(context, j);
    }

    public static void d(Context context, long j) {
        UserInfoModifyActivity.y3(context, j);
    }

    public static void e(Context context) {
        CommonWebViewActivity.start(context, BaseUrl.getUserAgreementUrl());
    }
}