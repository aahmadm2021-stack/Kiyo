package com.kiyo.mobile.ui.me.user.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.j1;
import androidx.lifecycle.k1;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.user.adapter.MedalListAdapter;
import com.kiyo.mobile.ui.me.user.dialog.MedalInfoDetailDialog;
import com.kiyo.mobile.ui.me.viewmodels.MedalViewModel;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.bean.user.MedalInfo;
import com.tongdaxing.xchat_core.ext.ActivityExtKt$d;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.q;
import vh.l;

@lf.b(MinePresenter.class)
public final class MedalListFragment extends BaseMvpListFragment<MedalListAdapter, rb.b, MinePresenter> implements rb.b, BaseQuickAdapter.OnItemClickListener {
    public static final a j = new a(null);
    private int g;
    private long h;
    private final kotlin.f i;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final MedalListFragment a(int i, long j) {
            Bundle bundle = new Bundle();
            bundle.putInt("TYPE", i);
            bundle.putLong("UID", j);
            MedalListFragment medalListFragment = new MedalListFragment();
            medalListFragment.setArguments(bundle);
            return medalListFragment;
        }

        private a() {
        }
    }

    public static final class b implements l {
        public b() {
        }

        public final void a(Object obj) {
            ((MedalListAdapter) MedalListFragment.this.c).l(((Boolean) obj).booleanValue());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return q.a;
        }
    }

    public static final class c implements l {
        public c() {
        }

        public final void a(Object obj) {
            ((MedalListAdapter) MedalListFragment.this.c).m((List) obj);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return q.a;
        }
    }

    public MedalListFragment() {
        final vh.a aVar = null;
        this.i = FragmentViewModelLazyKt.c(this, u.b(MedalViewModel.class), new vh.a() { // from class: com.kiyo.mobile.ui.me.user.fragment.MedalListFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final k1 m٤٢invoke() {
                k1 viewModelStore = this.requireActivity().getViewModelStore();
                r.g(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new vh.a() { // from class: com.kiyo.mobile.ui.me.user.fragment.MedalListFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final t1.a invoke() {
                t1.a aVar2;
                vh.a aVar3 = aVar;
                if (aVar3 != null && (aVar2 = (t1.a) aVar3.invoke()) != null) {
                    return aVar2;
                }
                t1.a defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                r.g(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new vh.a() { // from class: com.kiyo.mobile.ui.me.user.fragment.MedalListFragment$special$$inlined$activityViewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final j1.c m٤٤invoke() {
                j1.c defaultViewModelProviderFactory = this.requireActivity().getDefaultViewModelProviderFactory();
                r.g(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
    }

    private final MedalViewModel a6() {
        return (MedalViewModel) this.i.getValue();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public boolean I5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void O5() {
        ((MedalListAdapter) this.c).setOnItemClickListener(this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void P5() {
        getMvpPresenter().R(this.g, this.h);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected RecyclerView.LayoutManager Q5() {
        Context context = this.mContext;
        r.g(context, "mContext");
        return new NoBugGridLayoutManager(context, 2, 0, false, 12, null);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void R5() {
        int iA = com.juxiao.androidx.widget.f.a(this.mContext, 9.0f);
        this.b.setPadding(iA, 0, iA, 0);
        a6().n().h(this, new ActivityExtKt$d(new b()));
        a6().m().h(this, new ActivityExtKt$d(new c()));
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void U5() {
        P5();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void V5() {
        P5();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public MedalListAdapter N5() {
        return new MedalListAdapter();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        this.g = bundle != null ? bundle.getInt("TYPE", 0) : 0;
        this.h = bundle != null ? bundle.getLong("UID", 0L) : 0L;
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (S5()) {
            return;
        }
        MedalInfo medalInfo = (MedalInfo) ((MedalListAdapter) this.c).getData().get(i);
        if (r.c(a6().n().f(), Boolean.TRUE)) {
            a6().p(medalInfo);
        } else if (medalInfo != null) {
            showDialogFragment((DialogFragment) MedalInfoDetailDialog.p.a(this.h, String.valueOf(medalInfo.getId()), medalInfo.getGrade(), medalInfo.getType()));
        }
    }

    @Override // rb.b
    public void z2(List list) {
        G5(list, getString(R.string.medal_no_data));
    }
}