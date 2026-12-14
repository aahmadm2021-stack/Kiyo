package com.kiyo.mobile.ui.me.setting.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityFeedbackBinding;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import lf.b;
import vh.l;

@b(MinePresenter.class)
public final class FeedbackActivity extends BaseMvpActivity<rb.b, MinePresenter> implements rb.b {
    private final com.hi.dhl.binding.databind.a a = new com.hi.dhl.binding.databind.a(this, R.layout.activity_feedback, (l) null, 4, (k) null);
    static final /* synthetic */ j[] c = {u.i(new PropertyReference1Impl(FeedbackActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityFeedbackBinding;", 0))};
    public static final a b = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            context.startActivity(new Intent(context, FeedbackActivity.class));
        }

        private a() {
        }
    }

    private final void l1() {
        String strValueOf = String.valueOf(m1().edtContent.getText());
        int length = strValueOf.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = r.j(strValueOf.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String string = strValueOf.subSequence(i, length + 1).toString();
        if (string.length() == 0) {
            toast(R.string.feedback_content_desc);
            return;
        }
        hideIME();
        getDialogManager().D();
        getMvpPresenter().A(string);
        getMvpPresenter().l0();
    }

    private final ActivityFeedbackBinding m1() {
        return (ActivityFeedbackBinding) this.a.i(this, c[0]);
    }

    public static final void n1(FeedbackActivity feedbackActivity, View view) {
        feedbackActivity.hideIME();
        feedbackActivity.finish();
    }

    public static final void r1(FeedbackActivity feedbackActivity, View view) {
        feedbackActivity.l1();
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m1().toolbar.setOnBackBtnListener(new View.OnClickListener() { // from class: hb.a
            public final void onClick(View view) {
                FeedbackActivity.n1(this.a, view);
            }
        });
        m1().btnCommit.setOnClickListener(new View.OnClickListener() { // from class: hb.b
            public final void onClick(View view) {
                FeedbackActivity.r1(this.a, view);
            }
        });
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}