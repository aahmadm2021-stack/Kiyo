package com.kiyo.mobile.ui.me.shopping.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.presenter.shopping.DressUpPresenter;
import com.kiyo.mobile.ui.me.shopping.activity.DressUpMallBackpackActivity;
import com.kiyo.mobile.ui.me.shopping.fragment.DressUpMallItemFragment;
import com.kiyo.mobile.ui.widget.AnimationPlayerView;
import com.kiyo.mobile.ui.widget.RtlViewPagerFixed;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityDressUpMallBackpackBinding;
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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import lf.b;
import mb.d;
import oc.c;
import of.h;
import vh.l;

@b(DressUpPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Store Buyer / Gifter vs Wearer (Frames & Entrances)
 * Domain Role Signals: headwear
 */
public final class DressUpMallBackpackActivity extends BaseMvpActivity<ob.a, DressUpPresenter> implements ob.a, d, kb.b.a, com.kiyo.mobile.ui.widget.b {
    private final com.hi.dhl.binding.databind.a a = new com.hi.dhl.binding.databind.a(this, R.layout.activity_dress_up_mall_backpack, (l) null, 4, (k) null);
    private UserInfo b;
    private boolean c;
    private final f d;
    private final f e;
    static final /* synthetic */ j[] g = {u.i(new PropertyReference1Impl(DressUpMallBackpackActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityDressUpMallBackpackBinding;", 0))};
    public static final a f = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            context.startActivity(new Intent(context, DressUpMallBackpackActivity.class));
        }

        private a() {
        }
    }

    public DressUpMallBackpackActivity() {
        vh.a aVar = new vh.a() { // from class: jb.h
            public final Object invoke() {
                return DressUpMallBackpackActivity.B1(this.a);
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.d = g.a(lazyThreadSafetyMode, aVar);
        this.e = g.a(lazyThreadSafetyMode, new vh.a() { // from class: jb.i
            public final Object invoke() {
                return DressUpMallBackpackActivity.m1(this.a);
            }
        });
    }

    public static final ArrayList B1(DressUpMallBackpackActivity dressUpMallBackpackActivity) {
        ArrayList arrayList = new ArrayList(9);
        arrayList.add(new TabInfo(1, dressUpMallBackpackActivity.getString(R.string.headwear)));
        arrayList.add(new TabInfo(2, dressUpMallBackpackActivity.getString(R.string.car)));
        arrayList.add(new TabInfo(3, dressUpMallBackpackActivity.getString(R.string.dress_up_type_voice_wave)));
        arrayList.add(new TabInfo(4, dressUpMallBackpackActivity.getString(R.string.dress_up_type_room_chat)));
        arrayList.add(new TabInfo(5, dressUpMallBackpackActivity.getString(R.string.dress_up_type_enter_room)));
        arrayList.add(new TabInfo(6, dressUpMallBackpackActivity.getString(R.string.dress_up_type_theme)));
        arrayList.add(new TabInfo(7, dressUpMallBackpackActivity.getString(R.string.dress_up_type_floating)));
        arrayList.add(new TabInfo(8, dressUpMallBackpackActivity.getString(R.string.dress_up_type_user_info_page)));
        arrayList.add(new TabInfo(9, dressUpMallBackpackActivity.getString(R.string.dress_up_type_user_info_card)));
        return arrayList;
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
        h.t(s1().bg, AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.bg_dress_up_my_top));
        this.b = CoreManager.getCore(IUserCore.class).getCacheLoginUserInfo();
        MagicIndicator magicIndicator = s1().miDressType;
        rc.b bVar = new rc.b(this);
        kb.b bVar2 = new kb.b(r1());
        bVar2.j(this);
        bVar.setAdapter(bVar2);
        magicIndicator.setNavigator(bVar);
        RtlViewPagerFixed rtlViewPagerFixed = s1().vpShop;
        rtlViewPagerFixed.setAdapter(new v6.a(getSupportFragmentManager(), n1()));
        rtlViewPagerFixed.setOffscreenPageLimit(n1().size());
        c.a(s1().miDressType, s1().vpShop);
        s1().animateImageview.k(this);
        back(s1().toolbar);
    }

    public static final ArrayList m1(DressUpMallBackpackActivity dressUpMallBackpackActivity) {
        ArrayList arrayList = new ArrayList(9);
        DressUpMallItemFragment.a aVar = DressUpMallItemFragment.k;
        DressUpMallItemFragment dressUpMallItemFragmentA = aVar.a(0, true);
        dressUpMallItemFragmentA.r6(dressUpMallBackpackActivity);
        arrayList.add(dressUpMallItemFragmentA);
        DressUpMallItemFragment dressUpMallItemFragmentA2 = aVar.a(1, true);
        dressUpMallItemFragmentA2.r6(dressUpMallBackpackActivity);
        arrayList.add(dressUpMallItemFragmentA2);
        DressUpMallItemFragment dressUpMallItemFragmentA3 = aVar.a(5, true);
        dressUpMallItemFragmentA3.r6(dressUpMallBackpackActivity);
        arrayList.add(dressUpMallItemFragmentA3);
        DressUpMallItemFragment dressUpMallItemFragmentA4 = aVar.a(2, true);
        dressUpMallItemFragmentA4.r6(dressUpMallBackpackActivity);
        arrayList.add(dressUpMallItemFragmentA4);
        DressUpMallItemFragment dressUpMallItemFragmentA5 = aVar.a(3, true);
        dressUpMallItemFragmentA5.r6(dressUpMallBackpackActivity);
        arrayList.add(dressUpMallItemFragmentA5);
        DressUpMallItemFragment dressUpMallItemFragmentA6 = aVar.a(6, true);
        dressUpMallItemFragmentA6.r6(dressUpMallBackpackActivity);
        arrayList.add(dressUpMallItemFragmentA6);
        DressUpMallItemFragment dressUpMallItemFragmentA7 = aVar.a(7, true);
        dressUpMallItemFragmentA7.r6(dressUpMallBackpackActivity);
        arrayList.add(dressUpMallItemFragmentA7);
        DressUpMallItemFragment dressUpMallItemFragmentA8 = aVar.a(8, true);
        dressUpMallItemFragmentA8.r6(dressUpMallBackpackActivity);
        arrayList.add(dressUpMallItemFragmentA8);
        DressUpMallItemFragment dressUpMallItemFragmentA9 = aVar.a(4, true);
        dressUpMallItemFragmentA9.r6(dressUpMallBackpackActivity);
        arrayList.add(dressUpMallItemFragmentA9);
        return arrayList;
    }

    private final List n1() {
        return (List) this.e.getValue();
    }

    private final List r1() {
        return (List) this.d.getValue();
    }

    private final ActivityDressUpMallBackpackBinding s1() {
        return (ActivityDressUpMallBackpackBinding) this.a.i(this, g[0]);
    }

    public static final void w1(DressUpMallBackpackActivity dressUpMallBackpackActivity) {
        dressUpMallBackpackActivity.c = false;
        dressUpMallBackpackActivity.s1().animateImageview.v();
    }

    @Override // com.kiyo.mobile.ui.widget.b
    public void W4() {
    }

    @Override // mb.d
    public void Z(DressUpInfo dressUpInfo, int i) throws UnsupportedOperationException {
        r.h(dressUpInfo, "dressUpInfo");
        if (i != 1) {
            return;
        }
        y1(dressUpInfo);
    }

    @Override // kb.b.a
    public void a(int i) {
        s1().vpShop.setCurrentItem(i, true);
    }

    @Override // com.kiyo.mobile.ui.widget.b
    public void i2() {
        runOnUiThread(new Runnable() { // from class: jb.g
            public final void run() {
                DressUpMallBackpackActivity.w1(this.a);
            }
        });
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 200 && i2 == -1 && intent != null) {
            int intExtra = intent.getIntExtra("DRESS_TYPE", 0);
            for (DressUpMallItemFragment dressUpMallItemFragment : n1()) {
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
        VoiceManager.releaseAndStop();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    public final void y1(DressUpInfo dressUpInfo) throws UnsupportedOperationException {
        r.h(dressUpInfo, "dressUpInfo");
        if (this.c) {
            toast(R.string.txt_dress_up_car_try);
            return;
        }
        this.c = true;
        if (dressUpInfo.isHasVapPic()) {
            String vapUrl = dressUpInfo.getVapUrl();
            r.g(vapUrl, "getVapUrl(...)");
            if (vapUrl.length() > 0) {
                AnimationPlayerView.x(s1().animateImageview, dressUpInfo.getVapUrl(), null, null, dressUpInfo.getVoiceUrl(), null, 22, null);
                com.tongdaxing.erban.libcommon.ext.b.l(s1().animateImageview);
                return;
            }
        }
        if (dressUpInfo.isHasVggPic()) {
            String vggUrl = dressUpInfo.getVggUrl();
            r.g(vggUrl, "getVggUrl(...)");
            if (vggUrl.length() > 0) {
                String strDESAndBase64DecryptByCar = DESUtils.DESAndBase64DecryptByCar(dressUpInfo.getVggUrl());
                if (strDESAndBase64DecryptByCar != null) {
                    AnimationPlayerView.x(s1().animateImageview, null, strDESAndBase64DecryptByCar, null, dressUpInfo.getVoiceUrl(), null, 21, null);
                    com.tongdaxing.erban.libcommon.ext.b.l(s1().animateImageview);
                    return;
                } else {
                    toast("decode car url is error.");
                    this.c = false;
                    s1().animateImageview.v();
                    return;
                }
            }
        }
        toast("decode car url is error.");
        this.c = false;
        s1().animateImageview.v();
    }
}