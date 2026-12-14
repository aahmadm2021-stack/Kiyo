package com.kiyo.mobile.ui.search;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.juxiao.androidx.international.widget.tags.RtlTagFlowLayout;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.presenter.home.IRoomSearchView;
import com.kiyo.mobile.presenter.home.SearchRoomPresenter;
import com.kiyo.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.kiyo.mobile.ui.search.SearchActivity;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivitySearchRoomBinding;
import com.tongdaxing.xchat_core.callback.BaseAdapterItemListener;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.q;
import kotlin.reflect.j;
import vh.l;

@lf.b(SearchRoomPresenter.class)
public final class SearchActivity extends BaseMvpActivity<IRoomSearchView, SearchRoomPresenter> implements IRoomSearchView {
    private final f a;
    private final f b;
    private final f c;
    private final com.hi.dhl.binding.databind.a d;
    private String e;
    static final /* synthetic */ j[] g = {u.i(new PropertyReference1Impl(SearchActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivitySearchRoomBinding;", 0))};
    public static final a f = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            context.startActivity(new Intent(context, SearchActivity.class));
        }

        private a() {
        }
    }

    public static final class b implements RtlTagFlowLayout.b {
        b() {
        }

        @Override // com.juxiao.androidx.international.widget.tags.RtlTagFlowLayout.b
        public boolean a(View view, int i, k6.a aVar) {
            String str = (String) SearchActivity.this.Y1().get(i);
            SearchActivity.this.Q1().searchEdit.setText(str);
            SearchActivity.this.Q1().searchEdit.setSelection(str.length());
            SearchActivity.this.r2();
            return false;
        }
    }

    public static final class c extends com.juxiao.androidx.international.widget.tags.a {
        c(List list) {
            super(list);
        }

        @Override // com.juxiao.androidx.international.widget.tags.a
        public View d(k6.a aVar, int i, String str) {
            AppCompatTextView appCompatTextViewInflate = SearchActivity.this.getLayoutInflater().inflate(R.layout.tv_flowlayout_menu_search, SearchActivity.this.Q1().flowSearch, false);
            r.f(appCompatTextViewInflate, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatTextView");
            AppCompatTextView appCompatTextView = appCompatTextViewInflate;
            appCompatTextView.setText(str);
            return appCompatTextView;
        }
    }

    public SearchActivity() {
        vh.a aVar = new vh.a() { // from class: fc.e
            public final Object invoke() {
                return SearchActivity.B1();
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = g.a(lazyThreadSafetyMode, aVar);
        this.b = g.a(lazyThreadSafetyMode, new vh.a() { // from class: fc.f
            public final Object invoke() {
                return SearchActivity.w1();
            }
        });
        this.c = g.a(lazyThreadSafetyMode, new vh.a() { // from class: fc.g
            public final Object invoke() {
                return SearchActivity.y1();
            }
        });
        this.d = new com.hi.dhl.binding.databind.a(this, R.layout.activity_search_room, (l) null, 4, (k) null);
    }

    public static final Json B1() {
        Object objA = tf.b.a("search_history", "");
        r.f(objA, "null cannot be cast to non-null type kotlin.String");
        return Json.Companion.parse((String) objA);
    }

    private final void O1() {
        tf.b.b("search_history", "");
        c2().clear();
        n2();
    }

    public final ActivitySearchRoomBinding Q1() {
        return (ActivitySearchRoomBinding) this.d.i(this, g[0]);
    }

    public final List Y1() {
        return (List) this.b.getValue();
    }

    private final SearchAdapter b2() {
        return (SearchAdapter) this.c.getValue();
    }

    private final Json c2() {
        return (Json) this.a.getValue();
    }

    private final void d2(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] strArrKey_names = c2().key_names();
        if (strArrKey_names.length > 9) {
            c2().remove(strArrKey_names[0]);
        }
        c2().set(str, "");
        tf.b.b("search_history", c2().toString());
        n2();
    }

    public static final void e2(SearchActivity searchActivity, View view) {
        searchActivity.finish();
    }

    public static final void h2(SearchActivity searchActivity, View view) {
        searchActivity.O1();
    }

    public static final void k2(SearchActivity searchActivity, View view) {
        searchActivity.r2();
    }

    public static final void l2(SearchActivity searchActivity, int i) {
        String strValueOf = String.valueOf(searchActivity.Q1().searchEdit.getText());
        int length = strValueOf.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = r.j(strValueOf.charAt(!z ? i2 : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i2++;
            } else {
                z = true;
            }
        }
        searchActivity.d2(strValueOf.subSequence(i2, length + 1).toString());
    }

    private final void n2() {
        Y1().clear();
        CharSequence[] charSequenceArrKey_names = c2().key_names();
        ArrayList arrayList = new ArrayList(charSequenceArrKey_names.length);
        for (CharSequence charSequence : charSequenceArrKey_names) {
            if (charSequence != null && charSequence.length() != 0) {
                Y1().add(charSequence);
            }
            arrayList.add(q.a);
        }
        if (Y1().size() <= 0) {
            Q1().groupSearchHistory.setVisibility(8);
            return;
        }
        kotlin.collections.u.N(Y1());
        Q1().groupSearchHistory.setVisibility(0);
        c cVar = new c(Y1());
        if (com.juxiao.androidx.international.utils.a.a(this)) {
            Q1().flowSearch.setGravity(1);
        }
        Q1().flowSearch.setAdapter(cVar);
        Q1().flowSearch.setOnTagClickListener(new b());
    }

    public final void r2() {
        String string = kotlin.text.q.c1(String.valueOf(Q1().searchEdit.getText())).toString();
        if (string.length() == 0 || r.c(string, this.e)) {
            return;
        }
        hideIME();
        showLoading();
        this.e = string;
        getMvpPresenter().roomSearch(string);
    }

    public static final ArrayList w1() {
        return new ArrayList(0);
    }

    public static final SearchAdapter y1() {
        return new SearchAdapter();
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        RecyclerView recyclerView = Q1().recyclerView;
        recyclerView.setLayoutManager(new NoBugLinearLayoutManager(this, 0, false, 6, null));
        recyclerView.setAdapter(b2());
        recyclerView.setHasFixedSize(true);
        recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        Q1().ivBack.setOnClickListener(new View.OnClickListener() { // from class: fc.a
            public final void onClick(View view) {
                SearchActivity.e2(this.a, view);
            }
        });
        Q1().ivSearchClearHistory.setOnClickListener(new View.OnClickListener() { // from class: fc.b
            public final void onClick(View view) {
                SearchActivity.h2(this.a, view);
            }
        });
        Q1().tvCancel.setOnClickListener(new View.OnClickListener() { // from class: fc.c
            public final void onClick(View view) {
                SearchActivity.k2(this.a, view);
            }
        });
        b2().a = new BaseAdapterItemListener() { // from class: fc.d
            public final void onItemClick(int i) {
                SearchActivity.l2(this.a, i);
            }
        };
        n2();
    }

    @Override // com.kiyo.mobile.presenter.home.IRoomSearchView
    public void onSearchRoomListResult(List list) {
        if (list != null && !list.isEmpty()) {
            hideStatus();
            b2().setNewData(list);
            return;
        }
        b2().setNewData((List) null);
        if (NetworkUtils.isNetworkAvailable(this)) {
            showNoData(getString(R.string.search_no_data));
        } else {
            showNetworkErr();
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}