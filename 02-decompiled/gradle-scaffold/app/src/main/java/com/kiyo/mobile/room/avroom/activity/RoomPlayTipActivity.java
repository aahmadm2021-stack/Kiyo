package com.kiyo.mobile.room.avroom.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.databinding.ViewDataBinding;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.tongdaxing.erban.databinding.ActivityRoomPlayTipBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.presenter.RoomSettingsPresenter;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import e9.b;
import f9.a;
import kotlin.jvm.internal.t;
import kotlin.text.k;
import kotlin.v;
import v9.g;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lcom/tongdaxing/xchat_core/room/view/IRoomSettingView;Lcom/tongdaxing/xchat_core/room/presenter/RoomSettingsPresenter;>;Lcom/tongdaxing/xchat_core/room/view/IRoomSettingView;
@b("Lcom/tongdaxing/xchat_core/room/presenter/RoomSettingsPresenter;")
public final class RoomPlayTipActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements com.tongdaxing.xchat_core.room.view.IRoomSettingView {
    public static final com.kiyo.mobile.room.avroom.activity.RoomPlayTipActivity$a c;
    private com.tongdaxing.erban.databinding.ActivityRoomPlayTipBinding a;
    private com.tongdaxing.xchat_core.bean.room.RoomInfo b;

    static {
        RoomPlayTipActivity$a v0 = new RoomPlayTipActivity$a(0);
        RoomPlayTipActivity.c = v0;
    }

    public RoomPlayTipActivity() {
        super();
    }

    public static void l1(com.kiyo.mobile.room.avroom.activity.RoomPlayTipActivity p0) {
        RoomPlayTipActivity.n1(p0);
    }

    private static final void n1(com.kiyo.mobile.room.avroom.activity.RoomPlayTipActivity p0) {
        t.f(p0, "this$0");
        if (p0.b != 0) {
            p0.o1(p0.b);
        } else {
        }
        if (0 == 0) {
            p0.toast("Room info is null or error.");
        }
    }

    private final void o1(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        if (this.a == 0) {
            t.x("_binding");
        }
        Editable v0 = 0.etRoomPlay.getText();
        String v0 = String.valueOf(v0);
        CharSequence v0 = k.I0(v0);
        String v0 = v0.toString();
        boolean v1 = StringUtils.isEmpty(v0);
        if (v1 != 0) {
            String p0 = this.getString(R.string.message_not_empty);
            this.toast(p0);
            return;
        }
        i v1 = this.getDialogManager();
        v1.y();
        AbstractMvpPresenter v1 = this.getMvpPresenter();
        ((RoomSettingsPresenter) v1).updateRoomRule(p0, v0);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        LayoutInflater p0 = this.getLayoutInflater();
        ActivityRoomPlayTipBinding p0 = ActivityRoomPlayTipBinding.inflate(p0);
        t.c(p0);
        this.a = p0;
        View p0 = p0.getRoot();
        this.setContentView(p0);
        AvRoomDataManager p0 = AvRoomDataManager.get();
        RoomInfo p0 = p0.getCurrentRoomInfo();
        this.b = p0;
        if (this.a == 0) {
            t.x("_binding");
        }
        u v2 = new u(this);
        0.toolbar.setOnRightTitleClickListener(v2);
        if (this.a == 0) {
            t.x("_binding");
        }
        AvRoomDataManager v2 = AvRoomDataManager.get();
        String v2 = v2.getRoomRule();
        if (v2 == 0) {
        }
        0.etRoomPlay.setText("");
        if (this.a == 0) {
            t.x("_binding");
        } else {
        }
        this.back(this.a.toolbar);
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

    // === Inner / Anonymous Class: RoomPlayTipActivity$a ===
    // Source file: SourceFile
    public final class RoomPlayTipActivity$a {
        private RoomPlayTipActivity$a() {
            super();
        }

        public RoomPlayTipActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, RoomPlayTipActivity.class);
            p0.startActivity(v0);
        }

    }
}
