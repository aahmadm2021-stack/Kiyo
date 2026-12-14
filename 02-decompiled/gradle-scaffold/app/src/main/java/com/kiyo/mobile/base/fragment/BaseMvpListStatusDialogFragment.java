package com.kiyo.mobile.base.fragment;

import android.os.Bundle;
import android.view.View;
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

public abstract class BaseMvpListStatusDialogFragment<T extends BaseQuickAdapter, V extends com.tongdaxing.erban.libcommon.base.a, P extends AbstractMvpPresenter<V>> extends BaseMvpStatusDialogFragment<V, P> implements BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener, SwipeRefreshLayout.j, BaseQuickAdapter.RequestLoadMoreListener {
    public SwipeRefreshLayout g;
    public RecyclerView h;
    public BaseQuickAdapter i;
    private int j = 1;
    private int k = 1;
    public int l = 20;
    private RecyclerView.OnScrollListener m = new a();

    class a extends RecyclerView.OnScrollListener {
        a() {
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0) {
                if (BaseMvpListStatusDialogFragment.this.checkActivityValid()) {
                    of.b.b(BaseMvpListStatusDialogFragment.this.d).r();
                }
            } else if ((i == 1 || i == 2) && BaseMvpListStatusDialogFragment.this.checkActivityValid()) {
                of.b.b(BaseMvpListStatusDialogFragment.this.d).q();
            }
        }
    }

    private void h6() {
        if (g6()) {
            showLoading();
        } else {
            this.g.setRefreshing(true);
        }
    }

    public void A1() {
        this.k = this.j;
        e6();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void G5(View view, Bundle bundle) {
        this.k = this.j;
        this.g = view.findViewById(R.id.srl_base_refresh);
        this.h = view.findViewById(R.id.rv_base_list);
        b6(view);
        this.h.setHasFixedSize(true);
        this.g.setColorSchemeResources(new int[]{R.color.black});
        LinearLayoutManager linearLayoutManagerZ5 = Z5();
        if (linearLayoutManagerZ5 instanceof LinearLayoutManager) {
            linearLayoutManagerZ5.setRecycleChildrenOnDetach(true);
        }
        this.h.addOnScrollListener(this.m);
        this.h.setLayoutManager(linearLayoutManagerZ5);
        if (this.h.getItemAnimator() != null) {
            this.h.getItemAnimator().setSupportsChangeAnimations(false);
        }
        BaseQuickAdapter baseQuickAdapterX5 = X5();
        this.i = baseQuickAdapterX5;
        baseQuickAdapterX5.setHasStableIds(true);
        this.h.setAdapter(this.i);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void K5() {
        h6();
        Y5();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.layout_base_list;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void N5() {
        a6();
        SwipeRefreshLayout swipeRefreshLayout = this.g;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setOnRefreshListener(this);
            this.g.setEnabled(V5());
        }
        if (this.i != null) {
            boolean zU5 = U5();
            this.i.setEnableLoadMore(zU5);
            if (zU5) {
                this.i.setOnLoadMoreListener(this, this.h);
            }
        }
    }

    protected void R5(List list) {
        T5(list, "", 0);
    }

    protected void S5(List list, String str) {
        T5(list, str, 0);
    }

    protected void T5(List list, String str, int i) {
        hideStatus();
        if (tf.a.b(list)) {
            if (this.k != this.j) {
                this.i.addData(list);
                this.i.loadMoreComplete();
                return;
            } else {
                this.g.setRefreshing(false);
                this.i.setNewData(list);
                this.i.disableLoadMoreIfNotFullPage(this.h);
                return;
            }
        }
        if (this.k != this.j) {
            if (NetworkUtils.isNetworkStrictlyAvailable(this.d)) {
                this.i.loadMoreEnd(true);
                return;
            } else {
                this.k--;
                this.i.loadMoreFail();
                return;
            }
        }
        this.i.setNewData((List) null);
        this.g.setRefreshing(false);
        if (NetworkUtils.isNetworkStrictlyAvailable(this.d)) {
            showNoData(i, str);
        } else {
            showNetworkErr();
        }
    }

    public boolean U5() {
        return true;
    }

    public boolean V5() {
        return true;
    }

    protected int W5() {
        return this.k;
    }

    protected abstract BaseQuickAdapter X5();

    protected void Y5() {
    }

    protected RecyclerView.LayoutManager Z5() {
        return new NoBugLinearLayoutManager(this.d);
    }

    protected void a6() {
    }

    protected void b6(View view) {
    }

    protected boolean c6() {
        BaseQuickAdapter baseQuickAdapter = this.i;
        return baseQuickAdapter == null || tf.a.a(baseQuickAdapter.getData());
    }

    protected void d6() {
    }

    public void e6() {
    }

    protected void f6(int i) {
        this.k = i;
    }

    public boolean g6() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    public void onDestroyView() {
        super.onDestroyView();
        SwipeRefreshLayout swipeRefreshLayout = this.g;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setOnRefreshListener((SwipeRefreshLayout.j) null);
            this.g.clearAnimation();
            this.g = null;
        }
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            recyclerView.setAdapter((RecyclerView.Adapter) null);
            this.h.setLayoutManager((RecyclerView.LayoutManager) null);
            this.h.removeOnScrollListener(this.m);
            this.h.setRecyclerListener((RecyclerView.RecyclerListener) null);
            this.m = null;
            this.h = null;
        }
        BaseQuickAdapter baseQuickAdapter = this.i;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.getData().clear();
            this.i.setOnItemClickListener((BaseQuickAdapter.OnItemClickListener) null);
            this.i.setOnItemChildClickListener((BaseQuickAdapter.OnItemChildClickListener) null);
            this.i = null;
        }
    }

    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    public void onLoadMoreRequested() {
        this.k++;
        e6();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void onReloadData() {
        this.k = this.j;
        h6();
        d6();
    }
}