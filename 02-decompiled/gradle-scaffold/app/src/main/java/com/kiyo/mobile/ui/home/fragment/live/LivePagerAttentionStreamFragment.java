package com.kiyo.mobile.ui.home.fragment.live;

import a4.m;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.c0;
import androidx.lifecycle.j;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.f;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.home.HomePresenter;
import com.kiyo.mobile.presenter.home.IHomeView;
import com.kiyo.mobile.room.avroom.other.o;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.home.adpater.LivePagerAttentionAdapter;
import com.kiyo.mobile.utils.h;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.team.viewholder.TeamMemberHolder;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.constant.Constants;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;

@lf.b(HomePresenter.class)
public final class LivePagerAttentionStreamFragment extends BaseMvpListFragment<LivePagerAttentionAdapter, IHomeView, HomePresenter> implements IHomeView, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener {
    public static final a i = new a(null);
    private h3.b g;
    private boolean h;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final LivePagerAttentionStreamFragment a() {
            return new LivePagerAttentionStreamFragment();
        }

        private a() {
        }
    }

    public static final class b implements j {
        b() {
        }

        public void onStart(c0 c0Var) {
            r.h(c0Var, TeamMemberHolder.OWNER);
            super.onStart(c0Var);
            if (LivePagerAttentionStreamFragment.this.h) {
                return;
            }
            LivePagerAttentionStreamFragment.this.onLazyLoadData();
            LivePagerAttentionStreamFragment.this.h = true;
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public boolean I5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void O5() {
        h3.b bVar = new h3.b(of.b.c(this), this.c, new m(), 20);
        this.g = bVar;
        this.b.addOnScrollListener(bVar);
        this.c.setOnItemChildClickListener(this);
        this.c.setOnItemClickListener(this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected RecyclerView.LayoutManager Q5() {
        Context context = this.mContext;
        r.g(context, "mContext");
        return new NoBugGridLayoutManager(context, 2, 0, false, 12, null);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void R5() {
        int iA = f.a(this.mContext, 6.0f);
        this.b.setPadding(iA, 0, iA, 0);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void U5() {
        onLazyLoadData();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void V5() {
        onLazyLoadData();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public LivePagerAttentionAdapter N5() {
        return new LivePagerAttentionAdapter();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return R.layout.fragment_home_attention;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onDestroyView() {
        RecyclerView recyclerView;
        h3.b bVar = this.g;
        if (bVar != null && (recyclerView = this.b) != null) {
            recyclerView.removeOnScrollListener(bVar);
        }
        this.g = null;
        of.b.c(this).f(this.mView);
        super.onDestroyView();
    }

    @Override // com.kiyo.mobile.presenter.home.IHomeView
    public void onHomeAttentionListSuccess(List list) {
        hideStatus();
        if (!tf.a.b(list)) {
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
                showNoData(0, getString(R.string.has_no_room));
                return;
            } else {
                showNetworkErr();
                return;
            }
        }
        if (K5() == L5()) {
            this.a.setRefreshing(false);
            this.c.setNewData(list);
            this.c.disableLoadMoreIfNotFullPage(this.b);
            return;
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                HomeRoom homeRoom = (HomeRoom) it.next();
                List data = this.c.getData();
                r.g(data, "getData(...)");
                if (data == null || !data.isEmpty()) {
                    Iterator it2 = data.iterator();
                    do {
                        if (it2.hasNext()) {
                        }
                    } while (((HomeRoom) it2.next()).getRoomId() != homeRoom.getRoomId());
                }
                arrayList.add(homeRoom);
            }
            this.c.addData(arrayList);
        }
        this.c.loadMoreComplete();
    }

    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        HomeRoom homeRoom;
        if (S5() || (homeRoom = (HomeRoom) this.c.getData().get(i2)) == null) {
            return;
        }
        if (view == null || view.getId() != R.id.iv_close) {
            homeRoom = null;
        }
        if (homeRoom != null) {
            Constants.SHOW_RECOMMEND_ROOM = Boolean.FALSE;
            this.c.m(i2);
        }
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        HomeRoom homeRoom;
        if (S5() || (homeRoom = (HomeRoom) this.c.getData().get(i2)) == null) {
            return;
        }
        if (homeRoom.itemType != 0) {
            homeRoom = null;
        }
        if (homeRoom != null) {
            if (homeRoom.itemType != 0) {
                h.c(this.mContext, homeRoom.getUid());
                return;
            }
            Context context = this.mContext;
            r.g(context, "mContext");
            o.m(context, homeRoom.getUid(), homeRoom.getType(), null, 0, false, 56, null);
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        getMvpPresenter().getRoomAttention(K5());
    }

    public void onResume() {
        super.onResume();
        if (this.h) {
            return;
        }
        onLazyLoadData();
        this.h = true;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onViewCreated(View view, Bundle bundle) {
        r.h(view, "view");
        super.onViewCreated(view, bundle);
        getViewLifecycleOwner().getLifecycle().a(new b());
    }
}