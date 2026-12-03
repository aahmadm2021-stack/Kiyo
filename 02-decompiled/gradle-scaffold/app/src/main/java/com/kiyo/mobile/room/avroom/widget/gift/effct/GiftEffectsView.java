package com.kiyo.mobile.room.avroom.widget.gift.effct;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.kiyo.mobile.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.d;
import com.tongdaxing.erban.databinding.LayoutWidgetGiftEffectsBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.d;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.RoomMemberComeInfo;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo;
import com.tongdaxing.xchat_core.bean.gift.IGiftCore;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_core.manager.play.GiftVoiceManager;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.svg.SVGAParserManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import h9.h;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.CoroutineContext;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.text.k;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.k2;
import kotlinx.coroutines.r1;
import kotlinx.coroutines.t0;
import kotlinx.coroutines.x;
import kotlinx.coroutines.y1;

// Source file: SourceFile
public final class GiftEffectsView extends android.widget.FrameLayout implements com.opensource.svgaplayer.b {
    public static final com.kiyo.mobile.room.avroom.widget.gift.effct.GiftEffectsView$a u;
    static final kotlin.reflect.j[] v;
    private com.tongdaxing.xchat_core.bean.gift.GiftInfo a;
    private com.tongdaxing.xchat_core.bean.RoomMemberComeInfo b;
    private final com.tongdaxing.erban.libcommon.ext.n c;
    private final kotlin.f d;
    private final kotlin.f e;
    private final kotlin.f f;
    private com.kiyo.mobile.room.avroom.widget.gift.effct.GiftEffectsView$b g;
    private final com.tongdaxing.erban.databinding.LayoutWidgetGiftEffectsBinding h;
    private android.animation.AnimatorSet i;
    private android.animation.AnimatorSet j;
    private long k;
    private int l;
    private String m;
    private boolean n;
    private boolean o;
    private final kotlinx.coroutines.i0 p;
    private final kotlin.f q;
    private com.opensource.svgaplayer.SVGAParser$c r;
    private com.opensource.svgaplayer.SVGAParser$c s;
    private com.opensource.svgaplayer.SVGAParser$c t;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(GiftEffectsView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/gift/effct/GiftEffectsViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        GiftEffectsView.v = new j[][1];
        GiftEffectsView$a v0 = new GiftEffectsView$a(0);
        GiftEffectsView.u = v0;
    }

    public GiftEffectsView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public GiftEffectsView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        n p1 = new n();
        this.c = p1;
        GiftEffectsView$_screenWidth$2 p1 = new GiftEffectsView$_screenWidth$2(p0);
        f p1 = g.a(LazyThreadSafetyMode.NONE, p1);
        this.d = p1;
        f p1 = g.a(LazyThreadSafetyMode.NONE, GiftEffectsView$_builder$2.INSTANCE);
        this.e = p1;
        GiftEffectsView$_isRtl$2 p1 = new GiftEffectsView$_isRtl$2(p0);
        f p1 = g.a(LazyThreadSafetyMode.NONE, p1);
        this.f = p1;
        LayoutInflater p1 = LayoutInflater.from(p0);
        LayoutWidgetGiftEffectsBinding p1 = LayoutWidgetGiftEffectsBinding.inflate(p1, this, 1);
        t.e(p1, "inflate(...)");
        this.h = p1;
        this.k = -1;
        this.l = -1;
        x v1 = k2.b(0, 1, 0);
        y1 v2 = t0.c();
        y1 v2 = v2.c1();
        CoroutineContext v1 = v1.plus(v2);
        d0 v2 = d.a.b();
        CoroutineContext v1 = v1.plus(v2);
        i0 v1 = j0.a(v1);
        this.p = v1;
        GiftEffectsView$_rotateAnim$2 v1 = new GiftEffectsView$_rotateAnim$2(p0);
        f p0 = g.a(LazyThreadSafetyMode.NONE, v1);
        this.q = p0;
        p1.svgaImageview.setCallback(this);
        p1.svgaImageview.setClearsAfterDetached(1);
        p1.svgaImageview.setClearsAfterStop(1);
        p1.svgaImageview.setLoops(1);
        p1.imgBg.setCallback(this);
        p1.imgBg.setClearsAfterDetached(1);
        p1.imgBg.setClearsAfterStop(1);
        a p1 = new a(this);
        p1.bannerContainer.setOnClickListener(p1);
        GiftEffectsView$c p0 = new GiftEffectsView$c(this);
        this.r = p0;
        GiftEffectsView$d p0 = new GiftEffectsView$d(this);
        this.s = p0;
        GiftEffectsView$e p0 = new GiftEffectsView$e(this);
        this.t = p0;
    }

    public GiftEffectsView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static void d(com.kiyo.mobile.room.avroom.widget.gift.effct.GiftEffectsView p0, android.view.View p1) {
        GiftEffectsView.e(p0, p1);
    }

    private static final void e(com.kiyo.mobile.room.avroom.widget.gift.effct.GiftEffectsView p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (Double.compare(p0.k, 0) >= 0) {
            if (p0.l < 0) {
            } else {
                AvRoomDataManager p1 = AvRoomDataManager.get();
                p1.skipRoom(p0.k, v1, p0.l, p0.m);
            }
        }
    }

    public static final void f(com.kiyo.mobile.room.avroom.widget.gift.effct.GiftEffectsView p0) {
        p0.n();
    }

    public static final void g(com.kiyo.mobile.room.avroom.widget.gift.effct.GiftEffectsView p0) {
        p0.o();
    }

    private final android.animation.AnimatorSet getAnimatorEnd() {
        if (this.j == 0) {
            AnimatorSet v0 = new AnimatorSet();
            new float[][2][0] = 0;
            boolean v5 = this.get_isRtl();
            if (v5 != 0) {
                int v5 = this.get_screenWidth();
            } else {
                int v5 = this.get_screenWidth();
            }
            new float[][2][1] = ((float) v5);
            ObjectAnimator v3 = ObjectAnimator.ofFloat(this.h.bannerContainer, "translationX", new float[][2]);
            new Animator[][2][0] = v3;
            // array init new float[][2] = { 1065353216, 0 };
            ObjectAnimator v1 = ObjectAnimator.ofFloat(this.h.bannerContainer, "alpha", new float[][2]);
            new Animator[][2][1] = v1;
            v0.playTogether(new Animator[][2]);
            GiftEffectsView$f v1 = new GiftEffectsView$f(this);
            v0.addListener(v1);
            v0.setDuration(500, new Animator[][2]);
            this.j = v0;
        }
        t.c(this.j);
        return this.j;
    }

    private final android.animation.AnimatorSet getAnimatorStart() {
        if (this.i == 0) {
            AnimatorSet v0 = new AnimatorSet();
            boolean v5 = this.get_isRtl();
            if (v5 != 0) {
                int v5 = this.get_screenWidth();
            } else {
                int v5 = this.get_screenWidth();
            }
            new float[][2][0] = (-((float) v5));
            new float[][2][1] = 0;
            ObjectAnimator v3 = ObjectAnimator.ofFloat(this.h.bannerContainer, "translationX", new float[][2]);
            new Animator[][2][0] = v3;
            // array init new float[][2] = { 0, 1065353216 };
            ObjectAnimator v1 = ObjectAnimator.ofFloat(this.h.bannerContainer, "alpha", new float[][2]);
            new Animator[][2][1] = v1;
            v0.playTogether(new Animator[][2]);
            v0.setDuration(500, new Animator[][2]);
            this.i = v0;
        }
        t.c(this.i);
        return this.i;
    }

    private final com.kiyo.mobile.room.avroom.widget.gift.effct.GiftEffectsView$b getEffectsHandler() {
        if (this.g == 0) {
            GiftEffectsView$b v0 = new GiftEffectsView$b(this);
            this.g = v0;
        }
        t.c(this.g);
        return this.g;
    }

    private final android.text.SpannableStringBuilder get_builder() {
        Object v0 = this.e.getValue();
        return ((SpannableStringBuilder) v0);
    }

    private final com.kiyo.mobile.room.avroom.widget.gift.effct.b get_delegate() {
        Object v0 = this.c.a(this, GiftEffectsView.v[0]);
        return ((b) v0);
    }

    private final boolean get_isRtl() {
        Object v0 = this.f.getValue();
        boolean v0 = ((Boolean) v0).booleanValue();
        return v0;
    }

    private final android.view.animation.Animation get_rotateAnim() {
        Object v0 = this.q.getValue();
        return ((Animation) v0);
    }

    private final int get_screenWidth() {
        Object v0 = this.d.getValue();
        int v0 = ((Number) v0).intValue();
        return v0;
    }

    public static final com.tongdaxing.xchat_core.bean.gift.GiftInfo h(com.kiyo.mobile.room.avroom.widget.gift.effct.GiftEffectsView p0) {
        return p0.a;
    }

    public static final com.tongdaxing.erban.databinding.LayoutWidgetGiftEffectsBinding i(com.kiyo.mobile.room.avroom.widget.gift.effct.GiftEffectsView p0) {
        return p0.h;
    }

    public static final void j(com.kiyo.mobile.room.avroom.widget.gift.effct.GiftEffectsView p0, boolean p1) {
        p0.n = p1;
    }

    public static final void k(com.kiyo.mobile.room.avroom.widget.gift.effct.GiftEffectsView p0, com.tongdaxing.xchat_core.bean.gift.GiftInfo p1) {
        p0.a = p1;
    }

    public static final void l(com.kiyo.mobile.room.avroom.widget.gift.effct.GiftEffectsView p0, boolean p1) {
        p0.o = p1;
    }

    private final void n() {
        boolean v0 = this.s();
        if (v0 == 0) {
            b v0 = this.get_delegate();
            if (v0 != 0) {
                v0.a();
            }
        }
    }

    private final void o() {
        AnimatorSet v0 = this.getAnimatorEnd();
        v0.start();
    }

    private final void r(String p0, int p1, com.tongdaxing.xchat_core.bean.gift.GiftInfo p2) {
        boolean v0 = this.h.svgaImageview.n();
        if (v0 != 0) {
            if (p1 != 0) {
                if (p0 != 0) {
                    int p1 = p0.length();
                    if (p1 == 0) {
                    } else {
                    } else {
                    }
                    if (1 != 0) {
                        this.o = 0;
                        this.n();
                        return;
                    }
                    this.a = p2;
                    SVGAParserManager.decodeFromURL$default(p0, this.t, 0, 4, 0);
                }
            }
        }
    }

    private final void set_delegate(com.kiyo.mobile.room.avroom.widget.gift.effct.b p0) {
        this.c.b(this, GiftEffectsView.v[0], p0);
    }

    public void a() {
        c.i(this.h.svgaImageviewBg);
        this.h.svgaImageviewBg.clearAnimation();
        this.h.bannerContainer.clearAnimation();
        this.k = -1;
        this.o = 0;
        this.n();
    }

    public void b(int p0, double p1) {
        return;
    }

    public void c() {
        return;
    }

    public final void m(com.kiyo.mobile.room.avroom.widget.gift.effct.b p0) {
        this.set_delegate(p0);
    }

    protected void onDetachedFromWindow() {
        this.k = -1;
        this.n = 0;
        this.o = 0;
        this.h.bannerContainer.clearAnimation();
        this.h.svgaImageviewBg.clearAnimation();
        this.h.imgBg.setCallback(0);
        this.h.imgBg.k();
        this.h.imgBg.B();
        this.h.imgBg.clearAnimation();
        this.h.imgBg.setVideoItem(0);
        this.r = 0;
        this.s = 0;
        this.t = 0;
        CoroutineContext v0 = this.p.getCoroutineContext();
        r1.f(v0, 0, 1, 0);
        this.h.svgaImageview.setCallback(0);
        this.h.svgaImageview.k();
        this.h.svgaImageview.B();
        this.h.svgaImageview.clearAnimation();
        this.h.svgaImageview.setVideoItem(0);
        if (this.i != 0) {
            this.i.cancel();
            this.i.removeAllListeners();
        }
        this.i = 0;
        if (this.j != 0) {
            this.j.cancel();
            this.j.removeAllListeners();
        }
        this.j = 0;
        if (this.g != 0) {
            this.g.removeCallbacksAndMessages(0);
        }
        this.g = 0;
        this.onDetachedFromWindow();
    }

    public void onPause() {
        return;
    }

    public final void p(com.tongdaxing.xchat_core.bean.RoomMemberComeInfo p0, int p1) {
        this.b = 0;
        boolean v1 = this.h.svgaImageview.n();
        if (v1 != 0) {
            if (p1 == 0) {
                return;
            }
        }
        if (p0 != 0) {
            String p1 = p0.getCarImgUrl();
        } else {
        }
        if (0 != 0) {
            int p1 = 0.length();
            if (p1 == 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                return;
            }
            this.a = 0;
            this.b = p0;
            if (p0 != 0) {
                if (p0 != 0) {
                    String v0 = p0.getCarImgUrl();
                }
                if (v0 != 0) {
                    int p1 = v0.length();
                    if (p1 == 0) {
                    }
                    if (1 != 0) {
                    } else {
                        t.c(p0);
                        String p1 = p0.getCarImgUrl();
                        String v2 = DESUtils.DESAndBase64DecryptByCar(p1);
                        List v1 = p0.getCarCustomize();
                        SVGAExtKt.loadValueWithDynamic$default(this.h.svgaImageview, v1, v2, 1, 0, 8, 0);
                    }
                }
            }
        }
    }

    public final void q(String p0) {
        SVGAParserManager.decodeFromAssets$default(p0, this.r, 0, 4, 0);
    }

    public final boolean s() {
        if (this.n == 0) {
            if (this.o != 0) {
            } else {
            } else {
            }
            return 1;
        }
    }

    public final void t(com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo p0, com.tongdaxing.xchat_core.bean.gift.GiftInfo p1) {
        t.f(p0, "giftReceiveInfo");
        if (p1 == 0) {
            IBaseCore v2 = CoreManager.getCore(IGiftCore.class);
            int v4 = p0.getGiftId();
            GiftInfo v2 = ((IGiftCore) v2).findGiftInfoById(v4);
            if (v2 == 0) {
                return;
            }
            String v4 = p0.getRoomId();
            int v5 = p0.getRoomType();
            String v6 = p0.getNick();
            t.e(v6, "getNick(...)");
            String v6 = k.L0(v6, 6);
            StringBuilder v8 = new StringBuilder();
            v8.append(v6);
            v8.append("…");
            String v8 = v8.toString();
            String v9 = p0.getTargetNick();
            if (v9 != 0) {
                int v12 = v9.length();
                if (v12 == 0) {
                } else {
                } else {
                }
                if (1 != 0) {
                    Context v7 = this.getContext();
                    String v7 = v7.getString(R.string.all_micro);
                } else {
                    t.c(R.string.all_micro);
                    String v7 = k.L0(R.string.all_micro, v7);
                }
                StringBuilder v9 = new StringBuilder();
                v9.append(v7);
                v9.append("…");
                String v6 = v9.toString();
                int v7 = p0.getBarrageLevel();
                if (v4 != 0) {
                    int v9 = v4.length();
                    if (v9 == 0) {
                    } else {
                    } else {
                    }
                    if (1 == 0) {
                        if (v4 != 0) {
                            Long v7 = k.l(v4);
                            if (v7 != 0) {
                                long v13 = v7.longValue();
                            }
                        }
                        this.k = v13;
                        this.l = v5;
                        String v5 = p0.getAvatar();
                        this.m = v5;
                    } else {
                        this.k = v13;
                        if (v7 != 1) {
                            if (v7 != 2) {
                                if (v7 != 3) {
                                if (v7 != 99) {
                                }
                                if ("roomGift/bg_gift_effect_1.svga" != 0) {
                                int v5 = "roomGift/bg_gift_effect_1.svga".length();
                                if (v5 != 0) { /* -> :cond_ce */ }
                                } else {
                                }
                                if (1 == 0) {
                                this.n = 1;
                                c.n(this.h.groupContainer);
                                c.i(this.h.tvSuperGiftInfo);
                                String v17 = p0.getAvatar();
                                h.h(this.h.benefactorAvatar, v17, 0, 0, 0, 14, 0);
                                this.h.benefactorNick.setText(v8);
                                String v17 = p0.getTargetAvatar();
                                if (v17 == 0) { /* -> :cond_114 */ }
                                int v7 = v17.length();
                                if (v7 != 0) { /* -> :cond_112 */ }
                                if (1 == 0) { /* -> :cond_11e */ }
                                this.h.receiverAvatar.setImageResource(R.mipmap.ic_gift_avatar_default);
                                h.h(this.h.receiverAvatar, v17, 0, 0, 0, 14, 0);
                                this.h.receiverNick.setText(v6);
                                String v6 = p1.getGiftUrl();
                                h.l(this.h.giftImg, v6);
                                int v3 = p0.getGiftNum();
                                StringBuilder v6 = new StringBuilder();
                                v6.append("x");
                                v6.append(v3);
                                String v3 = v6.toString();
                                this.h.giftNumber.setText(v3);
                                Animation v5 = this.get_rotateAnim();
                                this.h.giftLightBg.setAnimation(v5);
                                c.n(this.h.bannerContainer);
                                AnimatorSet v3 = this.getAnimatorStart();
                                v3.start();
                                SVGAParserManager.decodeFromAssets$default("roomGift/bg_gift_effect_1.svga", this.s, 0, 4, 0);
                                GiftEffectsView$b v3 = this.getEffectsHandler();
                                v3.sendEmptyMessageDelayed(0, 6000, v6);
                                }
                                boolean v3 = p1.isHasEffect();
                                if (v3 != 0) {
                                String v3 = p1.getVggUrl();
                                if (v3 == 0) { /* -> :cond_198 */ }
                                int v3 = v3.length();
                                if (v3 != 0) { /* -> :cond_196 */ }
                                if (1 != 0) { /* -> :cond_1be */ }
                                if (v4 == 0) { /* -> :cond_1a6 */ }
                                int v3 = v4.length();
                                if (v3 != 0) { /* -> :cond_1a4 */ }
                                if (1 != 0) { /* -> :cond_1aa */ }
                                return;
                                try {
                                this.o = 1;
                                String v2 = p1.getVggUrl();
                                this.r(v2, 1, p1);
                                }
                                catch (Exception e) {
                                e.printStackTrace();
                                this.o = 0;
                                this.n();
                                if (v4 == 0) { /* -> :cond_1c6 */ }
                                int v0 = v4.length();
                                if (v0 != 0) { /* -> :cond_1c7 */ }
                                if (1 != 0) { /* -> :cond_1ca */ }
                                return;
                                GiftVoiceManager.playGiftEffect(v2);
                                }
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // === Inner / Anonymous Class: GiftEffectsView$a ===
    // Source file: SourceFile
    public final class GiftEffectsView$a {
        private GiftEffectsView$a() {
            super();
        }

        public GiftEffectsView$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }

    // === Inner / Anonymous Class: GiftEffectsView$b ===
    // Source file: SourceFile
    final class GiftEffectsView$b extends android.os.Handler {
        private final java.lang.ref.WeakReference a;

        public GiftEffectsView$b(com.kiyo.mobile.room.avroom.widget.gift.effct.GiftEffectsView p0) {
            t.f(p0, "giftEffects");
            Looper v0 = Looper.getMainLooper();
            super(v0);
            WeakReference v0 = new WeakReference(p0);
            this.a = v0;
        }

        public void handleMessage(android.os.Message p0) {
            t.f(p0, "msg");
            if (p0.what == 0) {
                Object p0 = this.a.get();
                if (((GiftEffectsView) p0) != 0) {
                    GiftEffectsView.g(((GiftEffectsView) p0));
                }
            }
        }

    }

    // === Inner / Anonymous Class: GiftEffectsView$c ===
    // Source file: SourceFile
    public final class GiftEffectsView$c implements com.opensource.svgaplayer.SVGAParser$c {
        final com.kiyo.mobile.room.avroom.widget.gift.effct.GiftEffectsView a;

        GiftEffectsView$c(com.kiyo.mobile.room.avroom.widget.gift.effct.GiftEffectsView p0) {
            this.a = p0;
            super();
        }

        public void onComplete(com.opensource.svgaplayer.SVGAVideoEntity p0) {
            t.f(p0, "videoItem");
            LayoutWidgetGiftEffectsBinding v0 = GiftEffectsView.i(this.a);
            v0.svgaImageview.setVideoItem(p0);
            v0.svgaImageview.w();
        }

        public void onError() {
            return;
        }

    }

    // === Inner / Anonymous Class: GiftEffectsView$d ===
    // Source file: SourceFile
    public final class GiftEffectsView$d implements com.opensource.svgaplayer.SVGAParser$c {
        final com.kiyo.mobile.room.avroom.widget.gift.effct.GiftEffectsView a;

        GiftEffectsView$d(com.kiyo.mobile.room.avroom.widget.gift.effct.GiftEffectsView p0) {
            this.a = p0;
            super();
        }

        public void onComplete(com.opensource.svgaplayer.SVGAVideoEntity p0) {
            t.f(p0, "videoItem");
            LayoutWidgetGiftEffectsBinding v0 = GiftEffectsView.i(this.a);
            d v1 = new d(p0);
            v0.imgBg.setImageDrawable(v1);
            v0.imgBg.w();
        }

        public void onError() {
            LayoutWidgetGiftEffectsBinding v0 = GiftEffectsView.i(this.a);
            v0.imgBg.B();
            v0.imgBg.clearAnimation();
            v0.imgBg.setVideoItem(0);
        }

    }

    // === Inner / Anonymous Class: GiftEffectsView$e ===
    // Source file: SourceFile
    public final class GiftEffectsView$e implements com.opensource.svgaplayer.SVGAParser$c {
        final com.kiyo.mobile.room.avroom.widget.gift.effct.GiftEffectsView a;

        GiftEffectsView$e(com.kiyo.mobile.room.avroom.widget.gift.effct.GiftEffectsView p0) {
            this.a = p0;
            super();
        }

        public void onComplete(com.opensource.svgaplayer.SVGAVideoEntity p0) {
            t.f(p0, "videoItem");
            LayoutWidgetGiftEffectsBinding v0 = GiftEffectsView.i(this.a);
            v0.svgaImageview.setVideoItem(p0);
            LayoutWidgetGiftEffectsBinding p0 = GiftEffectsView.i(this.a);
            p0.svgaImageview.w();
            LayoutWidgetGiftEffectsBinding p0 = GiftEffectsView.i(this.a);
            p0.svgaImageviewBg.setVisibility(0);
            LayoutWidgetGiftEffectsBinding p0 = GiftEffectsView.i(this.a);
            // array init new float[][2] = { 0, 1073741824 };
            ObjectAnimator p0 = ObjectAnimator.ofFloat(p0.svgaImageviewBg, "alpha", new float[][2]);
            ObjectAnimator p0 = p0.setDuration(800, "alpha");
            t.e(p0, "setDuration(...)");
            AccelerateDecelerateInterpolator v0 = new AccelerateDecelerateInterpolator();
            p0.setInterpolator(v0);
            p0.start();
            GiftInfo p0 = GiftEffectsView.h(this.a);
            GiftVoiceManager.playGiftEffect(p0);
            return;
        }

        public void onError() {
            GiftEffectsView.l(this.a, 0);
            GiftEffectsView.f(this.a);
        }

    }

    // === Inner / Anonymous Class: GiftEffectsView$f ===
    // Source file: SourceFile
    public final class GiftEffectsView$f extends android.animation.AnimatorListenerAdapter {
        final com.kiyo.mobile.room.avroom.widget.gift.effct.GiftEffectsView a;

        GiftEffectsView$f(com.kiyo.mobile.room.avroom.widget.gift.effct.GiftEffectsView p0) {
            this.a = p0;
            super();
        }

        public void onAnimationEnd(android.animation.Animator p0) {
            t.f(p0, "animation");
            this.onAnimationEnd(p0);
            GiftEffectsView.j(this.a, 0);
            GiftEffectsView.k(this.a, 0);
            LayoutWidgetGiftEffectsBinding p0 = GiftEffectsView.i(this.a);
            p0.imgBg.setCallback(0);
            p0.imgBg.k();
            p0.imgBg.B();
            p0.imgBg.clearAnimation();
            p0.imgBg.setVideoItem(0);
            LayoutWidgetGiftEffectsBinding p0 = GiftEffectsView.i(this.a);
            c.i(p0.bannerContainer);
            GiftEffectsView.f(this.a);
        }

    }
}
