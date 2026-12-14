package com.kiyo.mobile.room.avroom.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity;
import com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog;
import com.kiyo.mobile.room.dialog.roomModel.RoomModelDialog;
import com.kiyo.mobile.room.dialog.roomModel.RoomModelRuleDialog;
import com.kyleduo.switchbutton.SwitchButton;
import com.luck.picture.lib.entity.LocalMedia;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityRoomSettingBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelItemInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelUserInfo;
import com.tongdaxing.xchat_core.bean.room.settings.AudienceRoomConfig;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.manager.config.AudienceConfigManager;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.photo.IPhotoCore;
import com.tongdaxing.xchat_core.photo.IPhotoCoreClient;
import com.tongdaxing.xchat_core.room.presenter.RoomSettingsPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomSettingView;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import io.reactivex.subjects.PublishSubject;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.q;
import kotlin.reflect.j;
import n9.f1;
import n9.j0;
import vh.l;

@lf.b(RoomSettingsPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Self / Owner View Signals: settings
 * Domain Role Signals: MultiMicroApplySettingsDialog, isRoomOwner
 */
public final class RoomSettingsActivity extends BaseMvpActivity<IRoomSettingView, RoomSettingsPresenter> implements IRoomSettingView, j0 {
    private final f a;
    private final com.hi.dhl.binding.databind.a b;
    private RoomInfo c;
    private String d;
    private int e;
    private String f;
    private io.reactivex.disposables.b g;
    private final f h;
    static final /* synthetic */ j[] j = {u.i(new PropertyReference1Impl(RoomSettingsActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityRoomSettingBinding;", 0))};
    public static final a i = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            context.startActivity(new Intent(context, RoomSettingsActivity.class));
        }

        private a() {
        }
    }

    public static final class b implements f1 {
        b() {
        }

        @Override // n9.f1
        public void a() {
            RoomSettingsActivity.this.R2();
        }
    }

    public RoomSettingsActivity() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = g.a(lazyThreadSafetyMode, new vh.a() { // from class: i7.g0
            public final Object invoke() {
                return RoomSettingsActivity.b2();
            }
        });
        this.b = new com.hi.dhl.binding.databind.a(this, R.layout.activity_room_setting, (l) null, 4, (k) null);
        this.d = "";
        this.e = -1;
        this.f = "";
        this.h = g.a(lazyThreadSafetyMode, new vh.a() { // from class: i7.h0
            public final Object invoke() {
                return RoomSettingsActivity.c2(this.a);
            }
        });
    }

    public static final void A2(RoomSettingsActivity roomSettingsActivity, View view) {
        String backPic;
        RoomSelectBackgroundActivity.a aVar = RoomSelectBackgroundActivity.l;
        RoomInfo roomInfo = roomSettingsActivity.c;
        if (roomInfo == null || (backPic = roomInfo.getBackPic()) == null) {
            backPic = "";
        }
        aVar.a(roomSettingsActivity, backPic);
    }

    public static final void B2(RoomSettingsActivity roomSettingsActivity, View view) {
        roomSettingsActivity.getDialogManager().s(roomSettingsActivity.l2(), roomSettingsActivity.getString(R.string.cancel), false);
    }

    public static final void J2(RoomSettingsActivity roomSettingsActivity) {
        roomSettingsActivity.Q2();
    }

    public static final void L2(RoomSettingsActivity roomSettingsActivity, View view) {
        roomSettingsActivity.h2();
    }

    public static final void M2(RoomSettingsActivity roomSettingsActivity, View view) {
        roomSettingsActivity.h2();
    }

    public static final void N2(RoomSettingsActivity roomSettingsActivity, View view) {
        roomSettingsActivity.h2();
    }

    public static final void O2(RoomSettingsActivity roomSettingsActivity, CompoundButton compoundButton, boolean z) {
        roomSettingsActivity.e = !z ? 1 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void P2(RoomInfo roomInfo) {
        String strValueOf;
        Object[] objArr;
        String strValueOf2;
        Object[] objArr2;
        String title = roomInfo.getTitle();
        String str = roomInfo.roomPwd;
        String backPic = roomInfo.getBackPic();
        boolean z = false;
        if (r.c(String.valueOf(n2().nameEdit.getText()), roomInfo.getTitle())) {
            strValueOf = title;
            objArr = false;
        } else {
            strValueOf = String.valueOf(n2().nameEdit.getText());
            objArr = true;
        }
        if (r.c(String.valueOf(n2().pwdEdit.getText()), roomInfo.getRoomPwd())) {
            strValueOf2 = str;
            objArr2 = false;
        } else {
            strValueOf2 = String.valueOf(n2().pwdEdit.getText());
            objArr2 = true;
        }
        if (!r.c(this.d, roomInfo.getBackPic())) {
            backPic = this.d;
            if (backPic == null) {
                backPic = "";
            }
            z = true;
        }
        String str2 = backPic;
        int i2 = !n2().sbBlockChatZone.isChecked() ? 1 : 0;
        if (objArr2 == true || objArr == true || z || this.e != roomInfo.getGiftEffectSwitch() || i2 != roomInfo.getPublicChatSwitch() || !r.c(this.f, roomInfo.getAvatar())) {
            getDialogManager().D();
            getMvpPresenter().updateRoomInfo(roomInfo, strValueOf, strValueOf2, this.f, str2, this.e, i2);
            boolean zIsChecked = n2().sbRoomEntryInformation.isChecked();
            if (k2().getRoomEntryInformationNotice() != zIsChecked) {
                k2().setRoomEntryInformationNotice(zIsChecked);
                if (zIsChecked) {
                    FirebaseStatisticManager.onFirebaseEvent("click_room_entry_information");
                }
                k2().checkAllNoticeOpenState();
                return;
            }
            return;
        }
        boolean zIsChecked2 = n2().sbRoomEntryInformation.isChecked();
        if (k2().getRoomEntryInformationNotice() == zIsChecked2) {
            toast(getString(R.string.room_setting_no_change));
            return;
        }
        k2().setRoomEntryInformationNotice(zIsChecked2);
        if (zIsChecked2) {
            FirebaseStatisticManager.onFirebaseEvent("click_room_entry_information");
        }
        k2().checkAllNoticeOpenState();
        toast(R.string.save_success);
    }

    private final void Q2() {
        hideIME(n2().nameEdit);
        RoomInfo roomInfo = this.c;
        if (roomInfo != null) {
            P2(roomInfo);
        } else {
            toast("Room info is null or error.");
        }
    }

    public final void R2() {
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        if (roomInfo != null) {
            Number numberValueOf = Long.valueOf(roomInfo.getRoomId());
            if (numberValueOf.longValue() <= 0) {
                numberValueOf = null;
            }
            if (numberValueOf != null) {
                long jLongValue = numberValueOf.longValue();
                RoomModelDialog.a aVar = RoomModelDialog.B;
                RoomModelUserInfo roomModelUserInfo = new RoomModelUserInfo();
                roomModelUserInfo.setRoomId(jLongValue);
                roomModelUserInfo.setRoomMode(-1);
                roomModelUserInfo.setSeatCount(-1);
                roomModelUserInfo.setRoomOwner(AvRoomDataManager.get().isRoomOwner());
                roomModelUserInfo.setRoomOpen(true);
                roomModelUserInfo.setUpdate(true);
                RoomModelDialog roomModelDialogA = aVar.a(roomModelUserInfo);
                roomModelDialogA.S5(this);
                showDialogFragment(roomModelDialogA);
            }
        }
    }

    public static final AudienceRoomConfig b2() {
        AudienceRoomConfig audienceRoomConfig = DemoCache.readAudienceRoomConfig();
        r.g(audienceRoomConfig, "readAudienceRoomConfig(...)");
        return audienceRoomConfig;
    }

    public static final ArrayList c2(final RoomSettingsActivity roomSettingsActivity) {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new uf.a(roomSettingsActivity.getString(R.string.take_pic_upload), new uf.a.a() { // from class: i7.i0
            public final void onClick() {
                RoomSettingsActivity.d2(this.a);
            }
        }));
        arrayList.add(new uf.a(roomSettingsActivity.getString(R.string.local_album), new uf.a.a() { // from class: i7.j0
            public final void onClick() {
                RoomSettingsActivity.e2(this.a);
            }
        }));
        return arrayList;
    }

    public static final void d2(RoomSettingsActivity roomSettingsActivity) {
        IPhotoCore core = CoreManager.getCore(IPhotoCore.class);
        if (core != null) {
            core.pickFromCameraWithCrop(roomSettingsActivity, 1, 1, ((AbstractMvpActivity) roomSettingsActivity).TAG);
        }
    }

    public static final void e2(RoomSettingsActivity roomSettingsActivity) {
        IPhotoCore core = CoreManager.getCore(IPhotoCore.class);
        if (core != null) {
            core.pickFromGalleryWithCrop(roomSettingsActivity, 1, 1, ((AbstractMvpActivity) roomSettingsActivity).TAG);
        }
    }

    private final void h2() {
        RoomInfo roomInfo = this.c;
        Integer numValueOf = roomInfo != null ? Integer.valueOf(roomInfo.getRoomType()) : null;
        if (numValueOf != null && numValueOf.intValue() == 3) {
            FirebaseStatisticManager.onFirebaseEvent("click_room_mode_count");
            R2();
        } else {
            if ((numValueOf != null && numValueOf.intValue() == 6) || numValueOf == null || numValueOf.intValue() != 8) {
                return;
            }
            showDialogFragment(MultiMicroApplySettingsDialog.q.a());
        }
    }

    private final void initiate() {
        String backPic;
        String title;
        CharSequence charSequence;
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        this.c = currentRoomInfo;
        int roomType = currentRoomInfo != null ? currentRoomInfo.getRoomType() : -1;
        if (roomType == 3) {
            com.tongdaxing.erban.libcommon.ext.b.l(n2().rlRoomTopic);
            com.tongdaxing.erban.libcommon.ext.b.l(n2().lineRoomTip);
            AppCompatTextView appCompatTextView = n2().tvRoomModel;
            RoomInfo roomInfo = this.c;
            appCompatTextView.setText(RoomModelItemInfo.getName(roomInfo != null ? roomInfo.getRoomMode() : 0));
        } else if (roomType == 6) {
            com.tongdaxing.erban.libcommon.ext.b.h(n2().gVideo);
            com.tongdaxing.erban.libcommon.ext.b.h(n2().gBg);
            com.tongdaxing.erban.libcommon.ext.b.h(n2().rlRoomTopic);
            com.tongdaxing.erban.libcommon.ext.b.h(n2().lineRoomTip);
        } else if (roomType == 8) {
            com.tongdaxing.erban.libcommon.ext.b.h(n2().gBg);
            com.tongdaxing.erban.libcommon.ext.b.h(n2().rlRoomTopic);
            com.tongdaxing.erban.libcommon.ext.b.h(n2().lineRoomTip);
            RoomInfo roomInfo2 = this.c;
            Integer numValueOf = roomInfo2 != null ? Integer.valueOf(roomInfo2.getSeats()) : null;
            if (numValueOf != null && numValueOf.intValue() == 4) {
                n2().tvRoomModel.setText(getString(R.string.live_prepare_four_seats));
            } else if (numValueOf != null && numValueOf.intValue() == 6) {
                n2().tvRoomModel.setText(getString(R.string.live_prepare_six_seats));
            } else if (numValueOf != null && numValueOf.intValue() == 9) {
                n2().tvRoomModel.setText(getString(R.string.live_prepare_nine_seats));
            }
        }
        RoomInfo roomInfo3 = this.c;
        this.f = roomInfo3 != null ? roomInfo3.getAvatar() : null;
        RoomInfo roomInfo4 = this.c;
        CharSequence charSequence2 = "";
        if (roomInfo4 == null || (backPic = roomInfo4.getBackPic()) == null) {
            backPic = "";
        }
        this.d = backPic;
        AppCompatEditText appCompatEditText = n2().nameEdit;
        RoomInfo roomInfo5 = this.c;
        if (roomInfo5 == null || (title = roomInfo5.getTitle()) == null) {
            title = "";
        }
        appCompatEditText.setText(title);
        AppCompatEditText appCompatEditText2 = n2().pwdEdit;
        RoomInfo roomInfo6 = this.c;
        if (roomInfo6 != null && (charSequence = roomInfo6.roomPwd) != null) {
            charSequence2 = charSequence;
        }
        appCompatEditText2.setText(charSequence2);
        RoomInfo roomInfo7 = this.c;
        this.e = roomInfo7 != null ? roomInfo7.getGiftEffectSwitch() : 1;
        n2().sbSmallGiftEffect.setChecked(this.e == 0);
        SwitchButton switchButton = n2().sbBlockChatZone;
        RoomInfo roomInfo8 = this.c;
        switchButton.setChecked(roomInfo8 != null ? roomInfo8.isOpenedPublicChatSwitch() : false);
        n2().sbRoomEntryInformation.setChecked(k2().getRoomEntryInformationNotice());
    }

    private final AudienceRoomConfig k2() {
        return (AudienceRoomConfig) this.a.getValue();
    }

    private final List l2() {
        return (List) this.h.getValue();
    }

    private final ActivityRoomSettingBinding n2() {
        return (ActivityRoomSettingBinding) this.b.i(this, j[0]);
    }

    public static final q r2(RoomSettingsActivity roomSettingsActivity, RoomEvent roomEvent) {
        if (roomEvent != null) {
            if (roomEvent.getEvent() != 123 && roomEvent.getEvent() != 108) {
                roomEvent = null;
            }
            if (roomEvent != null) {
                roomSettingsActivity.finish();
            }
        }
        return q.a;
    }

    public static final void s2(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void t2() {
        n2().sbSmallGiftEffect.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: i7.k0
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                RoomSettingsActivity.O2(this.a, compoundButton, z);
            }
        });
        n2().rlRoomTip.setOnClickListener(new View.OnClickListener() { // from class: i7.l0
            public final void onClick(View view) {
                RoomSettingsActivity.u2(this.a, view);
            }
        });
        n2().rlRoomTopic.setOnClickListener(new View.OnClickListener() { // from class: i7.m0
            public final void onClick(View view) {
                RoomSettingsActivity.w2(this.a, view);
            }
        });
        n2().bgLayout.setOnClickListener(new View.OnClickListener() { // from class: i7.n0
            public final void onClick(View view) {
                RoomSettingsActivity.A2(this.a, view);
            }
        });
        n2().flAvatarMode.setOnClickListener(new View.OnClickListener() { // from class: i7.a0
            public final void onClick(View view) {
                RoomSettingsActivity.B2(this.a, view);
            }
        });
        n2().toolbar.setOnRightTitleClickListener(new AppToolBar.d() { // from class: i7.b0
            public final void a() {
                RoomSettingsActivity.J2(this.a);
            }
        });
        n2().tvTitleRoomModel.setOnClickListener(new View.OnClickListener() { // from class: i7.c0
            public final void onClick(View view) {
                RoomSettingsActivity.L2(this.a, view);
            }
        });
        n2().tvRoomModel.setOnClickListener(new View.OnClickListener() { // from class: i7.d0
            public final void onClick(View view) {
                RoomSettingsActivity.M2(this.a, view);
            }
        });
        n2().icRoomModel.setOnClickListener(new View.OnClickListener() { // from class: i7.e0
            public final void onClick(View view) {
                RoomSettingsActivity.N2(this.a, view);
            }
        });
        back(n2().toolbar);
    }

    public static final void u2(RoomSettingsActivity roomSettingsActivity, View view) {
        RoomPlayTipActivity.c.a(roomSettingsActivity);
    }

    public static final void w2(RoomSettingsActivity roomSettingsActivity, View view) {
        RoomTopicActivity.f.a(roomSettingsActivity);
    }

    @Override // n9.j0
    public void N1() {
    }

    @Override // n9.j0
    public void h5(int i2) {
        if (i2 != BaseUrl.ROOM_MODEL_RULE_TYPE_NORMAL) {
            showDialogFragment(RoomModelRuleDialog.a6(i2));
            return;
        }
        RoomModelRuleDialog roomModelRuleDialogA6 = RoomModelRuleDialog.a6(i2);
        roomModelRuleDialogA6.W5(new b());
        showDialogFragment(roomModelRuleDialogA6);
    }

    protected void onActivityResult(int i2, int i3, Intent intent) {
        String stringExtra;
        if (i2 == 2 && i3 == 2) {
            if (intent == null || (stringExtra = intent.getStringExtra("SELECT_INDEX")) == null) {
                stringExtra = "";
            }
            if (!StringUtils.isNotEmpty(stringExtra)) {
                stringExtra = "0";
            }
            this.d = stringExtra;
        }
        super.onActivityResult(i2, i3, intent);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PublishSubject chatRoomEventObservable = IMNetEaseManager.get().getChatRoomEventObservable();
        final l lVar = new l() { // from class: i7.z
            public final Object invoke(Object obj) {
                return RoomSettingsActivity.r2(this.a, (RoomEvent) obj);
            }
        };
        this.g = chatRoomEventObservable.t(new ih.g() { // from class: i7.f0
            public final void accept(Object obj) {
                RoomSettingsActivity.s2(lVar, obj);
            }
        });
        initiate();
        t2();
    }

    protected void onDestroy() {
        super.onDestroy();
        io.reactivex.disposables.b bVar = this.g;
        if (bVar != null) {
            if (bVar.isDisposed()) {
                bVar = null;
            }
            if (bVar != null) {
                bVar.dispose();
            }
        }
        this.g = null;
        AudienceConfigManager.bindRoomConfig(k2());
        DemoCache.saveAudienceRoomConfig(k2());
    }

    @CoreEvent(coreClientClass = IPhotoCoreClient.class)
    public final void onPhotoCancel(String str) {
        r.h(str, "requestTag");
    }

    @CoreEvent(coreClientClass = IPhotoCoreClient.class)
    public final void onPhotoResult(String str, ArrayList<LocalMedia> arrayList) {
        r.h(str, "requestTag");
        if (r.c(str, ((AbstractMvpActivity) this).TAG)) {
            if (arrayList == null || arrayList.isEmpty() || arrayList.get(0) == null) {
                toast(getString(R.string.picker_image_error));
                return;
            }
            LocalMedia localMedia = (LocalMedia) arrayList.get(0);
            if (localMedia == null) {
                toast(getString(R.string.picker_image_error));
                return;
            }
            String availablePath = localMedia.getAvailablePath();
            if (availablePath.equals(localMedia.getPath())) {
                String realPath = localMedia.getRealPath();
                availablePath = (realPath == null || realPath.length() == 0) ? localMedia.getPath() : localMedia.getRealPath();
                r.e(availablePath);
            } else {
                r.e(availablePath);
            }
            getDialogManager().D();
            IFileCore core = CoreManager.getCore(IFileCore.class);
            File file = new File(availablePath);
            String str2 = ((AbstractMvpActivity) this).TAG;
            r.g(str2, "TAG");
            core.upload(file, (String) null, str2, 1);
        }
    }

    @CoreEvent(coreClientClass = IFileCoreClient.class)
    public final void onUpload(String str, String str2, int i2) {
        r.h(str, "requestTag");
        if (r.c(str, ((AbstractMvpActivity) this).TAG)) {
            getDialogManager().f();
            if (str2 == null) {
                RoomInfo roomInfo = this.c;
                str2 = roomInfo != null ? roomInfo.getAvatar() : null;
            }
            this.f = str2;
        }
    }

    @CoreEvent(coreClientClass = IFileCoreClient.class)
    public final void onUploadFail(String str, int i2) {
        r.h(str, "requestTag");
        if (r.c(str, ((AbstractMvpActivity) this).TAG)) {
            getDialogManager().f();
            toast(getString(R.string.upload_failed));
        }
    }

    @Override // n9.j0
    public void p(int i2, int i3) {
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    public void updateRoomInfoSuccess(RoomInfo roomInfo) {
        if (roomInfo != null) {
            AvRoomDataManager.get().setRoomInfo(roomInfo);
            this.c = roomInfo;
            initiate();
        }
    }
}