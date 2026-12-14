package com.kiyo.mobile.room.egg;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import com.kiyo.mobile.base.fragment.BaseMvpDialogFragment;
import com.kiyo.mobile.presenter.egg.IPlantBeanView;
import com.kiyo.mobile.presenter.egg.PlantBeanPresenter;
import com.kiyo.mobile.room.egg.PlantBeansDialog;
import com.kiyo.mobile.room.egg.dialog.PlantCommonListDialog;
import com.kiyo.mobile.room.egg.dialog.PlantResultDialog;
import com.kiyo.mobile.ui.wallet.activity.WalletHalfScreenActivity;
import com.netease.nim.uikit.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.d;
import com.tongdaxing.erban.databinding.DialogPlantBeanBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpDialogFragment;
import com.tongdaxing.xchat_core.bean.gift.EggGiftInfo;
import com.tongdaxing.xchat_core.bean.room.DrawCfg;
import com.tongdaxing.xchat_core.pay.IPayCore;
import com.tongdaxing.xchat_core.pay.IPayCoreClient;
import com.tongdaxing.xchat_core.pay.bean.WalletInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.thread.ThreadUtil;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.jvm.internal.x;
import kotlin.q;
import kotlin.reflect.j;
import vh.l;

@lf.b(PlantBeanPresenter.class)
public final class PlantBeansDialog extends BaseMvpDialogFragment<IPlantBeanView, PlantBeanPresenter> implements IPlantBeanView {
    private double l;
    private int m;
    private int n;
    private boolean o;
    private PlantResultDialog p;
    private boolean q;
    private final com.hi.dhl.binding.databind.b r = new com.hi.dhl.binding.databind.b(DialogPlantBeanBinding.class, this, (l) null, 4, (k) null);
    static final /* synthetic */ j[] t = {u.i(new PropertyReference1Impl(PlantBeansDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogPlantBeanBinding;", 0))};
    public static final a s = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final PlantBeansDialog a() {
            return new PlantBeansDialog();
        }

        private a() {
        }
    }

    public static final class b implements s9.a {
        b() {
        }

        @Override // s9.a
        public void a() {
            PlantBeansDialog.this.X5();
        }

        @Override // s9.a
        public void onDismiss() {
            PlantBeansDialog.this.p = null;
        }
    }

    public static final class c implements com.opensource.svgaplayer.b {
        final /* synthetic */ boolean b;
        final /* synthetic */ List c;

        c(boolean z, List list) {
            this.b = z;
            this.c = list;
        }

        public static final void e(PlantBeansDialog plantBeansDialog) {
            plantBeansDialog.setCancelable(true);
        }

        @Override // com.opensource.svgaplayer.b
        public void a() {
            final PlantBeansDialog plantBeansDialog = PlantBeansDialog.this;
            ThreadUtil.runOnUiThread(new Runnable() { // from class: p9.n
                public final void run() {
                    PlantBeansDialog.c.e(plantBeansDialog);
                }
            });
        }

        @Override // com.opensource.svgaplayer.b
        public void c(int i, double d) {
            if (i == 0) {
                PlantBeansDialog.this.Z5().ivSeed.setVisibility(4);
                if (this.b) {
                    return;
                }
                PlantBeansDialog.this.Z5().svgaSeed.K(50, true);
                return;
            }
            if (d == 1.0d) {
                PlantBeansDialog.this.Y5();
                PlantBeansDialog.this.Z5().svgaSeed.K(0, false);
                PlantBeansDialog.this.Z5().svgaSeed.setVisibility(4);
                PlantBeansDialog.this.Z5().ivSeed.setVisibility(0);
                if (this.c.size() > 1) {
                    PlantBeansDialog.this.setCancelable(true);
                    PlantBeansDialog.this.r6(this.c);
                }
            }
        }

        @Override // com.opensource.svgaplayer.b
        public void d() {
        }

        @Override // com.opensource.svgaplayer.b
        public void onCancel() {
            com.opensource.svgaplayer.b.a.a(this);
        }

        @Override // com.opensource.svgaplayer.b
        public void onPause() {
        }

        @Override // com.opensource.svgaplayer.b
        public void onResume() {
            com.opensource.svgaplayer.b.a.b(this);
        }

        @Override // com.opensource.svgaplayer.b
        public void onStart() {
            com.opensource.svgaplayer.b.a.c(this);
        }
    }

    public final void X5() {
        if (this.o) {
            toast(R.string.waiting);
            return;
        }
        setCancelable(false);
        this.o = true;
        getMvpPresenter().getPoundEggFreeReward(this.n, false);
    }

    public final void Y5() {
        this.o = false;
        Log.d(((AbstractMvpDialogFragment) this).a, "onLotterySuccess: finishLottery");
    }

    public final DialogPlantBeanBinding Z5() {
        return (DialogPlantBeanBinding) this.r.g(this, t[0]);
    }

    private final void a6() {
        CoreManager.getCore(IPayCore.class).getWalletInfo();
        WalletInfo currentWalletInfo = CoreManager.getCore(IPayCore.class).getCurrentWalletInfo();
        this.l = currentWalletInfo != null ? currentWalletInfo.getGoldNum() : 0.0d;
        TextView textView = Z5().tvGold;
        x xVar = x.a;
        Locale locale = Locale.US;
        String string = getString(R.string.gold_num_text_mantissa_0);
        r.g(string, "getString(...)");
        String str = String.format(locale, string, Arrays.copyOf(new Object[]{Double.valueOf(this.l)}, 1));
        r.g(str, "format(...)");
        textView.setText(str);
    }

    private final void b6() {
        Object objA = tf.b.a("KEY_PLANT_BEAN_ANIM", Boolean.TRUE);
        r.f(objA, "null cannot be cast to non-null type kotlin.Boolean");
        this.q = ((Boolean) objA).booleanValue();
        Z5().tvAnimSetting.setSelected(!this.q);
    }

    public static final PlantBeansDialog c6() {
        return s.a();
    }

    public static final void d6(PlantBeansDialog plantBeansDialog, View view) {
        WalletHalfScreenActivity.a aVar = WalletHalfScreenActivity.r;
        Context context = plantBeansDialog.d;
        r.g(context, "mContext");
        WalletHalfScreenActivity.a.b(aVar, context, false, false, 6, null);
        plantBeansDialog.Y5();
    }

    public static final void e6(PlantBeansDialog plantBeansDialog, View view) {
        plantBeansDialog.u6(1);
    }

    public static final void f6(PlantBeansDialog plantBeansDialog, View view) {
        if (plantBeansDialog.isCancelable()) {
            plantBeansDialog.dismiss();
        }
    }

    public static final void g6(PlantBeansDialog plantBeansDialog, View view) {
        plantBeansDialog.Z5().tvAnimSetting.setSelected(!plantBeansDialog.Z5().tvAnimSetting.isSelected());
        plantBeansDialog.q = !plantBeansDialog.Z5().tvAnimSetting.isSelected();
    }

    public static final void h6(PlantBeansDialog plantBeansDialog, View view) {
        plantBeansDialog.u6(2);
    }

    public static final void i6(PlantBeansDialog plantBeansDialog, View view) {
        plantBeansDialog.u6(4);
    }

    public static final void j6(PlantBeansDialog plantBeansDialog, View view) {
        plantBeansDialog.u6(5);
    }

    public static final void k6(PlantBeansDialog plantBeansDialog, View view) {
        plantBeansDialog.q6(3);
    }

    public static final void l6(PlantBeansDialog plantBeansDialog, View view) {
        plantBeansDialog.q6(2);
    }

    public static final void m6(PlantBeansDialog plantBeansDialog, View view) {
        plantBeansDialog.q6(1);
    }

    public static final void n6(PlantBeansDialog plantBeansDialog, View view) {
        plantBeansDialog.q6(0);
    }

    public static final void o6(PlantBeansDialog plantBeansDialog, View view) {
        if (plantBeansDialog.isCancelable()) {
            plantBeansDialog.dismiss();
        }
    }

    private final void p6() {
        if (Z5().svgaSeed != null) {
            SVGAImageView sVGAImageView = Z5().svgaSeed;
            sVGAImageView.setCallback((com.opensource.svgaplayer.b) null);
            sVGAImageView.j();
            sVGAImageView.M();
        }
    }

    private final void q6(int i) {
        PlantCommonListDialog.e.a(i).show(getChildFragmentManager(), null);
    }

    public final void r6(List list) {
        Y5();
        PlantResultDialog plantResultDialog = this.p;
        if (plantResultDialog != null) {
            if (plantResultDialog != null) {
                plantResultDialog.S5(list);
            }
        } else {
            PlantResultDialog plantResultDialogT5 = PlantResultDialog.g.a(list, this.n).T5(new b());
            this.p = plantResultDialogT5;
            if (plantResultDialogT5 != null) {
                plantResultDialogT5.show(getChildFragmentManager(), null);
            }
        }
    }

    private final void s6(final List list, boolean z) {
        if (list == null || list.isEmpty() || ((EggGiftInfo) list.get(0)).getGiftId() == 0) {
            Y5();
            return;
        }
        com.tongdaxing.erban.libcommon.ext.b.l(Z5().svgaSeed);
        Z5().svgaSeed.setCallback(new c(z, list));
        SVGAImageView.q(Z5().svgaSeed, "roomPlant/plantbean.svga", new d(0, 0, false, false, false, 1, 31, null), (l) null, new l() { // from class: p9.a
            public final Object invoke(Object obj) {
                return PlantBeansDialog.t6(list, (SVGADynamicEntity) obj);
            }
        }, 4, (Object) null);
    }

    public static final q t6(List list, SVGADynamicEntity sVGADynamicEntity) {
        r.h(sVGADynamicEntity, "$this$load");
        String picUrl = ((EggGiftInfo) list.get(0)).getPicUrl();
        r.g(picUrl, "getPicUrl(...)");
        SVGADynamicEntity.y(sVGADynamicEntity, picUrl, "img_250", null, 4, null);
        return q.a;
    }

    private final void u6(int i) {
        if (this.o) {
            toast(R.string.waiting);
            return;
        }
        setCancelable(false);
        this.n = i;
        this.o = true;
        if (i == 3) {
            getMvpPresenter().poundEggFree(this.q);
        } else {
            getMvpPresenter().getPoundEggFreeReward(i, this.q);
        }
    }

    private final void v6(WalletInfo walletInfo) {
        this.l = walletInfo != null ? walletInfo.getGoldNum() : 0.0d;
        TextView textView = Z5().tvGold;
        x xVar = x.a;
        Locale locale = Locale.US;
        String string = getString(R.string.gold_num_text_mantissa_0);
        r.g(string, "getString(...)");
        String str = String.format(locale, string, Arrays.copyOf(new Object[]{Double.valueOf(this.l)}, 1));
        r.g(str, "format(...)");
        textView.setText(str);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpDialogFragment
    public int getRootLayoutId() {
        return R.layout.dialog_plant_bean;
    }

    public void initiate() {
        setCancelable(true);
        a6();
        b6();
        getMvpPresenter().getPoundCfg();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpDialogFragment
    public void onDestroyView() {
        tf.b.b("KEY_PLANT_BEAN_ANIM", Boolean.valueOf(this.q));
        p6();
        super.onDestroyView();
    }

    @CoreEvent(coreClientClass = IPayCoreClient.class)
    public final void onGetWalletInfo(WalletInfo walletInfo) {
        v6(walletInfo);
    }

    public void onResume() {
        super.onResume();
        CoreManager.getCore(IPayCore.class).getWalletInfo();
    }

    public void onSetListener() {
        Z5().ivRechargeBg.setOnClickListener(new View.OnClickListener() { // from class: p9.e
            public final void onClick(View view) {
                PlantBeansDialog.d6(this.a, view);
            }
        });
        Z5().ivNutritionOnce.setOnClickListener(new View.OnClickListener() { // from class: p9.h
            public final void onClick(View view) {
                PlantBeansDialog.e6(this.a, view);
            }
        });
        Z5().ivNutrition10Times.setOnClickListener(new View.OnClickListener() { // from class: p9.i
            public final void onClick(View view) {
                PlantBeansDialog.h6(this.a, view);
            }
        });
        Z5().ivNutrition50Times.setOnClickListener(new View.OnClickListener() { // from class: p9.j
            public final void onClick(View view) {
                PlantBeansDialog.i6(this.a, view);
            }
        });
        Z5().ivNutrition100Times.setOnClickListener(new View.OnClickListener() { // from class: p9.k
            public final void onClick(View view) {
                PlantBeansDialog.j6(this.a, view);
            }
        });
        Z5().ivRule.setOnClickListener(new View.OnClickListener() { // from class: p9.l
            public final void onClick(View view) {
                PlantBeansDialog.k6(this.a, view);
            }
        });
        Z5().ivRecord.setOnClickListener(new View.OnClickListener() { // from class: p9.m
            public final void onClick(View view) {
                PlantBeansDialog.l6(this.a, view);
            }
        });
        Z5().ivRank.setOnClickListener(new View.OnClickListener() { // from class: p9.b
            public final void onClick(View view) {
                PlantBeansDialog.m6(this.a, view);
            }
        });
        Z5().ivReward.setOnClickListener(new View.OnClickListener() { // from class: p9.c
            public final void onClick(View view) {
                PlantBeansDialog.n6(this.a, view);
            }
        });
        Z5().ivClose.setOnClickListener(new View.OnClickListener() { // from class: p9.d
            public final void onClick(View view) {
                PlantBeansDialog.o6(this.a, view);
            }
        });
        Z5().blankClose.setOnClickListener(new View.OnClickListener() { // from class: p9.f
            public final void onClick(View view) {
                PlantBeansDialog.f6(this.a, view);
            }
        });
        Z5().tvAnimSetting.setOnClickListener(new View.OnClickListener() { // from class: p9.g
            public final void onClick(View view) {
                PlantBeansDialog.g6(this.a, view);
            }
        });
    }

    @CoreEvent(coreClientClass = IPayCoreClient.class)
    public final void onWalletInfoUpdate(WalletInfo walletInfo) {
        v6(walletInfo);
    }

    @Override // com.kiyo.mobile.presenter.egg.IPlantBeanView
    public void refreshCfg(DrawCfg drawCfg) {
    }

    @Override // com.kiyo.mobile.presenter.egg.IPlantBeanView
    public void refreshGold() {
        double d;
        int i = this.n;
        if (i == 1) {
            d = 50.0d;
        } else if (i == 2) {
            d = 500.0d;
        } else if (i != 4) {
            d = i != 5 ? 0.0d : 5000.0d;
        } else {
            d = 2500.0d;
        }
        this.l -= d;
        CoreManager.getCore(IPayCore.class).minusGold(d);
        TextView textView = Z5().tvGold;
        x xVar = x.a;
        Locale locale = Locale.US;
        String string = getString(R.string.gold_num_text_mantissa_0);
        r.g(string, "getString(...)");
        String str = String.format(locale, string, Arrays.copyOf(new Object[]{Double.valueOf(this.l)}, 1));
        r.g(str, "format(...)");
        textView.setText(str);
    }

    @Override // com.kiyo.mobile.presenter.egg.IPlantBeanView
    public void showPoundEggErrorAndToast(String str) {
        toast(str);
        Y5();
    }

    @Override // com.kiyo.mobile.presenter.egg.IPlantBeanView
    public void showPoundEggFreeBtn(boolean z) {
    }

    @Override // com.kiyo.mobile.presenter.egg.IPlantBeanView
    public void showPoundEggFreeTimes(int i) {
        this.m = i;
    }

    @Override // com.kiyo.mobile.presenter.egg.IPlantBeanView
    public void showPoundEggReward(List list, boolean z) {
        if (getContext() == null) {
            setCancelable(true);
            return;
        }
        if (tf.a.a(list)) {
            Y5();
            setCancelable(true);
        } else {
            if (z) {
                s6(list, true);
                return;
            }
            int i = this.n;
            if (i == 3 || i == 1) {
                s6(list, false);
            } else {
                setCancelable(true);
                r6(list);
            }
        }
    }

    @Override // com.kiyo.mobile.presenter.egg.IPlantBeanView
    public void showRechargeDialog() {
        WalletHalfScreenActivity.a aVar = WalletHalfScreenActivity.r;
        Context context = this.d;
        r.g(context, "mContext");
        WalletHalfScreenActivity.a.b(aVar, context, false, true, 2, null);
    }
}