package com.kiyo.mobile.ui.me.wallet.fragment;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.f;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.room.avroom.other.p;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.me.adapter.MineAdapter;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity;
import com.kiyo.mobile.ui.me.shopping.activity.DressUpMallActivity;
import com.kiyo.mobile.ui.me.user.activity.MedalListActivity;
import com.kiyo.mobile.ui.me.user.activity.UserInvitationActivity;
import com.kiyo.mobile.ui.me.user.activity.WatchLiveListActivity;
import com.kiyo.mobile.ui.me.user.widget.LevelLabelsView;
import com.kiyo.mobile.ui.message.activity.AttentionListActivity;
import com.kiyo.mobile.ui.message.activity.BlackListActivity;
import com.kiyo.mobile.ui.message.activity.FansListActivity;
import com.kiyo.mobile.ui.message.activity.FriendsListActivity;
import com.kiyo.mobile.ui.wallet.activity.WalletActivity;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.ui.widget.PrettyIDView;
import com.kiyo.mobile.ui.widget.WearPreviewView;
import com.kiyo.mobile.utils.j;
import com.tongdaxing.erban.databinding.FragmentMeMainBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.user.LaborUnionInfo;
import com.tongdaxing.xchat_core.bean.user.MeInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import e9.b;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import q7.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpFragment<Lq7/c;Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;>;Lq7/c;Landroid/view/View$OnClickListener;
@b("Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;")
public final class MineFragment extends com.kiyo.mobile.base.fragment.BaseMvpFragment implements q7.c, android.view.View$OnClickListener {
    public static final com.kiyo.mobile.ui.me.wallet.fragment.MineFragment$a e;
    private com.tongdaxing.erban.databinding.FragmentMeMainBinding a;
    private final kotlin.f b;
    private final kotlin.f c;
    private com.tongdaxing.xchat_core.bean.user.UserInfo d;

    static {
        MineFragment$a v0 = new MineFragment$a(0);
        MineFragment.e = v0;
    }

    public MineFragment() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, MineFragment$mineOneAdapter$2.INSTANCE);
        this.b = v0;
        f v0 = g.a(LazyThreadSafetyMode.NONE, MineFragment$mineTwoAdapter$2.INSTANCE);
        this.c = v0;
    }

    public static void P3(com.kiyo.mobile.ui.me.wallet.fragment.MineFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3) {
        MineFragment.U3(p0, p1, p2, p3);
    }

    public static void Q3(com.kiyo.mobile.ui.me.wallet.fragment.MineFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3) {
        MineFragment.V3(p0, p1, p2, p3);
    }

    private final com.kiyo.mobile.ui.me.adapter.MineAdapter S3() {
        Object v0 = this.b.getValue();
        return ((MineAdapter) v0);
    }

    private final com.kiyo.mobile.ui.me.adapter.MineAdapter T3() {
        Object v0 = this.c.getValue();
        return ((MineAdapter) v0);
    }

    private static final void U3(com.kiyo.mobile.ui.me.wallet.fragment.MineFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3) {
        t.f(p0, "this$0");
        MineAdapter p1 = p0.T3();
        List p1 = p1.getData();
        t.c(p1);
        boolean p2 = ((Collection) p1).isEmpty();
        if ((p2 ^ 1) != 0) {
            if (p3 >= 0) {
                int p2 = p1.size();
                if (p3 < p2) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p1 = 0.get(p3);
                    if (((MeInfo) p1) != 0) {
                        p0.W3(((MeInfo) p1));
                    }
                }
            }
        }
    }

    private static final void V3(com.kiyo.mobile.ui.me.wallet.fragment.MineFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3) {
        t.f(p0, "this$0");
        MineAdapter p1 = p0.S3();
        List p1 = p1.getData();
        t.c(p1);
        boolean p2 = ((Collection) p1).isEmpty();
        if ((p2 ^ 1) != 0) {
            if (p3 >= 0) {
                int p2 = p1.size();
                if (p3 < p2) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p1 = 0.get(p3);
                    if (((MeInfo) p1) != 0) {
                        p0.W3(((MeInfo) p1));
                    }
                }
            }
        }
    }

    private final void W3(com.tongdaxing.xchat_core.bean.user.MeInfo p0) {
        int v0 = p0.getItemType();
        switch (v0) {
            case 4: /* branch -> @0x9d */ break;
            case 5: /* branch -> @0x9 */ break;
            case 6: /* branch -> @0x90 */ break;
            case 7: /* branch -> @0x9 */ break;
            case 8: /* branch -> @0x88 */ break;
            case 9: /* branch -> @0x73 */ break;
            case 10: /* branch -> @0x9 */ break;
            case 11: /* branch -> @0x9 */ break;
            case 12: /* branch -> @0x65 */ break;
            case 13: /* branch -> @0x58 */ break;
            case 14: /* branch -> @0x4d */ break;
            case 15: /* branch -> @0x9 */ break;
            case 16: /* branch -> @0x47 */ break;
            case 17: /* branch -> @0x41 */ break;
            case 18: /* branch -> @0x32 */ break;
            case 19: /* branch -> @0x17 */ break;
            case 20: /* branch -> @0xb */ break;
        }
        t.e(this.mContext, "mContext");
        DressUpMallActivity.g.a(this.mContext);
        t.e(this.mContext, "mContext");
        AbstractMvpPresenter p0 = this.getMvpPresenter();
        long v3 = ((MinePresenter) p0).getCurrentUserId();
        p.n(this.mContext, v3, v4, 3, 0, 0, 0, 56, 0);
        Context v0 = this.requireContext();
        Intent p0 = new Intent(v0, UserInvitationActivity.class);
        this.startActivity(p0);
        BlackListActivity.k2(this.mContext);
        j.b(this.mContext);
        t.e(this.mContext, UserInvitationActivity.class);
        WatchLiveListActivity.h.a(this.mContext);
        t.e(this.mContext, UserInvitationActivity.class);
        CommonWebViewActivity.x.b(this.mContext, BaseUrl.VIP_PRIVILEGE);
        t.e(this.mContext, BaseUrl.VIP_PRIVILEGE);
        CommonWebViewActivity.x.a(this.mContext, 2, BaseUrl.MY_LEVEL);
        t.e(this.mContext, 2);
        AbstractMvpPresenter v1 = this.getMvpPresenter();
        long v1 = ((MinePresenter) v1).getCurrentUserId();
        MedalListActivity.h.a(this.mContext, v1, BaseUrl.MY_LEVEL);
        UserInfo p0 = MedalListActivity.h.getUserInfo();
        this.R3(p0);
        t.e(this.mContext, v1);
        CommonWebViewActivity.x.b(this.mContext, BaseUrl.ANCHOR_RECORD);
        t.e(this.mContext, BaseUrl.ANCHOR_RECORD);
        FeedbackActivity.b.a(this.mContext);
        return;
    }

    private final void X3() {
        if (this.d != 0) {
            if (this.a == 0) {
                t.x("_binding");
            }
            0.ivAvatar.setupWearPreviewView(this.d);
            if (this.a == 0) {
                t.x("_binding");
            }
            String v4 = this.d.getNick();
            0.tvNickName.setText(v4);
            if (this.a == 0) {
                t.x("_binding");
            }
            0.levelView.setupLevelLabelsView(this.d);
            if (this.a == 0) {
                t.x("_binding");
            }
            long v4 = this.d.getErbanNo();
            Long v4 = Long.valueOf(v4, v5);
            boolean v5 = this.d.isHasPrettyErbanNo();
            int v6 = this.d.getNoLevel();
            Integer v6 = Integer.valueOf(v6);
            0.tvId.h(v4, v5, v6);
            if (this.a == 0) {
                t.x("_binding");
            }
            long v4 = this.d.getFriendNum();
            String v4 = String.valueOf(v4, v5);
            0.tvFriendsNum.setText(v4);
            if (this.a == 0) {
                t.x("_binding");
            }
            long v4 = this.d.getFollowNum();
            String v4 = String.valueOf(v4, v5);
            0.tvAttentionsNum.setText(v4);
            if (this.a == 0) {
                t.x("_binding");
            } else {
            }
            long v2 = this.d.getFansNum();
            String v0 = String.valueOf(v2, "_binding");
            this.a.tvFansNum.setText(v0);
        }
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

    public final void R3(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        if (p0 == 0) {
            return;
        }
        boolean v0 = p0.isGuildManager();
        if (v0 != 0) {
            t.e(this.mContext, "mContext");
            CommonWebViewActivity.x.b(this.mContext, BaseUrl.AGENCY_CENTER);
        } else {
            boolean p0 = CommonWebViewActivity.x.isAnchor();
            if (p0 != 0) {
                t.e(this.mContext, BaseUrl.AGENCY_CENTER);
                CommonWebViewActivity.x.b(this.mContext, BaseUrl.ANCHOR_AUTHENTICATION);
            } else {
                t.e(this.mContext, BaseUrl.ANCHOR_AUTHENTICATION);
                CommonWebViewActivity.x.b(this.mContext, BaseUrl.AGENCY_LIST);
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
        b.H(this, p0, p1);
    }

    public void X1(String p0) {
        b.d(this, p0);
    }

    public void c2(java.util.List p0) {
        b.w(this, p0);
    }

    public android.view.View createRootView(android.view.LayoutInflater p0, android.view.ViewGroup p1) {
        t.f(p0, "inflater");
        FragmentMeMainBinding p0 = FragmentMeMainBinding.inflate(p0, p1, 0);
        t.c(p0);
        this.a = p0;
        View p0 = p0.getRoot();
        t.e(p0, "getRoot(...)");
        return p0;
    }

    public void g3(String p0) {
        b.f(this, p0);
    }

    public int getRootLayoutId() {
        return R.layout.fragment_me_main;
    }

    public void h() {
        b.e(this);
    }

    public void initiate() {
        if (this.a == 0) {
            t.x("_binding");
        }
        Context v3 = 0.rvList1.getContext();
        MineFragment$initiate$1$1 v4 = new MineFragment$initiate$1$1(v3);
        0.rvList1.setLayoutManager(v4);
        0.rvList1.setNestedScrollingEnabled(0);
        MineAdapter v4 = this.S3();
        a v5 = new a(this);
        v4.setOnItemClickListener(v5);
        0.rvList1.setAdapter(v4);
        0.rvList1.setHasFixedSize(1);
        if (this.a == 0) {
            t.x("_binding");
        }
        Context v5 = 0.rvList2.getContext();
        MineFragment$initiate$2$1 v6 = new MineFragment$initiate$2$1(v5);
        0.rvList2.setLayoutManager(v6);
        0.rvList2.setNestedScrollingEnabled(0);
        MineAdapter v3 = this.T3();
        b v5 = new b(this);
        v3.setOnItemClickListener(v5);
        0.rvList2.setAdapter(v3);
        0.rvList2.setHasFixedSize(1);
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        List v0 = ((MinePresenter) v0).B();
        MineAdapter v3 = this.T3();
        v3.setNewData(v0);
        if (this.a == 0) {
            t.x("_binding");
        }
        0.ivAvatar.setOnClickListener(this);
        if (this.a == 0) {
            t.x("_binding");
        }
        0.copyId.setOnClickListener(this);
        if (this.a == 0) {
            t.x("_binding");
        }
        0.gpFriends.setOnClickListener(this);
        if (this.a == 0) {
            t.x("_binding");
        }
        0.gpAttentions.setOnClickListener(this);
        if (this.a == 0) {
            t.x("_binding");
        }
        0.gpFans.setOnClickListener(this);
        if (this.a == 0) {
            t.x("_binding");
        } else {
        }
        this.a.walletCheck.setOnClickListener(this);
    }

    public void j1(com.tongdaxing.xchat_core.bean.user.UserInfo p0, boolean p1) {
        this.d = p0;
        if (p0 != 0) {
            this.X3();
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            AbstractMvpPresenter v1 = this.getMvpPresenter();
            boolean v1 = ((MinePresenter) v1).s();
            List v0 = ((MinePresenter) v0).A(v1);
            Iterator v1 = v0.iterator();
            boolean v2 = v1.hasNext();
            if (v2 != 0) {
                Object v2 = v1.next();
                int v3 = ((MeInfo) v2).getItemType();
                if (13 != v3) {
                    int v4 = ((MeInfo) v2).getItemType();
                    if (8 != v4) { /* -> :cond_1f */ }
                }
                ((MeInfo) v2).setUserInfo(p0);
                // loop back -> :goto_1f
            }
            MineAdapter v1 = this.S3();
            v1.setNewData(v0);
            boolean p0 = p0.isGuildManager();
            if (p0 != 0) {
                if (p1 != 0) {
                    AbstractMvpPresenter p0 = this.getMvpPresenter();
                    ((MinePresenter) p0).J();
                }
            }
        }
    }

    public void l(java.util.List p0) {
        b.t(this, p0);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/praise/IPraiseClient;")
    public final void onCanceledPraise(String p0, boolean p1) {
        IBaseCore p0 = CoreManager.getCore(IUserCore.class);
        AbstractMvpPresenter p1 = this.getMvpPresenter();
        long v0 = ((MinePresenter) p1).getCurrentUserId();
        ((IUserCore) p0).requestUserInfo(v0, v1);
    }

    public void onClick(android.view.View p0) {
        if (p0 != 0) {
            int p0 = p0.getId();
            Integer p0 = Integer.valueOf(p0);
        } else {
        }
        if (0 == 0) {
        } else {
            int v0 = 0.intValue();
            if (v0 == R.id.iv_avatar) {
                if (this.d != 0) {
                    long v1 = this.d.getUid();
                    j.c(this.mContext, v1, v2);
                    if (this.d == 0) {
                    } else {
                        int v0 = this.d.intValue();
                        if (v0 == R.id.gp_friends) {
                            FriendsListActivity.f2(this.mContext);
                        } else {
                            if (this.mContext == 0) {
                            } else {
                                int v0 = this.mContext.intValue();
                                if (v0 == R.id.gp_attentions) {
                                AttentionListActivity.f2(this.mContext);
                                } else {
                                if (this.mContext == 0) {
                                } else {
                                int v0 = this.mContext.intValue();
                                if (v0 != R.id.gp_fans) { /* -> :cond_67 */ }
                                Context v0 = this.requireContext();
                                Intent p0 = new Intent(v0, FansListActivity.class);
                                this.startActivity(p0);
                                } else {
                                if (p0 != 0) { /* -> :cond_6a */ }
                                int v0 = p0.intValue();
                                if (v0 != R.id.copy_id) { /* -> :cond_89 */ }
                                if (this.d == 0) { /* -> :cond_a3 */ }
                                long v0 = this.d.getErbanNo();
                                String p0 = String.valueOf(v0, R.id.copy_id);
                                f.a(p0);
                                this.toast(R.string.message_view_copy_success);
                                if (R.string.message_view_copy_success != 0) { /* -> :cond_8c */ }
                                int p0 = R.string.message_view_copy_success.intValue();
                                if (p0 != R.id.wallet_check) { /* -> :cond_a3 */ }
                                Context v0 = this.requireContext();
                                Intent p0 = new Intent(v0, WalletActivity.class);
                                this.startActivity(p0);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/IUserClient;")
    public final void onCurrentUserInfoUpdate(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        this.j1(p0, 1);
    }

    public void onFilterSmsSuccess(com.tongdaxing.xchat_core.auth.SmsFilterInfo p0) {
        b.j(this, p0);
    }

    public void onHiddenChanged(boolean p0) {
        this.onHiddenChanged(p0);
        if (p0 == 0) {
            AbstractMvpPresenter p0 = this.getMvpPresenter();
            ((MinePresenter) p0).R();
            IBaseCore p0 = CoreManager.getCore(IUserCore.class);
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            long v0 = ((MinePresenter) v0).getCurrentUserId();
            ((IUserCore) p0).requestUserInfo(v0, v1);
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/praise/IPraiseClient;")
    public final void onPraise(String p0) {
        IBaseCore p0 = CoreManager.getCore(IUserCore.class);
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        long v0 = ((MinePresenter) v0).getCurrentUserId();
        ((IUserCore) p0).requestUserInfo(v0, v1);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/IUserClient;")
    public final void onRequestUserInfo(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        if (p0 != 0) {
            long v1 = p0.getUid();
        } else {
        }
        boolean v0 = ((MinePresenter) v0).isMyself(0, v2);
        if (v0 != 0) {
            this.j1(p0, 1);
            AbstractMvpPresenter p0 = this.getMvpPresenter();
            ((MinePresenter) p0).F(1, 2);
        }
    }

    public void q0(com.tongdaxing.xchat_core.bean.user.LaborUnionInfo p0) {
        MineAdapter v0 = this.S3();
        List v0 = v0.getData();
        Iterator v0 = v0.iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            int v3 = ((MeInfo) v1).getItemType();
            if (v3 != 8) { /* -> :cond_c */ }
            if (p0 != 0) {
                int v2 = p0.getAuditCount();
            }
            ((MeInfo) v1).setAuditCount(v2);
            // loop back -> :goto_c
        }
        MineAdapter p0 = this.S3();
        MineAdapter v0 = this.S3();
        int v0 = v0.getItemCount();
        p0.notifyItemRangeChanged(v2, v0);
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

    // === Inner / Anonymous Class: MineFragment$a ===
    // Source file: SourceFile
    public final class MineFragment$a {
        private MineFragment$a() {
            super();
        }

        public MineFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.me.wallet.fragment.MineFragment a() {
            MineFragment v0 = new MineFragment();
            return v0;
        }

    }

    // === Inner / Anonymous Class: MineFragment$initiate$1$1 ===
    // Source file: SourceFile
    public final class MineFragment$initiate$1$1 extends com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager {
        MineFragment$initiate$1$1(android.content.Context p0) {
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

    // === Inner / Anonymous Class: MineFragment$initiate$2$1 ===
    // Source file: SourceFile
    public final class MineFragment$initiate$2$1 extends com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager {
        MineFragment$initiate$2$1(android.content.Context p0) {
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
