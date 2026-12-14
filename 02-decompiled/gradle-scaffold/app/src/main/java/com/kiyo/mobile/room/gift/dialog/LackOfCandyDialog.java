package com.kiyo.mobile.room.gift.dialog;

import com.kiyo.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.base.fragment.BaseTransparentDialogFragment;
import com.kiyo.mobile.room.gift.dialog.LackOfCandyDialog;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.tongdaxing.erban.databinding.DialogLackOfCandyBinding;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import vh.l;

public final class LackOfCandyDialog extends BaseTransparentDialogFragment {
    private final b b = new b(DialogLackOfCandyBinding.class, this, (l) null, 4, (k) null);
    static final /* synthetic */ j[] d = {u.i(new PropertyReference1Impl(LackOfCandyDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogLackOfCandyBinding;", 0))};
    public static final a c = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final LackOfCandyDialog a() {
            return new LackOfCandyDialog();
        }

        private a() {
        }
    }

    private final DialogLackOfCandyBinding M5() {
        return (DialogLackOfCandyBinding) this.b.g(this, d[0]);
    }

    public static final LackOfCandyDialog N5() {
        return c.a();
    }

    public static final void O5(LackOfCandyDialog lackOfCandyDialog, View view) {
        CommonWebViewActivity.a aVar = CommonWebViewActivity.C;
        Context contextRequireContext = lackOfCandyDialog.requireContext();
        r.g(contextRequireContext, "requireContext(...)");
        aVar.b(contextRequireContext, BaseUrl.getMissionCenterUrl());
        lackOfCandyDialog.dismiss();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseTransparentDialogFragment
    protected int I5() {
        return R.layout.dialog_lack_of_candy;
    }

    public void onViewCreated(View view, Bundle bundle) {
        r.h(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        M5().tvMission.setOnClickListener(new View.OnClickListener() { // from class: z9.a
            public final void onClick(View view2) {
                LackOfCandyDialog.O5(this.a, view2);
            }
        });
    }
}