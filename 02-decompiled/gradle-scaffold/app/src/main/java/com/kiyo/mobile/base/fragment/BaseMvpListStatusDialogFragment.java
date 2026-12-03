package com.kiyo.mobile.base.fragment;

import android.view.View;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.bumptech.glide.k;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import h9.b;
import h9.g;
import java.util.List;
import m9.a;

// Source file: SourceFile
// Generic Signature: <T:Lcom/chad/library/adapter/base/BaseQuickAdapter;V::Lcom/tongdaxing/erban/libcommon/base/a;P:Lcom/tongdaxing/erban/libcommon/base/AbstractMvpPresenter<TV;>;>Lcom/kiyo/mobile/base/fragment/BaseMvpStatusDialogFragment<TV;TP;>;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemClickListener;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemChildClickListener;Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;Lcom/chad/library/adapter/base/BaseQuickAdapter$RequestLoadMoreListener;
public abstract class BaseMvpListStatusDialogFragment extends com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment implements com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener, com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener, androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j, com.chad.library.adapter.base.BaseQuickAdapter$RequestLoadMoreListener {
    public androidx.swiperefreshlayout.widget.SwipeRefreshLayout f;
    public androidx.recyclerview.widget.RecyclerView g;
    public com.chad.library.adapter.base.BaseQuickAdapter h;
    private int i;
    private int j;
    public int k;
    private androidx.recyclerview.widget.RecyclerView$OnScrollListener l;

    public BaseMvpListStatusDialogFragment() {
        super();
        this.i = 1;
        this.j = 1;
        this.k = 20;
        BaseMvpListStatusDialogFragment$a v0 = new BaseMvpListStatusDialogFragment$a(this);
        this.l = v0;
    }

    private void s4() {
        boolean v0 = this.r4();
        if (v0 != 0) {
            this.showLoading();
        } else {
            this.f.setRefreshing(1);
        }
    }

    protected void S3(android.view.View p0, android.os.Bundle p1) {
        this.j = this.i;
        View p1 = p0.findViewById(R.id.srl_base_refresh);
        this.f = ((SwipeRefreshLayout) p1);
        View p1 = p0.findViewById(R.id.rv_base_list);
        this.g = ((RecyclerView) p1);
        this.m4(p0);
        this.g.setHasFixedSize(1);
        int[] v0 = new int[]{R.color.black};
        this.f.setColorSchemeResources(v0);
        RecyclerView$LayoutManager p0 = this.k4();
        if ((p0 instanceof LinearLayoutManager) != 0) {
            ((LinearLayoutManager) p0).setRecycleChildrenOnDetach(1);
        }
        this.g.addOnScrollListener(this.l);
        this.g.setLayoutManager(p0);
        RecyclerView$ItemAnimator p0 = this.g.getItemAnimator();
        if (p0 != 0) {
            RecyclerView$ItemAnimator p0 = this.g.getItemAnimator();
            ((DefaultItemAnimator) p0).setSupportsChangeAnimations(0);
        }
        BaseQuickAdapter p0 = this.i4();
        this.h = p0;
        p0.setHasStableIds(1);
        this.g.setAdapter(this.h);
    }

    protected void V3() {
        this.s4();
        this.j4();
    }

    protected int W3() {
        return R.layout.layout_base_list;
    }

    protected void Y3() {
        this.l4();
        if (this.f != 0) {
            this.f.setOnRefreshListener(this);
            boolean v1 = this.g4();
            this.f.setEnabled(v1);
        }
        if (this.h != 0) {
            boolean v0 = this.f4();
            this.h.setEnableLoadMore(v0);
            if (v0 != 0) {
                this.h.setOnLoadMoreListener(this, this.g);
            }
        }
    }

    protected void c4(java.util.List p0) {
        this.e4(p0, "", 0);
    }

    protected void d4(java.util.List p0, String p1) {
        this.e4(p0, p1, 0);
    }

    protected void e4(java.util.List p0, String p1, int p2) {
        this.hideStatus();
        boolean v0 = a.b(p0);
        if (v0 != 0) {
            if (this.j == this.i) {
                this.f.setRefreshing(0);
                this.h.setNewData(p0);
                this.h.disableLoadMoreIfNotFullPage(this.g);
            } else {
                this.h.addData(this.h);
                this.h.loadMoreComplete();
                if (this.j == this.i) {
                    this.h.setNewData(0);
                    this.f.setRefreshing(0);
                    boolean p0 = NetworkUtils.isNetworkStrictlyAvailable(this.d);
                    if (p0 != 0) {
                        this.showNoData(this.i, this.h);
                    } else {
                        this.showNetworkErr();
                        boolean p0 = NetworkUtils.isNetworkStrictlyAvailable(this.d);
                        if (p0 != 0) {
                            this.h.loadMoreEnd(1);
                        } else {
                            this.j = (this.j - 1);
                            this.h.loadMoreFail();
                        }
                    }
                }
            }
        }
    }

    public boolean f4() {
        return 1;
    }

    public boolean g4() {
        return 1;
    }

    protected int h4() {
        return this.j;
    }

    protected abstract com.chad.library.adapter.base.BaseQuickAdapter i4();

    protected void j4() {
        return;
    }

    protected androidx.recyclerview.widget.RecyclerView$LayoutManager k4() {
        NoBugLinearLayoutManager v0 = new NoBugLinearLayoutManager(this.d);
        return v0;
    }

    protected void l4() {
        return;
    }

    public void m2() {
        this.j = this.i;
        this.p4();
    }

    protected void m4(android.view.View p0) {
        return;
    }

    protected boolean n4() {
        if (this.h != 0) {
            List v0 = this.h.getData();
            boolean v0 = a.a(v0);
            if (v0 != 0) {
            } else {
            } else {
            }
            return 1;
        }
    }

    protected void o4() {
        return;
    }

    public void onDestroyView() {
        this.onDestroyView();
        if (this.f != 0) {
            this.f.setOnRefreshListener(0);
            this.f.clearAnimation();
            this.f = 0;
        }
        if (this.g != 0) {
            this.g.setAdapter(0);
            this.g.setLayoutManager(0);
            this.g.removeOnScrollListener(this.l);
            this.g.setRecyclerListener(0);
            this.l = 0;
            this.g = 0;
        }
        if (this.h != 0) {
            List v0 = this.h.getData();
            v0.clear();
            this.h.setOnItemClickListener(0);
            this.h.setOnItemChildClickListener(0);
            this.h = 0;
        }
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        return;
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        return;
    }

    public void onLoadMoreRequested() {
        this.j = (this.j + 1);
        this.p4();
    }

    protected void onReloadData() {
        this.j = this.i;
        this.s4();
        this.o4();
    }

    public void p4() {
        return;
    }

    protected void q4(int p0) {
        this.j = p0;
    }

    public boolean r4() {
        return 0;
    }

    // === Inner / Anonymous Class: BaseMvpListStatusDialogFragment$a ===
    // Source file: SourceFile
    class BaseMvpListStatusDialogFragment$a extends androidx.recyclerview.widget.RecyclerView$OnScrollListener {
        final com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment a;

        BaseMvpListStatusDialogFragment$a(com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment p0) {
            this.a = p0;
            super();
        }

        public void onScrollStateChanged(androidx.recyclerview.widget.RecyclerView p0, int p1) {
            this.onScrollStateChanged(p0, p1);
            if (p1 == 0) {
                boolean p0 = this.a.checkActivityValid();
                if (p0 == 0) {
                    return;
                }
                g p0 = b.b(this.a.d);
                p0.y();
            } else {
                if (p1 != 1) {
                    if (p1 == 2) {
                        boolean p0 = this.a.checkActivityValid();
                        if (p0 == 0) {
                            return;
                        }
                        g p0 = b.b(this.a.d);
                        p0.x();
                    }
                }
            }
        }

    }
}
