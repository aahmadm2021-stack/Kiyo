package com.kiyo.mobile.ui.me.user.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.user.adapter.DressUpWallAdapter;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;

@lf.b(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Store Buyer / Gifter vs Wearer (Frames & Entrances)
 */
public final class UserInfoDressUpListFragment extends BaseMvpListFragment<DressUpWallAdapter, rb.b, MinePresenter> implements rb.b, BaseQuickAdapter.OnItemClickListener {
    public static final a m = new a(null);
    private long g;
    private boolean h;
    private boolean i;
    private int j;
    private c k;
    private final kotlin.f l = kotlin.g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: com.kiyo.mobile.ui.me.user.fragment.b
        public final Object invoke() {
            return UserInfoDressUpListFragment.e6(this.a);
        }
    });

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final UserInfoDressUpListFragment a(boolean z, int i, long j) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("IS_PREVIEW", z);
            bundle.putInt("DRESS_TYPE", i);
            bundle.putLong("UID", j);
            UserInfoDressUpListFragment userInfoDressUpListFragment = new UserInfoDressUpListFragment();
            userInfoDressUpListFragment.setArguments(bundle);
            return userInfoDressUpListFragment;
        }

        private a() {
        }
    }

    public static final com.kiyo.mobile.ui.me.user.widget.e e6(UserInfoDressUpListFragment userInfoDressUpListFragment) {
        Context context = userInfoDressUpListFragment.mContext;
        r.g(context, "mContext");
        return new com.kiyo.mobile.ui.me.user.widget.e(context, null, 0, 6, null);
    }

    private final com.kiyo.mobile.ui.me.user.widget.e f6() {
        return (com.kiyo.mobile.ui.me.user.widget.e) this.l.getValue();
    }

    public static final void h6(UserInfoDressUpListFragment userInfoDressUpListFragment, View view) {
        if (userInfoDressUpListFragment.f6().a()) {
            userInfoDressUpListFragment.onReloadData();
        }
    }

    @Override // rb.b
    public void A3(List list) {
        d6(list);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public boolean I5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void O5() {
        ((DressUpWallAdapter) this.c).setOnItemClickListener(this);
        f6().setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.fragment.a
            public final void onClick(View view) {
                UserInfoDressUpListFragment.h6(this.a, view);
            }
        });
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected RecyclerView.LayoutManager Q5() {
        Context context = this.mContext;
        r.g(context, "mContext");
        return new NoBugGridLayoutManager(context, 4, 0, false, 12, null);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void R5() {
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void U5() {
        getMvpPresenter().K(this.j, String.valueOf(this.g));
    }

    @Override // rb.b
    public void W0(List list) {
        d6(list);
    }

    public final void c6(c cVar) {
        r.h(cVar, "delegate");
        this.k = cVar;
    }

    public final void d6(List list) {
        hideStatus();
        this.a.setRefreshing(false);
        ((DressUpWallAdapter) this.c).loadMoreComplete();
        if (list == null || list.isEmpty()) {
            com.tongdaxing.erban.libcommon.ext.b.l(f6());
            if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                com.kiyo.mobile.ui.me.user.widget.e eVarF6 = f6();
                String string = getString(R.string.receive_gifts_empty);
                r.g(string, "getString(...)");
                eVarF6.c(string);
            } else {
                f6().b();
            }
        } else {
            com.tongdaxing.erban.libcommon.ext.b.h(f6());
        }
        ((DressUpWallAdapter) this.c).setNewData(list);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public DressUpWallAdapter N5() {
        DressUpWallAdapter dressUpWallAdapter = new DressUpWallAdapter(this.j);
        com.tongdaxing.erban.libcommon.ext.b.h(f6());
        dressUpWallAdapter.addFooterView(f6());
        return dressUpWallAdapter;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onDestroyView() {
        super.onDestroyView();
        DressUpWallAdapter dressUpWallAdapter = (DressUpWallAdapter) this.c;
        if (dressUpWallAdapter != null) {
            dressUpWallAdapter.removeFooterView(f6());
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        this.h = bundle != null ? bundle.getBoolean("IS_PREVIEW", false) : false;
        this.j = bundle != null ? bundle.getInt("DRESS_TYPE", 0) : 0;
        this.g = bundle != null ? bundle.getLong("UID", 0L) : 0L;
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (S5() || this.h || this.i) {
            return;
        }
        DressUpInfo dressUpInfo = (DressUpInfo) ((DressUpWallAdapter) this.c).getData().get(i);
        c cVar = this.k;
        if (cVar != null) {
            r.e(dressUpInfo);
            cVar.m0(dressUpInfo, this.j);
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        getMvpPresenter().K(this.j, String.valueOf(this.g));
    }
}