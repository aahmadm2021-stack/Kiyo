package com.kiyo.mobile.room.avroom.activity;

import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.room.avroom.activity.RoomSelectBackgroundActivity;
import com.kiyo.mobile.room.avroom.adapter.set.RoomSelectBackgroundAdapter;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.room.presenter.audio.CustomRoomBackgroundPresenter;
import com.kiyo.mobile.room.presenter.audio.c;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.bean.room.ChatSelectBackgroundInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.q;
import lf.b;

@b(CustomRoomBackgroundPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Domain Role Signals: isRoomOwner
 */
public final class RoomSelectBackgroundActivity extends BaseMvpListActivity<RoomSelectBackgroundAdapter, c, CustomRoomBackgroundPresenter> implements c {
    public static final a l = new a(null);
    private final f h = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: i7.y
        public final Object invoke() {
            return RoomSelectBackgroundActivity.A2(this.a);
        }
    });
    private ChatSelectBackgroundInfo i;
    private long j;
    private boolean k;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(FragmentActivity fragmentActivity, String str) {
            r.h(fragmentActivity, "context");
            r.h(str, "backPic");
            Intent intent = new Intent(fragmentActivity, RoomSelectBackgroundActivity.class);
            intent.putExtra("BACK_PIC_INDEX", str);
            fragmentActivity.startActivityForResult(intent, 2);
        }

        private a() {
        }
    }

    public static final String A2(RoomSelectBackgroundActivity roomSelectBackgroundActivity) {
        String stringExtra;
        Intent intent = roomSelectBackgroundActivity.getIntent();
        return (intent == null || (stringExtra = intent.getStringExtra("BACK_PIC_INDEX")) == null) ? "0" : stringExtra;
    }

    private final String B2() {
        return (String) this.h.getValue();
    }

    public static final void L2(RoomSelectBackgroundActivity roomSelectBackgroundActivity, View view) {
        CustomRoomBackgroundActivity.f.a(roomSelectBackgroundActivity, roomSelectBackgroundActivity.j);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected int H1() {
        return R.layout.activity_room_seelct_background;
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public RoomSelectBackgroundAdapter J1() {
        return new RoomSelectBackgroundAdapter(B2());
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected RecyclerView.LayoutManager O1() {
        return new NoBugGridLayoutManager(this, 2, 0, false, 12, null);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void Q1() {
        this.a.setOnItemClickListener(this);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void Y1() {
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        this.j = currentRoomInfo != null ? currentRoomInfo.getRoomId() : 0L;
        this.k = AvRoomDataManager.get().isRoomOwner();
        if (this.j <= 0) {
            finish();
            return;
        }
        DrawableTextView drawableTextViewFindViewById = findViewById(R.id.tv_custom);
        drawableTextViewFindViewById.setVisibility(this.k ? 0 : 8);
        drawableTextViewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: i7.x
            public final void onClick(View view) {
                RoomSelectBackgroundActivity.L2(this.a, view);
            }
        });
    }

    @Override // com.kiyo.mobile.room.presenter.audio.c
    public void a4(List list) {
        n1(list);
    }

    protected void back(View view) {
        getOnBackPressedDispatcher().l();
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void e2() {
        getMvpPresenter().d(this.j, this.k);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void h2() {
        getMvpPresenter().d(this.j, this.k);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected String l2() {
        String string = getString(R.string.room_bg);
        r.g(string, "getString(...)");
        return string;
    }

    protected boolean onBackPressedHandled() {
        ChatSelectBackgroundInfo chatSelectBackgroundInfo = this.i;
        if (chatSelectBackgroundInfo == null) {
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("SELECT_INDEX", chatSelectBackgroundInfo.id);
        intent.putExtra("SELECT_URL", chatSelectBackgroundInfo.picUrl);
        q qVar = q.a;
        setResult(2, intent);
        return false;
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ChatSelectBackgroundInfo chatSelectBackgroundInfo;
        if (m1()) {
            return;
        }
        List data = this.a.getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (chatSelectBackgroundInfo = (ChatSelectBackgroundInfo) data.get(i)) == null) {
            return;
        }
        if (chatSelectBackgroundInfo.getItemType() != 0) {
            CustomRoomBackgroundActivity.f.a(this, this.j);
        } else {
            this.i = chatSelectBackgroundInfo;
            this.a.o(chatSelectBackgroundInfo);
        }
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected boolean w1() {
        return false;
    }
}