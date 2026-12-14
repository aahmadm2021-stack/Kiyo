package com.kiyo.mobile.base.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import java.util.List;

public abstract class BaseMvpListActivity<T extends BaseQuickAdapter, V extends com.tongdaxing.erban.libcommon.base.a, P extends BaseMvpPresenter<V>> extends BaseMvpActivity<V, P> implements BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener, SwipeRefreshLayout.j, BaseQuickAdapter.RequestLoadMoreListener {
    public BaseQuickAdapter a;
    private int b = 1;
    private int c = 1;
    public int d = 20;
    protected SwipeRefreshLayout e;
    protected AppToolBar f;
    protected RecyclerView g;

    private void j1() {
    }

    private void t2() {
        if (r2()) {
            showLoading();
        } else {
            this.e.setRefreshing(true);
        }
    }

    public void A1() {
        this.c = this.b;
        h2();
        k2(true);
    }

    public int B1() {
        return this.c;
    }

    public int C1() {
        return this.b;
    }

    protected int H1() {
        return R.layout.activity_layout_base_list;
    }

    protected abstract BaseQuickAdapter J1();

    protected RecyclerView.LayoutManager O1() {
        return new NoBugLinearLayoutManager(this);
    }

    protected void Q1() {
    }

    protected void Y1() {
    }

    protected void b2() {
        t2();
        e2();
    }

    protected void c2() {
        this.e = findViewById(R.id.srl_base_refresh);
        this.f = findViewById(R.id.toolbar);
        this.g = findViewById(R.id.rv_base_list);
        Y1();
        l1(this.f);
        this.f.setTitle(l2());
        this.c = this.b;
        k1();
        this.e.setColorSchemeResources(new int[]{R.color.black});
        LinearLayoutManager linearLayoutManagerO1 = O1();
        if (linearLayoutManagerO1 instanceof LinearLayoutManager) {
            linearLayoutManagerO1.setRecycleChildrenOnDetach(true);
        }
        this.g.setLayoutManager(linearLayoutManagerO1);
        if (this.g.getItemAnimator() != null) {
            this.g.getItemAnimator().setSupportsChangeAnimations(false);
        }
        BaseQuickAdapter baseQuickAdapterJ1 = J1();
        this.a = baseQuickAdapterJ1;
        baseQuickAdapterJ1.setHasStableIds(true);
        this.g.setAdapter(this.a);
        j1();
    }

    protected void d2(Intent intent) {
    }

    protected void e2() {
    }

    protected void h2() {
    }

    protected void k1() {
    }

    protected void k2(boolean z) {
    }

    protected void l1(AppToolBar appToolBar) {
    }

    protected String l2() {
        return getString(R.string.app_name);
    }

    protected boolean m1() {
        BaseQuickAdapter baseQuickAdapter = this.a;
        return baseQuickAdapter == null || tf.a.a(baseQuickAdapter.getData());
    }

    protected void n1(List list) {
        s1(list, "", 0);
    }

    public void n2(int i) {
        this.c = i;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(H1());
        d2(getIntent());
        c2();
        b2();
        s2();
    }

    protected void onDestroy() {
        super.onDestroy();
        SwipeRefreshLayout swipeRefreshLayout = this.e;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setOnRefreshListener((SwipeRefreshLayout.j) null);
            this.e.clearAnimation();
            this.e = null;
        }
        RecyclerView recyclerView = this.g;
        if (recyclerView != null) {
            recyclerView.setAdapter((RecyclerView.Adapter) null);
            this.g.setLayoutManager((RecyclerView.LayoutManager) null);
            this.g = null;
        }
        BaseQuickAdapter baseQuickAdapter = this.a;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.getData().clear();
            this.a.setOnItemClickListener((BaseQuickAdapter.OnItemClickListener) null);
            this.a.setOnItemChildClickListener((BaseQuickAdapter.OnItemChildClickListener) null);
            this.a = null;
        }
    }

    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    public void onLoadMoreRequested() {
        this.c++;
        h2();
        k2(false);
    }

    public void onReloadData() {
        t2();
        e2();
    }

    protected void r1(List list, String str) {
        s1(list, str, 0);
    }

    public boolean r2() {
        return false;
    }

    protected void s1(List list, String str, int i) {
        hideStatus();
        if (tf.a.b(list)) {
            if (this.c != this.b) {
                this.a.addData(list);
                this.a.loadMoreComplete();
                return;
            } else {
                this.e.setRefreshing(false);
                this.a.setNewData(list);
                this.a.disableLoadMoreIfNotFullPage(this.g);
                return;
            }
        }
        if (this.c != this.b) {
            if (NetworkUtils.isNetworkStrictlyAvailable(this)) {
                this.a.loadMoreEnd();
                return;
            } else {
                this.c--;
                this.a.loadMoreFail();
                return;
            }
        }
        this.a.setNewData((List) null);
        this.e.setRefreshing(false);
        if (NetworkUtils.isNetworkStrictlyAvailable(this)) {
            showNoData(i, str);
        } else {
            showNetworkErr();
        }
    }

    protected void s2() {
        back(this.f);
        Q1();
        SwipeRefreshLayout swipeRefreshLayout = this.e;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setOnRefreshListener(this);
            this.e.setEnabled(y1());
        }
        if (this.a != null) {
            boolean zW1 = w1();
            this.a.setEnableLoadMore(zW1);
            if (zW1) {
                this.a.setOnLoadMoreListener(this, this.g);
            }
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    protected boolean w1() {
        return true;
    }

    protected boolean y1() {
        return true;
    }
}