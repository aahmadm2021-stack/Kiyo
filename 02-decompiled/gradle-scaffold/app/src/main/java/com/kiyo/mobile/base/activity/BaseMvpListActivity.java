package com.kiyo.mobile.base.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import f9.a;
import java.util.List;
import m9.a;

// Source file: SourceFile
// Generic Signature: <T:Lcom/chad/library/adapter/base/BaseQuickAdapter;V::Lcom/tongdaxing/erban/libcommon/base/a;P:Lcom/tongdaxing/xchat_core/BaseMvpPresenter<TV;>;>Lcom/kiyo/mobile/base/activity/BaseMvpActivity<TV;TP;>;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemClickListener;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemChildClickListener;Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;Lcom/chad/library/adapter/base/BaseQuickAdapter$RequestLoadMoreListener;
public abstract class BaseMvpListActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener, com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener, androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j, com.chad.library.adapter.base.BaseQuickAdapter$RequestLoadMoreListener {
    public com.chad.library.adapter.base.BaseQuickAdapter a;
    private int b;
    private int c;
    public int d;
    protected androidx.swiperefreshlayout.widget.SwipeRefreshLayout e;
    protected com.juxiao.androidx.widget.AppToolBar f;
    protected androidx.recyclerview.widget.RecyclerView g;

    public BaseMvpListActivity() {
        super();
        this.b = 1;
        this.c = 1;
        this.d = 20;
    }

    private void a2() {
        boolean v0 = this.W1();
        if (v0 != 0) {
            this.showLoading();
        } else {
            this.e.setRefreshing(1);
        }
    }

    private void l1() {
        return;
    }

    protected int C1() {
        return R.layout.activity_layout_base_list;
    }

    protected abstract com.chad.library.adapter.base.BaseQuickAdapter E1();

    protected androidx.recyclerview.widget.RecyclerView$LayoutManager F1() {
        NoBugLinearLayoutManager v0 = new NoBugLinearLayoutManager(this);
        return v0;
    }

    protected void H1() {
        return;
    }

    protected void I1() {
        return;
    }

    protected void K1() {
        this.a2();
        this.N1();
    }

    protected void L1() {
        View v0 = this.findViewById(R.id.srl_base_refresh);
        this.e = ((SwipeRefreshLayout) v0);
        View v0 = this.findViewById(R.id.toolbar);
        this.f = ((AppToolBar) v0);
        View v0 = this.findViewById(R.id.rv_base_list);
        this.g = ((RecyclerView) v0);
        this.I1();
        this.o1(this.f);
        String v1 = this.Q1();
        this.f.setTitle(v1);
        this.c = this.b;
        this.n1();
        int[] v1 = new int[]{R.color.black};
        this.e.setColorSchemeResources(v1);
        RecyclerView$LayoutManager v0 = this.F1();
        if ((v0 instanceof LinearLayoutManager) != 0) {
            ((LinearLayoutManager) v0).setRecycleChildrenOnDetach(1);
        }
        this.g.setLayoutManager(v0);
        RecyclerView$ItemAnimator v0 = this.g.getItemAnimator();
        if (v0 != 0) {
            RecyclerView$ItemAnimator v0 = this.g.getItemAnimator();
            ((DefaultItemAnimator) v0).setSupportsChangeAnimations(0);
        }
        BaseQuickAdapter v0 = this.E1();
        this.a = v0;
        v0.setHasStableIds(1);
        this.g.setAdapter(this.a);
        this.l1();
    }

    protected void M1(android.content.Intent p0) {
        return;
    }

    protected void N1() {
        return;
    }

    protected void O1() {
        return;
    }

    protected void P1(boolean p0) {
        return;
    }

    protected String Q1() {
        String v0 = this.getString(R.string.app_name);
        return v0;
    }

    public void U1(int p0) {
        this.c = p0;
    }

    public void V1(int p0) {
        this.b = p0;
    }

    public boolean W1() {
        return 0;
    }

    protected void Y1() {
        this.back(this.f);
        this.H1();
        if (this.e != 0) {
            this.e.setOnRefreshListener(this);
            boolean v1 = this.u1();
            this.e.setEnabled(v1);
        }
        if (this.a != 0) {
            boolean v0 = this.t1();
            this.a.setEnableLoadMore(v0);
            if (v0 != 0) {
                this.a.setOnLoadMoreListener(this, this.g);
            }
        }
    }

    public void m2() {
        this.c = this.b;
        this.O1();
        this.P1(1);
    }

    protected void n1() {
        return;
    }

    protected void o1(com.juxiao.androidx.widget.AppToolBar p0) {
        return;
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        int p0 = this.C1();
        this.setContentView(p0);
        Intent p0 = this.getIntent();
        this.M1(p0);
        this.L1();
        this.K1();
        this.Y1();
    }

    protected void onDestroy() {
        this.onDestroy();
        if (this.e != 0) {
            this.e.setOnRefreshListener(0);
            this.e.clearAnimation();
            this.e = 0;
        }
        if (this.g != 0) {
            this.g.setAdapter(0);
            this.g.setLayoutManager(0);
            this.g = 0;
        }
        if (this.a != 0) {
            List v0 = this.a.getData();
            v0.clear();
            this.a.setOnItemClickListener(0);
            this.a.setOnItemChildClickListener(0);
            this.a = 0;
        }
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        return;
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        return;
    }

    public void onLoadMoreRequested() {
        this.c = (this.c + 1);
        this.O1();
        this.P1(0);
    }

    public void onReloadData() {
        this.a2();
        this.N1();
    }

    protected boolean p1() {
        if (this.a != 0) {
            List v0 = this.a.getData();
            boolean v0 = a.a(v0);
            if (v0 != 0) {
            } else {
            } else {
            }
            return 1;
        }
    }

    protected void q1(java.util.List p0) {
        this.s1(p0, "", 0);
    }

    protected void r1(java.util.List p0, String p1) {
        this.s1(p0, p1, 0);
    }

    protected void s1(java.util.List p0, String p1, int p2) {
        this.hideStatus();
        boolean v0 = a.b(p0);
        if (v0 != 0) {
            if (this.c == this.b) {
                this.e.setRefreshing(0);
                this.a.setNewData(p0);
                this.a.disableLoadMoreIfNotFullPage(this.g);
            } else {
                this.a.addData(this.a);
                this.a.loadMoreComplete();
                if (this.c == this.b) {
                    this.a.setNewData(0);
                    this.e.setRefreshing(0);
                    boolean p0 = NetworkUtils.isNetworkStrictlyAvailable(this);
                    if (p0 != 0) {
                        this.showNoData(this.b, this.a);
                    } else {
                        this.showNetworkErr();
                        boolean p0 = NetworkUtils.isNetworkStrictlyAvailable(this);
                        if (p0 != 0) {
                            this.a.loadMoreEnd();
                        } else {
                            this.c = (this.c + -1);
                            this.a.loadMoreFail();
                        }
                    }
                }
            }
        }
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    protected boolean t1() {
        return 1;
    }

    protected boolean u1() {
        return 1;
    }

    public int w1() {
        return this.c;
    }

}