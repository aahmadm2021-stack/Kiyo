package com.kiyo.mobile.ui.me.setting.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import com.blankj.utilcode.util.h0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.international.utils.LanguageUtils;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.model.InitModel;
import com.kiyo.mobile.ui.launch.activity.SplashActivity;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.setting.activity.LanguageActivity;
import com.kiyo.mobile.ui.me.setting.adapter.LanguageAdapter;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.setting.ILanguageClient;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;

@b(MinePresenter.class)
public final class LanguageActivity extends BaseMvpListActivity<LanguageAdapter, rb.b, MinePresenter> implements rb.b {
    public static final a i = new a(null);
    private final f h = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: hb.d
        public final Object invoke() {
            return LanguageActivity.A2(this.a);
        }
    });

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            context.startActivity(new Intent(context, LanguageActivity.class));
        }

        private a() {
        }
    }

    public static final List A2(LanguageActivity languageActivity) {
        return languageActivity.J2();
    }

    private final List B2() {
        return (List) this.h.getValue();
    }

    private final List J2() {
        ArrayList arrayList = new ArrayList(9);
        arrayList.add(new h6.a(h6.b.c.b.a(), "English", false));
        arrayList.add(new h6.a(h6.b.a.b.a(), "العربية", false));
        arrayList.add(new h6.a(h6.b.l.b.a(), "Tiếng Việt", false));
        arrayList.add(new h6.a(h6.b.g.b.a(), "Indonesia", false));
        arrayList.add(new h6.a(h6.b.d.b.a(), "Español", false));
        arrayList.add(new h6.a(h6.b.h.b.a(), "Português", false));
        arrayList.add(new h6.a(h6.b.i.b.a(), "ภาศาไทย", false));
        arrayList.add(new h6.a(h6.b.j.b.a(), "Türkçe", false));
        arrayList.add(new h6.a(h6.b.e.b.a(), "فارسی", false));
        arrayList.add(new h6.a(h6.b.b.b.a(), "简体中文", false));
        arrayList.add(new h6.a(h6.b.k.b.a(), "繁體中文", false));
        return arrayList;
    }

    public static final void M2(LanguageActivity languageActivity) {
        SplashActivity.m.a(languageActivity);
        languageActivity.finish();
    }

    private final void N2(String str) {
        getDialogManager().D();
        getMvpPresenter().k0(str);
    }

    private final void O2() {
        String strA = com.juxiao.androidx.international.utils.b.a(this);
        if (StringUtils.isEmpty(strA)) {
            strA = LanguageUtils.i();
        }
        for (h6.a aVar : B2()) {
            aVar.setSelect(Objects.equals(aVar.getLanguageCode(), strA));
        }
    }

    @Override // rb.b
    public void I(String str) {
        r.h(str, "updateLanguageCode");
        com.juxiao.androidx.international.utils.b.b(this, str);
        Locale localeF = LanguageUtils.f(str);
        LanguageUtils.j(this, localeF);
        Configuration configuration = new Configuration();
        configuration.setLocale(localeF);
        Resources resources = h0.a().getResources();
        r.g(resources, "getResources(...)");
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        CoreManager.notifyClients(ILanguageClient.class, "languageModify", new Object[0]);
        O2();
        ((LanguageAdapter) this.a).notifyItemRangeChanged(0, B2().size());
        DemoCache.resetSplashImageCount();
        InitModel.n().x();
        this.g.postDelayed(new Runnable() { // from class: hb.c
            public final void run() {
                LanguageActivity.M2(this.a);
            }
        }, 200L);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public LanguageAdapter J1() {
        return new LanguageAdapter();
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void Q1() {
        ((LanguageAdapter) this.a).setOnItemClickListener(this);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void e2() {
        O2();
        ((LanguageAdapter) this.a).setNewData(B2());
        ((LanguageAdapter) this.a).disableLoadMoreIfNotFullPage(this.g);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected String l2() {
        String string = getString(R.string.menu_language);
        r.g(string, "getString(...)");
        return string;
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        h6.a aVar;
        if (m1()) {
            return;
        }
        List data = ((LanguageAdapter) this.a).getData();
        if (i2 < 0 || i2 >= data.size()) {
            data = null;
        }
        if (data == null || (aVar = (h6.a) data.get(i2)) == null) {
            return;
        }
        h6.a aVar2 = StringUtils.isNotEmpty(aVar.getLanguageCode()) ? aVar : null;
        if (aVar2 != null) {
            String languageCode = aVar2.getLanguageCode();
            r.e(languageCode);
            N2(languageCode);
        }
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public boolean r2() {
        return false;
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected boolean w1() {
        return false;
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected boolean y1() {
        return false;
    }
}