package com.kiyo.mobile.ui.home.fragment.rank.rank;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment;
import com.kiyo.mobile.ui.home.fragment.rank.base.LazyRankItemFragment;
import com.kiyo.mobile.ui.home.fragment.rank.rank.RankListFragment;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.FragmentRankContributeListBinding;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.bean.rank.RankRegionInfo;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import sa.o;
import xa.c;

public final class RankListFragment extends BaseLazyFragment implements o.b {
    public static final a g = new a(null);
    public xa.b c;
    private FragmentRankContributeListBinding d;
    private final f e = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: xa.a
        public final Object invoke() {
            return RankListFragment.N5(this.a);
        }
    });
    private ArrayList f;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RankListFragment a(int i) {
            RankListFragment rankListFragment = new RankListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("BUNDLE_RANK_TYPE", i);
            rankListFragment.setArguments(bundle);
            return rankListFragment;
        }

        private a() {
        }
    }

    public static final class b extends ViewPager2.OnPageChangeCallback {
        b() {
        }

        public void onPageScrollStateChanged(int i) {
            FragmentRankContributeListBinding fragmentRankContributeListBinding = RankListFragment.this.d;
            if (fragmentRankContributeListBinding == null) {
                r.z("_binding");
                fragmentRankContributeListBinding = null;
            }
            fragmentRankContributeListBinding.magicIndicator.a(i);
        }

        public void onPageScrolled(int i, float f, int i2) {
            FragmentRankContributeListBinding fragmentRankContributeListBinding = RankListFragment.this.d;
            if (fragmentRankContributeListBinding == null) {
                r.z("_binding");
                fragmentRankContributeListBinding = null;
            }
            fragmentRankContributeListBinding.magicIndicator.b(i, f, i2);
        }

        public void onPageSelected(int i) {
            FragmentRankContributeListBinding fragmentRankContributeListBinding = RankListFragment.this.d;
            if (fragmentRankContributeListBinding == null) {
                r.z("_binding");
                fragmentRankContributeListBinding = null;
            }
            fragmentRankContributeListBinding.magicIndicator.c(i);
        }
    }

    public static final ArrayList N5(RankListFragment rankListFragment) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TabInfo(0, rankListFragment.getString(R.string.daily)));
        arrayList.add(new TabInfo(1, rankListFragment.getString(R.string.weekly)));
        arrayList.add(new TabInfo(2, rankListFragment.getString(R.string.totally)));
        return arrayList;
    }

    private final int P5() {
        FragmentRankContributeListBinding fragmentRankContributeListBinding = this.d;
        if (fragmentRankContributeListBinding == null) {
            r.z("_binding");
            fragmentRankContributeListBinding = null;
        }
        int currentItem = fragmentRankContributeListBinding.viewpager.getCurrentItem();
        if (currentItem == 0) {
            return 1;
        }
        if (currentItem != 1) {
            return currentItem != 2 ? 1 : 3;
        }
        return 2;
    }

    private final ArrayList Q5() {
        ArrayList arrayList = this.f;
        if (arrayList == null || arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            WealthLazyItemFragment.a aVar = WealthLazyItemFragment.q;
            arrayList2.add(aVar.a(S5().a(), 1));
            arrayList2.add(aVar.a(S5().a(), 2));
            arrayList2.add(aVar.a(S5().a(), 3));
            this.f = arrayList2;
        }
        ArrayList arrayList3 = this.f;
        r.e(arrayList3);
        return arrayList3;
    }

    private final ArrayList R5() {
        return (ArrayList) this.e.getValue();
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public void I5() {
        super.I5();
        ArrayList arrayListQ5 = Q5();
        FragmentRankContributeListBinding fragmentRankContributeListBinding = this.d;
        if (fragmentRankContributeListBinding == null) {
            r.z("_binding");
            fragmentRankContributeListBinding = null;
        }
        ((LazyRankItemFragment) arrayListQ5.get(fragmentRankContributeListBinding.viewpager.getCurrentItem())).I5();
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public void J5() {
        super.J5();
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public View K5(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        r.h(layoutInflater, "inflater");
        FragmentRankContributeListBinding fragmentRankContributeListBindingInflate = FragmentRankContributeListBinding.inflate(layoutInflater, viewGroup, false);
        this.d = fragmentRankContributeListBindingInflate;
        ConstraintLayout constraintLayout = fragmentRankContributeListBindingInflate.getRoot();
        r.g(constraintLayout, "getRoot(...)");
        return constraintLayout;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public void L5() {
        FragmentRankContributeListBinding fragmentRankContributeListBinding = this.d;
        if (fragmentRankContributeListBinding == null) {
            r.z("_binding");
            fragmentRankContributeListBinding = null;
        }
        com.tongdaxing.erban.libcommon.ext.b.l(fragmentRankContributeListBinding.viewpager);
        FragmentRankContributeListBinding fragmentRankContributeListBinding2 = this.d;
        if (fragmentRankContributeListBinding2 == null) {
            r.z("_binding");
            fragmentRankContributeListBinding2 = null;
        }
        com.tongdaxing.erban.libcommon.ext.b.l(fragmentRankContributeListBinding2.tvIndicatorBackground);
        FragmentRankContributeListBinding fragmentRankContributeListBinding3 = this.d;
        if (fragmentRankContributeListBinding3 == null) {
            r.z("_binding");
            fragmentRankContributeListBinding3 = null;
        }
        com.tongdaxing.erban.libcommon.ext.b.l(fragmentRankContributeListBinding3.magicIndicator);
        FragmentRankContributeListBinding fragmentRankContributeListBinding4 = this.d;
        if (fragmentRankContributeListBinding4 == null) {
            r.z("_binding");
            fragmentRankContributeListBinding4 = null;
        }
        MagicIndicator magicIndicator = fragmentRankContributeListBinding4.magicIndicator;
        rc.b bVar = new rc.b(requireContext());
        bVar.setAdjustMode(true);
        o oVar = new o(R5());
        oVar.j(this);
        bVar.setAdapter(oVar);
        magicIndicator.setNavigator(bVar);
        FragmentRankContributeListBinding fragmentRankContributeListBinding5 = this.d;
        if (fragmentRankContributeListBinding5 == null) {
            r.z("_binding");
            fragmentRankContributeListBinding5 = null;
        }
        ViewPager2 viewPager2 = fragmentRankContributeListBinding5.viewpager;
        viewPager2.registerOnPageChangeCallback(new b());
        viewPager2.setAdapter(new c(this, Q5()));
        ArrayList arrayList = this.f;
        if (arrayList != null) {
            Number numberValueOf = Integer.valueOf(arrayList.size());
            Number number = numberValueOf.intValue() > 0 ? numberValueOf : null;
            if (number != null) {
                viewPager2.setOffscreenPageLimit(number.intValue());
            }
        }
    }

    public final xa.b S5() {
        xa.b bVar = this.c;
        if (bVar != null) {
            return bVar;
        }
        r.z("_uiModel");
        return null;
    }

    public final void T5(RankRegionInfo rankRegionInfo, int i) {
        r.h(rankRegionInfo, "regionInfo");
        ArrayList arrayList = this.f;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                r.g(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    r.g(next, "next(...)");
                    ((LazyRankItemFragment) next).X5(rankRegionInfo, i, P5());
                }
            }
        }
    }

    public final void U5(xa.b bVar) {
        r.h(bVar, "<set-?>");
        this.c = bVar;
    }

    @Override // sa.o.b
    public void a(int i) {
        FragmentRankContributeListBinding fragmentRankContributeListBinding = this.d;
        if (fragmentRankContributeListBinding == null) {
            r.z("_binding");
            fragmentRankContributeListBinding = null;
        }
        fragmentRankContributeListBinding.viewpager.setCurrentItem(i, true);
    }

    public void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onCreate(bundle);
        Bundle arguments = getArguments();
        U5(new xa.b(arguments != null ? arguments.getInt("BUNDLE_RANK_TYPE", 7) : 7));
    }

    public void onDestroyView() {
        FragmentRankContributeListBinding fragmentRankContributeListBinding = this.d;
        if (fragmentRankContributeListBinding == null) {
            r.z("_binding");
            fragmentRankContributeListBinding = null;
        }
        fragmentRankContributeListBinding.getRoot().setBackgroundResource(0);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
    }
}