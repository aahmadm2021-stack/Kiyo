package com.kiyo.mobile.room.avroom.widget.gift;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import com.juxiao.androidx.international.utils.f;
import com.juxiao.library_utils.DisplayUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.room.avroom.widget.barrage.BarrageView;
import com.kiyo.mobile.room.avroom.widget.gift.effct.GiftEffectsView;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.databinding.LayoutWidgetLazyGiftViewBinding;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_core.manager.config.AudienceConfigManager;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.pools.GiftTrackPools;
import com.tongdaxing.xchat_core.pools.SimplePool;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import h9.h;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.s;
import kotlin.coroutines.CoroutineContext;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.ranges.l;
import kotlin.v;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.j0;
import m9.a;

// Source file: SourceFile
public final class GiftLazyView extends android.widget.RelativeLayout implements com.kiyo.mobile.room.avroom.widget.gift.effct.b, kotlinx.coroutines.i0 {
    public static final com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView$b t;
    private final kotlinx.coroutines.i0 a;
    private final com.tongdaxing.erban.databinding.LayoutWidgetLazyGiftViewBinding b;
    private final kotlin.f c;
    private final kotlin.f d;
    private final kotlin.f e;
    private final kotlin.f f;
    private final kotlin.f g;
    private final kotlin.f h;
    private final kotlin.f i;
    private final kotlin.f j;
    private final kotlin.f k;
    private final kotlin.f l;
    private final kotlin.f m;
    private final kotlin.f n;
    private final kotlin.f o;
    private final kotlin.f p;
    private final kotlin.f q;
    private final kotlin.f r;
    private final kotlin.f s;

    static {
        GiftLazyView$b v0 = new GiftLazyView$b(0);
        GiftLazyView.t = v0;
    }

    public GiftLazyView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public GiftLazyView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        i0 p1 = j0.b();
        this.a = p1;
        LayoutInflater p1 = LayoutInflater.from(p0);
        LayoutWidgetLazyGiftViewBinding p1 = LayoutWidgetLazyGiftViewBinding.inflate(p1, this, 1);
        t.e(p1, "inflate(...)");
        this.b = p1;
        f p2 = g.a(LazyThreadSafetyMode.NONE, GiftLazyView$giftReceiveInfoList$2.INSTANCE);
        this.c = p2;
        GiftLazyView$mScreenWidth$2 p2 = new GiftLazyView$mScreenWidth$2(p0);
        f p2 = g.a(LazyThreadSafetyMode.NONE, p2);
        this.d = p2;
        GiftLazyView$handler$2 p2 = new GiftLazyView$handler$2(this);
        f p2 = g.a(LazyThreadSafetyMode.NONE, p2);
        this.e = p2;
        GiftLazyView$centerPoint$2 p2 = new GiftLazyView$centerPoint$2(this, p0);
        f p2 = g.a(LazyThreadSafetyMode.NONE, p2);
        this.f = p2;
        GiftLazyView$defaultReceivePoint$2 p2 = new GiftLazyView$defaultReceivePoint$2(p0);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p2);
        this.g = p0;
        GiftLazyView$ksValue$2 p0 = new GiftLazyView$ksValue$2(this);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p0);
        this.h = p0;
        GiftLazyView$ks0$2 p0 = new GiftLazyView$ks0$2(this);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p0);
        this.i = p0;
        GiftLazyView$ks1$2 p0 = new GiftLazyView$ks1$2(this);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p0);
        this.j = p0;
        GiftLazyView$ks2$2 p0 = new GiftLazyView$ks2$2(this);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p0);
        this.k = p0;
        GiftLazyView$ks3$2 p0 = new GiftLazyView$ks3$2(this);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p0);
        this.l = p0;
        GiftLazyView$ks4$2 p0 = new GiftLazyView$ks4$2(this);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p0);
        this.m = p0;
        GiftLazyView$ks5$2 p0 = new GiftLazyView$ks5$2(this);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p0);
        this.n = p0;
        GiftLazyView$p2$2 p0 = new GiftLazyView$p2$2(this);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p0);
        this.o = p0;
        GiftLazyView$p3$2 p0 = new GiftLazyView$p3$2(this);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p0);
        this.p = p0;
        f p0 = g.a(LazyThreadSafetyMode.NONE, GiftLazyView$kx0$2.INSTANCE);
        this.q = p0;
        f p0 = g.a(LazyThreadSafetyMode.NONE, GiftLazyView$ky0$2.INSTANCE);
        this.r = p0;
        f p0 = g.a(LazyThreadSafetyMode.NONE, GiftLazyView$giftTrackPools$2.INSTANCE);
        this.s = p0;
        p1.giftEffectView.m(this);
        GiftLazyView$a p0 = new GiftLazyView$a(this);
        this.setOnHierarchyChangeListener(p0);
    }

    public GiftLazyView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static void b(com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView p0, com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo p1) {
        GiftLazyView.u(p0, p1);
    }

    public static final void c(com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView p0, com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo p1) {
        p0.p(p1);
    }

    public static final com.tongdaxing.xchat_core.pools.GiftTrackPools d(com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView p0) {
        GiftTrackPools p0 = p0.getGiftTrackPools();
        return p0;
    }

    public static final android.animation.Keyframe e(com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView p0) {
        Keyframe p0 = p0.getKs0();
        return p0;
    }

    public static final android.animation.Keyframe f(com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView p0) {
        Keyframe p0 = p0.getKs1();
        return p0;
    }

    public static final android.animation.Keyframe g(com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView p0) {
        Keyframe p0 = p0.getKs2();
        return p0;
    }

    private final com.kiyo.mobile.room.avroom.widget.barrage.BarrageView getBarrageView() {
        t.e(this.b.barrageView, "barrageView");
        return this.b.barrageView;
    }

    private final android.graphics.Point getCenterPoint() {
        Object v0 = this.f.getValue();
        return ((Point) v0);
    }

    private final android.graphics.Point getDefaultReceivePoint() {
        Object v0 = this.g.getValue();
        return ((Point) v0);
    }

    // Signature: ()Ljava/util/LinkedList<Lcom/tongdaxing/xchat_core/bean/gift/GiftReceiveInfo;>;
    private final java.util.LinkedList getGiftReceiveInfoList() {
        Object v0 = this.c.getValue();
        return ((LinkedList) v0);
    }

    private final com.tongdaxing.xchat_core.pools.GiftTrackPools getGiftTrackPools() {
        Object v0 = this.s.getValue();
        return ((GiftTrackPools) v0);
    }

    private final com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView$c getHandler() {
        Object v0 = this.e.getValue();
        return ((GiftLazyView$c) v0);
    }

    private final android.animation.Keyframe getKs0() {
        Object v0 = this.i.getValue();
        t.e(v0, "getValue(...)");
        return ((Keyframe) v0);
    }

    private final android.animation.Keyframe getKs1() {
        Object v0 = this.j.getValue();
        t.e(v0, "getValue(...)");
        return ((Keyframe) v0);
    }

    private final android.animation.Keyframe getKs2() {
        Object v0 = this.k.getValue();
        t.e(v0, "getValue(...)");
        return ((Keyframe) v0);
    }

    private final android.animation.Keyframe getKs3() {
        Object v0 = this.l.getValue();
        t.e(v0, "getValue(...)");
        return ((Keyframe) v0);
    }

    private final android.animation.Keyframe getKs4() {
        Object v0 = this.m.getValue();
        t.e(v0, "getValue(...)");
        return ((Keyframe) v0);
    }

    private final android.animation.Keyframe getKs5() {
        Object v0 = this.n.getValue();
        t.e(v0, "getValue(...)");
        return ((Keyframe) v0);
    }

    private final float getKsValue() {
        Object v0 = this.h.getValue();
        float v0 = ((Number) v0).floatValue();
        return v0;
    }

    private final android.animation.Keyframe getKx0() {
        Object v0 = this.q.getValue();
        t.e(v0, "getValue(...)");
        return ((Keyframe) v0);
    }

    private final android.animation.Keyframe getKy0() {
        Object v0 = this.r.getValue();
        t.e(v0, "getValue(...)");
        return ((Keyframe) v0);
    }

    private final int getMScreenWidth() {
        Object v0 = this.d.getValue();
        int v0 = ((Number) v0).intValue();
        return v0;
    }

    private final android.animation.PropertyValuesHolder getP2() {
        Object v0 = this.o.getValue();
        t.e(v0, "getValue(...)");
        return ((PropertyValuesHolder) v0);
    }

    private final android.animation.PropertyValuesHolder getP3() {
        Object v0 = this.p.getValue();
        t.e(v0, "getValue(...)");
        return ((PropertyValuesHolder) v0);
    }

    public static final android.animation.Keyframe h(com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView p0) {
        Keyframe p0 = p0.getKs3();
        return p0;
    }

    public static final android.animation.Keyframe i(com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView p0) {
        Keyframe p0 = p0.getKs4();
        return p0;
    }

    public static final android.animation.Keyframe j(com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView p0) {
        Keyframe p0 = p0.getKs5();
        return p0;
    }

    public static final float k(com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView p0) {
        float p0 = p0.getKsValue();
        return p0;
    }

    public static final int l(com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView p0) {
        int p0 = p0.getMScreenWidth();
        return p0;
    }

    private final void n(com.tongdaxing.xchat_core.bean.gift.GiftInfo p0, long p1, long p2) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        int p1 = v0.getMicPosition(p1, p2);
        AvRoomDataManager p2 = AvRoomDataManager.get();
        int p2 = p2.getMicPosition(p3, p4);
        AvRoomDataManager p3 = AvRoomDataManager.get();
        SparseArray p3 = p3.getMicPoint();
        if (p3 == 0) {
            return;
        }
        Object p1 = p3.get(p1);
        Object p2 = p3.get(p2);
        if (((Point) p2) == 0) {
            Point p2 = this.getDefaultReceivePoint();
        }
        t.c(p2);
        this.q(((Point) p1), p2, p0);
    }

    private final void o(com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo p0, com.tongdaxing.xchat_core.bean.gift.GiftInfo p1) {
        GiftLazyView$c p1 = this.getHandler();
        GiftLazyView$c v0 = this.getHandler();
        Message p0 = Message.obtain(v0, 0, p0);
        p1.sendMessageDelayed(p0, 200, 0);
    }

    private final void p(com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo p0) {
        LinkedList v0 = this.getGiftReceiveInfoList();
        v0.add(p0);
        boolean v1 = this.b.giftEffectView.s();
        if (v1 == 0) {
        } else {
        }
        if (0 != 0) {
            GiftInfo v1 = p0.getGiftInfo();
            0.t(p0, v1);
            LinkedList p0 = this.getGiftReceiveInfoList();
            Object p0 = p0.remove(0);
        }
        if (((GiftReceiveInfo) p0) == 0) {
            LogUtil.d("GiftLazyView", "UiHandler drawGiftEffect is isAnim.");
        }
    }

    private final void q(android.graphics.Point p0, android.graphics.Point p1, com.tongdaxing.xchat_core.bean.gift.GiftInfo p2) {
        GiftTrackPools v2 = this.getGiftTrackPools();
        int v2 = v2.getMPoolSize();
        StringBuilder v3 = new StringBuilder();
        v3.append("giftTrackPools.mPoolSize : ");
        v3.append(v2);
        String v2 = v3.toString();
        LogUtil.d("GiftLazyView", v2);
        GiftTrackPools v2 = this.getGiftTrackPools();
        Object v2 = v2.acquire();
        if (((RecycledImageView) v2) == 0) {
            Context v5 = this.getContext();
            t.e(v5, "getContext(...)");
            new RecycledImageView().<init>(v5, 0, 0, 6, 0);
        }
        Ref$ObjectRef v4 = new Ref$ObjectRef();
        if (p0 != 0) {
            int v8 = Dimens.INSTANCE.getGiftWidth();
            int v7 = Dimens.INSTANCE.getGiftWidth();
            RelativeLayout$LayoutParams v6 = new RelativeLayout$LayoutParams(v8, v7);
            Context v7 = this.getContext();
            t.e(v7, "getContext(...)");
            boolean v7 = f.a(v7);
            if (v7 != 0) {
                v6.addRule(21);
                v6.setMarginEnd(p0.x);
            } else {
                v6.setMarginStart(p0.x);
            }
            v6.topMargin = p0.y;
            v4.element = v6;
        } else {
        }
        if (0 == 0) {
            int v6 = this.getMScreenWidth();
            int v9 = Dimens.INSTANCE.getGiftWidth();
            Context v9 = this.getContext();
            int v9 = DisplayUtils.dip2px(v9, 1092616192);
            Point v0 = new Point(((v6 / 2) - (v9 / 2)), v9);
            int v9 = Dimens.INSTANCE.getGiftWidth();
            int v11 = Dimens.INSTANCE.getGiftWidth();
            RelativeLayout$LayoutParams v6 = new RelativeLayout$LayoutParams(v9, v11);
            Context v9 = this.getContext();
            t.e(v9, "getContext(...)");
            boolean v3 = f.a(v9);
            if (v3 != 0) {
                v6.addRule(21);
                int v3 = this.getMScreenWidth();
                int v5 = Dimens.INSTANCE.getGiftWidth();
                v6.setMarginEnd(((v3 / 2) - (v5 / 2)));
            } else {
                int v3 = this.getMScreenWidth();
                int v5 = Dimens.INSTANCE.getGiftWidth();
                v6.setMarginStart(((v3 / 2) - (v5 / 2)));
            }
            Context v3 = this.getContext();
            int v3 = DisplayUtils.dip2px(v3, 1092616192);
            v6.topMargin = v3;
            v4.element = v6;
        }
        new RecycledImageView().setLayoutParams(((ViewGroup$LayoutParams) v4.element));
        new RecycledImageView().setScaleType(ImageView$ScaleType.CENTER_INSIDE);
        this.addView(new RecycledImageView());
        String v4 = p2.getGiftUrl();
        h.l(new RecycledImageView(), v4);
        Point v4 = this.getCenterPoint();
        if (v0 != 0) {
        } else {
        }
        int v8 = Dimens.INSTANCE.getGiftWidth();
        Keyframe v10 = Keyframe.ofFloat(1045220557, ((float) ((v4.x - 0) - (v8 >> 1))));
        Keyframe v12 = Keyframe.ofFloat(1053609165, ((float) ((v4.x - 0) - (v8 >> 1))));
        AccelerateDecelerateInterpolator v13 = new AccelerateDecelerateInterpolator();
        v12.setInterpolator(v13);
        Keyframe v4 = Keyframe.ofFloat(1061997773, ((float) ((v4.x - 0) - (v8 >> 1))));
        AccelerateDecelerateInterpolator v14 = new AccelerateDecelerateInterpolator();
        v4.setInterpolator(v14);
        if (v0 != 0) {
        } else {
        }
        Keyframe v14 = Keyframe.ofFloat(1065353216, ((float) (p1.x - 0)));
        AccelerateDecelerateInterpolator v7 = new AccelerateDecelerateInterpolator();
        v14.setInterpolator(v7);
        Point v7 = this.getCenterPoint();
        if (v0 != 0) {
        } else {
        }
        int v5 = Dimens.INSTANCE.getGiftWidth();
        Keyframe v6 = Keyframe.ofFloat(1045220557, ((float) ((v7.y - 0) - (v5 >> 1))));
        Keyframe v7 = Keyframe.ofFloat(1053609165, ((float) ((v7.y - 0) - (v5 >> 1))));
        AccelerateDecelerateInterpolator v8 = new AccelerateDecelerateInterpolator();
        v7.setInterpolator(v8);
        Keyframe v5 = Keyframe.ofFloat(1061997773, ((float) ((v7.y - 0) - (v5 >> 1))));
        AccelerateDecelerateInterpolator v8 = new AccelerateDecelerateInterpolator();
        v5.setInterpolator(v8);
        if (v0 != 0) {
        } else {
        }
        Keyframe v0 = Keyframe.ofFloat(1065353216, ((float) (p1.y - 0)));
        AccelerateDecelerateInterpolator v1 = new AccelerateDecelerateInterpolator();
        v0.setInterpolator(v1);
        Keyframe v11 = this.getKx0();
        new Keyframe[][5][0] = v11;
        new Keyframe[][5][1] = v10;
        new Keyframe[][5][2] = v12;
        new Keyframe[][5][3] = v4;
        new Keyframe[][5][4] = v14;
        PropertyValuesHolder v8 = PropertyValuesHolder.ofKeyframe("translationX", new Keyframe[][5]);
        Keyframe v12 = this.getKy0();
        new Keyframe[][5][0] = v12;
        new Keyframe[][5][1] = v6;
        new Keyframe[][5][2] = v7;
        new Keyframe[][5][3] = v5;
        new Keyframe[][5][4] = v0;
        PropertyValuesHolder v0 = PropertyValuesHolder.ofKeyframe("translationY", new Keyframe[][5]);
        PropertyValuesHolder v4 = this.getP2();
        new PropertyValuesHolder[][4][0] = v4;
        PropertyValuesHolder v4 = this.getP3();
        new PropertyValuesHolder[][4][1] = v4;
        new PropertyValuesHolder[][4][2] = v0;
        new PropertyValuesHolder[][4][3] = v8;
        ObjectAnimator v0 = ObjectAnimator.ofPropertyValuesHolder(new RecycledImageView(), new PropertyValuesHolder[][4]);
        t.e(v0, "ofPropertyValuesHolder(...)");
        v0.setDuration(3000, v5);
        v0.start();
        GiftLazyView$d v1 = new GiftLazyView$d(new RecycledImageView());
        v0.addListener(v1);
    }

    private final void t(com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.isMinimize();
        if (v0 == 0) {
            AvRoomDataManager v0 = AvRoomDataManager.get();
            boolean v0 = v0.isStartPlayFull();
            if (v0 == 0) {
            } else {
                List v0 = p0.getTargetUids();
                boolean v0 = a.a(v0);
                if (v0 != 0) {
                    LogUtil.e("GiftLazyView", "onReceiveMultiGiftMsg -- giftReceiveInfo not null, but targetUids is null");
                    return;
                }
                boolean v0 = AudienceConfigManager.interceptGiftEffect("onReceiveMultiGiftMsg -- giftReceiveInfo not null, but targetUids is null");
                if (v0 != 0) {
                    LogUtil.d("GiftLazyView", "onReceiveMultiGiftMsg -- interceptGiftEffect.");
                    return;
                }
                AvRoomDataManager v0 = AvRoomDataManager.get();
                RoomInfo v0 = v0.getCurrentRoomInfo();
                if (v0 == 0) {
                    LogUtil.e("GiftLazyView", "onReceiveMultiGiftMsg -- roomInfo == null");
                    return;
                }
                GiftInfo v9 = "onReceiveMultiGiftMsg -- roomInfo == null".getGiftInfo();
                if (v9 == 0) {
                    LogUtil.e("GiftLazyView", "onReceiveMultiGiftMsg -- remote giftInfo == null");
                    return;
                }
                List v3 = "onReceiveMultiGiftMsg -- remote giftInfo == null".getTargetUids();
                int v4 = v3.size();
                "onReceiveMultiGiftMsg -- remote giftInfo == null".setPersonCount(v4);
                int v4 = "onReceiveMultiGiftMsg -- remote giftInfo == null".getBarrageLevel();
                if (v4 < 1) {
                    boolean v1 = v0.isProhibitGiftEffectSwitch();
                    if (v1 == 0) {
                        boolean v1 = v0.isVideoRoom();
                        if (v1 != 0) {
                            int v1 = "onReceiveMultiGiftMsg -- remote giftInfo == null".getBarrageLevel();
                            boolean v0 = v0.isProhibitGiftEffectSwitch();
                            StringBuilder v3 = new StringBuilder();
                            v3.append("onReceiveGiftMsg -- do not show small gift effect, because of barrageLevel : ");
                            v3.append(v1);
                            v3.append(", isProhibitGiftEffectSwitch : ");
                            v3.append(v0);
                            String v0 = v3.toString();
                            LogUtil.i("GiftLazyView", v0);
                        } else {
                            long v0 = "onReceiveMultiGiftMsg -- remote giftInfo == null".getUid();
                            Iterator v2 = v3.iterator();
                            boolean v3 = v2.hasNext();
                            if (v3 != 0) {
                                Object v3 = v2.next();
                                t.c(((Long) v3));
                                long v7 = ((Long) v3).longValue();
                                this.n(v9, v0, v6, v7, v8);
                                // loop back -> :goto_9b
                            }
                        }
                        this.o("onReceiveMultiGiftMsg -- remote giftInfo == null", v9);
                        return;
                        AvRoomDataManager p0 = AvRoomDataManager.get();
                        boolean p0 = p0.isMinimize();
                        AvRoomDataManager v0 = AvRoomDataManager.get();
                        boolean v0 = v0.isStartPlayFull();
                        StringBuilder v1 = new StringBuilder();
                        v1.append("onReceiveMultiGiftMsg -- isMinimize : ");
                        v1.append(p0);
                        v1.append(" || isStartPlayFull : ");
                        v1.append((v0 ^ ", isProhibitGiftEffectSwitch : "));
                        String p0 = v1.toString();
                        LogUtil.e(v2, p0);
                    }
                }
            }
        }
    }

    private static final void u(com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView p0, com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo p1) {
        t.f(p0, "this$0");
        p0.t(p1);
    }

    public void a() {
        LinkedList v0 = this.getGiftReceiveInfoList();
        boolean v0 = v0.isEmpty();
        if ((v0 ^ 1) != 0) {
            LinkedList v0 = this.getGiftReceiveInfoList();
            Object v0 = v0.get(0);
            t.e(v0, "get(...)");
            GiftInfo v3 = ((GiftReceiveInfo) v0).getGiftInfo();
            this.b.giftEffectView.t(((GiftReceiveInfo) v0), v3);
            LinkedList v0 = this.getGiftReceiveInfoList();
            v0.remove(0);
        }
    }

    public kotlin.coroutines.CoroutineContext getCoroutineContext() {
        CoroutineContext v0 = this.a.getCoroutineContext();
        return v0;
    }

    public final void m(com.tongdaxing.xchat_core.bean.barrage.BarrageInfo p0) {
        if (p0 != 0) {
            this.b.barrageView.e(p0);
        }
    }

    protected void onAttachedToWindow() {
        CoreManager.addClient(this);
        this.onAttachedToWindow();
    }

    protected void onDetachedFromWindow() {
        CoreManager.removeClient(this);
        GiftTrackPools v0 = this.getGiftTrackPools();
        v0.clear();
        GiftLazyView$c v0 = this.getHandler();
        v0.removeCallbacksAndMessages(0);
        LinkedList v0 = this.getGiftReceiveInfoList();
        v0.clear();
        this.b.thresholdView.k();
        this.onDetachedFromWindow();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/bean/gift/IGiftCoreClient;")
    public final void onReceiveGiftMsg(com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo p0) {
        if (p0 == 0) {
            return;
        }
        boolean v0 = p0.showGiftEffect();
        if (v0 == 0) {
            return;
        }
        p0.setRoomId("");
        p0.setPersonCount(1);
        long v0 = p0.getTargetUid();
        Long v0 = Long.valueOf(v0, v1);
        List v0 = s.e(v0);
        p0.setTargetUids(v0);
        this.onReceiveMultiGiftMsg(p0);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/bean/gift/IGiftCoreClient;")
    public final void onReceiveMultiGiftMsg(com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo p0) {
        if (p0 == 0) {
            return;
        }
        boolean v0 = p0.showGiftEffect();
        if (v0 == 0) {
            return;
        }
        boolean v0 = p0.isApiRequest();
        if (v0 != 0) {
            this.t(p0);
        } else {
            int v0 = p0.getIgnoreComboCount();
            int v0 = Math.max(v0, 1);
            if (0 < v0) {
                a v3 = new a(this, p0);
                int v4 = p0.getIgnoreComboCount();
                int v4 = Math.max(v4, 1);
                long v4 = l.i(((long) (500 / v4)), v7, 50, v9, 200, v11);
                this.postDelayed(v3, (v4 * ((long) (0 + -1))), (500 / v4));
                // loop back -> :goto_1e
            }
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/bean/gift/IGiftCoreClient;")
    public final void onSuperGiftMsg(com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo p0) {
        LogUtil.i("IGiftCoreClient", "onSuperGiftMsg");
        if (p0 == 0) {
            LogUtil.e("GiftLazyView", "onReceiveGiftMsg -- giftReceiveInfo == null");
            return;
        }
        boolean v0 = "GiftLazyView".showGiftEffect();
        if (v0 == 0) {
            return;
        }
        GiftLazyView$c v0 = this.getHandler();
        GiftLazyView$c v1 = this.getHandler();
        Message p0 = Message.obtain(v1, 0, "GiftLazyView");
        v0.sendMessageDelayed(p0, 100, 0);
    }

    public final void r(String p0) {
        boolean v1 = StringUtils.isNotEmpty(p0);
        if (v1 != 0) {
        } else {
        }
        if (0 != 0) {
            t.c(p0);
            0.q(p0);
        }
    }

    public final void s(com.tongdaxing.xchat_core.bean.RoomMemberComeInfo p0, int p1) {
        this.b.giftEffectView.p(p0, p1);
    }

    public final void setLiveState(long p0) {
        BarrageView v0 = this.getBarrageView();
        v0.setLiveState(p0, p1);
    }

    // === Inner / Anonymous Class: GiftLazyView$a ===
    // Source file: SourceFile
    public final class GiftLazyView$a implements android.view.ViewGroup$OnHierarchyChangeListener {
        final com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView a;

        GiftLazyView$a(com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView p0) {
            this.a = p0;
            super();
        }

        public void onChildViewAdded(android.view.View p0, android.view.View p1) {
            StringBuilder p1 = new StringBuilder();
            p1.append("onChildViewAdded -- child is AppCompatImageView : ");
            p1.append((p1 instanceof RecycledImageView));
            String p0 = p1.toString();
            LogUtil.d("GiftLazyView", p0);
        }

        public void onChildViewRemoved(android.view.View p0, android.view.View p1) {
            StringBuilder v0 = new StringBuilder();
            v0.append("onChildViewRemoved -- child is AppCompatImageView : ");
            v0.append((p1 instanceof RecycledImageView));
            String v0 = v0.toString();
            LogUtil.d("GiftLazyView", v0);
            if ((p1 instanceof RecycledImageView) != 0) {
            } else {
            }
            if (0 != 0) {
                LogUtil.d("GiftLazyView", "onChildViewRemoved -- child is AppCompatImageView.");
                GiftTrackPools p0 = GiftLazyView.d(this.a);
                p0.release(0);
            }
        }

    }

    // === Inner / Anonymous Class: GiftLazyView$b ===
    // Source file: SourceFile
    public final class GiftLazyView$b {
        private GiftLazyView$b() {
            super();
        }

        public GiftLazyView$b(kotlin.jvm.internal.o p0) {
            super();
        }

    }

    // === Inner / Anonymous Class: GiftLazyView$c ===
    // Source file: SourceFile
    final class GiftLazyView$c extends android.os.Handler {
        private final java.lang.ref.WeakReference a;

        public GiftLazyView$c(com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView p0) {
            t.f(p0, "giftView");
            Looper v0 = Looper.getMainLooper();
            super(v0);
            WeakReference v0 = new WeakReference(p0);
            this.a = v0;
        }

        public void handleMessage(android.os.Message p0) {
            t.f(p0, "msg");
            Object v0 = this.a.get();
            if (((GiftLazyView) v0) == 0) {
                return;
            }
            Context v1 = ((GiftLazyView) v0).getContext();
            if ((v1 instanceof FragmentActivity) != 0) {
            } else {
            }
            if (0 != 0) {
                boolean v4 = 0.isDestroyed();
                if (v4 == 0) {
                } else {
                }
                if (0 != 0) {
                    if ((p0.obj instanceof GiftReceiveInfo) != 0) {
                    } else {
                    }
                    if (0 != 0) {
                        GiftLazyView.c(((GiftLazyView) v0), 0);
                    }
                    if (v.a == 0) {
                        LogUtil.d("GiftLazyView", "UiHandler handleMessage GiftReceiveInfo is null.");
                    }
                }
            }
            if (v.a == 0) {
                LogUtil.d("GiftLazyView", "UiHandler handleMessage context is null.");
            }
        }

    }

    // === Inner / Anonymous Class: GiftLazyView$d ===
    // Source file: SourceFile
    public final class GiftLazyView$d extends android.animation.AnimatorListenerAdapter {
        final com.tongdaxing.erban.libcommon.widget.image.RecycledImageView a;

        GiftLazyView$d(com.tongdaxing.erban.libcommon.widget.image.RecycledImageView p0) {
            this.a = p0;
            super();
        }

        public void onAnimationEnd(android.animation.Animator p0) {
            t.f(p0, "animation");
            this.onAnimationEnd(p0);
            this.a.setImageDrawable(0);
            ViewParent p0 = this.a.getParent();
            if ((p0 instanceof ViewGroup) != 0) {
            }
            if (((ViewGroup) p0) != 0) {
                ((ViewGroup) p0).removeView(this.a);
            }
        }

    }
}
