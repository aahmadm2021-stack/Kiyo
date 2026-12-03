package com.kiyo.mobile.room.avroom.dialog.paid;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.kiyo.mobile.presenter.redpackage.a;
import com.kiyo.mobile.room.avroom.adapter.paid.PaidLiveDetailAdapter;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.base.a;
import com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.video.d;
import com.tongdaxing.erban.libcommon.base.AbstractMvpDialogFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.RoomTicketInfo;
import e9.b;
import h9.h;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import m6.a;
import m6.b;
import m6.c;
import m6.d;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListStatusDialogFragment<Lcom/kiyo/mobile/room/avroom/adapter/paid/PaidLiveDetailAdapter;Lcom/kiyo/mobile/room/presenter/video/e;Lcom/kiyo/mobile/room/presenter/video/VideoRoomDetailPresenter;>;Lcom/kiyo/mobile/room/presenter/video/e;
@b("Lcom/kiyo/mobile/room/presenter/video/VideoRoomDetailPresenter;")
public final class PaidLiveDetailDialog extends com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment implements com.kiyo.mobile.room.presenter.video.e {
    public static final com.kiyo.mobile.room.avroom.dialog.paid.PaidLiveDetailDialog$a u;
    static final kotlin.reflect.j[] v;
    private androidx.appcompat.widget.AppCompatImageView m;
    private androidx.appcompat.widget.AppCompatTextView n;
    private com.juxiao.androidx.widget.DrawableTextView o;
    private final com.tongdaxing.erban.libcommon.ext.n p;
    private com.tongdaxing.erban.libcommon.widget.image.RecycledImageView q;
    private androidx.appcompat.widget.AppCompatTextView r;
    private androidx.appcompat.widget.AppCompatTextView s;
    private androidx.appcompat.widget.AppCompatTextView t;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(PaidLiveDetailDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/dialog/paid/PaidLiveDetailDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        PaidLiveDetailDialog.v = new j[][1];
        PaidLiveDetailDialog$a v0 = new PaidLiveDetailDialog$a(0);
        PaidLiveDetailDialog.u = v0;
    }

    public PaidLiveDetailDialog() {
        super();
        n v0 = new n();
        this.p = v0;
    }

    private static final void A4(com.kiyo.mobile.room.avroom.dialog.paid.PaidLiveDetailDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        d p0 = p0.x4();
        if (p0 != 0) {
            p0.h1();
        }
    }

    private static final void B4(com.kiyo.mobile.room.avroom.dialog.paid.PaidLiveDetailDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        d p1 = p0.x4();
        if (p1 != 0) {
            p1.t1();
        }
        p0.dismiss();
    }

    private final void C4(m6.d p0) {
        this.p.b(this, PaidLiveDetailDialog.v[0], p0);
    }

    public static void t4(com.kiyo.mobile.room.avroom.dialog.paid.PaidLiveDetailDialog p0, android.view.View p1) {
        PaidLiveDetailDialog.z4(p0, p1);
    }

    public static void u4(com.kiyo.mobile.room.avroom.dialog.paid.PaidLiveDetailDialog p0, android.view.View p1) {
        PaidLiveDetailDialog.B4(p0, p1);
    }

    public static void v4(com.kiyo.mobile.room.avroom.dialog.paid.PaidLiveDetailDialog p0, android.view.View p1) {
        PaidLiveDetailDialog.A4(p0, p1);
    }

    private final m6.d x4() {
        Object v0 = this.p.a(this, PaidLiveDetailDialog.v[0]);
        return ((d) v0);
    }

    private static final void z4(com.kiyo.mobile.room.avroom.dialog.paid.PaidLiveDetailDialog p0, android.view.View p1) {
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
        if (p0 != 0) {
            GiftInfo v0 = p0.getGift();
            if (v0 != 0) {
                t.c(v0);
                String v4 = v0.getGiftUrl();
                h.l(this.q, v4);
                if (this.s != 0) {
                    Resources v4 = this.d.getResources();
                    int v0 = v0.getGoldPrice();
                    String v0 = String.valueOf(v0);
                    new Object[][1][0] = v0;
                    String v0 = v4.getString(R.string.fee_room_coins, new Object[][1]);
                    this.s.setText(v0);
                }
            }
            d v0 = this.x4();
            if (v0 != 0) {
                int v3 = p0.getTotalCount();
                v0.h3(v3);
            }
            if (this.t != 0) {
                int v3 = p0.getTotalCount();
                Integer v3 = Integer.valueOf(v3);
                new Object[][1][0] = v3;
                String v1 = this.getString(R.string.room_tickets_total, new Object[][1]);
                this.t.setText(v1);
            }
        }
        if (p0 != 0) {
            List p0 = p0.getRecords();
        } else {
        }
        this.e4(0, "", R.mipmap.icon_yu_chat_list_empty);
    }

    public void W2(long p0, boolean p1) {
        a.s(this, p0, p1, p2);
    }

    protected int W3() {
        return R.layout.dialog_layout_paid_live_detail;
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

    public boolean f4() {
        return 0;
    }

    public void h() {
        a.d(this);
    }

    public void h0() {
        a.r(this);
    }

    public com.chad.library.adapter.base.BaseQuickAdapter i4() {
        PaidLiveDetailAdapter v0 = this.y4();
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
        ((VideoRoomDetailPresenter) v1).U0(0);
    }

    public void k(java.util.List p0) {
        d.h(this, p0);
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
        if (this.m != 0) {
            a v1 = new a(this);
            this.m.setOnClickListener(v1);
        }
        if (this.n != 0) {
            b v1 = new b(this);
            this.n.setOnClickListener(v1);
        }
        if (this.o != 0) {
            c v1 = new c(this);
            this.o.setOnClickListener(v1);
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
        View v0 = p0.findViewById(R.id.iv_close);
        this.m = ((AppCompatImageView) v0);
        View v0 = p0.findViewById(R.id.tv_view_all);
        this.n = ((AppCompatTextView) v0);
        View v0 = p0.findViewById(R.id.dt_confirm);
        this.o = ((DrawableTextView) v0);
        View v0 = p0.findViewById(R.id.iv_gift);
        this.q = ((RecycledImageView) v0);
        View v0 = p0.findViewById(R.id.tv_gift_count);
        this.r = ((AppCompatTextView) v0);
        View v0 = p0.findViewById(R.id.tv_gift_gold);
        this.s = ((AppCompatTextView) v0);
        View p0 = p0.findViewById(R.id.tv_people_total);
        this.t = ((AppCompatTextView) p0);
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
        ((VideoRoomDetailPresenter) v1).U0(0);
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
        ((VideoRoomDetailPresenter) v1).U0(0);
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

    public final void w4(m6.d p0) {
        this.C4(p0);
    }

    public void x2() {
        a.n(this);
    }

    public void y3(int p0, String p1, int p2) {
        a.i(this, p0, p1, p2);
    }

    protected com.kiyo.mobile.room.avroom.adapter.paid.PaidLiveDetailAdapter y4() {
        PaidLiveDetailAdapter v0 = new PaidLiveDetailAdapter();
        return v0;
    }

    // === Inner / Anonymous Class: PaidLiveDetailDialog$a ===
    // Source file: SourceFile
    public final class PaidLiveDetailDialog$a {
        private PaidLiveDetailDialog$a() {
            super();
        }

        public PaidLiveDetailDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.dialog.paid.PaidLiveDetailDialog a() {
            PaidLiveDetailDialog v0 = new PaidLiveDetailDialog();
            return v0;
        }

    }
}
