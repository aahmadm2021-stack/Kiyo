package com.kiyo.mobile.ui.search;

import a5.a;
import a5.b;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.hi.dhl.binding.databind.a;
import com.juxiao.androidx.international.utils.f;
import com.juxiao.androidx.international.widget.tags.RtlTagFlowLayout;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.presenter.home.SearchRoomPresenter;
import com.kiyo.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.tongdaxing.erban.databinding.ActivitySearchRoomBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import e9.b;
import f9.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.s;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.j;
import kotlin.reflect.l;
import kotlin.text.k;
import kotlin.v;
import m9.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lcom/kiyo/mobile/presenter/home/IRoomSearchView;Lcom/kiyo/mobile/presenter/home/SearchRoomPresenter;>;Lcom/kiyo/mobile/presenter/home/IRoomSearchView;
@b("Lcom/kiyo/mobile/presenter/home/SearchRoomPresenter;")
public final class SearchActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements com.kiyo.mobile.presenter.home.IRoomSearchView {
    public static final com.kiyo.mobile.ui.search.SearchActivity$a f;
    static final kotlin.reflect.j[] g;
    private final kotlin.f a;
    private final kotlin.f b;
    private final kotlin.f c;
    private final com.hi.dhl.binding.databind.a d;
    private String e;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(SearchActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivitySearchRoomBinding;", 0);
        l v1 = w.h(v1);
        new j[][1][0] = v1;
        SearchActivity.g = new j[][1];
        SearchActivity$a v0 = new SearchActivity$a(0);
        SearchActivity.f = v0;
    }

    public SearchActivity() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, SearchActivity$_searchCacheJson$2.INSTANCE);
        this.a = v0;
        f v0 = g.a(LazyThreadSafetyMode.NONE, SearchActivity$_jsonList$2.INSTANCE);
        this.b = v0;
        f v0 = g.a(LazyThreadSafetyMode.NONE, SearchActivity$_searchAdapter$2.INSTANCE);
        this.c = v0;
        new a().<init>(this, R.layout.activity_search_room, 0, 4, 0);
        this.d = new a();
    }

    private final com.kiyo.mobile.ui.search.SearchAdapter C1() {
        Object v0 = this.c.getValue();
        return ((SearchAdapter) v0);
    }

    private final com.tongdaxing.xchat_framework.util.util.json.Json E1() {
        Object v0 = this.a.getValue();
        return ((Json) v0);
    }

    private final void F1(String p0) {
        boolean v0 = TextUtils.isEmpty(p0);
        if (v0 != 0) {
            return;
        }
        Json v0 = this.E1();
        String[] v0 = v0.key_names();
        if (v0.length > 9) {
            Json v1 = this.E1();
            v1.remove(v0[0]);
        }
        Json v0 = this.E1();
        v0.set(p0, "");
        Json p0 = this.E1();
        String p0 = p0.toString();
        b.b("search_history", p0);
        this.M1();
    }

    private static final void H1(com.kiyo.mobile.ui.search.SearchActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.finish();
    }

    private static final void I1(com.kiyo.mobile.ui.search.SearchActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.t1();
    }

    private static final void K1(com.kiyo.mobile.ui.search.SearchActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.N1();
    }

    private static final void L1(com.kiyo.mobile.ui.search.SearchActivity p0, int p1) {
        t.f(p0, "this$0");
        ActivitySearchRoomBinding p1 = p0.u1();
        Editable p1 = p1.searchEdit.getText();
        String p1 = String.valueOf(p1);
        int v0 = p1.length();
        if (0 <= (v0 - 1)) {
            if (0 == 0) {
            } else {
            }
            char v5 = p1.charAt((v0 - 1));
            int v5 = t.h(v5, 32);
            if (v5 <= 0) {
            } else {
            }
            if (0 == 0) {
                if (0 == 0) {
                    // loop back -> :goto_1c
                }
                // loop back -> :goto_1c
            }
            if (0 == 0) {
            } else {
                // loop back -> :goto_1c
            }
        }
        CharSequence p1 = p1.subSequence((0 + 1), (((v0 - 1) + -1) + 1));
        String p1 = p1.toString();
        p0.F1(p1);
    }

    private final void M1() {
        List v0 = this.w1();
        v0.clear();
        Json v0 = this.E1();
        String[] v0 = v0.key_names();
        ArrayList v1 = new ArrayList(v0.length);
        if (0 < v0.length) {
            if (v0[0] != 0) {
                int v7 = v0[0].length();
                if (v7 == 0) {
                } else {
                }
            }
            if (0 == 0) {
                List v5 = this.w1();
                v5.add(v0[0]);
            }
            v1.add(v.a);
            // loop back -> :goto_18
        }
        List v0 = this.w1();
        int v0 = v0.size();
        if (v0 > 0) {
            List v0 = this.w1();
            s.C(v0);
            ActivitySearchRoomBinding v0 = this.u1();
            v0.groupSearchHistory.setVisibility(0);
            List v0 = this.w1();
            SearchActivity$c v1 = new SearchActivity$c(this, v0);
            boolean v0 = f.a(this);
            if (v0 != 0) {
                ActivitySearchRoomBinding v0 = this.u1();
                v0.flowSearch.setGravity(v.a);
            }
            ActivitySearchRoomBinding v0 = this.u1();
            v0.flowSearch.setAdapter(v1);
            ActivitySearchRoomBinding v0 = this.u1();
            SearchActivity$b v1 = new SearchActivity$b(this);
            v0.flowSearch.setOnTagClickListener(v1);
            return;
        }
        ActivitySearchRoomBinding v0 = this.u1();
        v0.groupSearchHistory.setVisibility(8);
    }

    private final void N1() {
        ActivitySearchRoomBinding v0 = this.u1();
        Editable v0 = v0.searchEdit.getText();
        String v0 = String.valueOf(v0);
        CharSequence v0 = k.I0(v0);
        String v0 = v0.toString();
        int v1 = v0.length();
        if (v1 == 0) {
        } else {
        }
        if (0 == 0) {
            boolean v1 = t.a(v0, this.e);
            if (v1 != 0) {
            } else {
                this.hideIME();
                this.showLoading();
                this.e = v0;
                AbstractMvpPresenter v1 = this.getMvpPresenter();
                ((SearchRoomPresenter) v1).roomSearch(v0);
            }
        }
    }

    public static void l1(com.kiyo.mobile.ui.search.SearchActivity p0, android.view.View p1) {
        SearchActivity.K1(p0, p1);
    }

    public static void n1(com.kiyo.mobile.ui.search.SearchActivity p0, android.view.View p1) {
        SearchActivity.H1(p0, p1);
    }

    public static void o1(com.kiyo.mobile.ui.search.SearchActivity p0, android.view.View p1) {
        SearchActivity.I1(p0, p1);
    }

    public static void p1(com.kiyo.mobile.ui.search.SearchActivity p0, int p1) {
        SearchActivity.L1(p0, p1);
    }

    public static final com.tongdaxing.erban.databinding.ActivitySearchRoomBinding q1(com.kiyo.mobile.ui.search.SearchActivity p0) {
        ActivitySearchRoomBinding p0 = p0.u1();
        return p0;
    }

    public static final java.util.List r1(com.kiyo.mobile.ui.search.SearchActivity p0) {
        List p0 = p0.w1();
        return p0;
    }

    public static final void s1(com.kiyo.mobile.ui.search.SearchActivity p0) {
        p0.N1();
    }

    private final void t1() {
        b.b("search_history", "");
        Json v0 = this.E1();
        v0.clear();
        this.M1();
    }

    private final com.tongdaxing.erban.databinding.ActivitySearchRoomBinding u1() {
        ViewDataBinding v0 = this.d.h(this, SearchActivity.g[0]);
        return ((ActivitySearchRoomBinding) v0);
    }

    private final java.util.List w1() {
        Object v0 = this.b.getValue();
        return ((List) v0);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        ActivitySearchRoomBinding p0 = this.u1();
        new NoBugLinearLayoutManager().<init>(this, 0, 0, 6, 0);
        p0.recyclerView.setLayoutManager(new NoBugLinearLayoutManager());
        SearchAdapter v0 = this.C1();
        p0.recyclerView.setAdapter(v0);
        p0.recyclerView.setHasFixedSize(1);
        p0.recyclerView.setItemAnimator(0);
        ActivitySearchRoomBinding p0 = this.u1();
        a v0 = new a(this);
        p0.ivBack.setOnClickListener(v0);
        ActivitySearchRoomBinding p0 = this.u1();
        b v0 = new b(this);
        p0.ivSearchClearHistory.setOnClickListener(v0);
        ActivitySearchRoomBinding p0 = this.u1();
        c v0 = new c(this);
        p0.tvCancel.setOnClickListener(v0);
        SearchAdapter p0 = this.C1();
        d v0 = new d(this);
        p0.a = v0;
        this.M1();
    }

    public void onSearchRoomListResult(java.util.List p0) {
        if (((Collection) p0) != 0) {
            boolean v0 = ((Collection) p0).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                SearchAdapter p0 = this.C1();
                p0.setNewData(0);
                boolean p0 = NetworkUtils.isNetworkAvailable(this);
                if (p0 != 0) {
                    String p0 = this.getString(R.string.search_no_data);
                    this.showNoData(p0);
                } else {
                    this.showNetworkErr();
                    this.hideStatus();
                    SearchAdapter v0 = this.C1();
                    v0.setNewData(p0);
                }
            }
        }
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    // === Inner / Anonymous Class: SearchActivity$a ===
    // Source file: SourceFile
    public final class SearchActivity$a {
        private SearchActivity$a() {
            super();
        }

        public SearchActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, SearchActivity.class);
            p0.startActivity(v0);
        }

    }

    // === Inner / Anonymous Class: SearchActivity$b ===
    // Source file: SourceFile
    public final class SearchActivity$b implements com.juxiao.androidx.international.widget.tags.RtlTagFlowLayout$b {
        final com.kiyo.mobile.ui.search.SearchActivity a;

        SearchActivity$b(com.kiyo.mobile.ui.search.SearchActivity p0) {
            this.a = p0;
            super();
        }

        public boolean a(android.view.View p0, int p1, a5.a p2) {
            List p0 = SearchActivity.r1(this.a);
            Object p0 = p0.get(p1);
            ActivitySearchRoomBinding p1 = SearchActivity.q1(this.a);
            p1.searchEdit.setText(((String) p0));
            ActivitySearchRoomBinding p1 = SearchActivity.q1(this.a);
            int p0 = ((String) p0).length();
            p1.searchEdit.setSelection(p0);
            SearchActivity.s1(this.a);
            return 0;
        }

    }

    // === Inner / Anonymous Class: SearchActivity$c ===
    // Source file: SourceFile
    public final class SearchActivity$c extends a5.b {
        final com.kiyo.mobile.ui.search.SearchActivity d;

        SearchActivity$c(com.kiyo.mobile.ui.search.SearchActivity p0, java.util.List p1) {
            this.d = p0;
            super(p1);
        }

        public android.view.View d(a5.a p0, int p1, Object p2) {
            View p0 = this.i(p0, p1, ((String) p2));
            return p0;
        }

        public android.view.View i(a5.a p0, int p1, String p2) {
            LayoutInflater p0 = this.d.getLayoutInflater();
            ActivitySearchRoomBinding p1 = SearchActivity.q1(this.d);
            View p0 = p0.inflate(R.layout.tv_flowlayout_menu_search, p1.flowSearch, 0);
            t.d(p0, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatTextView");
            ((AppCompatTextView) p0).setText(p2);
            return ((AppCompatTextView) p0);
        }

    }
}
