package com.kiyo.mobile.room.avroom.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.room.avroom.adapter.set.RoomSelectBackgroundAdapter;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.room.presenter.audio.CustomRoomBackgroundPresenter;
import com.kiyo.mobile.room.presenter.audio.b;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.bean.room.ChatSelectBackgroundInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import e9.b;
import f9.a;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.v;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpListActivity<Lcom/kiyo/mobile/room/avroom/adapter/set/RoomSelectBackgroundAdapter;Lcom/kiyo/mobile/room/presenter/audio/c;Lcom/kiyo/mobile/room/presenter/audio/CustomRoomBackgroundPresenter;>;Lcom/kiyo/mobile/room/presenter/audio/c;
@b("Lcom/kiyo/mobile/room/presenter/audio/CustomRoomBackgroundPresenter;")
public final class RoomSelectBackgroundActivity extends com.kiyo.mobile.base.activity.BaseMvpListActivity implements com.kiyo.mobile.room.presenter.audio.c {
    public static final com.kiyo.mobile.room.avroom.activity.RoomSelectBackgroundActivity$a j;
    private final kotlin.f h;
    private com.tongdaxing.xchat_core.bean.room.ChatSelectBackgroundInfo i;

    static {
        RoomSelectBackgroundActivity$a v0 = new RoomSelectBackgroundActivity$a(0);
        RoomSelectBackgroundActivity.j = v0;
    }

    public RoomSelectBackgroundActivity() {
        super();
        RoomSelectBackgroundActivity$backPic$2 v1 = new RoomSelectBackgroundActivity$backPic$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v1);
        this.h = v0;
    }

    public static void d2(com.kiyo.mobile.room.avroom.activity.RoomSelectBackgroundActivity p0, android.view.View p1) {
        RoomSelectBackgroundActivity.k2(p0, p1);
    }

    private final String f2() {
        Object v0 = this.h.getValue();
        return ((String) v0);
    }

    private static final void k2(com.kiyo.mobile.room.avroom.activity.RoomSelectBackgroundActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        Intent p1 = new Intent(p0, CustomRoomBackgroundActivity.class);
        p0.startActivity(p1);
    }

    protected int C1() {
        return R.layout.activity_room_seelct_background;
    }

    public com.chad.library.adapter.base.BaseQuickAdapter E1() {
        RoomSelectBackgroundAdapter v0 = this.h2();
        return v0;
    }

    protected androidx.recyclerview.widget.RecyclerView$LayoutManager F1() {
        new NoBugGridLayoutManager().<init>(this, 2, 0, 0, 12, 0);
        return new NoBugGridLayoutManager();
    }

    protected void H1() {
        ((RoomSelectBackgroundAdapter) this.a).setOnItemClickListener(this);
    }

    protected void I1() {
        View v0 = this.findViewById(R.id.tv_custom);
        AvRoomDataManager v1 = AvRoomDataManager.get();
        boolean v1 = v1.isRoomOwner();
        if (v1 != 0) {
        } else {
        }
        ((DrawableTextView) v0).setVisibility(8);
        v v1 = new v(this);
        ((DrawableTextView) v0).setOnClickListener(v1);
    }

    public void K0(com.tongdaxing.xchat_core.bean.room.background.CustomBackgroundInfo p0) {
        b.a(this, p0);
    }

    protected void N1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((CustomRoomBackgroundPresenter) v0).c();
    }

    protected void O1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((CustomRoomBackgroundPresenter) v0).c();
    }

    protected String Q1() {
        String v0 = this.getString(R.string.room_bg);
        t.e(v0, "getString(...)");
        return v0;
    }

    protected void back(android.view.View p0) {
        this.onBackPressed();
        this.back(p0);
    }

    protected com.kiyo.mobile.room.avroom.adapter.set.RoomSelectBackgroundAdapter h2() {
        String v1 = this.f2();
        t.e(v1, "<get-backPic>(...)");
        RoomSelectBackgroundAdapter v0 = new RoomSelectBackgroundAdapter(v1);
        return v0;
    }

    public void o() {
        b.c(this);
    }

    public void onBackPressed() {
        if (this.i != 0) {
            Intent v1 = new Intent();
            v1.putExtra("SELECT_INDEX", this.i.id);
            v1.putExtra("SELECT_URL", this.i.picUrl);
            this.setResult(2, v1);
        }
        this.onBackPressed();
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean p0 = this.p1();
        if (p0 != 0) {
            return;
        }
        List p0 = ((RoomSelectBackgroundAdapter) this.a).getData();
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
                    if (((ChatSelectBackgroundInfo) p0) != 0) {
                        int p1 = ((ChatSelectBackgroundInfo) p0).getItemType();
                        if (p1 == 0) {
                            this.i = ((ChatSelectBackgroundInfo) p0);
                            ((RoomSelectBackgroundAdapter) this.a).l(((ChatSelectBackgroundInfo) p0));
                        } else {
                            Intent p0 = new Intent(this, CustomRoomBackgroundActivity.class);
                            this.startActivity(p0);
                        }
                    }
                }
            }
        }
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    protected boolean t1() {
        return 0;
    }

    public void y1(java.util.List p0) {
        this.q1(p0);
    }

    // === Inner / Anonymous Class: RoomSelectBackgroundActivity$a ===
    // Source file: SourceFile
    public final class RoomSelectBackgroundActivity$a {
        private RoomSelectBackgroundActivity$a() {
            super();
        }

        public RoomSelectBackgroundActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(androidx.fragment.app.FragmentActivity p0, String p1) {
            t.f(p0, "context");
            t.f(p1, "backPic");
            Intent v0 = new Intent(p0, RoomSelectBackgroundActivity.class);
            v0.putExtra("BACK_PIC_INDEX", p1);
            p0.startActivityForResult(v0, 2);
        }

    }
}
