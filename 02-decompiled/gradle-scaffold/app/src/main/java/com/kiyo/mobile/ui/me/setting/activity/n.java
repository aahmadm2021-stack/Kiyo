package com.kiyo.mobile.ui.me.setting.activity;

// Source file: SourceFile
public final class n implements android.content.DialogInterface$OnClickListener {
    public final com.tongdaxing.xchat_core.bean.user.CheckUpdataBean a;
    public final com.kiyo.mobile.ui.me.setting.activity.SettingActivity b;

    public n(com.tongdaxing.xchat_core.bean.user.CheckUpdataBean p0, com.kiyo.mobile.ui.me.setting.activity.SettingActivity p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void onClick(android.content.DialogInterface p0, int p1) {
        SettingActivity.u1(this.a, this.b, p0, p1);
    }

}