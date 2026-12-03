package com.kiyo.mobile.room.avroom.fragment.level;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.presenter.redpackage.a;
import com.kiyo.mobile.room.presenter.base.a;
import com.tongdaxing.erban.databinding.FragmentLayoutRoomLevelInfoBinding;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelInfo;
import h9.h;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.reflect.l;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpFragment<Lcom/kiyo/mobile/room/presenter/base/b;Lcom/kiyo/mobile/room/presenter/base/BaseRoomDetailPresenter<Lcom/kiyo/mobile/room/presenter/base/b;>;>;Lcom/kiyo/mobile/room/presenter/base/b;
public final class RoomLevelInfoFragment extends com.kiyo.mobile.base.fragment.BaseMvpFragment implements com.kiyo.mobile.room.presenter.base.b {
    public static final com.kiyo.mobile.room.avroom.fragment.level.RoomLevelInfoFragment$a d;
    static final kotlin.reflect.j[] e;
    private com.tongdaxing.xchat_core.bean.room.level.RoomLevelInfo a;
    private final com.hi.dhl.binding.databind.b b;
    private final com.tongdaxing.erban.libcommon.ext.n c;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(RoomLevelInfoFragment.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/FragmentLayoutRoomLevelInfoBinding;", 0);
        l v1 = w.h(v1);
        new j[][2][0] = v1;
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(RoomLevelInfoFragment.class, "_infoDelegate", "get_infoDelegate()Lcom/kiyo/mobile/room/avroom/fragment/level/RoomLevelInfoFragmentDelegate;", 0);
        h v1 = w.e(v1);
        new j[][2][1] = v1;
        RoomLevelInfoFragment.e = new j[][2];
        RoomLevelInfoFragment$a v0 = new RoomLevelInfoFragment$a(0);
        RoomLevelInfoFragment.d = v0;
    }

    public RoomLevelInfoFragment(com.tongdaxing.xchat_core.bean.room.level.RoomLevelInfo p0) {
        t.f(p0, "data");
        super();
        this.a = p0;
        new b().<init>(FragmentLayoutRoomLevelInfoBinding.class, this, 0, 4, 0);
        this.b = new b();
        n p0 = new n();
        this.c = p0;
    }

    public static void P3(com.kiyo.mobile.room.avroom.fragment.level.RoomLevelInfoFragment p0, android.view.View p1) {
        RoomLevelInfoFragment.T3(p0, p1);
    }

    public static boolean Q3(android.view.View p0, android.view.MotionEvent p1) {
        boolean p0 = RoomLevelInfoFragment.U3(p0, p1);
        return p0;
    }

    private final com.tongdaxing.erban.databinding.FragmentLayoutRoomLevelInfoBinding R3() {
        ViewDataBinding v0 = this.b.f(this, RoomLevelInfoFragment.e[0]);
        return ((FragmentLayoutRoomLevelInfoBinding) v0);
    }

    private static final void T3(com.kiyo.mobile.room.avroom.fragment.level.RoomLevelInfoFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        c p0 = p0.S3();
        if (p0 != 0) {
            p0.d();
        }
    }

    private static final boolean U3(android.view.View p0, android.view.MotionEvent p1) {
        return 1;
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

    public final com.kiyo.mobile.room.avroom.fragment.level.c S3() {
        Object v0 = this.c.a(this, RoomLevelInfoFragment.e[1]);
        return ((c) v0);
    }

    public void U(com.tongdaxing.xchat_core.bean.room.level.RoomLevelInfo p0) {
        a.f(this, p0);
    }

    public final void V3(com.kiyo.mobile.room.avroom.fragment.level.c p0) {
        this.c.b(this, RoomLevelInfoFragment.e[1], p0);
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
        return R.layout.fragment_layout_room_level_info;
    }

    public void h() {
        a.d(this);
    }

    public void h0() {
        a.r(this);
    }

    public void initiate() {
        FragmentLayoutRoomLevelInfoBinding v0 = this.R3();
        String v1 = this.a.getRoomDesc();
        if (v1 != 0) {
            int v5 = v1.length();
            if (v5 > 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
            } else {
                String v1 = this.getString(R.string.has_no_room_topic);
            }
            v0.title.setText(v1);
            FragmentLayoutRoomLevelInfoBinding v0 = this.R3();
            String v1 = this.a.getRoomNotice();
            if (v1 != 0) {
                int v5 = v1.length();
                if (v5 > 0) {
                } else {
                }
                if (0 != 0) {
                }
                if (v1 != 0) {
                } else {
                    String v2 = this.getString(R.string.has_no_room_content);
                }
                v0.content.setText(v2);
                FragmentLayoutRoomLevelInfoBinding v0 = this.R3();
                int v1 = this.a.getRoomLv();
                StringBuilder v2 = new StringBuilder();
                v2.append("LV.");
                v2.append(v1);
                String v1 = v2.toString();
                v0.tvLevel.setText(v1);
                FragmentLayoutRoomLevelInfoBinding v0 = this.R3();
                String v1 = this.a.getRoomLvIcon();
                h.n(v0.icLevel, v1);
                FragmentLayoutRoomLevelInfoBinding v0 = this.R3();
                int v1 = this.a.getCurrentExp();
                int v2 = this.a.getTotalExp();
                StringBuilder v3 = new StringBuilder();
                v3.append(v1);
                v3.append("/");
                v3.append(v2);
                String v1 = v3.toString();
                v0.progressValue.setText(v1);
                FragmentLayoutRoomLevelInfoBinding v0 = this.R3();
                int v1 = this.a.getTotalExp();
                v0.seekBar.setMax(v1);
                FragmentLayoutRoomLevelInfoBinding v0 = this.R3();
                int v1 = this.a.getTotalExp();
                v0.seekBar.setMax(v1);
                int v1 = this.a.getCurrentExp();
                v0.seekBar.setProgress(v1);
                FragmentLayoutRoomLevelInfoBinding v0 = this.R3();
                b v1 = new b(this);
                v0.gpLevel.setOnClickListener(v1);
            }
        }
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

    public void onSetListener() {
        FragmentLayoutRoomLevelInfoBinding v0 = this.R3();
        a v1 = new a();
        v0.seekBar.setOnTouchListener(v1);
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

    // === Inner / Anonymous Class: RoomLevelInfoFragment$a ===
    // Source file: SourceFile
    public final class RoomLevelInfoFragment$a {
        private RoomLevelInfoFragment$a() {
            super();
        }

        public RoomLevelInfoFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.fragment.level.RoomLevelInfoFragment a(com.tongdaxing.xchat_core.bean.room.level.RoomLevelInfo p0) {
            t.f(p0, "data");
            RoomLevelInfoFragment v0 = new RoomLevelInfoFragment(p0);
            return v0;
        }

    }
}
