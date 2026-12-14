package com.kiyo.mobile.room.avroom.fragment.prepare;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.IBinder;
import android.text.Editable;
import android.text.Html;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.material.tabs.TabLayout;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.room.RoomFrameActivity;
import com.kiyo.mobile.room.avroom.dialog.background.RoomSelectBackgroundDialog;
import com.kiyo.mobile.room.avroom.dialog.multi.MultiGuestRuleDialog;
import com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment;
import com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog;
import com.kiyo.mobile.room.dialog.prepare.OpenLiveVerifyDialog;
import com.kiyo.mobile.room.dialog.roomModel.RoomModelDialog;
import com.kiyo.mobile.room.dialog.roomModel.RoomModelRuleDialog;
import com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.ui.widget.x;
import com.luck.picture.lib.entity.LocalMedia;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.FragmentLivePreviewBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.prepare.LivePrepareInfo;
import com.tongdaxing.xchat_core.bean.room.prepare.RoomPreviewInfo;
import com.tongdaxing.xchat_core.bean.room.prepare.VideoRoomAuthStatusInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelItemInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelLightInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelUserInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_core.faceu.FaceUnityDownloader;
import com.tongdaxing.xchat_core.faceu.surface.SurfaceSource;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_core.photo.IPhotoCore;
import com.tongdaxing.xchat_core.photo.IPhotoCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import h8.p;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.q;
import kotlin.reflect.j;
import n9.f1;
import n9.j0;
import of.h;
import s7.i;
import vh.l;

@lf.b(VideoRoomDetailPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Domain Role Signals: isRoomOwner
 * Key Role Branches:
 *   - L443 [Host / Master / Slave]: if (!AvRoomDataManager.get().isRoomOwner() || currentRoomInfo.getType() != i) {
 */
public final class LivePreviewFragment extends BaseMvpFragment<com.kiyo.mobile.room.presenter.video.c, VideoRoomDetailPresenter> implements com.kiyo.mobile.room.presenter.video.c, j0 {
    private int g;
    private RoomFrameActivity.a i;
    private List j;
    private int k;
    private int l;
    private long m;
    private List n;
    private int o;
    private int q;
    private int t;
    private int v;
    private boolean y;
    private boolean z;
    static final /* synthetic */ j[] D = {u.f(new MutablePropertyReference1Impl(LivePreviewFragment.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/fragment/prepare/LivePreviewFragmentDelegate;", 0)), u.i(new PropertyReference1Impl(LivePreviewFragment.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/FragmentLivePreviewBinding;", 0))};
    public static final a C = new a(null);
    private final v a = new v();
    private final com.hi.dhl.binding.databind.b b = new com.hi.dhl.binding.databind.b(FragmentLivePreviewBinding.class, this, (l) null, 4, (k) null);
    private final Integer[] c = {0, 1, 2};
    private String d = "";
    private String e = "";
    private boolean f = true;
    private int h = 6;
    private int p = 1;
    private String r = "0";
    private String s = "";
    private int u = 1;
    private String w = "0";
    private String x = "";
    private final kotlin.f A = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: h8.d
        public final Object invoke() {
            return LivePreviewFragment.Z5(this.a);
        }
    });
    private x B = new f();

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final LivePreviewFragment a() {
            return new LivePreviewFragment();
        }

        private a() {
        }
    }

    public static final class b implements TabLayout.OnTabSelectedListener {
        b() {
        }

        public void onTabReselected(TabLayout.Tab tab) {
        }

        public void onTabSelected(TabLayout.Tab tab) {
            LivePreviewFragment livePreviewFragment = LivePreviewFragment.this;
            Typeface typeface = Typeface.DEFAULT_BOLD;
            r.g(typeface, "DEFAULT_BOLD");
            LivePreviewFragment.l6(livePreviewFragment, tab, typeface, 15.0f, 0, 8, null);
            LivePreviewFragment.this.e6(tab != null ? tab.getPosition() : 0);
        }

        public void onTabUnselected(TabLayout.Tab tab) {
            LivePreviewFragment livePreviewFragment = LivePreviewFragment.this;
            Typeface typeface = Typeface.DEFAULT;
            r.g(typeface, "DEFAULT");
            LivePreviewFragment.l6(livePreviewFragment, tab, typeface, 12.0f, 0, 8, null);
        }
    }

    public static final class c implements f1 {
        c() {
        }

        @Override // n9.f1
        public void a() {
            LivePreviewFragment.this.H6();
        }
    }

    public static final class d implements RoomFrameActivity.a {
        d() {
        }

        @Override // com.kiyo.mobile.room.RoomFrameActivity.a
        public void a(MotionEvent motionEvent) {
            Activity activity = LivePreviewFragment.this.getActivity();
            if (activity != null) {
                if (motionEvent == null || motionEvent.getAction() != 0) {
                    activity = null;
                }
                if (activity != null) {
                    LivePreviewFragment livePreviewFragment = LivePreviewFragment.this;
                    View currentFocus = activity.getCurrentFocus();
                    r.e(motionEvent);
                    if (livePreviewFragment.m6(currentFocus, motionEvent)) {
                        View currentFocus2 = activity.getCurrentFocus();
                        livePreviewFragment.j6(currentFocus2 != null ? currentFocus2.getWindowToken() : null);
                    }
                }
            }
        }
    }

    public static final class e implements i {
        e() {
        }

        @Override // s7.i
        public void a(String str, String str2) {
            r.h(str, "id");
            r.h(str2, "picUrl");
            LivePreviewFragment.this.r = str;
            LivePreviewFragment.this.s = str2;
            LivePreviewFragment.this.F6();
        }
    }

    public static final class f extends x {
        f() {
        }

        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            AppCompatTextView appCompatTextView = LivePreviewFragment.this.h6().tvLimit;
            kotlin.jvm.internal.x xVar = kotlin.jvm.internal.x.a;
            String str = String.format("%s/15", Arrays.copyOf(new Object[]{Integer.valueOf(charSequence != null ? charSequence.length() : 0)}, 1));
            r.g(str, "format(...)");
            appCompatTextView.setText(str);
        }
    }

    public static final void A6(LivePreviewFragment livePreviewFragment, View view) {
        livePreviewFragment.showDialogFragment((DialogFragment) LiveRoomFaceUnityDialog.i.a());
    }

    private final void B6() {
        String string;
        Editable text = h6().etLiveTitle.getText();
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        String str = string;
        int multiSeatsCount = h6().seatsView.getMultiSeatsCount();
        RtcEngineManager rtcEngineManager = RtcEngineManager.get();
        LivePrepareInfo livePrepareInfoG6 = g6(this.h);
        rtcEngineManager.setAudioOrganization(livePrepareInfoG6 != null ? livePrepareInfoG6.getVideoChannel() : 6);
        C6();
        p pVarI6 = i6();
        if (pVarI6 != null) {
            pVarI6.o0(StringUtils.isNotEmpty(this.e) ? this.e : this.d, str, this.h, this.g == 0 ? this.f : false, multiSeatsCount);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008b  */
    private final void C6() {
        RoomModelItemInfo roomModelItemInfo;
        String str;
        String str2;
        String str3;
        List list;
        AvRoomDataManager avRoomDataManager = AvRoomDataManager.get();
        RoomPreviewInfo roomPreviewInfo = new RoomPreviewInfo();
        if (this.y) {
            roomPreviewInfo.setRoomMode(this.o);
            roomPreviewInfo.setLightMode(this.p);
            roomPreviewInfo.setSeats(this.q);
        } else {
            roomPreviewInfo.setRoomMode(this.t);
            roomPreviewInfo.setLightMode(this.u);
            roomPreviewInfo.setSeats(this.v);
        }
        if (this.z) {
            roomPreviewInfo.setBackPic(this.r);
            roomPreviewInfo.setBackPicUrl(this.s);
        } else {
            roomPreviewInfo.setBackPic(this.w);
            roomPreviewInfo.setBackPicUrl(this.x);
        }
        if (roomPreviewInfo.getRoomMode() > 0 && roomPreviewInfo.getRoomMode() != 1) {
            List list2 = this.n;
            RoomModelLightInfo roomModelLightInfo = null;
            if (list2 != null) {
                List arrayList = new ArrayList();
                for (Object obj : list2) {
                    if (((RoomModelItemInfo) obj).roomMode == roomPreviewInfo.getRoomMode()) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.size() <= 0) {
                    arrayList = null;
                }
                if (arrayList != null) {
                    roomModelItemInfo = (RoomModelItemInfo) arrayList.get(0);
                } else {
                    roomModelItemInfo = null;
                }
            } else {
                roomModelItemInfo = null;
            }
            if (roomModelItemInfo != null && (list = roomModelItemInfo.lightInfos) != null) {
                List arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    if (((RoomModelLightInfo) obj2).lightMode == this.p) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.size() <= 0) {
                    arrayList2 = null;
                }
                if (arrayList2 != null) {
                    roomModelLightInfo = (RoomModelLightInfo) arrayList2.get(0);
                }
            }
            String str4 = "";
            if (roomModelLightInfo != null) {
                String str5 = roomModelLightInfo.roomModeVggUrl;
                if (str5 == null) {
                    str5 = "";
                }
                roomPreviewInfo.setRoomModeVggUrl(str5);
                String str6 = roomModelLightInfo.roomModeVapUrl;
                if (str6 == null) {
                    str6 = "";
                }
                roomPreviewInfo.setRoomModeVapUrl(str6);
                String str7 = roomModelLightInfo.roomModePicUrl;
                roomPreviewInfo.setRoomModePicUrl(str7 != null ? str7 : "");
            } else {
                if (roomModelItemInfo == null || (str = roomModelItemInfo.roomModeVggUrl) == null) {
                    str = "";
                }
                roomPreviewInfo.setRoomModeVggUrl(str);
                if (roomModelItemInfo == null || (str2 = roomModelItemInfo.roomModeVapUrl) == null) {
                    str2 = "";
                }
                roomPreviewInfo.setRoomModeVapUrl(str2);
                if (roomModelItemInfo != null && (str3 = roomModelItemInfo.roomModePicUrl) != null) {
                    str4 = str3;
                }
                roomPreviewInfo.setRoomModePicUrl(str4);
            }
        }
        avRoomDataManager.setPreViewRoomInfo(roomPreviewInfo);
    }

    private final void D6(LivePrepareInfo livePrepareInfo) {
        String str = this.e;
        if (str == null || str.length() == 0) {
            String avatar = livePrepareInfo.getAvatar();
            r.g(avatar, "getAvatar(...)");
            this.d = avatar;
            h.j(h6().ivCover, livePrepareInfo.getAvatar(), true, 0, this.k, 4, (Object) null);
        }
        G6();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    private final void G6() {
        boolean z;
        Group group = h6().gAudio;
        if (this.g != 2) {
            z = false;
        } else {
            LivePrepareInfo livePrepareInfoG6 = g6(this.h);
            if ((livePrepareInfoG6 != null ? livePrepareInfoG6.getRoomId() : 0L) > 0) {
                z = true;
            } else {
                z = false;
            }
        }
        com.tongdaxing.erban.libcommon.ext.b.m(group, z);
        if (this.g == 2) {
            F6();
        } else {
            h6().animateAudioBg.setVisibility(8);
            h6().ivAudioBg.setVisibility(8);
        }
    }

    public final void H6() {
        RoomModelDialog.a aVar = RoomModelDialog.B;
        RoomModelUserInfo roomModelUserInfo = new RoomModelUserInfo();
        roomModelUserInfo.setRoomId(this.m);
        roomModelUserInfo.setRoomMode(this.o);
        roomModelUserInfo.setSeatCount(this.q);
        roomModelUserInfo.setRoomOwner(true);
        roomModelUserInfo.setRoomOpen(false);
        roomModelUserInfo.setUpdate(false);
        RoomModelDialog roomModelDialogA = aVar.a(roomModelUserInfo);
        roomModelDialogA.S5(this);
        showDialogFragment((DialogFragment) roomModelDialogA);
    }

    public static final ArrayList Z5(final LivePreviewFragment livePreviewFragment) {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new uf.a(livePreviewFragment.getString(R.string.take_pic_upload), new uf.a.a() { // from class: h8.e
            public final void onClick() {
                LivePreviewFragment.a6(this.a);
            }
        }));
        arrayList.add(new uf.a(livePreviewFragment.getString(R.string.local_album), new uf.a.a() { // from class: h8.f
            public final void onClick() {
                LivePreviewFragment.b6(this.a);
            }
        }));
        return arrayList;
    }

    public static final void a6(LivePreviewFragment livePreviewFragment) {
        IPhotoCore core = CoreManager.getCore(IPhotoCore.class);
        if (core != null) {
            core.pickFromCameraWithCrop(livePreviewFragment.getContext(), 1, 1, ((AbstractMvpFragment) livePreviewFragment).TAG);
        }
    }

    public static final void b6(LivePreviewFragment livePreviewFragment) {
        IPhotoCore core = CoreManager.getCore(IPhotoCore.class);
        if (core != null) {
            core.pickFromGalleryWithCrop(livePreviewFragment.getContext(), 1, 1, ((AbstractMvpFragment) livePreviewFragment).TAG);
        }
    }

    private final void c6(List list) {
        this.j = list;
        LogUtil.i("LivePrepareFragment", "setupPrepare -- soloVideoLiveChannel : " + list);
        LivePrepareInfo livePrepareInfoG6 = g6(3);
        if (livePrepareInfoG6 != null) {
            long roomId = livePrepareInfoG6.getRoomId();
            this.m = roomId;
            if (roomId > 0) {
                getMvpPresenter().o1(String.valueOf(this.m));
            }
            String backPic = livePrepareInfoG6.getBackPic();
            r.g(backPic, "getBackPic(...)");
            this.r = backPic;
            String backPicUrl = livePrepareInfoG6.getBackPicUrl();
            r.g(backPicUrl, "getBackPicUrl(...)");
            this.s = backPicUrl;
            String backPic2 = livePrepareInfoG6.getBackPic();
            r.g(backPic2, "getBackPic(...)");
            this.w = backPic2;
            String backPicUrl2 = livePrepareInfoG6.getBackPicUrl();
            r.g(backPicUrl2, "getBackPicUrl(...)");
            this.x = backPicUrl2;
        }
        FaceUnityDownloader.INSTANCE.downLoadFaceBundle();
        LivePrepareInfo livePrepareInfoG7 = g6(this.h);
        if (livePrepareInfoG7 != null) {
            RtcEngineManager.get().setAudioOrganization(livePrepareInfoG7.getVideoChannel());
            RtcEngineManager.get().configLivePreviewEngine(livePrepareInfoG7.getRoomType());
            D6(livePrepareInfoG7);
        }
        h6().tvLianMicro.setSelected(this.f);
    }

    private final void d6(int i) {
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo != null) {
            if (!AvRoomDataManager.get().isRoomOwner() || currentRoomInfo.getType() != i) { // [ROLE: Host / Master / Slave]
                currentRoomInfo = null;
            }
            if (currentRoomInfo != null) {
                toast(getString(R.string.already_live_current_room));
                return;
            }
        }
        String str = StringUtils.isNotEmpty(this.e) ? this.e : this.d;
        Editable text = h6().etLiveTitle.getText();
        String string = text != null ? text.toString() : null;
        getDialogManager().D();
        getMvpPresenter().y1(str, string, i);
    }

    public final void e6(int i) {
        LivePrepareInfo livePrepareInfoG6;
        this.l = i;
        h6().seatsView.c(this.c[i].intValue());
        int iN6 = n6(this.c[i].intValue());
        com.tongdaxing.erban.libcommon.ext.b.m(h6().tvLianMicro, iN6 == 0);
        com.tongdaxing.erban.libcommon.ext.b.m(h6().tvMultiRule, iN6 == 1);
        com.tongdaxing.erban.libcommon.ext.b.m(h6().tvBeauty, iN6 != 2);
        com.tongdaxing.erban.libcommon.ext.b.m(h6().tvCameraFlip, iN6 != 2);
        List list = this.j;
        if (list != null) {
            if (list.isEmpty() || i < 0 || i >= list.size()) {
                list = null;
            }
            if (list == null || ((LivePrepareInfo) list.get(this.c[i].intValue())) == null || (livePrepareInfoG6 = g6(this.h)) == null) {
                return;
            }
            D6(livePrepareInfoG6);
        }
    }

    private final List f6() {
        return (List) this.A.getValue();
    }

    private final LivePrepareInfo g6(int i) {
        if (!tf.a.b(this.j)) {
            return null;
        }
        List<LivePrepareInfo> list = this.j;
        r.e(list);
        for (LivePrepareInfo livePrepareInfo : list) {
            if (livePrepareInfo.getRoomType() == i) {
                return livePrepareInfo;
            }
        }
        return null;
    }

    public final FragmentLivePreviewBinding h6() {
        return (FragmentLivePreviewBinding) this.b.g(this, D[1]);
    }

    public final Boolean j6(IBinder iBinder) {
        FragmentActivity activity = getActivity();
        Object systemService = activity != null ? activity.getSystemService("input_method") : null;
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            if (iBinder == null) {
                inputMethodManager = null;
            }
            if (inputMethodManager != null) {
                return Boolean.valueOf(inputMethodManager.hideSoftInputFromWindow(iBinder, 2));
            }
        }
        return null;
    }

    private final void k6(TabLayout.Tab tab, Typeface typeface, float f2, int i) {
        View customView;
        AppCompatTextView appCompatTextViewFindViewById;
        if (tab == null || (customView = tab.getCustomView()) == null || (appCompatTextViewFindViewById = customView.findViewById(R.id.tv_name_ind)) == null) {
            return;
        }
        appCompatTextViewFindViewById.setTextSize(f2);
        appCompatTextViewFindViewById.setTypeface(typeface);
        if (i == 0) {
            return;
        }
        appCompatTextViewFindViewById.setText(getString(i));
    }

    static /* synthetic */ void l6(LivePreviewFragment livePreviewFragment, TabLayout.Tab tab, Typeface typeface, float f2, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            f2 = 12.0f;
        }
        if ((i2 & 8) != 0) {
            i = 0;
        }
        livePreviewFragment.k6(tab, typeface, f2, i);
    }

    public final boolean m6(View view, MotionEvent motionEvent) {
        if (!(view instanceof EditText)) {
            return false;
        }
        int[] iArr = {0, 0};
        EditText editText = (EditText) view;
        editText.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        return motionEvent.getX() <= ((float) i) || motionEvent.getX() >= ((float) (editText.getWidth() + i)) || motionEvent.getY() <= ((float) i2) || motionEvent.getY() >= ((float) (editText.getHeight() + i2));
    }

    private final int n6(int i) {
        if (i == 0) {
            this.g = 0;
            this.h = 6;
        } else if (i == 1) {
            this.g = 1;
            this.h = 8;
        } else if (i == 2) {
            this.g = 2;
            this.h = 3;
        }
        return this.g;
    }

    public static final void p6(LivePreviewFragment livePreviewFragment, long j) {
        livePreviewFragment.getDialogManager().D();
        livePreviewFragment.getMvpPresenter().J(j);
    }

    public static final void q6(LivePreviewFragment livePreviewFragment) {
        CommonWebViewActivity.a aVar = CommonWebViewActivity.C;
        Context context = livePreviewFragment.mContext;
        r.g(context, "mContext");
        aVar.b(context, BaseUrl.getAnchorAuthenticationUrl());
        FragmentActivity activity = livePreviewFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void r6(LivePreviewFragment livePreviewFragment, View view) {
        livePreviewFragment.f = !livePreviewFragment.h6().tvLianMicro.isSelected();
        livePreviewFragment.h6().tvLianMicro.setSelected(livePreviewFragment.f);
    }

    public static final void s6(LivePreviewFragment livePreviewFragment, View view) {
        int i = livePreviewFragment.o;
        if (i > 0 && i != 1) {
            ToastUtils.u(R.string.room_model_cant_set_background);
            return;
        }
        RoomSelectBackgroundDialog roomSelectBackgroundDialogA = RoomSelectBackgroundDialog.v.a(livePreviewFragment.m, livePreviewFragment.r);
        roomSelectBackgroundDialogA.m6(livePreviewFragment.new e());
        livePreviewFragment.showDialogFragment((DialogFragment) roomSelectBackgroundDialogA);
    }

    public static final void t6(LivePreviewFragment livePreviewFragment, View view) {
        FirebaseStatisticManager.onFirebaseEvent("click_room_mode_count");
        livePreviewFragment.H6();
    }

    public static final void u6(LivePreviewFragment livePreviewFragment, View view) {
        livePreviewFragment.showDialogFragment((DialogFragment) MultiGuestRuleDialog.b.a());
    }

    public static final void v6(LivePreviewFragment livePreviewFragment, View view) {
        livePreviewFragment.finish();
    }

    public static final void w6(View view) {
        RtcEngineManager.get().switchCamera();
    }

    public static final void x6(LivePreviewFragment livePreviewFragment, View view) {
        livePreviewFragment.getDialogManager().s(livePreviewFragment.f6(), livePreviewFragment.getString(R.string.cancel), false);
    }

    public static final void y6(LivePreviewFragment livePreviewFragment, View view) {
        CommonWebViewActivity.a aVar = CommonWebViewActivity.C;
        Context context = livePreviewFragment.mContext;
        r.g(context, "mContext");
        aVar.b(context, BaseUrl.getUserAgreementUrl());
    }

    public static final void z6(LivePreviewFragment livePreviewFragment, View view) {
        livePreviewFragment.d6(livePreviewFragment.h);
    }

    @Override // com.kiyo.mobile.room.presenter.video.c
    public void B4() {
        this.e = "";
        LivePrepareInfo livePrepareInfoG6 = g6(this.h);
        if (livePrepareInfoG6 != null) {
            String avatar = livePrepareInfoG6.getAvatar();
            r.g(avatar, "getAvatar(...)");
            this.d = avatar;
            h.j(h6().ivCover, livePrepareInfoG6.getAvatar(), true, 0, this.k, 4, (Object) null);
        }
    }

    public final void E6(p pVar) {
        this.a.b(this, D[0], pVar);
    }

    protected final void F6() {
        RoomModelItemInfo roomModelItemInfo;
        int i = this.o;
        if (i <= 0 || i == 1) {
            h6().animateAudioBg.setVisibility(8);
            h6().ivAudioBg.setVisibility(0);
            if (StringUtils.isNotEmpty(this.s)) {
                h.e(h6().ivAudioBg, this.s, Dimens.HD_360_W, Dimens.HD_640_H, R.mipmap.ic_live_prepare_audio_background);
                return;
            } else {
                h.y(h6().ivAudioBg, R.mipmap.ic_live_prepare_audio_background);
                return;
            }
        }
        List list = this.n;
        if (list != null) {
            List arrayList = new ArrayList();
            for (Object obj : list) {
                if (((RoomModelItemInfo) obj).roomMode == this.o) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() <= 0) {
                arrayList = null;
            }
            if (arrayList == null || (roomModelItemInfo = (RoomModelItemInfo) arrayList.get(0)) == null) {
                return;
            }
            String str = roomModelItemInfo.roomModeVapUrl;
            String str2 = roomModelItemInfo.roomModeVggUrl;
            String str3 = roomModelItemInfo.roomModePicUrl;
            if (StringUtils.isNotEmpty(str) || StringUtils.isNotEmpty(str2)) {
                h6().animateAudioBg.setVisibility(0);
                h6().ivAudioBg.setVisibility(8);
                h6().animateAudioBg.w(str, str2, null, null, null);
                q qVar = q.a;
                return;
            }
            h6().animateAudioBg.setVisibility(8);
            h6().ivAudioBg.setVisibility(0);
            if (StringUtils.isNotEmpty(str3)) {
                h.e(h6().ivAudioBg, str3, Dimens.HD_360_W, Dimens.HD_640_H, R.mipmap.ic_live_prepare_audio_background);
            } else if (StringUtils.isNotEmpty(this.s)) {
                h.e(h6().ivAudioBg, this.s, Dimens.HD_360_W, Dimens.HD_640_H, R.mipmap.ic_live_prepare_audio_background);
            } else {
                h.y(h6().ivAudioBg, R.mipmap.ic_live_prepare_audio_background);
            }
        }
    }

    @Override // com.kiyo.mobile.room.presenter.video.c
    public void G1(List list) {
        if (list != null && !list.isEmpty()) {
            c6(list);
        } else {
            toast(getString(R.string.return_data_error));
            finish();
        }
    }

    @Override // com.kiyo.mobile.room.presenter.video.c
    public void M1(boolean z) {
        this.y = z;
        if (this.o != 1 || r.c(this.r, this.w)) {
            B6();
        } else {
            getMvpPresenter().E1(3, this.r);
        }
    }

    @Override // n9.j0
    public void N1() {
    }

    @Override // com.kiyo.mobile.room.presenter.video.c
    public void b0(String str, String str2, int i, VideoRoomAuthStatusInfo videoRoomAuthStatusInfo) {
        if (videoRoomAuthStatusInfo != null) {
            if (((videoRoomAuthStatusInfo.realNameStatus == 1 && videoRoomAuthStatusInfo.laborUnionStatus == 1) ? videoRoomAuthStatusInfo : null) != null) {
                getDialogManager().D();
                VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
                String str3 = StringUtils.isNotEmpty(this.e) ? this.e : this.d;
                Editable text = h6().etLiveTitle.getText();
                mvpPresenter.y1(str3, text != null ? text.toString() : null, i);
                return;
            }
        }
        FirebaseStatisticManager.onFirebaseEvent("live_apply_show_dialog");
        showDialogFragment((DialogFragment) OpenLiveVerifyDialog.e.a(videoRoomAuthStatusInfo != null ? videoRoomAuthStatusInfo.realNameStatus : -1, videoRoomAuthStatusInfo != null ? videoRoomAuthStatusInfo.laborUnionStatus : -1));
    }

    @Override // com.kiyo.mobile.room.presenter.video.c
    public void g0(int i) {
        if (i != 3) {
            B6();
            return;
        }
        int i2 = this.o;
        if (i2 != this.t || this.q != this.v) {
            getMvpPresenter().A1(String.valueOf(this.m), this.o, this.q);
        } else if (i2 != 1 || r.c(this.r, this.w)) {
            B6();
        } else {
            getMvpPresenter().E1(3, this.r);
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return R.layout.fragment_live_preview;
    }

    @Override // n9.j0
    public void h5(int i) {
        if (i != BaseUrl.ROOM_MODEL_RULE_TYPE_NORMAL) {
            showDialogFragment(RoomModelRuleDialog.a6(i));
            return;
        }
        RoomModelRuleDialog roomModelRuleDialogA6 = RoomModelRuleDialog.a6(i);
        roomModelRuleDialogA6.W5(new c());
        showDialogFragment(roomModelRuleDialogA6);
    }

    public final p i6() {
        return (p) this.a.a(this, D[0]);
    }

    public void initiate() {
        SurfaceSource.INSTANCE.setFaceUnity(h6().localVideoView);
        TabLayout tabLayout = h6().tabLayout;
        tabLayout.addTab(tabLayout.newTab().setCustomView(R.layout.layout_widget_render_indicator_view));
        tabLayout.addTab(tabLayout.newTab().setCustomView(R.layout.layout_widget_render_indicator_view));
        tabLayout.addTab(tabLayout.newTab().setCustomView(R.layout.layout_widget_render_indicator_view));
        TabLayout.Tab tabAt = tabLayout.getTabAt(0);
        Typeface typeface = Typeface.DEFAULT_BOLD;
        r.g(typeface, "DEFAULT_BOLD");
        k6(tabAt, typeface, 15.0f, R.string.live_prepare_solo_live);
        TabLayout.Tab tabAt2 = tabLayout.getTabAt(1);
        Typeface typeface2 = Typeface.DEFAULT;
        r.g(typeface2, "DEFAULT");
        k6(tabAt2, typeface2, 12.0f, R.string.live_prepare_multi_live);
        TabLayout.Tab tabAt3 = tabLayout.getTabAt(2);
        r.g(typeface2, "DEFAULT");
        k6(tabAt3, typeface2, 12.0f, R.string.live_prepare_audio_live);
        tabLayout.addOnTabSelectedListener(new b());
        getDialogManager().F(getString(R.string.waiting_text), false);
        getMvpPresenter().p1();
        h6().tvAgreement.setText(Html.fromHtml(getString(R.string.live_agreement)));
    }

    @Override // com.kiyo.mobile.room.presenter.video.c
    public void j0() {
        com.tongdaxing.erban.libcommon.ext.b.l(h6().ivCoverWarn);
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void j3() {
        d6(this.h);
    }

    @Override // com.kiyo.mobile.room.presenter.video.c
    public void m5() {
        h6().etLiveTitle.setText("");
    }

    public void o6(final long j) {
        getDialogManager().z(getString(R.string.already_live_should_close_check_result), true, new vf.g.c() { // from class: h8.a
            public final void a() {
                LivePreviewFragment.p6(this.a, j);
            }
        });
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onDestroyView() {
        RoomFrameActivity activity = getActivity();
        RoomFrameActivity roomFrameActivity = activity instanceof RoomFrameActivity ? activity : null;
        if (roomFrameActivity != null) {
            roomFrameActivity.n2(this.i);
        }
        h6().etLiveTitle.removeTextChangedListener(this.B);
        h6().tabLayout.clearOnTabSelectedListeners();
        this.B = null;
        this.i = null;
        super.onDestroyView();
    }

    @Override // com.kiyo.mobile.room.presenter.video.c
    public void onGetRoomModelInfoResult(RoomModelInfo roomModelInfo) {
        if (roomModelInfo != null) {
            int i = roomModelInfo.selectedRoomMode;
            this.o = i;
            int i2 = roomModelInfo.lightMode;
            this.p = i2;
            int i3 = roomModelInfo.seats;
            this.q = i3;
            this.n = roomModelInfo.modeInfoList;
            this.t = i;
            this.u = i2;
            this.v = i3;
        }
        G6();
    }

    public void onPause() {
        super.onPause();
        RtcEngineManager.get().startPreview(false);
    }

    @CoreEvent(coreClientClass = IPhotoCoreClient.class)
    public final void onPhotoCancel() {
    }

    @CoreEvent(coreClientClass = IPhotoCoreClient.class)
    public final void onPhotoResult(String str, ArrayList<LocalMedia> arrayList) {
        r.h(str, "requestTag");
        if (r.c(str, ((AbstractMvpFragment) this).TAG)) {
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
            String str2 = ((AbstractMvpFragment) this).TAG;
            r.g(str2, "TAG");
            core.upload(file, (String) null, str2, 1);
        }
    }

    public void onResume() {
        super.onResume();
        RtcEngineManager.get().startPreview(true);
    }

    public void onSetListener() {
        h6().toolbar.setOnBackBtnListener(new View.OnClickListener() { // from class: h8.g
            public final void onClick(View view) {
                LivePreviewFragment.v6(this.a, view);
            }
        });
        h6().tvCameraFlip.setOnClickListener(new View.OnClickListener() { // from class: h8.h
            public final void onClick(View view) {
                LivePreviewFragment.w6(view);
            }
        });
        h6().ivCover.setOnClickListener(new View.OnClickListener() { // from class: h8.i
            public final void onClick(View view) {
                LivePreviewFragment.x6(this.a, view);
            }
        });
        h6().tvAgreement.setOnClickListener(new View.OnClickListener() { // from class: h8.j
            public final void onClick(View view) {
                LivePreviewFragment.y6(this.a, view);
            }
        });
        h6().etLiveTitle.addTextChangedListener(this.B);
        h6().tvStartLive.setOnClickListener(new View.OnClickListener() { // from class: h8.k
            public final void onClick(View view) {
                LivePreviewFragment.z6(this.a, view);
            }
        });
        h6().tvBeauty.setOnClickListener(new View.OnClickListener() { // from class: h8.l
            public final void onClick(View view) {
                LivePreviewFragment.A6(this.a, view);
            }
        });
        h6().tvLianMicro.setOnClickListener(new View.OnClickListener() { // from class: h8.m
            public final void onClick(View view) {
                LivePreviewFragment.r6(this.a, view);
            }
        });
        h6().tvRoomBackground.setOnClickListener(new View.OnClickListener() { // from class: h8.n
            public final void onClick(View view) {
                LivePreviewFragment.s6(this.a, view);
            }
        });
        h6().tvRoomMode.setOnClickListener(new View.OnClickListener() { // from class: h8.o
            public final void onClick(View view) {
                LivePreviewFragment.t6(this.a, view);
            }
        });
        this.i = new d();
        RoomFrameActivity activity = getActivity();
        RoomFrameActivity roomFrameActivity = activity instanceof RoomFrameActivity ? activity : null;
        if (roomFrameActivity != null) {
            roomFrameActivity.e2(this.i);
        }
        h6().tvMultiRule.setOnClickListener(new View.OnClickListener() { // from class: h8.b
            public final void onClick(View view) {
                LivePreviewFragment.u6(this.a, view);
            }
        });
    }

    @CoreEvent(coreClientClass = IFileCoreClient.class)
    public final void onUpload(String str, String str2, int i) {
        r.h(str, "requestTag");
        if (r.c(str, ((AbstractMvpFragment) this).TAG)) {
            getDialogManager().f();
            if (str2 == null) {
                str2 = "";
            }
            this.e = str2;
            h6().ivCoverWarn.setVisibility(8);
            h.j(h6().ivCover, this.e, true, 0, this.k, 4, (Object) null);
        }
    }

    @CoreEvent(coreClientClass = IFileCoreClient.class)
    public final void onUploadFail(String str, int i) {
        r.h(str, "requestTag");
        if (r.c(str, ((AbstractMvpFragment) this).TAG)) {
            getDialogManager().f();
            toast(getString(R.string.upload_failed));
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onViewCreated(View view, Bundle bundle) {
        r.h(view, "view");
        super.onViewCreated(view, bundle);
        UserInfo currentUserInfo = getMvpPresenter().getCurrentUserInfo();
        this.k = currentUserInfo != null ? currentUserInfo.getGender() : 0;
    }

    @Override // n9.j0
    public void p(int i, int i2) {
        Log.d("测试点击", "房间模式 --> roomMode:" + i + ", seats:" + i2);
        boolean z = this.o != i;
        this.o = i;
        this.q = i2;
        if (z) {
            G6();
        }
    }

    @Override // com.kiyo.mobile.room.presenter.video.c
    public void q(String str) {
        getDialogManager().x(str, getString(R.string.confirm_to_verify), getString(R.string.cancel), false, new vf.g.c() { // from class: h8.c
            public final void a() {
                LivePreviewFragment.q6(this.a);
            }
        });
    }

    @Override // com.kiyo.mobile.room.presenter.video.c
    public /* bridge */ /* synthetic */ void u1(Long l) {
        o6(l.longValue());
    }

    @Override // com.kiyo.mobile.room.presenter.video.c
    public void z1(boolean z) {
        this.z = z;
        B6();
    }
}