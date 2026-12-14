package com.kiyo.mobile.ui.rank.fragment;

import android.os.Bundle;
import androidx.viewpager2.widget.ViewPager2;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.presenter.rankinglist.IRankingListView;
import com.kiyo.mobile.presenter.rankinglist.RankingListPresenter;
import com.kiyo.mobile.ui.rank.fragment.RankingChatListFragment;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.FragmentRankingChatListBinding;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import lf.b;
import sa.c;
import vh.l;

@b(RankingListPresenter.class)
public final class RankingChatListFragment extends BaseMvpFragment<IRankingListView, RankingListPresenter> implements IRankingListView, c.a {
    private final com.hi.dhl.binding.databind.b a = new com.hi.dhl.binding.databind.b(FragmentRankingChatListBinding.class, this, (l) null, 4, (k) null);
    private int b;
    private final f c;
    private final f d;
    static final /* synthetic */ j[] f = {u.i(new PropertyReference1Impl(RankingChatListFragment.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/FragmentRankingChatListBinding;", 0))};
    public static final a e = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RankingChatListFragment a(int i) {
            RankingChatListFragment rankingChatListFragment = new RankingChatListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("bundle_type", i);
            rankingChatListFragment.setArguments(bundle);
            return rankingChatListFragment;
        }

        private a() {
        }
    }

    public RankingChatListFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = g.a(lazyThreadSafetyMode, new vh.a() { // from class: ec.a
            public final Object invoke() {
                return RankingChatListFragment.F5(this.a);
            }
        });
        this.d = g.a(lazyThreadSafetyMode, new vh.a() { // from class: ec.b
            public final Object invoke() {
                return RankingChatListFragment.J5(this.a);
            }
        });
    }

    public static final ArrayList F5(RankingChatListFragment rankingChatListFragment) {
        ArrayList arrayList = new ArrayList(3);
        RankingChatItemFragment.a aVar = RankingChatItemFragment.i;
        arrayList.add(aVar.a(rankingChatListFragment.b, 1));
        arrayList.add(aVar.a(rankingChatListFragment.b, 2));
        arrayList.add(aVar.a(rankingChatListFragment.b, 3));
        return arrayList;
    }

    private final ArrayList G5() {
        return (ArrayList) this.c.getValue();
    }

    private final List H5() {
        return (List) this.d.getValue();
    }

    private final FragmentRankingChatListBinding I5() {
        return (FragmentRankingChatListBinding) this.a.g(this, f[0]);
    }

    public static final ArrayList J5(RankingChatListFragment rankingChatListFragment) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new TabInfo(1, rankingChatListFragment.getString(R.string.daily)));
        arrayList.add(new TabInfo(2, rankingChatListFragment.getString(R.string.weekly)));
        arrayList.add(new TabInfo(3, rankingChatListFragment.getString(R.string.totally)));
        return arrayList;
    }

    @Override // sa.c.a
    public void a(int i) {
        I5().viewpager.setCurrentItem(i, true);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return R.layout.fragment_ranking_chat_list;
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
    public void initiate() {
        MagicIndicator magicIndicator = I5().magicIndicator;
        rc.b bVar = new rc.b(this.mContext);
        c cVar = new c(H5());
        cVar.p(this);
        cVar.o(R.color.white_alpha_60);
        cVar.j(R.color.white);
        cVar.q(R.color.white);
        bVar.setAdjustMode(true);
        cVar.k(0.0f);
        cVar.m(13.0f);
        cVar.r(14);
        bVar.setAdapter(cVar);
        magicIndicator.setNavigator(bVar);
        ViewPager2 viewPager2 = I5().viewpager;
        viewPager2.setAdapter(new ec.c(this, G5()));
        viewPager2.setOffscreenPageLimit(G5().size());
        oc.c.b(I5().magicIndicator, I5().viewpager);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        this.b = bundle != null ? bundle.getInt("bundle_type", 0) : 0;
    }
}