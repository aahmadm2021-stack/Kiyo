package com.kiyo.mobile.room.avroom.dialog.multi;

import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.tongdaxing.erban.databinding.LayoutDialogMultiUserInfoBinding;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import e9.b;
import h9.h;
import j9.c;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.reflect.l;
import kotlin.v;
import l6.a;
import q7.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpStatusDialogFragment<Lq7/c;Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;>;Lq7/c;
@b("Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;")
public final class MultiUserInfoDialog extends com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment implements q7.c {
    public static final com.kiyo.mobile.room.avroom.dialog.multi.MultiUserInfoDialog$a j;
    static final kotlin.reflect.j[] k;
    private int f;
    private com.tongdaxing.xchat_core.bean.IMChatRoomMember g;
    private final com.tongdaxing.erban.libcommon.ext.n h;
    private final com.hi.dhl.binding.databind.b i;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(MultiUserInfoDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/dialog/multi/MultiUserInfoDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][2][0] = v1;
        PropertyReference1Impl v1 = new PropertyReference1Impl(MultiUserInfoDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/LayoutDialogMultiUserInfoBinding;", 0);
        l v1 = w.h(v1);
        new j[][2][1] = v1;
        MultiUserInfoDialog.k = new j[][2];
        MultiUserInfoDialog$a v0 = new MultiUserInfoDialog$a(0);
        MultiUserInfoDialog.j = v0;
    }

    public MultiUserInfoDialog() {
        super();
        this.f = -2;
        n v0 = new n();
        this.h = v0;
        new b().<init>(LayoutDialogMultiUserInfoBinding.class, this, 0, 4, 0);
        this.i = new b();
    }

    public static final com.tongdaxing.xchat_core.bean.IMChatRoomMember c4(com.kiyo.mobile.room.avroom.dialog.multi.MultiUserInfoDialog p0) {
        return p0.g;
    }

    public static final int d4(com.kiyo.mobile.room.avroom.dialog.multi.MultiUserInfoDialog p0) {
        return p0.f;
    }

    public static final l6.a e4(com.kiyo.mobile.room.avroom.dialog.multi.MultiUserInfoDialog p0) {
        a p0 = p0.h4();
        return p0;
    }

    private final com.tongdaxing.erban.databinding.LayoutDialogMultiUserInfoBinding g4() {
        ViewDataBinding v0 = this.i.f(this, MultiUserInfoDialog.k[1]);
        return ((LayoutDialogMultiUserInfoBinding) v0);
    }

    private final l6.a h4() {
        Object v0 = this.h.a(this, MultiUserInfoDialog.k[0]);
        return ((a) v0);
    }

    private final void i4(l6.a p0) {
        this.h.b(this, MultiUserInfoDialog.k[0], p0);
    }

    public void A1(com.tongdaxing.xchat_core.bean.couple.CoupleInfo p0, int p1) {
        b.i(this, p0, p1);
    }

    public void A2(com.tongdaxing.xchat_core.bean.user.LaborInfo p0) {
        b.q(this, p0);
    }

    public void B3(java.util.List p0) {
        b.n(this, p0);
    }

    public void C(java.util.List p0) {
        b.C(this, p0);
    }

    public void E3(com.tongdaxing.xchat_core.bean.user.WatchHistoryInfo p0, int p1) {
        b.B(this, p0, p1);
    }

    public void F2() {
        b.F(this);
    }

    public void G(String p0) {
        b.E(this, p0);
    }

    public void G1(java.util.List p0) {
        b.G(this, p0);
    }

    public void N0(java.util.List p0) {
        b.k(this, p0);
    }

    public void O2(int p0) {
        b.a(this, p0);
    }

    public void P2(java.util.List p0) {
        b.m(this, p0);
    }

    public void R(boolean p0) {
        b.z(this, p0);
    }

    public void R0(com.tongdaxing.xchat_core.bean.home.CountryInfo p0) {
        b.l(this, p0);
    }

    protected void R3(android.os.Bundle p0) {
        t.f(p0, "arguments");
        Parcelable v0 = p0.getParcelable("CHAT_MEMBER_INFO");
        this.g = ((IMChatRoomMember) v0);
        int p0 = p0.getInt("MEMBER_MICRO_POS", -2);
        this.f = p0;
    }

    protected void S3(android.view.View p0, android.os.Bundle p1) {
        t.f(p0, "view");
    }

    public void T1() {
        b.x(this);
    }

    public void T2(String p0) {
        b.b(this, p0);
    }

    public void U0() {
        b.c(this);
    }

    public void V0(long p0) {
        b.H(this, p0, p1);
    }

    protected void V3() {
        if (this.g != 0) {
            LayoutDialogMultiUserInfoBinding v2 = this.g4();
            String v3 = this.g.getNick();
            v2.tvNick.setText(v3);
            LayoutDialogMultiUserInfoBinding v2 = this.g4();
            String v3 = this.g.getAvatar();
            int v5 = this.g.getGender();
            h.g(v2.ivAvatar, v3, 1, 100, v5);
            AvRoomDataManager v2 = AvRoomDataManager.get();
            String v0 = this.g.getAccount();
            RoomQueueInfo v0 = v2.getRoomQueueMemberInfoByAccount(v0);
            if (v0 != 0) {
                if (v0.mRoomMicInfo != 0) {
                    if (v0.mChatRoomMember != 0) {
                    } else {
                    }
                    if (0 != 0) {
                    } else {
                    }
                    if (0 != 0) {
                        LayoutDialogMultiUserInfoBinding v1 = this.g4();
                        boolean v2 = 0.mRoomMicInfo.isMicMute();
                        if (v2 != 0) {
                        } else {
                        }
                        v1.ivMicroState.setImageResource(R.mipmap.icon_room_sound_on);
                        LayoutDialogMultiUserInfoBinding v1 = this.g4();
                        boolean v0 = 0.mRoomMicInfo.isMicMute();
                        if (v0 != 0) {
                        } else {
                        }
                        String v0 = this.getString(R.string.forbid_mic);
                        v1.tvMicroState.setText(v0);
                    }
                    if (v.a == 0) {
                        this.dismiss();
                    }
                    if (v.a == 0) {
                        this.dismiss();
                    }
                }
            }
        }
    }

    protected int W3() {
        return R.layout.layout_dialog_multi_user_info;
    }

    public void X1(String p0) {
        b.d(this, p0);
    }

    protected int X3() {
        return 80;
    }

    protected void Y3() {
        LayoutDialogMultiUserInfoBinding v0 = this.g4();
        MultiUserInfoDialog$b v1 = new MultiUserInfoDialog$b(this);
        v0.ivAvatar.setOnClickListener(v1);
        LayoutDialogMultiUserInfoBinding v0 = this.g4();
        MultiUserInfoDialog$c v1 = new MultiUserInfoDialog$c(this);
        v0.ivMicroState.setOnClickListener(v1);
        LayoutDialogMultiUserInfoBinding v0 = this.g4();
        MultiUserInfoDialog$d v1 = new MultiUserInfoDialog$d(this);
        v0.ivHangup.setOnClickListener(v1);
        LayoutDialogMultiUserInfoBinding v0 = this.g4();
        MultiUserInfoDialog$e v1 = new MultiUserInfoDialog$e(this);
        v0.ivGift.setOnClickListener(v1);
    }

    protected boolean Z3() {
        return 1;
    }

    protected void b4(android.view.Window p0) {
        if (p0 != 0) {
            WindowManager$LayoutParams v0 = p0.getAttributes();
            v0.dimAmount = 0;
            p0.setLayout(-1, -2);
        }
    }

    public void c2(java.util.List p0) {
        b.w(this, p0);
    }

    public final void f4(l6.a p0) {
        this.i4(p0);
    }

    public void g3(String p0) {
        b.f(this, p0);
    }

    public void h() {
        b.e(this);
    }

    public void j1(com.tongdaxing.xchat_core.bean.user.UserInfo p0, boolean p1) {
        b.I(this, p0, p1);
    }

    public void l(java.util.List p0) {
        b.t(this, p0);
    }

    public void onFilterSmsSuccess(com.tongdaxing.xchat_core.auth.SmsFilterInfo p0) {
        b.j(this, p0);
    }

    public void q0(com.tongdaxing.xchat_core.bean.user.LaborUnionInfo p0) {
        b.r(this, p0);
    }

    public void q2(java.util.List p0) {
        b.o(this, p0);
    }

    public void r3(com.tongdaxing.xchat_core.bean.user.MedalDetailInfo p0) {
        b.s(this, p0);
    }

    public void t(java.util.List p0) {
        b.u(this, p0);
    }

    public void t0(java.util.List p0) {
        b.v(this, p0);
    }

    public void v1(java.util.List p0) {
        b.p(this, p0);
    }

    public void w0() {
        b.h(this);
    }

    public void x1() {
        b.A(this);
    }

    public void x3(boolean p0, boolean p1, boolean p2) {
        b.g(this, p0, p1, p2);
    }

    public void y(java.util.List p0) {
        b.D(this, p0);
    }

    public void y2(String p0) {
        b.y(this, p0);
    }

    // === Inner / Anonymous Class: MultiUserInfoDialog$a ===
    // Source file: SourceFile
    public final class MultiUserInfoDialog$a {
        private MultiUserInfoDialog$a() {
            super();
        }

        public MultiUserInfoDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.dialog.multi.MultiUserInfoDialog a(int p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
            t.f(p1, "imChatRoomMember");
            MultiUserInfoDialog v0 = new MultiUserInfoDialog();
            Bundle v1 = new Bundle();
            v1.putParcelable("CHAT_MEMBER_INFO", p1);
            v1.putInt("MEMBER_MICRO_POS", p0);
            v0.setArguments(v1);
            return v0;
        }

    }

    // === Inner / Anonymous Class: MultiUserInfoDialog$b ===
    // Source file: SourceFile
    public final class MultiUserInfoDialog$b extends j9.c {
        final com.kiyo.mobile.room.avroom.dialog.multi.MultiUserInfoDialog a;

        MultiUserInfoDialog$b(com.kiyo.mobile.room.avroom.dialog.multi.MultiUserInfoDialog p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            IMChatRoomMember p0 = MultiUserInfoDialog.c4(this.a);
            if (p0 != 0) {
                a v1 = MultiUserInfoDialog.e4(this.a);
                if (v1 != 0) {
                    int v0 = MultiUserInfoDialog.d4(this.a);
                    String p0 = p0.getAccount();
                    t.e(p0, "getAccount(...)");
                    long v2 = Long.parseLong(p0);
                    v1.k2(v0, v2, v3);
                }
            }
            this.a.dismiss();
        }

    }

    // === Inner / Anonymous Class: MultiUserInfoDialog$c ===
    // Source file: SourceFile
    public final class MultiUserInfoDialog$c extends j9.c {
        final com.kiyo.mobile.room.avroom.dialog.multi.MultiUserInfoDialog a;

        MultiUserInfoDialog$c(com.kiyo.mobile.room.avroom.dialog.multi.MultiUserInfoDialog p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            IMChatRoomMember p0 = MultiUserInfoDialog.c4(this.a);
            if (p0 != 0) {
                a v1 = MultiUserInfoDialog.e4(this.a);
                if (v1 != 0) {
                    int v0 = MultiUserInfoDialog.d4(this.a);
                    v1.O1(v0, p0);
                }
            }
            this.a.dismiss();
        }

    }

    // === Inner / Anonymous Class: MultiUserInfoDialog$d ===
    // Source file: SourceFile
    public final class MultiUserInfoDialog$d extends j9.c {
        final com.kiyo.mobile.room.avroom.dialog.multi.MultiUserInfoDialog a;

        MultiUserInfoDialog$d(com.kiyo.mobile.room.avroom.dialog.multi.MultiUserInfoDialog p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            IMChatRoomMember p0 = MultiUserInfoDialog.c4(this.a);
            if (p0 != 0) {
                a v1 = MultiUserInfoDialog.e4(this.a);
                if (v1 != 0) {
                    int v0 = MultiUserInfoDialog.d4(this.a);
                    v1.I0(v0, p0);
                }
            }
            this.a.dismiss();
        }

    }

    // === Inner / Anonymous Class: MultiUserInfoDialog$e ===
    // Source file: SourceFile
    public final class MultiUserInfoDialog$e extends j9.c {
        final com.kiyo.mobile.room.avroom.dialog.multi.MultiUserInfoDialog a;

        MultiUserInfoDialog$e(com.kiyo.mobile.room.avroom.dialog.multi.MultiUserInfoDialog p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            IMChatRoomMember p0 = MultiUserInfoDialog.c4(this.a);
            if (p0 != 0) {
                a v1 = MultiUserInfoDialog.e4(this.a);
                if (v1 != 0) {
                    int v0 = MultiUserInfoDialog.d4(this.a);
                    v1.C1(v0, p0);
                }
            }
            this.a.dismiss();
        }

    }
}
