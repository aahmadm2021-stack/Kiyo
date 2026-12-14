package com.kiyo.mobile.ui.login.activity;

import android.content.Intent;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.presenter.login.ILoginMvpView;
import com.kiyo.mobile.presenter.login.LoginPresenter;
import com.kiyo.mobile.ui.login.adapter.SelectCountryAdapter;
import com.netease.nim.uikit.R;
import com.netease.nimlib.sdk.event.model.NimOnlineStateEvent;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import java.util.ArrayList;
import java.util.List;

@lf.b(LoginPresenter.class)
public final class SelectCountryActivity extends BaseMvpListActivity<SelectCountryAdapter, ILoginMvpView, LoginPresenter> implements ILoginMvpView {
    public static final a j = new a(null);
    private List h;
    private EditText i;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final void a(FragmentActivity fragmentActivity) {
            kotlin.jvm.internal.r.h(fragmentActivity, "fragmentActivity");
            fragmentActivity.startActivityForResult(new Intent(fragmentActivity, SelectCountryActivity.class), NimOnlineStateEvent.MODIFY_EVENT_CONFIG);
        }

        private a() {
        }
    }

    private final boolean A2(String str, String str2) {
        if (str == null) {
            return false;
        }
        return kotlin.text.q.U(str, str2, true);
    }

    private final void B2() {
        if (!tf.a.a(this.h)) {
            n1(this.h);
            return;
        }
        List countryInfo = DemoCache.readCountryInfo();
        this.h = countryInfo;
        if (tf.a.a(countryInfo)) {
            getMvpPresenter().getCountryList();
        } else {
            n1(this.h);
        }
    }

    public static final boolean L2(SelectCountryActivity selectCountryActivity, TextView textView, int i, KeyEvent keyEvent) {
        if (textView.getId() != R.id.et_search) {
            return true;
        }
        EditText editText = selectCountryActivity.i;
        if (editText == null) {
            kotlin.jvm.internal.r.z("etSearch");
            editText = null;
        }
        Editable text = editText.getText();
        selectCountryActivity.N2(text != null ? text.toString() : null);
        return true;
    }

    public static final void M2(SelectCountryActivity selectCountryActivity, View view) {
        EditText editText = selectCountryActivity.i;
        if (editText == null) {
            kotlin.jvm.internal.r.z("etSearch");
            editText = null;
        }
        Editable text = editText.getText();
        selectCountryActivity.N2(text != null ? text.toString() : null);
    }

    private final void N2(String str) {
        ArrayList arrayList;
        if (str == null || str.length() == 0) {
            n1(this.h);
            return;
        }
        List list = this.h;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                CountryInfo countryInfo = (CountryInfo) obj;
                if (A2(countryInfo.getCountryName(), str) || A2(countryInfo.getCountryNameAr(), str) || A2(countryInfo.getCountryNameCn(), str) || A2(countryInfo.getCountryNameVi(), str) || A2(countryInfo.getCountryNameIn(), str) || A2(countryInfo.getCountryNameEs(), str) || A2(countryInfo.getCountryNameTw(), str) || A2(countryInfo.getCountryNamePt(), str) || A2(countryInfo.getCountryNameTh(), str)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        n1(arrayList);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected int H1() {
        return R.layout.activity_layout_select_country;
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public SelectCountryAdapter J1() {
        return new SelectCountryAdapter();
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void Q1() {
        ((SelectCountryAdapter) this.a).setOnItemClickListener(this);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void Y1() {
        super.Y1();
        TextView textView = (EditText) findViewById(R.id.et_search);
        this.i = textView;
        if (textView == null) {
            kotlin.jvm.internal.r.z("etSearch");
            textView = null;
        }
        textView.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.kiyo.mobile.ui.login.activity.v0
            public final boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                return SelectCountryActivity.L2(this.a, textView2, i, keyEvent);
            }
        });
        findViewById(R.id.bt_search).setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.w0
            public final void onClick(View view) {
                SelectCountryActivity.M2(this.a, view);
            }
        });
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void b2() {
        FirebaseStatisticManager.onFirebaseEvent("access_countrypage");
        B2();
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void h2() {
        B2();
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected String l2() {
        String string = getString(R.string.please_select_country);
        kotlin.jvm.internal.r.g(string, "getString(...)");
        return string;
    }

    public void onGetCountryListResult(List list) {
        this.h = list;
        n1(list);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CountryInfo countryInfo;
        List data = ((SelectCountryAdapter) this.a).getData();
        kotlin.jvm.internal.r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (countryInfo = (CountryInfo) data.get(i)) == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("selectedCountry", countryInfo);
        setResult(-1, intent);
        finish();
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public void onReloadData() {
        getMvpPresenter().getCountryList();
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected boolean w1() {
        return false;
    }
}