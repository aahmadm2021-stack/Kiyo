package com.kiyo.mobile.base.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import java.util.List;
import m9.a;

// Source file: SourceFile
// Generic Signature: <T:Lcom/chad/library/adapter/base/BaseQuickAdapter;V::Lcom/tongdaxing/erban/libcommon/base/a;P:Lcom/tongdaxing/erban/libcommon/base/AbstractMvpPresenter<TV;>;>Lcom/kiyo/mobile/base/fragment/BaseMvpFragment<TV;TP;>;Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;Lcom/chad/library/adapter/base/BaseQuickAdapter$RequestLoadMoreListener;
public abstract class BaseMvpListFragment extends com.kiyo.mobile.base.fragment.BaseMvpFragment implements androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j, com.chad.library.adapter.base.BaseQuickAdapter$RequestLoadMoreListener {
    public androidx.swiperefreshlayout.widget.SwipeRefreshLayout a;
    public androidx.recyclerview.widget.RecyclerView b;
    public com.chad.library.adapter.base.BaseQuickAdapter c;
    private int d;
    private int e;
    public int f;

    public BaseMvpListFragment() {
        super();
        this.d = 1;
        this.e = 1;
        this.f = 20;
    }

    protected void P3() {
        return;
    }

    public void Q3() {
        return;
    }

    protected void R3(java.util.List p0) {
        this.T3(p0, "", 0);
    }

    protected void S3(java.util.List p0, String p1) {
        this.T3(p0, p1, 0);
    }

    protected void T3(java.util.List p0, String p1, int p2) {
        this.hideStatus();
        boolean v0 = a.b(p0);
        if (v0 != 0) {
            if (this.e == this.d) {
                this.a.setRefreshing(0);
                this.c.setNewData(p0);
                this.c.disableLoadMoreIfNotFullPage(this.b);
            } else {
                this.c.addData(this.c);
                this.c.loadMoreComplete();
                if (this.e == this.d) {
                    this.c.setNewData(0);
                    this.a.setRefreshing(0);
                    this.b.smoothScrollToPosition(0);
                    boolean p0 = NetworkUtils.isNetworkStrictlyAvailable(this.mContext);
                    if (p0 != 0) {
                        this.showNoData(this.d, this.c);
                    } else {
                        this.showNetworkErr();
                        boolean p0 = NetworkUtils.isNetworkStrictlyAvailable(this.mContext);
                        if (p0 != 0) {
                            this.c.loadMoreEnd(1);
                        } else {
                            this.e = (this.e - 1);
                            this.c.loadMoreFail();
                        }
                    }
                }
            }
        }
    }

    public boolean U3() {
        return 1;
    }

    public boolean V3() {
        return 1;
    }

    protected int W3() {
        return this.e;
    }

    protected void X3(android.os.Bundle p0) {
        return;
    }

    protected abstract com.chad.library.adapter.base.BaseQuickAdapter Y3();

    protected void Z3() {
        return;
    }

    public void a4() {
        return;
    }

    protected androidx.recyclerview.widget.RecyclerView$LayoutManager b4() {
        NoBugLinearLayoutManager v0 = new NoBugLinearLayoutManager(this.mContext);
        return v0;
    }

    protected void c4() {
        return;
    }

    protected boolean d4() {
        if (this.c != 0) {
            List v0 = this.c.getData();
            boolean v0 = a.a(v0);
            if (v0 != 0) {
            } else {
            } else {
            }
            return 1;
        }
    }

    protected boolean e4() {
        if (this.c != 0) {
            List v0 = this.c.getData();
            boolean v0 = a.b(v0);
            if (v0 != 0) {
            } else {
            }
            return 0;
        }
    }

    protected void f4() {
        return;
    }

    public void g4() {
        return;
    }

    public int getRootLayoutId() {
        return R.layout.layout_base_list;
    }

    public void h4(boolean p0) {
        return;
    }

    protected void i4(int p0) {
        this.e = p0;
    }

    public void initiate() {
        this.k4();
        this.a4();
    }

    public boolean j4() {
        return 0;
    }

    protected void k4() {
        boolean v0 = this.j4();
        if (v0 != 0) {
            this.showLoading();
        } else {
            boolean v0 = this.V3();
            if (v0 != 0) {
                this.a.setRefreshing(1);
            }
        }
    }

    public void m2() {
        this.e = this.d;
        this.g4();
        this.h4(1);
    }

    public void onDestroyView() {
        if (this.a != 0) {
            this.a.setOnRefreshListener(0);
            this.a.clearAnimation();
            this.a = 0;
        }
        if (this.c != 0) {
            try {
                List v0 = this.c.getData();
                v0.clear();
            }
            catch (Exception e) {
                this.c.setOnItemClickListener(0);
                this.c.setOnItemChildClickListener(0);
                this.c = 0;
                if (this.b != 0) {
                    this.b.setAdapter(0);
                    this.b.setLayoutManager(0);
                    this.b.setRecyclerListener(0);
                    this.b.clearOnScrollListeners();
                    this.b = 0;
                }
                this.onDestroyView();
            }
        }
    }

    public void onFindViews() {
        Bundle v0 = this.getArguments();
        if (v0 != 0) {
            Bundle v0 = this.getArguments();
            this.X3(v0);
        }
        this.e = this.d;
        View v0 = this.mView.findViewById(R.id.srl_base_refresh);
        this.a = ((SwipeRefreshLayout) v0);
        View v0 = this.mView.findViewById(R.id.rv_base_list);
        this.b = ((RecyclerView) v0);
        this.c4();
        this.b.setHasFixedSize(1);
        int[] v2 = new int[]{R.color.black};
        this.a.setColorSchemeResources(v2);
        RecyclerView$LayoutManager v0 = this.b4();
        if ((v0 instanceof LinearLayoutManager) != 0) {
            ((LinearLayoutManager) v0).setRecycleChildrenOnDetach(1);
        }
        this.b.setLayoutManager(v0);
        RecyclerView$ItemAnimator v0 = this.b.getItemAnimator();
        if (v0 != 0) {
            RecyclerView$ItemAnimator v0 = this.b.getItemAnimator();
            ((DefaultItemAnimator) v0).setSupportsChangeAnimations(0);
        }
        BaseQuickAdapter v0 = this.Y3();
        this.c = v0;
        v0.setHasStableIds(1);
        this.b.setAdapter(this.c);
        this.Q3();
        this.P3();
    }

    public void onLoadMoreRequested() {
        this.e = (this.e + 1);
        this.g4();
        this.h4(0);
    }

    public void onReloadData() {
        this.e = this.d;
        this.k4();
        this.f4();
    }

    public void onSetListener() {
        this.Z3();
        if (this.a != 0) {
            this.a.setOnRefreshListener(this);
            boolean v1 = this.V3();
            this.a.setEnabled(v1);
        }
        if (this.c != 0) {
            boolean v0 = this.U3();
            this.c.setEnableLoadMore(v0);
            if (v0 != 0) {
                this.c.setOnLoadMoreListener(this, this.b);
            }
        }
    }

}