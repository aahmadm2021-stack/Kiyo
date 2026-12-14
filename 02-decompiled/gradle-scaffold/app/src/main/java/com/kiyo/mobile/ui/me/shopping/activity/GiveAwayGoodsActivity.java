package com.kiyo.mobile.ui.me.shopping.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.presenter.shopping.DressUpPresenter;
import com.kiyo.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity;
import com.kiyo.mobile.ui.me.shopping.fragment.GiveGoodsAttentionFragment;
import com.kiyo.mobile.ui.me.shopping.fragment.GiveGoodsFriendsFragment;
import com.kiyo.mobile.ui.wallet.activity.WalletActivity;
import com.kiyo.mobile.ui.widget.RtlViewPagerFixed;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityGiveGoodsBinding;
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

@b(DressUpPresenter.class)
public final class GiveAwayGoodsActivity extends BaseMvpActivity<ob.a, DressUpPresenter> implements ob.a, c.a {
    private int b;
    private final f e;
    private final f f;
    private nb.a g;
    static final /* synthetic */ j[] i = {u.i(new PropertyReference1Impl(GiveAwayGoodsActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityGiveGoodsBinding;", 0))};
    public static final a h = new a(null);
    private final com.hi.dhl.binding.databind.a a = new com.hi.dhl.binding.databind.a(this, R.layout.activity_give_goods, (l) null, 4, (k) null);
    private String c = "";
    private String d = "";

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context, int i, String str, String str2) {
            r.h(context, "context");
            r.h(str, "dressName");
            r.h(str2, "dressId");
            Intent intent = new Intent(context, GiveAwayGoodsActivity.class);
            intent.putExtra("DRESS_TYPE", i);
            intent.putExtra("DRESS_NAME", str);
            intent.putExtra("DRESS_ID", str2);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    public GiveAwayGoodsActivity() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.e = g.a(lazyThreadSafetyMode, new vh.a() { // from class: jb.k
            public final Object invoke() {
                return GiveAwayGoodsActivity.n1(this.a);
            }
        });
        this.f = g.a(lazyThreadSafetyMode, new vh.a() { // from class: jb.l
            public final Object invoke() {
                return GiveAwayGoodsActivity.C1(this.a);
            }
        });
        this.g = new nb.a() { // from class: jb.m
            @Override // nb.a
            public final void a(String str, String str2) {
                GiveAwayGoodsActivity.y1(this.a, str, str2);
            }
        };
    }

    public static final void B1(GiveAwayGoodsActivity giveAwayGoodsActivity, String str) {
        giveAwayGoodsActivity.getDialogManager().D();
        giveAwayGoodsActivity.getMvpPresenter().giveGift(giveAwayGoodsActivity.b, str, giveAwayGoodsActivity.d);
    }

    public static final ArrayList C1(GiveAwayGoodsActivity giveAwayGoodsActivity) {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new TabInfo(1, giveAwayGoodsActivity.getString(R.string.friend)));
        arrayList.add(new TabInfo(2, giveAwayGoodsActivity.getString(R.string.attention)));
        return arrayList;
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
        this.b = getIntent().getIntExtra("DRESS_TYPE", 0);
        String stringExtra = getIntent().getStringExtra("DRESS_NAME");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.c = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("DRESS_ID");
        this.d = stringExtra2 != null ? stringExtra2 : "";
        MagicIndicator magicIndicator = w1().giveGoodsIndicator;
        rc.b bVar = new rc.b(this);
        c cVar = new c(s1());
        cVar.s(Typeface.defaultFromStyle(1));
        cVar.p(this);
        cVar.q(R.color.mm_theme);
        cVar.r(18);
        bVar.setAdapter(cVar);
        bVar.setAdjustMode(true);
        magicIndicator.setNavigator(bVar);
        RtlViewPagerFixed rtlViewPagerFixed = w1().vpGiveGoods;
        rtlViewPagerFixed.setAdapter(new v6.a(getSupportFragmentManager(), r1()));
        rtlViewPagerFixed.setOffscreenPageLimit(r1().size());
        oc.c.a(w1().giveGoodsIndicator, w1().vpGiveGoods);
        back(w1().toolbar);
    }

    public static final ArrayList n1(GiveAwayGoodsActivity giveAwayGoodsActivity) {
        ArrayList arrayList = new ArrayList(2);
        GiveGoodsFriendsFragment giveGoodsFriendsFragmentA = GiveGoodsFriendsFragment.h.a();
        giveGoodsFriendsFragmentA.b6(giveAwayGoodsActivity.g);
        arrayList.add(giveGoodsFriendsFragmentA);
        GiveGoodsAttentionFragment giveGoodsAttentionFragmentA = GiveGoodsAttentionFragment.h.a();
        giveGoodsAttentionFragmentA.b6(giveAwayGoodsActivity.g);
        arrayList.add(giveGoodsAttentionFragmentA);
        return arrayList;
    }

    private final List r1() {
        return (List) this.e.getValue();
    }

    private final List s1() {
        return (List) this.f.getValue();
    }

    private final ActivityGiveGoodsBinding w1() {
        return (ActivityGiveGoodsBinding) this.a.i(this, i[0]);
    }

    public static final void y1(final GiveAwayGoodsActivity giveAwayGoodsActivity, final String str, String str2) {
        r.h(str, "uid");
        r.h(str2, "userName");
        giveAwayGoodsActivity.getDialogManager().z(giveAwayGoodsActivity.getString(R.string.ensure_buy) + "“" + giveAwayGoodsActivity.c + "”" + giveAwayGoodsActivity.getString(R.string.and_give_it_to) + str2 + "？", true, new vf.g.c() { // from class: jb.n
            public final void a() {
                GiveAwayGoodsActivity.B1(this.a, str);
            }
        });
    }

    @Override // sa.c.a
    public void a(int i2) {
        w1().vpGiveGoods.setCurrentItem(i2, true);
    }

    @Override // ob.a
    public void b() {
        WalletActivity.a.b(WalletActivity.w, this, false, true, 2, null);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initiate();
    }

    protected void onDestroy() {
        this.g = null;
        super.onDestroy();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}