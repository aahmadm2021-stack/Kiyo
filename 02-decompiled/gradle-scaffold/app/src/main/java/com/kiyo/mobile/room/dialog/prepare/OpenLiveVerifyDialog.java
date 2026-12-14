package com.kiyo.mobile.room.dialog.prepare;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.blankj.utilcode.util.ToastUtils;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.dialog.prepare.OpenLiveVerifyDialog;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.DialogOpenLiveVerifyBinding;
import com.tongdaxing.erban.libcommon.ext.r;
import com.tongdaxing.erban.libcommon.widget.image.RtlImageView;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import kotlin.q;
import kotlin.reflect.j;
import vh.l;

public final class OpenLiveVerifyDialog extends BaseCustomDialogFragment {
    private final b b = new b(DialogOpenLiveVerifyBinding.class, this, (l) null, 4, (k) null);
    private int c = -1;
    private int d = -1;
    static final /* synthetic */ j[] f = {u.i(new PropertyReference1Impl(OpenLiveVerifyDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogOpenLiveVerifyBinding;", 0))};
    public static final a e = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final OpenLiveVerifyDialog a(int i, int i2) {
            OpenLiveVerifyDialog openLiveVerifyDialog = new OpenLiveVerifyDialog();
            Bundle bundle = new Bundle();
            bundle.putInt("STATUS_REAL_NAME", i);
            bundle.putInt("STATUS_LABOR_UNION", i2);
            openLiveVerifyDialog.setArguments(bundle);
            return openLiveVerifyDialog;
        }

        private a() {
        }
    }

    private final DialogOpenLiveVerifyBinding c6() {
        return (DialogOpenLiveVerifyBinding) this.b.g(this, f[0]);
    }

    public static final void d6(OpenLiveVerifyDialog openLiveVerifyDialog, View view) {
        openLiveVerifyDialog.dismiss();
    }

    public static final q e6(final OpenLiveVerifyDialog openLiveVerifyDialog, r rVar) {
        kotlin.jvm.internal.r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: m9.i
            public final Object invoke(Object obj) {
                return OpenLiveVerifyDialog.f6(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q f6(OpenLiveVerifyDialog openLiveVerifyDialog, View view) {
        openLiveVerifyDialog.a6();
        return q.a;
    }

    public static final q g6(final OpenLiveVerifyDialog openLiveVerifyDialog, r rVar) {
        kotlin.jvm.internal.r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: m9.b
            public final Object invoke(Object obj) {
                return OpenLiveVerifyDialog.h6(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q h6(OpenLiveVerifyDialog openLiveVerifyDialog, View view) {
        openLiveVerifyDialog.b6();
        return q.a;
    }

    public static final q i6(final OpenLiveVerifyDialog openLiveVerifyDialog, r rVar) {
        kotlin.jvm.internal.r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: m9.k
            public final Object invoke(Object obj) {
                return OpenLiveVerifyDialog.j6(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q j6(OpenLiveVerifyDialog openLiveVerifyDialog, View view) {
        openLiveVerifyDialog.b6();
        return q.a;
    }

    public static final q k6(r rVar) {
        kotlin.jvm.internal.r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: m9.j
            public final Object invoke(Object obj) {
                return OpenLiveVerifyDialog.l6((View) obj);
            }
        });
        return q.a;
    }

    public static final q l6(View view) {
        ToastUtils.u(R.string.open_live_verify_reject_hint);
        return q.a;
    }

    public static final q m6(final OpenLiveVerifyDialog openLiveVerifyDialog, r rVar) {
        kotlin.jvm.internal.r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: m9.h
            public final Object invoke(Object obj) {
                return OpenLiveVerifyDialog.n6(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q n6(OpenLiveVerifyDialog openLiveVerifyDialog, View view) {
        openLiveVerifyDialog.a6();
        return q.a;
    }

    protected void E5(Bundle bundle) {
        if (bundle != null) {
            this.c = bundle.getInt("STATUS_REAL_NAME", -1);
            this.d = bundle.getInt("STATUS_LABOR_UNION", -1);
        }
    }

    protected int J5() {
        return R.layout.dialog_open_live_verify;
    }

    protected int K5() {
        return 80;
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
        attributes.dimAmount = 0.0f;
    }

    public final void a6() {
        FirebaseStatisticManager.onFirebaseEvent("live_apply_join_guild");
        CommonWebViewActivity.a aVar = CommonWebViewActivity.C;
        Context context = ((BaseCustomDialogFragment) this).a;
        kotlin.jvm.internal.r.g(context, "mContext");
        aVar.b(context, BaseUrl.getAgencyListUrl());
        dismiss();
    }

    public final void b6() {
        int i = this.c;
        FirebaseStatisticManager.onFirebaseEvent((i == -1 || i == 3) ? "live_apply_real_name_not_verified" : "live_apply_real_name_rejected");
        CommonWebViewActivity.a aVar = CommonWebViewActivity.C;
        Context context = ((BaseCustomDialogFragment) this).a;
        kotlin.jvm.internal.r.g(context, "mContext");
        aVar.b(context, BaseUrl.getRealNameUrl());
        dismiss();
    }

    protected void initiate() {
        c6().blankClose.setOnClickListener(new View.OnClickListener() { // from class: m9.a
            public final void onClick(View view) {
                OpenLiveVerifyDialog.d6(this.a, view);
            }
        });
        int i = this.c;
        if (i == -1 || i == 2 || i == 3) {
            com.tongdaxing.erban.libcommon.ext.b.k(c6().tvRealNameStatus, new l() { // from class: m9.c
                public final Object invoke(Object obj) {
                    return OpenLiveVerifyDialog.g6(this.a, (r) obj);
                }
            });
            com.tongdaxing.erban.libcommon.ext.b.k(c6().ivRealNameNext, new l() { // from class: m9.d
                public final Object invoke(Object obj) {
                    return OpenLiveVerifyDialog.i6(this.a, (r) obj);
                }
            });
        } else if (i == -2) {
            com.tongdaxing.erban.libcommon.ext.b.k(c6().tvRealNameStatus, new l() { // from class: m9.e
                public final Object invoke(Object obj) {
                    return OpenLiveVerifyDialog.k6((r) obj);
                }
            });
        }
        int i2 = this.d;
        if (i2 == -1 || i2 == 2) {
            com.tongdaxing.erban.libcommon.ext.b.k(c6().tvAgencyStatus, new l() { // from class: m9.f
                public final Object invoke(Object obj) {
                    return OpenLiveVerifyDialog.m6(this.a, (r) obj);
                }
            });
            com.tongdaxing.erban.libcommon.ext.b.k(c6().ivAgencyNext, new l() { // from class: m9.g
                public final Object invoke(Object obj) {
                    return OpenLiveVerifyDialog.e6(this.a, (r) obj);
                }
            });
        }
        TextView textView = c6().tvRealNameStatus;
        kotlin.jvm.internal.r.g(textView, "tvRealNameStatus");
        o6(textView, this.c);
        TextView textView2 = c6().tvAgencyStatus;
        kotlin.jvm.internal.r.g(textView2, "tvAgencyStatus");
        o6(textView2, this.d);
        RtlImageView rtlImageView = c6().ivRealNameNext;
        int i3 = this.c;
        boolean z = true;
        com.tongdaxing.erban.libcommon.ext.b.m(rtlImageView, i3 == -1 || i3 == 2 || i3 == 3);
        RtlImageView rtlImageView2 = c6().ivAgencyNext;
        int i4 = this.d;
        if (i4 != -1 && i4 != 2) {
            z = false;
        }
        com.tongdaxing.erban.libcommon.ext.b.m(rtlImageView2, z);
    }

    public final void o6(TextView textView, int i) {
        kotlin.jvm.internal.r.h(textView, "<this>");
        if (i != -2) {
            if (i != -1) {
                if (i == 0) {
                    textView.setText(getString(R.string.open_live_verify_status2));
                    textView.setTextColor(((BaseCustomDialogFragment) this).a.getResources().getColor(R.color.color_FFEFA83C));
                    return;
                } else if (i == 1) {
                    textView.setText(getString(R.string.open_live_verify_status4));
                    textView.setTextColor(((BaseCustomDialogFragment) this).a.getResources().getColor(R.color.color_FF2EC80C));
                    return;
                } else if (i != 2) {
                    if (i != 3) {
                        return;
                    }
                }
            }
            textView.setText(getString(R.string.open_live_verify_status3));
            textView.setTextColor(((BaseCustomDialogFragment) this).a.getResources().getColor(R.color.color_666666));
            return;
        }
        textView.setText(getString(R.string.open_live_verify_status1));
        textView.setTextColor(((BaseCustomDialogFragment) this).a.getResources().getColor(R.color.color_666666));
    }

    public void onDestroyView() {
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }
}