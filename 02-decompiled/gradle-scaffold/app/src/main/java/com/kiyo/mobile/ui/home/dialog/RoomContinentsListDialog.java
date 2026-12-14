package com.kiyo.mobile.ui.home.dialog;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.kiyo.mobile.presenter.home.HomePresenter;
import com.kiyo.mobile.presenter.home.IHomeView;
import com.kiyo.mobile.ui.home.dialog.RoomContinentsListDialog;
import com.kiyo.mobile.ui.home.fragment.country.ContinentsDetailInfoFragment;
import com.kiyo.mobile.ui.widget.RtlViewPagerFixed;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.LayoutDialogRoomContinentsBinding;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.bean.home.ContinentsInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.q;
import kotlin.reflect.j;
import lf.b;
import sa.c;
import sa.d;
import ta.x;
import vh.l;

@b(HomePresenter.class)
public final class RoomContinentsListDialog extends BaseMvpStatusDialogFragment<IHomeView, HomePresenter> implements IHomeView, c.a, x {
    private final f g;
    private final f h;
    private final v i;
    private final com.hi.dhl.binding.databind.b j;
    static final /* synthetic */ j[] l = {u.f(new MutablePropertyReference1Impl(RoomContinentsListDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/ui/home/dialog/RoomContinentsListDialogDelegate;", 0)), u.i(new PropertyReference1Impl(RoomContinentsListDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/LayoutDialogRoomContinentsBinding;", 0))};
    public static final a k = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RoomContinentsListDialog a() {
            return new RoomContinentsListDialog();
        }

        private a() {
        }
    }

    public RoomContinentsListDialog() {
        vh.a aVar = new vh.a() { // from class: ta.t
            public final Object invoke() {
                return RoomContinentsListDialog.d6();
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.g = g.a(lazyThreadSafetyMode, aVar);
        this.h = g.a(lazyThreadSafetyMode, new vh.a() { // from class: ta.u
            public final Object invoke() {
                return RoomContinentsListDialog.V5();
            }
        });
        this.i = new v();
        this.j = new com.hi.dhl.binding.databind.b(LayoutDialogRoomContinentsBinding.class, this, (l) null, 4, (k) null);
    }

    public static final ArrayList V5() {
        return new ArrayList(0);
    }

    private final List W5() {
        return (List) this.h.getValue();
    }

    private final List X5() {
        return (List) this.g.getValue();
    }

    private final LayoutDialogRoomContinentsBinding Y5() {
        return (LayoutDialogRoomContinentsBinding) this.j.g(this, l[1]);
    }

    public static final void a6(RoomContinentsListDialog roomContinentsListDialog, View view) {
        roomContinentsListDialog.dismiss();
    }

    public static final void b6() {
    }

    public static final ArrayList d6() {
        return new ArrayList(0);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void G5(View view, Bundle bundle) {
        r.h(view, "view");
    }

    @Override // ta.x
    public void I3(CountryInfo countryInfo) {
        r.h(countryInfo, "countryInfo");
        x xVarZ5 = Z5();
        if (xVarZ5 != null) {
            xVarZ5.I3(countryInfo);
        }
        dismiss();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void K5() {
        Y5().swipeRefresh.setRefreshing(true);
        getMvpPresenter().getVideoRoomContinents();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.layout_dialog_room_continents;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int M5() {
        return 80;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void N5() {
        Y5().blankClose.setOnClickListener(new View.OnClickListener() { // from class: ta.v
            public final void onClick(View view) {
                RoomContinentsListDialog.a6(this.a, view);
            }
        });
        Y5().swipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: ta.w
            public final void A1() {
                RoomContinentsListDialog.b6();
            }
        });
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected boolean O5() {
        return true;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void Q5(Window window) {
        WindowManager.LayoutParams attributes;
        super.Q5(window);
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.dimAmount = 0.3f;
    }

    public final x Z5() {
        return (x) this.i.a(this, l[0]);
    }

    @Override // sa.c.a
    public void a(int i) {
        Y5().viewpager.setCurrentItem(i, true);
    }

    public final void c6(x xVar) {
        this.i.b(this, l[0], xVar);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    public void onDestroyView() {
        Y5().viewpager.clearOnPageChangeListeners();
        Y5().swipeRefresh.setRefreshing(false);
        try {
            try {
                if (tf.a.b(W5()) && (this.d instanceof FragmentActivity)) {
                    FragmentActivity context = getContext();
                    r.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    androidx.fragment.app.u supportFragmentManager = context.getSupportFragmentManager();
                    r.g(supportFragmentManager, "getSupportFragmentManager(...)");
                    Iterator it = W5().iterator();
                    while (it.hasNext()) {
                        supportFragmentManager.o().r((ContinentsDetailInfoFragment) it.next()).j();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            W5().clear();
            X5().clear();
            super.onDestroyView();
        } catch (Throwable th) {
            W5().clear();
            throw th;
        }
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
    @Override // com.kiyo.mobile.presenter.home.IHomeView
    public void onGetVideoRoomContinentsResult(List list) {
        X5().clear();
        W5().clear();
        int i = 0;
        Y5().swipeRefresh.setRefreshing(false);
        if (list != null) {
            if ((!list.isEmpty() ? list : null) != null) {
                Y5().swipeRefresh.setEnabled(false);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    int i2 = i + 1;
                    ContinentsInfo continentsInfo = (ContinentsInfo) it.next();
                    String continentName = continentsInfo.getContinentName();
                    ArrayList<CountryInfo> countryList = continentsInfo.getCountryList();
                    r.g(countryList, "getCountryList(...)");
                    ArrayList arrayList = new ArrayList(kotlin.collections.u.y(countryList, 10));
                    for (CountryInfo countryInfo : countryList) {
                        if (r.c(countryInfo.getCountryName(), continentsInfo.getContinentName())) {
                            continentName = countryInfo.getCountryNameStr(getContext());
                        }
                        arrayList.add(q.a);
                    }
                    X5().add(new TabInfo(i, continentName));
                    List listW5 = W5();
                    ContinentsDetailInfoFragment.a aVar = ContinentsDetailInfoFragment.k;
                    String continentName2 = continentsInfo.getContinentName();
                    r.g(continentName2, "getContinentName(...)");
                    ArrayList countryList2 = continentsInfo.getCountryList();
                    r.g(countryList2, "getCountryList(...)");
                    ContinentsDetailInfoFragment continentsDetailInfoFragmentA = aVar.a(continentName2, countryList2);
                    continentsDetailInfoFragmentA.c6(this);
                    listW5.add(continentsDetailInfoFragmentA);
                    i = i2;
                }
                MagicIndicator magicIndicator = Y5().magicIndicator;
                rc.b bVar = new rc.b(getContext());
                c cVar = new c(X5());
                cVar.p(this);
                cVar.o(R.color.color_7c7d7f);
                cVar.q(R.color.color_333333);
                cVar.k(20.0f);
                cVar.m(13.0f);
                cVar.j(R.color.color_FFFFC839);
                bVar.setAdapter(cVar);
                magicIndicator.setNavigator(bVar);
                RtlViewPagerFixed rtlViewPagerFixed = Y5().viewpager;
                androidx.fragment.app.u childFragmentManager = getChildFragmentManager();
                r.g(childFragmentManager, "getChildFragmentManager(...)");
                rtlViewPagerFixed.setAdapter(new d(childFragmentManager, W5()));
                rtlViewPagerFixed.setOffscreenPageLimit(X5().size());
                oc.c.a(Y5().magicIndicator, Y5().viewpager);
                return;
            }
        }
        toast(getString(R.string.return_data_error));
        dismiss();
    }
}