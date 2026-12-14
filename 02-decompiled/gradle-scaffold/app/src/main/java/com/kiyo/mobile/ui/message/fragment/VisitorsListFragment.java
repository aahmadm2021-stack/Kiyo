package com.kiyo.mobile.ui.message.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.e0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.message.MainMessagePresenter;
import com.kiyo.mobile.presenter.message.MainMessageView;
import com.kiyo.mobile.ui.message.adapter.VisitorsListAdapter;
import com.kiyo.mobile.ui.vip.VipAdDialog;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.bean.user.VipDetailInfo;
import com.tongdaxing.xchat_core.bean.user.VisitorsInfo;
import com.tongdaxing.xchat_core.bean.user.VisitorsListInfo;
import com.tongdaxing.xchat_core.bean.vip.VipGradeInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.user.IUserClient;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_core.vip.IVipClient;
import com.tongdaxing.xchat_core.vip.IVipCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.VipResUtil;
import java.util.List;
import kotlin.jvm.internal.r;

@lf.b(MainMessagePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: VIP / CP / Paid Tier
 * Detected Roles: VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: vipGrade
 * Key Role Branches:
 *   - L137 [VIP / CP / Paid]: if (vipGrade <= ((userInfo == null || (vip = userInfo.getVip()) == null) ? 0 : vip.getVipGrade()
 *   - L274 [VIP / CP / Paid]: if (vipGrade <= ((userInfo == null || (vip = userInfo.getVip()) == null) ? 0 : vip.getVipGrade()
 */
public final class VisitorsListFragment extends BaseMvpListFragment<VisitorsListAdapter, MainMessageView, MainMessagePresenter> implements MainMessageView, VisitorsListAdapter.b, gc.e {
    public static final a s = new a(null);
    private int g = 1;
    private TextView h;
    private TextView i;
    private TextView j;
    private Group k;
    private RecycledImageView l;
    private TextView m;
    private View n;
    private Group o;
    private VipGradeInfo p;
    private long q;
    private UserInfo r;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final VisitorsListFragment a(int i) {
            VisitorsListFragment visitorsListFragment = new VisitorsListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("bundle_type", i);
            visitorsListFragment.setArguments(bundle);
            return visitorsListFragment;
        }

        private a() {
        }
    }

    public static final class b implements nc.d {
        b() {
        }

        @Override // nc.d
        public String a(int i) {
            String date;
            List data = VisitorsListFragment.this.c.getData();
            if (i < 0 || i >= data.size()) {
                data = null;
            }
            return (data == null || ((VisitorsInfo) data.get(i)) == null || (date = ((VisitorsInfo) VisitorsListFragment.this.c.getData().get(i)).getDate()) == null) ? "" : date;
        }

        @Override // nc.d
        public View b(int i) {
            VisitorsListAdapter visitorsListAdapter = VisitorsListFragment.this.c;
            if (visitorsListAdapter == null) {
                return null;
            }
            if (!tf.a.b(visitorsListAdapter.getData()) || visitorsListAdapter.getData().size() <= i || i < 0) {
                visitorsListAdapter = null;
            }
            if (visitorsListAdapter == null) {
                return null;
            }
            VisitorsListFragment visitorsListFragment = VisitorsListFragment.this;
            if (((VisitorsInfo) visitorsListFragment.c.getData().get(i)).getItemType() != 0) {
                return null;
            }
            View viewInflate = visitorsListFragment.getLayoutInflater().inflate(R.layout.item_visitor_group, (ViewGroup) null, false);
            viewInflate.findViewById(R.id.tv_time).setText(((VisitorsInfo) visitorsListFragment.c.getData().get(i)).getDate());
            return viewInflate;
        }
    }

    public static final void e6(VisitorsListFragment visitorsListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        VisitorsInfo visitorsInfo = (VisitorsInfo) visitorsListFragment.c.getData().get(i);
        com.kiyo.mobile.utils.h.c(visitorsListFragment.mContext, visitorsListFragment.g == 1 ? visitorsInfo.getUid() : visitorsInfo.getVisitUid());
    }

    public static final void f6(VisitorsListFragment visitorsListFragment, View view) {
        CommonWebViewActivity.a aVar = CommonWebViewActivity.C;
        Context context = visitorsListFragment.mContext;
        r.g(context, "mContext");
        aVar.b(context, BaseUrl.getVipPrivilegeUrl());
    }

    public static final void g6(VisitorsListFragment visitorsListFragment, long j, String str) {
        visitorsListFragment.getMvpPresenter().deleteVisitedRecord(j, str);
    }

    private final void h6() {
        VipGradeInfo vipGradeInfo;
        VipDetailInfo vip;
        if (this.g == 1 || this.r == null || (vipGradeInfo = this.p) == null) {
            return;
        }
        int vipGrade = vipGradeInfo.getVipGrade();
        UserInfo userInfo = this.r;
        View view = null;
        if (vipGrade <= ((userInfo == null || (vip = userInfo.getVip()) == null) ? 0 : vip.getVipGrade())) { // [ROLE: VIP / CP / Paid]
            View view2 = this.o;
            if (view2 == null) {
                r.z("gMyVisit");
            } else {
                view = view2;
            }
            com.tongdaxing.erban.libcommon.ext.b.h(view);
            return;
        }
        AppCompatImageView appCompatImageView = this.l;
        if (appCompatImageView == null) {
            r.z("vipIcon");
            appCompatImageView = null;
        }
        appCompatImageView.setImageResource(VipResUtil.getVipCornerMarkWithStrike(vipGradeInfo.getVipGrade()));
        TextView textView = this.m;
        if (textView == null) {
            r.z("vipHint");
            textView = null;
        }
        textView.setText(e0.c(R.string.vip_dialog_hint_senes_delete_visit_record, new Object[]{String.valueOf(vipGradeInfo.getVipGrade())}));
        View view3 = this.o;
        if (view3 == null) {
            r.z("gMyVisit");
        } else {
            view = view3;
        }
        com.tongdaxing.erban.libcommon.ext.b.l(view);
    }

    @Override // gc.e
    public void D4() {
        CoreManager.getCore(IUserCore.class).requestUserInfo(this.q);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void E5() {
        RecyclerView recyclerView = this.b;
        nc.e.a aVarG = nc.e.a.b(new b()).h(com.juxiao.androidx.widget.f.a(this.mContext, 40.0f)).f(androidx.core.content.a.getColor(this.mContext, R.color.white)).e(1).d(this.mContext.getColor(R.color.color_ffd8d8d8)).g(com.juxiao.androidx.widget.f.a(this.mContext, 12.0f));
        Context context = this.mContext;
        r.g(context, "mContext");
        recyclerView.addItemDecoration(aVarG.c(true ^ com.juxiao.androidx.international.utils.a.a(context)).a());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public boolean I5() {
        return true;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected RecyclerView.LayoutManager Q5() {
        return new LinearLayoutManager(this.mContext);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void R5() {
        CoreManager.getCore(IAuthCore.class).getCurrentUid();
        this.q = CoreManager.getCore(IAuthCore.class).getCurrentUid();
        IUserCore core = CoreManager.getCore(IUserCore.class);
        View view = null;
        this.r = core != null ? core.getCacheUserInfoByUid(this.q) : null;
        this.k = this.mView.findViewById(R.id.g_who_visit);
        this.o = this.mView.findViewById(R.id.g_my_visits);
        int i = this.g;
        if (i == 1) {
            this.h = this.mView.findViewById(R.id.tv_total_visitors);
            this.i = this.mView.findViewById(R.id.tv_total_views);
            this.j = this.mView.findViewById(R.id.tv_today_visitor);
            View view2 = this.k;
            if (view2 == null) {
                r.z("gWhoVisit");
            } else {
                view = view2;
            }
            com.tongdaxing.erban.libcommon.ext.b.l(view);
            return;
        }
        if (i == 2) {
            this.l = this.mView.findViewById(R.id.vip_icon);
            this.m = this.mView.findViewById(R.id.vip_hint);
            View view3 = this.k;
            if (view3 == null) {
                r.z("gWhoVisit");
                view3 = null;
            }
            com.tongdaxing.erban.libcommon.ext.b.h(view3);
            View viewFindViewById = this.mView.findViewById(R.id.bg_my_visits);
            this.n = viewFindViewById;
            if (viewFindViewById == null) {
                r.z("bgMyVisit");
            } else {
                view = viewFindViewById;
            }
            view.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.message.fragment.l
                public final void onClick(View view4) {
                    VisitorsListFragment.f6(this.a, view4);
                }
            });
            CoreManager.getCore(IVipCore.class).getVipGrade(((AbstractMvpFragment) this).TAG, 2);
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void V5() {
        getMvpPresenter().getVisitorsList(this.g, K5());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public VisitorsListAdapter N5() {
        VisitorsListAdapter visitorsListAdapter = new VisitorsListAdapter(this.g);
        visitorsListAdapter.j(this);
        visitorsListAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.kiyo.mobile.ui.message.fragment.m
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                VisitorsListFragment.e6(this.a, baseQuickAdapter, view, i);
            }
        });
        return visitorsListAdapter;
    }

    @Override // com.kiyo.mobile.presenter.message.MainMessageView
    public void deleteVisiRecordSuccess() {
        A1();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return R.layout.fragment_visitor_list;
    }

    @Override // com.kiyo.mobile.ui.message.adapter.VisitorsListAdapter.b
    public void l2(final long j, final String str) {
        VipDetailInfo vip;
        VipGradeInfo vipGradeInfo = this.p;
        if (vipGradeInfo != null) {
            int vipGrade = vipGradeInfo.getVipGrade();
            UserInfo userInfo = this.r;
            if (vipGrade <= ((userInfo == null || (vip = userInfo.getVip()) == null) ? 0 : vip.getVipGrade())) { // [ROLE: VIP / CP / Paid]
                getDialogManager().z(getString(R.string.my_visitors_delete_hint), true, new vf.g.c() { // from class: com.kiyo.mobile.ui.message.fragment.n
                    public final void a() {
                        VisitorsListFragment.g6(this.a, j, str);
                    }
                });
                return;
            }
            VipAdDialog vipAdDialogA = VipAdDialog.m.a(this.p, 2);
            vipAdDialogA.U5(this);
            showDialogFragment((DialogFragment) vipAdDialogA);
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onDestroyView() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.clearOnScrollListeners();
        }
        super.onDestroyView();
    }

    @CoreEvent(coreClientClass = IVipClient.class)
    public final void onGetVipGrade(String str, int i, VipGradeInfo vipGradeInfo) {
        r.h(str, "tag");
        r.h(vipGradeInfo, "vipGradeInfo");
        if (r.c(str, ((AbstractMvpFragment) this).TAG) && i == 2) {
            this.p = vipGradeInfo;
            h6();
        }
    }

    @Override // com.kiyo.mobile.presenter.message.MainMessageView
    public void onGetVisitorsListRecult(VisitorsListInfo visitorsListInfo) {
        if (visitorsListInfo != null) {
            if (tf.a.b(visitorsListInfo.getPage()) && K5() == L5() && this.g == 1) {
                TextView textView = this.h;
                if (textView == null) {
                    r.z("tvTotalVisitors");
                    textView = null;
                }
                textView.setText(StringUtils.transformToK(visitorsListInfo.getTotalVisitorNum()));
                UserInfo userInfo = this.r;
                if ((userInfo != null ? userInfo.getVisitorNum() : 0L) != visitorsListInfo.getTotalVisitorNum()) {
                    CoreManager.getCore(IUserCore.class).updateCurrentUserInfo();
                }
                TextView textView2 = this.i;
                if (textView2 == null) {
                    r.z("tvTotalViews");
                    textView2 = null;
                }
                textView2.setText(StringUtils.transformToK(visitorsListInfo.getTotalVisitNum()));
                TextView textView3 = this.j;
                if (textView3 == null) {
                    r.z("tvTodayVisitor");
                    textView3 = null;
                }
                textView3.setText(StringUtils.transformToK(visitorsListInfo.getTodayVisitorNum()));
            }
            hideStatus();
            if (tf.a.b(visitorsListInfo.getPage())) {
                if (K5() == L5()) {
                    this.a.setRefreshing(false);
                    this.c.setNewData(visitorsListInfo.getPage());
                    this.c.disableLoadMoreIfNotFullPage(this.b);
                } else {
                    this.c.addData(visitorsListInfo.getPage());
                    this.c.loadMoreComplete();
                }
                if (visitorsListInfo.getPage().size() < 20) {
                    VisitorsListAdapter visitorsListAdapter = this.c;
                    VisitorsInfo visitorsInfo = new VisitorsInfo();
                    visitorsInfo.setItemType(1);
                    visitorsListAdapter.addData(visitorsInfo);
                    return;
                }
                return;
            }
            if (K5() != L5()) {
                if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                    this.c.loadMoreEnd(true);
                    return;
                } else {
                    X5(K5() - 1);
                    this.c.loadMoreFail();
                    return;
                }
            }
            this.c.setNewData((List) null);
            this.a.setRefreshing(false);
            this.b.smoothScrollToPosition(0);
            if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                showNoData(0, "");
            } else {
                showNetworkErr();
            }
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        this.g = bundle != null ? bundle.getInt("bundle_type", 1) : 1;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        getMvpPresenter().getVisitorsList(this.g, K5());
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfo(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.getUid() != this.q) {
                userInfo = null;
            }
            if (userInfo != null) {
                this.r = userInfo;
            }
        }
        h6();
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfoWithVisit(UserInfo userInfo) {
        if (this.g == 1 || userInfo == null) {
            return;
        }
        if (this.c.getData().size() <= 0) {
            userInfo = null;
        }
        if (userInfo != null) {
            int size = this.c.getData().size();
            boolean z = false;
            for (int i = 0; i < size; i++) {
                if (((VisitorsInfo) this.c.getData().get(i)).getVisitUid() == userInfo.getUid()) {
                    VisitorsInfo visitorsInfo = (VisitorsInfo) this.c.getData().get(i);
                    visitorsInfo.setCount(visitorsInfo.getCount() + 1);
                    this.c.notifyItemChanged(i);
                    z = true;
                }
            }
            if (z) {
                return;
            }
            A1();
        }
    }
}