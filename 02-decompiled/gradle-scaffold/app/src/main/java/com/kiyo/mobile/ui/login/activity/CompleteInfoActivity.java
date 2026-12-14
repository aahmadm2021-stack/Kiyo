package com.kiyo.mobile.ui.login.activity;

import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.app.ComponentActivity;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.presenter.login.ILoginMvpView;
import com.kiyo.mobile.presenter.login.LoginPresenter;
import com.kiyo.mobile.ui.MainActivity;
import com.ruffian.library.widget.REditText;
import com.tongdaxing.erban.databinding.ActivityCompleteInfoBinding;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.user.IUserClient;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;

@lf.b(LoginPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: getCurrentUserId
 */
public final class CompleteInfoActivity extends BaseMvpActivity<ILoginMvpView, LoginPresenter> implements ILoginMvpView {
    public static final a c = new a(null);
    private int a = 1;
    private final kotlin.f b = kotlin.g.b(new c(this));

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b implements TextWatcher {
        public b() {
        }

        public void afterTextChanged(Editable editable) {
            CompleteInfoActivity.this.n1().dtvConfirm.setEnabled(!kotlin.text.q.k0(String.valueOf(CompleteInfoActivity.this.n1().edInput.getText())));
        }

        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public static final class c implements vh.a {
        final /* synthetic */ ComponentActivity a;

        public c(ComponentActivity componentActivity) {
            this.a = componentActivity;
        }

        public final g2.a invoke() throws NullPointerException {
            LayoutInflater layoutInflater = this.a.getLayoutInflater();
            kotlin.jvm.internal.r.g(layoutInflater, "getLayoutInflater(...)");
            Object objInvoke = ActivityCompleteInfoBinding.class.getMethod("inflate", new Class[]{LayoutInflater.class}).invoke((Object) null, new Object[]{layoutInflater});
            if (objInvoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.ActivityCompleteInfoBinding");
            }
            ActivityCompleteInfoBinding activityCompleteInfoBinding = (ActivityCompleteInfoBinding) objInvoke;
            this.a.setContentView(activityCompleteInfoBinding.getRoot());
            return activityCompleteInfoBinding;
        }
    }

    public final ActivityCompleteInfoBinding n1() {
        return (ActivityCompleteInfoBinding) this.b.getValue();
    }

    public static final void r1(CompleteInfoActivity completeInfoActivity, View view) {
        if (completeInfoActivity.a == 1) {
            return;
        }
        completeInfoActivity.y1(1);
    }

    public static final void s1(CompleteInfoActivity completeInfoActivity, View view) {
        if (completeInfoActivity.a == 2) {
            return;
        }
        completeInfoActivity.y1(2);
    }

    public static final void w1(CompleteInfoActivity completeInfoActivity, View view) {
        UserInfo userInfo = new UserInfo();
        userInfo.setNick(String.valueOf(completeInfoActivity.n1().edInput.getText()));
        userInfo.setGender(completeInfoActivity.a);
        userInfo.setUid(completeInfoActivity.getMvpPresenter().getCurrentUserId());
        userInfo.setNewRegister(true);
        CoreManager.getCore(IUserCore.class).requestUpdateUserInfo(userInfo);
    }

    private final void y1(int i) {
        this.a = i;
        if (i == 1) {
            n1().tvMale.setSelected(true);
            n1().tvMaleBg.setSelected(true);
            n1().tvFemale.setSelected(false);
            n1().tvFemaleBg.setSelected(false);
            return;
        }
        n1().tvFemale.setSelected(true);
        n1().tvFemaleBg.setSelected(true);
        n1().tvMale.setSelected(false);
        n1().tvMaleBg.setSelected(false);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UserInfo currentUserInfo = getMvpPresenter().getCurrentUserInfo();
        String userNick = currentUserInfo != null ? currentUserInfo.getUserNick() : null;
        if (userNick != null && !kotlin.text.q.k0(userNick)) {
            REditText rEditText = n1().edInput;
            UserInfo currentUserInfo2 = getMvpPresenter().getCurrentUserInfo();
            String userNick2 = currentUserInfo2 != null ? currentUserInfo2.getUserNick() : null;
            if (userNick2 == null) {
                userNick2 = "";
            }
            rEditText.setText(userNick2);
        }
        y1(this.a);
        n1().toolbar.setLeftImageVisibility(8);
        n1().tvMaleBg.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.n
            public final void onClick(View view) {
                CompleteInfoActivity.r1(this.a, view);
            }
        });
        n1().tvFemaleBg.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.o
            public final void onClick(View view) {
                CompleteInfoActivity.s1(this.a, view);
            }
        });
        n1().dtvConfirm.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.p
            public final void onClick(View view) {
                CompleteInfoActivity.w1(this.a, view);
            }
        });
        n1().edInput.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(30)});
        REditText rEditText2 = n1().edInput;
        kotlin.jvm.internal.r.g(rEditText2, "edInput");
        rEditText2.addTextChangedListener(new b());
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfoUpdate(UserInfo userInfo) {
        FirebaseStatisticManager.onFirebaseEvent(this.a == 1 ? "choose_gender_male" : "choose_gender_female");
        BranchTrackManager.completeRegistration(userInfo);
        MainActivity.j.b(this);
        dismissDialog();
        finish();
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfoUpdateError(String str) {
        dismissDialog();
        toast(str);
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}