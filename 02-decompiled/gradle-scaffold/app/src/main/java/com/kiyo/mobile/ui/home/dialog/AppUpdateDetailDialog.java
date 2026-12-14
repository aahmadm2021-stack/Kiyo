package com.kiyo.mobile.ui.home.dialog;

import com.kiyo.mobile.R;

import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.erban.databinding.DialogLayoutAppUpdateDetailBinding;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.bean.user.CheckUpdataBean;
import com.tongdaxing.xchat_core.user.VersionsCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import ta.c;
import ta.d;
import ta.e;
import vh.l;

public final class AppUpdateDetailDialog extends BaseCustomDialogFragment {

    private CheckUpdataBean f٤٧٣٤b;

    private final v f٤٧٣٥c = new v();

    private final b f٤٧٣٦d = new b(DialogLayoutAppUpdateDetailBinding.class, this, (l) null, 4, (k) null);

    static final /* synthetic */ j[] f٤٧٣٣f = {u.f(new MutablePropertyReference1Impl(AppUpdateDetailDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/ui/home/dialog/AppUpdateDetailDialogDelegate;", 0)), u.i(new PropertyReference1Impl(AppUpdateDetailDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogLayoutAppUpdateDetailBinding;", 0))};
    public static final a e = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final AppUpdateDetailDialog a(CheckUpdataBean checkUpdataBean) throws IllegalStateException {
            String updateVersion;
            if (checkUpdataBean == null || checkUpdataBean.isDeletedVersion() || (updateVersion = checkUpdataBean.getUpdateVersion()) == null || updateVersion.length() == 0) {
                return null;
            }
            AppUpdateDetailDialog appUpdateDetailDialog = new AppUpdateDetailDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("UPDATE_INFO", checkUpdataBean);
            appUpdateDetailDialog.setArguments(bundle);
            if (!checkUpdataBean.isForeUpdate()) {
                Object objA = tf.b.a("updataDialogDissTime", 0L);
                r.f(objA, "null cannot be cast to non-null type kotlin.Long");
                if (System.currentTimeMillis() - ((Long) objA).longValue() < 86400000) {
                    return null;
                }
            }
            return appUpdateDetailDialog;
        }

        private a() {
        }
    }

    private final DialogLayoutAppUpdateDetailBinding R5() {
        return this.f٤٧٣٦d.g(this, f٤٧٣٣f[1]);
    }

    public static final void T5(AppUpdateDetailDialog appUpdateDetailDialog, View view) {
        CheckUpdataBean checkUpdataBean = appUpdateDetailDialog.f٤٧٣٤b;
        CheckUpdataBean checkUpdataBean2 = null;
        if (checkUpdataBean == null) {
            r.z("checkUpdataBean");
            checkUpdataBean = null;
        }
        if (checkUpdataBean.isForeUpdate()) {
            CoreManager.getCore(VersionsCore.class).cleanHasCheckVersion();
        }
        e eVarS5 = appUpdateDetailDialog.S5();
        if (eVarS5 != null) {
            CheckUpdataBean checkUpdataBean3 = appUpdateDetailDialog.f٤٧٣٤b;
            if (checkUpdataBean3 == null) {
                r.z("checkUpdataBean");
            } else {
                checkUpdataBean2 = checkUpdataBean3;
            }
            String downloadUrl = checkUpdataBean2.getDownloadUrl();
            if (downloadUrl == null) {
                downloadUrl = "https://www.baidu.com/";
            }
            eVarS5.j(downloadUrl);
        }
    }

    public static final void U5(AppUpdateDetailDialog appUpdateDetailDialog, View view) {
        appUpdateDetailDialog.dismiss();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseCustomDialogFragment
    protected void E5(Bundle bundle) {
        CheckUpdataBean checkUpdataBean;
        if (bundle == null || (checkUpdataBean = (CheckUpdataBean) bundle.getParcelable("UPDATE_INFO")) == null) {
            checkUpdataBean = new CheckUpdataBean();
        }
        this.f٤٧٣٤b = checkUpdataBean;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseCustomDialogFragment
    protected int J5() {
        return R.layout.dialog_layout_app_update_detail;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseCustomDialogFragment
    protected boolean M5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseCustomDialogFragment
    protected void O5(Window window) {
        if (window != null) {
            window.setLayout(-2, -2);
            window.setDimAmount(0.5f);
        }
    }

    public final e S5() {
        return (e) this.f٤٧٣٥c.a(this, f٤٧٣٣f[0]);
    }

    public final void V5(e eVar) {
        this.f٤٧٣٥c.b(this, f٤٧٣٣f[0], eVar);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseCustomDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        CheckUpdataBean checkUpdataBean = this.f٤٧٣٤b;
        if (checkUpdataBean == null) {
            r.z("checkUpdataBean");
            checkUpdataBean = null;
        }
        if (checkUpdataBean.isForeUpdate()) {
            e eVarS5 = S5();
            if (eVarS5 != null) {
                eVarS5.V();
            }
        } else {
            tf.b.b("updataDialogDissTime", Long.valueOf(System.currentTimeMillis()));
        }
        super.dismiss();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseCustomDialogFragment
    protected void initiate() {
        String versionDesc;
        setCancelable(false);
        TextView textView = R5().tvVersion;
        CheckUpdataBean checkUpdataBean = this.f٤٧٣٤b;
        CheckUpdataBean checkUpdataBean2 = null;
        if (checkUpdataBean == null) {
            r.z("checkUpdataBean");
            checkUpdataBean = null;
        }
        textView.setText(checkUpdataBean.getUpdateVersion());
        TextView textView2 = R5().tvUpdateContent;
        CheckUpdataBean checkUpdataBean3 = this.f٤٧٣٤b;
        if (checkUpdataBean3 == null) {
            r.z("checkUpdataBean");
            checkUpdataBean3 = null;
        }
        String updateVersionDesc = checkUpdataBean3.getUpdateVersionDesc();
        if (updateVersionDesc == null || updateVersionDesc.length() == 0) {
            CheckUpdataBean checkUpdataBean4 = this.f٤٧٣٤b;
            if (checkUpdataBean4 == null) {
                r.z("checkUpdataBean");
                checkUpdataBean4 = null;
            }
            versionDesc = checkUpdataBean4.getVersionDesc();
        } else {
            CheckUpdataBean checkUpdataBean5 = this.f٤٧٣٤b;
            if (checkUpdataBean5 == null) {
                r.z("checkUpdataBean");
                checkUpdataBean5 = null;
            }
            versionDesc = checkUpdataBean5.getUpdateVersionDesc();
        }
        textView2.setText(versionDesc);
        R5().tvUpdateContent.setMovementMethod(ScrollingMovementMethod.getInstance());
        R5().tvUpdate.setOnClickListener(new c(this));
        CheckUpdataBean checkUpdataBean6 = this.f٤٧٣٤b;
        if (checkUpdataBean6 == null) {
            r.z("checkUpdataBean");
        } else {
            checkUpdataBean2 = checkUpdataBean6;
        }
        if (checkUpdataBean2.isForeUpdate()) {
            com.tongdaxing.erban.libcommon.ext.b.h(R5().tvReminder);
        }
        R5().tvReminder.setOnClickListener(new d(this));
    }
}