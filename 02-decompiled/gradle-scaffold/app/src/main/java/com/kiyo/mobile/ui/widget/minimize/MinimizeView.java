package com.kiyo.mobile.ui.widget.minimize;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.juxiao.androidx.international.utils.f;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.kiyo.mobile.presenter.home.MainPresenter;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.d;
import com.tongdaxing.erban.databinding.LayoutWidgetMinimizeBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.svg.SVGAParserManager;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import h9.h;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.t;
import kotlin.v;

// Source file: SourceFile
public final class MinimizeView extends android.widget.FrameLayout {
    private int a;
    private final com.tongdaxing.erban.databinding.LayoutWidgetMinimizeBinding b;
    private com.kiyo.mobile.presenter.home.MainPresenter c;
    private int d;
    private final int e;
    private float f;
    private float g;
    private float h;
    private float i;
    private int j;
    private int k;
    private long l;
    private final int m;
    private final int n;
    private com.tongdaxing.xchat_core.bean.room.RoomInfo o;
    private float p;

    public MinimizeView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p1 = LayoutInflater.from(p0);
        LayoutWidgetMinimizeBinding p1 = LayoutWidgetMinimizeBinding.inflate(p1, this, 1);
        t.e(p1, "inflate(...)");
        this.b = p1;
        MainPresenter p2 = new MainPresenter();
        this.c = p2;
        this.e = 150;
        int p2 = DisplayUtils.getScreenWidth(p0);
        this.m = p2;
        int v0 = DisplayUtils.getScreenHeight(p0);
        this.n = v0;
        int v1 = DisplayUtils.getStatusBarH(p0);
        this.d = v1;
        this.j();
        Resources v1 = p0.getResources();
        Configuration v1 = v1.getConfiguration();
        int v1 = v1.getLayoutDirection();
        this.a = v1;
        boolean v1 = f.a(p0);
        if (v1 != 0) {
        } else {
            Resources v1 = p0.getResources();
            int v1 = v1.getDimensionPixelSize(R.dimen.dp_104);
        }
        this.setX(((float) (0 - v1)));
        Resources p2 = p0.getResources();
        int p2 = p2.getDimensionPixelSize(R.dimen.dp_64);
        int p2 = DisplayUtils.dip2px(p0, 1122762752);
        this.setY(((float) ((v0 - p2) - p2)));
        MinimizeView$1 p2 = new MinimizeView$1(p0);
        c.l(p1.ivRoomClose, p2);
    }

    public MinimizeView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static final float a(com.kiyo.mobile.ui.widget.minimize.MinimizeView p0) {
        return p0.p;
    }

    public static final com.tongdaxing.erban.databinding.LayoutWidgetMinimizeBinding b(com.kiyo.mobile.ui.widget.minimize.MinimizeView p0) {
        return p0.b;
    }

    public static final void c(com.kiyo.mobile.ui.widget.minimize.MinimizeView p0, String p1, int p2) {
        p0.g(p1, p2);
    }

    public static final void d(com.kiyo.mobile.ui.widget.minimize.MinimizeView p0, float p1) {
        p0.p = p1;
    }

    private final void e(android.view.MotionEvent p0) {
        float v0 = this.getX();
        this.h = v0;
        float v0 = this.getY();
        this.i = v0;
        float v0 = p0.getRawX();
        this.f = v0;
        float p0 = p0.getRawY();
        this.g = p0;
    }

    private final void g(String p0, int p1) {
        boolean v0 = this.isAttachedToWindow();
        if (v0 == 0) {
            return;
        }
        this.setVisibility(0);
        this.b.avatarImage.clearAnimation();
        RotateAnimation v1 = this.getRotateAnimation();
        this.b.avatarImage.startAnimation(v1);
        MinimizeView$b v0 = new MinimizeView$b(this);
        SVGAParserManager.decodeFromAssets$default("minimizeState/audio.svga", v0, 0, 4, 0);
        h.E(this.b.avatarImage, p0, p1);
    }

    private final android.view.animation.RotateAnimation getRotateAnimation() {
        new RotateAnimation().<init>(this.p, (this.p + 1135869952), 1, 1056964608, 1, 1056964608);
        MinimizeView$a v0 = new MinimizeView$a(this);
        new RotateAnimation().setInterpolator(v0);
        new RotateAnimation().setRepeatCount(-1);
        new RotateAnimation().setDuration(10000, this.p);
        return new RotateAnimation();
    }

    private final void h() {
        long v0 = System.currentTimeMillis();
        if (Double.compare((v0 - this.l), ((long) this.e)) >= 0) {
            return;
        }
        int v0 = this.getVisibility();
        if (v0 != 0) {
            return;
        }
        WeakReference v0 = MiniViewActivityLifecycleCallbacks.c.a();
        if (v0 != 0) {
            Object v0 = v0.get();
            if (((Activity) v0) != 0) {
                this.c.miniReEnterRoom(((Activity) v0));
            }
        }
    }

    private final void j() {
        int v1 = this.getWidth();
        this.j = (this.m - v1);
        Context v1 = this.getContext();
        int v1 = DisplayUtils.dip2px(v1, 1116471296);
        this.k = (this.n - v1);
    }

    private final void k(android.view.MotionEvent p0) {
        float v1 = p0.getRawX();
        if (Double.compare(((this.h + v1) - this.f), 0) < 0) {
        }
        if (Double.compare(0, ((float) this.j)) > 0) {
        }
        this.setX(((float) this.j));
        float p0 = p0.getRawY();
        if (Double.compare(((this.i + p0) - this.g), ((float) this.d)) < 0) {
        }
        int v1 = this.getHeight();
        if (Double.compare(((float) this.d), ((float) (this.k - v1))) > 0) {
            int v0 = this.getHeight();
        }
        this.setY(((float) (this.k - v0)));
    }

    public final void f() {
        this.b.svgaMainFloatingState.k();
        this.b.svgaMainFloatingState.B();
        this.b.svgaMainFloatingState.clearAnimation();
        this.b.svgaMainFloatingState.setVideoItem(0);
        this.o = 0;
        this.setVisibility(8);
    }

    public final void i(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        t.f(p0, "roomInfo");
        this.o = p0;
        IBaseCore v1 = CoreManager.getCore(IUserCore.class);
        if (((IUserCore) v1) != 0) {
            long v2 = p0.getUid();
            UserInfo v1 = ((IUserCore) v1).getCacheUserInfoByUid(v2, v3);
            if (v1 != 0) {
                String v2 = v1.getAvatar();
                t.e(v2, "getAvatar(...)");
                int v1 = v1.getGender();
                this.g(v2, v1);
            } else {
            }
            if (0 == 0) {
                IBaseCore v0 = CoreManager.getCore(IUserCore.class);
                long v1 = p0.getUid();
                MinimizeView$updateRoomState$2 p0 = new MinimizeView$updateRoomState$2(this);
                ((IUserCore) v0).requestUserInfo(v1, v2, p0);
            }
        }
    }

    protected void onAttachedToWindow() {
        this.onAttachedToWindow();
        if (this.o != 0) {
            this.i(this.o);
        }
    }

    protected void onDetachedFromWindow() {
        int v0 = this.getVisibility();
        if (v0 == 0) {
            this.b.avatarImage.clearAnimation();
            this.b.svgaMainFloatingState.k();
            this.b.svgaMainFloatingState.B();
            this.b.svgaMainFloatingState.clearAnimation();
            this.b.svgaMainFloatingState.setVideoItem(0);
        }
        this.onDetachedFromWindow();
    }

    protected void onMeasure(int p0, int p1) {
        Context p0 = this.getContext();
        Resources p0 = p0.getResources();
        int p0 = p0.getDimensionPixelSize(R.dimen.dp_104);
        Context p1 = this.getContext();
        Resources p1 = p1.getResources();
        int p1 = p1.getDimensionPixelSize(R.dimen.dp_64);
        this.onMeasure(p0, p1);
    }

    public void onRtlPropertiesChanged(int p0) {
        this.onRtlPropertiesChanged(p0);
        if (p0 == 1) {
        } else {
        }
        if (0 != this.a) {
            this.a = 0;
            this.j();
            if (p0 == 1) {
            } else {
                Context v0 = this.getContext();
                Resources v0 = v0.getResources();
                int v0 = v0.getDimensionPixelSize(R.dimen.dp_104);
            }
            this.setX(((float) (this.m - v0)));
        }
    }

    public boolean onTouchEvent(android.view.MotionEvent p0) {
        t.f(p0, "event");
        int v0 = p0.getAction();
        if (v0 != 0) {
            if (v0 != 1) {
                if (v0 != 2) {
                } else {
                    this.k(p0);
                    this.h();
                    long v2 = System.currentTimeMillis();
                    this.l = v2;
                    this.e(p0);
                    this.j();
                }
                return 1;
            }
        }
    }

    public final void setTempRoomState(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        t.f(p0, "roomInfo");
        this.o = p0;
    }

    // === Inner / Anonymous Class: MinimizeView$a ===
    // Source file: SourceFile
    public final class MinimizeView$a extends android.view.animation.LinearInterpolator {
        private final float a;
        final com.kiyo.mobile.ui.widget.minimize.MinimizeView b;

        MinimizeView$a(com.kiyo.mobile.ui.widget.minimize.MinimizeView p0) {
            this.b = p0;
            super();
            float p0 = MinimizeView.a(p0);
            this.a = p0;
        }

        public float getInterpolation(float p0) {
            MinimizeView.d(this.b, ((1135869952 * p0) + this.a));
            float p0 = this.getInterpolation(p0);
            return p0;
        }

    }

    // === Inner / Anonymous Class: MinimizeView$b ===
    // Source file: SourceFile
    public final class MinimizeView$b implements com.opensource.svgaplayer.SVGAParser$c {
        final com.kiyo.mobile.ui.widget.minimize.MinimizeView a;

        MinimizeView$b(com.kiyo.mobile.ui.widget.minimize.MinimizeView p0) {
            this.a = p0;
            super();
        }

        public void onComplete(com.opensource.svgaplayer.SVGAVideoEntity p0) {
            t.f(p0, "videoItem");
            LayoutWidgetMinimizeBinding v0 = MinimizeView.b(this.a);
            d v1 = new d(p0);
            v0.svgaMainFloatingState.setImageDrawable(v1);
            v0.svgaMainFloatingState.w();
        }

        public void onError() {
            return;
        }

    }

    // === Inner / Anonymous Class: MinimizeView$updateRoomState$2 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/user/UserInfo;>;
    public final class MinimizeView$updateRoomState$2 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.widget.minimize.MinimizeView a;

        MinimizeView$updateRoomState$2(com.kiyo.mobile.ui.widget.minimize.MinimizeView p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            MinimizeView.c(this.a, "", 0);
        }

        public void onSuccess(String p0, com.tongdaxing.xchat_core.bean.user.UserInfo p1) {
            if (p1 != 0) {
                String v0 = p1.getAvatar();
            } else {
            }
            if (0 == 0) {
            }
            if (p1 != 0) {
                int p1 = p1.getGender();
            } else {
            }
            MinimizeView.c(this.a, "", 0);
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((UserInfo) p1));
        }

    }
}
