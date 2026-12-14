package com.kiyo.mobile.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.transition.Explode;
import android.transition.Transition;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.l;
import com.kiyo.mobile.presenter.shopping.DressUpPresenter;
import com.kiyo.mobile.ui.find.fragment.FindInfomationFragment;
import com.kiyo.mobile.ui.home.fragment.live.LivePagerFragment;
import com.kiyo.mobile.ui.me.wallet.fragment.MineFragment;
import com.kiyo.mobile.ui.message.fragment.MessageListFragment;
import com.kiyo.mobile.ui.wallet.activity.WalletActivity;
import com.kiyo.mobile.ui.widget.RtlViewPagerFixed;
import com.kiyo.mobile.ui.widget.tab.TabView;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityPreviewThemeBinding;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_core.theme.IThemeCore;
import com.tongdaxing.xchat_core.theme.IThemeCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import java.util.ArrayList;
import kotlin.collections.u;
import kotlin.f;
import kotlin.jvm.internal.r;
import kotlin.q;

@lf.b(DressUpPresenter.class)
public final class ThemePreViewActivity extends Hilt_ThemePreViewActivity<ob.a, DressUpPresenter> implements ob.a, ga.a, xc.e {
    public static final a i = new a(null);
    private int e;
    private DressUpInfo g;
    private final f f = kotlin.g.b(new c(this));
    private final ArrayList h = new ArrayList();

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final void a(Activity activity, int i, DressUpInfo dressUpInfo) {
            r.h(activity, "context");
            r.h(dressUpInfo, "dressUpInfo");
            Intent intent = new Intent(activity, ThemePreViewActivity.class);
            intent.putExtra("DRESS_UP_INFO", JsonParser.toJson(dressUpInfo));
            activity.startActivityForResult(intent, i);
        }

        private a() {
        }
    }

    public static final class b implements ViewPager.j {
        b() {
        }

        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f, int i2) {
        }

        public void onPageSelected(int i) {
            ThemePreViewActivity.this.B1().mainTabLayout.w(i);
        }
    }

    public static final class c implements vh.a {
        final /* synthetic */ ComponentActivity a;

        public c(ComponentActivity componentActivity) {
            this.a = componentActivity;
        }

        public final g2.a invoke() throws NullPointerException {
            LayoutInflater layoutInflater = this.a.getLayoutInflater();
            r.g(layoutInflater, "getLayoutInflater(...)");
            Object objInvoke = ActivityPreviewThemeBinding.class.getMethod("inflate", new Class[]{LayoutInflater.class}).invoke((Object) null, new Object[]{layoutInflater});
            if (objInvoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.ActivityPreviewThemeBinding");
            }
            ActivityPreviewThemeBinding activityPreviewThemeBinding = (ActivityPreviewThemeBinding) objInvoke;
            this.a.setContentView(activityPreviewThemeBinding.getRoot());
            return activityPreviewThemeBinding;
        }
    }

    private final void C1() {
        LivePagerFragment livePagerFragmentC = l.c(getSupportFragmentManager(), LivePagerFragment.class);
        if (livePagerFragmentC == null) {
            livePagerFragmentC = LivePagerFragment.l.b(true);
        }
        FindInfomationFragment findInfomationFragmentC = l.c(getSupportFragmentManager(), FindInfomationFragment.class);
        if (findInfomationFragmentC == null) {
            findInfomationFragmentC = FindInfomationFragment.g.a(true);
        }
        MessageListFragment messageListFragmentC = l.c(getSupportFragmentManager(), MessageListFragment.class);
        if (messageListFragmentC == null) {
            messageListFragmentC = MessageListFragment.j.a(true);
        }
        MineFragment mineFragmentC = l.c(getSupportFragmentManager(), MineFragment.class);
        if (mineFragmentC == null) {
            mineFragmentC = MineFragment.h.a(true);
        }
        this.h.addAll(u.q(new Fragment[]{livePagerFragmentC, findInfomationFragmentC, messageListFragmentC, mineFragmentC}));
    }

    private final void H1() {
        RtlViewPagerFixed rtlViewPagerFixed = B1().vpMain;
        rtlViewPagerFixed.setAdapter(new v6.a(getSupportFragmentManager(), this.h));
        rtlViewPagerFixed.setOffscreenPageLimit(4);
        rtlViewPagerFixed.setOnPageChangeListener(new b());
        B1().vpMain.setScrollble(false);
    }

    public static final void J1(ThemePreViewActivity themePreViewActivity, View view) {
        themePreViewActivity.Y1();
    }

    public static final void O1(ThemePreViewActivity themePreViewActivity, View view) {
        themePreViewActivity.getOnBackPressedDispatcher().l();
    }

    public static final void Q1(ThemePreViewActivity themePreViewActivity) {
        SVGAExtKt.release$default(themePreViewActivity.B1().icLoading, false, 1, (Object) null);
    }

    private final void Y1() {
        final DressUpInfo dressUpInfo = this.g;
        if (dressUpInfo != null) {
            String string = getString(R.string.buy_mail_item, new Object[]{String.valueOf(dressUpInfo.getGoldPrice()), dressUpInfo.getDressUpName(6), dressUpInfo.getEffectiveTime()});
            r.g(string, "getString(...)");
            getDialogManager().z(string, true, new vf.g.c() { // from class: com.kiyo.mobile.ui.k
                public final void a() {
                    ThemePreViewActivity.b2(this.a, dressUpInfo);
                }
            });
        }
    }

    public static final void b2(ThemePreViewActivity themePreViewActivity, DressUpInfo dressUpInfo) {
        themePreViewActivity.getDialogManager().D();
        themePreViewActivity.getMvpPresenter().onPurseDressUpWithoutRefresh(6, dressUpInfo.getIsPurse(), dressUpInfo.getDressUpId(6));
    }

    private final void c2() {
        DressUpInfo dressUpInfo = this.g;
        if (dressUpInfo != null) {
            CoreManager.getCore(IThemeCore.class).loadThemePreviewUrl(dressUpInfo.getZipUrl(), dressUpInfo.getThemeName());
        }
    }

    public final ActivityPreviewThemeBinding B1() {
        return (ActivityPreviewThemeBinding) this.f.getValue();
    }

    @Override // ob.a
    public void b() {
        finish();
        WalletActivity.a.b(WalletActivity.w, this, false, true, 2, null);
    }

    @Override // xc.e
    public void c(int i2) {
        B1().vpMain.setCurrentItem(i2);
    }

    @Override // com.kiyo.mobile.ui.Hilt_ThemePreViewActivity
    protected void onCreate(Bundle bundle) {
        DressUpInfo dressUpInfo;
        super.onCreate(bundle);
        getWindow().setEnterTransition(new Explode());
        getWindow().setAllowEnterTransitionOverlap(true);
        C1();
        this.g = (DressUpInfo) JsonParser.parseJsonObject(getIntent().getStringExtra("DRESS_UP_INFO"), DressUpInfo.class);
        TabView tabView = B1().mainTabLayout;
        tabView.setPreview(true);
        tabView.set_delegate(this);
        tabView.w(this.e);
        TextView textView = B1().btnBuy;
        DressUpInfo dressUpInfo2 = this.g;
        textView.setText(getString(((dressUpInfo2 == null || !dressUpInfo2.isPurchased()) && ((dressUpInfo = this.g) == null || !dressUpInfo.isPurchasedAndWear())) ? R.string.buy_for_myself : R.string.txt_renewal_fee));
        B1().btnBuy.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.i
            public final void onClick(View view) {
                ThemePreViewActivity.J1(this.a, view);
            }
        });
        B1().btnCancel.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.j
            public final void onClick(View view) {
                ThemePreViewActivity.O1(this.a, view);
            }
        });
        c2();
        H1();
    }

    @Override // com.kiyo.mobile.ui.Hilt_ThemePreViewActivity
    protected void onDestroy() {
        super.onDestroy();
        getWindow().setEnterTransition((Transition) null);
        getWindow().setExitTransition((Transition) null);
    }

    protected void onRestoreInstanceState(Bundle bundle) {
        r.h(bundle, "savedInstanceState");
        super/*android.app.Activity*/.onRestoreInstanceState(bundle);
        this.e = bundle.getInt("key_main_position");
    }

    protected void onSaveInstanceState(Bundle bundle) {
        r.h(bundle, "outState");
        super/*com.tongdaxing.erban.libcommon.base.AbstractMvpActivity*/.onSaveInstanceState(bundle);
        bundle.putInt("key_main_position", this.e);
    }

    @CoreEvent(coreClientClass = IThemeCoreClient.class)
    public final void onUpdatePreviewTheme() {
        runOnUiThread(new Runnable() { // from class: com.kiyo.mobile.ui.h
            public final void run() {
                ThemePreViewActivity.Q1(this.a);
            }
        });
    }

    @Override // com.kiyo.mobile.ui.Hilt_ThemePreViewActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    @Override // ob.a
    public void t5(boolean z) {
        Intent intent = new Intent();
        intent.putExtra("DRESS_TYPE", 6);
        q qVar = q.a;
        setResult(-1, intent);
        finish();
    }
}