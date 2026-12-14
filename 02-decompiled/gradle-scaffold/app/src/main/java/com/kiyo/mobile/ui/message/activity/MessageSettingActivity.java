package com.kiyo.mobile.ui.message.activity;

import android.os.Bundle;
import android.view.View;
import bc.a;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.message.activity.MessageSettingActivity;
import com.kiyo.mobile.ui.message.presenter.MessageSettingPresenter;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityMessageSettingBinding;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import lf.b;
import vf.g;
import vh.l;

@b(MessageSettingPresenter.class)
public final class MessageSettingActivity extends BaseMvpActivity<a, MessageSettingPresenter> implements a {
    static final /* synthetic */ j[] c = {u.i(new PropertyReference1Impl(MessageSettingActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityMessageSettingBinding;", 0))};
    private final com.hi.dhl.binding.databind.a a = new com.hi.dhl.binding.databind.a(this, R.layout.activity_message_setting, (l) null, 4, (k) null);
    private int b;

    public static final void B1(final MessageSettingActivity messageSettingActivity, View view) {
        messageSettingActivity.getDialogManager().z(messageSettingActivity.getString(R.string.gift_wall_edit_post_tips), true, new g.c() { // from class: zb.f
            public final void a() {
                MessageSettingActivity.C1(this.a);
            }
        });
    }

    public static final void C1(MessageSettingActivity messageSettingActivity) {
        messageSettingActivity.getDialogManager().D();
        messageSettingActivity.getMvpPresenter().b(messageSettingActivity.b);
    }

    private final void H1(int i) {
        r1().ivAll.setImageResource(i == 0 ? R.mipmap.ic_item_state_select : R.drawable.ic_message_set_unselect);
        r1().ivFriend.setImageResource(1 == i ? R.mipmap.ic_item_state_select : R.drawable.ic_message_set_unselect);
        r1().ivFollow.setImageResource(2 == i ? R.mipmap.ic_item_state_select : R.drawable.ic_message_set_unselect);
    }

    private final ActivityMessageSettingBinding r1() {
        return (ActivityMessageSettingBinding) this.a.i(this, c[0]);
    }

    public static final void s1(MessageSettingActivity messageSettingActivity, View view) {
        messageSettingActivity.b = 0;
        messageSettingActivity.H1(0);
    }

    public static final void w1(MessageSettingActivity messageSettingActivity, View view) {
        messageSettingActivity.b = 1;
        messageSettingActivity.H1(1);
    }

    public static final void y1(MessageSettingActivity messageSettingActivity, View view) {
        messageSettingActivity.b = 2;
        messageSettingActivity.H1(2);
    }

    @Override // bc.a
    public void L4(int i) {
        this.b = i;
        H1(i);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        back(r1().toolbar);
        r1().llAll.setOnClickListener(new View.OnClickListener() { // from class: zb.b
            public final void onClick(View view) {
                MessageSettingActivity.s1(this.a, view);
            }
        });
        r1().llFriend.setOnClickListener(new View.OnClickListener() { // from class: zb.c
            public final void onClick(View view) {
                MessageSettingActivity.w1(this.a, view);
            }
        });
        r1().llFollow.setOnClickListener(new View.OnClickListener() { // from class: zb.d
            public final void onClick(View view) {
                MessageSettingActivity.y1(this.a, view);
            }
        });
        r1().toolbar.setOnRightBtnClickListener(new View.OnClickListener() { // from class: zb.e
            public final void onClick(View view) {
                MessageSettingActivity.B1(this.a, view);
            }
        });
        getMvpPresenter().a();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}