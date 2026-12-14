package com.kiyo.mobile.ui.me.shopping.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.shopping.DressUpPresenter;
import com.kiyo.mobile.ui.me.shopping.adapter.AttentionGiveGoodsAdapter;
import com.kiyo.mobile.utils.h;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.bean.user.AttentionInfo;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;

@b(DressUpPresenter.class)
public final class GiveGoodsAttentionFragment extends BaseMvpListFragment<AttentionGiveGoodsAdapter, ob.a, DressUpPresenter> implements ob.a, BaseQuickAdapter.OnItemChildClickListener, BaseQuickAdapter.OnItemClickListener {
    public static final a h = new a(null);
    private nb.a g;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final GiveGoodsAttentionFragment a() {
            return new GiveGoodsAttentionFragment();
        }

        private a() {
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void O5() {
        ((AttentionGiveGoodsAdapter) this.c).setOnItemClickListener(this);
        ((AttentionGiveGoodsAdapter) this.c).setOnItemChildClickListener(this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void U5() {
        getMvpPresenter().getAttentionList(K5());
    }

    @Override // ob.a
    public void V0(List list) {
        G5(list, getString(R.string.no_attention_user_text));
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void V5() {
        getMvpPresenter().getAttentionList(K5());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public AttentionGiveGoodsAdapter N5() {
        return new AttentionGiveGoodsAdapter();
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
        AttentionInfo attentionInfo;
        nb.a aVar;
        List data = ((AttentionGiveGoodsAdapter) this.c).getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (attentionInfo = (AttentionInfo) data.get(i)) == null || (aVar = this.g) == null) {
            return;
        }
        String strValueOf = String.valueOf(attentionInfo.uid);
        String str = attentionInfo.nick;
        r.g(str, "nick");
        aVar.a(strValueOf, str);
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AttentionInfo attentionInfo;
        List data = ((AttentionGiveGoodsAdapter) this.c).getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (attentionInfo = (AttentionInfo) data.get(i)) == null) {
            return;
        }
        h.c(this.mContext, attentionInfo.uid);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        getMvpPresenter().getAttentionList(K5());
    }
}