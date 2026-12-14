package com.kiyo.mobile.room.avroom.activity;

import com.kiyo.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity;
import com.tongdaxing.erban.databinding.ActivityRoomSettingsByAudienceBinding;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.room.settings.AudienceRoomConfig;
import com.tongdaxing.xchat_core.bean.room.settings.IAudienceRoomCoreClient;
import com.tongdaxing.xchat_core.manager.config.AudienceConfigManager;
import com.tongdaxing.xchat_core.room.presenter.RoomSettingsPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomSettingView;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import lf.b;
import vh.l;

@b(RoomSettingsPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Co-Host / Slave / Audience View
 * Detected Roles: Room Slave / Co-Host / Audience Perspective
 * Self / Owner View Signals: settings
 */
public final class RoomSettingsByAudienceActivity extends BaseMvpActivity<IRoomSettingView, RoomSettingsPresenter> implements IRoomSettingView {
    private final f a = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: i7.o0
        public final Object invoke() {
            return RoomSettingsByAudienceActivity.w1();
        }
    });
    private final com.hi.dhl.binding.databind.a b = new com.hi.dhl.binding.databind.a(this, R.layout.activity_room_settings_by_audience, (l) null, 4, (k) null);
    static final /* synthetic */ j[] d = {u.i(new PropertyReference1Impl(RoomSettingsByAudienceActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityRoomSettingsByAudienceBinding;", 0))};
    public static final a c = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            context.startActivity(new Intent(context, RoomSettingsByAudienceActivity.class));
        }

        private a() {
        }
    }

    private final ActivityRoomSettingsByAudienceBinding B1() {
        return (ActivityRoomSettingsByAudienceBinding) this.b.i(this, d[0]);
    }

    private final void C1(String str, boolean z) {
        if (z) {
            FirebaseStatisticManager.onFirebaseEvent(str);
        }
        y1().checkAllNoticeOpenState();
        B1().setAudienceConfig(y1());
    }

    public static final void H1(RoomSettingsByAudienceActivity roomSettingsByAudienceActivity, View view) {
        roomSettingsByAudienceActivity.y1().allNoticeChanged(roomSettingsByAudienceActivity.B1().sbAllNotices.isChecked());
        roomSettingsByAudienceActivity.B1().setAudienceConfig(roomSettingsByAudienceActivity.y1());
        CoreManager.notifyClients(IAudienceRoomCoreClient.class, "onAllNoticeChange", new Object[]{Boolean.valueOf(roomSettingsByAudienceActivity.B1().sbAllNotices.isChecked())});
    }

    public static final void J1(RoomSettingsByAudienceActivity roomSettingsByAudienceActivity, View view) {
        boolean zIsChecked = roomSettingsByAudienceActivity.B1().sbCoinReturnNotice.isChecked();
        roomSettingsByAudienceActivity.y1().setCoinReturnNotice(zIsChecked);
        roomSettingsByAudienceActivity.C1("click_lucky_gift_notifications", zIsChecked);
    }

    public static final void O1(RoomSettingsByAudienceActivity roomSettingsByAudienceActivity, View view) {
        boolean zIsChecked = roomSettingsByAudienceActivity.B1().sbGiftAnnouncement.isChecked();
        roomSettingsByAudienceActivity.y1().setGiftAnnouncementNotice(zIsChecked);
        roomSettingsByAudienceActivity.C1("click_gift_announcement", zIsChecked);
    }

    public static final void Q1(RoomSettingsByAudienceActivity roomSettingsByAudienceActivity, View view) {
        boolean zIsChecked = roomSettingsByAudienceActivity.B1().sbRoomEntryInformation.isChecked();
        roomSettingsByAudienceActivity.y1().setRoomEntryInformationNotice(zIsChecked);
        roomSettingsByAudienceActivity.C1("click_room_entry_information", zIsChecked);
    }

    public static final void Y1(RoomSettingsByAudienceActivity roomSettingsByAudienceActivity, View view) {
        boolean zIsChecked = roomSettingsByAudienceActivity.B1().sbGiftEffect.isChecked();
        roomSettingsByAudienceActivity.y1().setGiftEffectNotice(zIsChecked);
        roomSettingsByAudienceActivity.C1("click_gift_special_effects", zIsChecked);
        CoreManager.notifyClients(IAudienceRoomCoreClient.class, "onGiftEffectNoticeChange", new Object[]{Boolean.valueOf(zIsChecked)});
    }

    public static final void b2(RoomSettingsByAudienceActivity roomSettingsByAudienceActivity, View view) {
        boolean zIsChecked = roomSettingsByAudienceActivity.B1().sbPublicScreenNews.isChecked();
        roomSettingsByAudienceActivity.y1().setPublicScreenNewsNotice(zIsChecked);
        roomSettingsByAudienceActivity.C1("click_game_notifications", zIsChecked);
    }

    public static final AudienceRoomConfig w1() {
        AudienceRoomConfig audienceRoomConfig = DemoCache.readAudienceRoomConfig();
        r.g(audienceRoomConfig, "readAudienceRoomConfig(...)");
        return audienceRoomConfig;
    }

    private final AudienceRoomConfig y1() {
        return (AudienceRoomConfig) this.a.getValue();
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        back(B1().toolbar);
        B1().setAudienceConfig(y1());
        B1().sbAllNotices.setOnClickListener(new View.OnClickListener() { // from class: i7.p0
            public final void onClick(View view) {
                RoomSettingsByAudienceActivity.H1(this.a, view);
            }
        });
        B1().sbCoinReturnNotice.setOnClickListener(new View.OnClickListener() { // from class: i7.q0
            public final void onClick(View view) {
                RoomSettingsByAudienceActivity.J1(this.a, view);
            }
        });
        B1().sbGiftAnnouncement.setOnClickListener(new View.OnClickListener() { // from class: i7.r0
            public final void onClick(View view) {
                RoomSettingsByAudienceActivity.O1(this.a, view);
            }
        });
        B1().sbRoomEntryInformation.setOnClickListener(new View.OnClickListener() { // from class: i7.s0
            public final void onClick(View view) {
                RoomSettingsByAudienceActivity.Q1(this.a, view);
            }
        });
        B1().sbGiftEffect.setOnClickListener(new View.OnClickListener() { // from class: i7.t0
            public final void onClick(View view) {
                RoomSettingsByAudienceActivity.Y1(this.a, view);
            }
        });
        B1().sbPublicScreenNews.setOnClickListener(new View.OnClickListener() { // from class: i7.u0
            public final void onClick(View view) {
                RoomSettingsByAudienceActivity.b2(this.a, view);
            }
        });
    }

    protected void onDestroy() {
        AudienceConfigManager.bindRoomConfig(y1());
        DemoCache.saveAudienceRoomConfig(y1());
        super.onDestroy();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}