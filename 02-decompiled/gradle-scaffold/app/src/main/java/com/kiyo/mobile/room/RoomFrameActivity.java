package com.kiyo.mobile.room;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.e0;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.room.avroom.activity.RoomFinishedActivity;
import com.kiyo.mobile.room.avroom.activity.VideoRoomMasterFinishedActivity;
import com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment;
import com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment;
import com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment;
import com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterDetailFragment;
import com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterMultiDetailFragment;
import com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment;
import com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment;
import com.kiyo.mobile.room.avroom.other.o;
import com.kiyo.mobile.room.dialog.InputPwdDialogFragment;
import com.kiyo.mobile.room.presenter.frame.RoomFramePresenter;
import com.netease.nim.uikit.R;
import com.netease.nimlib.amazonaws.services.s3.model.InstructionFileId;
import com.tongdaxing.erban.databinding.ActivityRoomBinding;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthClient;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.play.VoiceManager;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import e9.l;
import h8.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.jvm.internal.x;
import kotlin.q;

@lf.b(RoomFramePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: isOwner, getCurrentUserId
 * Key Role Branches:
 *   - L209 [Self vs Other]: if (!AvRoomDataManager.get().isOwner(this.f)) {
 */
public final class RoomFrameActivity extends Hilt_RoomFrameActivity<ga.a, RoomFramePresenter> implements ga.a, p, l {
    private long f;
    private int g;
    private int h;
    private boolean l;
    private int m;
    private ActivityRoomBinding n;
    private LivePreviewFragment o;
    private BaseRoomDetailFragment p;
    private InputPwdDialogFragment q;
    private final f e = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: com.kiyo.mobile.room.a
        public final Object invoke() {
            return RoomFrameActivity.Q1();
        }
    });
    private String i = "";
    private String j = "";
    private String k = "";

    public interface a {
        void a(MotionEvent motionEvent);
    }

    public static final class b implements InputPwdDialogFragment.a {
        b() {
        }

        @Override // com.kiyo.mobile.room.dialog.InputPwdDialogFragment.a
        public void a(String str) {
            r.h(str, "pwd");
            RoomFrameActivity roomFrameActivity = RoomFrameActivity.this;
            o.f(roomFrameActivity, roomFrameActivity.f, RoomFrameActivity.this.g, str, false, null, null, false, 0, false, 1008, null);
        }

        @Override // com.kiyo.mobile.room.dialog.InputPwdDialogFragment.a
        public void b() {
            InputPwdDialogFragment inputPwdDialogFragment = RoomFrameActivity.this.q;
            if (inputPwdDialogFragment != null) {
                inputPwdDialogFragment.dismiss();
            }
            RoomFrameActivity.this.finish();
        }
    }

    private final void H1() {
        e0 e0VarO = getSupportFragmentManager().o();
        r.g(e0VarO, "beginTransaction(...)");
        BaseRoomDetailFragment baseRoomDetailFragment = this.p;
        if (baseRoomDetailFragment != null) {
            r.e(baseRoomDetailFragment);
            e0VarO.r(baseRoomDetailFragment);
        }
        LivePreviewFragment livePreviewFragment = this.o;
        if (livePreviewFragment != null) {
            r.e(livePreviewFragment);
            e0VarO.r(livePreviewFragment);
            this.o = null;
        }
        e0VarO.j();
        this.o = null;
        this.p = null;
    }

    private final void J1(String str) {
        LogUtil.e("room_log ---> IM", str);
        toast(str);
        finish();
    }

    private final List O1() {
        return (List) this.e.getValue();
    }

    public static final ArrayList Q1() {
        return new ArrayList(0);
    }

    public static final void Y1(RoomFrameActivity roomFrameActivity, RoomEvent roomEvent) {
        roomFrameActivity.b2(roomEvent);
    }

    private final void b2(RoomEvent roomEvent) {
        if (roomEvent != null) {
            if (roomEvent.getEvent() == 0) {
                roomEvent = null;
            }
            if (roomEvent != null) {
                int event = roomEvent.getEvent();
                if (event == 1) {
                    dismissDialog();
                    RoomInfo roomInfoK = getMvpPresenter().k();
                    if (roomInfoK != null) {
                        if (this.p == null) {
                            h2();
                        }
                        BaseRoomDetailFragment baseRoomDetailFragment = this.p;
                        if (baseRoomDetailFragment != null) {
                            baseRoomDetailFragment.u7(roomInfoK);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (event == 33) {
                    H1();
                    finish();
                    return;
                }
                if (event != 93) {
                    if (event == 90) {
                        if (!o.g(this.h)) {
                            LogUtil.i("room_log ---> IM", "processImReconnectLoginSuccess >> Im 重连成功 viewType : " + this.h + InstructionFileId.DOT);
                            return;
                        }
                        LogUtil.i("room_log ---> IM", "processImReconnectLoginSuccess >> Im 重连成功 viewType : " + this.h + InstructionFileId.DOT);
                        getMvpPresenter().g(this.f, this.g, this.i, this.j, this.k, this.l, this.m, true);
                        return;
                    }
                    if (event != 91) {
                        return;
                    }
                }
                LogUtil.i("room_log ---> IM", "processImReconnectLoginFail >> Im 重连失败");
                J1(getString(R.string.net_error));
            }
        }
    }

    public static final void c2(RoomFrameActivity roomFrameActivity) {
        roomFrameActivity.finish();
    }

    private final void d2(Intent intent) {
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("ROOM_PWD");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.i = stringExtra;
        String stringExtra2 = intent.getStringExtra("ROOM_COVER");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.j = stringExtra2;
        String stringExtra3 = intent.getStringExtra("ROOM_TITLE");
        this.k = stringExtra3 != null ? stringExtra3 : "";
        this.f = intent.getLongExtra("ROOM_UID", 0L);
        this.g = intent.getIntExtra("ROOM_TYPE", 0);
        this.h = intent.getIntExtra("ROOM_VIEW_TYPE", 0);
        this.m = intent.getIntExtra("ROOM_SEAT_COUNT", 0);
        this.l = intent.getBooleanExtra("ROOM_CONNECT_MIC", false);
        AvRoomDataManager.get().bindRoomUid(this.f);
    }

    private final void h2() {
        BaseRoomDetailFragment baseRoomDetailFragmentA;
        Window window;
        if (!AvRoomDataManager.get().isOwner(this.f)) { // [ROLE: Self vs Other]
            getMvpPresenter().s(this.f);
        }
        if (!DemoCache.readIsCanScreenShoot() && this.g != 3 && (window = getWindow()) != null) {
            window.addFlags(8192);
        }
        int i = this.g;
        ActivityRoomBinding activityRoomBinding = null;
        if (i == 3) {
            baseRoomDetailFragmentA = AudioRoomDetailFragment.p.a(this.f, 3);
        } else if (i == 6) {
            baseRoomDetailFragmentA = getMvpPresenter().n(this.f) ? VideoRoomMasterDetailFragment.w.a(this.f, 6) : VideoRoomSlaveDetailFragment.w.a(this.f, 6, this.j);
        } else if (i != 8) {
            baseRoomDetailFragmentA = null;
        } else {
            baseRoomDetailFragmentA = getMvpPresenter().n(this.f) ? VideoRoomMasterMultiDetailFragment.s.a(this.f, 8, this.m) : VideoRoomSlaveMultiDetailFragment.v.a(this.f, 8, this.j);
        }
        this.p = baseRoomDetailFragmentA;
        if (this.o != null) {
            e0 e0VarO = getSupportFragmentManager().o();
            LivePreviewFragment livePreviewFragment = this.o;
            r.e(livePreviewFragment);
            e0VarO.r(livePreviewFragment).j();
            this.o = null;
        }
        BaseRoomDetailFragment baseRoomDetailFragment = this.p;
        if (baseRoomDetailFragment == null) {
            J1("please update your app version!");
            return;
        }
        e0 e0VarO2 = getSupportFragmentManager().o();
        ActivityRoomBinding activityRoomBinding2 = this.n;
        if (activityRoomBinding2 == null) {
            r.z("_binding");
        } else {
            activityRoomBinding = activityRoomBinding2;
        }
        e0VarO2.s(activityRoomBinding.mainContainer.getId(), baseRoomDetailFragment).j();
    }

    private final void k2() {
        LivePreviewFragment livePreviewFragmentA = LivePreviewFragment.C.a();
        livePreviewFragmentA.E6(this);
        e0 e0VarO = getSupportFragmentManager().o();
        ActivityRoomBinding activityRoomBinding = this.n;
        if (activityRoomBinding == null) {
            r.z("_binding");
            activityRoomBinding = null;
        }
        e0VarO.s(activityRoomBinding.mainContainer.getId(), livePreviewFragmentA).j();
        this.o = livePreviewFragmentA;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003a  */
    private final void l2() {
        q qVar;
        ActivityRoomBinding activityRoomBinding = null;
        if (!o.g(this.h)) {
            ActivityRoomBinding activityRoomBinding2 = this.n;
            if (activityRoomBinding2 == null) {
                r.z("_binding");
            } else {
                activityRoomBinding = activityRoomBinding2;
            }
            activityRoomBinding.placeHolder.C();
            k2();
            return;
        }
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo == null) {
            getMvpPresenter().i(this.f, this.g, this.i, this.j, this.k, this.l, this.m);
            h2();
        } else {
            if (currentRoomInfo.getUid() != this.f || currentRoomInfo.getRoomType() != 3) {
                currentRoomInfo = null;
            }
            if (currentRoomInfo != null) {
                h2();
                BaseRoomDetailFragment baseRoomDetailFragment = this.p;
                if (baseRoomDetailFragment != null) {
                    baseRoomDetailFragment.t7(currentRoomInfo);
                    qVar = q.a;
                } else {
                    qVar = null;
                }
                if (qVar == null) {
                    getMvpPresenter().i(this.f, this.g, this.i, this.j, this.k, this.l, this.m);
                    h2();
                }
            } else {
                getMvpPresenter().i(this.f, this.g, this.i, this.j, this.k, this.l, this.m);
                h2();
            }
        }
        if (AvRoomDataManager.get().hasJoinAgoraChannelSuccess || this.g == 7) {
            ActivityRoomBinding activityRoomBinding3 = this.n;
            if (activityRoomBinding3 == null) {
                r.z("_binding");
            } else {
                activityRoomBinding = activityRoomBinding3;
            }
            activityRoomBinding.placeHolder.C();
            return;
        }
        ActivityRoomBinding activityRoomBinding4 = this.n;
        if (activityRoomBinding4 == null) {
            r.z("_binding");
            activityRoomBinding4 = null;
        }
        activityRoomBinding4.placeHolder.E(this.f, this.g);
        ActivityRoomBinding activityRoomBinding5 = this.n;
        if (activityRoomBinding5 == null) {
            r.z("_binding");
        } else {
            activityRoomBinding = activityRoomBinding5;
        }
        activityRoomBinding.placeHolder.A(this);
    }

    @Override // ga.a
    public void H() {
        getMvpPresenter().j(null);
        RoomInfo roomInfoK = getMvpPresenter().k();
        if (roomInfoK != null) {
            VideoRoomMasterFinishedActivity.b.a(this, roomInfoK.getRoomId(), roomInfoK.getUid(), roomInfoK.getAvatar());
        } else {
            J1("100205 : room is finish -- ");
        }
    }

    @Override // ga.a
    public void V4() {
        InputPwdDialogFragment inputPwdDialogFragment = this.q;
        if (inputPwdDialogFragment != null) {
            r.e(inputPwdDialogFragment);
            if (inputPwdDialogFragment.getDialog() != null) {
                InputPwdDialogFragment inputPwdDialogFragment2 = this.q;
                r.e(inputPwdDialogFragment2);
                Dialog dialog = inputPwdDialogFragment2.getDialog();
                r.e(dialog);
                if (dialog.isShowing()) {
                    InputPwdDialogFragment inputPwdDialogFragment3 = this.q;
                    if (inputPwdDialogFragment3 != null) {
                        inputPwdDialogFragment3.F5();
                        return;
                    }
                    return;
                }
            }
        }
        InputPwdDialogFragment inputPwdDialogFragmentE5 = InputPwdDialogFragment.E5(getString(R.string.input_pwd), getString(R.string.ok), getString(R.string.cancel));
        this.q = inputPwdDialogFragmentE5;
        if (inputPwdDialogFragmentE5 != null) {
            try {
                inputPwdDialogFragmentE5.show(getSupportFragmentManager(), u.b(InputPwdDialogFragment.class).d());
            } catch (Exception e) {
                x xVar = x.a;
                String str = String.format("密码输入框弹出异常：%s", Arrays.copyOf(new Object[]{e.getMessage()}, 1));
                r.g(str, "format(...)");
                LogUtil.w("room_log ---> IM", str);
                finish();
                return;
            }
        }
        InputPwdDialogFragment inputPwdDialogFragment4 = this.q;
        if (inputPwdDialogFragment4 != null) {
            inputPwdDialogFragment4.G5(new b());
        }
    }

    @Override // ga.a
    public void X1(String str) {
        String str2 = null;
        if (str != null && str.length() > 0) {
            str2 = str;
        }
        LogUtil.w("room_log ---> IM", "进房失败 --> 弹窗提示错误 errorMsg：" + str);
        getDialogManager().u(getString(R.string.tip_tips), str2, false, new vf.g.d() { // from class: com.kiyo.mobile.room.c
            public final void a() {
                RoomFrameActivity.c2(this.a);
            }
        });
    }

    public boolean blackStatusBar() {
        return false;
    }

    public void dismissDialog() {
        super.dismissDialog();
        InputPwdDialogFragment inputPwdDialogFragment = this.q;
        if (inputPwdDialogFragment != null) {
            inputPwdDialogFragment.dismiss();
        }
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        for (a aVar : O1()) {
            if (aVar != null) {
                aVar.a(motionEvent);
            }
        }
        return super/*android.app.Activity*/.dispatchTouchEvent(motionEvent);
    }

    public final void e2(a aVar) {
        O1().add(aVar);
    }

    public final void n2(a aVar) {
        O1().remove(aVar);
    }

    @Override // h8.p
    public void o0(String str, String str2, int i, boolean z, int i2) {
        o.d(this, getMvpPresenter().getCurrentUserId(), i, str, str2, z, i2);
    }

    protected boolean onBackPressedHandled() {
        BaseRoomDetailFragment baseRoomDetailFragment = this.p;
        if (baseRoomDetailFragment != null ? baseRoomDetailFragment.s7() : false) {
            return true;
        }
        if (!AvRoomDataManager.get().isVideoRoom(this.g)) {
            return false;
        }
        IMNetEaseManager.get().exitRoom((qf.a) null);
        finish();
        return true;
    }

    @Override // com.kiyo.mobile.room.Hilt_RoomFrameActivity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityRoomBinding activityRoomBindingInflate = ActivityRoomBinding.inflate(getLayoutInflater());
        this.n = activityRoomBindingInflate;
        setContentView(activityRoomBindingInflate.getRoot());
        Window window = getWindow();
        if (window != null) {
            window.addFlags(128);
        }
        IMNetEaseManager.get().subscribeChatRoomEventObservable(new ih.g() { // from class: com.kiyo.mobile.room.b
            public final void accept(Object obj) {
                RoomFrameActivity.Y1(this.a, (RoomEvent) obj);
            }
        }, this);
        d2(getIntent());
        l2();
    }

    @Override // com.kiyo.mobile.room.Hilt_RoomFrameActivity
    protected void onDestroy() {
        H1();
        VoiceManager.releaseAndStop();
        ActivityRoomBinding activityRoomBinding = this.n;
        if (activityRoomBinding != null) {
            ActivityRoomBinding activityRoomBinding2 = null;
            if (activityRoomBinding == null) {
                r.z("_binding");
                activityRoomBinding = null;
            }
            activityRoomBinding.mainContainer.removeAllViews();
            ActivityRoomBinding activityRoomBinding3 = this.n;
            if (activityRoomBinding3 == null) {
                r.z("_binding");
            } else {
                activityRoomBinding2 = activityRoomBinding3;
            }
            activityRoomBinding2.unbind();
        }
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo != null) {
            currentRoomInfo.clearRoomRocket();
        }
        super.onDestroy();
    }

    @CoreEvent(coreClientClass = IRoomCoreClient.class)
    public final void onHideRoomLoading() {
        ActivityRoomBinding activityRoomBinding = this.n;
        if (activityRoomBinding == null) {
            r.z("_binding");
            activityRoomBinding = null;
        }
        activityRoomBinding.placeHolder.C();
    }

    @CoreEvent(coreClientClass = IAuthClient.class)
    public final void onLogout() {
        J1("");
    }

    protected void onNewIntent(Intent intent) {
        super/*androidx.activity.ComponentActivity*/.onNewIntent(intent);
        setIntent(intent);
        H1();
        InputPwdDialogFragment inputPwdDialogFragment = this.q;
        if (inputPwdDialogFragment != null) {
            if (inputPwdDialogFragment != null) {
                inputPwdDialogFragment.dismiss();
            }
            this.q = null;
        }
        d2(intent);
        l2();
    }

    @CoreEvent(coreClientClass = IRoomCoreClient.class)
    public final void onUpdateRoomLoading() {
        ActivityRoomBinding activityRoomBinding = this.n;
        if (activityRoomBinding == null) {
            r.z("_binding");
            activityRoomBinding = null;
        }
        activityRoomBinding.placeHolder.G();
    }

    @Override // com.kiyo.mobile.room.Hilt_RoomFrameActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    @Override // e9.l
    public void t0() {
        getOnBackPressedDispatcher().l();
    }

    @Override // ga.a
    public void t4() {
        RoomFinishedActivity.f.a(this, this.f, this.g);
        finish();
    }
}