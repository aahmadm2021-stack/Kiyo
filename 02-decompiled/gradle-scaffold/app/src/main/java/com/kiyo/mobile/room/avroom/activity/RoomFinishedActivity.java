package com.kiyo.mobile.room.avroom.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.room.avroom.adapter.video.VideoRoomClosedAdapter;
import com.kiyo.mobile.room.avroom.other.p;
import com.kiyo.mobile.room.presenter.frame.RoomFramePresenter;
import com.kiyo.mobile.room.presenter.frame.a;
import com.kiyo.mobile.utils.j;
import com.tongdaxing.erban.databinding.ActivityRoomFinishedBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.RoomClosedInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.room.attention.IRoomAttentionCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import e9.b;
import f9.a;
import h9.h;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.v;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lcom/kiyo/mobile/room/presenter/frame/b;Lcom/kiyo/mobile/room/presenter/frame/RoomFramePresenter;>;Lcom/kiyo/mobile/room/presenter/frame/b;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemClickListener;
@b("Lcom/kiyo/mobile/room/presenter/frame/RoomFramePresenter;")
public final class RoomFinishedActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements com.kiyo.mobile.room.presenter.frame.b, com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    public static final com.kiyo.mobile.room.avroom.activity.RoomFinishedActivity$a f;
    private long a;
    private long b;
    private boolean c;
    private com.tongdaxing.erban.databinding.ActivityRoomFinishedBinding d;
    private final kotlin.f e;

    static {
        RoomFinishedActivity$a v0 = new RoomFinishedActivity$a(0);
        RoomFinishedActivity.f = v0;
    }

    public RoomFinishedActivity() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, RoomFinishedActivity$videoRoomClosedAdapter$2.INSTANCE);
        this.e = v0;
    }

    private final void initiate() {
        Intent v0 = this.getIntent();
        if (v0 != 0) {
            long v1 = v0.getLongExtra("ROOM_UID", 0, v2);
        }
        Intent v0 = this.getIntent();
        if (v0 != 0) {
            int v0 = v0.getIntExtra("ROOM_TYPE", 0);
        } else {
        }
        if (this.d == 0) {
            t.x("_binding");
        }
        0.liveFinishLayout.J(0, 20);
        if (this.d == 0) {
            t.x("_binding");
        }
        GridLayoutManager v5 = new GridLayoutManager(this, 2);
        0.recyclerView.setLayoutManager(v5);
        RecyclerView$ItemAnimator v5 = 0.recyclerView.getItemAnimator();
        if ((v5 instanceof DefaultItemAnimator) != 0) {
        }
        if (((DefaultItemAnimator) v5) == 0) {
        } else {
            ((DefaultItemAnimator) v5).setSupportsChangeAnimations(0);
        }
        VideoRoomClosedAdapter v5 = this.q1();
        0.recyclerView.setAdapter(v5);
        0.recyclerView.setFocusableInTouchMode(0);
        0.recyclerView.setHasFixedSize(1);
        AbstractMvpPresenter v3 = this.getMvpPresenter();
        ((RoomFramePresenter) v3).r(v1, v2, 0);
    }

    public static void l1(com.kiyo.mobile.room.avroom.activity.RoomFinishedActivity p0, android.view.View p1) {
        RoomFinishedActivity.u1(p0, p1);
    }

    public static void n1(com.kiyo.mobile.room.avroom.activity.RoomFinishedActivity p0, android.view.View p1) {
        RoomFinishedActivity.t1(p0, p1);
    }

    public static void o1(com.kiyo.mobile.room.avroom.activity.RoomFinishedActivity p0, android.view.View p1) {
        RoomFinishedActivity.s1(p0, p1);
    }

    private final void p1() {
        if (Double.compare(this.b, 0) <= 0) {
            StringBuilder v2 = new StringBuilder();
            v2.append("doAttentionRoom : ");
            v2.append(this.b, v1);
            String v0 = v2.toString();
            LogUtil.i("RoomFinishedActivity", v0);
            return;
        }
        if (this.c != 0) {
            IBaseCore v0 = CoreManager.getCore(IRoomAttentionCore.class);
            if (((IRoomAttentionCore) v0) != 0) {
                ((IRoomAttentionCore) v0).deleteRoomAttention(this.b, v2);
                IBaseCore v0 = CoreManager.getCore(this.b);
                if (((IRoomAttentionCore) v0) != 0) {
                    ((IRoomAttentionCore) v0).roomAttention(this.b, v2);
                }
            }
        }
    }

    private final com.kiyo.mobile.room.avroom.adapter.video.VideoRoomClosedAdapter q1() {
        Object v0 = this.e.getValue();
        return ((VideoRoomClosedAdapter) v0);
    }

    private final void r1() {
        VideoRoomClosedAdapter v0 = this.q1();
        v0.setOnItemClickListener(this);
        if (this.d == 0) {
            t.x("_binding");
        }
        n v3 = new n(this);
        0.homePageBtn.setOnClickListener(v3);
        if (this.d == 0) {
            t.x("_binding");
        }
        o v3 = new o(this);
        0.openUserInfoTv.setOnClickListener(v3);
        if (this.d == 0) {
            t.x("_binding");
        } else {
        }
        p v1 = new p(this);
        this.d.closeTv.setOnClickListener(v1);
    }

    private static final void s1(com.kiyo.mobile.room.avroom.activity.RoomFinishedActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.p1();
    }

    private static final void t1(com.kiyo.mobile.room.avroom.activity.RoomFinishedActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (Double.compare(p0.a, 0) > 0) {
            j.c(p0, p0.a, v1);
        }
    }

    private static final void u1(com.kiyo.mobile.room.avroom.activity.RoomFinishedActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.finish();
    }

    private final void w1(com.tongdaxing.xchat_core.bean.room.RoomClosedInfo p0) {
        if (this.d == 0) {
            t.x("_binding");
        }
        String v3 = p0.getTitle();
        0.nick.setText(v3);
        long v3 = p0.getUid();
        this.a = v3;
        long v3 = p0.getRoomId();
        this.b = v3;
        if (this.d == 0) {
            t.x("_binding");
        }
        String v4 = p0.getAvater();
        h.h(0.avatar, v4, 1, 0, 0, 12, 0);
        boolean v0 = p0.isAttentions();
        this.onAttentionRoom(v0);
        List p0 = p0.getRecommends();
        if (p0 != 0) {
            boolean v0 = ((Collection) p0).isEmpty();
            if ((v0 ^ 1) != 0) {
            } else {
            }
            if (0 != 0) {
                if (this.d == 0) {
                    t.x("_binding");
                }
                0.rlMore.setVisibility(0);
                VideoRoomClosedAdapter v0 = this.q1();
                v0.setNewData(0);
            } else {
            }
            if (0 == 0) {
                if (this.d == 0) {
                    t.x("_binding");
                }
                0.rlMore.setVisibility(8);
                VideoRoomClosedAdapter p0 = this.q1();
                p0.setNewData(0);
            }
        }
    }

    public void E() {
        a.e(this);
    }

    public void Q2(com.tongdaxing.xchat_core.bean.room.RoomClosedInfo p0) {
        if (p0 != 0) {
            this.w1(p0);
        } else {
        }
        if (0 == 0) {
            this.finish();
        }
    }

    public void Z2() {
        a.d(this);
    }

    public void g2() {
        a.c(this);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/room/attention/IRoomAttentionClient;")
    public final void onAttentionRoom(boolean p0) {
        this.c = p0;
        if (this.d == 0) {
            t.x("_binding");
        }
        if (p0 != 0) {
        } else {
        }
        String v3 = this.getString(R.string.live_finish_add_attention);
        0.homePageBtn.setText(v3);
        if (this.d == 0) {
            t.x("_binding");
        } else {
        }
        if (p0 != 0) {
        } else {
        }
        this.d.homePageBtn.setAlpha(1065353216);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        LayoutInflater p0 = this.getLayoutInflater();
        ActivityRoomFinishedBinding p0 = ActivityRoomFinishedBinding.inflate(p0);
        t.c(p0);
        this.d = p0;
        View p0 = p0.getRoot();
        this.setContentView(p0);
        this.initiate();
        this.r1();
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        VideoRoomClosedAdapter p0 = this.q1();
        List p0 = p0.getData();
        t.c(p0);
        boolean p1 = ((Collection) p0).isEmpty();
        if ((p1 ^ 1) != 0) {
            if (p2 >= 0) {
                int p1 = p0.size();
                if (p2 < p1) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p0 = 0.get(p2);
                    if (((HomeRoom) p0) != 0) {
                        long v1 = ((HomeRoom) p0).getUid();
                        int v3 = ((HomeRoom) p0).getType();
                        String v4 = ((HomeRoom) p0).getAvatar();
                        p.n(this, v1, v2, v3, v4, 0, 0, 48, 0);
                    }
                }
            }
        }
    }

    public void s0(com.tongdaxing.xchat_core.bean.room.LiveRoomFinishInfo p0) {
        a.a(this, p0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    // === Inner / Anonymous Class: RoomFinishedActivity$a ===
    // Source file: SourceFile
    public final class RoomFinishedActivity$a {
        private RoomFinishedActivity$a() {
            super();
        }

        public RoomFinishedActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0, long p1, int p2) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, RoomFinishedActivity.class);
            v0.putExtra("ROOM_UID", p1, p2);
            v0.putExtra("ROOM_TYPE", p3);
            p0.startActivity(v0);
        }

    }
}
