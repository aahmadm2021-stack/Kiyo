package com.kiyo.mobile.room.avroom.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.room.avroom.activity.RoomFinishedActivity;
import com.kiyo.mobile.room.avroom.adapter.video.VideoRoomClosedAdapter;
import com.kiyo.mobile.room.avroom.other.o;
import com.kiyo.mobile.room.presenter.frame.RoomFramePresenter;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityRoomFinishedBinding;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.RoomClosedInfo;
import com.tongdaxing.xchat_core.room.attention.IRoomAttentionClient;
import com.tongdaxing.xchat_core.room.attention.IRoomAttentionCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;
import of.h;

@b(RoomFramePresenter.class)
public final class RoomFinishedActivity extends BaseMvpActivity<ga.a, RoomFramePresenter> implements ga.a, BaseQuickAdapter.OnItemClickListener {
    public static final a f = new a(null);
    private long a;
    private long b;
    private boolean c;
    private ActivityRoomFinishedBinding d;
    private final f e = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: i7.o
        public final Object invoke() {
            return RoomFinishedActivity.H1();
        }
    });

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context, long j, int i) {
            r.h(context, "context");
            Intent intent = new Intent(context, RoomFinishedActivity.class);
            intent.putExtra("ROOM_UID", j);
            intent.putExtra("ROOM_TYPE", i);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    public static final void B1(RoomFinishedActivity roomFinishedActivity, View view) {
        roomFinishedActivity.finish();
    }

    private final void C1(RoomClosedInfo roomClosedInfo) {
        ActivityRoomFinishedBinding activityRoomFinishedBinding = this.d;
        ActivityRoomFinishedBinding activityRoomFinishedBinding2 = null;
        if (activityRoomFinishedBinding == null) {
            r.z("_binding");
            activityRoomFinishedBinding = null;
        }
        activityRoomFinishedBinding.nick.setText(roomClosedInfo.getTitle());
        this.a = roomClosedInfo.getUid();
        this.b = roomClosedInfo.getRoomId();
        ActivityRoomFinishedBinding activityRoomFinishedBinding3 = this.d;
        if (activityRoomFinishedBinding3 == null) {
            r.z("_binding");
            activityRoomFinishedBinding3 = null;
        }
        h.j(activityRoomFinishedBinding3.avatar, roomClosedInfo.getAvater(), true, 0, 0, 12, (Object) null);
        onAttentionRoom(roomClosedInfo.isAttentions());
        List recommends = roomClosedInfo.getRecommends();
        if (recommends != null) {
            if (recommends.isEmpty()) {
                recommends = null;
            }
            if (recommends != null) {
                ActivityRoomFinishedBinding activityRoomFinishedBinding4 = this.d;
                if (activityRoomFinishedBinding4 == null) {
                    r.z("_binding");
                } else {
                    activityRoomFinishedBinding2 = activityRoomFinishedBinding4;
                }
                activityRoomFinishedBinding2.rlMore.setVisibility(0);
                r1().setNewData(recommends);
                return;
            }
        }
        ActivityRoomFinishedBinding activityRoomFinishedBinding5 = this.d;
        if (activityRoomFinishedBinding5 == null) {
            r.z("_binding");
            activityRoomFinishedBinding5 = null;
        }
        activityRoomFinishedBinding5.rlMore.setVisibility(8);
        r1().setNewData((List) null);
    }

    public static final VideoRoomClosedAdapter H1() {
        return new VideoRoomClosedAdapter();
    }

    private final void initiate() {
        Intent intent = getIntent();
        long longExtra = intent != null ? intent.getLongExtra("ROOM_UID", 0L) : 0L;
        Intent intent2 = getIntent();
        int intExtra = intent2 != null ? intent2.getIntExtra("ROOM_TYPE", 0) : 0;
        ActivityRoomFinishedBinding activityRoomFinishedBinding = this.d;
        if (activityRoomFinishedBinding == null) {
            r.z("_binding");
            activityRoomFinishedBinding = null;
        }
        activityRoomFinishedBinding.liveFinishLayout.P(0, 20);
        ActivityRoomFinishedBinding activityRoomFinishedBinding2 = this.d;
        if (activityRoomFinishedBinding2 == null) {
            r.z("_binding");
            activityRoomFinishedBinding2 = null;
        }
        RecyclerView recyclerView = activityRoomFinishedBinding2.recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        DefaultItemAnimator itemAnimator = recyclerView.getItemAnimator();
        DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
        if (defaultItemAnimator != null) {
            defaultItemAnimator.setSupportsChangeAnimations(false);
        }
        recyclerView.setAdapter(r1());
        recyclerView.setFocusableInTouchMode(false);
        recyclerView.setHasFixedSize(true);
        getMvpPresenter().t(longExtra, intExtra);
    }

    private final void n1() {
        long j = this.b;
        if (j <= 0) {
            LogUtil.i("RoomFinishedActivity", "doAttentionRoom : " + j);
            return;
        }
        if (this.c) {
            IRoomAttentionCore core = CoreManager.getCore(IRoomAttentionCore.class);
            if (core != null) {
                core.deleteRoomAttention(this.b);
                return;
            }
            return;
        }
        IRoomAttentionCore core2 = CoreManager.getCore(IRoomAttentionCore.class);
        if (core2 != null) {
            core2.roomAttention(this.b);
        }
    }

    private final VideoRoomClosedAdapter r1() {
        return (VideoRoomClosedAdapter) this.e.getValue();
    }

    private final void s1() {
        r1().setOnItemClickListener(this);
        ActivityRoomFinishedBinding activityRoomFinishedBinding = this.d;
        ActivityRoomFinishedBinding activityRoomFinishedBinding2 = null;
        if (activityRoomFinishedBinding == null) {
            r.z("_binding");
            activityRoomFinishedBinding = null;
        }
        activityRoomFinishedBinding.homePageBtn.setOnClickListener(new View.OnClickListener() { // from class: i7.p
            public final void onClick(View view) {
                RoomFinishedActivity.w1(this.a, view);
            }
        });
        ActivityRoomFinishedBinding activityRoomFinishedBinding3 = this.d;
        if (activityRoomFinishedBinding3 == null) {
            r.z("_binding");
            activityRoomFinishedBinding3 = null;
        }
        activityRoomFinishedBinding3.openUserInfoTv.setOnClickListener(new View.OnClickListener() { // from class: i7.q
            public final void onClick(View view) {
                RoomFinishedActivity.y1(this.a, view);
            }
        });
        ActivityRoomFinishedBinding activityRoomFinishedBinding4 = this.d;
        if (activityRoomFinishedBinding4 == null) {
            r.z("_binding");
        } else {
            activityRoomFinishedBinding2 = activityRoomFinishedBinding4;
        }
        activityRoomFinishedBinding2.closeTv.setOnClickListener(new View.OnClickListener() { // from class: i7.r
            public final void onClick(View view) {
                RoomFinishedActivity.B1(this.a, view);
            }
        });
    }

    public static final void w1(RoomFinishedActivity roomFinishedActivity, View view) {
        roomFinishedActivity.n1();
    }

    public static final void y1(RoomFinishedActivity roomFinishedActivity, View view) {
        long j = roomFinishedActivity.a;
        if (j > 0) {
            com.kiyo.mobile.utils.h.c(roomFinishedActivity, j);
        }
    }

    @Override // ga.a
    public void P4(RoomClosedInfo roomClosedInfo) {
        if (roomClosedInfo != null) {
            C1(roomClosedInfo);
        } else {
            finish();
        }
    }

    @CoreEvent(coreClientClass = IRoomAttentionClient.class)
    public final void onAttentionRoom(boolean z) {
        this.c = z;
        ActivityRoomFinishedBinding activityRoomFinishedBinding = this.d;
        ActivityRoomFinishedBinding activityRoomFinishedBinding2 = null;
        if (activityRoomFinishedBinding == null) {
            r.z("_binding");
            activityRoomFinishedBinding = null;
        }
        activityRoomFinishedBinding.homePageBtn.setText(getString(z ? R.string.has_attention : R.string.live_finish_add_attention));
        ActivityRoomFinishedBinding activityRoomFinishedBinding3 = this.d;
        if (activityRoomFinishedBinding3 == null) {
            r.z("_binding");
        } else {
            activityRoomFinishedBinding2 = activityRoomFinishedBinding3;
        }
        activityRoomFinishedBinding2.homePageBtn.setAlpha(z ? 0.5f : 1.0f);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityRoomFinishedBinding activityRoomFinishedBindingInflate = ActivityRoomFinishedBinding.inflate(getLayoutInflater());
        this.d = activityRoomFinishedBindingInflate;
        setContentView(activityRoomFinishedBindingInflate.getRoot());
        initiate();
        s1();
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        HomeRoom homeRoom;
        List data = r1().getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (homeRoom = (HomeRoom) data.get(i)) == null) {
            return;
        }
        o.m(this, homeRoom.getUid(), homeRoom.getType(), null, 0, false, 56, null);
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}