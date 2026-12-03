package com.kiyo.mobile.room.avroom.fragment.apply;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.redpackage.a;
import com.kiyo.mobile.room.avroom.adapter.multi.MultiMicroApplyAdapter;
import com.kiyo.mobile.room.presenter.base.a;
import com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.video.d;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.bean.room.MicroApplyInfo;
import com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import e9.b;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.t;
import n6.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListFragment<Lcom/kiyo/mobile/room/avroom/adapter/multi/MultiMicroApplyAdapter;Lcom/kiyo/mobile/room/presenter/video/e;Lcom/kiyo/mobile/room/presenter/video/VideoRoomDetailPresenter;>;Lcom/kiyo/mobile/room/presenter/video/e;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemChildClickListener;
@b("Lcom/kiyo/mobile/room/presenter/video/VideoRoomDetailPresenter;")
public final class MultiMicroApplyListFragment extends com.kiyo.mobile.base.fragment.BaseMvpListFragment implements com.kiyo.mobile.room.presenter.video.e, com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener {
    public static final com.kiyo.mobile.room.avroom.fragment.apply.MultiMicroApplyListFragment$a g;

    static {
        MultiMicroApplyListFragment$a v0 = new MultiMicroApplyListFragment$a(0);
        MultiMicroApplyListFragment.g = v0;
    }

    public MultiMicroApplyListFragment() {
        super();
    }

    public static void l4(com.kiyo.mobile.room.avroom.fragment.apply.MultiMicroApplyListFragment p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        MultiMicroApplyListFragment.n4(p0, p1);
    }

    private static final void n4(com.kiyo.mobile.room.avroom.fragment.apply.MultiMicroApplyListFragment p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        t.f(p0, "this$0");
        p0.p4(p1);
    }

    private final void o4(com.tongdaxing.xchat_core.bean.room.MicroApplyInfo p0, int p1, boolean p2) {
        if (p2 != 0) {
            AvRoomDataManager v0 = AvRoomDataManager.get();
            boolean v0 = v0.isHaveEmptyMicroOnMultiVideoRoom();
            if (v0 != 0) {
            } else {
                String p0 = this.getString(R.string.no_empty_mic);
                this.toast(p0);
            } else {
                AbstractMvpPresenter v0 = this.getMvpPresenter();
                ((VideoRoomDetailPresenter) v0).e1(p0, p1, p2);
            }
        }
    }

    public void C0() {
        a.q(this);
    }

    public void D3(java.util.List p0) {
        String v0 = this.getString(R.string.no_people_apply_connect);
        this.T3(p0, v0, R.mipmap.ic_multi_video_no_people_apply);
    }

    public void F0(com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo p0) {
        d.r(this, p0);
    }

    public void G2() {
        d.i(this);
    }

    public void J1() {
        d.n(this);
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

    public void R1() {
        d.d(this);
    }

    public void S1() {
        a.p(this);
    }

    public void U(com.tongdaxing.xchat_core.bean.room.level.RoomLevelInfo p0) {
        a.f(this, p0);
    }

    public void U2(com.tongdaxing.xchat_core.bean.room.RoomTicketInfo p0) {
        d.g(this, p0);
    }

    public void W2(long p0, boolean p1) {
        a.s(this, p0, p1, p2);
    }

    public void X2() {
        d.u(this);
    }

    public com.chad.library.adapter.base.BaseQuickAdapter Y3() {
        MultiMicroApplyAdapter v0 = this.m4();
        return v0;
    }

    public void Z(int p0) {
        ((MultiMicroApplyAdapter) this.c).h(p0);
    }

    public void Z1(com.tongdaxing.xchat_core.bean.room.LuckyPoundGiftInfo p0) {
        a.e(this, p0);
    }

    protected void Z3() {
        ((MultiMicroApplyAdapter) this.c).setOnItemChildClickListener(this);
    }

    public void a4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        ((VideoRoomDetailPresenter) v0).R0(v1);
    }

    public void b1(java.util.List p0) {
        d.f(this, p0);
    }

    public void c1(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0) {
        a.t(this, p0);
    }

    protected void c4() {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        a v1 = new a(this);
        v0.subscribeChatRoomEventObservable(v1, this);
    }

    public void checkImagesResult(String p0, com.tongdaxing.xchat_core.bean.CheckImageInfo p1) {
        a.b(this, p0, p1);
    }

    public void d3() {
        a.m(this);
    }

    public void e2(Long p0) {
        d.k(this, p0);
    }

    public void f0() {
        a.j(this);
    }

    protected void f4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        ((VideoRoomDetailPresenter) v0).R0(v1);
    }

    public void g4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        ((VideoRoomDetailPresenter) v0).R0(v1);
    }

    public void h() {
        a.d(this);
    }

    public void h0() {
        a.r(this);
    }

    public void j3(int p0) {
        d.t(this, p0);
    }

    public void k(java.util.List p0) {
        d.h(this, p0);
    }

    public void l0() {
        d.j(this);
    }

    public void l3(com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo p0) {
        d.w(this, p0);
    }

    public void m(com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo p0) {
        d.s(this, p0);
    }

    public void m1() {
        d.p(this);
    }

    protected com.kiyo.mobile.room.avroom.adapter.multi.MultiMicroApplyAdapter m4() {
        MultiMicroApplyAdapter v0 = new MultiMicroApplyAdapter(2);
        return v0;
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
        boolean p0 = this.d4();
        if (p0 != 0) {
            return;
        }
        List p0 = ((MultiMicroApplyAdapter) this.c).getData();
        t.c(p0);
        boolean v0 = ((Collection) p0).isEmpty();
        if ((v0 ^ 1) != 0) {
            if (p2 >= 0) {
                int v0 = p0.size();
                if (p2 < v0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p0 = 0.get(p2);
                    if (((MicroApplyInfo) p0) != 0) {
                        if (p1 != 0) {
                            int p1 = p1.getId();
                            Integer v3 = Integer.valueOf(p1);
                        }
                        if (v3 == 0) {
                        } else {
                            int p1 = v3.intValue();
                            if (p1 == R.id.tv_connect) {
                                this.o4(((MicroApplyInfo) p0), p2, 1);
                            } else {
                                if (v3 == 0) {
                                } else {
                                int p1 = v3.intValue();
                                if (p1 == R.id.tv_reject) {
                                this.o4(((MicroApplyInfo) p0), p2, 0);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void p(String p0) {
        d.l(this, p0);
    }

    public void p2() {
        d.q(this);
    }

    public final void p4(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (p0 == 0) {
            return;
        }
        int v0 = p0.getEvent();
        if (v0 != 6) {
            if (v0 != 55) {
                if (v0 != 56) {
                } else {
                    RoomMicroApplyInfo p0 = p0.getRoomMicroApplyInfo();
                    List p0 = p0.getApplyList();
                    this.D3(p0);
                    this.i4(1);
                    AbstractMvpPresenter p0 = this.getMvpPresenter();
                    int v0 = this.W3();
                    ((VideoRoomDetailPresenter) p0).R0(v0);
                }
            }
        }
    }

    public void r(com.tongdaxing.xchat_core.bean.home.HomeRoom p0) {
        d.o(this, p0);
    }

    public void r2(java.util.List p0) {
        d.v(this, p0);
    }

    public void s2(long p0, boolean p1, com.tongdaxing.xchat_core.bean.user.UserInfo p2) {
        a.o(this, p0, p1, p2, p3);
    }

    public void s3() {
        d.m(this);
    }

    public void u2(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0) {
        a.a(this, p0);
    }

    public void v(long p0, com.tongdaxing.xchat_core.bean.gift.GiftInfo p1) {
        d.e(this, p0, p1, p2);
    }

    public void v0() {
        d.b(this);
    }

    public void x2() {
        a.n(this);
    }

    public void y3(int p0, String p1, int p2) {
        a.i(this, p0, p1, p2);
    }

    // === Inner / Anonymous Class: MultiMicroApplyListFragment$a ===
    // Source file: SourceFile
    public final class MultiMicroApplyListFragment$a {
        private MultiMicroApplyListFragment$a() {
            super();
        }

        public MultiMicroApplyListFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.fragment.apply.MultiMicroApplyListFragment a() {
            MultiMicroApplyListFragment v0 = new MultiMicroApplyListFragment();
            return v0;
        }

    }
}
