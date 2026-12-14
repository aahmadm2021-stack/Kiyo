package com.kiyo.mobile.ui.web.activity;

import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.ui.me.wallet.presenter.ChargePresenter;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.ui.web.js.JSInterface;
import com.kiyo.mobile.ui.widget.dialog.ShareDialog;
import com.netease.nim.uikit.R;
import com.qiniu.android.collect.ReportItem;
import com.tongdaxing.erban.databinding.ActivityCommonWebViewBinding;
import com.tongdaxing.xchat_core.bean.redpacket.WebViewInfo;
import com.tongdaxing.xchat_core.share.IShareCore;
import com.tongdaxing.xchat_core.share.PlatformName;
import com.tongdaxing.xchat_core.share.ShareInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lc.n;

@lf.b(ChargePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Bomb / LuckyBox Trigger & Claim
 * Detected Roles: Bomb / LuckyBox / Red-Packet Mechanics
 * Self / Owner View Signals: wallet
 * Domain Role Signals: redpacket
 */
public final class CommonWebViewActivity extends BaseWebViewActivity<yb.a, ChargePresenter> implements yb.a, n {
    public static final a C = new a(null);
    private ActivityCommonWebViewBinding A;
    private final Runnable B = new b();
    private int y;
    private int z;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context, int i, String str) {
            r.h(context, "context");
            Intent intent = new Intent(context, CommonWebViewActivity.class);
            intent.putExtra("url", str);
            intent.putExtra("titleType", i);
            context.startActivity(intent);
        }

        public final void b(Context context, String str) {
            r.h(context, "context");
            Intent intent = new Intent(context, CommonWebViewActivity.class);
            intent.putExtra("url", str);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    public static final class b implements Runnable {
        b() {
        }

        public void run() {
            if (CommonWebViewActivity.this.z < 96) {
                CommonWebViewActivity.this.z += 3;
                ActivityCommonWebViewBinding activityCommonWebViewBinding = CommonWebViewActivity.this.A;
                if (activityCommonWebViewBinding == null) {
                    r.z("_binding");
                    activityCommonWebViewBinding = null;
                }
                activityCommonWebViewBinding.progressBar.setProgress(CommonWebViewActivity.this.z);
                CommonWebViewActivity.this.X2().postDelayed(this, 10L);
            }
        }
    }

    public static final void r4(CommonWebViewActivity commonWebViewActivity, String str) {
        ActivityCommonWebViewBinding activityCommonWebViewBinding = commonWebViewActivity.A;
        if (activityCommonWebViewBinding == null) {
            r.z("_binding");
            activityCommonWebViewBinding = null;
        }
        activityCommonWebViewBinding.webview.evaluateJavascript("openChargePageResult(\"" + str + "\")", new ValueCallback() { // from class: ic.p
            public final void onReceiveValue(Object obj) {
                CommonWebViewActivity.s4((String) obj);
            }
        });
    }

    public static final void s4(String str) {
    }

    public static final void start(Context context, String str) {
        C.b(context, str);
    }

    public static final void u4(CommonWebViewActivity commonWebViewActivity, View view) {
        ActivityCommonWebViewBinding activityCommonWebViewBinding = commonWebViewActivity.A;
        ActivityCommonWebViewBinding activityCommonWebViewBinding2 = null;
        if (activityCommonWebViewBinding == null) {
            r.z("_binding");
            activityCommonWebViewBinding = null;
        }
        if (!activityCommonWebViewBinding.webview.canGoBack()) {
            commonWebViewActivity.finish();
            return;
        }
        ActivityCommonWebViewBinding activityCommonWebViewBinding3 = commonWebViewActivity.A;
        if (activityCommonWebViewBinding3 == null) {
            r.z("_binding");
        } else {
            activityCommonWebViewBinding2 = activityCommonWebViewBinding3;
        }
        activityCommonWebViewBinding2.webview.goBack();
    }

    public static final void x4(CommonWebViewActivity commonWebViewActivity, View view) {
        commonWebViewActivity.y4();
    }

    @Override // com.kiyo.mobile.ui.web.activity.BaseWebViewActivity
    protected void C3(JSInterface jSInterface) {
        r.h(jSInterface, "jsInterface");
        jSInterface.D(this.y);
    }

    @Override // com.kiyo.mobile.ui.web.activity.BaseWebViewActivity
    public View N2() {
        ActivityCommonWebViewBinding activityCommonWebViewBindingInflate = ActivityCommonWebViewBinding.inflate(getLayoutInflater());
        this.A = activityCommonWebViewBindingInflate;
        View root = activityCommonWebViewBindingInflate.getRoot();
        r.g(root, "getRoot(...)");
        return root;
    }

    @Override // com.kiyo.mobile.ui.web.activity.BaseWebViewActivity
    public WebView O2() {
        ActivityCommonWebViewBinding activityCommonWebViewBinding = this.A;
        if (activityCommonWebViewBinding == null) {
            r.z("_binding");
            activityCommonWebViewBinding = null;
        }
        WebView webView = activityCommonWebViewBinding.webview;
        r.g(webView, "webview");
        return webView;
    }

    @Override // lc.n
    public void T2(PlatformName platformName, ShareInfo shareInfo) {
        r.h(platformName, "platform");
        CoreManager.getCore(IShareCore.class).shareInfo(this, shareInfo, platformName);
    }

    @Override // com.kiyo.mobile.ui.web.activity.BaseWebViewActivity
    protected void Y2(Intent intent) {
        r.h(intent, "intent");
        super.Y2(intent);
        this.y = intent.getIntExtra("position", 0) + 1;
    }

    @Override // com.kiyo.mobile.ui.web.activity.BaseWebViewActivity
    public AppToolBar c3() {
        ActivityCommonWebViewBinding activityCommonWebViewBinding = this.A;
        if (activityCommonWebViewBinding == null) {
            r.z("_binding");
            activityCommonWebViewBinding = null;
        }
        AppToolBar appToolBar = activityCommonWebViewBinding.toolbar;
        r.g(appToolBar, "toolbar");
        return appToolBar;
    }

    @Override // com.kiyo.mobile.ui.web.activity.BaseWebViewActivity
    public void initData() {
        X2().post(this.B);
        super.initData();
    }

    @Override // com.kiyo.mobile.ui.web.activity.BaseWebViewActivity
    public void initiate() {
        ActivityCommonWebViewBinding activityCommonWebViewBinding = this.A;
        ActivityCommonWebViewBinding activityCommonWebViewBinding2 = null;
        if (activityCommonWebViewBinding == null) {
            r.z("_binding");
            activityCommonWebViewBinding = null;
        }
        WebView webView = activityCommonWebViewBinding.webview;
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setAllowFileAccess(true);
        if (getIntent().getIntExtra("titleType", 0) == 1) {
            ActivityCommonWebViewBinding activityCommonWebViewBinding3 = this.A;
            if (activityCommonWebViewBinding3 == null) {
                r.z("_binding");
                activityCommonWebViewBinding3 = null;
            }
            AppToolBar appToolBar = activityCommonWebViewBinding3.toolbar;
            appToolBar.setBackgroundColor(-8435720);
            appToolBar.setLeftImgRes(R.drawable.bitmap_icon_arrow_left_white);
            appToolBar.setTitleColor(androidx.core.content.a.getColor(this, R.color.white));
            appToolBar.setRightBtnImage(R.drawable.ic_share_white);
            appToolBar.setLineBackgroundColor(-8435720);
        }
        ActivityCommonWebViewBinding activityCommonWebViewBinding4 = this.A;
        if (activityCommonWebViewBinding4 == null) {
            r.z("_binding");
            activityCommonWebViewBinding4 = null;
        }
        activityCommonWebViewBinding4.toolbar.setOnBackBtnListener(new View.OnClickListener() { // from class: ic.m
            public final void onClick(View view) {
                CommonWebViewActivity.u4(this.a, view);
            }
        });
        ActivityCommonWebViewBinding activityCommonWebViewBinding5 = this.A;
        if (activityCommonWebViewBinding5 == null) {
            r.z("_binding");
        } else {
            activityCommonWebViewBinding2 = activityCommonWebViewBinding5;
        }
        activityCommonWebViewBinding2.toolbar.setOnRightBtnClickListener(new View.OnClickListener() { // from class: ic.n
            public final void onClick(View view) {
                CommonWebViewActivity.x4(this.a, view);
            }
        });
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        ActivityCommonWebViewBinding activityCommonWebViewBinding = null;
        Integer numValueOf = keyEvent != null ? Integer.valueOf(keyEvent.getSource()) : null;
        if (numValueOf == null || numValueOf.intValue() != 257) {
            return super.onKeyDown(i, keyEvent);
        }
        if (i != 4) {
            return true;
        }
        ActivityCommonWebViewBinding activityCommonWebViewBinding2 = this.A;
        if (activityCommonWebViewBinding2 == null) {
            r.z("_binding");
            activityCommonWebViewBinding2 = null;
        }
        if (!activityCommonWebViewBinding2.webview.canGoBack()) {
            return super.onKeyDown(i, keyEvent);
        }
        ActivityCommonWebViewBinding activityCommonWebViewBinding3 = this.A;
        if (activityCommonWebViewBinding3 == null) {
            r.z("_binding");
        } else {
            activityCommonWebViewBinding = activityCommonWebViewBinding3;
        }
        activityCommonWebViewBinding.webview.goBack();
        return true;
    }

    protected void onResume() {
        super.onResume();
        V2().C();
    }

    @Override // com.kiyo.mobile.ui.me.wallet.activity.BaseMvpBillingActivity
    public void r1(final String str) {
        r.h(str, ReportItem.QualityKeyResult);
        runOnUiThread(new Runnable() { // from class: ic.o
            public final void run() {
                CommonWebViewActivity.r4(this.a, str);
            }
        });
    }

    @Override // com.kiyo.mobile.ui.web.activity.BaseWebViewActivity, com.kiyo.mobile.ui.me.wallet.activity.BaseMvpBillingActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    @Override // com.kiyo.mobile.ui.web.activity.BaseWebViewActivity
    protected void u3(WebView webView, int i) {
        r.h(webView, "view");
        ActivityCommonWebViewBinding activityCommonWebViewBinding = this.A;
        ActivityCommonWebViewBinding activityCommonWebViewBinding2 = null;
        if (activityCommonWebViewBinding == null) {
            r.z("_binding");
            activityCommonWebViewBinding = null;
        }
        activityCommonWebViewBinding.progressBar.setProgress(100);
        ActivityCommonWebViewBinding activityCommonWebViewBinding3 = this.A;
        if (activityCommonWebViewBinding3 == null) {
            r.z("_binding");
        } else {
            activityCommonWebViewBinding2 = activityCommonWebViewBinding3;
        }
        com.tongdaxing.erban.libcommon.ext.b.h(activityCommonWebViewBinding2.progressBar);
    }

    @Override // com.kiyo.mobile.ui.web.activity.BaseWebViewActivity
    protected void x3(WebView webView, String str) {
        r.h(webView, "view");
        ActivityCommonWebViewBinding activityCommonWebViewBinding = this.A;
        if (activityCommonWebViewBinding == null) {
            r.z("_binding");
            activityCommonWebViewBinding = null;
        }
        activityCommonWebViewBinding.toolbar.setTitle(str);
    }

    @Override // com.kiyo.mobile.ui.me.wallet.activity.BaseMvpBillingActivity
    protected String y1() {
        return "inapp";
    }

    public final void y4() {
        WebViewInfo webViewInfoG3 = g3();
        if (webViewInfoG3 != null) {
            ShareInfo shareInfo = new ShareInfo();
            shareInfo.text = webViewInfoG3.getTitle();
            shareInfo.linkUrl = webViewInfoG3.getShowUrl();
            ShareDialog shareDialog = new ShareDialog(true, shareInfo);
            shareDialog.X5(this);
            showDialogFragment(shareDialog);
        }
    }
}