package com.kiyo.mobile.room.avroom.fragment.level;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.presenter.redpackage.a;
import com.kiyo.mobile.room.avroom.adapter.level.RoomLevelTaskAdapter;
import com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.base.a;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.erban.databinding.FragmentLayoutRoomLevelTaskBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelTaskInfo;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelTaskItemInfo;
import e9.b;
import java.util.ArrayList;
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

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpFragment<Lcom/kiyo/mobile/room/presenter/base/b;Lcom/kiyo/mobile/room/presenter/base/BaseRoomDetailPresenter<Lcom/kiyo/mobile/room/presenter/base/b;>;>;Lcom/kiyo/mobile/room/presenter/base/b;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemChildClickListener;
@b("Lcom/kiyo/mobile/room/presenter/base/BaseRoomDetailPresenter;")
public final class RoomLevelTaskFragment extends com.kiyo.mobile.base.fragment.BaseMvpFragment implements com.kiyo.mobile.room.presenter.base.b, com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener {
    public static final com.kiyo.mobile.room.avroom.fragment.level.RoomLevelTaskFragment$a h;
    static final kotlin.reflect.j[] i;
    private long a;
    private final com.hi.dhl.binding.databind.b b;
    private final kotlin.f c;
    private java.util.List d;
    private final com.tongdaxing.erban.libcommon.ext.n e;
    private int f;
    private int g;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(RoomLevelTaskFragment.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/FragmentLayoutRoomLevelTaskBinding;", 0);
        l v1 = w.h(v1);
        new j[][2][0] = v1;
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(RoomLevelTaskFragment.class, "_taskDelegate", "get_taskDelegate()Lcom/kiyo/mobile/room/avroom/fragment/level/RoomLevelTaskFragmentDelegate;", 0);
        h v1 = w.e(v1);
        new j[][2][1] = v1;
        RoomLevelTaskFragment.i = new j[][2];
        RoomLevelTaskFragment$a v0 = new RoomLevelTaskFragment$a(0);
        RoomLevelTaskFragment.h = v0;
    }

    public RoomLevelTaskFragment(long p0) {
        super();
        this.a = p0;
        new b().<init>(FragmentLayoutRoomLevelTaskBinding.class, this, 0, 4, 0);
        this.b = new b();
        f p0 = g.a(LazyThreadSafetyMode.NONE, RoomLevelTaskFragment$roomLevelTaskAdapter$2.INSTANCE);
        this.c = p0;
        ArrayList p0 = new ArrayList();
        this.d = p0;
        n p0 = new n();
        this.e = p0;
    }

    private final com.kiyo.mobile.room.avroom.adapter.level.RoomLevelTaskAdapter P3() {
        Object v0 = this.c.getValue();
        return ((RoomLevelTaskAdapter) v0);
    }

    private final com.tongdaxing.erban.databinding.FragmentLayoutRoomLevelTaskBinding Q3() {
        ViewDataBinding v0 = this.b.f(this, RoomLevelTaskFragment.i[0]);
        return ((FragmentLayoutRoomLevelTaskBinding) v0);
    }

    public void C0() {
        a.q(this);
    }

    public void L0(java.util.List p0) {
        a.k(this, p0);
    }

    public void M0(com.tongdaxing.xchat_core.bean.room.level.RoomLevelTaskInfo p0) {
        if (p0 != 0) {
            int v0 = p0.getRoomLv();
            this.f = v0;
            int v0 = p0.getNextLv();
            this.g = v0;
            List p0 = p0.getMissions();
            t.e(p0, "getMissions(...)");
            this.d = p0;
            FragmentLayoutRoomLevelTaskBinding p0 = this.Q3();
            StringBuilder v2 = new StringBuilder();
            v2.append("LV");
            v2.append(this.g);
            String v1 = v2.toString();
            new Object[][1][0] = v1;
            String v0 = this.getString(R.string.room_level_task_upgrade_tip, new Object[][1]);
            p0.title.setText(v0);
            RoomLevelTaskAdapter p0 = this.P3();
            p0.setNewData(this.d);
        }
    }

    public void N(com.tongdaxing.xchat_core.bean.room.level.RoomLevelRewardInfo p0) {
        a.g(this, p0);
    }

    public void O0() {
        a.c(this);
    }

    public final com.kiyo.mobile.room.avroom.fragment.level.g R3() {
        Object v0 = this.e.a(this, RoomLevelTaskFragment.i[1]);
        return ((g) v0);
    }

    public void S1() {
        a.p(this);
    }

    public final void S3(com.kiyo.mobile.room.avroom.fragment.level.g p0) {
        this.e.b(this, RoomLevelTaskFragment.i[1], p0);
    }

    public final void T3(String p0) {
        t.f(p0, "rule");
        i v0 = this.getDialogManager();
        String v1 = this.getString(R.string.tip_tips);
        v0.s(v1, p0, 1, 0);
    }

    public void U(com.tongdaxing.xchat_core.bean.room.level.RoomLevelInfo p0) {
        a.f(this, p0);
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
        return R.layout.fragment_layout_room_level_task;
    }

    public void h() {
        a.d(this);
    }

    public void h0() {
        a.r(this);
    }

    public void initiate() {
        FragmentLayoutRoomLevelTaskBinding v0 = this.Q3();
        Context v1 = v0.taskList.getContext();
        RoomLevelTaskFragment$initiate$1$1 v2 = new RoomLevelTaskFragment$initiate$1$1(v1);
        v0.taskList.setLayoutManager(v2);
        RoomLevelTaskAdapter v1 = this.P3();
        v0.taskList.setAdapter(v1);
        v0.taskList.setHasFixedSize(1);
        Resources v2 = v0.taskList.getResources();
        int v2 = v2.getDimensionPixelOffset(R.dimen.dp_12);
        SpacingDecoration v1 = new SpacingDecoration(0, v2, 0);
        v0.taskList.addItemDecoration(v1);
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

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        if (p1 != 0) {
            int p0 = p1.getId();
            Integer p0 = Integer.valueOf(p0);
        } else {
        }
        if (0 == 0) {
        } else {
            int p1 = 0.intValue();
            if (p1 == R.id.rule) {
                Object p0 = this.d.get(p2);
                String p0 = ((RoomLevelTaskItemInfo) p0).getRule();
                t.e(p0, "getRule(...)");
                this.T3(p0);
            } else {
                if (p0 == 0) {
                } else {
                    int p0 = p0.intValue();
                    if (p0 == R.id.btn) {
                        g p0 = this.R3();
                        if (p0 != 0) {
                            Object p1 = this.d.get(p2);
                            int p1 = ((RoomLevelTaskItemInfo) p1).getAction();
                            p0.p0(p1);
                        }
                    }
                }
            }
        }
    }

    protected void onLazyLoadData() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).N(this.a, v2);
    }

    public void onSetListener() {
        RoomLevelTaskAdapter v0 = this.P3();
        v0.setOnItemChildClickListener(this);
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

    // === Inner / Anonymous Class: RoomLevelTaskFragment$a ===
    // Source file: SourceFile
    public final class RoomLevelTaskFragment$a {
        private RoomLevelTaskFragment$a() {
            super();
        }

        public RoomLevelTaskFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.fragment.level.RoomLevelTaskFragment a(long p0) {
            RoomLevelTaskFragment v0 = new RoomLevelTaskFragment(p0, p1);
            return v0;
        }

    }

    // === Inner / Anonymous Class: RoomLevelTaskFragment$initiate$1$1 ===
    // Source file: SourceFile
    public final class RoomLevelTaskFragment$initiate$1$1 extends androidx.recyclerview.widget.LinearLayoutManager {
        RoomLevelTaskFragment$initiate$1$1(android.content.Context p0) {
            super(p0, 1, 0);
        }

        public boolean canScrollHorizontally() {
            return 0;
        }

        public boolean canScrollVertically() {
            return 1;
        }

    }
}
