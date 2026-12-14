package com.kiyo.mobile.ui.me.shopping.fragment;

import android.content.Context;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.shopping.DressUpPresenter;
import com.kiyo.mobile.ui.me.shopping.adapter.FriendsGiveGoodsAdapter;
import com.kiyo.mobile.utils.h;
import com.netease.nim.uikit.R;
import com.netease.nimlib.sdk.uinfo.model.NimUserInfo;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;

@b(DressUpPresenter.class)
public final class GiveGoodsFriendsFragment extends BaseMvpListFragment<FriendsGiveGoodsAdapter, ob.a, DressUpPresenter> implements ob.a, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener {
    public static final a h = new a(null);
    private nb.a g;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final GiveGoodsFriendsFragment a() {
            return new GiveGoodsFriendsFragment();
        }

        private a() {
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public boolean I5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void O5() {
        ((FriendsGiveGoodsAdapter) this.c).setOnItemClickListener(this);
        ((FriendsGiveGoodsAdapter) this.c).setOnItemChildClickListener(this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void U5() {
        G5(getMvpPresenter().getFriendsList(), getString(R.string.no_frenids_text));
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void V5() {
        G5(getMvpPresenter().getFriendsList(), getString(R.string.no_frenids_text));
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public FriendsGiveGoodsAdapter N5() {
        return new FriendsGiveGoodsAdapter();
    }

    public final void b6(nb.a aVar) {
        this.g = aVar;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onDestroyView() {
        this.g = null;
        super.onDestroyView();
    }

    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        NimUserInfo nimUserInfo;
        nb.a aVar;
        List data = ((FriendsGiveGoodsAdapter) this.c).getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (nimUserInfo = (NimUserInfo) data.get(i)) == null || (aVar = this.g) == null) {
            return;
        }
        String account = nimUserInfo.getAccount();
        r.g(account, "getAccount(...)");
        String name = nimUserInfo.getName();
        r.g(name, "getName(...)");
        aVar.a(account, name);
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        NimUserInfo nimUserInfo;
        List data = ((FriendsGiveGoodsAdapter) this.c).getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (nimUserInfo = (NimUserInfo) data.get(i)) == null) {
            return;
        }
        Context context = this.mContext;
        String account = nimUserInfo.getAccount();
        r.g(account, "getAccount(...)");
        h.c(context, Long.parseLong(account));
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        G5(getMvpPresenter().getFriendsList(), getString(R.string.no_frenids_text));
    }
}