package com.kiyo.mobile.ui.me.wallet.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.room.avroom.other.o;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.login.dialog.BinderPhoneDialog;
import com.kiyo.mobile.ui.me.adapter.MineAdapter;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity;
import com.kiyo.mobile.ui.me.shopping.activity.DressUpMallActivity;
import com.kiyo.mobile.ui.me.user.activity.MedalListActivity;
import com.kiyo.mobile.ui.me.user.activity.UserInvitationActivity;
import com.kiyo.mobile.ui.me.user.activity.WatchLiveListActivity;
import com.kiyo.mobile.ui.me.wallet.fragment.MineFragment;
import com.kiyo.mobile.ui.message.activity.AttentionListActivity;
import com.kiyo.mobile.ui.message.activity.BlackListActivity;
import com.kiyo.mobile.ui.message.activity.FansListActivity;
import com.kiyo.mobile.ui.message.activity.FriendsListActivity;
import com.kiyo.mobile.ui.wallet.activity.WalletActivity;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.ui.widget.PrettyIDView;
import com.kiyo.mobile.ui.widget.theme.ThemeView;
import com.kiyo.mobile.utils.h;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.FragmentMeMainBinding;
import com.tongdaxing.erban.libcommon.widget.NickNameView;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.user.BinderPhoneNoticeInfo;
import com.tongdaxing.xchat_core.bean.user.LaborUnionInfo;
import com.tongdaxing.xchat_core.bean.user.MeInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.bean.user.VipDetailInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.praise.IPraiseClient;
import com.tongdaxing.xchat_core.user.IUserClient;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;

@b(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Self / Owner View, Host / Room Owner vs Audience
 * Self / Owner View Signals: getCurrentUserId, wallet, WalletActivity, walletCheck, wallet_check
 * Domain Role Signals: isAnchor
 * Key Role Branches:
 *   - L255 [Self vs Other]: if (binderPhoneNoticeInfo.getUid() != getMvpPresenter().getCurrentUserId()) {
 *   - L313 [Host / Master / Slave]: if (userInfo.isAnchor()) {
 *   - L497 [Self vs Other]: if (binderPhoneNoticeInfo.getUid() != getMvpPresenter().getCurrentUserId()) {
 */
public final class MineFragment extends BaseMvpFragment<rb.b, MinePresenter> implements rb.b, View.OnClickListener {
    public static final a h = new a(null);
    private FragmentMeMainBinding a;
    private final f b;
    private final f c;
    private UserInfo d;
    private boolean e;
    private boolean f;
    private boolean g;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public static /* synthetic */ MineFragment b(a aVar, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return aVar.a(z);
        }

        public final MineFragment a(boolean z) {
            MineFragment mineFragment = new MineFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("IS_PREVIEW", z);
            mineFragment.setArguments(bundle);
            return mineFragment;
        }

        private a() {
        }
    }

    public MineFragment() {
        vh.a aVar = new vh.a() { // from class: vb.a
            public final Object invoke() {
                return MineFragment.M5();
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.b = g.a(lazyThreadSafetyMode, aVar);
        this.c = g.a(lazyThreadSafetyMode, new vh.a() { // from class: vb.b
            public final Object invoke() {
                return MineFragment.N5();
            }
        });
    }

    private final void H5() {
        if (this.d == null) {
            return;
        }
        MinePresenter mvpPresenter = getMvpPresenter();
        UserInfo userInfo = this.d;
        mvpPresenter.T(userInfo != null ? userInfo.getUid() : 0L);
    }

    private final MineAdapter I5() {
        return (MineAdapter) this.b.getValue();
    }

    private final MineAdapter J5() {
        return (MineAdapter) this.c.getValue();
    }

    public static final void K5(MineFragment mineFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        MeInfo meInfo;
        List data = mineFragment.J5().getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (meInfo = (MeInfo) data.get(i)) == null) {
            return;
        }
        mineFragment.O5(meInfo);
    }

    public static final void L5(MineFragment mineFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        MeInfo meInfo;
        List data = mineFragment.I5().getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (meInfo = (MeInfo) data.get(i)) == null) {
            return;
        }
        mineFragment.O5(meInfo);
    }

    public static final MineAdapter M5() {
        return new MineAdapter(R.layout.item_mine_one);
    }

    public static final MineAdapter N5() {
        return new MineAdapter(R.layout.item_mine_two);
    }

    private final void O5(MeInfo meInfo) {
        switch (meInfo.getItemType()) {
            case 4:
                FeedbackActivity.a aVar = FeedbackActivity.b;
                Context context = this.mContext;
                r.g(context, "mContext");
                aVar.a(context);
                break;
            case 6:
                CommonWebViewActivity.a aVar2 = CommonWebViewActivity.C;
                Context context2 = this.mContext;
                r.g(context2, "mContext");
                aVar2.b(context2, BaseUrl.getAnchorRecordUrl());
                break;
            case 8:
                H5();
                break;
            case 9:
                MedalListActivity.a aVar3 = MedalListActivity.j;
                Context context3 = this.mContext;
                r.g(context3, "mContext");
                aVar3.a(context3, getMvpPresenter().getCurrentUserId());
                break;
            case 12:
                CommonWebViewActivity.a aVar4 = CommonWebViewActivity.C;
                Context context4 = this.mContext;
                r.g(context4, "mContext");
                aVar4.a(context4, 2, BaseUrl.getMyLevelUrl());
                break;
            case 13:
                CommonWebViewActivity.a aVar5 = CommonWebViewActivity.C;
                Context context5 = this.mContext;
                r.g(context5, "mContext");
                aVar5.b(context5, BaseUrl.getVipPrivilegeUrl());
                break;
            case 14:
                WatchLiveListActivity.a aVar6 = WatchLiveListActivity.h;
                Context context6 = this.mContext;
                r.g(context6, "mContext");
                aVar6.a(context6);
                break;
            case 16:
                h.b(this.mContext);
                break;
            case 17:
                BlackListActivity.B2(this.mContext);
                break;
            case 18:
                startActivity(new Intent(requireContext(), UserInvitationActivity.class));
                break;
            case 19:
                Context context7 = this.mContext;
                r.g(context7, "mContext");
                o.m(context7, getMvpPresenter().getCurrentUserId(), 3, null, 0, false, 56, null);
                break;
            case 20:
                DressUpMallActivity.a aVar7 = DressUpMallActivity.j;
                Context context8 = this.mContext;
                r.g(context8, "mContext");
                aVar7.a(context8);
                break;
        }
    }

    private final void P5() {
        FragmentMeMainBinding fragmentMeMainBinding;
        String experLevelPic;
        String charmLevelPic;
        UserInfo userInfo = this.d;
        if (userInfo == null || (fragmentMeMainBinding = this.a) == null) {
            return;
        }
        fragmentMeMainBinding.ivAvatar.setupWearPreviewView(userInfo);
        NickNameView nickNameView = fragmentMeMainBinding.tvNickName;
        nickNameView.setText(userInfo.getNick());
        VipDetailInfo vip = userInfo.getVip();
        nickNameView.setVipGrade(Integer.valueOf(vip != null ? vip.getVipGrade() : 0));
        String videoRoomExperLevelPic = userInfo.getVideoRoomExperLevelPic();
        if ((videoRoomExperLevelPic == null || videoRoomExperLevelPic.length() == 0) && (((experLevelPic = userInfo.getExperLevelPic()) == null || experLevelPic.length() == 0) && ((charmLevelPic = userInfo.getCharmLevelPic()) == null || charmLevelPic.length() == 0))) {
            com.tongdaxing.erban.libcommon.ext.f.e(fragmentMeMainBinding.ivExperLevel, (String) null, 1, (Object) null);
            com.tongdaxing.erban.libcommon.ext.f.e(fragmentMeMainBinding.ivCharmLevel, (String) null, 1, (Object) null);
            com.tongdaxing.erban.libcommon.ext.f.e(fragmentMeMainBinding.ivUserLevel, (String) null, 1, (Object) null);
        } else {
            com.tongdaxing.erban.libcommon.ext.f.d(fragmentMeMainBinding.ivUserLevel, userInfo.getVideoRoomExperLevelPic());
            com.tongdaxing.erban.libcommon.ext.f.d(fragmentMeMainBinding.ivExperLevel, userInfo.getExperLevelPic());
            com.tongdaxing.erban.libcommon.ext.f.d(fragmentMeMainBinding.ivCharmLevel, userInfo.getCharmLevelPic());
        }
        PrettyIDView.j(fragmentMeMainBinding.tvId, Long.valueOf(userInfo.getErbanNo()), userInfo.isHasPrettyErbanNo(), Integer.valueOf(userInfo.getNoLevel()), false, 8, null);
        fragmentMeMainBinding.tvFriendsNum.setText(String.valueOf(userInfo.getFriendNum()));
        fragmentMeMainBinding.tvAttentionsNum.setText(String.valueOf(userInfo.getFollowNum()));
        fragmentMeMainBinding.tvFansNum.setText(String.valueOf(userInfo.getFansNum()));
    }

    @Override // rb.b
    public void K1(String str) {
        BinderPhoneNoticeInfo binderPhoneNoticeInfo = DemoCache.readBinderPhoneNoticeInfo();
        if (binderPhoneNoticeInfo != null) {
            if (binderPhoneNoticeInfo.getUid() != getMvpPresenter().getCurrentUserId()) { // [ROLE: Self vs Other]
                binderPhoneNoticeInfo = null;
            }
            if (binderPhoneNoticeInfo != null) {
                if (binderPhoneNoticeInfo.getNotHintTime() < 3 && System.currentTimeMillis() - binderPhoneNoticeInfo.getLastTime() > 86400000) {
                    getMvpPresenter().d0();
                    return;
                } else {
                    if (System.currentTimeMillis() - binderPhoneNoticeInfo.getLastTime() > 604800000) {
                        getMvpPresenter().d0();
                        return;
                    }
                    return;
                }
            }
        }
        getMvpPresenter().d0();
    }

    @Override // rb.b
    public void Q3(UserInfo userInfo, boolean z) {
        this.d = userInfo;
        if (userInfo != null) {
            P5();
            List<MeInfo> listF = getMvpPresenter().F(getMvpPresenter().v());
            for (MeInfo meInfo : listF) {
                if (13 == meInfo.getItemType() || 8 == meInfo.getItemType()) {
                    meInfo.setUserInfo(userInfo);
                }
            }
            I5().setNewData(listF);
            if (userInfo.isGuildManager() && z) {
                getMvpPresenter().P();
            }
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        r.h(layoutInflater, "inflater");
        FragmentMeMainBinding fragmentMeMainBindingInflate = FragmentMeMainBinding.inflate(layoutInflater, viewGroup, false);
        this.a = fragmentMeMainBindingInflate;
        View root = fragmentMeMainBindingInflate.getRoot();
        r.g(root, "getRoot(...)");
        return root;
    }

    @Override // rb.b
    public void e3(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.isGuildManager()) {
                this.e = true;
                CommonWebViewActivity.a aVar = CommonWebViewActivity.C;
                Context context = this.mContext;
                r.g(context, "mContext");
                aVar.b(context, BaseUrl.getAgencyCenterUrl());
                return;
            }
            if (userInfo.isAnchor()) { // [ROLE: Host / Master / Slave]
                CommonWebViewActivity.a aVar2 = CommonWebViewActivity.C;
                Context context2 = this.mContext;
                r.g(context2, "mContext");
                aVar2.b(context2, BaseUrl.getAnchorAuthenticationUrl());
                return;
            }
            CommonWebViewActivity.a aVar3 = CommonWebViewActivity.C;
            Context context3 = this.mContext;
            r.g(context3, "mContext");
            aVar3.b(context3, BaseUrl.getAgencyListUrl());
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return R.layout.fragment_me_main;
    }

    public void initiate() {
        FragmentMeMainBinding fragmentMeMainBinding;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        FragmentMeMainBinding fragmentMeMainBinding2 = this.a;
        if (fragmentMeMainBinding2 != null && (recyclerView2 = fragmentMeMainBinding2.rvList1) != null) {
            final Context context = recyclerView2.getContext();
            recyclerView2.setLayoutManager(new NoBugGridLayoutManager(context) { // from class: com.kiyo.mobile.ui.me.wallet.fragment.MineFragment$initiate$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, 4, 0, false, 12, null);
                    r.e(context);
                }

                public boolean canScrollHorizontally() {
                    return false;
                }

                public boolean canScrollVertically() {
                    return false;
                }
            });
            recyclerView2.setNestedScrollingEnabled(false);
            MineAdapter mineAdapterI5 = I5();
            if (!this.f) {
                mineAdapterI5.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: vb.c
                    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                        MineFragment.L5(this.a, baseQuickAdapter, view, i);
                    }
                });
            }
            recyclerView2.setAdapter(mineAdapterI5);
            recyclerView2.setHasFixedSize(true);
        }
        I5().setNewData(getMvpPresenter().E());
        FragmentMeMainBinding fragmentMeMainBinding3 = this.a;
        if (fragmentMeMainBinding3 != null && (recyclerView = fragmentMeMainBinding3.rvList2) != null) {
            final Context context2 = recyclerView.getContext();
            recyclerView.setLayoutManager(new NoBugGridLayoutManager(context2) { // from class: com.kiyo.mobile.ui.me.wallet.fragment.MineFragment$initiate$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context2, 4, 0, false, 12, null);
                    r.e(context2);
                }

                public boolean canScrollHorizontally() {
                    return false;
                }

                public boolean canScrollVertically() {
                    return false;
                }
            });
            recyclerView.setNestedScrollingEnabled(false);
            MineAdapter mineAdapterJ5 = J5();
            if (!this.f) {
                mineAdapterJ5.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: vb.d
                    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                        MineFragment.K5(this.a, baseQuickAdapter, view, i);
                    }
                });
            }
            recyclerView.setAdapter(mineAdapterJ5);
            recyclerView.setHasFixedSize(true);
        }
        J5().setNewData(getMvpPresenter().G());
        if (!this.f && (fragmentMeMainBinding = this.a) != null) {
            fragmentMeMainBinding.ivAvatar.setOnClickListener(this);
            fragmentMeMainBinding.copyId.setOnClickListener(this);
            fragmentMeMainBinding.gpFriends.setOnClickListener(this);
            fragmentMeMainBinding.gpAttentions.setOnClickListener(this);
            fragmentMeMainBinding.gpFans.setOnClickListener(this);
            fragmentMeMainBinding.walletCheck.setOnClickListener(this);
        }
        if (this.f) {
            getMvpPresenter().a0();
        }
    }

    @Override // rb.b
    public void o1() {
        showDialogFragment((DialogFragment) BinderPhoneDialog.c.a());
    }

    @CoreEvent(coreClientClass = IPraiseClient.class)
    public final void onCanceledPraise(String str, boolean z) {
        CoreManager.getCore(IUserCore.class).requestUserInfo(getMvpPresenter().getCurrentUserId());
    }

    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_avatar) {
            UserInfo userInfo = this.d;
            if (userInfo != null) {
                h.c(this.mContext, userInfo.getUid());
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.gp_friends) {
            FriendsListActivity.A2(this.mContext);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.gp_attentions) {
            AttentionListActivity.A2(this.mContext);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.gp_fans) {
            FansListActivity.B2(this.mContext);
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != R.id.copy_id) {
            if (numValueOf != null && numValueOf.intValue() == R.id.wallet_check) {
                startActivity(new Intent(requireContext(), WalletActivity.class));
                return;
            }
            return;
        }
        UserInfo userInfo2 = this.d;
        if (userInfo2 != null) {
            com.blankj.utilcode.util.f.a(String.valueOf(userInfo2.getErbanNo()));
            toast(R.string.message_view_copy_success);
        }
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onCurrentUserInfoUpdate(UserInfo userInfo) {
        Q3(userInfo, true);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onDestroyView() {
        FragmentMeMainBinding fragmentMeMainBinding = this.a;
        of.h.a(fragmentMeMainBinding != null ? fragmentMeMainBinding.ivUserLevel : null);
        FragmentMeMainBinding fragmentMeMainBinding2 = this.a;
        of.h.a(fragmentMeMainBinding2 != null ? fragmentMeMainBinding2.ivExperLevel : null);
        FragmentMeMainBinding fragmentMeMainBinding3 = this.a;
        of.h.a(fragmentMeMainBinding3 != null ? fragmentMeMainBinding3.ivCharmLevel : null);
        this.a = null;
        super.onDestroyView();
    }

    public void onFindViews() {
        ThemeView themeView;
        super.onFindViews();
        FragmentMeMainBinding fragmentMeMainBinding = this.a;
        if (fragmentMeMainBinding == null || (themeView = fragmentMeMainBinding.ivBg) == null) {
            return;
        }
        themeView.setPreview(this.f);
    }

    public void onHiddenChanged(boolean z) {
        super/*androidx.fragment.app.Fragment*/.onHiddenChanged(z);
        if (z) {
            return;
        }
        getMvpPresenter().a0();
        CoreManager.getCore(IUserCore.class).requestUserInfo(getMvpPresenter().getCurrentUserId());
        if (this.g) {
            return;
        }
        this.g = true;
        BinderPhoneNoticeInfo binderPhoneNoticeInfo = DemoCache.readBinderPhoneNoticeInfo();
        if (binderPhoneNoticeInfo != null) {
            if (binderPhoneNoticeInfo.getUid() != getMvpPresenter().getCurrentUserId()) { // [ROLE: Self vs Other]
                binderPhoneNoticeInfo = null;
            }
            if (binderPhoneNoticeInfo != null) {
                if (binderPhoneNoticeInfo.getNotHintTime() < 3 && System.currentTimeMillis() - binderPhoneNoticeInfo.getLastTime() > 86400000) {
                    getMvpPresenter().c0();
                    return;
                } else {
                    if (System.currentTimeMillis() - binderPhoneNoticeInfo.getLastTime() > 604800000) {
                        getMvpPresenter().c0();
                        return;
                    }
                    return;
                }
            }
        }
        getMvpPresenter().c0();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        this.f = bundle != null ? bundle.getBoolean("IS_PREVIEW", false) : false;
    }

    @CoreEvent(coreClientClass = IPraiseClient.class)
    public final void onPraise(String str) {
        CoreManager.getCore(IUserCore.class).requestUserInfo(getMvpPresenter().getCurrentUserId());
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfo(UserInfo userInfo) {
        if (getMvpPresenter().isMyself(userInfo != null ? userInfo.getUid() : 0L)) {
            Q3(userInfo, true);
            getMvpPresenter().L(1, 2);
        }
    }

    public void onResume() {
        UserInfo userInfo;
        super.onResume();
        if (this.f && isVisible()) {
            CoreManager.getCore(IUserCore.class).requestUserInfo(getMvpPresenter().getCurrentUserId());
        }
        if (this.e && (userInfo = this.d) != null && userInfo.isGuildManager()) {
            this.e = false;
            getMvpPresenter().P();
        }
    }

    @Override // rb.b
    public void q1() {
        DemoCache.saveBinderPhoneNoticeInfo(new BinderPhoneNoticeInfo());
    }

    @Override // rb.b
    public void r0(LaborUnionInfo laborUnionInfo) {
        Iterator it = I5().getData().iterator();
        while (true) {
            if (!it.hasNext()) {
                I5().notifyItemRangeChanged(0, I5().getItemCount());
                return;
            } else {
                MeInfo meInfo = (MeInfo) it.next();
                if (meInfo.getItemType() == 8) {
                    meInfo.setAuditCount(laborUnionInfo != null ? laborUnionInfo.getAuditCount() : 0);
                }
            }
        }
    }

    @Override // rb.b
    public void z0() {
        DemoCache.saveBinderPhoneNoticeInfo(new BinderPhoneNoticeInfo());
    }
}