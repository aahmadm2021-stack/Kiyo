package com.kiyo.mobile.ui.me.user.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.user.adapter.GiftWallAdapter;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;

@lf.b(MinePresenter.class)
public final class UserInfoGiftListFragment extends BaseMvpListFragment<GiftWallAdapter, rb.b, MinePresenter> implements rb.b {
    public static final a k = new a(null);
    private long g;
    private boolean h;
    private boolean i;
    private final kotlin.f j = kotlin.g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: com.kiyo.mobile.ui.me.user.fragment.d
        public final Object invoke() {
            return UserInfoGiftListFragment.c6(this.a);
        }
    });

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final UserInfoGiftListFragment a(boolean z, boolean z2, long j) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("IS_MYSELF", z);
            bundle.putBoolean("IS_PREVIEW", z2);
            bundle.putLong("UID", j);
            UserInfoGiftListFragment userInfoGiftListFragment = new UserInfoGiftListFragment();
            userInfoGiftListFragment.setArguments(bundle);
            return userInfoGiftListFragment;
        }

        private a() {
        }
    }

    public static final com.kiyo.mobile.ui.me.user.widget.e c6(UserInfoGiftListFragment userInfoGiftListFragment) {
        Context context = userInfoGiftListFragment.mContext;
        r.g(context, "mContext");
        return new com.kiyo.mobile.ui.me.user.widget.e(context, null, 0, 6, null);
    }

    private final com.kiyo.mobile.ui.me.user.widget.e d6() {
        return (com.kiyo.mobile.ui.me.user.widget.e) this.j.getValue();
    }

    public static final void f6(UserInfoGiftListFragment userInfoGiftListFragment, View view) {
        if (userInfoGiftListFragment.d6().a()) {
            userInfoGiftListFragment.onReloadData();
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public boolean I5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void O5() {
        d6().setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.fragment.e
            public final void onClick(View view) {
                UserInfoGiftListFragment.f6(this.a, view);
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
        getMvpPresenter().h0(this.g, this.i);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public GiftWallAdapter N5() {
        GiftWallAdapter giftWallAdapter = new GiftWallAdapter();
        com.tongdaxing.erban.libcommon.ext.b.h(d6());
        giftWallAdapter.addFooterView(d6());
        return giftWallAdapter;
    }

    @Override // rb.b
    public void o5(List list) {
        hideStatus();
        this.a.setRefreshing(false);
        this.c.loadMoreComplete();
        if (list == null || list.isEmpty()) {
            com.tongdaxing.erban.libcommon.ext.b.l(d6());
            if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                com.kiyo.mobile.ui.me.user.widget.e eVarD6 = d6();
                String string = getString(R.string.receive_gifts_empty);
                r.g(string, "getString(...)");
                eVarD6.c(string);
            } else {
                d6().b();
            }
        } else {
            com.tongdaxing.erban.libcommon.ext.b.h(d6());
        }
        this.c.setNewData(list);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onDestroyView() {
        super.onDestroyView();
        GiftWallAdapter giftWallAdapter = this.c;
        if (giftWallAdapter != null) {
            giftWallAdapter.removeFooterView(d6());
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        this.i = bundle != null ? bundle.getBoolean("IS_MYSELF", false) : false;
        this.h = bundle != null ? bundle.getBoolean("IS_PREVIEW", false) : false;
        this.g = bundle != null ? bundle.getLong("UID", 0L) : 0L;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        getMvpPresenter().h0(this.g, this.i);
    }
}