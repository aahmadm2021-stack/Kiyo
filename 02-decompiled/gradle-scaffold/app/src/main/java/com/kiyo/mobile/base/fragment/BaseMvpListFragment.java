package com.kiyo.mobile.base.fragment;

import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import java.util.List;

public abstract class BaseMvpListFragment<T extends BaseQuickAdapter, V extends com.tongdaxing.erban.libcommon.base.a, P extends AbstractMvpPresenter<V>> extends BaseMvpFragment<V, P> implements SwipeRefreshLayout.j, BaseQuickAdapter.RequestLoadMoreListener {
    public SwipeRefreshLayout a;
    public RecyclerView b;
    public BaseQuickAdapter c;
    private int d = 1;
    private int e = 1;
    public int f = 20;

    public void A1() {
        this.e = this.d;
        V5();
        W5(true);
    }

    protected void D5() {
    }

    public void E5() {
    }

    protected void F5(List list) {
        H5(list, "", 0);
    }

    protected void G5(List list, String str) {
        H5(list, str, 0);
    }

    protected void H5(List list, String str, int i) {
        hideStatus();
        if (tf.a.b(list)) {
            if (this.e != this.d) {
                this.c.addData(list);
                this.c.loadMoreComplete();
                return;
            } else {
                this.a.setRefreshing(false);
                this.c.setNewData(list);
                this.c.disableLoadMoreIfNotFullPage(this.b);
                return;
            }
        }
        if (this.e != this.d) {
            if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                this.c.loadMoreEnd(true);
                return;
            } else {
                this.e--;
                this.c.loadMoreFail();
                return;
            }
        }
        this.c.setNewData((List) null);
        this.a.setRefreshing(false);
        this.b.smoothScrollToPosition(0);
        if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
            showNoData(i, str);
        } else {
            showNetworkErr();
        }
    }

    public boolean I5() {
        return true;
    }

    public boolean J5() {
        return true;
    }

    protected int K5() {
        return this.e;
    }

    public int L5() {
        return this.d;
    }

    protected void M5(Bundle bundle) {
    }

    protected abstract BaseQuickAdapter N5();

    protected void O5() {
    }

    public void P5() {
    }

    protected RecyclerView.LayoutManager Q5() {
        return new NoBugLinearLayoutManager(this.mContext);
    }

    protected void R5() {
    }

    protected boolean S5() {
        BaseQuickAdapter baseQuickAdapter = this.c;
        return baseQuickAdapter == null || tf.a.a(baseQuickAdapter.getData());
    }

    protected boolean T5() {
        BaseQuickAdapter baseQuickAdapter = this.c;
        return baseQuickAdapter != null && tf.a.b(baseQuickAdapter.getData());
    }

    protected void U5() {
    }

    public void V5() {
    }

    public void W5(boolean z) {
    }

    protected void X5(int i) {
        this.e = i;
    }

    public boolean Y5() {
        return false;
    }

    protected void Z5() {
        if (Y5()) {
            showLoading();
        } else if (J5()) {
            this.a.setRefreshing(true);
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return R.layout.layout_base_list;
    }

    public void initiate() {
        Z5();
        P5();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onDestroyView() {
        SwipeRefreshLayout swipeRefreshLayout = this.a;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setOnRefreshListener((SwipeRefreshLayout.j) null);
            this.a.clearAnimation();
            this.a = null;
        }
        BaseQuickAdapter baseQuickAdapter = this.c;
        if (baseQuickAdapter != null) {
            try {
                baseQuickAdapter.getData().clear();
            } catch (Exception unused) {
            }
            this.c.setOnItemClickListener((BaseQuickAdapter.OnItemClickListener) null);
            this.c.setOnItemChildClickListener((BaseQuickAdapter.OnItemChildClickListener) null);
            this.c = null;
        }
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.setAdapter((RecyclerView.Adapter) null);
            this.b.setLayoutManager((RecyclerView.LayoutManager) null);
            this.b.setRecyclerListener((RecyclerView.RecyclerListener) null);
            this.b.clearOnScrollListeners();
            this.b = null;
        }
        super.onDestroyView();
    }

    public void onFindViews() {
        if (getArguments() != null) {
            M5(getArguments());
        }
        this.e = this.d;
        this.a = this.mView.findViewById(R.id.srl_base_refresh);
        this.b = this.mView.findViewById(R.id.rv_base_list);
        R5();
        this.b.setHasFixedSize(true);
        this.a.setColorSchemeResources(new int[]{R.color.black});
        LinearLayoutManager linearLayoutManagerQ5 = Q5();
        if (linearLayoutManagerQ5 instanceof LinearLayoutManager) {
            linearLayoutManagerQ5.setRecycleChildrenOnDetach(true);
        }
        this.b.setLayoutManager(linearLayoutManagerQ5);
        if (this.b.getItemAnimator() != null) {
            this.b.getItemAnimator().setSupportsChangeAnimations(false);
        }
        BaseQuickAdapter baseQuickAdapterN5 = N5();
        this.c = baseQuickAdapterN5;
        baseQuickAdapterN5.setHasStableIds(true);
        this.b.setAdapter(this.c);
        E5();
        D5();
    }

    public void onLoadMoreRequested() {
        this.e++;
        V5();
        W5(false);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onReloadData() {
        this.e = this.d;
        Z5();
        U5();
    }

    public void onSetListener() {
        O5();
        SwipeRefreshLayout swipeRefreshLayout = this.a;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setOnRefreshListener(this);
            this.a.setEnabled(J5());
        }
        if (this.c != null) {
            boolean zI5 = I5();
            this.c.setEnableLoadMore(zI5);
            if (zI5) {
                this.c.setOnLoadMoreListener(this, this.b);
            }
        }
    }
}