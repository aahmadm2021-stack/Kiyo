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
import com.tongdaxing.erban.databinding.RoomTopicEditBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.presenter.RoomSettingsPresenter;
import e9.b;
import f9.a;
import kotlin.jvm.internal.t;
import kotlin.text.k;
import kotlin.v;
import v9.g;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lcom/tongdaxing/xchat_core/room/view/IRoomSettingView;Lcom/tongdaxing/xchat_core/room/presenter/RoomSettingsPresenter;>;Lcom/tongdaxing/xchat_core/room/view/IRoomSettingView;
@b("Lcom/tongdaxing/xchat_core/room/presenter/RoomSettingsPresenter;")
public final class RoomTopicActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements com.tongdaxing.xchat_core.room.view.IRoomSettingView {
    public static final com.kiyo.mobile.room.avroom.activity.RoomTopicActivity$a f;
    private com.tongdaxing.erban.databinding.RoomTopicEditBinding a;
    private com.tongdaxing.xchat_core.bean.room.RoomInfo b;
    private String c;
    private String d;
    private String e;

    static {
        RoomTopicActivity$a v0 = new RoomTopicActivity$a(0);
        RoomTopicActivity.f = v0;
    }

    public RoomTopicActivity() {
        super();
    }

    private final void initiate() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        this.b = v0;
        if (v0 != 0) {
            String v0 = v0.getTitle();
        } else {
        }
        this.c = 0;
        if (this.b != 0) {
            String v0 = this.b.getRoomDesc();
        } else {
        }
        this.d = 0;
        if (this.b != 0) {
            String v0 = this.b.getRoomNotice();
        } else {
        }
        this.e = 0;
        if (this.a == 0) {
            t.x("_binding");
        }
        if (this.e == 0) {
        }
        0.edtTopicContent.setText("");
        if (this.a == 0) {
            t.x("_binding");
        }
        if (this.d == 0) {
        }
        0.etTopicTitle.setText("");
        if (this.a == 0) {
            t.x("_binding");
        }
        if (this.c == 0) {
        } else {
        }
        0.etRoomName.setText(this.c);
        if (this.a == 0) {
            t.x("_binding");
        } else {
        }
        n0 v1 = new n0(this);
        this.a.toolbar.setOnLeftImgBtnClickListener(v1);
    }

    public static void l1(com.kiyo.mobile.room.avroom.activity.RoomTopicActivity p0) {
        RoomTopicActivity.q1(p0);
    }

    public static void n1(com.kiyo.mobile.room.avroom.activity.RoomTopicActivity p0) {
        RoomTopicActivity.o1(p0);
    }

    private static final void o1(com.kiyo.mobile.room.avroom.activity.RoomTopicActivity p0) {
        t.f(p0, "this$0");
        p0.hideIME();
        p0.finish();
    }

    private final void p1() {
        if (this.a == 0) {
            t.x("_binding");
        }
        o0 v1 = new o0(this);
        0.toolbar.setOnRightTitleClickListener(v1);
    }

    private static final void q1(com.kiyo.mobile.room.avroom.activity.RoomTopicActivity p0) {
        t.f(p0, "this$0");
        if (p0.b != 0) {
            p0.r1(p0.b);
        } else {
        }
        if (0 == 0) {
            p0.toast("Room info is null or error.");
        }
    }

    private final void r1(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        if (this.a == 0) {
            t.x("_binding");
        }
        Editable v0 = 0.etRoomName.getText();
        String v0 = String.valueOf(v0);
        CharSequence v0 = k.I0(v0);
        String v0 = v0.toString();
        if (this.a == 0) {
            t.x("_binding");
        }
        Editable v3 = 0.etTopicTitle.getText();
        String v3 = String.valueOf(v3);
        CharSequence v3 = k.I0(v3);
        String v3 = v3.toString();
        if (this.a == 0) {
            t.x("_binding");
        } else {
        }
        Editable v1 = this.a.edtTopicContent.getText();
        String v1 = String.valueOf(v1);
        CharSequence v1 = k.I0(v1);
        String v1 = v1.toString();
        boolean v2 = t.a(v0, this.c);
        if (v2 != 0) {
            boolean v2 = t.a(v3, this.d);
            if (v2 != 0) {
                boolean v2 = t.a(v1, this.e);
                if (v2 != 0) {
                    this.toast(R.string.room_setting_no_change);
                    return;
                }
            }
        }
        this.hideIME();
        i v2 = this.getDialogManager();
        v2.y();
        AbstractMvpPresenter v2 = this.getMvpPresenter();
        ((RoomSettingsPresenter) v2).updateRoomTopic(R.string.room_setting_no_change, v0, v3, v1);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        LayoutInflater p0 = this.getLayoutInflater();
        RoomTopicEditBinding p0 = RoomTopicEditBinding.inflate(p0);
        t.c(p0);
        this.a = p0;
        View p0 = p0.getRoot();
        this.setContentView(p0);
        this.initiate();
        this.p1();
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

    // === Inner / Anonymous Class: RoomTopicActivity$a ===
    // Source file: SourceFile
    public final class RoomTopicActivity$a {
        private RoomTopicActivity$a() {
            super();
        }

        public RoomTopicActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, RoomTopicActivity.class);
            p0.startActivity(v0);
        }

    }
}
