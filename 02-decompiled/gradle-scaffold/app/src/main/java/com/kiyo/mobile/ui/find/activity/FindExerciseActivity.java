package com.kiyo.mobile.ui.find.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.find.activity.FindExerciseActivity;
import com.kiyo.mobile.ui.find.presenter.FindInfomationPresenter;
import com.kiyo.mobile.ui.me.bills.fragment.FindExerciseItemFragment;
import com.kiyo.mobile.ui.widget.RtlViewPagerFixed;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityFindActivityBinding;
import com.tongdaxing.xchat_core.bean.home.BannerMergeInfo;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import lf.b;
import sa.c;
import vh.l;

@b(FindInfomationPresenter.class)
public final class FindExerciseActivity extends BaseMvpActivity<qa.a, FindInfomationPresenter> implements qa.a, c.a {
    private final com.hi.dhl.binding.databind.a a = new com.hi.dhl.binding.databind.a(this, R.layout.activity_find_activity, (l) null, 4, (k) null);
    private final f b;
    private final f c;
    static final /* synthetic */ j[] e = {u.i(new PropertyReference1Impl(FindExerciseActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityFindActivityBinding;", 0))};
    public static final a d = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            context.startActivity(new Intent(context, FindExerciseActivity.class));
        }

        private a() {
        }
    }

    public FindExerciseActivity() {
        vh.a aVar = new vh.a() { // from class: ma.a
            public final Object invoke() {
                return FindExerciseActivity.s1(this.a);
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.b = g.a(lazyThreadSafetyMode, aVar);
        this.c = g.a(lazyThreadSafetyMode, new vh.a() { // from class: ma.b
            public final Object invoke() {
                return FindExerciseActivity.l1();
            }
        });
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
    private final void initiate() {
        MagicIndicator magicIndicator = r1().exerciseType;
        rc.b bVar = new rc.b(this);
        c cVar = new c(n1(), 10);
        cVar.s(Typeface.defaultFromStyle(1));
        cVar.p(this);
        cVar.q(R.color.color_1A1A1A);
        cVar.o(R.color.color_666666);
        cVar.r(16);
        bVar.setAdapter(cVar);
        bVar.setAdjustMode(true);
        magicIndicator.setNavigator(bVar);
        RtlViewPagerFixed rtlViewPagerFixed = r1().vpExercise;
        rtlViewPagerFixed.setAdapter(new v6.a(getSupportFragmentManager(), m1()));
        rtlViewPagerFixed.setOffscreenPageLimit(m1().size());
        oc.c.a(r1().exerciseType, r1().vpExercise);
        back(r1().toolbar);
    }

    public static final ArrayList l1() {
        ArrayList arrayList = new ArrayList(2);
        FindExerciseItemFragment.a aVar = FindExerciseItemFragment.h;
        arrayList.add(aVar.a(0));
        arrayList.add(aVar.a(1));
        return arrayList;
    }

    private final List m1() {
        return (List) this.c.getValue();
    }

    private final List n1() {
        return (List) this.b.getValue();
    }

    private final ActivityFindActivityBinding r1() {
        return (ActivityFindActivityBinding) this.a.i(this, e[0]);
    }

    public static final ArrayList s1(FindExerciseActivity findExerciseActivity) {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new TabInfo(1, findExerciseActivity.getString(R.string.find_title_exercise_tab_1)));
        arrayList.add(new TabInfo(2, findExerciseActivity.getString(R.string.find_title_exercise_tab_2)));
        return arrayList;
    }

    @Override // qa.a
    public void C0(List list) {
        qa.a.C٠٠٧٦a.d(this, list);
    }

    @Override // qa.a
    public void F(BannerMergeInfo bannerMergeInfo) {
        qa.a.C٠٠٧٦a.b(this, bannerMergeInfo);
    }

    @Override // sa.c.a
    public void a(int i) {
        r1().vpExercise.setCurrentItem(i, true);
    }

    @Override // qa.a
    public void h4(List list) {
        qa.a.C٠٠٧٦a.a(this, list);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initiate();
    }

    protected void onDestroy() {
        super.onDestroy();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    @Override // qa.a
    public void x1(List list) {
        qa.a.C٠٠٧٦a.c(this, list);
    }
}