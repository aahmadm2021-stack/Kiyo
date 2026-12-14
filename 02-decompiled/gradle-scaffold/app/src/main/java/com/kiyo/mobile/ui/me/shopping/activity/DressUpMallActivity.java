package com.kiyo.mobile.ui.me.shopping.activity;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.core.app.ComponentActivity;
import androidx.viewpager.widget.ViewPager;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.presenter.shopping.DressUpPresenter;
import com.kiyo.mobile.room.avroom.widget.micro.SvgaMicroWaveView;
import com.kiyo.mobile.ui.me.shopping.activity.DressUpMallActivity;
import com.kiyo.mobile.ui.me.shopping.dialog.UseRulesDialog;
import com.kiyo.mobile.ui.me.shopping.fragment.DressUpMallItemFragment;
import com.kiyo.mobile.ui.widget.AnimationPlayerView;
import com.kiyo.mobile.ui.widget.RtlViewPagerFixed;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityDressUpMallBinding;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.play.VoiceManager;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import mb.d;
import of.h;

@lf.b(DressUpPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Store Buyer / Gifter vs Wearer (Frames & Entrances)
 * Domain Role Signals: headwear
 */
public final class DressUpMallActivity extends BaseMvpActivity<ob.a, DressUpPresenter> implements ob.a, kb.b.a, d, com.kiyo.mobile.ui.widget.b {
    public static final a j = new a(null);
    private final f a = g.b(new c(this));
    private boolean b;
    private UserInfo c;
    private ValueAnimator d;
    private String e;
    private String f;
    private String g;
    private final f h;
    private final f i;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            context.startActivity(new Intent(context, DressUpMallActivity.class));
        }

        private a() {
        }
    }

    public static final class b implements ViewPager.j {
        final /* synthetic */ RtlViewPagerFixed a;
        final /* synthetic */ DressUpMallActivity b;

        b(RtlViewPagerFixed rtlViewPagerFixed, DressUpMallActivity dressUpMallActivity) {
            this.a = rtlViewPagerFixed;
            this.b = dressUpMallActivity;
        }

        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f, int i2) {
        }

        public void onPageSelected(int i) {
            if (this.a.getCurrentItem() == 2) {
                this.b.e2();
            } else {
                com.tongdaxing.erban.libcommon.ext.b.h(this.b.H1().voiceWave);
                this.b.H1().hwIv.p(this.b.e, this.b.f);
            }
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
            Object objInvoke = ActivityDressUpMallBinding.class.getMethod("inflate", new Class[]{LayoutInflater.class}).invoke((Object) null, new Object[]{layoutInflater});
            if (objInvoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.ActivityDressUpMallBinding");
            }
            ActivityDressUpMallBinding activityDressUpMallBinding = (ActivityDressUpMallBinding) objInvoke;
            this.a.setContentView(activityDressUpMallBinding.getRoot());
            return activityDressUpMallBinding;
        }
    }

    public DressUpMallActivity() {
        vh.a aVar = new vh.a() { // from class: jb.a
            public final Object invoke() {
                return DressUpMallActivity.l2(this.a);
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.h = g.a(lazyThreadSafetyMode, aVar);
        this.i = g.a(lazyThreadSafetyMode, new vh.a() { // from class: jb.b
            public final Object invoke() {
                return DressUpMallActivity.B1(this.a);
            }
        });
    }

    public static final ArrayList B1(DressUpMallActivity dressUpMallActivity) {
        ArrayList arrayList = new ArrayList(9);
        DressUpMallItemFragment.a aVar = DressUpMallItemFragment.k;
        DressUpMallItemFragment dressUpMallItemFragmentA = aVar.a(0, false);
        dressUpMallItemFragmentA.r6(dressUpMallActivity);
        arrayList.add(dressUpMallItemFragmentA);
        DressUpMallItemFragment dressUpMallItemFragmentA2 = aVar.a(1, false);
        dressUpMallItemFragmentA2.r6(dressUpMallActivity);
        arrayList.add(dressUpMallItemFragmentA2);
        DressUpMallItemFragment dressUpMallItemFragmentA3 = aVar.a(5, false);
        dressUpMallItemFragmentA3.r6(dressUpMallActivity);
        arrayList.add(dressUpMallItemFragmentA3);
        DressUpMallItemFragment dressUpMallItemFragmentA4 = aVar.a(2, false);
        dressUpMallItemFragmentA4.r6(dressUpMallActivity);
        arrayList.add(dressUpMallItemFragmentA4);
        DressUpMallItemFragment dressUpMallItemFragmentA5 = aVar.a(3, false);
        dressUpMallItemFragmentA5.r6(dressUpMallActivity);
        arrayList.add(dressUpMallItemFragmentA5);
        DressUpMallItemFragment dressUpMallItemFragmentA6 = aVar.a(6, false);
        dressUpMallItemFragmentA6.r6(dressUpMallActivity);
        arrayList.add(dressUpMallItemFragmentA6);
        DressUpMallItemFragment dressUpMallItemFragmentA7 = aVar.a(7, false);
        dressUpMallItemFragmentA7.r6(dressUpMallActivity);
        arrayList.add(dressUpMallItemFragmentA7);
        DressUpMallItemFragment dressUpMallItemFragmentA8 = aVar.a(8, false);
        dressUpMallItemFragmentA8.r6(dressUpMallActivity);
        arrayList.add(dressUpMallItemFragmentA8);
        DressUpMallItemFragment dressUpMallItemFragmentA9 = aVar.a(4, false);
        dressUpMallItemFragmentA9.r6(dressUpMallActivity);
        arrayList.add(dressUpMallItemFragmentA9);
        return arrayList;
    }

    private final List C1() {
        return (List) this.i.getValue();
    }

    public final ActivityDressUpMallBinding H1() {
        return (ActivityDressUpMallBinding) this.a.getValue();
    }

    private final List J1() {
        return (List) this.h.getValue();
    }

    public static final void O1(DressUpMallActivity dressUpMallActivity, View view) {
        DressUpMallBackpackActivity.f.a(dressUpMallActivity);
    }

    public static final void Q1(DressUpMallActivity dressUpMallActivity, View view) {
        dressUpMallActivity.showDialogFragment(UseRulesDialog.R5());
    }

    public static final void Y1(DressUpMallActivity dressUpMallActivity) {
        dressUpMallActivity.b = false;
        dressUpMallActivity.H1().animateImageview.v();
    }

    public static final void h2(DressUpMallActivity dressUpMallActivity, ValueAnimator valueAnimator) {
        r.h(valueAnimator, "it");
        SvgaMicroWaveView svgaMicroWaveView = dressUpMallActivity.H1().voiceWave;
        Object animatedValue = valueAnimator.getAnimatedValue();
        r.f(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        svgaMicroWaveView.S(((Integer) animatedValue).intValue());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void initiate() {
        H1().hwIv.q(getResources().getDimensionPixelOffset(R.dimen.dp_170));
        h.t(H1().bg, AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.bg_dress_up_mall_top));
        UserInfo cacheLoginUserInfo = CoreManager.getCore(IUserCore.class).getCacheLoginUserInfo();
        if (cacheLoginUserInfo != null) {
            H1().hwIv.setupWearPreviewView(cacheLoginUserInfo);
            H1().hwIv.o();
        } else {
            cacheLoginUserInfo = null;
        }
        this.c = cacheLoginUserInfo;
        H1().ivMy.setOnClickListener(new View.OnClickListener() { // from class: jb.c
            public final void onClick(View view) {
                DressUpMallActivity.O1(this.a, view);
            }
        });
        H1().ivRules.setOnClickListener(new View.OnClickListener() { // from class: jb.d
            public final void onClick(View view) {
                DressUpMallActivity.Q1(this.a, view);
            }
        });
        H1().animateImageview.k(this);
        MagicIndicator magicIndicator = H1().miDressType;
        rc.b bVar = new rc.b(this);
        kb.b bVar2 = new kb.b(J1());
        bVar2.j(this);
        bVar.setAdapter(bVar2);
        magicIndicator.setNavigator(bVar);
        RtlViewPagerFixed rtlViewPagerFixed = H1().vpShop;
        rtlViewPagerFixed.setAdapter(new v6.a(getSupportFragmentManager(), C1()));
        rtlViewPagerFixed.setOffscreenPageLimit(C1().size());
        rtlViewPagerFixed.setOnPageChangeListener(new b(rtlViewPagerFixed, this));
        oc.c.a(H1().miDressType, H1().vpShop);
        back(H1().toolbar);
    }

    public static final void k2(Context context) {
        j.a(context);
    }

    public static final ArrayList l2(DressUpMallActivity dressUpMallActivity) {
        ArrayList arrayList = new ArrayList(9);
        arrayList.add(new TabInfo(1, dressUpMallActivity.getString(R.string.headwear)));
        arrayList.add(new TabInfo(2, dressUpMallActivity.getString(R.string.car)));
        arrayList.add(new TabInfo(3, dressUpMallActivity.getString(R.string.dress_up_type_voice_wave)));
        arrayList.add(new TabInfo(4, dressUpMallActivity.getString(R.string.dress_up_type_room_chat)));
        arrayList.add(new TabInfo(5, dressUpMallActivity.getString(R.string.dress_up_type_enter_room)));
        arrayList.add(new TabInfo(6, dressUpMallActivity.getString(R.string.dress_up_type_theme)));
        arrayList.add(new TabInfo(7, dressUpMallActivity.getString(R.string.dress_up_type_floating)));
        arrayList.add(new TabInfo(8, dressUpMallActivity.getString(R.string.dress_up_type_user_info_page)));
        arrayList.add(new TabInfo(9, dressUpMallActivity.getString(R.string.dress_up_type_user_info_card)));
        return arrayList;
    }

    @Override // com.kiyo.mobile.ui.widget.b
    public void W4() {
    }

    @Override // mb.d
    public void Z(DressUpInfo dressUpInfo, int i) throws UnsupportedOperationException {
        r.h(dressUpInfo, "dressUpInfo");
        if (i == 0) {
            c2(dressUpInfo);
        } else if (i == 1) {
            b2(dressUpInfo);
        } else {
            if (i != 5) {
                return;
            }
            d2(dressUpInfo);
        }
    }

    @Override // kb.b.a
    public void a(int i) {
        H1().vpShop.setCurrentItem(i);
    }

    public final void b2(DressUpInfo dressUpInfo) throws UnsupportedOperationException {
        r.h(dressUpInfo, "dressUpInfo");
        if (this.b) {
            toast(R.string.txt_dress_up_car_try);
            return;
        }
        this.b = true;
        if (dressUpInfo.isHasVapPic()) {
            String vapUrl = dressUpInfo.getVapUrl();
            r.g(vapUrl, "getVapUrl(...)");
            if (vapUrl.length() > 0) {
                AnimationPlayerView.x(H1().animateImageview, dressUpInfo.getVapUrl(), null, null, dressUpInfo.getVoiceUrl(), null, 22, null);
                com.tongdaxing.erban.libcommon.ext.b.l(H1().animateImageview);
                return;
            }
        }
        if (dressUpInfo.isHasVggPic()) {
            String vggUrl = dressUpInfo.getVggUrl();
            r.g(vggUrl, "getVggUrl(...)");
            if (vggUrl.length() > 0) {
                String strDESAndBase64DecryptByCar = DESUtils.DESAndBase64DecryptByCar(dressUpInfo.getVggUrl());
                if (strDESAndBase64DecryptByCar != null) {
                    AnimationPlayerView.x(H1().animateImageview, null, strDESAndBase64DecryptByCar, null, dressUpInfo.getVoiceUrl(), null, 21, null);
                    com.tongdaxing.erban.libcommon.ext.b.l(H1().animateImageview);
                    return;
                } else {
                    toast("decode car url is error.");
                    this.b = false;
                    H1().animateImageview.v();
                    return;
                }
            }
        }
        toast("decode car url is error.");
        this.b = false;
        H1().animateImageview.v();
    }

    public final void c2(DressUpInfo dressUpInfo) {
        r.h(dressUpInfo, "dressUpInfo");
        com.tongdaxing.erban.libcommon.ext.b.h(H1().voiceWave);
        this.e = dressUpInfo.getPicUrl();
        this.f = dressUpInfo.getVggUrl();
        H1().hwIv.p(this.e, this.f);
    }

    public final void d2(DressUpInfo dressUpInfo) {
        r.h(dressUpInfo, "dressUpInfo");
        this.g = dressUpInfo.getVggUrl();
        e2();
    }

    public final void e2() {
        H1().hwIv.o();
        com.tongdaxing.erban.libcommon.ext.b.l(H1().voiceWave);
        H1().voiceWave.setSvga(this.g);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(new int[]{0, 0, 50, 100, 150});
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.setRepeatMode(2);
        valueAnimatorOfInt.setRepeatCount(-1);
        valueAnimatorOfInt.setDuration(3000L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jb.e
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                DressUpMallActivity.h2(this.a, valueAnimator);
            }
        });
        valueAnimatorOfInt.start();
        this.d = valueAnimatorOfInt;
    }

    @Override // com.kiyo.mobile.ui.widget.b
    public void i2() {
        runOnUiThread(new Runnable() { // from class: jb.f
            public final void run() {
                DressUpMallActivity.Y1(this.a);
            }
        });
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 200 && i2 == -1 && intent != null) {
            int intExtra = intent.getIntExtra("DRESS_TYPE", 0);
            for (DressUpMallItemFragment dressUpMallItemFragment : C1()) {
                r.f(dressUpMallItemFragment, "null cannot be cast to non-null type com.kiyo.mobile.ui.me.shopping.fragment.DressUpMallItemFragment");
                DressUpMallItemFragment dressUpMallItemFragment2 = dressUpMallItemFragment;
                if (dressUpMallItemFragment2.f6().a() == intExtra) {
                    dressUpMallItemFragment2.j6(true);
                }
            }
        }
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initiate();
    }

    protected void onDestroy() {
        super.onDestroy();
        H1().animateImageview.t();
        VoiceManager.releaseAndStop();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}