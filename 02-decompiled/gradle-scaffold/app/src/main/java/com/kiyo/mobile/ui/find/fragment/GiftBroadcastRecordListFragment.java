package com.kiyo.mobile.ui.find.fragment;

import android.content.Context;
import android.os.Bundle;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.ui.find.adapter.GiftBroadcastRecordAdapter;
import com.kiyo.mobile.ui.find.presenter.FindInfomationPresenter;
import com.kiyo.mobile.utils.h;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.xchat_core.bean.home.BannerMergeInfo;
import java.util.List;
import kotlin.jvm.internal.r;
import lf.b;
import na.k;

@b(FindInfomationPresenter.class)
public final class GiftBroadcastRecordListFragment extends BaseMvpListFragment<GiftBroadcastRecordAdapter, qa.a, FindInfomationPresenter> implements qa.a, k {
    public static final a i = new a(null);
    private int g;
    private List h;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final GiftBroadcastRecordListFragment a(int i) {
            GiftBroadcastRecordListFragment giftBroadcastRecordListFragment = new GiftBroadcastRecordListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("GIFT_BROADCAST_TYPE", i);
            giftBroadcastRecordListFragment.setArguments(bundle);
            return giftBroadcastRecordListFragment;
        }

        private a() {
        }
    }

    @Override // qa.a
    public void C0(List list) {
        this.h = list;
        G5(list, getString(R.string.find_title_discoveries_none));
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void E5() {
        this.b.addItemDecoration(new SpacingDecoration(getResources().getDimensionPixelOffset(R.dimen.dp_16), getResources().getDimensionPixelOffset(R.dimen.dp_12), false));
    }

    @Override // qa.a
    public void F(BannerMergeInfo bannerMergeInfo) {
        qa.a.C٠٠٧٦a.b(this, bannerMergeInfo);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void O5() {
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void R5() {
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void U5() {
        getMvpPresenter().e(this.g, K5(), this.f);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void V5() {
        getMvpPresenter().e(this.g, K5(), this.f);
    }

    @Override // na.k
    public void Y4(long j) {
        h.c(this.mContext, j);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public GiftBroadcastRecordAdapter N5() {
        Context context = this.mContext;
        r.g(context, "mContext");
        GiftBroadcastRecordAdapter giftBroadcastRecordAdapter = new GiftBroadcastRecordAdapter(context);
        giftBroadcastRecordAdapter.i(this);
        return giftBroadcastRecordAdapter;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return R.layout.fragment_gift_broadcast_list;
    }

    @Override // qa.a
    public void h4(List list) {
        qa.a.C٠٠٧٦a.a(this, list);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.g = arguments != null ? arguments.getInt("GIFT_BROADCAST_TYPE", 0) : 0;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        getMvpPresenter().e(this.g, K5(), this.f);
    }

    @Override // qa.a
    public void x1(List list) {
        qa.a.C٠٠٧٦a.c(this, list);
    }
}