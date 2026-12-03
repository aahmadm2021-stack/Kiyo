package com.kiyo.mobile.room.avroom.fragment.prepare;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.os.IBinder;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.tabs.TabLayout;
import com.hi.dhl.binding.databind.b;
import com.juxiao.androidx.widget.AppToolBar;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.presenter.redpackage.a;
import com.kiyo.mobile.room.RoomFrameActivity;
import com.kiyo.mobile.room.avroom.dialog.multi.MultiGuestRuleDialog;
import com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog;
import com.kiyo.mobile.room.avroom.widget.seat.SeatsView;
import com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.base.a;
import com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.video.d;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.luck.picture.lib.entity.LocalMedia;
import com.tongdaxing.erban.databinding.FragmentLivePreviewBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.prepare.LivePrepareInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.faceu.surface.SurfaceSource;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import e9.b;
import h9.h;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.z;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.reflect.l;
import kotlin.v;
import m9.a;
import x7.c;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpFragment<Lcom/kiyo/mobile/room/presenter/video/e;Lcom/kiyo/mobile/room/presenter/video/VideoRoomDetailPresenter;>;Lcom/kiyo/mobile/room/presenter/video/e;
@b("Lcom/kiyo/mobile/room/presenter/video/VideoRoomDetailPresenter;")
public final class LivePreviewFragment extends com.kiyo.mobile.base.fragment.BaseMvpFragment implements com.kiyo.mobile.room.presenter.video.e {
    public static final com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment$a n;
    static final kotlin.reflect.j[] o;
    private final com.tongdaxing.erban.libcommon.ext.n a;
    private final com.hi.dhl.binding.databind.b b;
    private final Integer[] c;
    private String d;
    private String e;
    private boolean f;
    private int g;
    private int h;
    private com.kiyo.mobile.room.RoomFrameActivity$a i;
    private java.util.List j;
    private int k;
    private final kotlin.f l;
    private x7.c m;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(LivePreviewFragment.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/fragment/prepare/LivePreviewFragmentDelegate;", 0);
        h v1 = w.e(v1);
        new j[][2][0] = v1;
        PropertyReference1Impl v1 = new PropertyReference1Impl(LivePreviewFragment.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/FragmentLivePreviewBinding;", 0);
        l v1 = w.h(v1);
        new j[][2][1] = v1;
        LivePreviewFragment.o = new j[][2];
        LivePreviewFragment$a v0 = new LivePreviewFragment$a(0);
        LivePreviewFragment.n = v0;
    }

    public LivePreviewFragment() {
        super();
        n v0 = new n();
        this.a = v0;
        new b().<init>(FragmentLivePreviewBinding.class, this, 0, 4, 0);
        this.b = new b();
        Integer v2 = Integer.valueOf(0);
        new Integer[][3][0] = v2;
        Integer v2 = Integer.valueOf(2);
        new Integer[][3][1] = v2;
        Integer v2 = Integer.valueOf(1);
        new Integer[][3][2] = v2;
        this.c = new Integer[][3];
        this.d = "";
        this.e = "";
        this.f = 1;
        this.h = 6;
        LivePreviewFragment$buttonItems$2 v0 = new LivePreviewFragment$buttonItems$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.l = v0;
        LivePreviewFragment$d v0 = new LivePreviewFragment$d(this);
        this.m = v0;
    }

    private static final void A4(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        MultiGuestRuleDialog p1 = MultiGuestRuleDialog.b.a();
        p0.showDialogFragment(p1);
    }

    public static void P3(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0, android.view.View p1) {
        LivePreviewFragment.t4(p0, p1);
    }

    public static void Q3(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0, android.view.View p1) {
        LivePreviewFragment.A4(p0, p1);
    }

    public static void R3(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0, android.view.View p1) {
        LivePreviewFragment.z4(p0, p1);
    }

    public static void S3(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0, android.view.View p1) {
        LivePreviewFragment.y4(p0, p1);
    }

    public static void T3(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0, android.view.View p1) {
        LivePreviewFragment.w4(p0, p1);
    }

    public static void U3(android.view.View p0) {
        LivePreviewFragment.u4(p0);
    }

    public static void V3(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0, android.view.View p1) {
        LivePreviewFragment.v4(p0, p1);
    }

    public static void W3(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0, android.view.View p1) {
        LivePreviewFragment.x4(p0, p1);
    }

    public static void X3(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0, long p1) {
        LivePreviewFragment.r4(p0, p1, p2);
    }

    public static void Y3(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0) {
        LivePreviewFragment.s4(p0);
    }

    public static final void Z3(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0, int p1) {
        p0.g4(p1);
    }

    public static final String a4(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0) {
        return p0.TAG;
    }

    public static final com.tongdaxing.erban.databinding.FragmentLivePreviewBinding b4(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0) {
        FragmentLivePreviewBinding p0 = p0.j4();
        return p0;
    }

    public static final Boolean c4(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0, android.os.IBinder p1) {
        Boolean p0 = p0.l4(p1);
        return p0;
    }

    public static final boolean d4(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0, android.view.View p1, android.view.MotionEvent p2) {
        boolean p0 = p0.o4(p1, p2);
        return p0;
    }

    private final void e4(java.util.List p0) {
        this.j = p0;
        StringBuilder v0 = new StringBuilder();
        v0.append("setupPrepare -- soloVideoLiveChannel : ");
        v0.append(p0);
        String p0 = v0.toString();
        LogUtil.i("LivePrepareFragment", p0);
        LivePrepareInfo p0 = this.i4(this.h);
        if (p0 != 0) {
            String v0 = p0.getAvatar();
            t.e(v0, "getAvatar(...)");
            this.d = v0;
            RtcEngineManager v0 = RtcEngineManager.get();
            int v1 = p0.getVideoChannel();
            v0.setAudioOrganization(v1);
            RtcEngineManager v0 = RtcEngineManager.get();
            int v1 = p0.getRoomType();
            v0.configLivePreviewEngine(v1);
            FragmentLivePreviewBinding v0 = this.j4();
            String v2 = p0.getAvatar();
            h.h(v0.ivCover, v2, 1, 0, this.k, 4, 0);
        }
        FragmentLivePreviewBinding p0 = this.j4();
        p0.tvLianMicro.setSelected(this.f);
    }

    private final void f4(int p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 != 0) {
            AvRoomDataManager v2 = AvRoomDataManager.get();
            boolean v2 = v2.isRoomOwner();
            if (v2 != 0) {
                int v2 = v0.getType();
                if (v2 == p0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    String v0 = this.getString(R.string.already_live_current_room);
                    this.toast(v0);
                }
                if (v.a == 0) {
                    i v0 = this.getDialogManager();
                    v0.y();
                    AbstractMvpPresenter v0 = this.getMvpPresenter();
                    boolean v1 = StringUtils.isNotEmpty(this.e);
                    if (v1 != 0) {
                    } else {
                    }
                    ((VideoRoomDetailPresenter) v0).j1(this.d, p0);
                }
            }
        }
    }

    private final void g4(int p0) {
        FragmentLivePreviewBinding v0 = this.j4();
        int v1 = this.c[p0].intValue();
        v0.seatsView.c(v1);
        int v0 = this.c[p0].intValue();
        int v0 = this.p4(v0);
        FragmentLivePreviewBinding v1 = this.j4();
        if (v0 == 0) {
        } else {
        }
        c.o(v1.tvLianMicro, 0);
        FragmentLivePreviewBinding v1 = this.j4();
        if (v0 == 1) {
        } else {
        }
        c.o(v1.tvMultiRule, 0);
        FragmentLivePreviewBinding v1 = this.j4();
        if (v0 != 2) {
        } else {
        }
        c.o(v1.tvBeauty, 0);
        FragmentLivePreviewBinding v1 = this.j4();
        if (v0 == 2) {
        } else {
        }
        v1.ivAudioMask.setImageResource(0);
        FragmentLivePreviewBinding v1 = this.j4();
        if (v0 != 2) {
        } else {
        }
        c.o(v1.tvCameraFlip, 0);
        if (this.e != 0) {
            int v0 = this.e.length();
            if (v0 == 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                if (this.j != 0) {
                    boolean v1 = ((Collection) this.j).isEmpty();
                    if ((v1 ^ 1) != 0) {
                        if (p0 >= 0) {
                            int v1 = this.j.size();
                            if (p0 < v1) {
                            }
                        }
                    }
                    if (1 != 0) {
                    } else {
                    }
                    if (0 != 0) {
                        int p0 = this.c[p0].intValue();
                        Object p0 = 0.get(p0);
                        if (((LivePrepareInfo) p0) != 0) {
                            LivePrepareInfo p0 = this.i4(this.h);
                            if (p0 != 0) {
                                FragmentLivePreviewBinding v0 = this.j4();
                                String v2 = p0.getAvatar();
                                h.h(v0.ivCover, v2, 1, 0, this.k, 4, 0);
                                String p0 = p0.getAvatar();
                                t.e(p0, "getAvatar(...)");
                                this.d = p0;
                            }
                        }
                    }
                }
            }
        }
    }

    private final java.util.List h4() {
        Object v0 = this.l.getValue();
        return ((List) v0);
    }

    private final com.tongdaxing.xchat_core.bean.room.prepare.LivePrepareInfo i4(int p0) {
        boolean v0 = a.b(this.j);
        if (v0 != 0) {
            t.c(this.j);
            Iterator v0 = this.j.iterator();
            boolean v1 = v0.hasNext();
            if (v1 != 0) {
                Object v1 = v0.next();
                int v2 = ((LivePrepareInfo) v1).getRoomType();
                if (v2 != p0) { /* -> :cond_11 */ }
                return ((LivePrepareInfo) v1);
            }
        }
        return 0;
    }

    private final com.tongdaxing.erban.databinding.FragmentLivePreviewBinding j4() {
        ViewDataBinding v0 = this.b.f(this, LivePreviewFragment.o[1]);
        return ((FragmentLivePreviewBinding) v0);
    }

    private final Boolean l4(android.os.IBinder p0) {
        FragmentActivity v0 = this.getActivity();
        if (v0 != 0) {
            Object v0 = v0.getSystemService("input_method");
        } else {
        }
        if ((0 instanceof InputMethodManager) != 0) {
        } else {
        }
        if (0 != 0) {
            if (p0 != 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                boolean p0 = 0.hideSoftInputFromWindow(p0, 2);
                Boolean v1 = Boolean.valueOf(p0);
            }
        }
        return v1;
    }

    private final void m4(com.google.android.material.tabs.TabLayout$Tab p0, android.graphics.Typeface p1, float p2, int p3) {
        if (p0 != 0) {
            View p0 = p0.getCustomView();
            if (p0 != 0) {
                View p0 = p0.findViewById(R.id.tv_name_ind);
                if (((AppCompatTextView) p0) != 0) {
                    ((AppCompatTextView) p0).setTextSize(p2);
                    ((AppCompatTextView) p0).setTypeface(p1);
                    if (p3 == 0) {
                        return;
                    }
                    String p1 = this.getString(p3);
                    ((AppCompatTextView) p0).setText(p1);
                }
            }
        }
    }

    static void n4(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0, com.google.android.material.tabs.TabLayout$Tab p1, android.graphics.Typeface p2, float p3, int p4, int p5, Object p6) {
        if ((p5 & 4) != 0) {
        }
        if ((p5 & 8) != 0) {
        }
        p0.m4(p1, p2, 1094713344, 0);
    }

    private final boolean o4(android.view.View p0, android.view.MotionEvent p1) {
        if ((p0 instanceof EditText) != 0) {
            int[] v0 = new int[]{0, 0};
            ((EditText) p0).getLocationInWindow(v0);
            int v4 = ((EditText) p0).getHeight();
            int p0 = ((EditText) p0).getWidth();
            float v5 = p1.getX();
            if (Double.compare(v5, ((float) v0[0])) > 0) {
                float v2 = p1.getX();
                if (Double.compare(v2, ((float) (p0 + v0[0]))) < 0) {
                    float p0 = p1.getY();
                    if (Double.compare(p0, ((float) v0[1])) > 0) {
                        float p0 = p1.getY();
                        if (Double.compare(p0, ((float) (v4 + v0[1]))) >= 0) {
                        }
                        return 1;
                    }
                }
            }
        }
    }

    private final int p4(int p0) {
        if (p0 != 0) {
            if (p0 != 1) {
                if (p0 != 2) {
                } else {
                    this.g = 2;
                    this.h = 3;
                    this.g = 2;
                    this.h = 8;
                    this.g = 0;
                    this.h = 6;
                }
                return this.g;
            }
        }
    }

    private static final void r4(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0, long p1) {
        t.f(p0, "this$0");
        i v0 = p0.getDialogManager();
        v0.y();
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        ((VideoRoomDetailPresenter) p0).x(p1, p2);
    }

    private static final void s4(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0) {
        t.f(p0, "this$0");
        t.e(p0.mContext, "mContext");
        CommonWebViewActivity.x.b(p0.mContext, BaseUrl.ANCHOR_AUTHENTICATION);
        FragmentActivity p0 = p0.getActivity();
        if (p0 != 0) {
            p0.finish();
        }
    }

    private static final void t4(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.finish();
    }

    private static final void u4(android.view.View p0) {
        RtcEngineManager p0 = RtcEngineManager.get();
        p0.switchCameraFacing();
    }

    private static final void v4(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        i p1 = p0.getDialogManager();
        List v0 = p0.h4();
        String p0 = p0.getString(R.string.cancel);
        p1.q(v0, p0, 0);
    }

    private static final void w4(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        t.e(p0.mContext, "mContext");
        CommonWebViewActivity.x.b(p0.mContext, BaseUrl.USER_AGREEMENT);
    }

    private static final void x4(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.f4(p0.h);
    }

    private static final void y4(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        LiveRoomFaceUnityDialog p1 = LiveRoomFaceUnityDialog.h.a();
        p0.showDialogFragment(p1);
    }

    private static final void z4(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        FragmentLivePreviewBinding p1 = p0.j4();
        boolean p1 = p1.tvLianMicro.isSelected();
        p0.f = (p1 ^ 1);
        FragmentLivePreviewBinding p1 = p0.j4();
        p1.tvLianMicro.setSelected(p0.f);
    }

    public final void B4(com.kiyo.mobile.room.avroom.fragment.prepare.m p0) {
        this.a.b(this, LivePreviewFragment.o[0], p0);
    }

    public void C0() {
        a.q(this);
    }

    public void D3(java.util.List p0) {
        d.c(this, p0);
    }

    public void F0(com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo p0) {
        d.r(this, p0);
    }

    public void G2() {
        FragmentLivePreviewBinding v0 = this.j4();
        Editable v0 = v0.etLiveTitle.getText();
        if (v0 != 0) {
            String v0 = v0.toString();
            if (v0 == 0) {
            }
            FragmentLivePreviewBinding v0 = this.j4();
            int v6 = v0.seatsView.getMultiSeatsCount();
            RtcEngineManager v0 = RtcEngineManager.get();
            LivePrepareInfo v1 = this.i4(this.h);
            if (v1 != 0) {
                int v1 = v1.getVideoChannel();
            } else {
            }
            v0.setAudioOrganization(6);
            m v1 = this.k4();
            if (v1 != 0) {
                boolean v0 = StringUtils.isNotEmpty(this.e);
                if (v0 != 0) {
                } else {
                }
                if (this.g == 0) {
                } else {
                }
                v1.b0(this.d, "", this.h, 0, v6);
            }
        }
    }

    public void J1() {
        d.n(this);
    }

    public void L0(java.util.List p0) {
        a.k(this, p0);
    }

    public void M0(com.tongdaxing.xchat_core.bean.room.level.RoomLevelTaskInfo p0) {
        a.h(this, p0);
    }

    public void N(com.tongdaxing.xchat_core.bean.room.level.RoomLevelRewardInfo p0) {
        a.g(this, p0);
    }

    public void O0() {
        a.c(this);
    }

    public void R1() {
        d.d(this);
    }

    public void S1() {
        a.p(this);
    }

    public void U(com.tongdaxing.xchat_core.bean.room.level.RoomLevelInfo p0) {
        a.f(this, p0);
    }

    public void U2(com.tongdaxing.xchat_core.bean.room.RoomTicketInfo p0) {
        d.g(this, p0);
    }

    public void W2(long p0, boolean p1) {
        a.s(this, p0, p1, p2);
    }

    public void X2() {
        d.u(this);
    }

    public void Z(int p0) {
        d.a(this, p0);
    }

    public void Z1(com.tongdaxing.xchat_core.bean.room.LuckyPoundGiftInfo p0) {
        a.e(this, p0);
    }

    public void b1(java.util.List p0) {
        d.f(this, p0);
    }

    public void c1(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0) {
        a.t(this, p0);
    }

    public void checkImagesResult(String p0, com.tongdaxing.xchat_core.bean.CheckImageInfo p1) {
        a.b(this, p0, p1);
    }

    public void d3() {
        a.m(this);
    }

    public void e2(Long p0) {
        long v0 = p0.longValue();
        this.q4(v0, v1);
    }

    public void f0() {
        this.f4(this.h);
    }

    public int getRootLayoutId() {
        return R.layout.fragment_live_preview;
    }

    public void h() {
        a.d(this);
    }

    public void h0() {
        a.r(this);
    }

    public void initiate() {
        FragmentLivePreviewBinding v1 = this.j4();
        t.e(v1.localVideoView, "localVideoView");
        SurfaceSource.INSTANCE.setLocalPreview(v1.localVideoView);
        FragmentLivePreviewBinding v0 = this.j4();
        TabLayout$Tab v1 = v0.tabLayout.newTab();
        TabLayout$Tab v1 = v1.setCustomView(R.layout.layout_widget_render_indicator_view);
        v0.tabLayout.addTab(v1);
        TabLayout$Tab v1 = v0.tabLayout.newTab();
        TabLayout$Tab v1 = v1.setCustomView(R.layout.layout_widget_render_indicator_view);
        v0.tabLayout.addTab(v1);
        TabLayout$Tab v2 = v0.tabLayout.getTabAt(0);
        t.e(Typeface.DEFAULT_BOLD, "DEFAULT_BOLD");
        this.m4(v2, Typeface.DEFAULT_BOLD, 1097859072, R.string.live_prepare_solo_live);
        TabLayout$Tab v2 = v0.tabLayout.getTabAt(1);
        t.e(Typeface.DEFAULT, "DEFAULT");
        this.m4(v2, Typeface.DEFAULT, 1094713344, R.string.live_prepare_audio_live);
        LivePreviewFragment$b v2 = new LivePreviewFragment$b(this);
        v0.tabLayout.addOnTabSelectedListener(v2);
        i v0 = this.getDialogManager();
        String v2 = this.getString(R.string.waiting_text);
        v0.A(v2, 0);
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((VideoRoomDetailPresenter) v0).W0();
    }

    public void j3(int p0) {
        d.t(this, p0);
    }

    public void k(java.util.List p0) {
        d.h(this, p0);
    }

    public final com.kiyo.mobile.room.avroom.fragment.prepare.m k4() {
        Object v0 = this.a.a(this, LivePreviewFragment.o[0]);
        return ((m) v0);
    }

    public void l0() {
        FragmentLivePreviewBinding v0 = this.j4();
        c.n(v0.ivCoverWarn);
    }

    public void l3(com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo p0) {
        d.w(this, p0);
    }

    public void m(com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo p0) {
        d.s(this, p0);
    }

    public void m1() {
        d.p(this);
    }

    public void o2(com.tongdaxing.xchat_core.bean.room.turntable.TurntableCreateInfo p0) {
        a.l(this, p0);
    }

    public void onDestroyView() {
        FragmentActivity v0 = this.getActivity();
        if ((v0 instanceof RoomFrameActivity) != 0) {
        } else {
        }
        if (0 != 0) {
            0.U1(this.i);
        }
        FragmentLivePreviewBinding v0 = this.j4();
        v0.etLiveTitle.removeTextChangedListener(this.m);
        FragmentLivePreviewBinding v0 = this.j4();
        v0.tabLayout.clearOnTabSelectedListeners();
        this.m = 0;
        this.i = 0;
        SurfaceSource.INSTANCE.releaseFURender();
        this.onDestroyView();
    }

    public void onGetRoomLuckyDetailListResult(java.util.List p0) {
        a.a(this, p0);
    }

    public void onGrabRoomLuckyBagAlreadyReceived() {
        a.b(this);
    }

    public void onGrabRoomLuckyBagReset() {
        a.c(this);
    }

    public void onGrabRoomLuckyBagResult(int p0) {
        a.d(this, p0);
    }

    public void onInitRoomLuckyBagResult(com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p0) {
        a.e(this, p0);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/photo/IPhotoCoreClient;")
    public final void onPhotoCancel() {
        return;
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
                        String v3 = ((LocalMedia) p1).getPath();
                        boolean v3 = v1.equals(v3);
                        if (v3 != 0) {
                            String v1 = ((LocalMedia) p1).getRealPath();
                            if (v1 != 0) {
                                int v1 = v1.length();
                                if (v1 == 0) {
                                } else {
                                }
                            }
                            if (0 != 0) {
                                String p0 = ((LocalMedia) p1).getPath();
                            } else {
                                String p0 = "getPath(...)".getRealPath();
                            }
                            t.e(p0, "getRealPath(...)");
                        } else {
                            t.c(p0);
                        }
                        i p0 = this.getDialogManager();
                        p0.y();
                        IBaseCore p0 = CoreManager.getCore(IFileCore.class);
                        File p1 = new File(p0);
                        t.e(this.TAG, "TAG");
                        ((IFileCore) p0).upload(p1, this.TAG);
                    } else {
                    }
                    if (0 == 0) {
                        String p0 = this.getString(R.string.picker_image_error);
                        this.toast(p0);
                        String p0 = this.getString(R.string.picker_image_error);
                        this.toast(p0);
                    }
                }
            }
        }
    }

    public void onResume() {
        this.onResume();
        SurfaceSource.INSTANCE.startCapture();
    }

    public void onSetListener() {
        FragmentLivePreviewBinding v0 = this.j4();
        c v1 = new c(this);
        v0.toolbar.setOnBackBtnListener(v1);
        FragmentLivePreviewBinding v0 = this.j4();
        d v1 = new d();
        v0.tvCameraFlip.setOnClickListener(v1);
        FragmentLivePreviewBinding v0 = this.j4();
        e v1 = new e(this);
        v0.ivCover.setOnClickListener(v1);
        FragmentLivePreviewBinding v0 = this.j4();
        f v1 = new f(this);
        v0.tvAgreement.setOnClickListener(v1);
        FragmentLivePreviewBinding v0 = this.j4();
        v0.etLiveTitle.addTextChangedListener(this.m);
        FragmentLivePreviewBinding v0 = this.j4();
        g v1 = new g(this);
        v0.tvStartLive.setOnClickListener(v1);
        FragmentLivePreviewBinding v0 = this.j4();
        h v1 = new h(this);
        v0.tvBeauty.setOnClickListener(v1);
        FragmentLivePreviewBinding v0 = this.j4();
        i v1 = new i(this);
        v0.tvLianMicro.setOnClickListener(v1);
        LivePreviewFragment$c v0 = new LivePreviewFragment$c(this);
        this.i = v0;
        FragmentActivity v0 = this.getActivity();
        if ((v0 instanceof RoomFrameActivity) != 0) {
        } else {
        }
        if (0 != 0) {
            0.L1(this.i);
        }
        FragmentLivePreviewBinding v0 = this.j4();
        j v1 = new j(this);
        v0.tvMultiRule.setOnClickListener(v1);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/file/IFileCoreClient;")
    public final void onUpload(String p0, String p1) {
        t.f(p0, "requestTag");
        boolean p0 = t.a(p0, this.TAG);
        if (p0 == 0) {
            return;
        }
        i p0 = this.getDialogManager();
        p0.e();
        if (p1 == 0) {
        }
        this.e = "";
        FragmentLivePreviewBinding p0 = this.j4();
        p0.ivCoverWarn.setVisibility(8);
        FragmentLivePreviewBinding p0 = this.j4();
        h.h(p0.ivCover, this.e, 1, 0, this.k, 4, 0);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/file/IFileCoreClient;")
    public final void onUploadFail(String p0) {
        t.f(p0, "requestTag");
        boolean p0 = t.a(p0, this.TAG);
        if (p0 == 0) {
            return;
        }
        i p0 = this.getDialogManager();
        p0.e();
        String p0 = this.getString(R.string.upload_failed);
        this.toast(p0);
    }

    public void onViewCreated(android.view.View p0, android.os.Bundle p1) {
        t.f(p0, "view");
        this.onViewCreated(p0, p1);
        AbstractMvpPresenter p0 = this.getMvpPresenter();
        UserInfo p0 = ((VideoRoomDetailPresenter) p0).getCurrentUserInfo();
        if (p0 != 0) {
            int p0 = p0.getGender();
        } else {
        }
        this.k = 0;
    }

    public void p(String p0) {
        i v0 = this.getDialogManager();
        String v2 = this.getString(R.string.confirm_to_verify);
        String v3 = this.getString(R.string.cancel);
        a v5 = new a(this);
        v0.v(p0, v2, v3, 0, v5);
    }

    public void p2() {
        d.q(this);
    }

    public void q4(long p0) {
        i v0 = this.getDialogManager();
        String v1 = this.getString(R.string.already_live_should_close_check_result);
        b v2 = new b(this, p0, p1);
        v0.x(v1, 1, v2);
    }

    public void r(com.tongdaxing.xchat_core.bean.home.HomeRoom p0) {
        d.o(this, p0);
    }

    public void r2(java.util.List p0) {
        if (((Collection) p0) != 0) {
            boolean v0 = ((Collection) p0).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                String p0 = this.getString(R.string.return_data_error);
                this.toast(p0);
                this.finish();
            } else {
                this.e4(p0);
            }
        }
    }

    public void s2(long p0, boolean p1, com.tongdaxing.xchat_core.bean.user.UserInfo p2) {
        a.o(this, p0, p1, p2, p3);
    }

    public void s3() {
        d.m(this);
    }

    public void u2(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0) {
        a.a(this, p0);
    }

    public void v(long p0, com.tongdaxing.xchat_core.bean.gift.GiftInfo p1) {
        d.e(this, p0, p1, p2);
    }

    public void v0() {
        d.b(this);
    }

    public void x2() {
        a.n(this);
    }

    public void y3(int p0, String p1, int p2) {
        a.i(this, p0, p1, p2);
    }

    // === Inner / Anonymous Class: LivePreviewFragment$a ===
    // Source file: SourceFile
    public final class LivePreviewFragment$a {
        private LivePreviewFragment$a() {
            super();
        }

        public LivePreviewFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment a() {
            LivePreviewFragment v0 = new LivePreviewFragment();
            return v0;
        }

    }

    // === Inner / Anonymous Class: LivePreviewFragment$b ===
    // Source file: SourceFile
    public final class LivePreviewFragment$b implements com.google.android.material.tabs.TabLayout$OnTabSelectedListener {
        final com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment a;

        LivePreviewFragment$b(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0) {
            this.a = p0;
            super();
        }

        public void onTabReselected(com.google.android.material.tabs.TabLayout$Tab p0) {
            return;
        }

        public void onTabSelected(com.google.android.material.tabs.TabLayout$Tab p0) {
            t.e(Typeface.DEFAULT_BOLD, "DEFAULT_BOLD");
            LivePreviewFragment.n4(this.a, p0, Typeface.DEFAULT_BOLD, 1097859072, 0, 8, 0);
            if (p0 != 0) {
                int p0 = p0.getPosition();
            } else {
            }
            LivePreviewFragment.Z3(this.a, 0);
        }

        public void onTabUnselected(com.google.android.material.tabs.TabLayout$Tab p0) {
            t.e(Typeface.DEFAULT, "DEFAULT");
            LivePreviewFragment.n4(this.a, p0, Typeface.DEFAULT, 1094713344, 0, 8, 0);
        }

    }

    // === Inner / Anonymous Class: LivePreviewFragment$c ===
    // Source file: SourceFile
    public final class LivePreviewFragment$c implements com.kiyo.mobile.room.RoomFrameActivity$a {
        final com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment a;

        LivePreviewFragment$c(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0) {
            this.a = p0;
            super();
        }

        public void a(android.view.MotionEvent p0) {
            FragmentActivity v0 = this.a.getActivity();
            if (v0 != 0) {
                if (p0 != 0) {
                    int v1 = p0.getAction();
                    if (v1 == 0) {
                    } else {
                    }
                    if (0 != 0) {
                    } else {
                    }
                    if (0 != 0) {
                        View v3 = 0.getCurrentFocus();
                        t.c(p0);
                        boolean p0 = LivePreviewFragment.d4(this.a, v3, p0);
                        if (p0 != 0) {
                            View p0 = 0.getCurrentFocus();
                            if (p0 != 0) {
                                IBinder v2 = p0.getWindowToken();
                            }
                            LivePreviewFragment.c4(this.a, v2);
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: LivePreviewFragment$d ===
    // Source file: SourceFile
    public final class LivePreviewFragment$d extends x7.c {
        final com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment a;

        LivePreviewFragment$d(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0) {
            this.a = p0;
            super();
        }

        public void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
            FragmentLivePreviewBinding p1 = LivePreviewFragment.b4(this.a);
            if (p0 != 0) {
                int p0 = p0.length();
            } else {
            }
            Integer p0 = Integer.valueOf(0);
            new Object[][1][0] = p0;
            Object[] p0 = Arrays.copyOf(new Object[][1], 1);
            String p0 = String.format("%s/15", p0);
            t.e(p0, "format(format, *args)");
            p1.tvLimit.setText(p0);
        }

    }
}
