package com.kiyo.mobile.room.avroom.fragment.level;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.redpackage.a;
import com.kiyo.mobile.room.avroom.adapter.level.RoomLevelManagerAdapter;
import com.kiyo.mobile.room.presenter.base.a;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListFragment<Lcom/kiyo/mobile/room/avroom/adapter/level/RoomLevelManagerAdapter;Lcom/kiyo/mobile/room/presenter/base/b;Lcom/kiyo/mobile/room/presenter/base/BaseRoomDetailPresenter<Lcom/kiyo/mobile/room/presenter/base/b;>;>;Lcom/kiyo/mobile/room/presenter/base/b;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemChildClickListener;
public final class RoomLevelManagerFragment extends com.kiyo.mobile.base.fragment.BaseMvpListFragment implements com.kiyo.mobile.room.presenter.base.b, com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener {
    public static final com.kiyo.mobile.room.avroom.fragment.level.RoomLevelManagerFragment$a i;
    static final kotlin.reflect.j[] j;
    private java.util.List g;
    private final com.tongdaxing.erban.libcommon.ext.n h;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(RoomLevelManagerFragment.class, "_managerDelegate", "get_managerDelegate()Lcom/kiyo/mobile/room/avroom/fragment/level/RoomLevelManagerFragmentDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        RoomLevelManagerFragment.j = new j[][1];
        RoomLevelManagerFragment$a v0 = new RoomLevelManagerFragment$a(0);
        RoomLevelManagerFragment.i = v0;
    }

    public RoomLevelManagerFragment(java.util.List p0) {
        super();
        this.g = p0;
        n p0 = new n();
        this.h = p0;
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
        a.g(this, p0);
    }

    public void O0() {
        a.c(this);
    }

    public void S1() {
        a.p(this);
    }

    public void U(com.tongdaxing.xchat_core.bean.room.level.RoomLevelInfo p0) {
        a.f(this, p0);
    }

    public boolean U3() {
        return 0;
    }

    public boolean V3() {
        return 0;
    }

    public void W2(long p0, boolean p1) {
        a.s(this, p0, p1, p2);
    }

    public com.chad.library.adapter.base.BaseQuickAdapter Y3() {
        RoomLevelManagerAdapter v0 = this.n4();
        return v0;
    }

    public void Z1(com.tongdaxing.xchat_core.bean.room.LuckyPoundGiftInfo p0) {
        a.e(this, p0);
    }

    protected androidx.recyclerview.widget.RecyclerView$LayoutManager b4() {
        LinearLayoutManager v0 = new LinearLayoutManager(this.mContext);
        return v0;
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

    public void h() {
        a.d(this);
    }

    public void h0() {
        a.r(this);
    }

    public final void l4(int p0) {
        if (this.g != 0) {
            Object v0 = this.g.get(p0);
        } else {
        }
        if (0 != 0) {
            d v0 = this.m4();
            if (v0 != 0) {
                t.c(this.g);
                Object p0 = this.g.get(p0);
                long v1 = ((IMChatRoomMember) p0).getLongAccount();
                v0.U1(v1, v2);
            }
        }
    }

    public final com.kiyo.mobile.room.avroom.fragment.level.d m4() {
        Object v0 = this.h.a(this, RoomLevelManagerFragment.j[0]);
        return ((d) v0);
    }

    protected com.kiyo.mobile.room.avroom.adapter.level.RoomLevelManagerAdapter n4() {
        RoomLevelManagerAdapter v0 = new RoomLevelManagerAdapter();
        return v0;
    }

    public void o2(com.tongdaxing.xchat_core.bean.room.turntable.TurntableCreateInfo p0) {
        a.l(this, p0);
    }

    public final void o4(com.kiyo.mobile.room.avroom.fragment.level.d p0) {
        this.h.b(this, RoomLevelManagerFragment.j[0], p0);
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
            int p0 = 0.intValue();
            if (p0 == R.id.iv_avatar) {
                this.l4(p2);
            }
        }
    }

    protected void onLazyLoadData() {
        String v1 = this.getString(R.string.room_manager_not_set);
        this.S3(this.g, v1);
    }

    public void onSetListener() {
        this.onSetListener();
        ((RoomLevelManagerAdapter) this.c).setOnItemChildClickListener(this);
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

    // === Inner / Anonymous Class: RoomLevelManagerFragment$a ===
    // Source file: SourceFile
    public final class RoomLevelManagerFragment$a {
        private RoomLevelManagerFragment$a() {
            super();
        }

        public RoomLevelManagerFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.fragment.level.RoomLevelManagerFragment a(java.util.List p0) {
            t.f(p0, "data");
            RoomLevelManagerFragment v0 = new RoomLevelManagerFragment(p0);
            return v0;
        }

    }
}
