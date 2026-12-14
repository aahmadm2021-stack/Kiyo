package com.kiyo.mobile.ui.me.user.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.ToastUtils;
import com.juxiao.androidx.widget.AppToolBar;
import com.jzxiang.pickerview.TimePickerDialog;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.login.activity.SelectCountryActivity;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.vip.VipAdDialog;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.netease.nim.uikit.R;
import com.soundcloud.android.crop.Crop;
import com.tongdaxing.erban.databinding.ActivityUserInfoModifyBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.bean.user.UserPhoto;
import com.tongdaxing.xchat_core.bean.user.VipDetailInfo;
import com.tongdaxing.xchat_core.bean.vip.VipGradeInfo;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.photo.IPhotoCore;
import com.tongdaxing.xchat_core.photo.IPhotoCoreClient;
import com.tongdaxing.xchat_core.user.IUserClient;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_core.vip.IVipClient;
import com.tongdaxing.xchat_core.vip.IVipCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.jvm.internal.r;

@lf.b(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: VIP / CP / Paid Tier
 * Detected Roles: Self / Owner View, VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: vipGrade
 * Key Role Branches:
 *   - L818 [VIP / CP / Paid]: if (vipGrade2 <= vipGrade) {
 */
public final class UserInfoModifyActivity extends BaseMvpActivity<rb.b, MinePresenter> implements View.OnClickListener, rb.b, com.kiyo.mobile.ui.me.user.widget.m1, s6.a, gc.e {
    public static final a j = new a(null);
    private long a;
    private UserInfo b;
    private int c;
    private boolean d;
    private ActivityUserInfoModifyBinding e;
    private VipGradeInfo g;
    private VipGradeInfo h;
    private final kotlin.f f = kotlin.g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: com.kiyo.mobile.ui.me.user.activity.l1
        public final Object invoke() {
            return UserInfoModifyActivity.r2(this.a);
        }
    });
    private final Pattern i = Pattern.compile("|\t|\r|\n");

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final void a(Context context, long j) {
            r.h(context, "context");
            Intent intent = new Intent(context, UserInfoModifyActivity.class);
            intent.putExtra("USER_ID", j);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    public static final class b implements vf.g.c {
        final /* synthetic */ UserPhoto b;

        b(UserPhoto userPhoto) {
            this.b = userPhoto;
        }

        public void a() {
            UserInfoModifyActivity.this.getDialogManager().D();
            IUserCore core = CoreManager.getCore(IUserCore.class);
            if (core != null) {
                core.requestDeletePhoto(this.b.getPid());
            }
        }

        public void onCancel() {
            UserInfoModifyActivity.this.c = 0;
            UserInfoModifyActivity.this.d = false;
        }
    }

    public static final void A2(UserInfoModifyActivity userInfoModifyActivity) {
        userInfoModifyActivity.c = 2;
        userInfoModifyActivity.O2(false);
    }

    public static final void B2(UserInfoModifyActivity userInfoModifyActivity) {
        userInfoModifyActivity.c = 0;
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding = userInfoModifyActivity.e;
        if (activityUserInfoModifyBinding == null) {
            r.z("_binding");
            activityUserInfoModifyBinding = null;
        }
        activityUserInfoModifyBinding.rvPhotos.i();
    }

    private final void J2() {
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding = this.e;
        kotlin.q qVar = null;
        if (activityUserInfoModifyBinding == null) {
            r.z("_binding");
            activityUserInfoModifyBinding = null;
        }
        hideIME(activityUserInfoModifyBinding.tvNick);
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding2 = this.e;
        if (activityUserInfoModifyBinding2 == null) {
            r.z("_binding");
            activityUserInfoModifyBinding2 = null;
        }
        String strT2 = t2(String.valueOf(activityUserInfoModifyBinding2.tvNick.getText()));
        UserInfo userInfo = this.b;
        if (strT2.equals(userInfo != null ? userInfo.getNick() : null)) {
            ToastUtils.u(R.string.room_setting_no_change);
            return;
        }
        if ((strT2.length() > 0 ? strT2 : null) != null) {
            UserInfo userInfo2 = new UserInfo();
            userInfo2.setUid(CoreManager.getCore(IAuthCore.class).getCurrentUid());
            userInfo2.setNick(strT2);
            IUserCore core = CoreManager.getCore(IUserCore.class);
            if (core != null) {
                core.requestUpdateUserInfo(userInfo2);
                qVar = kotlin.q.a;
            }
            if (qVar != null) {
                return;
            }
        }
        ToastUtils.u(R.string.input_content_empty);
    }

    private final void L2() {
        n2();
    }

    private final void M2() {
        SelectCountryActivity.j.a(this);
    }

    private final void N2() {
        ModifyUserInfoActivity.b.a(this, 4);
    }

    private final void O2(boolean z) {
        this.d = z;
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new uf.a(getString(R.string.take_pic_upload), new uf.a.a() { // from class: com.kiyo.mobile.ui.me.user.activity.x1
            public final void onClick() {
                UserInfoModifyActivity.P2(this.a);
            }
        }));
        if (z || this.h == null) {
            arrayList.add(new uf.a(getString(R.string.local_album), new uf.a.a() { // from class: com.kiyo.mobile.ui.me.user.activity.y1
                public final void onClick() {
                    UserInfoModifyActivity.Q2(this.a);
                }
            }));
        } else {
            arrayList.add(new uf.a(getString(R.string.local_album), new uf.a.a() { // from class: com.kiyo.mobile.ui.me.user.activity.z1
                public final void onClick() {
                    UserInfoModifyActivity.R2(this.a);
                }
            }));
        }
        getDialogManager().t(arrayList, new uf.a(getString(R.string.cancel), new uf.a.a() { // from class: com.kiyo.mobile.ui.me.user.activity.a2
            public final void onClick() {
                UserInfoModifyActivity.V2(this.a);
            }
        }), false);
    }

    public static final void P2(UserInfoModifyActivity userInfoModifyActivity) {
        IPhotoCore core = CoreManager.getCore(IPhotoCore.class);
        if (core != null) {
            core.pickFromCameraWithCrop(userInfoModifyActivity, 1, 1, ((AbstractMvpActivity) userInfoModifyActivity).TAG);
        }
    }

    public static final void Q2(UserInfoModifyActivity userInfoModifyActivity) {
        IPhotoCore core = CoreManager.getCore(IPhotoCore.class);
        if (core != null) {
            core.pickFromGalleryWithCrop(userInfoModifyActivity, 1, 1, ((AbstractMvpActivity) userInfoModifyActivity).TAG);
        }
    }

    public static final void R2(UserInfoModifyActivity userInfoModifyActivity) {
        IPhotoCore core = CoreManager.getCore(IPhotoCore.class);
        if (core != null) {
            core.pickFromGalleryIncludeGifWithCrop(userInfoModifyActivity, 1, 1, ((AbstractMvpActivity) userInfoModifyActivity).TAG);
        }
    }

    public static final void V2(UserInfoModifyActivity userInfoModifyActivity) {
        userInfoModifyActivity.c = 0;
        userInfoModifyActivity.d = false;
    }

    private final void X2() {
        VipDetailInfo vip;
        VipGradeInfo vipGradeInfo = this.g;
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding = null;
        if (vipGradeInfo == null) {
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding2 = this.e;
            if (activityUserInfoModifyBinding2 == null) {
                r.z("_binding");
            } else {
                activityUserInfoModifyBinding = activityUserInfoModifyBinding2;
            }
            activityUserInfoModifyBinding.followBtnFrame.setClickable(true);
            return;
        }
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding3 = this.e;
        if (activityUserInfoModifyBinding3 == null) {
            r.z("_binding");
        } else {
            activityUserInfoModifyBinding = activityUserInfoModifyBinding3;
        }
        View view = activityUserInfoModifyBinding.followBtnFrame;
        int vipGrade = vipGradeInfo.getVipGrade();
        UserInfo userInfo = this.b;
        view.setClickable(vipGrade > ((userInfo == null || (vip = userInfo.getVip()) == null) ? 0 : vip.getVipGrade()));
    }

    private final void Y2() {
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding = this.e;
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding2 = null;
        if (activityUserInfoModifyBinding == null) {
            r.z("_binding");
            activityUserInfoModifyBinding = null;
        }
        activityUserInfoModifyBinding.gRoot.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.activity.b2
            public final void onClick(View view) {
                UserInfoModifyActivity.k3(this.a, view);
            }
        });
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding3 = this.e;
        if (activityUserInfoModifyBinding3 == null) {
            r.z("_binding");
            activityUserInfoModifyBinding3 = null;
        }
        activityUserInfoModifyBinding3.civAvatar.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.activity.c2
            public final void onClick(View view) {
                UserInfoModifyActivity.l3(this.a, view);
            }
        });
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding4 = this.e;
        if (activityUserInfoModifyBinding4 == null) {
            r.z("_binding");
            activityUserInfoModifyBinding4 = null;
        }
        activityUserInfoModifyBinding4.countryTextView.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.activity.m1
            public final void onClick(View view) {
                UserInfoModifyActivity.m3(this.a, view);
            }
        });
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding5 = this.e;
        if (activityUserInfoModifyBinding5 == null) {
            r.z("_binding");
            activityUserInfoModifyBinding5 = null;
        }
        activityUserInfoModifyBinding5.tvCountry.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.activity.n1
            public final void onClick(View view) {
                UserInfoModifyActivity.o3(this.a, view);
            }
        });
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding6 = this.e;
        if (activityUserInfoModifyBinding6 == null) {
            r.z("_binding");
            activityUserInfoModifyBinding6 = null;
        }
        activityUserInfoModifyBinding6.birthTextView.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.activity.o1
            public final void onClick(View view) {
                UserInfoModifyActivity.p3(this.a, view);
            }
        });
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding7 = this.e;
        if (activityUserInfoModifyBinding7 == null) {
            r.z("_binding");
            activityUserInfoModifyBinding7 = null;
        }
        activityUserInfoModifyBinding7.tvBirth.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.activity.p1
            public final void onClick(View view) {
                UserInfoModifyActivity.s3(this.a, view);
            }
        });
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding8 = this.e;
        if (activityUserInfoModifyBinding8 == null) {
            r.z("_binding");
            activityUserInfoModifyBinding8 = null;
        }
        activityUserInfoModifyBinding8.btnSaveNick.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.activity.q1
            public final void onClick(View view) {
                UserInfoModifyActivity.u3(this.a, view);
            }
        });
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding9 = this.e;
        if (activityUserInfoModifyBinding9 == null) {
            r.z("_binding");
            activityUserInfoModifyBinding9 = null;
        }
        activityUserInfoModifyBinding9.gSignature.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.activity.r1
            public final void onClick(View view) {
                UserInfoModifyActivity.c3(this.a, view);
            }
        });
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding10 = this.e;
        if (activityUserInfoModifyBinding10 == null) {
            r.z("_binding");
            activityUserInfoModifyBinding10 = null;
        }
        activityUserInfoModifyBinding10.rvPhotos.h(this);
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding11 = this.e;
        if (activityUserInfoModifyBinding11 == null) {
            r.z("_binding");
            activityUserInfoModifyBinding11 = null;
        }
        activityUserInfoModifyBinding11.followSb.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.kiyo.mobile.ui.me.user.activity.s1
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                UserInfoModifyActivity.d3(this.a, compoundButton, z);
            }
        });
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding12 = this.e;
        if (activityUserInfoModifyBinding12 == null) {
            r.z("_binding");
        } else {
            activityUserInfoModifyBinding2 = activityUserInfoModifyBinding12;
        }
        activityUserInfoModifyBinding2.followBtnFrame.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.activity.t1
            public final void onClick(View view) {
                UserInfoModifyActivity.g3(this.a, view);
            }
        });
    }

    public static final void c3(UserInfoModifyActivity userInfoModifyActivity, View view) {
        userInfoModifyActivity.l2();
        userInfoModifyActivity.N2();
    }

    public static final void d3(UserInfoModifyActivity userInfoModifyActivity, CompoundButton compoundButton, boolean z) {
        userInfoModifyActivity.l2();
        IUserCore core = CoreManager.getCore(IUserCore.class);
        UserInfo userInfo = new UserInfo();
        userInfo.setUid(CoreManager.getCore(IAuthCore.class).getCurrentUid());
        userInfo.setDontFollowStr(String.valueOf(!z));
        core.requestUpdateUserInfo(userInfo);
    }

    public static final void g3(UserInfoModifyActivity userInfoModifyActivity, View view) {
        userInfoModifyActivity.l2();
        VipGradeInfo vipGradeInfo = userInfoModifyActivity.g;
        if (vipGradeInfo != null) {
            VipAdDialog vipAdDialogA = VipAdDialog.m.a(vipGradeInfo, 3);
            vipAdDialogA.U5(userInfoModifyActivity);
            userInfoModifyActivity.showDialogFragment(vipAdDialogA);
        }
    }

    private final void h2() {
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding = this.e;
        if (activityUserInfoModifyBinding == null) {
            r.z("_binding");
            activityUserInfoModifyBinding = null;
        }
        UserPhoto selectUserPhoto = activityUserInfoModifyBinding.rvPhotos.getSelectUserPhoto();
        if (selectUserPhoto != null) {
            getDialogManager().z(getString(R.string.confirm_to_delete_user_photo_tips), true, new b(selectUserPhoto));
        }
    }

    private final void initiate() {
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding = this.e;
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding2 = null;
        if (activityUserInfoModifyBinding == null) {
            r.z("_binding");
            activityUserInfoModifyBinding = null;
        }
        AppToolBar appToolBar = activityUserInfoModifyBinding.toolbar;
        appToolBar.getTvTitle().getPaint().setFakeBoldText(true);
        back(appToolBar);
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding3 = this.e;
        if (activityUserInfoModifyBinding3 == null) {
            r.z("_binding");
        } else {
            activityUserInfoModifyBinding2 = activityUserInfoModifyBinding3;
        }
        activityUserInfoModifyBinding2.tvNick.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(30)});
        CoreManager.getCore(IVipCore.class).getVipGrade(((AbstractMvpActivity) this).TAG, 3);
        CoreManager.getCore(IVipCore.class).getVipGrade(((AbstractMvpActivity) this).TAG, 4);
        x3(this.b);
    }

    private final TimePickerDialog.a k2() {
        Object value = this.f.getValue();
        r.g(value, "getValue(...)");
        return (TimePickerDialog.a) value;
    }

    public static final void k3(UserInfoModifyActivity userInfoModifyActivity, View view) {
        userInfoModifyActivity.l2();
    }

    private final void l2() {
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding = this.e;
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding2 = null;
        if (activityUserInfoModifyBinding == null) {
            r.z("_binding");
            activityUserInfoModifyBinding = null;
        }
        hideIME(activityUserInfoModifyBinding.tvNick);
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding3 = this.e;
        if (activityUserInfoModifyBinding3 == null) {
            r.z("_binding");
        } else {
            activityUserInfoModifyBinding2 = activityUserInfoModifyBinding3;
        }
        activityUserInfoModifyBinding2.tvNick.clearFocus();
    }

    public static final void l3(UserInfoModifyActivity userInfoModifyActivity, View view) {
        userInfoModifyActivity.O2(true);
    }

    public static final void m3(UserInfoModifyActivity userInfoModifyActivity, View view) {
        userInfoModifyActivity.l2();
        userInfoModifyActivity.M2();
    }

    private final void n2() {
        TimePickerDialog.a aVarK2 = k2();
        UserInfo userInfo = this.b;
        aVarK2.d(userInfo != null ? userInfo.getBirth() : 0L).a().show(getSupportFragmentManager(), "year_month_day");
    }

    public static final void o3(UserInfoModifyActivity userInfoModifyActivity, View view) {
        userInfoModifyActivity.l2();
        userInfoModifyActivity.M2();
    }

    public static final void p3(UserInfoModifyActivity userInfoModifyActivity, View view) {
        userInfoModifyActivity.l2();
        userInfoModifyActivity.L2();
    }

    public static final TimePickerDialog.a r2(UserInfoModifyActivity userInfoModifyActivity) {
        return ka.a.a(userInfoModifyActivity).b(userInfoModifyActivity);
    }

    private final void s2() {
        this.c = 0;
        this.d = false;
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding = this.e;
        if (activityUserInfoModifyBinding == null) {
            r.z("_binding");
            activityUserInfoModifyBinding = null;
        }
        activityUserInfoModifyBinding.rvPhotos.i();
        toast(getString(R.string.picker_image_error));
    }

    public static final void s3(UserInfoModifyActivity userInfoModifyActivity, View view) {
        userInfoModifyActivity.l2();
        userInfoModifyActivity.L2();
    }

    private final String t2(String str) {
        String strReplaceAll = this.i.matcher(str).replaceAll("");
        r.g(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    private final void u2() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new uf.a(androidx.core.content.a.getColor(this, R.color.color_D8281F), getString(R.string.delete_has_blank), new uf.a.a() { // from class: com.kiyo.mobile.ui.me.user.activity.u1
            public final void onClick() {
                UserInfoModifyActivity.w2(this.a);
            }
        }));
        arrayList.add(new uf.a(getString(R.string.replace_user_photo), new uf.a.a() { // from class: com.kiyo.mobile.ui.me.user.activity.v1
            public final void onClick() {
                UserInfoModifyActivity.A2(this.a);
            }
        }));
        getDialogManager().t(arrayList, new uf.a(getString(R.string.cancel), new uf.a.a() { // from class: com.kiyo.mobile.ui.me.user.activity.w1
            public final void onClick() {
                UserInfoModifyActivity.B2(this.a);
            }
        }), false);
    }

    public static final void u3(UserInfoModifyActivity userInfoModifyActivity, View view) {
        userInfoModifyActivity.J2();
    }

    public static final void w2(UserInfoModifyActivity userInfoModifyActivity) {
        userInfoModifyActivity.h2();
    }

    private final void w3() {
        VipGradeInfo vipGradeInfo = this.h;
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding = null;
        if (vipGradeInfo == null) {
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding2 = this.e;
            if (activityUserInfoModifyBinding2 == null) {
                r.z("_binding");
            } else {
                activityUserInfoModifyBinding = activityUserInfoModifyBinding2;
            }
            com.tongdaxing.erban.libcommon.ext.b.h(activityUserInfoModifyBinding.tvHint);
            return;
        }
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding3 = this.e;
        if (activityUserInfoModifyBinding3 == null) {
            r.z("_binding");
            activityUserInfoModifyBinding3 = null;
        }
        activityUserInfoModifyBinding3.tvHint.setText(com.blankj.utilcode.util.e0.c(R.string.vip_dialog_hint_senes_upload_gif_private_photo, new Object[]{String.valueOf(vipGradeInfo.getVipGrade())}));
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding4 = this.e;
        if (activityUserInfoModifyBinding4 == null) {
            r.z("_binding");
        } else {
            activityUserInfoModifyBinding = activityUserInfoModifyBinding4;
        }
        com.tongdaxing.erban.libcommon.ext.b.l(activityUserInfoModifyBinding.tvHint);
    }

    private final void x3(UserInfo userInfo) {
        String countryNameStr;
        if (userInfo != null) {
            String nick = userInfo.getNick();
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding = null;
            if (nick != null && nick.length() != 0) {
                ActivityUserInfoModifyBinding activityUserInfoModifyBinding2 = this.e;
                if (activityUserInfoModifyBinding2 == null) {
                    r.z("_binding");
                    activityUserInfoModifyBinding2 = null;
                }
                activityUserInfoModifyBinding2.tvNick.setText(userInfo.getNick());
                try {
                    Result.a aVar = Result.Companion;
                    ActivityUserInfoModifyBinding activityUserInfoModifyBinding3 = this.e;
                    if (activityUserInfoModifyBinding3 == null) {
                        r.z("_binding");
                        activityUserInfoModifyBinding3 = null;
                    }
                    activityUserInfoModifyBinding3.tvNick.setSelection(userInfo.getNick().length());
                    Result.constructor-impl(kotlin.q.a);
                } catch (Throwable th) {
                    Result.a aVar2 = Result.Companion;
                    Result.constructor-impl(kotlin.k.a(th));
                }
            }
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding4 = this.e;
            if (activityUserInfoModifyBinding4 == null) {
                r.z("_binding");
                activityUserInfoModifyBinding4 = null;
            }
            activityUserInfoModifyBinding4.rvPhotos.setupUserPhotoView(userInfo);
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding5 = this.e;
            if (activityUserInfoModifyBinding5 == null) {
                r.z("_binding");
                activityUserInfoModifyBinding5 = null;
            }
            activityUserInfoModifyBinding5.tvDesc.setText(StringUtils.isNotEmpty(userInfo.getUserDesc()) ? userInfo.getUserDesc() : getString(R.string.empty));
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding6 = this.e;
            if (activityUserInfoModifyBinding6 == null) {
                r.z("_binding");
                activityUserInfoModifyBinding6 = null;
            }
            activityUserInfoModifyBinding6.tvSex.setText(getString(userInfo.getGender() == 1 ? R.string.male : R.string.female));
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding7 = this.e;
            if (activityUserInfoModifyBinding7 == null) {
                r.z("_binding");
                activityUserInfoModifyBinding7 = null;
            }
            AppCompatTextView appCompatTextView = activityUserInfoModifyBinding7.tvCountry;
            CountryInfo countryInfo = userInfo.getCountryInfo();
            if (countryInfo == null || (countryNameStr = countryInfo.getCountryNameStr(this)) == null) {
                countryNameStr = "";
            }
            appCompatTextView.setText(countryNameStr);
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding8 = this.e;
            if (activityUserInfoModifyBinding8 == null) {
                r.z("_binding");
                activityUserInfoModifyBinding8 = null;
            }
            AppCompatTextView appCompatTextView2 = activityUserInfoModifyBinding8.tvBirth;
            kotlin.jvm.internal.x xVar = kotlin.jvm.internal.x.a;
            String str = String.format(Locale.US, "%s", Arrays.copyOf(new Object[]{TimeUtils.getDateTimeString(userInfo.getBirth(), "yyyy-MM-dd")}, 1));
            r.g(str, "format(...)");
            appCompatTextView2.setText(str);
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding9 = this.e;
            if (activityUserInfoModifyBinding9 == null) {
                r.z("_binding");
                activityUserInfoModifyBinding9 = null;
            }
            activityUserInfoModifyBinding9.tvSex.setTextColor(androidx.core.content.a.getColor(this, userInfo.isNewRegister() ? R.color.color_ff383950 : R.color.color_999999));
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding10 = this.e;
            if (activityUserInfoModifyBinding10 == null) {
                r.z("_binding");
                activityUserInfoModifyBinding10 = null;
            }
            of.h.j(activityUserInfoModifyBinding10.civAvatar, userInfo.getAvatar(), true, 0, userInfo.getGender(), 4, (Object) null);
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding11 = this.e;
            if (activityUserInfoModifyBinding11 == null) {
                r.z("_binding");
            } else {
                activityUserInfoModifyBinding = activityUserInfoModifyBinding11;
            }
            activityUserInfoModifyBinding.followSb.setChecked(!userInfo.isDontFollow());
        }
    }

    public static final void y3(Context context, long j2) {
        j.a(context, j2);
    }

    @Override // gc.e
    public void D4() {
        CoreManager.getCore(IUserCore.class).requestUserInfo(this.a);
    }

    @Override // com.kiyo.mobile.ui.me.user.widget.m1
    public void f() {
        UserInfo userInfo = this.b;
        if (userInfo != null) {
            if (userInfo.getPrivatePhoto() == null || userInfo.getPrivatePhoto().size() > 50) {
                userInfo = null;
            }
            if (userInfo != null) {
                this.c = 1;
                O2(false);
                return;
            }
        }
        toast(getString(R.string.pic_upload_max_count));
    }

    @Override // com.kiyo.mobile.ui.me.user.widget.m1
    public void k(String str) {
        r.h(str, "pids");
        IUserCore core = CoreManager.getCore(IUserCore.class);
        if (core != null) {
            core.updateUserPhotoSort(str);
        }
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        ActivityUserInfoModifyBinding countryInfo;
        if (intent != null) {
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding = null;
            Intent intent2 = i2 == -1 ? intent : null;
            if (intent2 != null) {
                if (i == 4) {
                    String stringExtra = intent2.getStringExtra("content");
                    UserInfo userInfo = new UserInfo();
                    userInfo.setUid(CoreManager.getCore(IAuthCore.class).getCurrentUid());
                    userInfo.setUserDesc(stringExtra);
                    ActivityUserInfoModifyBinding activityUserInfoModifyBinding2 = this.e;
                    if (activityUserInfoModifyBinding2 == null) {
                        r.z("_binding");
                    } else {
                        activityUserInfoModifyBinding = activityUserInfoModifyBinding2;
                    }
                    activityUserInfoModifyBinding.tvDesc.setText(stringExtra);
                    IUserCore core = CoreManager.getCore(IUserCore.class);
                    if (core != null) {
                        core.requestUpdateUserInfo(userInfo);
                    }
                } else if (i == 10001) {
                    CountryInfo parcelableExtra = intent2.getParcelableExtra("selectedCountry");
                    UserInfo userInfo2 = this.b;
                    if (userInfo2 != null && (countryInfo = userInfo2.getCountryInfo()) != null) {
                        if (parcelableExtra != null && !countryInfo.getCountryShort().equals(parcelableExtra.getCountryShort())) {
                            activityUserInfoModifyBinding = countryInfo;
                        }
                        if (activityUserInfoModifyBinding != null) {
                            UserInfo userInfo3 = new UserInfo();
                            userInfo3.setUid(this.a);
                            userInfo3.setCountryInfo(parcelableExtra);
                            IUserCore core2 = CoreManager.getCore(IUserCore.class);
                            if (core2 != null) {
                                core2.requestUpdateUserInfo(userInfo3);
                            }
                        }
                    }
                }
            }
        }
        super.onActivityResult(i, i2, intent);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityUserInfoModifyBinding activityUserInfoModifyBindingInflate = ActivityUserInfoModifyBinding.inflate(getLayoutInflater());
        this.e = activityUserInfoModifyBindingInflate;
        setContentView(activityUserInfoModifyBindingInflate.getRoot());
        this.a = getIntent().getLongExtra("USER_ID", 0L);
        IUserCore core = CoreManager.getCore(IUserCore.class);
        this.b = core != null ? core.getCacheUserInfoByUid(this.a) : null;
        initiate();
        Y2();
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onCurrentUserInfoUpdate(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.getUid() != this.a) {
                userInfo = null;
            }
            if (userInfo != null) {
                getDialogManager().f();
                this.b = userInfo;
                x3(userInfo);
            }
        }
    }

    @CoreEvent(coreClientClass = IVipClient.class)
    public final void onGetVipGrade(String str, int i, VipGradeInfo vipGradeInfo) {
        r.h(str, "tag");
        r.h(vipGradeInfo, "vipGradeInfo");
        if (r.c(str, ((AbstractMvpActivity) this).TAG)) {
            if (i == 3) {
                this.g = vipGradeInfo;
                X2();
            } else {
                if (i != 4) {
                    return;
                }
                this.h = vipGradeInfo;
                w3();
            }
        }
    }

    @CoreEvent(coreClientClass = IPhotoCoreClient.class)
    public final void onPhotoCancel(String str) {
        r.h(str, "requestTag");
        if (r.c(str, ((AbstractMvpActivity) this).TAG)) {
            this.c = 0;
            this.d = false;
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding = this.e;
            if (activityUserInfoModifyBinding == null) {
                r.z("_binding");
                activityUserInfoModifyBinding = null;
            }
            activityUserInfoModifyBinding.rvPhotos.i();
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ea  */
    @CoreEvent(coreClientClass = IPhotoCoreClient.class)
    public final void onPhotoResult(String str, ArrayList<LocalMedia> arrayList) {
        VipDetailInfo vip;
        r.h(str, "requestTag");
        if (r.c(str, ((AbstractMvpActivity) this).TAG)) {
            if (arrayList != null && !arrayList.isEmpty()) {
                int vipGrade = 0;
                if (arrayList.get(0) != null) {
                    LocalMedia localMedia = (LocalMedia) arrayList.get(0);
                    if (localMedia != null) {
                        String availablePath = localMedia.getAvailablePath();
                        if (availablePath.equals(localMedia.getPath())) {
                            String realPath = localMedia.getRealPath();
                            availablePath = (realPath == null || realPath.length() == 0) ? localMedia.getPath() : localMedia.getRealPath();
                            r.e(availablePath);
                        } else {
                            r.e(availablePath);
                        }
                        kotlin.q qVar = null;
                        if (this.d) {
                            getDialogManager().D();
                            IFileCore core = CoreManager.getCore(IFileCore.class);
                            if (core != null) {
                                File file = new File(availablePath);
                                String str2 = ((AbstractMvpActivity) this).TAG;
                                r.g(str2, "TAG");
                                core.upload(file, (String) null, str2, 1);
                                qVar = kotlin.q.a;
                            }
                        } else {
                            int i = this.c;
                            if (i != 1 && i != 2) {
                                s2();
                                qVar = kotlin.q.a;
                            } else if (r.c(localMedia.getMimeType(), PictureMimeType.ofGIF())) {
                                VipGradeInfo vipGradeInfo = this.h;
                                if (vipGradeInfo != null) {
                                    int vipGrade2 = vipGradeInfo.getVipGrade();
                                    UserInfo userInfo = this.b;
                                    if (userInfo != null && (vip = userInfo.getVip()) != null) {
                                        vipGrade = vip.getVipGrade();
                                    }
                                    if (vipGrade2 <= vipGrade) { // [ROLE: VIP / CP / Paid]
                                        getDialogManager().D();
                                        IFileCore core2 = CoreManager.getCore(IFileCore.class);
                                        if (core2 != null) {
                                            File file2 = new File(availablePath);
                                            String str3 = ((AbstractMvpActivity) this).TAG;
                                            r.g(str3, "TAG");
                                            core2.upload(file2, (String) null, str3, 1);
                                            qVar = kotlin.q.a;
                                        }
                                    } else {
                                        VipAdDialog vipAdDialogA = VipAdDialog.m.a(this.h, 4);
                                        vipAdDialogA.U5(this);
                                        showDialogFragment(vipAdDialogA);
                                        qVar = kotlin.q.a;
                                    }
                                    if (qVar == null) {
                                        s2();
                                    }
                                } else {
                                    s2();
                                }
                                qVar = kotlin.q.a;
                            } else {
                                getDialogManager().D();
                                IFileCore core3 = CoreManager.getCore(IFileCore.class);
                                if (core3 != null) {
                                    File file3 = new File(availablePath);
                                    String str4 = ((AbstractMvpActivity) this).TAG;
                                    r.g(str4, "TAG");
                                    core3.upload(file3, (String) null, str4, 1);
                                    qVar = kotlin.q.a;
                                }
                            }
                        }
                        if (qVar != null) {
                            return;
                        }
                    }
                    s2();
                    return;
                }
            }
            s2();
        }
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestAddPhoto() {
        toast(getString(R.string.upload_success_wait_review));
        this.c = 0;
        getDialogManager().f();
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestAddPhotoFaith(String str) {
        r.h(str, "msg");
        this.c = 0;
        getDialogManager().f();
        toast(str);
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestDeletePhoto() {
        getDialogManager().f();
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestDeletePhotoFaith(String str) {
        r.h(str, "msg");
        toast(getString(R.string.operate_failed_check_net));
        getDialogManager().f();
        toast(str);
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestReplacePhoto() {
        toast(getString(R.string.upload_success_wait_review));
        this.c = 0;
        getDialogManager().f();
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding = this.e;
        if (activityUserInfoModifyBinding == null) {
            r.z("_binding");
            activityUserInfoModifyBinding = null;
        }
        activityUserInfoModifyBinding.rvPhotos.i();
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestReplacePhotoFaith(String str) {
        r.h(str, "msg");
        this.c = 0;
        getDialogManager().f();
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding = this.e;
        if (activityUserInfoModifyBinding == null) {
            r.z("_binding");
            activityUserInfoModifyBinding = null;
        }
        activityUserInfoModifyBinding.rvPhotos.i();
        toast(str);
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfo(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.getUid() != this.a) {
                userInfo = null;
            }
            if (userInfo != null) {
                getDialogManager().f();
                this.b = userInfo;
                x3(userInfo);
                X2();
                w3();
            }
        }
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfoUpdate(UserInfo userInfo) {
        getDialogManager().f();
        if (userInfo != null) {
            if (userInfo.getUid() != this.a) {
                userInfo = null;
            }
            if (userInfo != null) {
                if (this.d) {
                    this.d = false;
                    toast(getString(R.string.upload_success_wait_review));
                } else {
                    int i = this.c;
                    if (i == 1 || i == 2) {
                        toast(getString(R.string.upload_success_wait_review));
                        this.c = 0;
                        this.d = false;
                    }
                }
                x3(userInfo);
            }
        }
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfoUpdateError(String str) {
        r.h(str, Crop.Extra.ERROR);
        getDialogManager().f();
        ActivityUserInfoModifyBinding activityUserInfoModifyBinding = this.e;
        if (activityUserInfoModifyBinding == null) {
            r.z("_binding");
            activityUserInfoModifyBinding = null;
        }
        activityUserInfoModifyBinding.rvPhotos.i();
        toast(str);
    }

    @CoreEvent(coreClientClass = IFileCoreClient.class)
    public final void onUpload(String str, String str2, int i) {
        IUserCore core;
        r.h(str, "requestTag");
        r.h(str2, "photoUrl");
        if (r.c(str, ((AbstractMvpActivity) this).TAG)) {
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding = null;
            if (this.d) {
                IUserCore core2 = CoreManager.getCore(IUserCore.class);
                UserInfo userInfo = new UserInfo();
                userInfo.setUid(CoreManager.getCore(IAuthCore.class).getCurrentUid());
                userInfo.setAvatar(str2);
                core2.requestUpdateUserInfo(userInfo);
                ActivityUserInfoModifyBinding activityUserInfoModifyBinding2 = this.e;
                if (activityUserInfoModifyBinding2 == null) {
                    r.z("_binding");
                } else {
                    activityUserInfoModifyBinding = activityUserInfoModifyBinding2;
                }
                activityUserInfoModifyBinding.rvPhotos.i();
                return;
            }
            int i2 = this.c;
            if (i2 == 1) {
                IUserCore core3 = CoreManager.getCore(IUserCore.class);
                if (core3 != null) {
                    core3.requestAddPhoto(str2);
                    return;
                }
                return;
            }
            if (i2 == 2) {
                ActivityUserInfoModifyBinding activityUserInfoModifyBinding3 = this.e;
                if (activityUserInfoModifyBinding3 == null) {
                    r.z("_binding");
                } else {
                    activityUserInfoModifyBinding = activityUserInfoModifyBinding3;
                }
                UserPhoto selectUserPhoto = activityUserInfoModifyBinding.rvPhotos.getSelectUserPhoto();
                if (selectUserPhoto == null || (core = CoreManager.getCore(IUserCore.class)) == null) {
                    return;
                }
                core.replacePhoto(selectUserPhoto, str2);
            }
        }
    }

    @CoreEvent(coreClientClass = IFileCoreClient.class)
    public final void onUploadFail(String str, int i) {
        r.h(str, "requestTag");
        if (r.c(str, ((AbstractMvpActivity) this).TAG)) {
            toast(getString(R.string.upload_failed));
            this.d = false;
            this.c = 0;
            getDialogManager().f();
            ActivityUserInfoModifyBinding activityUserInfoModifyBinding = this.e;
            if (activityUserInfoModifyBinding == null) {
                r.z("_binding");
                activityUserInfoModifyBinding = null;
            }
            activityUserInfoModifyBinding.rvPhotos.i();
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    @Override // s6.a
    public void v(TimePickerDialog timePickerDialog, long j2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j2);
        int i = calendar.get(1);
        int i2 = calendar.get(2) + 1;
        int i3 = calendar.get(5);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i);
        sb2.append("-");
        if (i2 < 10) {
            sb2.append(0);
            sb2.append(i2);
        } else {
            sb2.append(i2);
        }
        sb2.append("-");
        if (i3 < 10) {
            sb2.append(0);
            sb2.append(i3);
        } else {
            sb2.append(i3);
        }
        IUserCore core = CoreManager.getCore(IUserCore.class);
        if (core != null) {
            UserInfo userInfo = new UserInfo();
            IAuthCore core2 = CoreManager.getCore(IAuthCore.class);
            userInfo.setUid(core2 != null ? core2.getCurrentUid() : 0L);
            userInfo.setBirthStr(sb2.toString());
            core.requestUpdateUserInfo(userInfo);
        }
    }

    @Override // com.kiyo.mobile.ui.me.user.widget.m1
    public void z() {
        u2();
    }
}