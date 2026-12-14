package com.kiyo.mobile.ui.me.setting.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.d;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityAboutBinding;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.jvm.internal.x;
import kotlin.reflect.j;
import lf.b;
import vh.l;

@b(MinePresenter.class)
public final class AboutActivity extends BaseMvpActivity<rb.b, MinePresenter> implements rb.b {
    private final com.hi.dhl.binding.databind.a a = new com.hi.dhl.binding.databind.a(this, R.layout.activity_about, (l) null, 4, (k) null);
    static final /* synthetic */ j[] c = {u.i(new PropertyReference1Impl(AboutActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityAboutBinding;", 0))};
    public static final a b = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            context.startActivity(new Intent(context, AboutActivity.class));
        }

        private a() {
        }
    }

    private final ActivityAboutBinding j1() {
        return (ActivityAboutBinding) this.a.i(this, c[0]);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        back(j1().toolbar);
        String strC = d.c();
        r.g(strC, "getAppVersionName(...)");
        AppCompatTextView appCompatTextView = j1().versions;
        x xVar = x.a;
        Locale locale = Locale.getDefault();
        String string = getString(R.string.about_version_name);
        r.g(string, "getString(...)");
        String str = String.format(locale, string, Arrays.copyOf(new Object[]{strC}, 1));
        r.g(str, "format(...)");
        appCompatTextView.setText(str);
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}