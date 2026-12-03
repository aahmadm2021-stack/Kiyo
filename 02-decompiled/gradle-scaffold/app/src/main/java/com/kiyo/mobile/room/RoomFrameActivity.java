package com.kiyo.mobile.room;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.z;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.room.avroom.activity.RoomFinishedActivity;
import com.kiyo.mobile.room.avroom.activity.VideoRoomMasterFinishedActivity;
import com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment;
import com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment;
import com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment;
import com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterDetailFragment;
import com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment;
import com.kiyo.mobile.room.avroom.other.p;
import com.kiyo.mobile.room.dialog.InputPwdDialogFragment;
import com.kiyo.mobile.room.presenter.frame.RoomFramePresenter;
import com.kiyo.mobile.room.presenter.frame.a;
import com.tongdaxing.erban.databinding.ActivityRoomBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.play.GiftVoiceManager;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import e9.b;
import f9.a;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.z;
import kotlin.reflect.c;
import kotlin.v;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/room/Hilt_RoomFrameActivity<Lcom/kiyo/mobile/room/presenter/frame/b;Lcom/kiyo/mobile/room/presenter/frame/RoomFramePresenter;>;Lcom/kiyo/mobile/room/presenter/frame/b;Lcom/kiyo/mobile/room/avroom/fragment/prepare/m;
@b("Lcom/kiyo/mobile/room/presenter/frame/RoomFramePresenter;")
public final class RoomFrameActivity extends com.kiyo.mobile.room.Hilt_RoomFrameActivity implements com.kiyo.mobile.room.presenter.frame.b, com.kiyo.mobile.room.avroom.fragment.prepare.m {
    private final kotlin.f d;
    private long e;
    private int f;
    private int g;
    private String h;
    private String i;
    private String j;
    private boolean k;
    private int l;
    private com.tongdaxing.erban.databinding.ActivityRoomBinding m;
    private com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment n;
    private com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment o;
    private com.kiyo.mobile.room.dialog.InputPwdDialogFragment p;

    public RoomFrameActivity() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, RoomFrameActivity$myTouchListeners$2.INSTANCE);
        this.d = v0;
        this.h = "";
        this.i = "";
        this.j = "";
    }

    private final void C1(String p0) {
        LogUtil.e("room_log ---> IM", p0);
        this.toast(p0);
        this.finish();
    }

    private final java.util.List E1() {
        Object v0 = this.d.getValue();
        return ((List) v0);
    }

    private static final void F1(com.kiyo.mobile.room.RoomFrameActivity p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        t.f(p0, "this$0");
        p0.H1(p1);
    }

    private final void H1(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getEvent();
            if (v0 != 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                int p0 = 0.getEvent();
                if (p0 != 1) {
                    if (p0 != 33) {
                        if (p0 != 93) {
                            if (p0 != 90) {
                                if (p0 != 91) {
                                boolean p0 = p.g(this.g);
                                if (p0 != 0) {
                                StringBuilder v3 = new StringBuilder();
                                v3.append("processImReconnectLoginSuccess >> Im 重连成功 viewType : ");
                                v3.append(this.g);
                                v3.append(".");
                                String p0 = v3.toString();
                                LogUtil.i("room_log ---> IM", p0);
                                AbstractMvpPresenter p0 = this.getMvpPresenter();
                                ((RoomFramePresenter) p0).e(this.e, "processImReconnectLoginSuccess >> Im 重连成功 viewType : ", this.f, this.h, this.i, this.j, this.k, this.l, 1);
                                } else {
                                StringBuilder v3 = new StringBuilder();
                                v3.append("processImReconnectLoginSuccess >> Im 重连成功 viewType : ");
                                v3.append(this.g);
                                v3.append(((RoomFramePresenter) p0));
                                String p0 = v3.toString();
                                LogUtil.i(this.e, p0);
                                LogUtil.i(this.e, "processImReconnectLoginFail >> Im 重连失败");
                                String p0 = this.getString(R.string.net_error);
                                this.C1(p0);
                                this.w1();
                                this.finish();
                                this.dismissDialog();
                                AbstractMvpPresenter p0 = this.getMvpPresenter();
                                RoomInfo p0 = ((RoomFramePresenter) p0).i();
                                if (p0 == 0) { /* -> :cond_b9 */ }
                                if (this.o != 0) { /* -> :cond_af */ }
                                this.M1();
                                this.K1("processImReconnectLoginSuccess >> Im 重连成功 viewType : ");
                                if (this.o == 0) { /* -> :cond_b9 */ }
                                this.o.b6(p0);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private final void I1(android.content.Intent p0) {
        if (p0 == 0) {
            return;
        }
        String v0 = p0.getStringExtra("ROOM_PWD");
        if (v0 == 0) {
        }
        this.h = "";
        String v0 = p0.getStringExtra("ROOM_COVER");
        if (v0 == 0) {
        }
        this.i = "";
        String v0 = p0.getStringExtra("ROOM_TITLE");
        if (v0 == 0) {
        } else {
        }
        this.j = v0;
        long v0 = p0.getLongExtra("ROOM_UID", 0, v2);
        this.e = v0;
        int v0 = p0.getIntExtra("ROOM_TYPE", 0);
        this.f = v0;
        int v0 = p0.getIntExtra("ROOM_VIEW_TYPE", 0);
        this.g = v0;
        int v0 = p0.getIntExtra("ROOM_SEAT_COUNT", 0);
        this.l = v0;
        boolean p0 = p0.getBooleanExtra("ROOM_CONNECT_MIC", 0);
        this.k = p0;
        AvRoomDataManager p0 = AvRoomDataManager.get();
        p0.bindRoomUid(this.e, 0);
    }

    private final void K1(boolean p0) {
        if (this.m == 0) {
            t.x("_binding");
        }
        if (p0 != 0) {
        } else {
        }
        0.placeHolder.setVisibility(8);
    }

    private final void M1() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.isOwner(this.e, v2);
        if (v0 == 0) {
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            ((RoomFramePresenter) v0).q(this.e, v2);
        }
        if (this.f != 3) {
            if (this.f != 6) {
            } else {
                AbstractMvpPresenter v0 = this.getMvpPresenter();
                boolean v0 = ((RoomFramePresenter) v0).l(this.e, v4);
                if (v0 != 0) {
                    VideoRoomMasterDetailFragment v0 = VideoRoomMasterDetailFragment.w.a(this.e, v4, 6);
                } else {
                    VideoRoomSlaveDetailFragment v0 = VideoRoomSlaveDetailFragment.w.a(this.e, v4, 6, this.i);
                    AudioRoomDetailFragment v0 = AudioRoomDetailFragment.p.a(this.e, v4, 6);
                }
            }
            this.o = v0;
            if (this.n != 0) {
                FragmentManager v0 = this.getSupportFragmentManager();
                z v0 = v0.q();
                t.c(this.n);
                z v0 = v0.r(this.n);
                v0.j();
                this.n = 0;
            }
            if (this.o != 0) {
                FragmentManager v1 = this.getSupportFragmentManager();
                z v1 = v1.q();
                if (this.m == 0) {
                    t.x("_binding");
                } else {
                }
                int v2 = "_binding".mainContainer.getId();
                z v0 = v1.s(v2, this.o);
                v0.j();
            } else {
                this.C1("please update your app version!");
            }
        }
    }

    private final void N1() {
        RoomFinishedActivity.f.a(this, this.e, v2, this.f);
        this.finish();
    }

    private final void O1() {
        LivePreviewFragment v0 = LivePreviewFragment.n.a();
        v0.B4(this);
        FragmentManager v1 = this.getSupportFragmentManager();
        z v1 = v1.q();
        if (this.m == 0) {
            t.x("_binding");
        }
        int v2 = 0.mainContainer.getId();
        z v1 = v1.s(v2, v0);
        v1.j();
        this.n = v0;
    }

    private final void P1() {
        if (this.p != 0) {
            t.c(this.p);
            Dialog v0 = this.p.getDialog();
            if (v0 != 0) {
                t.c(this.p);
                Dialog v0 = this.p.getDialog();
                t.c(v0);
                boolean v0 = v0.isShowing();
                if (v0 != 0) {
                    if (this.p != 0) {
                        this.p.R3();
                    }
                    return;
                }
            }
        }
        String v0 = this.getString(R.string.input_pwd);
        String v1 = this.getString(R.string.ok);
        String v2 = this.getString(R.string.cancel);
        InputPwdDialogFragment v0 = InputPwdDialogFragment.Q3(v0, v1, v2);
        this.p = v0;
        if (v0 != 0) {
            try {
                FragmentManager v1 = this.getSupportFragmentManager();
                c v2 = w.b(InputPwdDialogFragment.class);
                String v2 = v2.a();
                v0.show(v1, v2);
                catch (Exception e) {
                    if (this.p != 0) {
                        RoomFrameActivity$b v1 = new RoomFrameActivity$b(this);
                        this.p.S3(v1);
                    }
                    String v0 = this.p.getMessage();
                    new Object[][1][0] = v0;
                    Object[] v0 = Arrays.copyOf(new Object[][1], 1);
                    String v0 = String.format("密码输入框弹出异常：%s", v0);
                    t.e(v0, "format(format, *args)");
                    LogUtil.w("room_log ---> IM", v0);
                    this.finish();
                }
            }
        }
    }

    private final void Q1() {
        boolean v0 = p.g(this.g);
        if (v0 != 0) {
            AvRoomDataManager v0 = AvRoomDataManager.get();
            RoomInfo v0 = v0.getCurrentRoomInfo();
            if (v0 != 0) {
                long v3 = v0.getUid();
                if (Double.compare(v3, this.e) == 0) {
                    int v3 = v0.getRoomType();
                    if (v3 == 3) {
                    } else {
                    }
                    if (0 != 0) {
                    } else {
                    }
                    if (0 != 0) {
                        this.K1(0);
                        this.M1();
                        if (this.m == 0) {
                            t.x("_binding");
                        } else {
                        }
                        t.e("_binding".placeHolder, "placeHolder");
                        RoomFrameActivity$c v2 = new RoomFrameActivity$c(this, 0);
                        "_binding".placeHolder.postDelayed(v2, 300, "_binding");
                    } else {
                        AbstractMvpPresenter v0 = this.getMvpPresenter();
                        ((RoomFramePresenter) v0).g(this.e, this.e, this.f, this.h, this.i, this.j, this.k, this.l);
                        this.K1(v2);
                        this.M1();
                        this.K1("_binding".placeHolder);
                        this.O1();
                    }
                }
            }
        }
    }

    public static void q1(com.kiyo.mobile.room.RoomFrameActivity p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        RoomFrameActivity.F1(p0, p1);
    }

    public static final com.kiyo.mobile.room.dialog.InputPwdDialogFragment r1(com.kiyo.mobile.room.RoomFrameActivity p0) {
        return p0.p;
    }

    public static final com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment s1(com.kiyo.mobile.room.RoomFrameActivity p0) {
        return p0.o;
    }

    public static final int t1(com.kiyo.mobile.room.RoomFrameActivity p0) {
        return p0.f;
    }

    public static final long u1(com.kiyo.mobile.room.RoomFrameActivity p0) {
        return p0.e;
    }

    private final void w1() {
        FragmentManager v0 = this.getSupportFragmentManager();
        z v0 = v0.q();
        t.e(v0, "beginTransaction(...)");
        if (this.o != 0) {
            t.c(this.o);
            v0.r(this.o);
        }
        if (this.n != 0) {
            t.c(this.n);
            v0.r(this.n);
            this.n = 0;
        }
        v0.j();
        this.n = 0;
        this.o = 0;
    }

    public void E() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((RoomFramePresenter) v0).h(0);
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((RoomFramePresenter) v0).i();
        if (v0 != 0) {
            long v4 = v0.getRoomId();
            long v6 = v0.getUid();
            String v8 = v0.getAvatar();
            VideoRoomMasterFinishedActivity.b.a(this, v4, v5, v6, v7, v8);
        }
        if (v.a == 0) {
            this.C1("100205 : room is finish -- ");
        }
    }

    public final void L1(com.kiyo.mobile.room.RoomFrameActivity$a p0) {
        List v0 = this.E1();
        v0.add(p0);
    }

    public void Q2(com.tongdaxing.xchat_core.bean.room.RoomClosedInfo p0) {
        a.b(this, p0);
    }

    public final void U1(com.kiyo.mobile.room.RoomFrameActivity$a p0) {
        List v0 = this.E1();
        v0.remove(p0);
    }

    public void Z2() {
        this.P1();
    }

    public void b0(String p0, String p1, int p2, boolean p3, int p4) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        long v2 = ((RoomFramePresenter) v0).getCurrentUserId();
        p.d(this, v2, v3, p2, p0, p1, p3, p4);
    }

    public boolean blackStatusBar() {
        return 0;
    }

    public void dismissDialog() {
        this.dismissDialog();
        if (this.p != 0) {
            this.p.dismiss();
        }
    }

    public boolean dispatchTouchEvent(android.view.MotionEvent p0) {
        List v0 = this.E1();
        Iterator v0 = v0.iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            if (((RoomFrameActivity$a) v1) == 0) { /* -> :cond_8 */ }
            ((RoomFrameActivity$a) v1).a(p0);
            // loop back -> :goto_8
        }
        boolean p0 = this.dispatchTouchEvent(p0);
        return p0;
    }

    public void g2() {
        this.N1();
    }

    public void onBackPressed() {
        if (this.o != 0) {
            boolean v0 = this.o.Z5();
        } else {
        }
        if (0 != 0) {
            return;
        }
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.isVideoRoom(this.f);
        if (v0 != 0) {
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            ((RoomFramePresenter) v0).h(0);
            this.finish();
        } else {
            this.onBackPressed();
        }
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        LayoutInflater p0 = this.getLayoutInflater();
        ActivityRoomBinding p0 = ActivityRoomBinding.inflate(p0);
        t.c(p0);
        this.m = p0;
        View p0 = p0.getRoot();
        this.setContentView(p0);
        Window p0 = this.getWindow();
        if (p0 != 0) {
            p0.addFlags(128);
        }
        IMNetEaseManager p0 = IMNetEaseManager.get();
        a v0 = new a(this);
        p0.subscribeChatRoomEventObservable(v0, this);
        Intent p0 = this.getIntent();
        this.I1(p0);
        this.Q1();
    }

    protected void onDestroy() {
        this.w1();
        GiftVoiceManager.releaseAndStop();
        if (this.m != 0) {
            if (this.m == 0) {
                t.x("_binding");
            }
            0.mainContainer.removeAllViews();
            if (this.m == 0) {
                t.x("_binding");
            } else {
            }
            this.m.unbind();
        }
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 != 0) {
            v0.clearRoomRocket();
        }
        this.onDestroy();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/auth/IAuthClient;")
    public final void onLogout() {
        this.C1("");
    }

    protected void onNewIntent(android.content.Intent p0) {
        this.onNewIntent(p0);
        this.setIntent(p0);
        this.w1();
        if (this.p != 0) {
            if (this.p != 0) {
                this.p.dismiss();
            }
            this.p = 0;
        }
        this.I1(p0);
        this.Q1();
    }

    public void s0(com.tongdaxing.xchat_core.bean.room.LiveRoomFinishInfo p0) {
        a.a(this, p0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    // === Inner / Anonymous Class: RoomFrameActivity$a ===
    // Source file: SourceFile
    public abstract interface RoomFrameActivity$a {
        public abstract void a(android.view.MotionEvent p0);

    }

    // === Inner / Anonymous Class: RoomFrameActivity$b ===
    // Source file: SourceFile
    public final class RoomFrameActivity$b implements com.kiyo.mobile.room.dialog.InputPwdDialogFragment$a {
        final com.kiyo.mobile.room.RoomFrameActivity a;

        RoomFrameActivity$b(com.kiyo.mobile.room.RoomFrameActivity p0) {
            this.a = p0;
            super();
        }

        public void a(String p0) {
            t.f(p0, "pwd");
            long v2 = RoomFrameActivity.u1(this.a);
            int v4 = RoomFrameActivity.t1(this.a);
            p.f(this.a, v2, v3, v4, p0, 0, 0, 0, 0, 0, 0, 1008, 0);
        }

        public void b() {
            InputPwdDialogFragment v0 = RoomFrameActivity.r1(this.a);
            if (v0 != 0) {
                v0.dismiss();
            }
            this.a.finish();
        }

    }

    // === Inner / Anonymous Class: RoomFrameActivity$c ===
    // Source file: SourceFile
    public final class RoomFrameActivity$c implements Runnable {
        final com.kiyo.mobile.room.RoomFrameActivity a;
        final com.tongdaxing.xchat_core.bean.room.RoomInfo b;

        public RoomFrameActivity$c(com.kiyo.mobile.room.RoomFrameActivity p0, com.tongdaxing.xchat_core.bean.room.RoomInfo p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public final void run() {
            BaseRoomDetailFragment v0 = RoomFrameActivity.s1(this.a);
            if (v0 != 0) {
                v0.a6(this.b);
            }
        }

    }
}
