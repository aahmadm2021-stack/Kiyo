package com.kiyo.mobile.room.avroom.dialog.paid;

import android.content.Context;
import android.content.res.Resources;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseStatusMvpDialogFragment;
import com.kiyo.mobile.presenter.redpackage.a;
import com.kiyo.mobile.room.presenter.base.a;
import com.kiyo.mobile.room.presenter.video.d;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import h9.h;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import m6.i;
import m6.j;
import m6.k;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseStatusMvpDialogFragment<Lcom/kiyo/mobile/room/presenter/video/e;Lcom/kiyo/mobile/room/presenter/video/VideoRoomDetailPresenter;>;Lcom/kiyo/mobile/room/presenter/video/e;
public final class SendFeeRoomGiftDialog extends com.kiyo.mobile.base.fragment.BaseStatusMvpDialogFragment implements com.kiyo.mobile.room.presenter.video.e {
    public static final com.kiyo.mobile.room.avroom.dialog.paid.SendFeeRoomGiftDialog$a n;
    static final kotlin.reflect.j[] o;
    private androidx.appcompat.widget.AppCompatImageView f;
    private com.tongdaxing.erban.libcommon.widget.image.RecycledImageView g;
    private androidx.appcompat.widget.AppCompatTextView h;
    private com.juxiao.androidx.widget.DrawableTextView i;
    private final com.tongdaxing.erban.libcommon.ext.n j;
    private int k;
    private String l;
    private int m;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(SendFeeRoomGiftDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/dialog/paid/SendFeeRoomGiftDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        SendFeeRoomGiftDialog.o = new j[][1];
        SendFeeRoomGiftDialog$a v0 = new SendFeeRoomGiftDialog$a(0);
        SendFeeRoomGiftDialog.n = v0;
    }

    public SendFeeRoomGiftDialog() {
        super();
        n v0 = new n();
        this.j = v0;
        this.l = "";
    }

    public static void Z3(com.kiyo.mobile.room.avroom.dialog.paid.SendFeeRoomGiftDialog p0, android.view.View p1) {
        SendFeeRoomGiftDialog.e4(p0, p1);
    }

    public static void a4(com.kiyo.mobile.room.avroom.dialog.paid.SendFeeRoomGiftDialog p0, android.view.View p1) {
        SendFeeRoomGiftDialog.d4(p0, p1);
    }

    private final m6.k c4() {
        Object v0 = this.j.a(this, SendFeeRoomGiftDialog.o[0]);
        return ((k) v0);
    }

    private static final void d4(com.kiyo.mobile.room.avroom.dialog.paid.SendFeeRoomGiftDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        k p1 = p0.c4();
        if (p1 != 0) {
            p1.y0();
        }
        p0.dismiss();
    }

    private static final void e4(com.kiyo.mobile.room.avroom.dialog.paid.SendFeeRoomGiftDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        k p1 = p0.c4();
        if (p1 != 0) {
            p1.b0(p0.k);
        }
        p0.dismiss();
    }

    private final void f4(m6.k p0) {
        this.j.b(this, SendFeeRoomGiftDialog.o[0], p0);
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

    protected void P3(android.os.Bundle p0) {
        t.f(p0, "arguments");
        int v0 = p0.getInt("GIFT_ID", 0);
        this.k = v0;
        String v0 = p0.getString("GIFT_URL", "");
        t.e(v0, "getString(...)");
        this.l = v0;
        int p0 = p0.getInt("GIFT_PRICE", 0);
        this.m = p0;
    }

    protected void Q3(android.view.View p0, android.os.Bundle p1) {
        t.f(p0, "view");
        View p1 = p0.findViewById(R.id.iv_close);
        this.f = ((AppCompatImageView) p1);
        View p1 = p0.findViewById(R.id.iv_gift);
        this.g = ((RecycledImageView) p1);
        View p1 = p0.findViewById(R.id.tv_gift_gold);
        this.h = ((AppCompatTextView) p1);
        View p0 = p0.findViewById(R.id.dt_confirm);
        this.i = ((DrawableTextView) p0);
    }

    public void R1() {
        d.d(this);
    }

    public void S1() {
        a.p(this);
    }

    protected void S3() {
        h.l(this.g, this.l);
        if (this.h == 0) {
        } else {
            Resources v1 = this.d.getResources();
            String v3 = String.valueOf(this.m);
            new Object[][1][0] = v3;
            String v1 = v1.getString(R.string.fee_room_coins, new Object[][1]);
            this.h.setText(v1);
        }
    }

    protected int T3() {
        return R.layout.dialog_layout_send_fee_room_gift;
    }

    public void U(com.tongdaxing.xchat_core.bean.room.level.RoomLevelInfo p0) {
        a.f(this, p0);
    }

    public void U2(com.tongdaxing.xchat_core.bean.room.RoomTicketInfo p0) {
        d.g(this, p0);
    }

    protected void V3() {
        if (this.f != 0) {
            i v1 = new i(this);
            this.f.setOnClickListener(v1);
        }
        if (this.i != 0) {
            j v1 = new j(this);
            this.i.setOnClickListener(v1);
        }
    }

    public void W2(long p0, boolean p1) {
        a.s(this, p0, p1, p2);
    }

    public void X2() {
        d.u(this);
    }

    protected void Y3(android.view.Window p0) {
        if (p0 != 0) {
            p0.setLayout(-2, -2);
        }
    }

    public void Z(int p0) {
        d.a(this, p0);
    }

    public void Z1(com.tongdaxing.xchat_core.bean.room.LuckyPoundGiftInfo p0) {
        a.e(this, p0);
    }

    public void b1(java.util.List p0) {
        d.f(this, p0);
    }

    public final void b4(m6.k p0) {
        this.f4(p0);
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

    public void p(String p0) {
        d.l(this, p0);
    }

    public void p2() {
        d.q(this);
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

    // === Inner / Anonymous Class: SendFeeRoomGiftDialog$a ===
    // Source file: SourceFile
    public final class SendFeeRoomGiftDialog$a {
        private SendFeeRoomGiftDialog$a() {
            super();
        }

        public SendFeeRoomGiftDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.dialog.paid.SendFeeRoomGiftDialog a(int p0, String p1, int p2) {
            t.f(p1, "giftUrl");
            SendFeeRoomGiftDialog v0 = new SendFeeRoomGiftDialog();
            Bundle v1 = new Bundle();
            v1.putInt("GIFT_ID", p0);
            v1.putString("GIFT_URL", p1);
            v1.putInt("GIFT_PRICE", p2);
            v0.setArguments(v1);
            return v0;
        }

    }
}
