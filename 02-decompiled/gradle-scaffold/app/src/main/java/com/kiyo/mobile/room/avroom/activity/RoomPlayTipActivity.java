package com.kiyo.mobile.room.avroom.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.room.avroom.activity.RoomPlayTipActivity;
import com.tongdaxing.erban.databinding.ActivityRoomPlayTipBinding;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.presenter.RoomSettingsPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomSettingView;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.text.q;
import lf.b;

@b(RoomSettingsPresenter.class)
public final class RoomPlayTipActivity extends BaseMvpActivity<IRoomSettingView, RoomSettingsPresenter> implements IRoomSettingView {
    public static final a c = new a(null);
    private ActivityRoomPlayTipBinding a;
    private RoomInfo b;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            context.startActivity(new Intent(context, RoomPlayTipActivity.class));
        }

        private a() {
        }
    }

    public static final void k1(RoomPlayTipActivity roomPlayTipActivity) {
        RoomInfo roomInfo = roomPlayTipActivity.b;
        if (roomInfo != null) {
            roomPlayTipActivity.l1(roomInfo);
        } else {
            roomPlayTipActivity.toast("Room info is null or error.");
        }
    }

    private final void l1(RoomInfo roomInfo) {
        ActivityRoomPlayTipBinding activityRoomPlayTipBinding = this.a;
        if (activityRoomPlayTipBinding == null) {
            r.z("_binding");
            activityRoomPlayTipBinding = null;
        }
        String string = q.c1(String.valueOf(activityRoomPlayTipBinding.etRoomPlay.getText())).toString();
        getDialogManager().D();
        getMvpPresenter().updateRoomRule(roomInfo, string);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityRoomPlayTipBinding activityRoomPlayTipBindingInflate = ActivityRoomPlayTipBinding.inflate(getLayoutInflater());
        this.a = activityRoomPlayTipBindingInflate;
        setContentView(activityRoomPlayTipBindingInflate.getRoot());
        this.b = AvRoomDataManager.get().getCurrentRoomInfo();
        ActivityRoomPlayTipBinding activityRoomPlayTipBinding = this.a;
        ActivityRoomPlayTipBinding activityRoomPlayTipBinding2 = null;
        if (activityRoomPlayTipBinding == null) {
            r.z("_binding");
            activityRoomPlayTipBinding = null;
        }
        activityRoomPlayTipBinding.toolbar.setOnRightTitleClickListener(new AppToolBar.d() { // from class: i7.w
            public final void a() {
                RoomPlayTipActivity.k1(this.a);
            }
        });
        ActivityRoomPlayTipBinding activityRoomPlayTipBinding3 = this.a;
        if (activityRoomPlayTipBinding3 == null) {
            r.z("_binding");
            activityRoomPlayTipBinding3 = null;
        }
        AppCompatEditText appCompatEditText = activityRoomPlayTipBinding3.etRoomPlay;
        String roomRule = AvRoomDataManager.get().getRoomRule();
        if (roomRule == null) {
            roomRule = "";
        }
        appCompatEditText.setText(roomRule);
        ActivityRoomPlayTipBinding activityRoomPlayTipBinding4 = this.a;
        if (activityRoomPlayTipBinding4 == null) {
            r.z("_binding");
        } else {
            activityRoomPlayTipBinding2 = activityRoomPlayTipBinding4;
        }
        back(activityRoomPlayTipBinding2.toolbar);
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}