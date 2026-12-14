package com.kiyo.mobile.ui.me.user.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.user.adapter.MedalWallAdapter;
import com.kiyo.mobile.ui.me.user.dialog.MedalInfoDetailDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.bean.user.MedalWallInfo;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;

@lf.b(MinePresenter.class)
public final class UserInfoMedalListFragment extends BaseMvpListFragment<MedalWallAdapter, rb.b, MinePresenter> implements rb.b, BaseQuickAdapter.OnItemClickListener {
    public static final a k = new a(null);
    private long g;
    private boolean h;
    private boolean i;
    private final kotlin.f j = kotlin.g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: com.kiyo.mobile.ui.me.user.fragment.f
        public final Object invoke() {
            return UserInfoMedalListFragment.c6(this.a);
        }
    });

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final UserInfoMedalListFragment a(boolean z, long j) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("IS_PREVIEW", z);
            bundle.putLong("UID", j);
            UserInfoMedalListFragment userInfoMedalListFragment = new UserInfoMedalListFragment();
            userInfoMedalListFragment.setArguments(bundle);
            return userInfoMedalListFragment;
        }

        private a() {
        }
    }

    public static final com.kiyo.mobile.ui.me.user.widget.e c6(UserInfoMedalListFragment userInfoMedalListFragment) {
        Context context = userInfoMedalListFragment.mContext;
        r.g(context, "mContext");
        return new com.kiyo.mobile.ui.me.user.widget.e(context, null, 0, 6, null);
    }

    private final com.kiyo.mobile.ui.me.user.widget.e d6() {
        return (com.kiyo.mobile.ui.me.user.widget.e) this.j.getValue();
    }

    public static final void f6(UserInfoMedalListFragment userInfoMedalListFragment, View view) {
        if (userInfoMedalListFragment.d6().a()) {
            userInfoMedalListFragment.onReloadData();
        }
    }

    @Override // rb.b
    public void C4(List list) {
        hideStatus();
        this.a.setRefreshing(false);
        ((MedalWallAdapter) this.c).loadMoreComplete();
        if (list == null || list.isEmpty()) {
            com.tongdaxing.erban.libcommon.ext.b.l(d6());
            if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                com.kiyo.mobile.ui.me.user.widget.e eVarD6 = d6();
                String string = getString(R.string.medal_no_data);
                r.g(string, "getString(...)");
                eVarD6.c(string);
            } else {
                d6().b();
            }
        } else {
            com.tongdaxing.erban.libcommon.ext.b.h(d6());
        }
        ((MedalWallAdapter) this.c).setNewData(list);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public boolean I5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void O5() {
        ((MedalWallAdapter) this.c).setOnItemClickListener(this);
        d6().setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.fragment.g
            public final void onClick(View view) {
                UserInfoMedalListFragment.f6(this.a, view);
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
        getMvpPresenter().M(this.g);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public MedalWallAdapter N5() {
        MedalWallAdapter medalWallAdapter = new MedalWallAdapter();
        com.tongdaxing.erban.libcommon.ext.b.h(d6());
        medalWallAdapter.addFooterView(d6());
        return medalWallAdapter;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onDestroyView() {
        super.onDestroyView();
        MedalWallAdapter medalWallAdapter = (MedalWallAdapter) this.c;
        if (medalWallAdapter != null) {
            medalWallAdapter.removeFooterView(d6());
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        this.h = bundle != null ? bundle.getBoolean("IS_PREVIEW", false) : false;
        this.g = bundle != null ? bundle.getLong("UID", 0L) : 0L;
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        MedalWallInfo medalWallInfo;
        if (S5() || this.h || this.i || (medalWallInfo = (MedalWallInfo) ((MedalWallAdapter) this.c).getData().get(i)) == null) {
            return;
        }
        showDialogFragment((DialogFragment) MedalInfoDetailDialog.p.a(this.g, String.valueOf(medalWallInfo.getId()), medalWallInfo.getGrade(), medalWallInfo.getType()));
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        getMvpPresenter().M(this.g);
    }
}