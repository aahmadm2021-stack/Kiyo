package com.zhpan.bannerview;

import aa.c;
import aa.d;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import ea.a;
import java.util.ArrayList;
import java.util.List;

// Source file: SourceFile
public abstract class a extends androidx.recyclerview.widget.RecyclerView$Adapter {
    protected java.util.List a;
    private boolean b;
    private com.zhpan.bannerview.BannerViewPager$b c;

    public a() {
        super();
        ArrayList v0 = new ArrayList();
        this.a = v0;
    }

    public static void e(com.zhpan.bannerview.a p0, aa.d p1, android.view.View p2) {
        p0.j(p1, p2);
    }

    private void j(aa.d p0, android.view.View p1) {
        int v0 = p0.getAdapterPosition();
        if (this.c != 0) {
            if (v0 != -1) {
                int p0 = p0.getAdapterPosition();
                int v0 = this.h();
                int p0 = a.c(p0, v0);
                this.c.a(p1, p0);
            }
        }
    }

    protected abstract void f(aa.d p0, Object p1, int p2, int p3);

    public aa.d g(android.view.ViewGroup p0, android.view.View p1, int p2) {
        d p0 = new d(p1);
        return p0;
    }

    java.util.List getData() {
        return this.a;
    }

    public final int getItemCount() {
        if (this.b != 0) {
            int v0 = this.h();
            if (v0 > 1) {
                return 1000;
            }
        }
        int v0 = this.h();
        return v0;
    }

    public final int getItemViewType(int p0) {
        int v0 = this.h();
        int p0 = a.c(p0, v0);
        int p0 = this.i(p0);
        return p0;
    }

    public abstract int getLayoutId(int p0);

    int h() {
        int v0 = this.a.size();
        return v0;
    }

    protected int i(int p0) {
        return 0;
    }

    public final void k(aa.d p0, int p1) {
        int v0 = this.h();
        int p1 = a.c(p1, v0);
        Object v0 = this.a.get(p1);
        int v1 = this.h();
        this.f(p0, v0, p1, v1);
    }

    public final aa.d l(android.view.ViewGroup p0, int p1) {
        Context v0 = p0.getContext();
        LayoutInflater v0 = LayoutInflater.from(v0);
        int v1 = this.getLayoutId(p1);
        View v0 = v0.inflate(v1, p0, 0);
        d p0 = this.g(p0, v0, p1);
        c p1 = new c(this, p0);
        v0.setOnClickListener(p1);
        return p0;
    }

    void m(boolean p0) {
        this.b = p0;
    }

    void n(com.zhpan.bannerview.BannerViewPager$b p0) {
        this.c = p0;
    }

    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p0, int p1) {
        this.k(((d) p0), p1);
    }

    public androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p0, int p1) {
        d p0 = this.l(p0, p1);
        return p0;
    }

    void setData(java.util.List p0) {
        if (p0 != 0) {
            this.a.clear();
            this.a.addAll(p0);
        }
    }

}