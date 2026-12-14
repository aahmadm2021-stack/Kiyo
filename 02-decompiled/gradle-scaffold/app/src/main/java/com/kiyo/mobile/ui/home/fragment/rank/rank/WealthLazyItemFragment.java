package com.kiyo.mobile.ui.home.fragment.rank.rank;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.blankj.utilcode.util.e0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.room.avroom.other.o;
import com.kiyo.mobile.ui.home.adpater.RankListItemAdapter;
import com.kiyo.mobile.ui.home.dialog.RankSecretRuleDialog;
import com.kiyo.mobile.ui.home.fragment.rank.base.LazyRankItemFragment;
import com.kiyo.mobile.ui.home.fragment.rank.rank.WealthLazyItemFragment;
import com.kiyo.mobile.ui.home.view.RankFirstHeadView;
import com.kiyo.mobile.utils.h;
import com.luck.picture.lib.config.FileSizeUnit;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.erban.databinding.FragmentRankContributeListItemWealthBinding;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.bean.rank.RankItemInfo;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.q;
import kotlin.reflect.j;

public final class WealthLazyItemFragment extends LazyRankItemFragment<RankListItemAdapter> implements ya.a {
    private FragmentRankContributeListItemWealthBinding g;
    private boolean j;
    private boolean l;
    private List m;
    private boolean n;
    private boolean o;
    protected RankListItemAdapter p;
    static final /* synthetic */ j[] r = {u.f(new MutablePropertyReference1Impl(WealthLazyItemFragment.class, "firstHeadView", "getFirstHeadView()Lcom/kiyo/mobile/ui/home/view/RankFirstHeadView;", 0))};
    public static final a q = new a(null);
    private long h = -1;
    private long i = -1;
    private final v k = new v();

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final WealthLazyItemFragment a(int i, int i2) {
            WealthLazyItemFragment wealthLazyItemFragment = new WealthLazyItemFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("BUNDLE_RANK_TYPE", i);
            bundle.putInt("BUNDLE_DAY_TYPE", i2);
            wealthLazyItemFragment.setArguments(bundle);
            return wealthLazyItemFragment;
        }

        private a() {
        }
    }

    public static final class b extends GridLayoutManager.SpanSizeLookup {
        b() {
        }

        public int getSpanSize(int i) {
            return i < 2 ? 1 : 2;
        }
    }

    private final RankFirstHeadView a6() {
        return (RankFirstHeadView) this.k.a(this, r[0]);
    }

    private final void d6() {
        if (this.l) {
            return;
        }
        final RankListItemAdapter rankListItemAdapter = new RankListItemAdapter();
        rankListItemAdapter.setHasStableIds(true);
        rankListItemAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: xa.d
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                WealthLazyItemFragment.e6(rankListItemAdapter, this, baseQuickAdapter, view, i);
            }
        });
        h6(rankListItemAdapter);
        FragmentRankContributeListItemWealthBinding fragmentRankContributeListItemWealthBinding = this.g;
        if (fragmentRankContributeListItemWealthBinding == null) {
            r.z("_binding");
            fragmentRankContributeListItemWealthBinding = null;
        }
        RecyclerView recyclerView = fragmentRankContributeListItemWealthBinding.rvBaseList;
        recyclerView.setHasFixedSize(true);
        DefaultItemAnimator itemAnimator = recyclerView.getItemAnimator();
        DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
        if (defaultItemAnimator != null) {
            defaultItemAnimator.setSupportsChangeAnimations(false);
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(recyclerView.getContext(), 2);
        gridLayoutManager.setSpanSizeLookup(new b());
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.addItemDecoration(new SpacingDecoration(0, recyclerView.getResources().getDimensionPixelOffset(R.dimen.dp_4), false));
        recyclerView.setAdapter(b6());
    }

    public static final void e6(RankListItemAdapter rankListItemAdapter, WealthLazyItemFragment wealthLazyItemFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RankItemInfo rankItemInfo;
        if (!rankListItemAdapter.getData().isEmpty() && i >= 0 && i < rankListItemAdapter.getData().size() && (rankItemInfo = (RankItemInfo) rankListItemAdapter.getData().get(i)) != null && rankItemInfo.getUid() > 0) {
            if (rankItemInfo.isHideNo()) {
                wealthLazyItemFragment.showDialogFragment(RankSecretRuleDialog.c.a());
            } else {
                if (!rankItemInfo.isRoomOpenFlag()) {
                    h.c(wealthLazyItemFragment.requireContext(), rankItemInfo.getUid());
                    return;
                }
                Context contextRequireContext = wealthLazyItemFragment.requireContext();
                r.g(contextRequireContext, "requireContext(...)");
                o.m(contextRequireContext, rankItemInfo.getUid(), rankItemInfo.getLivingRoomType(), null, 0, false, 56, null);
            }
        }
    }

    private final void g6(RankFirstHeadView rankFirstHeadView) {
        this.k.b(this, r[0], rankFirstHeadView);
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public void H5() {
        super.H5();
        if (this.n) {
            R5(this.m, this.h, this.i);
        }
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.LazyRankItemFragment, za.c
    public void K4(long j) {
        f6(j, V5().a());
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public View K5(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        r.h(layoutInflater, "inflater");
        FragmentRankContributeListItemWealthBinding fragmentRankContributeListItemWealthBindingInflate = FragmentRankContributeListItemWealthBinding.inflate(layoutInflater, viewGroup, false);
        this.g = fragmentRankContributeListItemWealthBindingInflate;
        ConstraintLayout constraintLayout = fragmentRankContributeListItemWealthBindingInflate.getRoot();
        r.g(constraintLayout, "getRoot(...)");
        return constraintLayout;
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.LazyRankItemFragment
    public SwipeRefreshLayout Q5() {
        FragmentRankContributeListItemWealthBinding fragmentRankContributeListItemWealthBinding = this.g;
        if (fragmentRankContributeListItemWealthBinding == null) {
            r.z("_binding");
            fragmentRankContributeListItemWealthBinding = null;
        }
        SwipeRefreshLayout swipeRefreshLayout = fragmentRankContributeListItemWealthBinding.srlBaseRefresh;
        r.g(swipeRefreshLayout, "srlBaseRefresh");
        return swipeRefreshLayout;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0151  */
    /* JADX WARN: Code duplicated, block: B:54:0x0157  */
    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.LazyRankItemFragment
    public void R5(List list, long j, long j2) {
        RankFirstHeadView rankFirstHeadViewA6;
        q qVarA6;
        if (!this.o) {
            c6();
        }
        this.h = j;
        this.i = j2;
        FragmentRankContributeListItemWealthBinding fragmentRankContributeListItemWealthBinding = this.g;
        FragmentRankContributeListItemWealthBinding fragmentRankContributeListItemWealthBinding2 = null;
        if (fragmentRankContributeListItemWealthBinding == null) {
            r.z("_binding");
            fragmentRankContributeListItemWealthBinding = null;
        }
        fragmentRankContributeListItemWealthBinding.tvCountdown.setText(getString(R.string.rank_list_item_countdown, new Object[]{TimeUtils.secondToTime(this.h)}));
        if (!isVisible()) {
            this.m = list;
            this.n = true;
            return;
        }
        this.n = false;
        this.m = null;
        if (list == null) {
            rankFirstHeadViewA6 = a6();
            if (rankFirstHeadViewA6 != null) {
                com.tongdaxing.erban.libcommon.ext.b.h(rankFirstHeadViewA6);
                q qVar = q.a;
            }
        } else {
            if (list.size() <= 0) {
                list = null;
            }
            if (list == null) {
                rankFirstHeadViewA6 = a6();
                if (rankFirstHeadViewA6 != null) {
                    com.tongdaxing.erban.libcommon.ext.b.h(rankFirstHeadViewA6);
                    q qVar2 = q.a;
                }
            } else {
                if (list.size() == 1) {
                    if (a6() == null) {
                        FragmentRankContributeListItemWealthBinding fragmentRankContributeListItemWealthBinding3 = this.g;
                        if (fragmentRankContributeListItemWealthBinding3 == null) {
                            r.z("_binding");
                            fragmentRankContributeListItemWealthBinding3 = null;
                        }
                        View viewInflate = fragmentRankContributeListItemWealthBinding3.viewStubFirstUser.inflate();
                        r.f(viewInflate, "null cannot be cast to non-null type com.kiyo.mobile.ui.home.view.RankFirstHeadView");
                        g6((RankFirstHeadView) viewInflate);
                    }
                    qVarA6 = a6();
                    if (qVarA6 != null) {
                        com.tongdaxing.erban.libcommon.ext.b.l(qVarA6);
                        qVarA6.n((RankItemInfo) list.get(0), V5().b());
                        qVarA6.m(this);
                    } else {
                        qVarA6 = null;
                    }
                } else {
                    if (a6() == null) {
                        FragmentRankContributeListItemWealthBinding fragmentRankContributeListItemWealthBinding4 = this.g;
                        if (fragmentRankContributeListItemWealthBinding4 == null) {
                            r.z("_binding");
                            fragmentRankContributeListItemWealthBinding4 = null;
                        }
                        View viewInflate2 = fragmentRankContributeListItemWealthBinding4.viewStubFirstUser.inflate();
                        r.f(viewInflate2, "null cannot be cast to non-null type com.kiyo.mobile.ui.home.view.RankFirstHeadView");
                        g6((RankFirstHeadView) viewInflate2);
                    }
                    RankFirstHeadView rankFirstHeadViewA7 = a6();
                    if (rankFirstHeadViewA7 != null) {
                        com.tongdaxing.erban.libcommon.ext.b.l(rankFirstHeadViewA7);
                        rankFirstHeadViewA7.n((RankItemInfo) list.get(0), V5().b());
                        rankFirstHeadViewA7.m(this);
                    }
                    d6();
                    b6().j(V5().b());
                    ArrayList arrayList = new ArrayList();
                    int size = list.size();
                    if (size != 0 && size != 1) {
                        if (size == 2) {
                            Object obj = list.get(1);
                            ((RankItemInfo) obj).setItemType(1);
                            arrayList.add(obj);
                        } else if (size != 3) {
                            Object obj2 = list.get(1);
                            ((RankItemInfo) obj2).setItemType(1);
                            arrayList.add(obj2);
                            Object obj3 = list.get(2);
                            ((RankItemInfo) obj3).setItemType(1);
                            arrayList.add(obj3);
                            RankItemInfo rankItemInfo = new RankItemInfo();
                            rankItemInfo.setItemType(2);
                            arrayList.add(rankItemInfo);
                            arrayList.addAll(list.subList(3, list.size()));
                        } else {
                            Object obj4 = list.get(1);
                            ((RankItemInfo) obj4).setItemType(1);
                            arrayList.add(obj4);
                            Object obj5 = list.get(2);
                            ((RankItemInfo) obj5).setItemType(1);
                            arrayList.add(obj5);
                        }
                    }
                    b6().setNewData(arrayList);
                    qVarA6 = q.a;
                }
                if (qVarA6 == null) {
                    rankFirstHeadViewA6 = a6();
                    if (rankFirstHeadViewA6 != null) {
                        com.tongdaxing.erban.libcommon.ext.b.h(rankFirstHeadViewA6);
                        q qVar3 = q.a;
                    }
                }
            }
        }
        if (this.j) {
            return;
        }
        za.b.a.e(this);
        FragmentRankContributeListItemWealthBinding fragmentRankContributeListItemWealthBinding5 = this.g;
        if (fragmentRankContributeListItemWealthBinding5 == null) {
            r.z("_binding");
        } else {
            fragmentRankContributeListItemWealthBinding2 = fragmentRankContributeListItemWealthBinding5;
        }
        com.tongdaxing.erban.libcommon.ext.b.l(fragmentRankContributeListItemWealthBinding2.tvCountdown);
        this.j = true;
    }

    protected final RankListItemAdapter b6() {
        RankListItemAdapter rankListItemAdapter = this.p;
        if (rankListItemAdapter != null) {
            return rankListItemAdapter;
        }
        r.z("_adapter");
        return null;
    }

    public final void c6() {
        this.o = true;
        int iB = V5().b();
        FragmentRankContributeListItemWealthBinding fragmentRankContributeListItemWealthBinding = null;
        if (iB == 1) {
            FragmentRankContributeListItemWealthBinding fragmentRankContributeListItemWealthBinding2 = this.g;
            if (fragmentRankContributeListItemWealthBinding2 == null) {
                r.z("_binding");
            } else {
                fragmentRankContributeListItemWealthBinding = fragmentRankContributeListItemWealthBinding2;
            }
            fragmentRankContributeListItemWealthBinding.ivBg.setImageResource(R.mipmap.bg_rank_charm);
            return;
        }
        if (iB == 2) {
            FragmentRankContributeListItemWealthBinding fragmentRankContributeListItemWealthBinding3 = this.g;
            if (fragmentRankContributeListItemWealthBinding3 == null) {
                r.z("_binding");
            } else {
                fragmentRankContributeListItemWealthBinding = fragmentRankContributeListItemWealthBinding3;
            }
            fragmentRankContributeListItemWealthBinding.ivBg.setImageResource(R.mipmap.bg_rank_wealth);
            return;
        }
        if (iB != 12) {
            return;
        }
        FragmentRankContributeListItemWealthBinding fragmentRankContributeListItemWealthBinding4 = this.g;
        if (fragmentRankContributeListItemWealthBinding4 == null) {
            r.z("_binding");
        } else {
            fragmentRankContributeListItemWealthBinding = fragmentRankContributeListItemWealthBinding4;
        }
        fragmentRankContributeListItemWealthBinding.ivBg.setImageResource(R.mipmap.bg_rank_room);
    }

    public final void f6(long j, int i) {
        long j2 = this.h;
        if (j2 < 0 || this.i < 0) {
            return;
        }
        this.h = j2 - ((long) FileSizeUnit.ACCURATE_KB);
        FragmentRankContributeListItemWealthBinding fragmentRankContributeListItemWealthBinding = null;
        if (i == 7) {
            FragmentRankContributeListItemWealthBinding fragmentRankContributeListItemWealthBinding2 = this.g;
            if (fragmentRankContributeListItemWealthBinding2 == null) {
                r.z("_binding");
            } else {
                fragmentRankContributeListItemWealthBinding = fragmentRankContributeListItemWealthBinding2;
            }
            fragmentRankContributeListItemWealthBinding.tvCountdown.setText(e0.c(R.string.rank_list_item_countdown, new Object[]{TimeUtils.secondToMS(this.h)}));
            return;
        }
        FragmentRankContributeListItemWealthBinding fragmentRankContributeListItemWealthBinding3 = this.g;
        if (fragmentRankContributeListItemWealthBinding3 == null) {
            r.z("_binding");
        } else {
            fragmentRankContributeListItemWealthBinding = fragmentRankContributeListItemWealthBinding3;
        }
        fragmentRankContributeListItemWealthBinding.tvCountdown.setText(e0.c(R.string.rank_list_item_countdown, new Object[]{TimeUtils.secondToTime(this.h)}));
    }

    protected final void h6(RankListItemAdapter rankListItemAdapter) {
        r.h(rankListItemAdapter, "<set-?>");
        this.p = rankListItemAdapter;
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.LazyRankItemFragment
    public void onDestroyView() {
        super.onDestroyView();
        g6(null);
    }

    @Override // ya.a
    public void x3(boolean z, boolean z2, long j, int i) {
        if (j <= 0) {
            return;
        }
        if (z) {
            showDialogFragment(RankSecretRuleDialog.c.a());
        } else {
            if (!z2) {
                h.c(requireContext(), j);
                return;
            }
            Context contextRequireContext = requireContext();
            r.g(contextRequireContext, "requireContext(...)");
            o.m(contextRequireContext, j, i, null, 0, false, 56, null);
        }
    }
}