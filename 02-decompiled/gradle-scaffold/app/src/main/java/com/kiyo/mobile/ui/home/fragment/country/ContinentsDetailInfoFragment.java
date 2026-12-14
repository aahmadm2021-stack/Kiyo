package com.kiyo.mobile.ui.home.fragment.country;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.f;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.home.HomePresenter;
import com.kiyo.mobile.presenter.home.IHomeView;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.home.adpater.ContinentsDetailInfoAdapter;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import lf.b;
import ta.x;

@b(HomePresenter.class)
public final class ContinentsDetailInfoFragment extends BaseMvpListFragment<ContinentsDetailInfoAdapter, IHomeView, HomePresenter> implements IHomeView, BaseQuickAdapter.OnItemClickListener {
    private final v g = new v();
    private ArrayList h = new ArrayList();
    private String i;
    private String j;
    static final /* synthetic */ j[] l = {u.f(new MutablePropertyReference1Impl(ContinentsDetailInfoFragment.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/ui/home/dialog/RoomContinentsListDialogDelegate;", 0))};
    public static final a k = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final ContinentsDetailInfoFragment a(String str, ArrayList arrayList) {
            r.h(str, "continentName");
            r.h(arrayList, "countryList");
            ContinentsDetailInfoFragment continentsDetailInfoFragment = new ContinentsDetailInfoFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("COUNTRY_LIST", arrayList);
            bundle.putString("CONTINENT_NAME", str);
            continentsDetailInfoFragment.setArguments(bundle);
            return continentsDetailInfoFragment;
        }

        private a() {
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public boolean I5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public boolean J5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void O5() {
        ((ContinentsDetailInfoAdapter) this.c).setOnItemClickListener(this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void P5() {
        Object next;
        ArrayList arrayList = this.h;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((CountryInfo) obj).isHot()) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.size() < 2) {
                CountryInfo countryInfo = (CountryInfo) kotlin.collections.u.d0(arrayList, 1);
                if (countryInfo != null) {
                    countryInfo.setHot(true);
                }
                CountryInfo countryInfo2 = (CountryInfo) kotlin.collections.u.d0(arrayList, 2);
                if (countryInfo2 != null) {
                    countryInfo2.setHot(true);
                }
            }
            String str = this.j;
            if (str != null && str.length() != 0) {
                Iterator it = arrayList.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!r.c(((CountryInfo) next).getCountryName(), this.j));
                CountryInfo countryInfo3 = (CountryInfo) next;
                if (countryInfo3 != null) {
                    String countryIcon = countryInfo3.getCountryIcon();
                    CountryInfo countryInfo4 = countryIcon == null || countryIcon.length() == 0 ? null : countryInfo3;
                    if (countryInfo4 != null) {
                        arrayList.remove(countryInfo4);
                        arrayList.add(1, countryInfo4);
                    }
                }
            }
        }
        F5(this.h);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected RecyclerView.LayoutManager Q5() {
        Context context = this.mContext;
        r.g(context, "mContext");
        return new NoBugGridLayoutManager(context, 3, 0, false, 12, null);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void R5() {
        int iA = f.a(this.mContext, 6.0f);
        this.b.setPadding(iA, 0, iA, 0);
    }

    public final x a6() {
        return (x) this.g.a(this, l[0]);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public ContinentsDetailInfoAdapter N5() {
        String str = this.j;
        if (str == null) {
            str = "";
        }
        return new ContinentsDetailInfoAdapter(str);
    }

    public final void c6(x xVar) {
        this.g.b(this, l[0], xVar);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        r.h(layoutInflater, "inflater");
        Object objA = tf.b.a("last_click_home_country_" + this.i, "");
        r.f(objA, "null cannot be cast to non-null type kotlin.String");
        this.j = (String) objA;
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onDestroyView() {
        ArrayList arrayList = this.h;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.h = null;
        super.onDestroyView();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        ArrayList arrayList;
        ArrayList parcelableArrayList = bundle != null ? bundle.getParcelableArrayList("COUNTRY_LIST") : null;
        if (parcelableArrayList != null && (arrayList = this.h) != null) {
            arrayList.addAll(parcelableArrayList);
        }
        this.i = bundle != null ? bundle.getString("CONTINENT_NAME") : null;
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CountryInfo countryInfo;
        List data = ((ContinentsDetailInfoAdapter) this.c).getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (countryInfo = (CountryInfo) data.get(i)) == null) {
            return;
        }
        x xVarA6 = a6();
        if (xVarA6 != null) {
            xVarA6.I3(countryInfo);
        }
        String str = "last_click_home_country_" + this.i;
        String countryName = countryInfo.getCountryName();
        r.g(countryName, "getCountryName(...)");
        tf.b.b(str, countryName);
    }
}