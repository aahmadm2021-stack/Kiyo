package com.kiyo.mobile.ui.home.dialog;

import com.kiyo.mobile.R;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.lifecycle.Lifecycle;
import com.blankj.utilcode.util.c0;
import com.juxiao.androidx.widget.f;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.ui.home.dialog.AdBannerDialog;
import com.kiyo.mobile.ui.widget.AdBannerViewPager;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.q;
import of.h;

public final class AdBannerDialog extends BaseCustomDialogFragment {
    public static final a g = new a(null);
    private AdBannerViewPager b;
    private ImageView c;
    private ImageView d;
    private boolean e;
    private List f;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final AdBannerDialog a(ArrayList arrayList) {
            r.h(arrayList, "list");
            AdBannerDialog adBannerDialog = new AdBannerDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("KEY_LIST", arrayList);
            adBannerDialog.setArguments(bundle);
            return adBannerDialog;
        }

        private a() {
        }
    }

    public static final void R5(AdBannerDialog adBannerDialog, View view) {
        adBannerDialog.dismiss();
    }

    public static final void S5(AdBannerDialog adBannerDialog, View view) {
        adBannerDialog.e = !adBannerDialog.e;
        ImageView imageView = adBannerDialog.d;
        if (imageView == null) {
            r.z("btnHide");
            imageView = null;
        }
        h.y(imageView, Integer.valueOf(adBannerDialog.e ? R.mipmap.icon_ad_check : R.mipmap.icon_ad_no_check));
    }

    protected void E5(Bundle bundle) {
        if (bundle != null) {
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("KEY_LIST");
            this.f = parcelableArrayList;
            if (parcelableArrayList == null) {
                dismiss();
                q qVar = q.a;
            }
        }
    }

    protected void G5(View view) {
        View view2;
        r.h(view, "view");
        this.b = view.findViewById(R.id.banner_view);
        this.c = view.findViewById(R.id.btn_close);
        this.d = view.findViewById(R.id.btn_hide_state);
        View view3 = this.b;
        View view4 = null;
        if (view3 == null) {
            r.z("bannerView");
            view2 = null;
        } else {
            view2 = view3;
        }
        View view5 = this.b;
        if (view5 == null) {
            r.z("bannerView");
        } else {
            view4 = view5;
        }
        RelativeLayout relativeLayoutFindViewById = view4.findViewById(R.id.bvp_layout_indicator);
        RelativeLayout.LayoutParams layoutParams = relativeLayoutFindViewById.getLayoutParams();
        r.f(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = layoutParams;
        layoutParams2.bottomMargin = c0.a(10.0f);
        relativeLayoutFindViewById.setLayoutParams(layoutParams2);
        view2.R(f.a(view2.getContext(), 256.0f), f.a(view2.getContext(), 283.0f));
        Lifecycle lifecycle = getLifecycle();
        r.g(lifecycle, "<get-lifecycle>(...)");
        AdBannerViewPager.T(view2, lifecycle, this.f, false, 4, null);
    }

    protected int J5() {
        return R.layout.dialog_layout_main_banner;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        View view = this.c;
        View view2 = null;
        if (view == null) {
            r.z("btnClose");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: ta.a
            public final void onClick(View view3) {
                AdBannerDialog.R5(this.a, view3);
            }
        });
        View view3 = this.d;
        if (view3 == null) {
            r.z("btnHide");
        } else {
            view2 = view3;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: ta.b
            public final void onClick(View view4) {
                AdBannerDialog.S5(this.a, view4);
            }
        });
    }

    protected boolean M5() {
        return true;
    }

    protected void O5(Window window) {
        WindowManager.LayoutParams attributes;
        super.O5(window);
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.dimAmount = 0.5f;
    }

    protected void initiate() {
    }

    public void onDetach() {
        super.onDetach();
        if (this.e) {
            DemoCache.saveCheckAdBanner(String.valueOf(CoreManager.getCore(IAuthCore.class).getCurrentUid()));
        }
    }
}