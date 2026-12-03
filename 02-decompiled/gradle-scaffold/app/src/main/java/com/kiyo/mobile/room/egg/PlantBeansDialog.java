package com.kiyo.mobile.room.egg;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.blankj.utilcode.util.b0;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseDialogFragment;
import com.kiyo.mobile.base.fragment.BaseMvpDialogFragment;
import com.kiyo.mobile.presenter.egg.PlantBeanPresenter;
import com.kiyo.mobile.room.egg.dialog.PlantCommonListDialog;
import com.kiyo.mobile.room.egg.dialog.PlantResultDialog;
import com.kiyo.mobile.ui.wallet.activity.WalletActivity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.d;
import com.opensource.svgaplayer.e;
import com.tongdaxing.erban.databinding.DialogPlantBeanBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpDialogFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.bean.gift.EggGiftInfo;
import com.tongdaxing.xchat_core.manager.svg.SVGAParserManager;
import com.tongdaxing.xchat_core.pay.IPayCore;
import com.tongdaxing.xchat_core.pay.bean.WalletInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import e9.b;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.j;
import kotlin.reflect.l;
import m9.a;
import m9.b;
import y6.a;
import y6.b;
import y6.c;
import y6.d;
import y6.e;
import y6.f;
import y6.g;
import y6.h;
import y6.i;
import y6.j;
import y6.k;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpDialogFragment<Lcom/kiyo/mobile/presenter/egg/IPlantBeanView;Lcom/kiyo/mobile/presenter/egg/PlantBeanPresenter;>;Lcom/kiyo/mobile/presenter/egg/IPlantBeanView;
@b("Lcom/kiyo/mobile/presenter/egg/PlantBeanPresenter;")
public final class PlantBeansDialog extends com.kiyo.mobile.base.fragment.BaseMvpDialogFragment implements com.kiyo.mobile.presenter.egg.IPlantBeanView {
    public static final com.kiyo.mobile.room.egg.PlantBeansDialog$a s;
    static final kotlin.reflect.j[] t;
    private double l;
    private int m;
    private int n;
    private boolean o;
    private com.kiyo.mobile.room.egg.dialog.PlantResultDialog p;
    private boolean q;
    private final com.hi.dhl.binding.databind.b r;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(PlantBeansDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogPlantBeanBinding;", 0);
        l v1 = w.h(v1);
        new j[][1][0] = v1;
        PlantBeansDialog.t = new j[][1];
        PlantBeansDialog$a v0 = new PlantBeansDialog$a(0);
        PlantBeansDialog.s = v0;
    }

    public PlantBeansDialog() {
        super();
        new b().<init>(DialogPlantBeanBinding.class, this, 0, 4, 0);
        this.r = new b();
    }

    private final void A4(java.util.List p0) {
        this.i4();
        if (this.p == 0) {
            PlantResultDialog p0 = PlantResultDialog.g.a(p0, this.n);
            PlantBeansDialog$b v0 = new PlantBeansDialog$b(this);
            PlantResultDialog p0 = p0.Z3(v0);
            this.p = p0;
            if (p0 != 0) {
                FragmentManager v0 = this.getChildFragmentManager();
                p0.show(v0, 0);
                if (v0 != 0) {
                    v0.Y3(p0);
                }
            }
        }
    }

    private final void B4(java.util.List p0, boolean p1) {
        if (((Collection) p0) != 0) {
            boolean v0 = ((Collection) p0).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 == 0) {
                Object v0 = p0.get(0);
                int v0 = ((EggGiftInfo) v0).getGiftId();
                if (v0 == 0) {
                } else {
                    DialogPlantBeanBinding v0 = this.j4();
                    c.n(v0.svgaSeed);
                    DialogPlantBeanBinding v0 = this.j4();
                    PlantBeansDialog$c v1 = new PlantBeansDialog$c(this, p0);
                    v0.svgaSeed.setCallback(v1);
                    PlantBeansDialog$d v0 = new PlantBeansDialog$d(this, p0, p1);
                    SVGAParserManager.decodeFromAssets$default("roomPlant/plantbean.svga", v0, 0, 4, 0);
                    return;
                }
            }
            this.i4();
        }
    }

    private final void C4(int p0) {
        if (this.o != 0) {
            this.toast(R.string.waiting);
            return;
        }
        this.n = R.string.waiting;
        this.o = 1;
        if (R.string.waiting == 3) {
            AbstractMvpPresenter p0 = this.getMvpPresenter();
            ((PlantBeanPresenter) p0).poundEggFree(this.q);
        } else {
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            ((PlantBeanPresenter) v0).getPoundEggFreeReward(((PlantBeanPresenter) p0), this.q);
        }
    }

    private final void D4(com.tongdaxing.xchat_core.pay.bean.WalletInfo p0) {
        if (p0 != 0) {
            double v0 = p0.getGoldNum();
        } else {
        }
        this.l = 0;
        DialogPlantBeanBinding p0 = this.j4();
        Double v1 = Double.valueOf(this.l, v2);
        new Object[][1][0] = v1;
        String v0 = b0.c(R.string.gold_num_text_mantissa_0, new Object[][1]);
        p0.tvGold.setText(v0);
    }

    public static void R3(com.kiyo.mobile.room.egg.PlantBeansDialog p0, android.view.View p1) {
        PlantBeansDialog.u4(p0, p1);
    }

    public static void S3(com.kiyo.mobile.room.egg.PlantBeansDialog p0, android.view.View p1) {
        PlantBeansDialog.x4(p0, p1);
    }

    public static void T3(com.kiyo.mobile.room.egg.PlantBeansDialog p0, android.view.View p1) {
        PlantBeansDialog.q4(p0, p1);
    }

    public static void U3(com.kiyo.mobile.room.egg.PlantBeansDialog p0, android.view.View p1) {
        PlantBeansDialog.p4(p0, p1);
    }

    public static void V3(com.kiyo.mobile.room.egg.PlantBeansDialog p0, android.view.View p1) {
        PlantBeansDialog.v4(p0, p1);
    }

    public static void W3(com.kiyo.mobile.room.egg.PlantBeansDialog p0, android.view.View p1) {
        PlantBeansDialog.o4(p0, p1);
    }

    public static void X3(com.kiyo.mobile.room.egg.PlantBeansDialog p0, android.view.View p1) {
        PlantBeansDialog.n4(p0, p1);
    }

    public static void Y3(com.kiyo.mobile.room.egg.PlantBeansDialog p0, android.view.View p1) {
        PlantBeansDialog.s4(p0, p1);
    }

    public static void Z3(com.kiyo.mobile.room.egg.PlantBeansDialog p0, android.view.View p1) {
        PlantBeansDialog.r4(p0, p1);
    }

    public static void a4(com.kiyo.mobile.room.egg.PlantBeansDialog p0, android.view.View p1) {
        PlantBeansDialog.t4(p0, p1);
    }

    public static void b4(com.kiyo.mobile.room.egg.PlantBeansDialog p0, android.view.View p1) {
        PlantBeansDialog.w4(p0, p1);
    }

    public static final void c4(com.kiyo.mobile.room.egg.PlantBeansDialog p0) {
        p0.h4();
    }

    public static final void d4(com.kiyo.mobile.room.egg.PlantBeansDialog p0) {
        p0.i4();
    }

    public static final com.tongdaxing.erban.databinding.DialogPlantBeanBinding e4(com.kiyo.mobile.room.egg.PlantBeansDialog p0) {
        DialogPlantBeanBinding p0 = p0.j4();
        return p0;
    }

    public static final void f4(com.kiyo.mobile.room.egg.PlantBeansDialog p0, com.kiyo.mobile.room.egg.dialog.PlantResultDialog p1) {
        p0.p = p1;
    }

    public static final void g4(com.kiyo.mobile.room.egg.PlantBeansDialog p0, java.util.List p1) {
        p0.A4(p1);
    }

    private final void h4() {
        if (this.o != 0) {
            this.toast(R.string.waiting);
            return;
        }
        this.o = 1;
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((PlantBeanPresenter) v0).getPoundEggFreeReward(this.n, 0);
    }

    private final void i4() {
        this.o = 0;
    }

    private final com.tongdaxing.erban.databinding.DialogPlantBeanBinding j4() {
        ViewDataBinding v0 = this.r.f(this, PlantBeansDialog.t[0]);
        return ((DialogPlantBeanBinding) v0);
    }

    private final void k4() {
        IBaseCore v1 = CoreManager.getCore(IPayCore.class);
        ((IPayCore) v1).getWalletInfo();
        IBaseCore v0 = CoreManager.getCore(IPayCore.class);
        WalletInfo v0 = ((IPayCore) v0).getCurrentWalletInfo();
        if (v0 != 0) {
            double v0 = v0.getGoldNum();
        } else {
        }
        this.l = 0;
        DialogPlantBeanBinding v0 = this.j4();
        Double v2 = Double.valueOf(this.l, v3);
        new Object[][1][0] = v2;
        String v1 = this.getString(R.string.gold_num_text_mantissa_0, new Object[][1]);
        v0.tvGold.setText(v1);
    }

    private final void l4() {
        Object v0 = b.a("KEY_PLANT_BEAN_ANIM", Boolean.TRUE);
        t.d(v0, "null cannot be cast to non-null type kotlin.Boolean");
        boolean v0 = ((Boolean) v0).booleanValue();
        this.q = v0;
        DialogPlantBeanBinding v0 = this.j4();
        v0.tvAnimSetting.setSelected((this.q ^ 1));
    }

    public static final com.kiyo.mobile.room.egg.PlantBeansDialog m4() {
        PlantBeansDialog v0 = PlantBeansDialog.s.a();
        return v0;
    }

    private static final void n4(com.kiyo.mobile.room.egg.PlantBeansDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        t.e(p0.d, "mContext");
        WalletActivity.n.a(p0.d);
        p0.i4();
    }

    private static final void o4(com.kiyo.mobile.room.egg.PlantBeansDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.C4(1);
    }

    private static final void p4(com.kiyo.mobile.room.egg.PlantBeansDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        DialogPlantBeanBinding p1 = p0.j4();
        DialogPlantBeanBinding v0 = p0.j4();
        boolean v0 = v0.tvAnimSetting.isSelected();
        p1.tvAnimSetting.setSelected((v0 ^ 1));
        DialogPlantBeanBinding p1 = p0.j4();
        boolean p1 = p1.tvAnimSetting.isSelected();
        p0.q = (p1 ^ 1);
    }

    private static final void q4(com.kiyo.mobile.room.egg.PlantBeansDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.C4(2);
    }

    private static final void r4(com.kiyo.mobile.room.egg.PlantBeansDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.C4(4);
    }

    private static final void s4(com.kiyo.mobile.room.egg.PlantBeansDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.C4(5);
    }

    private static final void t4(com.kiyo.mobile.room.egg.PlantBeansDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.z4(3);
    }

    private static final void u4(com.kiyo.mobile.room.egg.PlantBeansDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.z4(2);
    }

    private static final void v4(com.kiyo.mobile.room.egg.PlantBeansDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.z4(1);
    }

    private static final void w4(com.kiyo.mobile.room.egg.PlantBeansDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.z4(0);
    }

    private static final void x4(com.kiyo.mobile.room.egg.PlantBeansDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
    }

    private final void y4() {
        DialogPlantBeanBinding v0 = this.j4();
        if (v0.svgaSeed != 0) {
            DialogPlantBeanBinding v0 = this.j4();
            v0.svgaSeed.k();
            DialogPlantBeanBinding v0 = this.j4();
            v0.svgaSeed.B();
            DialogPlantBeanBinding v0 = this.j4();
            v0.svgaSeed.clearAnimation();
            DialogPlantBeanBinding v0 = this.j4();
            v0.svgaSeed.setCallback(0);
        }
    }

    private final void z4(int p0) {
        PlantCommonListDialog p0 = PlantCommonListDialog.e.a(p0);
        FragmentManager v0 = this.getChildFragmentManager();
        p0.show(v0, 0);
    }

    public int getRootLayoutId() {
        return R.layout.dialog_plant_bean;
    }

    public void initiate() {
        this.k4();
        this.l4();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((PlantBeanPresenter) v0).getPoundCfg();
    }

    public void onDestroyView() {
        Boolean v0 = Boolean.valueOf(this.q);
        b.b("KEY_PLANT_BEAN_ANIM", v0);
        this.y4();
        this.onDestroyView();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/pay/IPayCoreClient;")
    public final void onGetWalletInfo(com.tongdaxing.xchat_core.pay.bean.WalletInfo p0) {
        this.D4(p0);
    }

    public void onResume() {
        this.onResume();
        IBaseCore v0 = CoreManager.getCore(IPayCore.class);
        ((IPayCore) v0).getWalletInfo();
    }

    public void onSetListener() {
        DialogPlantBeanBinding v0 = this.j4();
        a v1 = new a(this);
        v0.ivRechargeBg.setOnClickListener(v1);
        DialogPlantBeanBinding v0 = this.j4();
        d v1 = new d(this);
        v0.ivNutritionOnce.setOnClickListener(v1);
        DialogPlantBeanBinding v0 = this.j4();
        e v1 = new e(this);
        v0.ivNutrition10Times.setOnClickListener(v1);
        DialogPlantBeanBinding v0 = this.j4();
        f v1 = new f(this);
        v0.ivNutrition50Times.setOnClickListener(v1);
        DialogPlantBeanBinding v0 = this.j4();
        g v1 = new g(this);
        v0.ivNutrition100Times.setOnClickListener(v1);
        DialogPlantBeanBinding v0 = this.j4();
        h v1 = new h(this);
        v0.ivRule.setOnClickListener(v1);
        DialogPlantBeanBinding v0 = this.j4();
        i v1 = new i(this);
        v0.ivRecord.setOnClickListener(v1);
        DialogPlantBeanBinding v0 = this.j4();
        j v1 = new j(this);
        v0.ivRank.setOnClickListener(v1);
        DialogPlantBeanBinding v0 = this.j4();
        k v1 = new k(this);
        v0.ivReward.setOnClickListener(v1);
        DialogPlantBeanBinding v0 = this.j4();
        b v1 = new b(this);
        v0.ivClose.setOnClickListener(v1);
        DialogPlantBeanBinding v0 = this.j4();
        c v1 = new c(this);
        v0.tvAnimSetting.setOnClickListener(v1);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/pay/IPayCoreClient;")
    public final void onWalletInfoUpdate(com.tongdaxing.xchat_core.pay.bean.WalletInfo p0) {
        this.D4(p0);
    }

    public void refreshCfg(com.tongdaxing.xchat_core.bean.room.DrawCfg p0) {
        return;
    }

    public void refreshGold() {
        if (this.n != 1) {
            if (this.n != 2) {
                if (this.n != 4) {
                    if (this.n != 5) {
                    } else {
                    }
                    this.l = (this.l - 1078525952);
                    IBaseCore v0 = CoreManager.getCore(IPayCore.class);
                    ((IPayCore) v0).minusGold(1078525952, v3);
                    DialogPlantBeanBinding v0 = this.j4();
                    Double v2 = Double.valueOf(this.l, v3);
                    new Object[][1][0] = v2;
                    String v1 = b0.c(R.string.gold_num_text_mantissa_0, new Object[][1]);
                    v0.tvGold.setText(v1);
                }
            }
        }
    }

    public void showPoundEggErrorAndToast(String p0) {
        this.toast(p0);
        this.i4();
    }

    public void showPoundEggFreeBtn(boolean p0) {
        return;
    }

    public void showPoundEggFreeTimes(int p0) {
        this.m = p0;
    }

    public void showPoundEggReward(java.util.List p0, boolean p1) {
        Context v0 = this.getContext();
        if (v0 == 0) {
            return;
        }
        boolean v0 = a.a(p0);
        if (v0 != 0) {
            this.i4();
            return;
        }
        if (p1 != 0) {
            this.B4(p0, 1);
        } else {
            if (this.n != 3) {
                if (this.n == 1) {
                } else {
                    this.A4(p0);
                } else {
                    this.B4(p0, 0);
                }
            }
        }
    }

    // === Inner / Anonymous Class: PlantBeansDialog$a ===
    // Source file: SourceFile
    public final class PlantBeansDialog$a {
        private PlantBeansDialog$a() {
            super();
        }

        public PlantBeansDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.egg.PlantBeansDialog a() {
            PlantBeansDialog v0 = new PlantBeansDialog();
            return v0;
        }

    }

    // === Inner / Anonymous Class: PlantBeansDialog$b ===
    // Source file: SourceFile
    public final class PlantBeansDialog$b implements z6.a {
        final com.kiyo.mobile.room.egg.PlantBeansDialog a;

        PlantBeansDialog$b(com.kiyo.mobile.room.egg.PlantBeansDialog p0) {
            this.a = p0;
            super();
        }

        public void a() {
            PlantBeansDialog.c4(this.a);
        }

        public void onDismiss() {
            PlantBeansDialog.f4(this.a, 0);
        }

    }

    // === Inner / Anonymous Class: PlantBeansDialog$c ===
    // Source file: SourceFile
    public final class PlantBeansDialog$c implements com.opensource.svgaplayer.b {
        final com.kiyo.mobile.room.egg.PlantBeansDialog a;
        final java.util.List b;

        PlantBeansDialog$c(com.kiyo.mobile.room.egg.PlantBeansDialog p0, java.util.List p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public void a() {
            return;
        }

        public void b(int p0, double p1) {
            if (p0 == 0) {
                DialogPlantBeanBinding p0 = PlantBeansDialog.e4(this.a);
                p0.ivSeed.setVisibility(4);
            } else {
                if (Double.compare(p1, 1072693248) == 0) {
                } else {
                }
                if (0 != 0) {
                    PlantBeansDialog.d4(this.a);
                    DialogPlantBeanBinding p0 = PlantBeansDialog.e4(this.a);
                    p0.svgaSeed.z(0, 0);
                    DialogPlantBeanBinding p0 = PlantBeansDialog.e4(this.a);
                    p0.svgaSeed.setVisibility(4);
                    DialogPlantBeanBinding p0 = PlantBeansDialog.e4(this.a);
                    p0.ivSeed.setVisibility(0);
                    int p0 = this.b.size();
                    if (p0 > 1) {
                        PlantBeansDialog.g4(this.a, this.b);
                    }
                }
            }
        }

        public void c() {
            return;
        }

        public void onPause() {
            return;
        }

    }

    // === Inner / Anonymous Class: PlantBeansDialog$d ===
    // Source file: SourceFile
    public final class PlantBeansDialog$d implements com.opensource.svgaplayer.SVGAParser$c {
        final com.kiyo.mobile.room.egg.PlantBeansDialog a;
        final java.util.List b;
        final boolean c;

        PlantBeansDialog$d(com.kiyo.mobile.room.egg.PlantBeansDialog p0, java.util.List p1, boolean p2) {
            this.a = p0;
            this.b = p1;
            this.c = p2;
            super();
        }

        public void onComplete(com.opensource.svgaplayer.SVGAVideoEntity p0) {
            t.f(p0, "videoItem");
            Context v0 = this.a.getContext();
            if (v0 == 0) {
                return;
            }
            e v0 = new e();
            Object v1 = this.b.get(0);
            String v1 = ((EggGiftInfo) v1).getPicUrl();
            t.e(v1, "getPicUrl(...)");
            v0.m(v1, "img_250");
            d v1 = new d(p0, v0);
            DialogPlantBeanBinding p0 = PlantBeansDialog.e4(this.a);
            p0.svgaSeed.setImageDrawable(v1);
            DialogPlantBeanBinding p0 = PlantBeansDialog.e4(this.a);
            p0.svgaSeed.w();
            if (this.c != 0) {
                DialogPlantBeanBinding p0 = PlantBeansDialog.e4(this.a);
                p0.svgaSeed.w();
            } else {
                DialogPlantBeanBinding p0 = PlantBeansDialog.e4(this.a);
                p0.svgaSeed.z(50, 1);
            }
        }

        public void onError() {
            return;
        }

    }
}
