package com.kiyo.mobile.ui.login.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.presenter.login.LoginPresenter;
import com.kiyo.mobile.presenter.login.a;
import com.kiyo.mobile.presenter.login.b;
import com.kiyo.mobile.ui.login.adapter.SelectCountryAdapter;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import e9.b;
import f9.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.t;
import kotlin.text.k;
import m9.a;
import z4.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpListActivity<Lcom/kiyo/mobile/ui/login/adapter/SelectCountryAdapter;Lcom/kiyo/mobile/presenter/login/ILoginMvpView;Lcom/kiyo/mobile/presenter/login/LoginPresenter;>;Lcom/kiyo/mobile/presenter/login/ILoginMvpView;
@b("Lcom/kiyo/mobile/presenter/login/LoginPresenter;")
public final class SelectCountryActivity extends com.kiyo.mobile.base.activity.BaseMvpListActivity implements com.kiyo.mobile.presenter.login.ILoginMvpView {
    public static final com.kiyo.mobile.ui.login.activity.SelectCountryActivity$a j;
    private java.util.List h;
    private android.widget.EditText i;

    static {
        SelectCountryActivity$a v0 = new SelectCountryActivity$a(0);
        SelectCountryActivity.j = v0;
    }

    public SelectCountryActivity() {
        super();
    }

    public static boolean d2(com.kiyo.mobile.ui.login.activity.SelectCountryActivity p0, android.widget.TextView p1, int p2, android.view.KeyEvent p3) {
        boolean p0 = SelectCountryActivity.n2(p0, p1, p2, p3);
        return p0;
    }

    public static void f2(com.kiyo.mobile.ui.login.activity.SelectCountryActivity p0, android.view.View p1) {
        SelectCountryActivity.v2(p0, p1);
    }

    private final boolean h2(String p0, String p1) {
        if (p0 == 0) {
            return 0;
        }
        boolean p0 = k.G(0, p1, 1);
        return p0;
    }

    private final void k2() {
        boolean v0 = a.a(this.h);
        if (v0 != 0) {
            List v0 = DemoCache.readCountryInfo();
            this.h = v0;
            boolean v0 = a.a(v0);
            if (v0 != 0) {
                AbstractMvpPresenter v0 = this.getMvpPresenter();
                ((LoginPresenter) v0).getCountryList();
            } else {
                this.q1(this.h);
                this.q1(this.h);
            }
        }
    }

    private static final boolean n2(com.kiyo.mobile.ui.login.activity.SelectCountryActivity p0, android.widget.TextView p1, int p2, android.view.KeyEvent p3) {
        t.f(p0, "this$0");
        int p1 = p1.getId();
        if (p1 == R.id.et_search) {
            if (p0.i == 0) {
                t.x("etSearch");
            }
            Editable p1 = 0.getText();
            if (p1 != 0) {
                String p2 = p1.toString();
            }
            p0.w2(p2);
        }
        return 1;
    }

    private static final void v2(com.kiyo.mobile.ui.login.activity.SelectCountryActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.i == 0) {
            t.x("etSearch");
        }
        Editable p1 = 0.getText();
        if (p1 != 0) {
            String v0 = p1.toString();
        }
        p0.w2(v0);
    }

    private final void w2(String p0) {
        if (p0 != 0) {
            int v2 = p0.length();
            if (v2 == 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                this.q1(this.h);
                return;
            }
            if (this.h != 0) {
                ArrayList v3 = new ArrayList();
                Iterator v2 = ((Iterable) this.h).iterator();
                boolean v4 = v2.hasNext();
                if (v4 != 0) {
                    Object v4 = v2.next();
                    String v6 = ((CountryInfo) v4).getCountryName();
                    boolean v6 = this.h2(v6, this.h);
                    if (v6 == 0) {
                        String v6 = ((CountryInfo) v4).getCountryNameAr();
                        boolean v6 = this.h2(v6, this.h);
                        if (v6 == 0) {
                            String v6 = ((CountryInfo) v4).getCountryNameCn();
                            boolean v6 = this.h2(v6, this.h);
                            if (v6 == 0) {
                                String v6 = ((CountryInfo) v4).getCountryNameVi();
                                boolean v6 = this.h2(v6, this.h);
                                if (v6 == 0) {
                                String v6 = ((CountryInfo) v4).getCountryNameIn();
                                boolean v6 = this.h2(v6, this.h);
                                if (v6 == 0) {
                                String v6 = ((CountryInfo) v4).getCountryNameEs();
                                boolean v6 = this.h2(v6, this.h);
                                if (v6 != 0) { /* -> :cond_8f */ }
                                String v6 = ((CountryInfo) v4).getCountryNameTw();
                                boolean v6 = this.h2(v6, this.h);
                                if (v6 != 0) { /* -> :cond_8f */ }
                                String v6 = ((CountryInfo) v4).getCountryNamePt();
                                boolean v6 = this.h2(v6, this.h);
                                if (v6 != 0) { /* -> :cond_8f */ }
                                String v5 = ((CountryInfo) v4).getCountryNameTh();
                                boolean v5 = this.h2(v5, this.h);
                                if (v5 == 0) { /* -> :cond_8d */ }
                                } else {
                                }
                                if (1 == 0) { /* -> :cond_25 */ }
                                v3.add(v4);
                                // loop back -> :goto_25
                                this.q1(0);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    protected int C1() {
        return R.layout.activity_layout_select_country;
    }

    public com.chad.library.adapter.base.BaseQuickAdapter E1() {
        SelectCountryAdapter v0 = this.l2();
        return v0;
    }

    protected void H1() {
        ((SelectCountryAdapter) this.a).setOnItemClickListener(this);
    }

    protected void I1() {
        this.I1();
        View v0 = this.findViewById(R.id.et_search);
        t.e(v0, "findViewById(...)");
        this.i = ((EditText) v0);
        if (((EditText) v0) == 0) {
            t.x("etSearch");
        }
        w v1 = new w(this);
        0.setOnEditorActionListener(v1);
        View v0 = this.findViewById(R.id.bt_search);
        x v1 = new x(this);
        v0.setOnClickListener(v1);
    }

    protected void K1() {
        b.c("access_countrypage");
        this.k2();
    }

    protected void O1() {
        this.k2();
    }

    protected String Q1() {
        String v0 = this.getString(R.string.please_select_country);
        t.e(v0, "getString(...)");
        return v0;
    }

    protected com.kiyo.mobile.ui.login.adapter.SelectCountryAdapter l2() {
        SelectCountryAdapter v0 = new SelectCountryAdapter();
        return v0;
    }

    public void onFilterSmsSuccess(com.tongdaxing.xchat_core.auth.SmsFilterInfo p0) {
        b.a(this, p0);
    }

    public void onGetCountryListResult(java.util.List p0) {
        this.h = p0;
        this.q1(p0);
    }

    public void onInitCheckUserInfoFail(String p0) {
        a.a(this, p0);
    }

    public void onInitCheckUserInfoSuccess(boolean p0) {
        a.b(this, p0);
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        List p0 = ((SelectCountryAdapter) this.a).getData();
        t.c(p0);
        boolean p1 = ((Collection) p0).isEmpty();
        if ((p1 ^ 1) != 0) {
            if (p2 >= 0) {
                int p1 = p0.size();
                if (p2 < p1) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p0 = 0.get(p2);
                    if (((CountryInfo) p0) != 0) {
                        Intent p1 = new Intent();
                        p1.putExtra("selectedCountry", ((CountryInfo) p0));
                        this.setResult(-1, p1);
                        this.finish();
                    }
                }
            }
        }
    }

    public void onReloadData() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((LoginPresenter) v0).getCountryList();
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    protected boolean t1() {
        return 0;
    }

    // === Inner / Anonymous Class: SelectCountryActivity$a ===
    // Source file: SourceFile
    public final class SelectCountryActivity$a {
        private SelectCountryActivity$a() {
            super();
        }

        public SelectCountryActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(androidx.fragment.app.FragmentActivity p0) {
            t.f(p0, "fragmentActivity");
            Intent v0 = new Intent(p0, SelectCountryActivity.class);
            p0.startActivityForResult(v0, 10001);
        }

    }
}
