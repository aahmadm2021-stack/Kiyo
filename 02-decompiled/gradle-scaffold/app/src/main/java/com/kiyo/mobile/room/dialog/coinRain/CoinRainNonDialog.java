package com.kiyo.mobile.room.dialog.coinRain;

import com.kiyo.mobile.R;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.adapter.CoinRainTopAdapter;
import com.kiyo.mobile.room.dialog.coinRain.CoinRainNonDialog;
import com.tongdaxing.erban.databinding.LayoutWidgetCoinRainNonBinding;
import com.tongdaxing.erban.libcommon.ext.e;
import com.tongdaxing.xchat_core.bean.room.coinRain.CoinRainResultInfo;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.q;
import kotlin.reflect.j;
import vh.l;

public final class CoinRainNonDialog extends BaseCustomDialogFragment {
    private CoinRainResultInfo c;
    static final /* synthetic */ j[] f = {u.i(new PropertyReference1Impl(CoinRainNonDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/LayoutWidgetCoinRainNonBinding;", 0))};
    public static final a e = new a(null);
    private final e b = new e(new b(this));
    private final f d = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: i9.b
        public final Object invoke() {
            return CoinRainNonDialog.S5();
        }
    });

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final CoinRainNonDialog a(CoinRainResultInfo coinRainResultInfo) {
            r.h(coinRainResultInfo, "coinRainResultInfo");
            CoinRainNonDialog coinRainNonDialog = new CoinRainNonDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("data", coinRainResultInfo);
            coinRainNonDialog.setArguments(bundle);
            return coinRainNonDialog;
        }

        private a() {
        }
    }

    public static final class b implements vh.a {
        final /* synthetic */ Fragment a;

        public b(Fragment fragment) {
            this.a = fragment;
        }

        public final g2.a invoke() throws NullPointerException {
            View viewRequireView = this.a.requireView();
            r.g(viewRequireView, "requireView(...)");
            Object objInvoke = LayoutWidgetCoinRainNonBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (LayoutWidgetCoinRainNonBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.LayoutWidgetCoinRainNonBinding");
        }
    }

    public static final CoinRainTopAdapter S5() {
        return new CoinRainTopAdapter();
    }

    private final CoinRainTopAdapter U5() {
        return (CoinRainTopAdapter) this.d.getValue();
    }

    private final LayoutWidgetCoinRainNonBinding V5() {
        return (LayoutWidgetCoinRainNonBinding) this.b.c(this, f[0]);
    }

    public static final CoinRainNonDialog W5(CoinRainResultInfo coinRainResultInfo) {
        return e.a(coinRainResultInfo);
    }

    public static final q X5(final CoinRainNonDialog coinRainNonDialog, com.tongdaxing.erban.libcommon.ext.r rVar) {
        r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: i9.c
            public final Object invoke(Object obj) {
                return CoinRainNonDialog.Y5(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q Y5(CoinRainNonDialog coinRainNonDialog, View view) {
        coinRainNonDialog.dismiss();
        return q.a;
    }

    protected void E5(Bundle bundle) {
        if (bundle != null) {
            this.c = bundle.getParcelable("data");
        }
        if (this.c == null) {
            dismiss();
            q qVar = q.a;
        }
    }

    protected void G5(View view) {
        V5().list.setAdapter(U5());
    }

    protected int J5() {
        return R.layout.layout_widget_coin_rain_non;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        com.tongdaxing.erban.libcommon.ext.b.k(V5().btn, new l() { // from class: i9.a
            public final Object invoke(Object obj) {
                return CoinRainNonDialog.X5(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
    }

    protected boolean M5() {
        return false;
    }

    public final void T5() {
        CoinRainResultInfo coinRainResultInfo = this.c;
        if (coinRainResultInfo != null) {
            U5().setNewData(coinRainResultInfo.getTop3());
        }
    }

    protected void initiate() {
        T5();
    }

    @CoreEvent(coreClientClass = IRoomCoreClient.class)
    public final void onCoinRainStart() {
        dismiss();
    }
}