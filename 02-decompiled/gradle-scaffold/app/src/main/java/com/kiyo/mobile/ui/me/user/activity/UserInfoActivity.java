package com.kiyo.mobile.ui.me.user.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.a;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.f;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.juxiao.androidx.widget.AppToolBar;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.room.avroom.other.ButtonItemFactory;
import com.kiyo.mobile.room.avroom.other.p;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.user.adapter.DressUpWallAdapter;
import com.kiyo.mobile.ui.me.user.adapter.GiftWallAdapter;
import com.kiyo.mobile.ui.me.user.adapter.MedalWallAdapter;
import com.kiyo.mobile.ui.me.user.dialog.BecomeCoupleDialog;
import com.kiyo.mobile.ui.me.user.dialog.CoupleListDialog;
import com.kiyo.mobile.ui.me.user.dialog.HeadWearDetailDialog;
import com.kiyo.mobile.ui.me.user.dialog.MedalInfoDetailDialog;
import com.kiyo.mobile.ui.me.user.widget.BannerView;
import com.kiyo.mobile.ui.me.user.widget.CoupleDetailView;
import com.kiyo.mobile.ui.me.user.widget.LevelLabelsView;
import com.kiyo.mobile.ui.me.user.widget.SupporterRankView;
import com.kiyo.mobile.ui.me.user.widget.UserInfoGuildView;
import com.kiyo.mobile.ui.me.user.widget.UserLiveView;
import com.kiyo.mobile.ui.me.user.widget.WearBadgeView;
import com.kiyo.mobile.ui.rank.activity.VideoRankListActivity;
import com.kiyo.mobile.ui.widget.PrettyIDView;
import com.kiyo.mobile.ui.widget.UserSexView;
import com.kiyo.mobile.ui.widget.WearPreviewView;
import com.kiyo.mobile.utils.j;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.databinding.ActivityUserInfoBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.erban.libcommon.widget.dialog.CommonSelectPopupDialog;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.couple.CoupleInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import com.tongdaxing.xchat_core.bean.user.GiftWallInfo;
import com.tongdaxing.xchat_core.bean.user.MedalInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.bean.user.VipDetailInfo;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.praise.IPraiseCore;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import e9.b;
import f9.a;
import j9.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.text.k;
import kotlin.v;
import n9.a;
import q7.b;
import z7.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lq7/c;Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;>;Lq7/c;Lcom/kiyo/mobile/ui/me/user/widget/a;Lcom/kiyo/mobile/ui/me/user/dialog/b;
@b("Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;")
public final class UserInfoActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements q7.c, com.kiyo.mobile.ui.me.user.widget.a, com.kiyo.mobile.ui.me.user.dialog.b {
    public static final com.kiyo.mobile.ui.me.user.activity.UserInfoActivity$a l;
    private long a;
    private com.tongdaxing.xchat_core.bean.user.UserInfo b;
    private final kotlin.f c;
    private final kotlin.f d;
    private final kotlin.f e;
    private final kotlin.f f;
    private boolean g;
    private boolean h;
    private boolean i;
    private androidx.fragment.app.DialogFragment j;
    private com.tongdaxing.erban.databinding.ActivityUserInfoBinding k;

    static {
        UserInfoActivity$a v0 = new UserInfoActivity$a(0);
        UserInfoActivity.l = v0;
    }

    public UserInfoActivity() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, UserInfoActivity$giftWallAdapter$2.INSTANCE);
        this.c = v0;
        f v0 = g.a(LazyThreadSafetyMode.NONE, UserInfoActivity$medalWallAdapter$2.INSTANCE);
        this.d = v0;
        f v0 = g.a(LazyThreadSafetyMode.NONE, UserInfoActivity$headWearWallAdapter$2.INSTANCE);
        this.e = v0;
        f v0 = g.a(LazyThreadSafetyMode.NONE, UserInfoActivity$carWallAdapter$2.INSTANCE);
        this.f = v0;
    }

    private static final void A3(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        t.f(p0, "this$0");
        AbstractMvpPresenter v0 = p0.getMvpPresenter();
        ((MinePresenter) v0).U(p0.a, v2, 1);
    }

    private static final void B2(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        t.f(p0, "this$0");
        AbstractMvpPresenter v0 = p0.getMvpPresenter();
        boolean v0 = ((MinePresenter) v0).isMyself(p0.a, v2);
        if (v0 != 0) {
            j.d(p0, p0.a, p0.a);
        } else {
            p0.t3();
        }
    }

    public static void C1(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        UserInfoActivity.w3(p0);
    }

    private static final void C3(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        t.f(p0, "this$0");
        AbstractMvpPresenter v0 = p0.getMvpPresenter();
        ((MinePresenter) v0).U(p0.a, v2, 4);
    }

    private static final void D2(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0, com.kiyo.mobile.ui.me.user.adapter.MedalWallAdapter p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4) {
        t.f(p0, "this$0");
        t.f(p1, "$this_apply");
        List p1 = p1.getData();
        Object p1 = p1.get(p4);
        MedalInfoDetailDialog p1 = MedalInfoDetailDialog.m.a(p0.a, v1, ((MedalInfo) p1));
        p0.showDialogFragment(p1);
    }

    public static void E1(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        UserInfoActivity.F3(p0);
    }

    private static final void E2(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0, com.kiyo.mobile.ui.me.user.adapter.DressUpWallAdapter p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4) {
        t.f(p0, "this$0");
        t.f(p1, "$this_apply");
        List p1 = p1.getData();
        Object p1 = p1.get(p4);
        t.e(p1, "get(...)");
        HeadWearDetailDialog p1 = HeadWearDetailDialog.d.a(((DressUpInfo) p1));
        p0.showDialogFragment(p1);
    }

    public static void F1(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        UserInfoActivity.m3(p0);
    }

    private static final void F3(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        t.f(p0, "this$0");
        p0.Y1(p0.a, v1);
    }

    private final void G3() {
        if (this.b != 0) {
            AvRoomDataManager v1 = AvRoomDataManager.get();
            RoomInfo v1 = v1.getCurrentRoomInfo();
            if (v1 == 0) {
                long v1 = this.b.getUid();
                int v3 = this.b.getLivingRoomType();
                String v4 = this.b.getAvatar();
                p.n(this, v1, v2, v3, v4, 0, 0, 48, 0);
            } else {
                boolean v1 = v1.isVideoRoom();
                if (v1 != 0) {
                    AvRoomDataManager v1 = AvRoomDataManager.get();
                    boolean v1 = v1.isRoomOwner();
                    if (v1 != 0) {
                        this.toast(R.string.on_live_can_not_skip_room);
                        return;
                    }
                    AvRoomDataManager v1 = AvRoomDataManager.get();
                    boolean v1 = v1.isOwnerOnMic();
                    if (v1 != 0) {
                        this.toast(R.string.connect_to_anchor_can_not_skip);
                        return;
                    }
                    long v1 = R.string.connect_to_anchor_can_not_skip.getUid();
                    int v3 = R.string.connect_to_anchor_can_not_skip.getLivingRoomType();
                    String v4 = R.string.connect_to_anchor_can_not_skip.getAvatar();
                    p.n(this, v1, v2, v3, v4, 0, 0, 48, 0);
                } else {
                    long v1 = this.getUid();
                    int v3 = this.getLivingRoomType();
                    String v4 = this.getAvatar();
                    p.n(this, v1, v2, v3, v4, 0, 0, 48, 0);
                }
            }
        }
    }

    public static void H1(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0, android.view.View p1) {
        UserInfoActivity.R2(p0, p1);
    }

    public static final void H3(android.content.Context p0, long p1) {
        UserInfoActivity.l.a(p0, p1, p2);
    }

    public static void I1(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        UserInfoActivity.p3(p0);
    }

    private final void I2(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        if (p0 == 0) {
            return;
        }
        String v0 = p0.getCarUrl();
        if (v0 != 0) {
            int v1 = v0.length();
            if (v1 > 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                String v5 = DESUtils.DESAndBase64DecryptByCar(0);
                if (this.k == 0) {
                    t.x("_binding");
                } else {
                }
                List v4 = p0.getCarCustomize();
                SVGAExtKt.loadValueWithDynamic$default("_binding".svgaImageview, v4, v5, 1, 0, 8, 0);
            }
        }
    }

    private final void I3(boolean p0) {
        this.i = p0;
        if (this.k == 0) {
            t.x("_binding");
        }
        if (p0 != 0) {
        } else {
        }
        String v3 = this.getString(R.string.attention);
        0.tvFollow.setText(v3);
        if (this.k == 0) {
            t.x("_binding");
        }
        if (p0 != 0) {
        } else {
        }
        int v4 = a.getColor(this, R.color.color_FFB96A1B);
        0.tvFollow.setTextColor(v4);
        if (p0 != 0) {
            if (this.k == 0) {
                t.x("_binding");
            }
            0.ivFollow.setImageResource(R.mipmap.ic_user_info_attention);
            if (this.k == 0) {
                t.x("_binding");
            } else {
            }
            this.k.ivFollow.clearColorFilter();
        } else {
            if (this.k == 0) {
                t.x("_binding");
            }
            this.k.ivFollow.setImageResource(R.mipmap.ic_user_info_not_attention);
            if (this.k == 0) {
                t.x("_binding");
            } else {
            }
            int v0 = a.getColor(this, R.color.color_FFB96A1B);
            this.k.ivFollow.setColorFilter(v0);
        }
    }

    private final void J2() {
        if (this.k == 0) {
            t.x("_binding");
        }
        d0 v3 = new d0(this);
        0.copyId.setOnClickListener(v3);
        if (this.k == 0) {
            t.x("_binding");
        }
        e0 v3 = new e0(this);
        0.cardLive.setOnClickListener(v3);
        if (this.k == 0) {
            t.x("_binding");
        }
        UserInfoActivity$d v3 = new UserInfoActivity$d(this);
        0.cardFollow.setOnClickListener(v3);
        if (this.k == 0) {
            t.x("_binding");
        }
        f0 v3 = new f0(this);
        0.cardChat.setOnClickListener(v3);
        if (this.k == 0) {
            t.x("_binding");
        }
        g0 v3 = new g0(this);
        0.supporterRankView.setOnClickListener(v3);
        if (this.k == 0) {
            t.x("_binding");
        }
        h0 v3 = new h0(this);
        0.ivSupporterNext.setOnClickListener(v3);
        if (this.k == 0) {
            t.x("_binding");
        }
        i0 v3 = new i0(this);
        0.ivGiftEdit.setOnClickListener(v3);
        if (this.k == 0) {
            t.x("_binding");
        }
        RecyclerView$Adapter v0 = 0.rvWearBadges.getAdapter();
        t.d(v0, "null cannot be cast to non-null type com.chad.library.adapter.base.BaseQuickAdapter<com.tongdaxing.xchat_core.bean.user.WearMedalBean, *>");
        p v3 = new p(this);
        ((BaseQuickAdapter) v0).setOnItemClickListener(v3);
        if (this.k == 0) {
            t.x("_binding");
        } else {
        }
        this.k.coupleView.l(this);
    }

    public static void K1(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0, android.view.View p1) {
        UserInfoActivity.L2(p0, p1);
    }

    public static void L1(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        UserInfoActivity.B2(p0);
    }

    private static final void L2(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.b != 0) {
            long v0 = p0.b.getErbanNo();
            String p1 = String.valueOf(v0, v1);
            f.a(p1);
            p0.toast(R.string.message_view_copy_success);
        }
    }

    public static void M1(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0, android.view.View p1) {
        UserInfoActivity.a3(p0, p1);
    }

    private static final void M2(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.G3();
    }

    public static void N1(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0, android.view.View p1) {
        UserInfoActivity.M2(p0, p1);
    }

    public static void O1(com.kiyo.mobile.ui.me.user.adapter.DressUpWallAdapter p0, com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4) {
        UserInfoActivity.w2(p0, p1, p2, p3, p4);
    }

    public static void P1(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        UserInfoActivity.C3(p0);
    }

    public static final void Q1(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        p0.a2();
    }

    private static final void R2(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        AbstractMvpPresenter p1 = p0.getMvpPresenter();
        AbstractMvpPresenter v0 = p0.getMvpPresenter();
        boolean v0 = ((MinePresenter) v0).S(p0.a, v2);
        ((MinePresenter) p1).P(p0, v0, p0.a, v2);
    }

    public static final long U1(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        return p0.a;
    }

    public static final com.tongdaxing.xchat_core.bean.user.UserInfo V1(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        return p0.b;
    }

    public static final com.tongdaxing.erban.databinding.ActivityUserInfoBinding W1(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        return p0.k;
    }

    private final void Y1(long p0) {
        UserInfoActivity$b v1 = new UserInfoActivity$b(this, p0, p1);
        BottomSheetDialogFragment p0 = CommonSelectPopupDialog.h.b(v1);
        this.j = p0;
        this.showDialogFragment(p0);
    }

    private static final void Y2(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        VideoRankListActivity.h.a(p0, p0.a, v3, p0.a, v5);
    }

    private final void a2() {
        if (this.i != 0) {
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            boolean v0 = ((MinePresenter) v0).S(this.a, v2);
            if (v0 != 0) {
            } else {
            }
            String v0 = this.getString(R.string.ensure_cancel_attention);
            t.e(v0, "getString(...)");
            i v1 = this.getDialogManager();
            UserInfoActivity$c v2 = new UserInfoActivity$c(this);
            v1.x(v0, 1, v2);
        } else {
            if (this.k == 0) {
                t.x("_binding");
            }
            0.cardFollow.setEnabled(0);
            i v0 = this.getDialogManager();
            v0.y();
            IBaseCore v0 = CoreManager.getCore(IPraiseCore.class);
            if (((IPraiseCore) v0) != 0) {
                String v1 = String.valueOf(this.a, v2);
                ((IPraiseCore) v0).praise(v1);
            }
        }
    }

    private static final void a3(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        VideoRankListActivity.h.a(p0, p0.a, v3, p0.a, v5);
    }

    private static final void b3(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        GiftWallStateEditActivity.c.a(p0, 10);
    }

    private static final void c3(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3) {
        t.f(p0, "this$0");
        MedalListActivity.h.a(p0, p0.a, p3);
    }

    private final com.kiyo.mobile.ui.me.user.adapter.DressUpWallAdapter d2() {
        Object v0 = this.f.getValue();
        return ((DressUpWallAdapter) v0);
    }

    private final void e3(com.tongdaxing.xchat_core.bean.user.VipDetailInfo p0) {
        if (p0 == 0) {
            if (this.k == 0) {
                t.x("_binding");
            } else {
            }
            c.o(this.k.vipBg, 0);
        } else {
            String v3 = this.k.vipBg.getVggUrl();
            if (v3 != 0) {
                int v3 = v3.length();
                if (v3 == 0) {
                }
                if (1 != 0) {
                    if (this.k == 0) {
                        t.x("_binding");
                    }
                    String v3 = this.k.vipBg.getVipPic();
                    f.f(this.k.ivNobleFrame, v3);
                } else {
                    if (this.k == 0) {
                        t.x("_binding");
                    }
                    String v3 = this.k.vipBg.getDecryptVggUrl();
                    SVGAExtKt.loadValue(this.k.ivNobleFrame, v3, 1);
                }
                if (this.k == 0) {
                    t.x("_binding");
                }
                c.o(this.k.vipBg, 1);
                int p0 = this.k.vipBg.getVipGrade();
                if (p0 != 1) {
                    if (p0 != 2) {
                        if (p0 != 3) {
                            if (p0 != 4) {
                                if (p0 != 5) {
                                } else {
                                Integer p0 = Integer.valueOf(R.drawable.bg_user_info_vip_5);
                                Integer p0 = Integer.valueOf(R.drawable.bg_user_info_vip_4);
                                Integer p0 = Integer.valueOf(R.drawable.bg_user_info_vip_3);
                                Integer p0 = Integer.valueOf(R.drawable.bg_user_info_vip_2);
                                Integer p0 = Integer.valueOf(R.drawable.bg_user_info_vip_1);
                                }
                                if (p0 != 0) {
                                p0.intValue();
                                if (this.k == 0) {
                                t.x("_binding");
                                } else {
                                }
                                int p0 = p0.intValue();
                                this.k.vipBg.setBackgroundResource(p0);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private final com.kiyo.mobile.ui.me.user.adapter.GiftWallAdapter f2() {
        Object v0 = this.c.getValue();
        return ((GiftWallAdapter) v0);
    }

    private final void f3(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        if (p0 == 0) {
            return;
        }
        VipDetailInfo v0 = p0.getVip();
        this.e3(v0);
        if (this.k == 0) {
            t.x("_binding");
        }
        boolean v3 = p0.isAgent();
        c.o(0.ivAgentFlag, v3);
        if (this.k == 0) {
            t.x("_binding");
        }
        boolean v3 = p0.isGuildManager();
        c.o(0.ivAgencyFlag, v3);
        if (this.k == 0) {
            t.x("_binding");
        }
        0.ivAvatar.setupWearPreviewView(p0);
        if (this.k == 0) {
            t.x("_binding");
        }
        c.i(0.tvNick);
        String v3 = p0.getNick();
        0.tvNick.setText(v3);
        c.n(0.tvNick);
        if (this.k == 0) {
            t.x("_binding");
        }
        0.cardLive.setupUserLiveView(p0);
        if (this.k == 0) {
            t.x("_binding");
        }
        0.levelView.setupLevelLabelsView(p0);
        if (this.k == 0) {
            t.x("_binding");
        }
        0.coupleView.setupCoupleDetailView(p0);
        if (this.k == 0) {
            t.x("_binding");
        }
        long v3 = p0.getFansNum();
        String v3 = String.valueOf(v3, v4);
        0.tvFansNumber.setText(v3);
        if (this.k == 0) {
            t.x("_binding");
        }
        long v3 = p0.getFollowNum();
        String v3 = String.valueOf(v3, v4);
        0.tvFollowNumber.setText(v3);
        if (this.k == 0) {
            t.x("_binding");
        }
        long v3 = p0.getVisitorNum();
        String v3 = String.valueOf(v3, v4);
        0.tvVisitorNumber.setText(v3);
        if (this.k == 0) {
            t.x("_binding");
        }
        Lifecycle v3 = this.getLifecycle();
        t.e(v3, "<get-lifecycle>(...)");
        0.banner.k(p0, v3);
        if (this.k == 0) {
            t.x("_binding");
        }
        long v3 = p0.getErbanNo();
        Long v3 = Long.valueOf(v3, "<get-lifecycle>(...)");
        boolean v4 = p0.isHasPrettyErbanNo();
        int v5 = p0.getNoLevel();
        Integer v5 = Integer.valueOf(v5);
        0.tvIds.h(v3, v4, v5);
        if (this.k == 0) {
            t.x("_binding");
        }
        CountryInfo v3 = p0.getCountryInfo();
        if (v3 != 0) {
            String v3 = v3.getCountryIcon();
        } else {
        }
        f.e(0.ivCountry, 0);
        if (this.k == 0) {
            t.x("_binding");
        }
        String v3 = p0.getUserDesc();
        boolean v3 = StringUtils.isNotEmpty(v3);
        if (v3 != 0) {
            String v3 = p0.getUserDesc();
        } else {
            String v3 = this.getString(R.string.other_signature_text);
        }
        0.tvSignature.setText(v3);
        if (this.k == 0) {
            t.x("_binding");
        } else {
        }
        int v1 = p0.getGender();
        int p0 = p0.getAge();
        this.k.ivGender.k(v1, p0);
    }

    private final com.kiyo.mobile.ui.me.user.adapter.DressUpWallAdapter h2() {
        Object v0 = this.e.getValue();
        return ((DressUpWallAdapter) v0);
    }

    private final void h3(java.util.List p0) {
        if (this.k == 0) {
            t.x("_binding");
        }
        c.n(0.giftWallRecyclerView);
        if (this.k == 0) {
            t.x("_binding");
        } else {
        }
        c.i(this.k.tvGiftWallContentEmpty);
        GiftWallAdapter v0 = this.f2();
        v0.setNewData(p0);
    }

    private final void i3() {
        ArrayList v0 = new ArrayList(4);
        String v2 = this.getString(R.string.report_rule_political);
        w v3 = new w(this);
        a v1 = new a(v2, v3);
        v0.add(v1);
        String v2 = this.getString(R.string.report_rule_vulgar);
        x v3 = new x(this);
        a v1 = new a(v2, v3);
        v0.add(v1);
        String v2 = this.getString(R.string.report_rule_adv);
        y v3 = new y(this);
        a v1 = new a(v2, v3);
        v0.add(v1);
        String v2 = this.getString(R.string.report_rule_attack);
        a0 v3 = new a0(this);
        a v1 = new a(v2, v3);
        v0.add(v1);
        i v1 = this.getDialogManager();
        String v2 = this.getString(R.string.cancel);
        v1.q(v0, v2, 1);
    }

    private final void initiate() {
        if (this.k == 0) {
            t.x("_binding");
        }
        0.svgaImageview.setClearsAfterDetached(1);
        0.svgaImageview.setClearsAfterStop(1);
        0.svgaImageview.setLoops(1);
        if (this.k == 0) {
            t.x("_binding");
        }
        Context v4 = 0.giftWallRecyclerView.getContext();
        UserInfoActivity$initiate$2$1 v5 = new UserInfoActivity$initiate$2$1(v4);
        0.giftWallRecyclerView.setLayoutManager(v5);
        0.giftWallRecyclerView.setNestedScrollingEnabled(0);
        GiftWallAdapter v5 = this.f2();
        0.giftWallRecyclerView.setAdapter(v5);
        0.giftWallRecyclerView.setHasFixedSize(1);
        if (this.k == 0) {
            t.x("_binding");
        }
        Context v5 = 0.medalWallRecyclerView.getContext();
        UserInfoActivity$initiate$3$1 v6 = new UserInfoActivity$initiate$3$1(v5);
        0.medalWallRecyclerView.setLayoutManager(v6);
        0.medalWallRecyclerView.setNestedScrollingEnabled(0);
        MedalWallAdapter v5 = this.l2();
        o v6 = new o(this, v5);
        v5.setOnItemClickListener(v6);
        0.medalWallRecyclerView.setAdapter(v5);
        0.medalWallRecyclerView.setHasFixedSize(1);
        Context v6 = 0.medalWallRecyclerView.getContext();
        Resources v6 = v6.getResources();
        float v8 = v6.getDimension(R.dimen.dp_78);
        Context v6 = 0.medalWallRecyclerView.getContext();
        Resources v6 = v6.getResources();
        float v9 = v6.getDimension(R.dimen.dp_10);
        new a().<init>(v8, v9, 0, 0, 0, 28, 0);
        0.medalWallRecyclerView.addItemDecoration(new a());
        if (this.k == 0) {
            t.x("_binding");
        }
        Context v5 = 0.headwearWallRecyclerView.getContext();
        UserInfoActivity$initiate$4$1 v6 = new UserInfoActivity$initiate$4$1(v5);
        0.headwearWallRecyclerView.setLayoutManager(v6);
        0.headwearWallRecyclerView.setNestedScrollingEnabled(0);
        DressUpWallAdapter v5 = this.h2();
        z v6 = new z(this, v5);
        v5.setOnItemClickListener(v6);
        0.headwearWallRecyclerView.setAdapter(v5);
        0.headwearWallRecyclerView.setHasFixedSize(1);
        if (this.k == 0) {
            t.x("_binding");
        }
        Context v5 = 0.carWallRecyclerView.getContext();
        UserInfoActivity$initiate$5$1 v6 = new UserInfoActivity$initiate$5$1(v5);
        0.carWallRecyclerView.setLayoutManager(v6);
        0.carWallRecyclerView.setNestedScrollingEnabled(0);
        DressUpWallAdapter v5 = this.d2();
        b0 v6 = new b0(v5, this);
        v5.setOnItemClickListener(v6);
        0.carWallRecyclerView.setAdapter(v5);
        0.carWallRecyclerView.setHasFixedSize(1);
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        boolean v0 = ((MinePresenter) v0).isMyself(this.a, v6);
        if (this.k == 0) {
            t.x("_binding");
        }
        if (v0 != 0) {
        } else {
        }
        0.toolbar.setRightBtnImage(R.mipmap.ic_user_more);
        if (this.k == 0) {
            t.x("_binding");
        }
        c0 v6 = new c0(this);
        0.toolbar.setOnRightImgBtnClickListener(v6);
        if (this.k == 0) {
            t.x("_binding");
        }
        this.back(0.toolbar);
        if (this.k == 0) {
            t.x("_binding");
        }
        if (v0 != 0) {
        } else {
        }
        0.groupBtnContainer.setVisibility(0);
        if (v0 == 0) {
            AbstractMvpPresenter v5 = this.getMvpPresenter();
            String v6 = String.valueOf(this.a, new a());
            ((MinePresenter) v5).r(v6);
            IBaseCore v5 = CoreManager.getCore(IPraiseCore.class);
            if (((IPraiseCore) v5) != 0) {
                String v6 = String.valueOf(this.a, new a());
                ((IPraiseCore) v5).isPraised(v6);
            }
        }
        AbstractMvpPresenter v5 = this.getMvpPresenter();
        ((MinePresenter) v5).X(this.a, new a(), v0);
        AbstractMvpPresenter v5 = this.getMvpPresenter();
        String v6 = String.valueOf(this.a, new a());
        ((MinePresenter) v5).M(v6);
        AbstractMvpPresenter v5 = this.getMvpPresenter();
        ((MinePresenter) v5).O(this.a, new a());
        AbstractMvpPresenter v5 = this.getMvpPresenter();
        ((MinePresenter) v5).G(this.a, new a());
        AbstractMvpPresenter v5 = this.getMvpPresenter();
        String v6 = String.valueOf(this.a, new a());
        ((MinePresenter) v5).E(0, v6);
        AbstractMvpPresenter v4 = this.getMvpPresenter();
        String v5 = String.valueOf(this.a, v6);
        ((MinePresenter) v4).E(1, v5);
        this.k2();
        if (this.k == 0) {
            t.x("_binding");
        }
        c.o(0.ivGiftEdit, v0);
        if (this.k == 0) {
            t.x("_binding");
        } else {
        }
        UserInfoActivity$initiate$7 v2 = new UserInfoActivity$initiate$7(v0, this);
        c.l(this.k.viewGuild, v2);
    }

    private static final void k3(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        t.f(p0, "this$0");
        AbstractMvpPresenter v0 = p0.getMvpPresenter();
        ((MinePresenter) v0).y(1, p0.a, v3, 1);
    }

    public static void l1(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        UserInfoActivity.k3(p0);
    }

    private final com.kiyo.mobile.ui.me.user.adapter.MedalWallAdapter l2() {
        Object v0 = this.d.getValue();
        return ((MedalWallAdapter) v0);
    }

    private static final void m3(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        t.f(p0, "this$0");
        AbstractMvpPresenter v0 = p0.getMvpPresenter();
        ((MinePresenter) v0).y(1, p0.a, v2, 2);
    }

    public static void n1(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0, com.kiyo.mobile.ui.me.user.adapter.MedalWallAdapter p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4) {
        UserInfoActivity.D2(p0, p1, p2, p3, p4);
    }

    private final void n2() {
        if (this.k == 0) {
            t.x("_binding");
        }
        c.n(0.tvGiftWallContentEmpty);
        if (this.k == 0) {
            t.x("_binding");
        } else {
        }
        c.i(this.k.giftWallRecyclerView);
        GiftWallAdapter v0 = this.f2();
        List v0 = v0.getData();
        v0.clear();
    }

    public static void o1(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0, android.view.View p1) {
        UserInfoActivity.b3(p0, p1);
    }

    private static final void o3(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        t.f(p0, "this$0");
        AbstractMvpPresenter v0 = p0.getMvpPresenter();
        ((MinePresenter) v0).y(1, p0.a, v2, 3);
    }

    public static void p1(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0, com.kiyo.mobile.ui.me.user.adapter.DressUpWallAdapter p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4) {
        UserInfoActivity.E2(p0, p1, p2, p3, p4);
    }

    private static final void p3(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        t.f(p0, "this$0");
        AbstractMvpPresenter v0 = p0.getMvpPresenter();
        ((MinePresenter) v0).y(1, p0.a, v2, 4);
    }

    public static void q1(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        UserInfoActivity.v3(p0);
    }

    private final void q3(java.util.List p0) {
        if (this.k == 0) {
            t.x("_binding");
        }
        c.n(0.medalWallRecyclerView);
        if (this.k == 0) {
            t.x("_binding");
        } else {
        }
        c.i(this.k.tvMedalWallContentEmpty);
        MedalWallAdapter v0 = this.l2();
        v0.setNewData(p0);
    }

    public static void r1(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0, android.view.View p1) {
        UserInfoActivity.Y2(p0, p1);
    }

    public static void s1(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        UserInfoActivity.o3(p0);
    }

    public static void t1(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3) {
        UserInfoActivity.c3(p0, p1, p2, p3);
    }

    private final void t3() {
        if (this.g != 0) {
        } else {
        }
        String v0 = this.getString(R.string.black_people);
        t.e(v0, "getString(...)");
        ArrayList v1 = new ArrayList(2);
        q v3 = new q(this);
        a v2 = new a(v0, v3);
        v1.add(v2);
        String v2 = this.getString(R.string.dialog_user_info_report_text);
        r v3 = new r(this);
        a v0 = new a(v2, v3);
        v1.add(v0);
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        boolean v0 = ((MinePresenter) v0).isOuterTube();
        if (v0 != 0) {
            String v0 = this.getString(R.string.official_reset_nick);
            String v2 = this.getString(R.string.official_reset_nick_tip);
            s v3 = new s(this);
            a v0 = ButtonItemFactory.w(this, v0, v2, v3);
            v1.add(v0);
            String v0 = this.getString(R.string.official_reset_avater);
            String v2 = this.getString(R.string.official_reset_avater_tip);
            t v3 = new t(this);
            a v0 = ButtonItemFactory.w(this, v0, v2, v3);
            v1.add(v0);
            String v0 = this.getString(R.string.official_reset_user_desc);
            String v2 = this.getString(R.string.official_reset_user_desc_tip);
            u v3 = new u(this);
            a v0 = ButtonItemFactory.w(this, v0, v2, v3);
            v1.add(v0);
            String v2 = this.getString(R.string.user_block);
            v v3 = new v(this);
            a v0 = new a(v2, v3);
            v1.add(v0);
        }
        i v0 = this.getDialogManager();
        String v2 = this.getString(R.string.cancel);
        v0.q(v1, v2, 1);
    }

    public static void u1(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        UserInfoActivity.A3(p0);
    }

    private final void v2() {
        if (this.k == 0) {
            t.x("_binding");
        }
        c.n(0.tvMedalWallContentEmpty);
        if (this.k == 0) {
            t.x("_binding");
        } else {
        }
        c.i(this.k.medalWallRecyclerView);
        MedalWallAdapter v0 = this.l2();
        List v0 = v0.getData();
        v0.clear();
    }

    private static final void v3(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        t.f(p0, "this$0");
        if (p0.g != 0) {
            AbstractMvpPresenter v0 = p0.getMvpPresenter();
            String p0 = String.valueOf(p0.a, v2);
            ((MinePresenter) v0).W(p0);
        } else {
            AbstractMvpPresenter v0 = p0.getMvpPresenter();
            String p0 = String.valueOf(p0.a, v2);
            ((MinePresenter) v0).n(p0, 1);
        }
    }

    public static void w1(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        UserInfoActivity.z3(p0);
    }

    private static final void w2(com.kiyo.mobile.ui.me.user.adapter.DressUpWallAdapter p0, com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4) {
        t.f(p0, "$this_apply");
        t.f(p1, "this$0");
        List p2 = p0.getData();
        Object p2 = p2.get(p4);
        String p2 = ((DressUpInfo) p2).getVggUrl();
        if (p2 != 0) {
            int p3 = p2.length();
            if (p3 > 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                String v3 = DESUtils.DESAndBase64DecryptByCar(0);
                if (p1.k == 0) {
                    t.x("_binding");
                } else {
                }
                List p0 = p0.getData();
                Object p0 = p0.get(p4);
                List v2 = ((DressUpInfo) p0).getCarCustomize();
                SVGAExtKt.loadValueWithDynamic$default("_binding".svgaImageview, v2, v3, 1, 0, 8, 0);
            }
        }
    }

    private static final void w3(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        t.f(p0, "this$0");
        p0.i3();
    }

    private static final void z3(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        t.f(p0, "this$0");
        AbstractMvpPresenter v0 = p0.getMvpPresenter();
        ((MinePresenter) v0).U(p0.a, v2, 2);
    }

    public void A1(com.tongdaxing.xchat_core.bean.couple.CoupleInfo p0, int p1) {
        b.i(this, p0, p1);
    }

    public void A2(com.tongdaxing.xchat_core.bean.user.LaborInfo p0) {
        if (this.k == 0) {
            t.x("_binding");
        }
        AbstractMvpPresenter v1 = this.getMvpPresenter();
        boolean v1 = ((MinePresenter) v1).isMyself(this.a, v3);
        0.viewGuild.k(p0, v1);
    }

    public void B3(java.util.List p0) {
        if (((Collection) p0) != 0) {
            boolean v0 = ((Collection) p0).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                this.n2();
                return;
            }
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            boolean v0 = ((MinePresenter) v0).isMyself(this.a, v3);
            if (v0 == 0) {
                GiftWallInfo v0 = new GiftWallInfo(1);
                p0.add(v0);
            }
            this.h3(p0);
        }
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
        DressUpWallAdapter v0 = this.d2();
        v0.setNewData(p0);
        if (p0 != 0) {
            boolean v2 = ((Collection) p0).isEmpty();
            if ((v2 ^ 1) != 0) {
            } else {
            }
            if (0 != 0) {
                if (this.k == 0) {
                    t.x("_binding");
                }
                c.n(0.gCar);
                DressUpWallAdapter v2 = this.d2();
                v2.setNewData(p0);
            } else {
            }
            if (0 == 0) {
                if (this.k == 0) {
                    t.x("_binding");
                } else {
                }
                c.i(this.k.gCar);
                DressUpWallAdapter p0 = this.d2();
                List p0 = p0.getData();
                p0.clear();
            }
        }
    }

    public void O2(int p0) {
        b.a(this, p0);
    }

    public void P2(java.util.List p0) {
        b.m(this, p0);
    }

    public void Q(com.tongdaxing.xchat_core.bean.couple.CoupleInfo p0) {
        t.f(p0, "coupleInfo");
        if (this.b != 0) {
            long v2 = this.b.getCpUid();
            long v4 = p0.requireValidUid();
            if (Double.compare(v2, v4) == 0) {
            }
        }
        if (1 != 0) {
            IBaseCore p0 = CoreManager.getCore(IUserCore.class);
            ((IUserCore) p0).requestUserInfo(this.a, 1);
        }
    }

    public void R(boolean p0) {
        b.z(this, p0);
    }

    public void R0(com.tongdaxing.xchat_core.bean.home.CountryInfo p0) {
        b.l(this, p0);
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

    public void X1(String p0) {
        b.d(this, p0);
    }

    public boolean blackStatusBar() {
        return 0;
    }

    public void c2(java.util.List p0) {
        b.w(this, p0);
    }

    public void g3(String p0) {
        b.f(this, p0);
    }

    public void h() {
        if (this.j != 0) {
            boolean v1 = this.j.isAdded();
            if (v1 != 0) {
            } else {
            }
            if (0 != 0) {
                0.dismissAllowingStateLoss();
            }
        }
    }

    public void j1(com.tongdaxing.xchat_core.bean.user.UserInfo p0, boolean p1) {
        b.I(this, p0, p1);
    }

    public final void k2() {
        if (this.b != 0) {
            boolean v2 = this.b.isGuildManager();
            if (v2 != 0) {
            } else {
            }
            if (0 != 0) {
                AbstractMvpPresenter v0 = this.getMvpPresenter();
                ((MinePresenter) v0).I(this.a, v2);
            }
        }
        if (v.a == 0) {
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            ((MinePresenter) v0).H(this.a, v2);
        }
    }

    public void l(java.util.List p0) {
        b.t(this, p0);
    }

    protected void onActivityResult(int p0, int p1, android.content.Intent p2) {
        if (p0 == 10) {
            if (p1 == -1) {
                AbstractMvpPresenter v0 = this.getMvpPresenter();
                AbstractMvpPresenter v1 = this.getMvpPresenter();
                long v1 = ((MinePresenter) v1).getCurrentUserId();
                ((MinePresenter) v0).X(v1, v2, 1);
            }
        }
        this.onActivityResult(p0, p1, p2);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/praise/IPraiseClient;")
    public final void onCanceledPraise(String p0, boolean p1) {
        t.f(p0, "likedUid");
        if (this.k == 0) {
            t.x("_binding");
        }
        0.cardFollow.setEnabled(1);
        i v0 = this.getDialogManager();
        v0.e();
        if (p1 != 0) {
            String p1 = this.getString(R.string.cancel_attention_success);
            this.toast(p1);
        }
        String p1 = String.valueOf(this.a, v3);
        boolean p1 = t.a(p0, p1);
        if (p1 != 0) {
        } else {
        }
        if (0 != 0) {
            this.I3(0);
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/praise/IPraiseClient;")
    public final void onCanceledPraiseFaith(String p0, String p1) {
        t.f(p1, "cancelUid");
        if (this.k == 0) {
            t.x("_binding");
        }
        0.cardFollow.setEnabled(1);
        i p1 = this.getDialogManager();
        p1.e();
        this.toast(p0);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        LayoutInflater p0 = this.getLayoutInflater();
        ActivityUserInfoBinding p0 = ActivityUserInfoBinding.inflate(p0);
        t.c(p0);
        this.k = p0;
        View p0 = p0.getRoot();
        this.setContentView(p0);
        Intent p0 = this.getIntent();
        long v0 = p0.getLongExtra("USER_ID", 0, v2);
        this.a = v0;
        IBaseCore p0 = CoreManager.getCore(IUserCore.class);
        if (((IUserCore) p0) != 0) {
            UserInfo p0 = ((IUserCore) p0).getCacheUserInfoByUid(this.a, 0, 1);
        } else {
        }
        this.b = 0;
        this.initiate();
        this.f3(this.b);
        this.I2(this.b);
        this.J2();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/IUserClient;")
    public final void onCurrentUserInfoUpdate(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        if (p0 != 0) {
            long v0 = p0.getUid();
            if (Double.compare(v0, this.a) == 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                this.b = 0;
                this.k2();
                this.f3(0);
            }
        }
    }

    protected void onDestroy() {
        this.onDestroy();
        if (this.k == 0) {
            t.x("_binding");
        }
        SVGAExtKt.loadValue(0.ivNobleFrame, 0, 0);
        if (this.k == 0) {
            t.x("_binding");
        }
        0.rvWearBadges.setupGiftBadgeView(0);
        if (this.k == 0) {
            t.x("_binding");
        }
        0.svgaImageview.k();
        0.svgaImageview.B();
        0.svgaImageview.clearAnimation();
        0.svgaImageview.setVideoItem(0);
    }

    public void onFilterSmsSuccess(com.tongdaxing.xchat_core.auth.SmsFilterInfo p0) {
        b.j(this, p0);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/praise/IPraiseClient;")
    public final void onIsLiked(boolean p0, String p1) {
        t.f(p1, "uid");
        String v0 = String.valueOf(this.a, v1);
        boolean v0 = k.s(p1, v0, 0);
        if (v0 != 0) {
        } else {
        }
        if (0 != 0) {
            this.I3(p0);
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/praise/IPraiseClient;")
    public final void onPraise(String p0) {
        t.f(p0, "likedUid");
        if (this.k == 0) {
            t.x("_binding");
        }
        0.cardFollow.setEnabled(1);
        i v0 = this.getDialogManager();
        v0.e();
        String v0 = String.valueOf(this.a, v4);
        boolean v0 = t.a(p0, v0);
        if (v0 != 0) {
        } else {
        }
        if (0 != 0) {
            if (this.h != 0) {
                String p0 = this.getString(R.string.attention_success_tip);
                this.toast(p0);
            }
            this.I3(1);
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/praise/IPraiseClient;")
    public final void onPraiseFaith(String p0, String p1) {
        t.f(p1, "praiseUid");
        if (this.k == 0) {
            t.x("_binding");
        }
        0.cardFollow.setEnabled(1);
        i p1 = this.getDialogManager();
        p1.e();
        this.toast(p0);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/IUserClient;")
    public final void onRequestUserInfo(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        if (p0 != 0) {
            long v0 = p0.getUid();
            if (Double.compare(v0, this.a) == 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                this.b = 0;
                this.k2();
                this.f3(0);
                this.I2(0);
            }
        }
    }

    protected void onResume() {
        this.onResume();
        this.h = 1;
    }

    protected void onStop() {
        this.onStop();
        this.h = 0;
    }

    public void q() {
        if (this.b != 0) {
            AbstractMvpPresenter v1 = this.getMvpPresenter();
            boolean v1 = ((MinePresenter) v1).isMyself(this.a, v3);
            if (v1 != 0) {
                String v0 = this.b.getCpAvatar();
                boolean v0 = StringUtils.isNotEmpty(v0);
                if (v0 != 0) {
                    CoupleListDialog v0 = CoupleListDialog.n.a();
                    v0.u4(this);
                    this.showDialogFragment(v0);
                } else {
                    BecomeCoupleDialog v0 = BecomeCoupleDialog.d.a();
                    this.showDialogFragment(v0);
                    AbstractMvpPresenter v1 = this.getMvpPresenter();
                    long v2 = v0.getCpUid();
                    boolean v1 = ((MinePresenter) v1).isMyself(v2, v3);
                    if (v1 != 0) {
                        this.finish();
                    } else {
                        long v2 = v0.getCpUid();
                        UserInfoActivity.l.a(this, v2, v3);
                    }
                }
                if (0 == 0) {
                    LogUtil.d(this.TAG, "onCoupleClickListener -- userInfo is null.");
                }
            }
        }
    }

    public void q0(com.tongdaxing.xchat_core.bean.user.LaborUnionInfo p0) {
        b.r(this, p0);
    }

    public void q2(java.util.List p0) {
        if (((Collection) p0) != 0) {
            boolean v0 = ((Collection) p0).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                this.v2();
                return;
            }
            this.q3(p0);
        }
    }

    public void r3(com.tongdaxing.xchat_core.bean.user.MedalDetailInfo p0) {
        b.s(this, p0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    public void t(java.util.List p0) {
        b.u(this, p0);
    }

    public void t0(java.util.List p0) {
        t.f(p0, "datas");
        boolean v0 = ((Collection) p0).isEmpty();
        if ((v0 ^ 1) != 0) {
            int v0 = p0.size();
            if (v0 > 5) {
                List p0 = p0.subList(0, 5);
            }
        }
        if (this.k == 0) {
            t.x("_binding");
        }
        0.rvWearBadges.setupGiftBadgeView(p0);
    }

    public void v1(java.util.List p0) {
        b.p(this, p0);
        if (p0 != 0) {
            boolean v2 = ((Collection) p0).isEmpty();
            if ((v2 ^ 1) != 0) {
            } else {
            }
            if (0 != 0) {
                if (this.k == 0) {
                    t.x("_binding");
                }
                c.n(0.gHeadwear);
                DressUpWallAdapter v2 = this.h2();
                v2.setNewData(p0);
            } else {
            }
            if (0 == 0) {
                if (this.k == 0) {
                    t.x("_binding");
                } else {
                }
                c.i(this.k.gHeadwear);
                DressUpWallAdapter p0 = this.h2();
                List p0 = p0.getData();
                p0.clear();
            }
        }
    }

    public void w0() {
        b.h(this);
    }

    public void x1() {
        IBaseCore v0 = CoreManager.getCore(IUserCore.class);
        ((IUserCore) v0).requestUserInfo(this.a, v2);
    }

    public void x3(boolean p0, boolean p1, boolean p2) {
        this.g = p1;
    }

    public void y(java.util.List p0) {
        if (((Collection) p0) != 0) {
            boolean v0 = ((Collection) p0).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                if (this.k == 0) {
                    t.x("_binding");
                }
                c.o(0.supporterRankView, 0);
                if (this.k == 0) {
                    t.x("_binding");
                } else {
                }
                c.o(this.k.tvSupporterWallContentEmpty, 1);
            } else {
                if (this.k == 0) {
                    t.x("_binding");
                }
                this.k.supporterRankView.setData(this.k.tvSupporterWallContentEmpty);
                if (this.k == 0) {
                    t.x("_binding");
                } else {
                }
                c.o(this.k.tvSupporterWallContentEmpty, 0);
            }
        }
    }

    public void y2(String p0) {
        b.y(this, p0);
    }

    // === Inner / Anonymous Class: UserInfoActivity$a ===
    // Source file: SourceFile
    public final class UserInfoActivity$a {
        private UserInfoActivity$a() {
            super();
        }

        public UserInfoActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0, long p1) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, UserInfoActivity.class);
            v0.putExtra("USER_ID", p1, p2);
            p0.startActivity(v0);
        }

    }

    // === Inner / Anonymous Class: UserInfoActivity$b ===
    // Source file: SourceFile
    public final class UserInfoActivity$b implements com.tongdaxing.erban.libcommon.widget.dialog.CommonSelectPopupDialog$a {
        final com.kiyo.mobile.ui.me.user.activity.UserInfoActivity a;
        final long b;

        UserInfoActivity$b(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0, long p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public void a(com.google.android.material.bottomsheet.BottomSheetDialogFragment p0, String p1) {
            t.f(p0, "dialog");
            t.f(p1, "reason");
            i p0 = this.a.getDialogManager();
            p0.y();
            AbstractMvpPresenter p0 = this.a.getMvpPresenter();
            ((MinePresenter) p0).q(this.b, v1, p1);
        }

    }

    // === Inner / Anonymous Class: UserInfoActivity$c ===
    // Source file: SourceFile
    public final class UserInfoActivity$c implements com.tongdaxing.erban.libcommon.widget.dialog.i$c {
        final com.kiyo.mobile.ui.me.user.activity.UserInfoActivity a;

        UserInfoActivity$c(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
            this.a = p0;
            super();
        }

        public void a() {
            i v0 = this.a.getDialogManager();
            v0.e();
            ActivityUserInfoBinding v0 = UserInfoActivity.W1(this.a);
            if (v0 == 0) {
                t.x("_binding");
            }
            0.cardFollow.setEnabled(0);
            i v0 = this.a.getDialogManager();
            v0.y();
            IBaseCore v0 = CoreManager.getCore(IPraiseCore.class);
            if (((IPraiseCore) v0) != 0) {
                long v1 = UserInfoActivity.U1(this.a);
                String v1 = String.valueOf(v1, v2);
                ((IPraiseCore) v0).cancelPraise(v1, 1);
            }
        }

        public void onCancel() {
            ActivityUserInfoBinding v0 = UserInfoActivity.W1(this.a);
            if (v0 == 0) {
                t.x("_binding");
            }
            0.cardFollow.setEnabled(1);
            i v0 = this.a.getDialogManager();
            v0.e();
        }

    }

    // === Inner / Anonymous Class: UserInfoActivity$d ===
    // Source file: SourceFile
    public final class UserInfoActivity$d extends j9.c {
        final com.kiyo.mobile.ui.me.user.activity.UserInfoActivity a;

        UserInfoActivity$d(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            UserInfoActivity.Q1(this.a);
        }

    }

    // === Inner / Anonymous Class: UserInfoActivity$initiate$2$1 ===
    // Source file: SourceFile
    public final class UserInfoActivity$initiate$2$1 extends com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager {
        UserInfoActivity$initiate$2$1(android.content.Context p0) {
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

    // === Inner / Anonymous Class: UserInfoActivity$initiate$3$1 ===
    // Source file: SourceFile
    public final class UserInfoActivity$initiate$3$1 extends com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager {
        UserInfoActivity$initiate$3$1(android.content.Context p0) {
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

    // === Inner / Anonymous Class: UserInfoActivity$initiate$4$1 ===
    // Source file: SourceFile
    public final class UserInfoActivity$initiate$4$1 extends com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager {
        UserInfoActivity$initiate$4$1(android.content.Context p0) {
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

    // === Inner / Anonymous Class: UserInfoActivity$initiate$5$1 ===
    // Source file: SourceFile
    public final class UserInfoActivity$initiate$5$1 extends com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager {
        UserInfoActivity$initiate$5$1(android.content.Context p0) {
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
