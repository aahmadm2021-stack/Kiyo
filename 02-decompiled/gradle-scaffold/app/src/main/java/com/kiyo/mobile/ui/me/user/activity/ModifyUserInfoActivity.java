package com.kiyo.mobile.ui.me.user.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityModifyInfoBinding;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import kotlin.Result;
import kotlin.jvm.internal.r;

@lf.b(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Dual-Mode (Self/Owner vs Other-User/Visitor)
 * Detected Roles: Self vs Other User (Owner vs Visitor)
 */
public final class ModifyUserInfoActivity extends BaseMvpActivity<rb.b, MinePresenter> implements rb.b {
    public static final a b = new a(null);
    private ActivityModifyInfoBinding a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final void a(AppCompatActivity appCompatActivity, int i) {
            r.h(appCompatActivity, "context");
            appCompatActivity.startActivityForResult(new Intent(appCompatActivity, ModifyUserInfoActivity.class), i);
        }

        private a() {
        }
    }

    private final void initiate() {
        UserInfo currentUserInfo = getMvpPresenter().getCurrentUserInfo();
        ActivityModifyInfoBinding activityModifyInfoBinding = this.a;
        ActivityModifyInfoBinding activityModifyInfoBinding2 = null;
        if (activityModifyInfoBinding == null) {
            r.z("_binding");
            activityModifyInfoBinding = null;
        }
        activityModifyInfoBinding.toolbar.setTitle(R.string.signature);
        ActivityModifyInfoBinding activityModifyInfoBinding3 = this.a;
        if (activityModifyInfoBinding3 == null) {
            r.z("_binding");
            activityModifyInfoBinding3 = null;
        }
        activityModifyInfoBinding3.etContent.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(60)});
        String userDesc = currentUserInfo != null ? currentUserInfo.getUserDesc() : null;
        if (userDesc == null || userDesc.length() == 0) {
            return;
        }
        ActivityModifyInfoBinding activityModifyInfoBinding4 = this.a;
        if (activityModifyInfoBinding4 == null) {
            r.z("_binding");
            activityModifyInfoBinding4 = null;
        }
        activityModifyInfoBinding4.etContent.setText(userDesc);
        try {
            Result.a aVar = Result.Companion;
            ActivityModifyInfoBinding activityModifyInfoBinding5 = this.a;
            if (activityModifyInfoBinding5 == null) {
                r.z("_binding");
            } else {
                activityModifyInfoBinding2 = activityModifyInfoBinding5;
            }
            activityModifyInfoBinding2.etContent.setSelection(userDesc.length());
            Result.constructor-impl(kotlin.q.a);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            Result.constructor-impl(kotlin.k.a(th));
        }
    }

    public static final void k1(ModifyUserInfoActivity modifyUserInfoActivity, View view) {
        modifyUserInfoActivity.l1();
    }

    private final void l1() {
        ActivityModifyInfoBinding activityModifyInfoBinding = this.a;
        ActivityModifyInfoBinding activityModifyInfoBinding2 = null;
        if (activityModifyInfoBinding == null) {
            r.z("_binding");
            activityModifyInfoBinding = null;
        }
        String strValueOf = String.valueOf(activityModifyInfoBinding.etContent.getText());
        if ((strValueOf.length() > 0 ? strValueOf : null) != null) {
            Intent intent = new Intent();
            intent.putExtra("content", strValueOf);
            setResult(-1, intent);
            finish();
            return;
        }
        ActivityModifyInfoBinding activityModifyInfoBinding3 = this.a;
        if (activityModifyInfoBinding3 == null) {
            r.z("_binding");
        } else {
            activityModifyInfoBinding2 = activityModifyInfoBinding3;
        }
        Snackbar.make(activityModifyInfoBinding2.layoutCoordinator, getString(R.string.input_content_empty), -1).show();
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityModifyInfoBinding activityModifyInfoBindingInflate = ActivityModifyInfoBinding.inflate(getLayoutInflater());
        this.a = activityModifyInfoBindingInflate;
        setContentView(activityModifyInfoBindingInflate.getRoot());
        ActivityModifyInfoBinding activityModifyInfoBinding = this.a;
        ActivityModifyInfoBinding activityModifyInfoBinding2 = null;
        if (activityModifyInfoBinding == null) {
            r.z("_binding");
            activityModifyInfoBinding = null;
        }
        back(activityModifyInfoBinding.toolbar);
        ActivityModifyInfoBinding activityModifyInfoBinding3 = this.a;
        if (activityModifyInfoBinding3 == null) {
            r.z("_binding");
        } else {
            activityModifyInfoBinding2 = activityModifyInfoBinding3;
        }
        activityModifyInfoBinding2.toolbar.setOnRightBtnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.activity.p
            public final void onClick(View view) {
                ModifyUserInfoActivity.k1(this.a, view);
            }
        });
        initiate();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}