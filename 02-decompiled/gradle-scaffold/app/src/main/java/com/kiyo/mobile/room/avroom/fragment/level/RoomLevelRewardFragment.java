package com.kiyo.mobile.room.avroom.fragment.level;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.presenter.redpackage.a;
import com.kiyo.mobile.room.avroom.adapter.level.RoomLevelRewardAdapter;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.base.a;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.erban.databinding.FragmentLayoutRoomLevelRewardBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelRewardInfo;
import e9.b;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.reflect.l;
import kotlin.v;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpFragment<Lcom/kiyo/mobile/room/presenter/base/b;Lcom/kiyo/mobile/room/presenter/base/BaseRoomDetailPresenter<Lcom/kiyo/mobile/room/presenter/base/b;>;>;Lcom/kiyo/mobile/room/presenter/base/b;
@b("Lcom/kiyo/mobile/room/presenter/base/BaseRoomDetailPresenter;")
public final class RoomLevelRewardFragment extends com.kiyo.mobile.base.fragment.BaseMvpFragment implements com.kiyo.mobile.room.presenter.base.b {
    public static final com.kiyo.mobile.room.avroom.fragment.level.RoomLevelRewardFragment$a g;
    static final kotlin.reflect.j[] h;
    private long a;
    private final com.hi.dhl.binding.databind.b b;
    private final kotlin.f c;
    private final kotlin.f d;
    private com.tongdaxing.xchat_core.bean.room.level.RoomLevelRewardInfo e;
    private final com.tongdaxing.erban.libcommon.ext.n f;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(RoomLevelRewardFragment.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/FragmentLayoutRoomLevelRewardBinding;", 0);
        l v1 = w.h(v1);
        new j[][2][0] = v1;
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(RoomLevelRewardFragment.class, "_rewardDelegate", "get_rewardDelegate()Lcom/kiyo/mobile/room/avroom/fragment/level/RoomLevelRewardFragmentDelegate;", 0);
        h v1 = w.e(v1);
        new j[][2][1] = v1;
        RoomLevelRewardFragment.h = new j[][2];
        RoomLevelRewardFragment$a v0 = new RoomLevelRewardFragment$a(0);
        RoomLevelRewardFragment.g = v0;
    }

    public RoomLevelRewardFragment(long p0) {
        super();
        this.a = p0;
        new b().<init>(FragmentLayoutRoomLevelRewardBinding.class, this, 0, 4, 0);
        this.b = new b();
        f p0 = g.a(LazyThreadSafetyMode.NONE, RoomLevelRewardFragment$roomOwnerRewardAdapter$2.INSTANCE);
        this.c = p0;
        f p0 = g.a(LazyThreadSafetyMode.NONE, RoomLevelRewardFragment$roomRewardAdapter$2.INSTANCE);
        this.d = p0;
        n p0 = new n();
        this.f = p0;
    }

    public static void P3(com.kiyo.mobile.room.avroom.fragment.level.RoomLevelRewardFragment p0, android.view.View p1) {
        RoomLevelRewardFragment.U3(p0, p1);
    }

    private final com.kiyo.mobile.room.avroom.adapter.level.RoomLevelRewardAdapter Q3() {
        Object v0 = this.c.getValue();
        return ((RoomLevelRewardAdapter) v0);
    }

    private final com.kiyo.mobile.room.avroom.adapter.level.RoomLevelRewardAdapter R3() {
        Object v0 = this.d.getValue();
        return ((RoomLevelRewardAdapter) v0);
    }

    private final com.tongdaxing.erban.databinding.FragmentLayoutRoomLevelRewardBinding S3() {
        ViewDataBinding v0 = this.b.f(this, RoomLevelRewardFragment.h[0]);
        return ((FragmentLayoutRoomLevelRewardBinding) v0);
    }

    private static final void U3(com.kiyo.mobile.room.avroom.fragment.level.RoomLevelRewardFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        f p0 = p0.T3();
        if (p0 != 0) {
            p0.z3();
        }
    }

    public void C0() {
        a.q(this);
    }

    public void L0(java.util.List p0) {
        a.k(this, p0);
    }

    public void M0(com.tongdaxing.xchat_core.bean.room.level.RoomLevelTaskInfo p0) {
        a.h(this, p0);
    }

    public void N(com.tongdaxing.xchat_core.bean.room.level.RoomLevelRewardInfo p0) {
        this.e = p0;
        RoomLevelRewardAdapter v0 = this.R3();
        if (p0 != 0) {
            List v2 = p0.getRoomRewards();
        } else {
        }
        v0.setNewData(0);
        if (p0 != 0) {
            List v3 = p0.getRoomOwnerRewards();
            if (v3 != 0) {
                int v4 = v3.size();
                if (v4 > 0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    RoomLevelRewardAdapter v4 = this.Q3();
                    v4.setNewData(0);
                    FragmentLayoutRoomLevelRewardBinding v3 = this.S3();
                    c.n(v3.gpForRoomOwner);
                } else {
                }
                if (0 == 0) {
                    FragmentLayoutRoomLevelRewardBinding v3 = this.S3();
                    c.i(v3.gpForRoomOwner);
                }
                if (p0 != 0) {
                    List p0 = p0.getRoomRewards();
                    if (p0 != 0) {
                        int v3 = p0.size();
                        if (v3 > 0) {
                        } else {
                        }
                        if (0 != 0) {
                        } else {
                        }
                        if (0 != 0) {
                            RoomLevelRewardAdapter v3 = this.R3();
                            v3.setNewData(0);
                            FragmentLayoutRoomLevelRewardBinding p0 = this.S3();
                            c.n(p0.gpForRoom);
                        } else {
                        }
                        if (0 == 0) {
                            FragmentLayoutRoomLevelRewardBinding p0 = this.S3();
                            c.i(p0.gpForRoom);
                        }
                        FragmentLayoutRoomLevelRewardBinding p0 = this.S3();
                        if (this.e != 0) {
                            int v1 = this.e.getNextLv();
                            Integer v1 = Integer.valueOf(v1);
                        }
                        StringBuilder v3 = new StringBuilder();
                        v3.append("LV");
                        v3.append(v1);
                        String v1 = v3.toString();
                        new Object[][1][0] = v1;
                        String v0 = this.getString(R.string.room_level_task_reward_tip, new Object[][1]);
                        p0.title.setText(v0);
                    }
                }
            }
        }
    }

    public void O0() {
        a.c(this);
    }

    public void S1() {
        a.p(this);
    }

    public final com.kiyo.mobile.room.avroom.fragment.level.f T3() {
        Object v0 = this.f.a(this, RoomLevelRewardFragment.h[1]);
        return ((f) v0);
    }

    public void U(com.tongdaxing.xchat_core.bean.room.level.RoomLevelInfo p0) {
        a.f(this, p0);
    }

    public final void V3(com.kiyo.mobile.room.avroom.fragment.level.f p0) {
        this.f.b(this, RoomLevelRewardFragment.h[1], p0);
    }

    public void W2(long p0, boolean p1) {
        a.s(this, p0, p1, p2);
    }

    public void Z1(com.tongdaxing.xchat_core.bean.room.LuckyPoundGiftInfo p0) {
        a.e(this, p0);
    }

    public void c1(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0) {
        a.t(this, p0);
    }

    public void checkImagesResult(String p0, com.tongdaxing.xchat_core.bean.CheckImageInfo p1) {
        a.b(this, p0, p1);
    }

    public void d3() {
        a.m(this);
    }

    public void f0() {
        a.j(this);
    }

    public int getRootLayoutId() {
        return R.layout.fragment_layout_room_level_reward;
    }

    public void h() {
        a.d(this);
    }

    public void h0() {
        a.r(this);
    }

    public void initiate() {
        FragmentLayoutRoomLevelRewardBinding v0 = this.S3();
        Context v1 = v0.listForRoomOwner.getContext();
        RoomLevelRewardFragment$initiate$1$1 v2 = new RoomLevelRewardFragment$initiate$1$1(v1);
        v0.listForRoomOwner.setLayoutManager(v2);
        v0.listForRoomOwner.setNestedScrollingEnabled(0);
        RoomLevelRewardAdapter v2 = this.Q3();
        v0.listForRoomOwner.setAdapter(v2);
        v0.listForRoomOwner.setHasFixedSize(1);
        Resources v4 = v0.listForRoomOwner.getResources();
        int v4 = v4.getDimensionPixelOffset(R.dimen.dp_7);
        Resources v6 = v0.listForRoomOwner.getResources();
        int v6 = v6.getDimensionPixelOffset(R.dimen.dp_5);
        SpacingDecoration v3 = new SpacingDecoration(v4, v6, 0);
        v0.listForRoomOwner.addItemDecoration(v3);
        FragmentLayoutRoomLevelRewardBinding v0 = this.S3();
        Context v3 = v0.listForRoom.getContext();
        RoomLevelRewardFragment$initiate$2$1 v4 = new RoomLevelRewardFragment$initiate$2$1(v3);
        v0.listForRoom.setLayoutManager(v4);
        v0.listForRoom.setNestedScrollingEnabled(0);
        RoomLevelRewardAdapter v3 = this.R3();
        v0.listForRoom.setAdapter(v3);
        v0.listForRoom.setHasFixedSize(1);
        Resources v3 = v0.listForRoom.getResources();
        int v3 = v3.getDimensionPixelOffset(R.dimen.dp_7);
        Resources v4 = v0.listForRoom.getResources();
        int v4 = v4.getDimensionPixelOffset(R.dimen.dp_5);
        SpacingDecoration v2 = new SpacingDecoration(v3, v4, 0);
        v0.listForRoom.addItemDecoration(v2);
    }

    public void o2(com.tongdaxing.xchat_core.bean.room.turntable.TurntableCreateInfo p0) {
        a.l(this, p0);
    }

    public void onGetRoomLuckyDetailListResult(java.util.List p0) {
        a.a(this, p0);
    }

    public void onGrabRoomLuckyBagAlreadyReceived() {
        a.b(this);
    }

    public void onGrabRoomLuckyBagReset() {
        a.c(this);
    }

    public void onGrabRoomLuckyBagResult(int p0) {
        a.d(this, p0);
    }

    public void onInitRoomLuckyBagResult(com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p0) {
        a.e(this, p0);
    }

    protected void onLazyLoadData() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).P(this.a, v2);
    }

    public void onSetListener() {
        FragmentLayoutRoomLevelRewardBinding v0 = this.S3();
        e v1 = new e(this);
        v0.btnDetail.setOnClickListener(v1);
    }

    public void s2(long p0, boolean p1, com.tongdaxing.xchat_core.bean.user.UserInfo p2) {
        a.o(this, p0, p1, p2, p3);
    }

    public void u2(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0) {
        a.a(this, p0);
    }

    public void x2() {
        a.n(this);
    }

    public void y3(int p0, String p1, int p2) {
        a.i(this, p0, p1, p2);
    }

    // === Inner / Anonymous Class: RoomLevelRewardFragment$a ===
    // Source file: SourceFile
    public final class RoomLevelRewardFragment$a {
        private RoomLevelRewardFragment$a() {
            super();
        }

        public RoomLevelRewardFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.fragment.level.RoomLevelRewardFragment a(long p0) {
            RoomLevelRewardFragment v0 = new RoomLevelRewardFragment(p0, p1);
            return v0;
        }

    }

    // === Inner / Anonymous Class: RoomLevelRewardFragment$initiate$1$1 ===
    // Source file: SourceFile
    public final class RoomLevelRewardFragment$initiate$1$1 extends com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager {
        RoomLevelRewardFragment$initiate$1$1(android.content.Context p0) {
            t.c(p0);
            this.<init>(p0, 4, 0, 0, 12, 0);
        }

        public boolean canScrollHorizontally() {
            return 0;
        }

        public boolean canScrollVertically() {
            return 0;
        }

    }

    // === Inner / Anonymous Class: RoomLevelRewardFragment$initiate$2$1 ===
    // Source file: SourceFile
    public final class RoomLevelRewardFragment$initiate$2$1 extends com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager {
        RoomLevelRewardFragment$initiate$2$1(android.content.Context p0) {
            t.c(p0);
            this.<init>(p0, 4, 0, 0, 12, 0);
        }

        public boolean canScrollHorizontally() {
            return 0;
        }

        public boolean canScrollVertically() {
            return 0;
        }

    }
}
