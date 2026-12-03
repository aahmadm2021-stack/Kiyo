package com.kiyo.mobile.room.avroom.dialog.paid;

import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.kiyo.mobile.presenter.redpackage.a;
import com.kiyo.mobile.room.avroom.adapter.paid.PaidLiveListDetailAdapter;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.base.a;
import com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.video.d;
import com.tongdaxing.erban.libcommon.base.AbstractMvpDialogFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import e9.b;
import kotlin.jvm.internal.t;
import m6.e;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListStatusDialogFragment<Lcom/kiyo/mobile/room/avroom/adapter/paid/PaidLiveListDetailAdapter;Lcom/kiyo/mobile/room/presenter/video/e;Lcom/kiyo/mobile/room/presenter/video/VideoRoomDetailPresenter;>;Lcom/kiyo/mobile/room/presenter/video/e;
@b("Lcom/kiyo/mobile/room/presenter/video/VideoRoomDetailPresenter;")
public final class PaidLiveListDetailDialog extends com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment implements com.kiyo.mobile.room.presenter.video.e {
    public static final com.kiyo.mobile.room.avroom.dialog.paid.PaidLiveListDetailDialog$a n;
    private android.widget.ImageView m;

    static {
        PaidLiveListDetailDialog$a v0 = new PaidLiveListDetailDialog$a(0);
        PaidLiveListDetailDialog.n = v0;
    }

    public PaidLiveListDetailDialog() {
        super();
    }

    public static void t4(com.kiyo.mobile.room.avroom.dialog.paid.PaidLiveListDetailDialog p0, android.view.View p1) {
        PaidLiveListDetailDialog.v4(p0, p1);
    }

    private static final void v4(com.kiyo.mobile.room.avroom.dialog.paid.PaidLiveListDetailDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
    }

    public void C0() {
        a.q(this);
    }

    public void D3(java.util.List p0) {
        d.c(this, p0);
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

    protected int W3() {
        return R.layout.dialog_layout_paid_live_list_detail;
    }

    public void X2() {
        d.u(this);
    }

    public void Z(int p0) {
        d.a(this, p0);
    }

    public void Z1(com.tongdaxing.xchat_core.bean.room.LuckyPoundGiftInfo p0) {
        a.e(this, p0);
    }

    protected boolean Z3() {
        return 1;
    }

    protected int a4() {
        return 0;
    }

    public void b1(java.util.List p0) {
        d.f(this, p0);
    }

    protected void b4(android.view.Window p0) {
        if (p0 != 0) {
            p0.setLayout(-2, -2);
        }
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

    public void e2(Long p0) {
        d.k(this, p0);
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

    public com.chad.library.adapter.base.BaseQuickAdapter i4() {
        PaidLiveListDetailAdapter v0 = this.u4();
        return v0;
    }

    public void j3(int p0) {
        d.t(this, p0);
    }

    protected void j4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((VideoRoomDetailPresenter) v0).H();
        if (v0 == 0) {
            this.c4(0);
            return;
        }
        AbstractMvpPresenter v1 = this.getMvpPresenter();
        int v2 = this.h4();
        ((VideoRoomDetailPresenter) v1).V0(0, v2);
    }

    public void k(java.util.List p0) {
        this.e4(p0, "", R.mipmap.icon_yu_chat_list_empty);
    }

    protected androidx.recyclerview.widget.RecyclerView$LayoutManager k4() {
        t.e(this.d, "mContext");
        new NoBugGridLayoutManager().<init>(this.d, 3, 0, 0, 12, 0);
        return new NoBugGridLayoutManager();
    }

    public void l0() {
        d.j(this);
    }

    public void l3(com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo p0) {
        d.w(this, p0);
    }

    protected void l4() {
        ((PaidLiveListDetailAdapter) this.h).setOnItemClickListener(this);
        if (this.m != 0) {
            e v1 = new e(this);
            this.m.setOnClickListener(v1);
        }
    }

    public void m(com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo p0) {
        d.s(this, p0);
    }

    public void m1() {
        d.p(this);
    }

    protected void m4(android.view.View p0) {
        t.f(p0, "view");
        View p0 = p0.findViewById(R.id.iv_close);
        this.m = ((ImageView) p0);
    }

    public void o2(com.tongdaxing.xchat_core.bean.room.turntable.TurntableCreateInfo p0) {
        a.l(this, p0);
    }

    protected void o4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((VideoRoomDetailPresenter) v0).H();
        if (v0 == 0) {
            this.c4(0);
            return;
        }
        AbstractMvpPresenter v1 = this.getMvpPresenter();
        int v2 = this.h4();
        ((VideoRoomDetailPresenter) v1).V0(0, v2);
    }

    public void onDestroyView() {
        ((PaidLiveListDetailAdapter) this.h).setOnItemClickListener(0);
        this.onDestroyView();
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

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        this.n4();
    }

    public void p(String p0) {
        d.l(this, p0);
    }

    public void p2() {
        d.q(this);
    }

    public void p4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((VideoRoomDetailPresenter) v0).H();
        if (v0 == 0) {
            this.c4(0);
            return;
        }
        AbstractMvpPresenter v1 = this.getMvpPresenter();
        int v2 = this.h4();
        ((VideoRoomDetailPresenter) v1).V0(0, v2);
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

    protected com.kiyo.mobile.room.avroom.adapter.paid.PaidLiveListDetailAdapter u4() {
        PaidLiveListDetailAdapter v0 = new PaidLiveListDetailAdapter();
        return v0;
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

    // === Inner / Anonymous Class: PaidLiveListDetailDialog$a ===
    // Source file: SourceFile
    public final class PaidLiveListDetailDialog$a {
        private PaidLiveListDetailDialog$a() {
            super();
        }

        public PaidLiveListDetailDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.dialog.paid.PaidLiveListDetailDialog a() {
            PaidLiveListDetailDialog v0 = new PaidLiveListDetailDialog();
            return v0;
        }

    }
}
