package com.kiyo.mobile.ui.me.user.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.snackbar.Snackbar;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.tongdaxing.erban.databinding.ActivityModifyInfoBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import e9.b;
import f9.a;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.jvm.internal.t;
import kotlin.k;
import kotlin.v;
import q7.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lq7/c;Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;>;Lq7/c;
@b("Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;")
public final class ModifyUserInfoActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements q7.c {
    public static final com.kiyo.mobile.ui.me.user.activity.ModifyUserInfoActivity$a d;
    private final java.util.regex.Pattern a;
    private com.tongdaxing.erban.databinding.ActivityModifyInfoBinding b;
    private int c;

    static {
        ModifyUserInfoActivity$a v0 = new ModifyUserInfoActivity$a(0);
        ModifyUserInfoActivity.d = v0;
    }

    public ModifyUserInfoActivity() {
        super();
        Pattern v0 = Pattern.compile("|\t|\r|\n");
        this.a = v0;
        this.c = 3;
    }

    private final void initiate() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        UserInfo v0 = ((MinePresenter) v0).getCurrentUserInfo();
        if (this.c != 3) {
            if (this.c != 4) {
            } else {
                if (this.b == 0) {
                    t.x("_binding");
                }
                0.toolbar.setTitle(R.string.signature);
                if (this.b == 0) {
                    t.x("_binding");
                }
                InputFilter$LengthFilter v7 = new InputFilter$LengthFilter(60);
                new InputFilter$LengthFilter[][1][0] = v7;
                0.etContent.setFilters(((InputFilter[]) new InputFilter$LengthFilter[][1]));
                if (v0 != 0) {
                    String v0 = v0.getUserDesc();
                } else {
                }
                if (0 != 0) {
                    int v1 = 0.length();
                    if (v1 == 0) {
                    }
                    if (1 == 0) {
                        if (this.b == 0) {
                            t.x("_binding");
                        }
                        0.etContent.setText(0);
                        try {
                            if (this.b == 0) {
                                t.x("_binding");
                            } else {
                            }
                            int v0 = 0.length();
                            this.b.etContent.setSelection(v0);
                            Result.constructor-impl(v.a);
                        }
                        catch (Throwable e) {
                            Object v0 = k.a(e);
                            Result.constructor-impl(v0);
                            if (this.b == 0) {
                                t.x("_binding");
                            }
                            this.b.toolbar.setTitle(R.string.nick);
                            if (this.b == 0) {
                                t.x("_binding");
                            }
                            c.i(this.b.etContent);
                            if (this.b == 0) {
                                t.x("_binding");
                            }
                            c.n(this.b.etContentNick);
                            if (this.b == 0) {
                                t.x("_binding");
                            }
                            InputFilter$LengthFilter v7 = new InputFilter$LengthFilter(30);
                            new InputFilter$LengthFilter[][1][1] = v7;
                            this.b.etContentNick.setFilters(((InputFilter[]) new InputFilter$LengthFilter[][1]));
                            if (v0 != 0) {
                                String v0 = v0.getNick();
                            } else {
                            }
                            if (this.b != 0) {
                                int v1 = this.b.length();
                                if (v1 == 0) {
                                }
                                if (1 == 0) {
                                if (this.b == 0) {
                                t.x("_binding");
                                }
                                this.b.etContentNick.setText(this.b);
                                try {
                                if (this.b == 0) {
                                t.x("_binding");
                                } else {
                                }
                                int v0 = this.b.length();
                                this.b.etContentNick.setSelection(v0);
                                Result.constructor-impl(v.a);
                                }
                                catch (Throwable e) {
                                Object v0 = k.a(e);
                                Result.constructor-impl(v0);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static void l1(com.kiyo.mobile.ui.me.user.activity.ModifyUserInfoActivity p0, android.view.View p1) {
        ModifyUserInfoActivity.n1(p0, p1);
    }

    private static final void n1(com.kiyo.mobile.ui.me.user.activity.ModifyUserInfoActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.p1();
    }

    private final String o1(String p0) {
        Matcher p0 = this.a.matcher(p0);
        String p0 = p0.replaceAll("");
        t.e(p0, "replaceAll(...)");
        return p0;
    }

    private final void p1() {
        if (this.b == 0) {
            t.x("_binding");
        }
        Editable v0 = 0.etContent.getText();
        String v0 = String.valueOf(v0);
        if (this.b == 0) {
            t.x("_binding");
        }
        Editable v3 = 0.etContentNick.getText();
        String v3 = String.valueOf(v3);
        String v3 = this.o1(v3);
        int v4 = v0.length();
        if (v4 > 0) {
        } else {
        }
        if (0 != 0) {
            Intent v1 = new Intent();
            v1.putExtra("content", v0);
            this.setResult(-1, v1);
            this.finish();
        } else {
            int v0 = v3.length();
            if (v0 > 0) {
            } else {
            }
            if (0 != 0) {
                Intent v0 = new Intent();
                v0.putExtra("contentNick", v3);
                this.setResult(-1, v0);
                this.finish();
            } else {
                if (this.b == 0) {
                    t.x("content");
                } else {
                }
                String v1 = this.getString(R.string.input_content_empty);
                Snackbar v0 = Snackbar.make(this.b.layoutCoordinator, v1, -1);
                v0.show();
            }
        }
    }

    public void A1(com.tongdaxing.xchat_core.bean.couple.CoupleInfo p0, int p1) {
        b.i(this, p0, p1);
    }

    public void A2(com.tongdaxing.xchat_core.bean.user.LaborInfo p0) {
        b.q(this, p0);
    }

    public void B3(java.util.List p0) {
        b.n(this, p0);
    }

    public void C(java.util.List p0) {
        b.C(this, p0);
    }

    public void E3(com.tongdaxing.xchat_core.bean.user.WatchHistoryInfo p0, int p1) {
        b.B(this, p0, p1);
    }

    public void F2() {
        b.F(this);
    }

    public void G(String p0) {
        b.E(this, p0);
    }

    public void G1(java.util.List p0) {
        b.G(this, p0);
    }

    public void N0(java.util.List p0) {
        b.k(this, p0);
    }

    public void O2(int p0) {
        b.a(this, p0);
    }

    public void P2(java.util.List p0) {
        b.m(this, p0);
    }

    public void R(boolean p0) {
        b.z(this, p0);
    }

    public void R0(com.tongdaxing.xchat_core.bean.home.CountryInfo p0) {
        b.l(this, p0);
    }

    public void T1() {
        b.x(this);
    }

    public void T2(String p0) {
        b.b(this, p0);
    }

    public void U0() {
        b.c(this);
    }

    public void V0(long p0) {
        b.H(this, p0, p1);
    }

    public void X1(String p0) {
        b.d(this, p0);
    }

    public void c2(java.util.List p0) {
        b.w(this, p0);
    }

    public void g3(String p0) {
        b.f(this, p0);
    }

    public void h() {
        b.e(this);
    }

    public void j1(com.tongdaxing.xchat_core.bean.user.UserInfo p0, boolean p1) {
        b.I(this, p0, p1);
    }

    public void l(java.util.List p0) {
        b.t(this, p0);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        LayoutInflater p0 = this.getLayoutInflater();
        ActivityModifyInfoBinding p0 = ActivityModifyInfoBinding.inflate(p0);
        t.c(p0);
        this.b = p0;
        View p0 = p0.getRoot();
        this.setContentView(p0);
        Intent p0 = this.getIntent();
        int p0 = p0.getIntExtra("type", 3);
        this.c = p0;
        if (this.b == 0) {
            t.x("_binding");
        }
        this.back(0.toolbar);
        if (this.b == 0) {
            t.x("_binding");
        } else {
        }
        j v0 = new j(this);
        this.b.toolbar.setOnRightBtnClickListener(v0);
        this.initiate();
    }

    public void onFilterSmsSuccess(com.tongdaxing.xchat_core.auth.SmsFilterInfo p0) {
        b.j(this, p0);
    }

    public void q0(com.tongdaxing.xchat_core.bean.user.LaborUnionInfo p0) {
        b.r(this, p0);
    }

    public void q2(java.util.List p0) {
        b.o(this, p0);
    }

    public void r3(com.tongdaxing.xchat_core.bean.user.MedalDetailInfo p0) {
        b.s(this, p0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    public void t(java.util.List p0) {
        b.u(this, p0);
    }

    public void t0(java.util.List p0) {
        b.v(this, p0);
    }

    public void v1(java.util.List p0) {
        b.p(this, p0);
    }

    public void w0() {
        b.h(this);
    }

    public void x1() {
        b.A(this);
    }

    public void x3(boolean p0, boolean p1, boolean p2) {
        b.g(this, p0, p1, p2);
    }

    public void y(java.util.List p0) {
        b.D(this, p0);
    }

    public void y2(String p0) {
        b.y(this, p0);
    }

    // === Inner / Anonymous Class: ModifyUserInfoActivity$a ===
    // Source file: SourceFile
    public final class ModifyUserInfoActivity$a {
        private ModifyUserInfoActivity$a() {
            super();
        }

        public ModifyUserInfoActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(androidx.appcompat.app.AppCompatActivity p0, int p1) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, ModifyUserInfoActivity.class);
            v0.putExtra("type", p1);
            p0.startActivityForResult(v0, p1);
        }

    }
}
