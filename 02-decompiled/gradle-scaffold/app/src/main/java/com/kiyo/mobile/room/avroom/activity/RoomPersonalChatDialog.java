package com.kiyo.mobile.room.avroom.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.z;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.room.dialog.PersonalChatFragment;
import com.kiyo.mobile.ui.message.fragment.RecentListFragment;
import com.tongdaxing.erban.databinding.ActivityRoomChatBinding;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import e9.b;
import f9.a;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lcom/kiyo/mobile/presenter/find/IFindSquareView;Lcom/kiyo/mobile/presenter/find/FindSquarePresenter;>;Lcom/kiyo/mobile/presenter/find/IFindSquareView;
@b("Lcom/kiyo/mobile/presenter/find/FindSquarePresenter;")
public final class RoomPersonalChatDialog extends com.kiyo.mobile.base.activity.BaseMvpActivity implements com.kiyo.mobile.presenter.find.IFindSquareView {
    public static final com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog$a c;
    private static final String d;
    private com.tongdaxing.erban.databinding.ActivityRoomChatBinding a;
    private com.kiyo.mobile.ui.message.fragment.RecentListFragment b;

    static {
        RoomPersonalChatDialog$a v0 = new RoomPersonalChatDialog$a(0);
        RoomPersonalChatDialog.c = v0;
        RoomPersonalChatDialog.d = "BUNDLE_SESSION_ID";
    }

    public RoomPersonalChatDialog() {
        super();
        RecentListFragment v0 = new RecentListFragment();
        this.b = v0;
    }

    private final void C1() {
        if (this.a == 0) {
            t.x("_binding");
        }
        String v1 = this.getString(R.string.recent_message_default_title);
        0.toolbar.setTitle(v1);
        0.toolbar.setLeftImageVisibility(8);
        this.q1();
    }

    public static void l1(com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        RoomPersonalChatDialog.r1(p0, p1);
    }

    public static void n1(com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog p0, android.view.View p1) {
        RoomPersonalChatDialog.t1(p0, p1);
    }

    public static void o1(com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog p0, android.view.View p1) {
        RoomPersonalChatDialog.s1(p0, p1);
    }

    public static final String p1() {
        return RoomPersonalChatDialog.d;
    }

    private final void q1() {
        FragmentManager v0 = this.getSupportFragmentManager();
        boolean v0 = v0.S0();
        if (v0 == 0) {
            boolean v0 = this.b.isAdded();
            if (v0 == 0) {
                this.finish();
            }
            try {
                FragmentManager v0 = this.getSupportFragmentManager();
                v0.h1();
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static final void r1(com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        t.f(p0, "this$0");
        p0.u1(p1);
    }

    private static final void s1(com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.C1();
    }

    private static final void t1(com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.finish();
    }

    private final void u1(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (p0 == 0) {
            return;
        }
        int v0 = p0.getEvent();
        if (v0 == 32) {
            this.finish();
        } else {
            int v0 = p0.getEvent();
            if (v0 == 2) {
                AvRoomDataManager v0 = AvRoomDataManager.get();
                String p0 = p0.getAccount();
                boolean p0 = v0.isOwner(p0);
                if (p0 != 0) {
                    this.finish();
                }
            }
        }
    }

    public final void E1(String p0) {
        if (p0 != 0) {
            int v1 = p0.length();
            if (v1 == 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                return;
            }
            if (this.a == 0) {
                t.x("_binding");
            }
            0.toolbar.setLeftImageVisibility(0);
            FragmentManager v0 = this.getSupportFragmentManager();
            z v0 = v0.q();
            t.e(v0, "beginTransaction(...)");
            PersonalChatFragment v1 = PersonalChatFragment.e.a();
            Bundle v3 = new Bundle();
            v3.putString("account", p0);
            v1.setArguments(v3);
            v0.b(R.id.fl_room_chat_container, v1);
            v0.g(0);
            v0.p(this.b);
            v0.j();
        }
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        LayoutInflater p0 = this.getLayoutInflater();
        ActivityRoomChatBinding p0 = ActivityRoomChatBinding.inflate(p0);
        t.c(p0);
        this.a = p0;
        View p0 = p0.getRoot();
        this.setContentView(p0);
        Window p0 = this.getWindow();
        View v0 = p0.getDecorView();
        v0.setPadding(0, 0, 0, 0);
        WindowManager$LayoutParams v0 = p0.getAttributes();
        v0.width = -1;
        v0.height = -1;
        p0.setWindowAnimations(R.style.WindowScaleAnimationStyle);
        v0.gravity = 80;
        p0.setAttributes(v0);
        FragmentManager p0 = this.getSupportFragmentManager();
        z p0 = p0.q();
        t.e(p0, "beginTransaction(...)");
        Intent v0 = this.getIntent();
        String v0 = v0.getStringExtra(RoomPersonalChatDialog.d);
        boolean v1 = TextUtils.isEmpty(v0);
        if (v1 != 0) {
            p0.b(R.id.fl_room_chat_container, this.b);
        } else {
            PersonalChatFragment v1 = PersonalChatFragment.e.a();
            Bundle v3 = new Bundle();
            v3.putString("account", this.b);
            v1.setArguments(v3);
            p0.b(R.id.fl_room_chat_container, v1);
        }
        p0.j();
        IMNetEaseManager p0 = IMNetEaseManager.get();
        r v0 = new r(this);
        p0.subscribeChatRoomEventObservable(v0, this);
        if (this.a == 0) {
            t.x("_binding");
        }
        s v2 = new s(this);
        0.toolbar.setOnBackBtnListener(v2);
        if (this.a == 0) {
            t.x("_binding");
        } else {
        }
        t v0 = new t(this);
        this.a.llBody.setOnClickListener(v0);
    }

    protected void onDestroy() {
        FragmentManager v0 = this.getSupportFragmentManager();
        z v0 = v0.q();
        z v0 = v0.r(this.b);
        v0.j();
        this.onDestroy();
    }

    public boolean onKeyDown(int p0, android.view.KeyEvent p1) {
        if (p0 == 4) {
            boolean v0 = this.b.isVisible();
            if (v0 != 0) {
                boolean p0 = this.onKeyDown(p0, p1);
                return p0;
            }
            this.C1();
            return 1;
        }
        boolean p0 = this.onKeyDown(1, p1);
        return p0;
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    public final void w1(String p0) {
        if (this.a == 0) {
            t.x("_binding");
        }
        0.toolbar.setTitle(p0);
    }

    // === Inner / Anonymous Class: RoomPersonalChatDialog$a ===
    // Source file: SourceFile
    public final class RoomPersonalChatDialog$a {
        private RoomPersonalChatDialog$a() {
            super();
        }

        public RoomPersonalChatDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, RoomPersonalChatDialog.class);
            p0.startActivity(v0);
        }

        public final void b(android.content.Context p0, String p1) {
            t.f(p0, "context");
            t.f(p1, "sessionId");
            Intent v0 = new Intent(p0, RoomPersonalChatDialog.class);
            String v1 = RoomPersonalChatDialog.p1();
            v0.putExtra(v1, p1);
            p0.startActivity(v0);
        }

    }
}
