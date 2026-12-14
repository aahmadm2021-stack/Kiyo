package com.kiyo.mobile.room.avroom.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.e0;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.presenter.find.FindSquarePresenter;
import com.kiyo.mobile.presenter.find.IFindSquareView;
import com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog;
import com.kiyo.mobile.room.avroom.other.s;
import com.kiyo.mobile.room.dialog.PersonalChatFragment;
import com.kiyo.mobile.ui.message.fragment.RecentListFragment;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.session.constant.Extras;
import com.tongdaxing.erban.databinding.ActivityRoomChatBinding;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import ih.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;

@b(FindSquarePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: isOwner
 */
public final class RoomPersonalChatDialog extends BaseMvpActivity<IFindSquareView, FindSquarePresenter> implements IFindSquareView, s {
    public static final a c = new a(null);
    private static final String d = "BUNDLE_SESSION_ID";
    private ActivityRoomChatBinding a;
    private RecentListFragment b = new RecentListFragment();

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            context.startActivity(new Intent(context, RoomPersonalChatDialog.class));
        }

        public final void b(Context context, String str) {
            r.h(context, "context");
            r.h(str, "sessionId");
            Intent intent = new Intent(context, RoomPersonalChatDialog.class);
            intent.putExtra(RoomPersonalChatDialog.d, str);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    private final void C1() {
        ActivityRoomChatBinding activityRoomChatBinding = this.a;
        if (activityRoomChatBinding == null) {
            r.z("_binding");
            activityRoomChatBinding = null;
        }
        AppToolBar appToolBar = activityRoomChatBinding.toolbar;
        appToolBar.setTitle(getString(R.string.recent_message_default_title));
        appToolBar.setLeftImageVisibility(8);
        n1();
    }

    public static final void J1(Context context) {
        c.a(context);
    }

    private final void n1() {
        if (getSupportFragmentManager().Q0()) {
            return;
        }
        if (!this.b.isAdded()) {
            finish();
        }
        try {
            getSupportFragmentManager().a1();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static final void r1(RoomPersonalChatDialog roomPersonalChatDialog, RoomEvent roomEvent) {
        roomPersonalChatDialog.y1(roomEvent);
    }

    public static final void s1(RoomPersonalChatDialog roomPersonalChatDialog, View view) {
        roomPersonalChatDialog.C1();
    }

    public static final void w1(RoomPersonalChatDialog roomPersonalChatDialog, View view) {
        roomPersonalChatDialog.finish();
    }

    private final void y1(RoomEvent roomEvent) {
        if (roomEvent == null) {
            return;
        }
        if (roomEvent.getEvent() == 32) {
            finish();
        } else if (roomEvent.getEvent() == 2 && AvRoomDataManager.get().isOwner(roomEvent.getAccount())) {
            finish();
        }
    }

    public final void B1(String str) {
        ActivityRoomChatBinding activityRoomChatBinding = this.a;
        if (activityRoomChatBinding == null) {
            r.z("_binding");
            activityRoomChatBinding = null;
        }
        activityRoomChatBinding.toolbar.setTitle(str);
    }

    @Override // com.kiyo.mobile.room.avroom.other.s
    public void G0(int i) {
        ActivityRoomChatBinding activityRoomChatBinding = this.a;
        ActivityRoomChatBinding activityRoomChatBinding2 = null;
        if (activityRoomChatBinding == null) {
            r.z("_binding");
            activityRoomChatBinding = null;
        }
        ConstraintLayout.b layoutParams = activityRoomChatBinding.llList.getLayoutParams();
        r.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = layoutParams;
        ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = i;
        ActivityRoomChatBinding activityRoomChatBinding3 = this.a;
        if (activityRoomChatBinding3 == null) {
            r.z("_binding");
        } else {
            activityRoomChatBinding2 = activityRoomChatBinding3;
        }
        activityRoomChatBinding2.llList.setLayoutParams(bVar);
    }

    public final void H1(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        ActivityRoomChatBinding activityRoomChatBinding = this.a;
        if (activityRoomChatBinding == null) {
            r.z("_binding");
            activityRoomChatBinding = null;
        }
        activityRoomChatBinding.toolbar.setLeftImageVisibility(0);
        e0 e0VarO = getSupportFragmentManager().o();
        r.g(e0VarO, "beginTransaction(...)");
        PersonalChatFragment personalChatFragmentA = PersonalChatFragment.i.a();
        Bundle bundle = new Bundle();
        bundle.putString(Extras.EXTRA_ACCOUNT, str);
        personalChatFragmentA.setArguments(bundle);
        e0VarO.b(R.id.fl_room_chat_container, personalChatFragmentA);
        e0VarO.g((String) null);
        e0VarO.p(this.b);
        e0VarO.j();
    }

    @Override // com.kiyo.mobile.room.avroom.other.s
    public void f2(int i) {
        ActivityRoomChatBinding activityRoomChatBinding = this.a;
        ActivityRoomChatBinding activityRoomChatBinding2 = null;
        if (activityRoomChatBinding == null) {
            r.z("_binding");
            activityRoomChatBinding = null;
        }
        ConstraintLayout.b layoutParams = activityRoomChatBinding.llList.getLayoutParams();
        r.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = layoutParams;
        ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = 0;
        ActivityRoomChatBinding activityRoomChatBinding3 = this.a;
        if (activityRoomChatBinding3 == null) {
            r.z("_binding");
        } else {
            activityRoomChatBinding2 = activityRoomChatBinding3;
        }
        activityRoomChatBinding2.llList.setLayoutParams(bVar);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityRoomChatBinding activityRoomChatBindingInflate = ActivityRoomChatBinding.inflate(getLayoutInflater());
        this.a = activityRoomChatBindingInflate;
        setContentView(activityRoomChatBindingInflate.getRoot());
        Window window = getWindow();
        window.getDecorView().setPadding(0, 0, 0, 0);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        window.setWindowAnimations(R.style.WindowScaleAnimationStyle);
        attributes.gravity = 80;
        window.setAttributes(attributes);
        window.setSoftInputMode(16);
        e0 e0VarO = getSupportFragmentManager().o();
        r.g(e0VarO, "beginTransaction(...)");
        String stringExtra = getIntent().getStringExtra(d);
        if (TextUtils.isEmpty(stringExtra)) {
            e0VarO.b(R.id.fl_room_chat_container, this.b);
        } else {
            PersonalChatFragment personalChatFragmentA = PersonalChatFragment.i.a();
            Bundle bundle2 = new Bundle();
            bundle2.putString(Extras.EXTRA_ACCOUNT, stringExtra);
            personalChatFragmentA.setArguments(bundle2);
            e0VarO.b(R.id.fl_room_chat_container, personalChatFragmentA);
        }
        e0VarO.j();
        IMNetEaseManager.get().subscribeChatRoomEventObservable(new g() { // from class: i7.t
            public final void accept(Object obj) {
                RoomPersonalChatDialog.r1(this.a, (RoomEvent) obj);
            }
        }, this);
        ActivityRoomChatBinding activityRoomChatBinding = this.a;
        ActivityRoomChatBinding activityRoomChatBinding2 = null;
        if (activityRoomChatBinding == null) {
            r.z("_binding");
            activityRoomChatBinding = null;
        }
        activityRoomChatBinding.toolbar.setOnBackBtnListener(new View.OnClickListener() { // from class: i7.u
            public final void onClick(View view) {
                RoomPersonalChatDialog.s1(this.a, view);
            }
        });
        ActivityRoomChatBinding activityRoomChatBinding3 = this.a;
        if (activityRoomChatBinding3 == null) {
            r.z("_binding");
        } else {
            activityRoomChatBinding2 = activityRoomChatBinding3;
        }
        activityRoomChatBinding2.blank.setOnClickListener(new View.OnClickListener() { // from class: i7.v
            public final void onClick(View view) {
                RoomPersonalChatDialog.w1(this.a, view);
            }
        });
    }

    protected void onDestroy() {
        getSupportFragmentManager().o().r(this.b).j();
        super.onDestroy();
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.b.isVisible()) {
            return super.onKeyDown(i, keyEvent);
        }
        C1();
        return true;
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}