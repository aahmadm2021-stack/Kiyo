package com.kiyo.mobile.ui.home.fragment.rank.game;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment;
import com.kiyo.mobile.ui.home.fragment.rank.game.GameListGroupFragment;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.FragmentRankContributeGameListGroupBinding;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import java.util.ArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import oc.c;
import rc.b;
import sa.o;
import va.d;

public final class GameListGroupFragment extends BaseLazyFragment implements o.b {
    public static final a g = new a(null);
    public com.kiyo.mobile.ui.home.fragment.rank.game.a c;
    private FragmentRankContributeGameListGroupBinding d;
    private final f e;
    private final f f;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final GameListGroupFragment a() {
            return new GameListGroupFragment();
        }

        private a() {
        }
    }

    public GameListGroupFragment() {
        vh.a aVar = new vh.a() { // from class: wa.e
            public final Object invoke() {
                return GameListGroupFragment.T5(this.a);
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.e = g.a(lazyThreadSafetyMode, aVar);
        this.f = g.a(lazyThreadSafetyMode, new vh.a() { // from class: wa.f
            public final Object invoke() {
                return GameListGroupFragment.O5(this.a);
            }
        });
    }

    public static final ArrayList O5(GameListGroupFragment gameListGroupFragment) {
        ArrayList arrayList = new ArrayList(3);
        GameListGroupItemFragment.a aVar = GameListGroupItemFragment.i;
        GameListGroupItemFragment gameListGroupItemFragmentA = aVar.a();
        d.a aVar2 = d.c;
        gameListGroupItemFragmentA.b6(aVar2.a(gameListGroupFragment.R5().a(), 1));
        arrayList.add(gameListGroupItemFragmentA);
        GameListGroupItemFragment gameListGroupItemFragmentA2 = aVar.a();
        gameListGroupItemFragmentA2.b6(aVar2.a(gameListGroupFragment.R5().a(), 2));
        arrayList.add(gameListGroupItemFragmentA2);
        GameListGroupItemFragment gameListGroupItemFragmentA3 = aVar.a();
        gameListGroupItemFragmentA3.b6(aVar2.a(gameListGroupFragment.R5().a(), 3));
        arrayList.add(gameListGroupItemFragmentA3);
        return arrayList;
    }

    private final ArrayList P5() {
        return (ArrayList) this.f.getValue();
    }

    private final ArrayList Q5() {
        return (ArrayList) this.e.getValue();
    }

    public static final ArrayList T5(GameListGroupFragment gameListGroupFragment) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new TabInfo(0, gameListGroupFragment.getString(R.string.daily)));
        arrayList.add(new TabInfo(1, gameListGroupFragment.getString(R.string.weekly)));
        arrayList.add(new TabInfo(2, gameListGroupFragment.getString(R.string.totally)));
        return arrayList;
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public View K5(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        r.h(layoutInflater, "inflater");
        FragmentRankContributeGameListGroupBinding fragmentRankContributeGameListGroupBindingInflate = FragmentRankContributeGameListGroupBinding.inflate(layoutInflater);
        this.d = fragmentRankContributeGameListGroupBindingInflate;
        View root = fragmentRankContributeGameListGroupBindingInflate.getRoot();
        r.g(root, "getRoot(...)");
        return root;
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
        FragmentRankContributeGameListGroupBinding fragmentRankContributeGameListGroupBinding = this.d;
        FragmentRankContributeGameListGroupBinding fragmentRankContributeGameListGroupBinding2 = null;
        if (fragmentRankContributeGameListGroupBinding == null) {
            r.z("_binding");
            fragmentRankContributeGameListGroupBinding = null;
        }
        MagicIndicator magicIndicator = fragmentRankContributeGameListGroupBinding.magicIndicator;
        b bVar = new b(requireContext());
        bVar.setAdjustMode(true);
        o oVar = new o(Q5());
        oVar.j(this);
        bVar.setAdapter(oVar);
        magicIndicator.setNavigator(bVar);
        FragmentRankContributeGameListGroupBinding fragmentRankContributeGameListGroupBinding3 = this.d;
        if (fragmentRankContributeGameListGroupBinding3 == null) {
            r.z("_binding");
            fragmentRankContributeGameListGroupBinding3 = null;
        }
        ViewPager2 viewPager2 = fragmentRankContributeGameListGroupBinding3.viewpager;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        r.g(fragmentActivityRequireActivity, "requireActivity(...)");
        viewPager2.setAdapter(new l6.a(fragmentActivityRequireActivity, P5()));
        viewPager2.setOffscreenPageLimit(Q5().size());
        FragmentRankContributeGameListGroupBinding fragmentRankContributeGameListGroupBinding4 = this.d;
        if (fragmentRankContributeGameListGroupBinding4 == null) {
            r.z("_binding");
            fragmentRankContributeGameListGroupBinding4 = null;
        }
        MagicIndicator magicIndicator2 = fragmentRankContributeGameListGroupBinding4.magicIndicator;
        FragmentRankContributeGameListGroupBinding fragmentRankContributeGameListGroupBinding5 = this.d;
        if (fragmentRankContributeGameListGroupBinding5 == null) {
            r.z("_binding");
        } else {
            fragmentRankContributeGameListGroupBinding2 = fragmentRankContributeGameListGroupBinding5;
        }
        c.b(magicIndicator2, fragmentRankContributeGameListGroupBinding2.viewpager);
    }

    public final com.kiyo.mobile.ui.home.fragment.rank.game.a R5() {
        com.kiyo.mobile.ui.home.fragment.rank.game.a aVar = this.c;
        if (aVar != null) {
            return aVar;
        }
        r.z("_uiModel");
        return null;
    }

    public final void S5(com.kiyo.mobile.ui.home.fragment.rank.game.a aVar) {
        r.h(aVar, "<set-?>");
        this.c = aVar;
    }

    @Override // sa.o.b
    public void a(int i) {
        FragmentRankContributeGameListGroupBinding fragmentRankContributeGameListGroupBinding = this.d;
        if (fragmentRankContributeGameListGroupBinding == null) {
            r.z("_binding");
            fragmentRankContributeGameListGroupBinding = null;
        }
        fragmentRankContributeGameListGroupBinding.viewpager.setCurrentItem(i);
    }
}