package com.kiyo.mobile.ui.home.dialog;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.erban.databinding.DialogLayoutAppUpdateDetailBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.user.CheckUpdataBean;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.reflect.l;
import m9.b;

// Source file: SourceFile
public final class AppUpdateDetailDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.ui.home.dialog.AppUpdateDetailDialog$a e;
    static final kotlin.reflect.j[] f;
    private com.tongdaxing.xchat_core.bean.user.CheckUpdataBean b;
    private final com.tongdaxing.erban.libcommon.ext.n c;
    private final com.hi.dhl.binding.databind.b d;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(AppUpdateDetailDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/ui/home/dialog/AppUpdateDetailDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][2][0] = v1;
        PropertyReference1Impl v1 = new PropertyReference1Impl(AppUpdateDetailDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogLayoutAppUpdateDetailBinding;", 0);
        l v1 = w.h(v1);
        new j[][2][1] = v1;
        AppUpdateDetailDialog.f = new j[][2];
        AppUpdateDetailDialog$a v0 = new AppUpdateDetailDialog$a(0);
        AppUpdateDetailDialog.e = v0;
    }

    public AppUpdateDetailDialog() {
        super();
        n v0 = new n();
        this.c = v0;
        new b().<init>(DialogLayoutAppUpdateDetailBinding.class, this, 0, 4, 0);
        this.d = new b();
    }

    public static void a4(com.kiyo.mobile.ui.home.dialog.AppUpdateDetailDialog p0, android.view.View p1) {
        AppUpdateDetailDialog.f4(p0, p1);
    }

    public static void b4(com.kiyo.mobile.ui.home.dialog.AppUpdateDetailDialog p0, android.view.View p1) {
        AppUpdateDetailDialog.e4(p0, p1);
    }

    private final com.tongdaxing.erban.databinding.DialogLayoutAppUpdateDetailBinding c4() {
        ViewDataBinding v0 = this.d.f(this, AppUpdateDetailDialog.f[1]);
        return ((DialogLayoutAppUpdateDetailBinding) v0);
    }

    private static final void e4(com.kiyo.mobile.ui.home.dialog.AppUpdateDetailDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        c p1 = p0.d4();
        if (p1 != 0) {
            if (p0.b == 0) {
                t.x("checkUpdataBean");
            }
            String p0 = 0.getDownloadUrl();
            if (p0 == 0) {
            }
            p1.A("https://www.baidu.com/");
        }
    }

    private static final void f4(com.kiyo.mobile.ui.home.dialog.AppUpdateDetailDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
    }

    protected void P3(android.os.Bundle p0) {
        if (p0 != 0) {
            Parcelable p0 = p0.getParcelable("UPDATE_INFO");
        } else {
        }
        if (0 == 0) {
            CheckUpdataBean p0 = new CheckUpdataBean();
        }
        this.b = p0;
    }

    protected int U3() {
        return R.layout.dialog_layout_app_update_detail;
    }

    protected boolean X3() {
        return 0;
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            p0.setLayout(-1, -2);
            p0.setDimAmount(1056964608);
        }
    }

    public final com.kiyo.mobile.ui.home.dialog.c d4() {
        Object v0 = this.c.a(this, AppUpdateDetailDialog.f[0]);
        return ((c) v0);
    }

    public void dismiss() {
        if (this.b == 0) {
            t.x("checkUpdataBean");
        }
        boolean v0 = 0.isForeUpdate();
        if (v0 != 0) {
            c v0 = this.d4();
            if (v0 != 0) {
                v0.u();
                long v0 = System.currentTimeMillis();
                Long v0 = Long.valueOf(v0, v1);
                b.b("updataDialogDissTime", v0);
            }
            this.dismiss();
        }
    }

    public final void g4(com.kiyo.mobile.ui.home.dialog.c p0) {
        this.c.b(this, AppUpdateDetailDialog.f[0], p0);
    }

    protected void initiate() {
        this.setCancelable(0);
        DialogLayoutAppUpdateDetailBinding v1 = this.c4();
        if (this.b == 0) {
            t.x("checkUpdataBean");
        }
        String v2 = 0.getUpdateVersion();
        v1.tvVersion.setText(v2);
        DialogLayoutAppUpdateDetailBinding v1 = this.c4();
        if (this.b == 0) {
            t.x("checkUpdataBean");
        }
        String v2 = 0.getUpdateVersionDesc();
        if (v2 != 0) {
            int v2 = v2.length();
            if (v2 == 0) {
            }
            if (1 != 0) {
                if (this.b == 0) {
                    t.x("checkUpdataBean");
                }
                String v0 = 0.getVersionDesc();
            } else {
                if (this.b == 0) {
                    t.x("checkUpdataBean");
                }
                String v0 = 0.getUpdateVersionDesc();
            }
            v1.tvUpdateContent.setText(v0);
            DialogLayoutAppUpdateDetailBinding v0 = this.c4();
            a v1 = new a(this);
            v0.tvUpdate.setOnClickListener(v1);
            if (this.b == 0) {
                t.x("checkUpdataBean");
            } else {
            }
            boolean v0 = this.b.isForeUpdate();
            if (v0 != 0) {
                DialogLayoutAppUpdateDetailBinding v0 = this.c4();
                c.i(v0.tvReminder);
            }
            DialogLayoutAppUpdateDetailBinding v0 = this.c4();
            b v1 = new b(this);
            v0.tvReminder.setOnClickListener(v1);
        }
    }

    // === Inner / Anonymous Class: AppUpdateDetailDialog$a ===
    // Source file: SourceFile
    public final class AppUpdateDetailDialog$a {
        private AppUpdateDetailDialog$a() {
            super();
        }

        public AppUpdateDetailDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.home.dialog.AppUpdateDetailDialog a(com.tongdaxing.xchat_core.bean.user.CheckUpdataBean p0) {
            if (p0 == 0) {
                return 0;
            }
            String v1 = p0.getUpdateVersion();
            if (v1 != 0) {
                int v1 = v1.length();
                if (v1 == 0) {
                } else {
                } else {
                }
                if (1 != 0) {
                    return 0;
                }
                Long v1 = Long.valueOf(0, v2);
                Object v1 = b.a("updataDialogDissTime", v1);
                t.d(v1, "null cannot be cast to non-null type kotlin.Long");
                long v1 = ((Long) v1).longValue();
                long v3 = System.currentTimeMillis();
                if (Double.compare((v3 - v1), 86400000) < 0) {
                    boolean v1 = p0.isForeUpdate();
                    if (v1 == 0) {
                        return 0;
                    }
                }
                AppUpdateDetailDialog v0 = new AppUpdateDetailDialog();
                Bundle v1 = new Bundle();
                v1.putParcelable("UPDATE_INFO", p0);
                v0.setArguments(v1);
                return v0;
            }
        }

    }
}
