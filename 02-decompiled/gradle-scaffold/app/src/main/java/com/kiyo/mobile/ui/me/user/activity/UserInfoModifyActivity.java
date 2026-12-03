package com.kiyo.mobile.ui.me.user.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.os.Parcelable;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.a;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.juxiao.androidx.widget.AppToolBar;
import com.jzxiang.pickerview.TimePickerDialog;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.login.activity.SelectCountryActivity;
import com.kiyo.mobile.ui.me.user.widget.UserPhotoView;
import com.luck.picture.lib.entity.LocalMedia;
import com.tongdaxing.erban.databinding.ActivityUserInfoModifyBinding;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.bean.user.UserPhoto;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.photo.IPhotoCore;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import e9.b;
import f9.a;
import h9.h;
import io.realm.RealmList;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.z;
import kotlin.v;
import n9.a;
import q7.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lq7/c;Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;>;Lq7/c;Lcom/kiyo/mobile/ui/me/user/widget/f;Lk5/a;
@b("Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;")
public final class UserInfoModifyActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements q7.c, com.kiyo.mobile.ui.me.user.widget.f, k5.a {
    public static final com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity$a g;
    private long a;
    private com.tongdaxing.xchat_core.bean.user.UserInfo b;
    private int c;
    private boolean d;
    private com.tongdaxing.erban.databinding.ActivityUserInfoModifyBinding e;
    private final kotlin.f f;

    static {
        UserInfoModifyActivity$a v0 = new UserInfoModifyActivity$a(0);
        UserInfoModifyActivity.g = v0;
    }

    public UserInfoModifyActivity() {
        super();
        UserInfoModifyActivity$mDialogYearMonthDayBuild$2 v0 = new UserInfoModifyActivity$mDialogYearMonthDayBuild$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.f = v0;
    }

    private static final void B2(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.h2(1);
    }

    public static void C1(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0, android.view.View p1) {
        UserInfoModifyActivity.I2(p0, p1);
    }

    private static final void D2(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.a2();
    }

    public static void E1(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0) {
        UserInfoModifyActivity.k2(p0);
    }

    private static final void E2(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.a2();
    }

    public static void F1(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0) {
        UserInfoModifyActivity.W1(p0);
    }

    public static void H1(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0) {
        UserInfoModifyActivity.n2(p0);
    }

    public static void I1(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0, android.view.View p1) {
        UserInfoModifyActivity.E2(p0, p1);
    }

    private static final void I2(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.Y1();
    }

    private static final void J2(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.Y1();
    }

    public static final void K1(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0, int p1) {
        p0.c = p1;
    }

    public static final void L1(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0, boolean p1) {
        p0.d = p1;
    }

    private static final void L2(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.d2();
    }

    private final void M1() {
        if (this.e == 0) {
            t.x("_binding");
        }
        UserPhoto v0 = 0.rvPhotos.getSelectUserPhoto();
        if (v0 != 0) {
            i v1 = this.getDialogManager();
            String v2 = this.getString(R.string.confirm_to_delete_user_photo_tips);
            UserInfoModifyActivity$b v3 = new UserInfoModifyActivity$b(this, v0);
            v1.x(v2, 1, v3);
        }
    }

    private static final void M2(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.d2();
    }

    private final com.jzxiang.pickerview.TimePickerDialog$a N1() {
        Object v0 = this.f.getValue();
        t.e(v0, "getValue(...)");
        return ((TimePickerDialog$a) v0);
    }

    private final void O1() {
        TimePickerDialog$a v0 = this.N1();
        if (this.b != 0) {
            long v1 = this.b.getBirth();
        } else {
        }
        TimePickerDialog$a v0 = v0.d(0, v2);
        TimePickerDialog v0 = v0.a();
        FragmentManager v1 = this.getSupportFragmentManager();
        v0.show(v1, "year_month_day");
    }

    private final void P1() {
        this.c = 0;
        this.d = 0;
        if (this.e == 0) {
            t.x("_binding");
        }
        0.rvPhotos.f();
        String v0 = this.getString(R.string.picker_image_error);
        this.toast(v0);
    }

    private final void Q1() {
        ArrayList v0 = new ArrayList(2);
        int v2 = a.getColor(this, R.color.color_D8281F);
        String v3 = this.getString(R.string.delete_has_blank);
        m0 v4 = new m0(this);
        a v1 = new a(v2, v3, v4);
        v0.add(v1);
        String v2 = this.getString(R.string.replace_user_photo);
        n0 v3 = new n0(this);
        a v1 = new a(v2, v3);
        v0.add(v1);
        i v1 = this.getDialogManager();
        String v3 = this.getString(R.string.cancel);
        o0 v4 = new o0(this);
        a v2 = new a(v3, v4);
        v1.r(v0, v2, 0);
    }

    private static final void R2(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.f2();
    }

    private static final void U1(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0) {
        t.f(p0, "this$0");
        p0.M1();
    }

    private static final void V1(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0) {
        t.f(p0, "this$0");
        p0.c = 2;
        p0.h2(0);
    }

    private static final void W1(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0) {
        t.f(p0, "this$0");
        p0.c = 0;
        if (p0.e == 0) {
            t.x("_binding");
        }
        0.rvPhotos.f();
    }

    private final void Y1() {
        this.O1();
    }

    private final void Y2(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        if (p0 != 0) {
            if (this.e == 0) {
                t.x("_binding");
            }
            String v3 = p0.getNick();
            0.tvNick.setText(v3);
            if (this.e == 0) {
                t.x("_binding");
            }
            0.rvPhotos.setupUserPhotoView(p0);
            if (this.e == 0) {
                t.x("_binding");
            }
            String v3 = p0.getUserDesc();
            boolean v3 = StringUtils.isNotEmpty(v3);
            if (v3 != 0) {
                String v3 = p0.getUserDesc();
            } else {
                String v3 = this.getString(R.string.empty);
            }
            0.tvDesc.setText(v3);
            if (this.e == 0) {
                t.x("_binding");
            }
            int v3 = p0.getGender();
            if (v3 == 1) {
            } else {
            }
            String v3 = this.getString(R.string.female);
            0.tvSex.setText(v3);
            if (this.e == 0) {
                t.x("_binding");
            }
            CountryInfo v3 = p0.getCountryInfo();
            if (v3 != 0) {
                String v3 = v3.getCountryNameStr(this);
                if (v3 != 0) {
                } else {
                }
                0.tvCountry.setText("");
                if (this.e == 0) {
                    t.x("_binding");
                }
                long v6 = p0.getBirth();
                String v6 = TimeUtils.getDateTimeString(v6, v7, "yyyy-MM-dd");
                new Object[][1][0] = v6;
                Object[] v4 = Arrays.copyOf(new Object[][1], 1);
                String v3 = String.format(Locale.US, "%s", v4);
                t.e(v3, "format(locale, format, *args)");
                0.tvBirth.setText(v3);
                if (this.e == 0) {
                    t.x("_binding");
                }
                boolean v3 = p0.isNewRegister();
                if (v3 != 0) {
                } else {
                }
                int v3 = a.getColor(this, R.color.color_999999);
                0.tvSex.setTextColor(v3);
                if (this.e == 0) {
                    t.x("_binding");
                } else {
                }
                String v3 = p0.getAvatar();
                int v6 = p0.getGender();
                h.h(this.e.civAvatar, v3, 1, 0, v6, 4, 0);
            }
        }
    }

    private final void a2() {
        SelectCountryActivity.j.a(this);
    }

    public static final void a3(android.content.Context p0, long p1) {
        UserInfoModifyActivity.g.a(p0, p1, p2);
    }

    private final void d2() {
        ModifyUserInfoActivity.d.a(this, 3);
    }

    private final void f2() {
        ModifyUserInfoActivity.d.a(this, 4);
    }

    private final void h2(boolean p0) {
        this.d = p0;
        ArrayList p0 = new ArrayList(2);
        String v1 = this.getString(R.string.take_pic_upload);
        x0 v2 = new x0(this);
        a v0 = new a(v1, v2);
        p0.add(v0);
        String v1 = this.getString(R.string.local_album);
        k0 v2 = new k0(this);
        a v0 = new a(v1, v2);
        p0.add(v0);
        i v0 = this.getDialogManager();
        String v2 = this.getString(R.string.cancel);
        l0 v3 = new l0(this);
        a v1 = new a(v2, v3);
        v0.r(p0, v1, 0);
    }

    private final void initiate() {
        if (this.e == 0) {
            t.x("_binding");
        }
        TextView v1 = 0.toolbar.getTvTitle();
        TextPaint v1 = v1.getPaint();
        v1.setFakeBoldText(1);
        this.back(0.toolbar);
        this.Y2(this.b);
    }

    private static final void k2(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0) {
        t.f(p0, "this$0");
        IBaseCore v0 = CoreManager.getCore(IPhotoCore.class);
        if (((IPhotoCore) v0) != 0) {
            ((IPhotoCore) v0).pickFromCameraWithCrop(p0, 1, 1, p0.TAG);
        }
    }

    public static void l1(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0) {
        UserInfoModifyActivity.U1(p0);
    }

    private static final void l2(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0) {
        t.f(p0, "this$0");
        IBaseCore v0 = CoreManager.getCore(IPhotoCore.class);
        if (((IPhotoCore) v0) != 0) {
            ((IPhotoCore) v0).pickFromGalleryWithCrop(p0, 1, 1, p0.TAG);
        }
    }

    public static void n1(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0, android.view.View p1) {
        UserInfoModifyActivity.D2(p0, p1);
    }

    private static final void n2(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0) {
        t.f(p0, "this$0");
        p0.c = 0;
        p0.d = 0;
    }

    public static void o1(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0, android.view.View p1) {
        UserInfoModifyActivity.M2(p0, p1);
    }

    public static void p1(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0, android.view.View p1) {
        UserInfoModifyActivity.w2(p0, p1);
    }

    public static void q1(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0, android.view.View p1) {
        UserInfoModifyActivity.R2(p0, p1);
    }

    public static void r1(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0, android.view.View p1) {
        UserInfoModifyActivity.L2(p0, p1);
    }

    public static void s1(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0) {
        UserInfoModifyActivity.l2(p0);
    }

    public static void t1(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0) {
        UserInfoModifyActivity.V1(p0);
    }

    public static void u1(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0, android.view.View p1) {
        UserInfoModifyActivity.J2(p0, p1);
    }

    private final void v2() {
        if (this.e == 0) {
            t.x("_binding");
        }
        j0 v3 = new j0(this);
        0.civAvatar.setOnClickListener(v3);
        if (this.e == 0) {
            t.x("_binding");
        }
        p0 v3 = new p0(this);
        0.countryTextView.setOnClickListener(v3);
        if (this.e == 0) {
            t.x("_binding");
        }
        q0 v3 = new q0(this);
        0.tvCountry.setOnClickListener(v3);
        if (this.e == 0) {
            t.x("_binding");
        }
        r0 v3 = new r0(this);
        0.birthTextView.setOnClickListener(v3);
        if (this.e == 0) {
            t.x("_binding");
        }
        s0 v3 = new s0(this);
        0.tvBirth.setOnClickListener(v3);
        if (this.e == 0) {
            t.x("_binding");
        }
        t0 v3 = new t0(this);
        0.nickTextView.setOnClickListener(v3);
        if (this.e == 0) {
            t.x("_binding");
        }
        u0 v3 = new u0(this);
        0.tvNick.setOnClickListener(v3);
        if (this.e == 0) {
            t.x("_binding");
        }
        v0 v3 = new v0(this);
        0.signatureTextView.setOnClickListener(v3);
        if (this.e == 0) {
            t.x("_binding");
        }
        w0 v3 = new w0(this);
        0.tvDesc.setOnClickListener(v3);
        if (this.e == 0) {
            t.x("_binding");
        } else {
        }
        this.e.rvPhotos.e(this);
    }

    public static void w1(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0, android.view.View p1) {
        UserInfoModifyActivity.B2(p0, p1);
    }

    private static final void w2(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.f2();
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

    public void I(String p0) {
        t.f(p0, "pids");
        IBaseCore v0 = CoreManager.getCore(IUserCore.class);
        if (((IUserCore) v0) != 0) {
            ((IUserCore) v0).updateUserPhotoSort(p0);
        }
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

    public void V() {
        this.Q1();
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

    public void g() {
        if (this.b != 0) {
            RealmList v1 = this.b.getPrivatePhoto();
            if (v1 != 0) {
                RealmList v1 = this.b.getPrivatePhoto();
                int v1 = v1.size();
                if (v1 <= 50) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    this.c = 1;
                    this.h2(0);
                } else {
                    String v0 = this.getString(R.string.pic_upload_max_count);
                    this.toast(v0);
                }
            }
        }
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

    protected void onActivityResult(int p0, int p1, android.content.Intent p2) {
        if (p2 != 0) {
            if (p1 == -1) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                if (p0 != 3) {
                    if (p0 != 4) {
                        if (p0 != 10001) {
                        } else {
                            Parcelable v0 = 0.getParcelableExtra("selectedCountry");
                            if (this.b != 0) {
                                CountryInfo v5 = this.b.getCountryInfo();
                                if (v5 != 0) {
                                if (((CountryInfo) v0) != 0) {
                                String v6 = v5.getCountryShort();
                                String v7 = ((CountryInfo) v0).getCountryShort();
                                boolean v6 = v6.equals(v7);
                                if (v6 != 0) { /* -> :cond_43 */ }
                                } else {
                                }
                                if (0 != 0) {
                                }
                                if (v5 != 0) {
                                UserInfo v1 = new UserInfo();
                                v1.setUid(this.a, v5);
                                v1.setCountryInfo(((CountryInfo) v0));
                                IBaseCore v0 = CoreManager.getCore(IUserCore.class);
                                if (((IUserCore) v0) == 0) { /* -> :cond_b3 */ }
                                ((IUserCore) v0).requestUpdateUserInfo(v1);
                                if (p0 != v5) { /* -> :cond_67 */ }
                                String v0 = ((IUserCore) v0).getStringExtra("content");
                                UserInfo v1 = new UserInfo();
                                IBaseCore v2 = CoreManager.getCore(IAuthCore.class);
                                long v6 = ((IAuthCore) v2).getCurrentUid();
                                v1.setUid(v6, v7);
                                if (p0 != v5) { /* -> :cond_97 */ }
                                v1.setNick(v0);
                                if (this.e != 0) { /* -> :cond_90 */ }
                                t.x("_binding");
                                this.e.tvNick.setText(v0);
                                v1.setUserDesc(v0);
                                if (this.e != 0) { /* -> :cond_a2 */ }
                                t.x(this.e.tvNick);
                                this.e.tvDesc.setText(v0);
                                IBaseCore v0 = CoreManager.getCore(IUserCore.class);
                                if (((IUserCore) v0) == 0) { /* -> :cond_b3 */ }
                                ((IUserCore) v0).requestUpdateUserInfo(v1);
                                }
                                }
                            }
                        }
                        this.onActivityResult(p0, p1, p2);
                    }
                }
            }
        }
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        LayoutInflater p0 = this.getLayoutInflater();
        ActivityUserInfoModifyBinding p0 = ActivityUserInfoModifyBinding.inflate(p0);
        t.c(p0);
        this.e = p0;
        View p0 = p0.getRoot();
        this.setContentView(p0);
        Intent p0 = this.getIntent();
        long v0 = p0.getLongExtra("USER_ID", 0, v2);
        this.a = v0;
        IBaseCore p0 = CoreManager.getCore(IUserCore.class);
        if (((IUserCore) p0) != 0) {
            UserInfo p0 = ((IUserCore) p0).getCacheUserInfoByUid(this.a, 0);
        } else {
        }
        this.b = 0;
        this.initiate();
        this.v2();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/IUserClient;")
    public final void onCurrentUserInfoUpdate(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        if (p0 != 0) {
            long v0 = p0.getUid();
            if (Double.compare(v0, this.a) == 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                i v0 = this.getDialogManager();
                v0.e();
                this.b = 0;
                this.Y2(0);
            }
        }
    }

    public void onFilterSmsSuccess(com.tongdaxing.xchat_core.auth.SmsFilterInfo p0) {
        b.j(this, p0);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/photo/IPhotoCoreClient;")
    public final void onPhotoCancel(String p0) {
        t.f(p0, "requestTag");
        boolean p0 = t.a(p0, this.TAG);
        if (p0 == 0) {
            return;
        }
        this.c = 0;
        this.d = 0;
        if (this.e == 0) {
            t.x("_binding");
        }
        0.rvPhotos.f();
    }

    // Signature: (Ljava/lang/String;Ljava/util/ArrayList<Lcom/luck/picture/lib/entity/LocalMedia;>;)V
    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/photo/IPhotoCoreClient;")
    public final void onPhotoResult(String p0, java.util.ArrayList p1) {
        t.f(p0, "requestTag");
        boolean p0 = t.a(p0, this.TAG);
        if (p0 == 0) {
            return;
        }
        if (p1 != 0) {
            boolean v1 = p1.isEmpty();
            if (v1 != 0) {
            } else {
            } else {
            }
            if (1 == 0) {
                Object v1 = p1.get(0);
                if (v1 == 0) {
                } else {
                    Object p1 = p1.get(0);
                    if (((LocalMedia) p1) != 0) {
                        String v1 = ((LocalMedia) p1).getAvailablePath();
                        String v2 = ((LocalMedia) p1).getPath();
                        boolean v2 = v1.equals(v2);
                        if (v2 != 0) {
                            String v1 = ((LocalMedia) p1).getRealPath();
                            if (v1 != 0) {
                                int v1 = v1.length();
                                if (v1 == 0) {
                                }
                                if (1 != 0) {
                                String p1 = ((LocalMedia) p1).getPath();
                                } else {
                                String p1 = p1.getRealPath();
                                }
                                t.e(p1, "getRealPath(...)");
                                t.c(p1);
                                if (this.d != 0) {
                                i p1 = this.getDialogManager();
                                p1.y();
                                IBaseCore p1 = CoreManager.getCore(IFileCore.class);
                                if (((IFileCore) p1) != 0) {
                                File v3 = new File(p1);
                                t.e(this.TAG, "TAG");
                                ((IFileCore) p1).upload(v3, this.TAG);
                                }
                                }
                                if (this.c != 1) {
                                if (this.c == 2) {
                                i p0 = this.getDialogManager();
                                p0.y();
                                IBaseCore p0 = CoreManager.getCore(IFileCore.class);
                                if (((IFileCore) p0) == 0) { /* -> :cond_a7 */ }
                                File p1 = new File(p1);
                                t.e(this.TAG, "TAG");
                                ((IFileCore) p0).uploadPhoto(p1, this.TAG);
                                }
                                if (0 == 0) {
                                this.P1();
                                this.P1();
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/IUserClient;")
    public final void onRequestAddPhoto() {
        String v0 = this.getString(R.string.upload_success_wait_review);
        this.toast(v0);
        this.c = 0;
        i v0 = this.getDialogManager();
        v0.e();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/IUserClient;")
    public final void onRequestAddPhotoFaith(String p0) {
        t.f(p0, "msg");
        this.c = 0;
        i v0 = this.getDialogManager();
        v0.e();
        this.toast(p0);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/IUserClient;")
    public final void onRequestDeletePhoto() {
        i v0 = this.getDialogManager();
        v0.e();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/IUserClient;")
    public final void onRequestDeletePhotoFaith(String p0) {
        t.f(p0, "msg");
        String v0 = this.getString(R.string.operate_failed_check_net);
        this.toast(v0);
        i v0 = this.getDialogManager();
        v0.e();
        this.toast(p0);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/IUserClient;")
    public final void onRequestReplacePhoto() {
        String v0 = this.getString(R.string.upload_success_wait_review);
        this.toast(v0);
        this.c = 0;
        i v0 = this.getDialogManager();
        v0.e();
        if (this.e == 0) {
            t.x("_binding");
        }
        0.rvPhotos.f();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/IUserClient;")
    public final void onRequestReplacePhotoFaith(String p0) {
        t.f(p0, "msg");
        this.c = 0;
        i v0 = this.getDialogManager();
        v0.e();
        if (this.e == 0) {
            t.x("_binding");
        }
        0.rvPhotos.f();
        this.toast(p0);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/IUserClient;")
    public final void onRequestUserInfo(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        if (p0 != 0) {
            long v0 = p0.getUid();
            if (Double.compare(v0, this.a) == 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                i v0 = this.getDialogManager();
                v0.e();
                this.b = 0;
                this.Y2(0);
            }
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/IUserClient;")
    public final void onRequestUserInfoUpdate(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        i v0 = this.getDialogManager();
        v0.e();
        if (p0 != 0) {
            long v0 = p0.getUid();
            if (Double.compare(v0, this.a) == 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                if (this.d != 0) {
                    this.d = 0;
                    String v0 = this.getString(R.string.upload_success_wait_review);
                    this.toast(v0);
                } else {
                    if (this.c != 1) {
                        if (this.c == 2) {
                            String v0 = this.getString(R.string.upload_success_wait_review);
                            this.toast(v0);
                            this.c = 0;
                            this.d = 0;
                        }
                        this.Y2(0);
                    }
                }
            }
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/IUserClient;")
    public final void onRequestUserInfoUpdateError(String p0) {
        t.f(p0, "error");
        i v0 = this.getDialogManager();
        v0.e();
        if (this.e == 0) {
            t.x("_binding");
        }
        0.rvPhotos.f();
        this.toast(p0);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/file/IFileCoreClient;")
    public final void onUpload(String p0, String p1) {
        t.f(p0, "requestTag");
        t.f(p1, "photoUrl");
        boolean p0 = t.a(p0, this.TAG);
        if (p0 == 0) {
            return;
        }
        IBaseCore p0 = CoreManager.getCore(IUserCore.class);
        UserInfo v0 = new UserInfo();
        IBaseCore v1 = CoreManager.getCore(IAuthCore.class);
        long v1 = ((IAuthCore) v1).getCurrentUid();
        v0.setUid(v1, v2);
        v0.setAvatar(p1);
        ((IUserCore) p0).requestUpdateUserInfo(v0);
        if (this.e == 0) {
            t.x("_binding");
        }
        0.rvPhotos.f();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/file/IFileCoreClient;")
    public final void onUploadFail(String p0) {
        t.f(p0, "requestTag");
        boolean p0 = t.a(p0, this.TAG);
        if (p0 == 0) {
            return;
        }
        String p0 = this.getString(R.string.upload_failed);
        this.toast(p0);
        i p0 = this.getDialogManager();
        p0.e();
        if (this.e == 0) {
            t.x("_binding");
        }
        0.rvPhotos.f();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/file/IFileCoreClient;")
    public final void onUploadPhoto(String p0, String p1) {
        t.f(p0, "requestTag");
        t.f(p1, "photoUrl");
        boolean p0 = t.a(p0, this.TAG);
        if (p0 == 0) {
            return;
        }
        if (this.c == 1) {
            IBaseCore p0 = CoreManager.getCore(IUserCore.class);
            if (((IUserCore) p0) != 0) {
                ((IUserCore) p0).requestAddPhoto(p1);
                if (((IUserCore) p0) == 2) {
                    if (this.e == 0) {
                        t.x("_binding");
                    }
                    UserPhoto p0 = 0.rvPhotos.getSelectUserPhoto();
                    if (p0 != 0) {
                        IBaseCore v0 = CoreManager.getCore(IUserCore.class);
                        if (((IUserCore) v0) != 0) {
                            ((IUserCore) v0).replacePhoto(p0, p1);
                        }
                    }
                }
            }
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/file/IFileCoreClient;")
    public final void onUploadPhotoFail(String p0) {
        t.f(p0, "requestTag");
        boolean p0 = t.a(p0, this.TAG);
        if (p0 == 0) {
            return;
        }
        String p0 = this.getString(R.string.operate_failed_check_net);
        this.toast(p0);
        this.c = 0;
        i p0 = this.getDialogManager();
        p0.e();
        if (this.e == 0) {
            t.x("_binding");
        }
        0.rvPhotos.f();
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

    public void w(com.jzxiang.pickerview.TimePickerDialog p0, long p1) {
        String p0 = TimeUtils.getDateTimeString(p1, p2, "yyyy-MM-dd");
        IBaseCore p1 = CoreManager.getCore(IUserCore.class);
        if (((IUserCore) p1) != 0) {
            UserInfo p2 = new UserInfo();
            IBaseCore v0 = CoreManager.getCore(IAuthCore.class);
            if (((IAuthCore) v0) != 0) {
                long v0 = ((IAuthCore) v0).getCurrentUid();
            } else {
            }
            p2.setUid(0, v1);
            p2.setBirthStr(p0);
            ((IUserCore) p1).requestUpdateUserInfo(p2);
        }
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

    // === Inner / Anonymous Class: UserInfoModifyActivity$a ===
    // Source file: SourceFile
    public final class UserInfoModifyActivity$a {
        private UserInfoModifyActivity$a() {
            super();
        }

        public UserInfoModifyActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0, long p1) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, UserInfoModifyActivity.class);
            v0.putExtra("USER_ID", p1, p2);
            p0.startActivity(v0);
        }

    }

    // === Inner / Anonymous Class: UserInfoModifyActivity$b ===
    // Source file: SourceFile
    public final class UserInfoModifyActivity$b implements com.tongdaxing.erban.libcommon.widget.dialog.i$c {
        final com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity a;
        final com.tongdaxing.xchat_core.bean.user.UserPhoto b;

        UserInfoModifyActivity$b(com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity p0, com.tongdaxing.xchat_core.bean.user.UserPhoto p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public void a() {
            i v0 = this.a.getDialogManager();
            v0.y();
            IBaseCore v0 = CoreManager.getCore(IUserCore.class);
            if (((IUserCore) v0) != 0) {
                long v1 = this.b.getPid();
                ((IUserCore) v0).requestDeletePhoto(v1, v2);
            }
        }

        public void onCancel() {
            UserInfoModifyActivity.K1(this.a, 0);
            UserInfoModifyActivity.L1(this.a, 0);
        }

    }
}
