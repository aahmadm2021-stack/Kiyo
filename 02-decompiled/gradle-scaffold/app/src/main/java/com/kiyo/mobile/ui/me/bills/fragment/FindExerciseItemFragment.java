package com.kiyo.mobile.ui.me.bills.fragment;

import android.content.Context;
import android.os.Bundle;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.ui.find.adapter.StatusBannerAdapter;
import com.kiyo.mobile.ui.find.presenter.FindInfomationPresenter;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.xchat_core.bean.home.BannerMergeInfo;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;

@b(FindInfomationPresenter.class)
public final class FindExerciseItemFragment extends BaseMvpListFragment<StatusBannerAdapter, qa.a, FindInfomationPresenter> implements qa.a {
    public static final a h = new a(null);
    private boolean g = true;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final FindExerciseItemFragment a(int i) {
            FindExerciseItemFragment findExerciseItemFragment = new FindExerciseItemFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("EXERCISE_TYPE", i);
            findExerciseItemFragment.setArguments(bundle);
            return findExerciseItemFragment;
        }

        private a() {
        }
    }

    @Override // qa.a
    public void C0(List list) {
        qa.a.C٠٠٧٦a.d(this, list);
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
    public boolean I5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void O5() {
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void R5() {
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void U5() {
        getMvpPresenter().b(this.g);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void V5() {
        getMvpPresenter().b(this.g);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public StatusBannerAdapter N5() {
        Context context = this.mContext;
        r.g(context, "mContext");
        return new StatusBannerAdapter(context, this.g);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return R.layout.fragment_find_exercise_list;
    }

    @Override // qa.a
    public void h4(List list) {
        G5(list, getString(R.string.find_title_exercise_none));
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.g = (arguments != null ? arguments.getInt("EXERCISE_TYPE", 0) : 0) == 0;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        getMvpPresenter().b(this.g);
    }

    @Override // qa.a
    public void x1(List list) {
        qa.a.C٠٠٧٦a.c(this, list);
    }
}