package com.kiyo.mobile.ui.me.setting.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ThreadUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.setting.activity.TestDomainActivity;
import com.kiyo.mobile.ui.me.setting.adapter.DomainAdapter;
import com.netease.nim.uikit.R;
import com.qiniu.android.collect.ReportItem;
import com.tongdaxing.erban.databinding.ActivityTestDomainBinding;
import com.tongdaxing.erban.libcommon.net.DomainManager;
import com.tongdaxing.erban.libcommon.net.d;
import com.tongdaxing.xchat_core.bean.DomainInfo;
import com.tongdaxing.xchat_framework.EnvCache;
import com.tongdaxing.xchat_framework.im.ping.PingNativeManger;
import com.tongdaxing.xchat_framework.im.ping.PingNativeMangerDelegate;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;

@lf.b(MinePresenter.class)
public final class TestDomainActivity extends BaseMvpActivity<rb.b, MinePresenter> implements rb.b {
    public static final a d = new a(null);
    private ActivityTestDomainBinding a;
    private final f b = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: hb.r
        public final Object invoke() {
            return TestDomainActivity.y1();
        }
    });
    private io.reactivex.disposables.b c;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            context.startActivity(new Intent(context, TestDomainActivity.class));
        }

        private a() {
        }
    }

    public static final class b implements PingNativeMangerDelegate {
        b() {
        }

        public static final void b(TestDomainActivity testDomainActivity, String str) {
            testDomainActivity.r1().k(str);
            ActivityTestDomainBinding activityTestDomainBinding = testDomainActivity.a;
            ActivityTestDomainBinding activityTestDomainBinding2 = null;
            if (activityTestDomainBinding == null) {
                r.z("_binding");
                activityTestDomainBinding = null;
            }
            com.tongdaxing.erban.libcommon.ext.b.h(activityTestDomainBinding.loading);
            ActivityTestDomainBinding activityTestDomainBinding3 = testDomainActivity.a;
            if (activityTestDomainBinding3 == null) {
                r.z("_binding");
            } else {
                activityTestDomainBinding2 = activityTestDomainBinding3;
            }
            com.tongdaxing.erban.libcommon.ext.b.l(activityTestDomainBinding2.btnRefresh);
        }

        public void pingResult(final String str) {
            r.h(str, ReportItem.QualityKeyResult);
            final TestDomainActivity testDomainActivity = TestDomainActivity.this;
            testDomainActivity.runOnUiThread(new Runnable() { // from class: hb.s
                public final void run() {
                    TestDomainActivity.b.b(testDomainActivity, str);
                }
            });
        }
    }

    public static final class c implements d {
        c() {
        }

        public static final void b(boolean z, TestDomainActivity testDomainActivity) {
            if (z) {
                ToastUtils.u(R.string.test_network_title_refresh_success);
                testDomainActivity.initData();
                return;
            }
            ToastUtils.u(R.string.test_network_title_refresh_fail);
            ActivityTestDomainBinding activityTestDomainBinding = testDomainActivity.a;
            ActivityTestDomainBinding activityTestDomainBinding2 = null;
            if (activityTestDomainBinding == null) {
                r.z("_binding");
                activityTestDomainBinding = null;
            }
            com.tongdaxing.erban.libcommon.ext.b.h(activityTestDomainBinding.loading);
            ActivityTestDomainBinding activityTestDomainBinding3 = testDomainActivity.a;
            if (activityTestDomainBinding3 == null) {
                r.z("_binding");
            } else {
                activityTestDomainBinding2 = activityTestDomainBinding3;
            }
            com.tongdaxing.erban.libcommon.ext.b.l(activityTestDomainBinding2.btnRefresh);
        }

        public void refreshResult(final boolean z) {
            final TestDomainActivity testDomainActivity = TestDomainActivity.this;
            ThreadUtils.f(new Runnable() { // from class: hb.t
                public final void run() {
                    TestDomainActivity.c.b(z, testDomainActivity);
                }
            });
        }
    }

    public final void initData() {
        this.c = PingNativeManger.getPingObservable(new b());
        ArrayList arrayList = new ArrayList();
        DomainInfo domainInfo = new DomainInfo();
        domainInfo.setTitle(getString(R.string.test_network_title_api));
        domainInfo.setType(0);
        domainInfo.setLevelType(0);
        List<String> releaseApiDomain = EnvCache.readReleaseApiDomain();
        r.g(releaseApiDomain, "readReleaseApiDomain(...)");
        for (String str : releaseApiDomain) {
            DomainInfo domainInfo2 = new DomainInfo();
            domainInfo2.setDomainUrl(str);
            domainInfo2.setType(0);
            domainInfo2.setLevelType(1);
            domainInfo.addSubItem(domainInfo2);
        }
        arrayList.add(domainInfo);
        DomainInfo domainInfo3 = new DomainInfo();
        domainInfo3.setTitle(getString(R.string.test_network_title_im));
        domainInfo3.setType(1);
        domainInfo3.setLevelType(0);
        List<String> releaseIMDomain = EnvCache.readReleaseIMDomain();
        r.g(releaseIMDomain, "readReleaseIMDomain(...)");
        for (String str2 : releaseIMDomain) {
            DomainInfo domainInfo4 = new DomainInfo();
            domainInfo4.setDomainUrl(str2);
            domainInfo4.setType(1);
            domainInfo4.setLevelType(1);
            domainInfo3.addSubItem(domainInfo4);
        }
        arrayList.add(domainInfo3);
        DomainInfo domainInfo5 = new DomainInfo();
        domainInfo5.setTitle(getString(R.string.test_network_title_res));
        domainInfo5.setType(2);
        domainInfo5.setLevelType(0);
        List<String> releaseResDomain = EnvCache.readReleaseResDomain();
        r.g(releaseResDomain, "readReleaseResDomain(...)");
        for (String str3 : releaseResDomain) {
            DomainInfo domainInfo6 = new DomainInfo();
            domainInfo6.setDomainUrl(str3);
            domainInfo6.setType(2);
            domainInfo6.setLevelType(1);
            domainInfo5.addSubItem(domainInfo6);
        }
        arrayList.add(domainInfo5);
        r1().setNewData(arrayList);
    }

    public final DomainAdapter r1() {
        return (DomainAdapter) this.b.getValue();
    }

    private final void s1() {
        ActivityTestDomainBinding activityTestDomainBinding = this.a;
        if (activityTestDomainBinding == null) {
            r.z("_binding");
            activityTestDomainBinding = null;
        }
        back(activityTestDomainBinding.toolbar);
        ActivityTestDomainBinding activityTestDomainBinding2 = this.a;
        if (activityTestDomainBinding2 == null) {
            r.z("_binding");
            activityTestDomainBinding2 = null;
        }
        activityTestDomainBinding2.btnRefresh.setOnClickListener(new View.OnClickListener() { // from class: hb.q
            public final void onClick(View view) {
                TestDomainActivity.w1(this.a, view);
            }
        });
        ActivityTestDomainBinding activityTestDomainBinding3 = this.a;
        if (activityTestDomainBinding3 == null) {
            r.z("_binding");
            activityTestDomainBinding3 = null;
        }
        RecyclerView recyclerView = activityTestDomainBinding3.list;
        DefaultItemAnimator itemAnimator = recyclerView.getItemAnimator();
        DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
        if (defaultItemAnimator != null) {
            defaultItemAnimator.setSupportsChangeAnimations(false);
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(r1());
    }

    public static final void w1(TestDomainActivity testDomainActivity, View view) {
        ActivityTestDomainBinding activityTestDomainBinding = testDomainActivity.a;
        if (activityTestDomainBinding == null) {
            r.z("_binding");
            activityTestDomainBinding = null;
        }
        com.tongdaxing.erban.libcommon.ext.b.l(activityTestDomainBinding.loading);
        ActivityTestDomainBinding activityTestDomainBinding2 = testDomainActivity.a;
        if (activityTestDomainBinding2 == null) {
            r.z("_binding");
            activityTestDomainBinding2 = null;
        }
        com.tongdaxing.erban.libcommon.ext.b.h(activityTestDomainBinding2.btnRefresh);
        DomainManager.s(DomainManager.c.a(), 0, testDomainActivity.new c(), 1, (Object) null);
    }

    public static final DomainAdapter y1() {
        return new DomainAdapter();
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityTestDomainBinding activityTestDomainBindingInflate = ActivityTestDomainBinding.inflate(getLayoutInflater());
        this.a = activityTestDomainBindingInflate;
        setContentView(activityTestDomainBindingInflate.getRoot());
        s1();
        ActivityTestDomainBinding activityTestDomainBinding = this.a;
        ActivityTestDomainBinding activityTestDomainBinding2 = null;
        if (activityTestDomainBinding == null) {
            r.z("_binding");
            activityTestDomainBinding = null;
        }
        com.tongdaxing.erban.libcommon.ext.b.l(activityTestDomainBinding.loading);
        ActivityTestDomainBinding activityTestDomainBinding3 = this.a;
        if (activityTestDomainBinding3 == null) {
            r.z("_binding");
        } else {
            activityTestDomainBinding2 = activityTestDomainBinding3;
        }
        com.tongdaxing.erban.libcommon.ext.b.h(activityTestDomainBinding2.btnRefresh);
        initData();
    }

    protected void onDestroy() {
        io.reactivex.disposables.b bVar = this.c;
        if (bVar != null) {
            if (bVar.isDisposed()) {
                bVar = null;
            }
            if (bVar != null) {
                bVar.dispose();
            }
        }
        this.c = null;
        super.onDestroy();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}