package com.kiyo.mobile.room.avroom.activity;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.CompoundButton;
import androidx.databinding.ViewDataBinding;
import com.hi.dhl.binding.databind.a;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.tongdaxing.erban.databinding.ActivityRoomSettingsByAudienceBinding;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.room.settings.AudienceRoomConfig;
import com.tongdaxing.xchat_core.manager.config.AudienceConfigManager;
import e9.b;
import f9.a;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.j;
import kotlin.reflect.l;
import v9.g;
import z4.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lcom/tongdaxing/xchat_core/room/view/IRoomSettingView;Lcom/tongdaxing/xchat_core/room/presenter/RoomSettingsPresenter;>;Lcom/tongdaxing/xchat_core/room/view/IRoomSettingView;
@b("Lcom/tongdaxing/xchat_core/room/presenter/RoomSettingsPresenter;")
public final class RoomSettingsByAudienceActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements com.tongdaxing.xchat_core.room.view.IRoomSettingView {
    public static final com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity$a c;
    static final kotlin.reflect.j[] d;
    private final kotlin.f a;
    private final com.hi.dhl.binding.databind.a b;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(RoomSettingsByAudienceActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityRoomSettingsByAudienceBinding;", 0);
        l v1 = w.h(v1);
        new j[][1][0] = v1;
        RoomSettingsByAudienceActivity.d = new j[][1];
        RoomSettingsByAudienceActivity$a v0 = new RoomSettingsByAudienceActivity$a(0);
        RoomSettingsByAudienceActivity.c = v0;
    }

    public RoomSettingsByAudienceActivity() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, RoomSettingsByAudienceActivity$audienceRoomConfig$2.INSTANCE);
        this.a = v0;
        new a().<init>(this, R.layout.activity_room_settings_by_audience, 0, 4, 0);
        this.b = new a();
    }

    private static final void C1(com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        ActivityRoomSettingsByAudienceBinding p1 = p0.t1();
        boolean p1 = p1.sbCoinReturnNotice.isChecked();
        AudienceRoomConfig v0 = p0.s1();
        v0.setCoinReturnNotice(p1);
        p0.u1("click_lucky_gift_notifications", p1);
    }

    private static final void E1(com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        ActivityRoomSettingsByAudienceBinding p1 = p0.t1();
        boolean p1 = p1.sbGiftAnnouncement.isChecked();
        AudienceRoomConfig v0 = p0.s1();
        v0.setGiftAnnouncementNotice(p1);
        p0.u1("click_gift_announcement", p1);
    }

    private static final void F1(com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        ActivityRoomSettingsByAudienceBinding p1 = p0.t1();
        boolean p1 = p1.sbRoomEntryInformation.isChecked();
        AudienceRoomConfig v0 = p0.s1();
        v0.setRoomEntryInformationNotice(p1);
        p0.u1("click_room_entry_information", p1);
    }

    private static final void H1(com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        ActivityRoomSettingsByAudienceBinding p1 = p0.t1();
        boolean p1 = p1.sbGiftEffect.isChecked();
        AudienceRoomConfig v0 = p0.s1();
        v0.setGiftEffectNotice(p1);
        p0.u1("click_gift_special_effects", p1);
    }

    private static final void I1(com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        ActivityRoomSettingsByAudienceBinding p1 = p0.t1();
        boolean p1 = p1.sbPublicScreenNews.isChecked();
        AudienceRoomConfig v0 = p0.s1();
        v0.setPublicScreenNewsNotice(p1);
        p0.u1("click_game_notifications", p1);
    }

    public static void l1(com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity p0, android.view.View p1) {
        RoomSettingsByAudienceActivity.F1(p0, p1);
    }

    public static void n1(com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity p0, android.view.View p1) {
        RoomSettingsByAudienceActivity.w1(p0, p1);
    }

    public static void o1(com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity p0, android.view.View p1) {
        RoomSettingsByAudienceActivity.E1(p0, p1);
    }

    public static void p1(com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity p0, android.view.View p1) {
        RoomSettingsByAudienceActivity.H1(p0, p1);
    }

    public static void q1(com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity p0, android.view.View p1) {
        RoomSettingsByAudienceActivity.I1(p0, p1);
    }

    public static void r1(com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity p0, android.view.View p1) {
        RoomSettingsByAudienceActivity.C1(p0, p1);
    }

    private final com.tongdaxing.xchat_core.bean.room.settings.AudienceRoomConfig s1() {
        Object v0 = this.a.getValue();
        return ((AudienceRoomConfig) v0);
    }

    private final com.tongdaxing.erban.databinding.ActivityRoomSettingsByAudienceBinding t1() {
        ViewDataBinding v0 = this.b.h(this, RoomSettingsByAudienceActivity.d[0]);
        return ((ActivityRoomSettingsByAudienceBinding) v0);
    }

    private final void u1(String p0, boolean p1) {
        if (p1 != 0) {
            b.c(p0);
        }
        AudienceRoomConfig p0 = this.s1();
        p0.checkAllNoticeOpenState();
        ActivityRoomSettingsByAudienceBinding p0 = this.t1();
        AudienceRoomConfig p1 = this.s1();
        p0.setAudienceConfig(p1);
    }

    private static final void w1(com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        AudienceRoomConfig p1 = p0.s1();
        ActivityRoomSettingsByAudienceBinding v0 = p0.t1();
        boolean v0 = v0.sbAllNotices.isChecked();
        p1.allNoticeChanged(v0);
        ActivityRoomSettingsByAudienceBinding p1 = p0.t1();
        AudienceRoomConfig p0 = p0.s1();
        p1.setAudienceConfig(p0);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        ActivityRoomSettingsByAudienceBinding p0 = this.t1();
        this.back(p0.toolbar);
        ActivityRoomSettingsByAudienceBinding p0 = this.t1();
        AudienceRoomConfig v0 = this.s1();
        p0.setAudienceConfig(v0);
        ActivityRoomSettingsByAudienceBinding p0 = this.t1();
        h0 v0 = new h0(this);
        p0.sbAllNotices.setOnClickListener(v0);
        ActivityRoomSettingsByAudienceBinding p0 = this.t1();
        i0 v0 = new i0(this);
        p0.sbCoinReturnNotice.setOnClickListener(v0);
        ActivityRoomSettingsByAudienceBinding p0 = this.t1();
        j0 v0 = new j0(this);
        p0.sbGiftAnnouncement.setOnClickListener(v0);
        ActivityRoomSettingsByAudienceBinding p0 = this.t1();
        k0 v0 = new k0(this);
        p0.sbRoomEntryInformation.setOnClickListener(v0);
        ActivityRoomSettingsByAudienceBinding p0 = this.t1();
        l0 v0 = new l0(this);
        p0.sbGiftEffect.setOnClickListener(v0);
        ActivityRoomSettingsByAudienceBinding p0 = this.t1();
        m0 v0 = new m0(this);
        p0.sbPublicScreenNews.setOnClickListener(v0);
    }

    protected void onDestroy() {
        AudienceRoomConfig v0 = this.s1();
        AudienceConfigManager.bindRoomConfig(v0);
        AudienceRoomConfig v0 = this.s1();
        DemoCache.saveAudienceRoomConfig(v0);
        this.onDestroy();
    }

    public void queryIllegalSuccess(java.util.List p0) {
        g.a(this, p0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    public void updateRoomInfoSuccess(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        g.b(this, p0);
    }

    // === Inner / Anonymous Class: RoomSettingsByAudienceActivity$a ===
    // Source file: SourceFile
    public final class RoomSettingsByAudienceActivity$a {
        private RoomSettingsByAudienceActivity$a() {
            super();
        }

        public RoomSettingsByAudienceActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, RoomSettingsByAudienceActivity.class);
            p0.startActivity(v0);
        }

    }
}
