package com.kiyo.mobile.ui.login.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.facebook.FacebookException;
import com.facebook.login.z;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.tasks.Task;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityBinderAccountBinding;
import com.tongdaxing.xchat_core.bean.user.BindAccountInfo;
import com.tongdaxing.xchat_framework.util.avd.InstallUtil;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.u;

@lf.b(MinePresenter.class)
public final class BinderAccountActivity extends BaseMvpActivity<rb.b, MinePresenter> implements rb.b {
    private final String a = "third_bind";
    private final com.hi.dhl.binding.databind.a b = new com.hi.dhl.binding.databind.a(this, R.layout.activity_binder_account, (vh.l) null, 4, (kotlin.jvm.internal.k) null);
    private BindAccountInfo c;
    static final /* synthetic */ kotlin.reflect.j[] e = {u.i(new PropertyReference1Impl(BinderAccountActivity.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/ActivityBinderAccountBinding;", 0))};
    public static final a d = new a(null);

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final void a(Context context) {
            kotlin.jvm.internal.r.h(context, "context");
            context.startActivity(new Intent(context, BinderAccountActivity.class));
        }

        private a() {
        }
    }

    public static final class b implements db.b {
        b() {
        }

        public void a(z zVar) {
            LogUtil.d(BinderAccountActivity.this.J1(), "FacebookLoginCallback --> onSuccess");
            BinderAccountActivity.this.getDialogManager().f();
            if ((zVar != null ? zVar.a() : null) == null) {
                return;
            }
            com.facebook.a aVarA = zVar.a();
            BinderAccountActivity.this.getMvpPresenter().q(aVarA.getToken(), aVarA.getUserId(), 2, 1);
        }

        public void onCancel() {
            LogUtil.d(BinderAccountActivity.this.J1(), "FacebookLoginCallback --> onCancel");
            BinderAccountActivity.this.getDialogManager().f();
        }

        public void onError(FacebookException facebookException) {
            LogUtil.d(BinderAccountActivity.this.J1(), "FacebookLoginCallback --> onError");
            LogUtil.i(BinderAccountActivity.this.J1(), "facebook login error, error msg : " + (facebookException == null ? " e == null" : facebookException.getMessage()));
            if (facebookException != null) {
                facebookException.printStackTrace();
            }
            BinderAccountActivity.this.getDialogManager().f();
            BinderAccountActivity binderAccountActivity = BinderAccountActivity.this;
            binderAccountActivity.toast("facebook  " + binderAccountActivity.getString(R.string.third_login_fail));
        }
    }

    public static final class c implements db.d {
        c() {
        }

        public void a(Task task) {
            LogUtil.d(BinderAccountActivity.this.J1(), "GoogleLoginCallback --> onSuccess");
            BinderAccountActivity.this.getDialogManager().f();
            if (task == null || task.getResult() == null) {
                return;
            }
            GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) task.getResult();
            BinderAccountActivity.this.getMvpPresenter().q(googleSignInAccount.getIdToken(), googleSignInAccount.getId(), 1, 1);
        }

        public void onError(Exception exc) {
            LogUtil.i(BinderAccountActivity.this.J1(), "google login error, error msg : " + (exc == null ? " e == null" : exc.getMessage()));
            if (exc != null) {
                exc.printStackTrace();
            }
            BinderAccountActivity.this.getDialogManager().f();
            BinderAccountActivity binderAccountActivity = BinderAccountActivity.this;
            binderAccountActivity.toast("google  " + binderAccountActivity.getString(R.string.third_login_fail));
        }
    }

    private final void B1() {
        BindAccountInfo bindAccountInfo = this.c;
        if (bindAccountInfo != null) {
            if (bindAccountInfo.isBindGoogle()) {
                k2(1);
            } else {
                w1(1);
            }
        }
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
    private final void C1() {
        BindAccountInfo bindAccountInfo = this.c;
        if (bindAccountInfo != null) {
            BinderPhoneActivity.l.c(this, bindAccountInfo.isBindPhone() ? 1 : 0, 1001);
        }
    }

    private final ActivityBinderAccountBinding H1() {
        return (ActivityBinderAccountBinding) this.b.i(this, e[0]);
    }

    private final void O1() {
        com.tongdaxing.erban.libcommon.ext.b.k(H1().btnPhone, new vh.l() { // from class: com.kiyo.mobile.ui.login.activity.a
            public final Object invoke(Object obj) {
                return BinderAccountActivity.Q1(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
        com.tongdaxing.erban.libcommon.ext.b.k(H1().btnGoogle, new vh.l() { // from class: com.kiyo.mobile.ui.login.activity.b
            public final Object invoke(Object obj) {
                return BinderAccountActivity.b2(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
        com.tongdaxing.erban.libcommon.ext.b.k(H1().btnFacebook, new vh.l() { // from class: com.kiyo.mobile.ui.login.activity.c
            public final Object invoke(Object obj) {
                return BinderAccountActivity.d2(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
    }

    public static final kotlin.q Q1(final BinderAccountActivity binderAccountActivity, com.tongdaxing.erban.libcommon.ext.r rVar) {
        kotlin.jvm.internal.r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new vh.l() { // from class: com.kiyo.mobile.ui.login.activity.d
            public final Object invoke(Object obj) {
                return BinderAccountActivity.Y1(this.a, (View) obj);
            }
        });
        return kotlin.q.a;
    }

    public static final kotlin.q Y1(BinderAccountActivity binderAccountActivity, View view) {
        binderAccountActivity.C1();
        return kotlin.q.a;
    }

    public static final kotlin.q b2(final BinderAccountActivity binderAccountActivity, com.tongdaxing.erban.libcommon.ext.r rVar) {
        kotlin.jvm.internal.r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new vh.l() { // from class: com.kiyo.mobile.ui.login.activity.e
            public final Object invoke(Object obj) {
                return BinderAccountActivity.c2(this.a, (View) obj);
            }
        });
        return kotlin.q.a;
    }

    public static final kotlin.q c2(BinderAccountActivity binderAccountActivity, View view) {
        binderAccountActivity.B1();
        return kotlin.q.a;
    }

    public static final kotlin.q d2(final BinderAccountActivity binderAccountActivity, com.tongdaxing.erban.libcommon.ext.r rVar) {
        kotlin.jvm.internal.r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new vh.l() { // from class: com.kiyo.mobile.ui.login.activity.f
            public final Object invoke(Object obj) {
                return BinderAccountActivity.e2(this.a, (View) obj);
            }
        });
        return kotlin.q.a;
    }

    public static final kotlin.q e2(BinderAccountActivity binderAccountActivity, View view) {
        binderAccountActivity.y1();
        return kotlin.q.a;
    }

    private final void h2() {
        db.a.d().f(new b());
        db.c.b().d(new c());
    }

    private final void initViews() {
        back(H1().toolbar);
        getMvpPresenter().U();
        h2();
    }

    private final void k2(final int i) {
        BindAccountInfo bindAccountInfo = this.c;
        if (bindAccountInfo != null) {
            if (!bindAccountInfo.isBindMoreThanOne()) {
                bindAccountInfo = null;
            }
            if (bindAccountInfo != null) {
                getDialogManager().y(getString(R.string.bind_account_apply_unbind_title), getString(R.string.bind_account_apply_unbind_tip), false, new vf.g.c() { // from class: com.kiyo.mobile.ui.login.activity.g
                    public final void a() {
                        BinderAccountActivity.l2(this.a, i);
                    }
                });
                return;
            }
        }
        getDialogManager().B(getString(R.string.bind_account_unbind_error_tip), false, (vf.g.d) null);
    }

    public static final void l2(BinderAccountActivity binderAccountActivity, int i) {
        binderAccountActivity.getMvpPresenter().q("", "", i, 0);
    }

    private final void w1(int i) {
        if (i == 1) {
            db.c.b().e(this);
            db.c.b().a(this);
        } else if (InstallUtil.isAppInstalled(this, "com.facebook.katana")) {
            db.a.d().c(this);
        } else {
            getDialogManager().f();
            toast(R.string.login_no_facebook);
        }
    }

    private final void y1() {
        BindAccountInfo bindAccountInfo = this.c;
        if (bindAccountInfo != null) {
            if (bindAccountInfo.isBindFaceBook()) {
                k2(2);
            } else {
                w1(2);
            }
        }
    }

    @Override // rb.b
    public void E1(String str) {
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                getDialogManager().B(str, false, (vf.g.d) null);
            }
        }
    }

    @Override // rb.b
    public void F3(BindAccountInfo bindAccountInfo) {
        this.c = bindAccountInfo;
        int i = R.string.un_bind;
        if (bindAccountInfo == null) {
            H1().tvPhone.setText(getString(R.string.un_bind));
            H1().tvGoogle.setText(getString(R.string.un_bind));
            H1().tvFacebook.setText(getString(R.string.un_bind));
        } else {
            H1().tvPhone.setText(bindAccountInfo.isBindPhone() ? bindAccountInfo.getPhone() : getString(R.string.un_bind));
            H1().tvGoogle.setText(getString(bindAccountInfo.isBindGoogle() ? R.string.bind_ed : R.string.un_bind));
            AppCompatTextView appCompatTextView = H1().tvFacebook;
            if (bindAccountInfo.isBindFaceBook()) {
                i = R.string.bind_ed;
            }
            appCompatTextView.setText(getString(i));
        }
    }

    public final String J1() {
        return this.a;
    }

    @Override // rb.b
    public void Z0(int i, int i2) {
        getMvpPresenter().U();
        if (i == 1) {
            db.c.b().e(this);
        }
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        db.a.d().e(i, i2, intent);
        db.c.b().c(i, i2, intent);
        if (i == 1001 && i2 == -1) {
            getMvpPresenter().U();
        }
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initViews();
        O1();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}