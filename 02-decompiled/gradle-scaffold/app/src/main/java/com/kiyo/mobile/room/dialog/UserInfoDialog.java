package com.kiyo.mobile.room.dialog;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.a;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.kiyo.mobile.ui.me.user.widget.WearBadgeView;
import com.kiyo.mobile.ui.widget.PrettyIDView;
import com.kiyo.mobile.ui.widget.WearPreviewView;
import com.kiyo.mobile.utils.i;
import com.tongdaxing.erban.databinding.DialogUserInfoBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpDialogFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.bean.user.VipDetailInfo;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.praise.IPraiseCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import e9.b;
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
import q7.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpStatusDialogFragment<Lq7/c;Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;>;Lq7/c;
@b("Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;")
public final class UserInfoDialog extends com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment implements q7.c {
    public static final com.kiyo.mobile.room.dialog.UserInfoDialog$a p;
    static final kotlin.reflect.j[] q;
    private final kotlin.f f;
    private final kotlin.f g;
    private final com.hi.dhl.binding.databind.b h;
    private final com.tongdaxing.erban.libcommon.ext.n i;
    private com.tongdaxing.xchat_core.bean.user.UserInfo j;
    private long k;
    private boolean l;
    private long m;
    private boolean n;
    private long o;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(UserInfoDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogUserInfoBinding;", 0);
        l v1 = w.h(v1);
        new j[][2][0] = v1;
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(UserInfoDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/UserInfoDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][2][1] = v1;
        UserInfoDialog.q = new j[][2];
        UserInfoDialog$a v0 = new UserInfoDialog$a(0);
        UserInfoDialog.p = v0;
    }

    public UserInfoDialog() {
        super();
        UserInfoDialog$_attentionedDrawable$2 v0 = new UserInfoDialog$_attentionedDrawable$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.f = v0;
        UserInfoDialog$_attentionDrawable$2 v0 = new UserInfoDialog$_attentionDrawable$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.g = v0;
        new b().<init>(DialogUserInfoBinding.class, this, 0, 4, 0);
        this.h = new b();
        n v0 = new n();
        this.i = v0;
    }

    private final void A4(com.kiyo.mobile.room.dialog.p p0) {
        this.i.b(this, UserInfoDialog.q[1], p0);
    }

    private final void B4(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        DialogUserInfoBinding v0 = this.q4();
        v0.ivAvatar.setupWearPreviewView(p0);
        DialogUserInfoBinding v0 = this.q4();
        long v1 = p0.getErbanNo();
        Long v1 = Long.valueOf(v1, v2);
        boolean v2 = p0.isHasPrettyErbanNo();
        int v3 = p0.getNoLevel();
        Integer v3 = Integer.valueOf(v3);
        v0.tvNumber.h(v1, v2, v3);
        DialogUserInfoBinding v0 = this.q4();
        String v1 = p0.getNick();
        v0.tvNick.setText(v1);
        int v0 = p0.getGender();
        if (v0 == 2) {
        } else {
        }
        DialogUserInfoBinding v1 = this.q4();
        if (0 != 0) {
        } else {
        }
        v1.dtFemaleBg.setVisibility(8);
        DialogUserInfoBinding v1 = this.q4();
        if (0 != 0) {
        } else {
        }
        v1.dtMaleBg.setVisibility(0);
        DialogUserInfoBinding v1 = this.q4();
        if (0 != 0) {
        } else {
        }
        v1.ivGender.setImageResource(R.mipmap.ic_user_info_male);
        DialogUserInfoBinding v0 = this.q4();
        int v1 = p0.getAge();
        String v1 = String.valueOf(v1);
        v0.tvAge.setText(v1);
        DialogUserInfoBinding v0 = this.q4();
        String v1 = p0.getVideoRoomExperLevelPic();
        f.c(v0.ivUserLevel, v1);
        DialogUserInfoBinding v0 = this.q4();
        String v1 = p0.getCharmLevelPic();
        f.c(v0.ivCharmLevel, v1);
        long v0 = p0.getFollowNum();
        this.m = v0;
        DialogUserInfoBinding v0 = this.q4();
        String v1 = String.valueOf(this.m, 8);
        v0.tvFollowNumber.setText(v1);
        long v0 = p0.getFansNum();
        this.o = v0;
        DialogUserInfoBinding v0 = this.q4();
        String v1 = String.valueOf(this.o, 8);
        v0.tvFansNumber.setText(v1);
        DialogUserInfoBinding v0 = this.q4();
        double v4 = p0.getTotalDiamondNum();
        String v1 = StringUtils.transformToK(v4, 8);
        v0.tvReceiveNumber.setText(v1);
        DialogUserInfoBinding v0 = this.q4();
        CountryInfo v1 = p0.getCountryInfo();
        if (v1 != 0) {
            String v1 = v1.getCountryIcon();
        } else {
        }
        f.e(v0.ivNationalFlag, 0);
        VipDetailInfo v0 = p0.getVip();
        this.l4(v0);
        String p0 = p0.getHeadwearVggUrl();
        StringUtils.isNotEmpty(p0);
        DialogUserInfoBinding p0 = this.q4();
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.isAudioRoom();
        if (v0 != 0) {
            AvRoomDataManager v0 = AvRoomDataManager.get();
            String v1 = String.valueOf(this.k, 8);
            boolean v0 = v0.isRoomAdmin(v1);
            if (v0 != 0) {
            } else {
            }
            c.o(p0.ivManagerFlag, 0);
        }
    }

    public static void c4(com.kiyo.mobile.room.dialog.UserInfoDialog p0, android.view.View p1) {
        UserInfoDialog.u4(p0, p1);
    }

    public static void d4(com.kiyo.mobile.room.dialog.UserInfoDialog p0, android.view.View p1) {
        UserInfoDialog.y4(p0, p1);
    }

    public static void e4(com.kiyo.mobile.room.dialog.UserInfoDialog p0, android.view.View p1) {
        UserInfoDialog.x4(p0, p1);
    }

    public static void f4(com.kiyo.mobile.room.dialog.UserInfoDialog p0, android.view.View p1) {
        UserInfoDialog.t4(p0, p1);
    }

    public static void g4(com.kiyo.mobile.room.dialog.UserInfoDialog p0, android.view.View p1) {
        UserInfoDialog.v4(p0, p1);
    }

    public static void h4(com.kiyo.mobile.room.dialog.UserInfoDialog p0, android.view.View p1) {
        UserInfoDialog.z4(p0, p1);
    }

    public static void i4(com.kiyo.mobile.room.dialog.UserInfoDialog p0, android.view.View p1) {
        UserInfoDialog.w4(p0, p1);
    }

    public static final android.content.Context j4(com.kiyo.mobile.room.dialog.UserInfoDialog p0) {
        return p0.d;
    }

    private final void l4(com.tongdaxing.xchat_core.bean.user.VipDetailInfo p0) {
        if (p0 != 0) {
            DialogUserInfoBinding v1 = this.q4();
            int v2 = p0.getVipGrade();
            int v2 = this.n4(v2);
            f.b(v1.ivNobleFrame, v2);
            DialogUserInfoBinding v1 = this.q4();
            int v2 = p0.getVipGrade();
            int v2 = this.m4(v2);
            f.b(v1.ivNobleFrameBg, v2);
            String v1 = p0.getVggUrl();
            if (v1 != 0) {
                int v1 = v1.length();
                if (v1 == 0) {
                } else {
                } else {
                }
                if (1 != 0) {
                    DialogUserInfoBinding v1 = this.q4();
                    String p0 = p0.getVipPic();
                    f.f(v1.ivVipFrame, p0);
                } else {
                    DialogUserInfoBinding v1 = this.q4();
                    String p0 = p0.getDecryptVggUrl();
                    SVGAExtKt.loadValue(v1.ivVipFrame, p0, 1);
                }
                if (0 == 0) {
                    DialogUserInfoBinding p0 = this.q4();
                    f.b(p0.ivNobleFrame, 0);
                    DialogUserInfoBinding p0 = this.q4();
                    f.b(p0.ivNobleFrameBg, 0);
                    DialogUserInfoBinding p0 = this.q4();
                    f.c(p0.ivVipFrame, "");
                }
            }
        }
    }

    private final int m4(int p0) {
        if (p0 != 1) {
            if (p0 != 2) {
                if (p0 != 3) {
                    if (p0 != 4) {
                        if (p0 != 5) {
                        } else {
                        }
                        return R.mipmap.ic_user_info_noble_frame_bg_first;
                    }
                }
            }
        }
    }

    private final int n4(int p0) {
        if (p0 != 1) {
            if (p0 != 2) {
                if (p0 != 3) {
                    if (p0 != 4) {
                        if (p0 != 5) {
                        } else {
                        }
                        return R.mipmap.iv_noble_frame_info_first;
                    }
                }
            }
        }
    }

    private final android.graphics.drawable.Drawable o4() {
        Object v0 = this.g.getValue();
        return ((Drawable) v0);
    }

    private final android.graphics.drawable.Drawable p4() {
        Object v0 = this.f.getValue();
        return ((Drawable) v0);
    }

    private final com.tongdaxing.erban.databinding.DialogUserInfoBinding q4() {
        ViewDataBinding v0 = this.h.f(this, UserInfoDialog.q[0]);
        return ((DialogUserInfoBinding) v0);
    }

    private final com.kiyo.mobile.room.dialog.p r4() {
        Object v0 = this.i.a(this, UserInfoDialog.q[1]);
        return ((p) v0);
    }

    public static final com.kiyo.mobile.room.dialog.UserInfoDialog s4(long p0) {
        UserInfoDialog p0 = UserInfoDialog.p.a(p0, p1);
        return p0;
    }

    private static final void t4(com.kiyo.mobile.room.dialog.UserInfoDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
    }

    private static final void u4(com.kiyo.mobile.room.dialog.UserInfoDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        t.e(p0.d, "mContext");
        UserInfoActivity.l.a(p0.d, p0.k, v2);
        p0.dismiss();
    }

    private static final void v4(com.kiyo.mobile.room.dialog.UserInfoDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.j != 0) {
            p v0 = p0.r4();
            if (v0 != 0) {
                v0.w2(p0.k, v2, p0.j);
            }
        }
        p0.dismiss();
    }

    private static final void w4(com.kiyo.mobile.room.dialog.UserInfoDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        AbstractMvpPresenter p1 = p0.getMvpPresenter();
        boolean p1 = ((MinePresenter) p1).isMyself(p0.k, v1);
        if (p1 != 0) {
            t.e(p0.d, "mContext");
            UserInfoActivity.l.a(p0.d, p0.k, v2);
            p0.dismiss();
        } else {
            AbstractMvpPresenter p1 = p0.getMvpPresenter();
            Context v1 = p0.getContext();
            AbstractMvpPresenter p1 = p0.getMvpPresenter();
            boolean v2 = ((MinePresenter) p1).S(p0.k, v3);
            ((MinePresenter) p1).Q(v1, v2, p0.k, v4, 1);
        }
    }

    private static final void x4(com.kiyo.mobile.room.dialog.UserInfoDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.j != 0) {
            p v0 = p0.r4();
            if (v0 != 0) {
                v0.k1(p0.j);
            }
        }
        p0.dismiss();
    }

    private static final void y4(com.kiyo.mobile.room.dialog.UserInfoDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.j != 0) {
            IBaseCore v0 = CoreManager.getCore(IPraiseCore.class);
            if (((IPraiseCore) v0) != 0) {
                if (p0.n != 0) {
                    long p0 = p0.j.getUid();
                    String p0 = String.valueOf(p0, p0.j);
                    ((IPraiseCore) v0).cancelPraise(p0, 1);
                } else {
                    long p0 = 1.getUid();
                    String p0 = String.valueOf(p0, 1);
                    ((IPraiseCore) v0).praise(p0);
                }
            }
        }
    }

    private static final void z4(com.kiyo.mobile.room.dialog.UserInfoDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p p1 = p0.r4();
        if (p1 != 0) {
            p1.o1(p0.k, v1);
        }
        p0.dismiss();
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
        long v0 = p0.getLong("USER_ID", 0, v2);
        this.k = v0;
        boolean p0 = p0.getBoolean("FORCE_HIDE_GIFT", 0);
        this.l = p0;
    }

    protected void S3(android.view.View p0, android.os.Bundle p1) {
        t.f(p0, "view");
        AbstractMvpPresenter p0 = this.getMvpPresenter();
        boolean p0 = ((MinePresenter) p0).isMyself(this.k, v1);
        DialogUserInfoBinding p1 = this.q4();
        c.o(p1.ivOperate, (p0 ^ 1));
        DialogUserInfoBinding p1 = this.q4();
        if (p0 == 0) {
            AvRoomDataManager v2 = AvRoomDataManager.get();
            boolean v2 = v2.isRoomOwner(this.k, v4);
            if (v2 != 0) {
            } else {
            } else {
            }
            c.o(p1.groupNumber, 1);
            DialogUserInfoBinding p1 = this.q4();
            c.o(p1.groupAttention, (p0 ^ 1));
            if (this.l != 0) {
                DialogUserInfoBinding p0 = this.q4();
                c.i(p0.tvSendGift);
            } else {
                DialogUserInfoBinding p1 = this.q4();
                if (p0.tvSendGift == 0) {
                    AvRoomDataManager p0 = AvRoomDataManager.get();
                    boolean p0 = p0.isOnMic(this.k, this.k);
                    if (p0 != 0) {
                    }
                }
                c.o(p1.tvSendGift, 1);
            }
        }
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
        UserInfoDialog$showMessageDialog$1 v0 = new UserInfoDialog$showMessageDialog$1(this, p0, p1);
        i.a(p0, p1, v0);
    }

    protected void V3() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        UserInfo v0 = ((MinePresenter) v0).requestUserInfo(this.k, v2, 1);
        if (v0 != 0) {
            this.B4(v0);
        } else {
        }
        this.j = 0;
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        boolean v0 = ((MinePresenter) v0).isMyself(this.k, v2);
        if (v0 == 0) {
            IBaseCore v0 = CoreManager.getCore(IPraiseCore.class);
            if (((IPraiseCore) v0) != 0) {
                String v1 = String.valueOf(this.k, v2);
                ((IPraiseCore) v0).isPraised(v1);
            }
        }
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((MinePresenter) v0).O(this.k, v2);
    }

    protected int W3() {
        return R.layout.dialog_user_info;
    }

    public void X1(String p0) {
        b.d(this, p0);
    }

    protected int X3() {
        return 80;
    }

    protected void Y3() {
        DialogUserInfoBinding v0 = this.q4();
        i v1 = new i(this);
        v0.ivOperate.setOnClickListener(v1);
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        boolean v0 = ((MinePresenter) v0).isMyself(this.k, v2);
        if (v0 != 0) {
            DialogUserInfoBinding v0 = this.q4();
            t.e(v0.tvUserHome, "tvUserHome");
            Drawable v1 = a.getDrawable(this.d, R.mipmap.ic_user_info_home);
            c.h(v0.tvUserHome, v1);
            DialogUserInfoBinding v0 = this.q4();
            v0.tvUserHome.setText(R.string.home);
        } else {
            DialogUserInfoBinding v0 = this.q4();
            t.e(v0.tvUserHome, R.string.home);
            Drawable v1 = a.getDrawable(this.d, R.mipmap.ic_user_info_message);
            c.h(v0.tvUserHome, v1);
            DialogUserInfoBinding v0 = this.q4();
            v0.tvUserHome.setText(R.string.recent_message_default_title);
        }
        DialogUserInfoBinding v0 = this.q4();
        j v1 = new j(this);
        v0.tvUserHome.setOnClickListener(v1);
        DialogUserInfoBinding v0 = this.q4();
        k v1 = new k(this);
        v0.tvAtUser.setOnClickListener(v1);
        DialogUserInfoBinding v0 = this.q4();
        l v1 = new l(this);
        v0.tvAttention.setOnClickListener(v1);
        DialogUserInfoBinding v0 = this.q4();
        m v1 = new m(this);
        v0.tvSendGift.setOnClickListener(v1);
        DialogUserInfoBinding v0 = this.q4();
        n v1 = new n(this);
        v0.viewClose.setOnClickListener(v1);
        DialogUserInfoBinding v0 = this.q4();
        o v1 = new o(this);
        v0.ivAvatar.setOnClickListener(v1);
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

    public void g3(String p0) {
        b.f(this, p0);
    }

    public void h() {
        b.e(this);
    }

    public void j1(com.tongdaxing.xchat_core.bean.user.UserInfo p0, boolean p1) {
        b.I(this, p0, p1);
    }

    public final void k4(com.kiyo.mobile.room.dialog.p p0) {
        this.A4(p0);
    }

    public void l(java.util.List p0) {
        b.t(this, p0);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/praise/IPraiseClient;")
    public final void onCanceledPraise(String p0, boolean p1) {
        t.f(p0, "uid");
        this.n = 0;
        DialogUserInfoBinding p0 = this.q4();
        t.e(p0.tvAttention, "tvAttention");
        Drawable p1 = this.o4();
        c.h(p0.tvAttention, p1);
        DialogUserInfoBinding p0 = this.q4();
        Resources p1 = this.getResources();
        CharSequence p1 = p1.getText(R.string.room_my_follow);
        p0.tvAttention.setText(p1);
        if (Double.compare(this.o, 0) > 0) {
            this.o = (this.o + -1);
        }
        DialogUserInfoBinding p0 = this.q4();
        String p1 = String.valueOf(this.o, v1);
        p0.tvFansNumber.setText(p1);
        Resources p0 = this.getResources();
        String p0 = p0.getString(R.string.cancel_attention_success);
        this.toast(p0);
    }

    public void onDestroyView() {
        DialogUserInfoBinding v0 = this.q4();
        v0.userMedalsView.setupGiftBadgeView(0);
        DialogUserInfoBinding v0 = this.q4();
        v0.ivNobleFrameBg.setImageDrawable(0);
        DialogUserInfoBinding v0 = this.q4();
        v0.ivNobleFrame.setImageDrawable(0);
        DialogUserInfoBinding v0 = this.q4();
        SVGAExtKt.loadValue(v0.ivVipFrame, 0, 0);
        this.onDestroyView();
    }

    public void onFilterSmsSuccess(com.tongdaxing.xchat_core.auth.SmsFilterInfo p0) {
        b.j(this, p0);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/praise/IPraiseClient;")
    public final void onIsLiked(boolean p0, String p1) {
        t.f(p1, "uid");
        this.n = p0;
        DialogUserInfoBinding p1 = this.q4();
        t.e(p1.tvAttention, "tvAttention");
        if (p0 != 0) {
            Drawable v0 = this.p4();
        } else {
            Drawable v0 = this.o4();
        }
        c.h(p1.tvAttention, v0);
        DialogUserInfoBinding p1 = this.q4();
        Resources v0 = this.getResources();
        if (p0 != 0) {
        } else {
        }
        CharSequence p0 = v0.getText(R.string.room_my_follow);
        p1.tvAttention.setText(p0);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/praise/IPraiseClient;")
    public final void onPraise(String p0) {
        t.f(p0, "likedUid");
        this.n = 1;
        DialogUserInfoBinding p0 = this.q4();
        Resources v0 = this.getResources();
        CharSequence v0 = v0.getText(R.string.has_attention);
        p0.tvAttention.setText(v0);
        DialogUserInfoBinding p0 = this.q4();
        t.e(p0.tvAttention, "tvAttention");
        Drawable v0 = this.p4();
        c.h(p0.tvAttention, v0);
        this.o = (this.o + 1);
        DialogUserInfoBinding p0 = this.q4();
        String v0 = String.valueOf(this.o, R.string.has_attention);
        p0.tvFansNumber.setText(v0);
        Resources p0 = this.getResources();
        String p0 = p0.getString(R.string.attention_success_tip);
        this.toast(p0);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/IUserClient;")
    public final void onRequestUserInfo(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        if (p0 != 0) {
            long v2 = p0.getUid();
            if (Double.compare(this.k, v2) == 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                this.B4(0);
                this.j = 0;
            }
        }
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
        t.f(p0, "datas");
        b.v(this, p0);
        DialogUserInfoBinding v0 = this.q4();
        v0.userMedalsView.setupGiftBadgeView(p0);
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

    // === Inner / Anonymous Class: UserInfoDialog$a ===
    // Source file: SourceFile
    public final class UserInfoDialog$a {
        private UserInfoDialog$a() {
            super();
        }

        public UserInfoDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public static com.kiyo.mobile.room.dialog.UserInfoDialog c(com.kiyo.mobile.room.dialog.UserInfoDialog$a p0, long p1, boolean p2, int p3, Object p4) {
            if ((p4 & 2) != 0) {
            }
            UserInfoDialog p0 = p0.b(p1, p2, 0);
            return p0;
        }

        public final com.kiyo.mobile.room.dialog.UserInfoDialog a(long p0) {
            UserInfoDialog p0 = UserInfoDialog$a.c(this, p0, v2, 0, 2, 0);
            return p0;
        }

        public final com.kiyo.mobile.room.dialog.UserInfoDialog b(long p0, boolean p1) {
            UserInfoDialog v0 = new UserInfoDialog();
            Bundle v1 = new Bundle();
            v1.putLong("USER_ID", p0, p1);
            v1.putBoolean("FORCE_HIDE_GIFT", p2);
            v0.setArguments(v1);
            return v0;
        }

    }
}
