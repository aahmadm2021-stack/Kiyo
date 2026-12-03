package com.kiyo.mobile.ui.message.activity;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import com.hi.dhl.binding.databind.a;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.message.presenter.MessageSettingPresenter;
import com.tongdaxing.erban.databinding.ActivityMessageSettingBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import e9.b;
import f9.a;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.j;
import kotlin.reflect.l;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lu7/a;Lcom/kiyo/mobile/ui/message/presenter/MessageSettingPresenter;>;Lu7/a;
@b("Lcom/kiyo/mobile/ui/message/presenter/MessageSettingPresenter;")
public final class MessageSettingActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements u7.a {
    static final kotlin.reflect.j[] c;
    private final com.hi.dhl.binding.databind.a a;
    private int b;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(MessageSettingActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityMessageSettingBinding;", 0);
        l v1 = w.h(v1);
        new j[][1][0] = v1;
        MessageSettingActivity.c = new j[][1];
    }

    public MessageSettingActivity() {
        super();
        new a().<init>(this, R.layout.activity_message_setting, 0, 4, 0);
        this.a = new a();
    }

    private static final void C1(com.kiyo.mobile.ui.message.activity.MessageSettingActivity p0) {
        t.f(p0, "this$0");
        i v0 = p0.getDialogManager();
        v0.y();
        AbstractMvpPresenter v0 = p0.getMvpPresenter();
        ((MessageSettingPresenter) v0).b(p0.b);
    }

    private final void E1(int p0) {
        ActivityMessageSettingBinding v0 = this.r1();
        if (p0 == 0) {
        } else {
        }
        v0.ivAll.setImageResource(R.drawable.ic_message_set_unselect);
        ActivityMessageSettingBinding v0 = this.r1();
        if (1 == p0) {
        } else {
        }
        v0.ivFriend.setImageResource(R.drawable.ic_message_set_unselect);
        ActivityMessageSettingBinding v0 = this.r1();
        if (2 == p0) {
        } else {
        }
        v0.ivFollow.setImageResource(R.drawable.ic_message_set_unselect);
    }

    public static void l1(com.kiyo.mobile.ui.message.activity.MessageSettingActivity p0, android.view.View p1) {
        MessageSettingActivity.u1(p0, p1);
    }

    public static void n1(com.kiyo.mobile.ui.message.activity.MessageSettingActivity p0, android.view.View p1) {
        MessageSettingActivity.t1(p0, p1);
    }

    public static void o1(com.kiyo.mobile.ui.message.activity.MessageSettingActivity p0, android.view.View p1) {
        MessageSettingActivity.w1(p0, p1);
    }

    public static void p1(com.kiyo.mobile.ui.message.activity.MessageSettingActivity p0, android.view.View p1) {
        MessageSettingActivity.s1(p0, p1);
    }

    public static void q1(com.kiyo.mobile.ui.message.activity.MessageSettingActivity p0) {
        MessageSettingActivity.C1(p0);
    }

    private final com.tongdaxing.erban.databinding.ActivityMessageSettingBinding r1() {
        ViewDataBinding v0 = this.a.h(this, MessageSettingActivity.c[0]);
        return ((ActivityMessageSettingBinding) v0);
    }

    private static final void s1(com.kiyo.mobile.ui.message.activity.MessageSettingActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.b = 0;
        p0.E1(0);
    }

    private static final void t1(com.kiyo.mobile.ui.message.activity.MessageSettingActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.b = 1;
        p0.E1(1);
    }

    private static final void u1(com.kiyo.mobile.ui.message.activity.MessageSettingActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.b = 2;
        p0.E1(2);
    }

    private static final void w1(com.kiyo.mobile.ui.message.activity.MessageSettingActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        i p1 = p0.getDialogManager();
        String v0 = p0.getString(R.string.gift_wall_edit_post_tips);
        h v1 = new h(p0);
        p1.x(v0, 1, v1);
    }

    public void H2(int p0) {
        this.b = p0;
        this.E1(p0);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        ActivityMessageSettingBinding p0 = this.r1();
        this.back(p0.toolbar);
        ActivityMessageSettingBinding p0 = this.r1();
        d v0 = new d(this);
        p0.llAll.setOnClickListener(v0);
        ActivityMessageSettingBinding p0 = this.r1();
        e v0 = new e(this);
        p0.llFriend.setOnClickListener(v0);
        ActivityMessageSettingBinding p0 = this.r1();
        f v0 = new f(this);
        p0.llFollow.setOnClickListener(v0);
        ActivityMessageSettingBinding p0 = this.r1();
        g v0 = new g(this);
        p0.toolbar.setOnRightBtnClickListener(v0);
        AbstractMvpPresenter p0 = this.getMvpPresenter();
        ((MessageSettingPresenter) p0).a();
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

}