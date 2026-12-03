package com.kiyo.mobile.room.avroom.widget.redpackage;

import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.juxiao.androidx.international.utils.f;
import com.kiyo.mobile.R;
import com.tencent.bugly.crashreport.CrashReport;
import com.tongdaxing.erban.databinding.LayoutWidgetLuckyBagBannerBinding;
import com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import h9.h;
import io.reactivex.disposables.b;
import io.reactivex.processors.PublishProcessor;
import java.util.Collection;
import java.util.LinkedList;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.v;
import mb.l;
import wa.e;

// Source file: SourceFile
public final class LuckyBagBannerView extends android.widget.RelativeLayout {
    private final com.tongdaxing.erban.databinding.LayoutWidgetLuckyBagBannerBinding a;
    private final kotlin.f b;
    private boolean c;
    private com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo d;
    private final kotlin.f e;
    private io.reactivex.disposables.b f;

    public LuckyBagBannerView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public LuckyBagBannerView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p1 = LayoutInflater.from(p0);
        LayoutWidgetLuckyBagBannerBinding p1 = LayoutWidgetLuckyBagBannerBinding.inflate(p1, this, 1);
        t.e(p1, "inflate(...)");
        this.a = p1;
        f p1 = g.a(LazyThreadSafetyMode.NONE, LuckyBagBannerView$queue$2.INSTANCE);
        this.b = p1;
        LuckyBagBannerView$screenWidth$2 p1 = new LuckyBagBannerView$screenWidth$2(p0);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p1);
        this.e = p0;
        b p0 = new b(this);
        this.setOnClickListener(p0);
    }

    public LuckyBagBannerView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static float a(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagBannerView p0, boolean p1, float p2) {
        float p0 = LuckyBagBannerView.k(p0, p1, p2);
        return p0;
    }

    public static void b(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagBannerView p0, android.view.View p1) {
        LuckyBagBannerView.d(p0, p1);
    }

    public static void c(mb.l p0, Object p1) {
        LuckyBagBannerView.l(p0, p1);
    }

    private static final void d(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagBannerView p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.d != 0) {
            long v0 = p0.d.getRoomUid();
            if (Double.compare(v0, 0) > 0) {
                AvRoomDataManager p1 = AvRoomDataManager.get();
                int v0 = p0.d.getRoomType();
                boolean p1 = p1.roomTypeValid(v0);
                if (p1 != 0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    AvRoomDataManager p1 = AvRoomDataManager.get();
                    long v0 = 0.getRoomUid();
                    int v2 = 0.getRoomType();
                    String p0 = 0.getAvatar();
                    p1.skipRoom(v0, v1, v2, p0);
                }
            }
        }
    }

    public static final com.tongdaxing.erban.databinding.LayoutWidgetLuckyBagBannerBinding e(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagBannerView p0) {
        return p0.a;
    }

    public static final void f(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagBannerView p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        p0.m(p1);
    }

    public static final void g(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagBannerView p0, com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p1) {
        p0.d = p1;
    }

    // Signature: ()Ljava/util/LinkedList<Lcom/tongdaxing/xchat_core/bean/room/lucky/LuckyBagInfo;>;
    private final java.util.LinkedList getQueue() {
        Object v0 = this.b.getValue();
        return ((LinkedList) v0);
    }

    private final int getScreenWidth() {
        Object v0 = this.e.getValue();
        int v0 = ((Number) v0).intValue();
        return v0;
    }

    public static final void h(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagBannerView p0, boolean p1) {
        p0.c = p1;
    }

    public static final void i(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagBannerView p0) {
        p0.p();
    }

    private final android.view.animation.TranslateAnimation j() {
        int v1 = View$MeasureSpec.makeMeasureSpec(0, 0);
        int v0 = View$MeasureSpec.makeMeasureSpec(0, 0);
        this.measure(v1, v0);
        int v0 = this.getMeasuredWidth();
        Context v1 = this.getContext();
        t.e(v1, "getContext(...)");
        boolean v1 = f.a(v1);
        if (v1 != 0) {
        } else {
            int v3 = this.getScreenWidth();
        }
        if (v1 != 0) {
            int v0 = this.getScreenWidth();
        } else {
        }
        TranslateAnimation v2 = new TranslateAnimation(((float) v3), (-((float) v0)), 0, 0);
        a v0 = new a(this, v1);
        v2.setInterpolator(v0);
        LuckyBagBannerView$a v0 = new LuckyBagBannerView$a(this);
        v2.setAnimationListener(v0);
        v2.setDuration(8000, v1);
        return v2;
    }

    private static final float k(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagBannerView p0, boolean p1, float p2) {
        t.f(p0, "this$0");
        float p0 = p0.n(p2, p1);
        return p0;
    }

    private static final void l(mb.l p0, Object p1) {
        t.f(p0, "$tmp0");
        p0.invoke(p1);
    }

    private final void m(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getEvent();
            if (v0 == 118) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                LuckyBagInfo p0 = 0.getLuckyBagInfo();
                t.e(p0, "getLuckyBagInfo(...)");
                this.setupLuckyBagBannerView(p0);
            }
        }
    }

    private final float n(float p0, boolean p1) {
        if (p1 != 0) {
            if (Double.compare(p0, 1034147594) < 0) {
            } else {
                if (Double.compare(p0, 1061997773) < 0) {
                } else {
                    if (Double.compare(((((p0 - 1034147594) * 1036831949) - 1061997773) * 1080662426), 1036831949) < 0) {
                    } else {
                        if (Double.compare((((((p0 - 1034147594) * 1036831949) - 1061997773) * 1080662426) * Double.compare(p0, 1061997773)), 1061997773) < 0) {
                        } else {
                        }
                    }
                    return ((((((((((p0 - 1034147594) * 1036831949) - 1061997773) * 1080662426) * Double.compare(p0, 1061997773)) - 1036831949) * 1036831949) - 1061997773) * 1080662426) + 1057652474);
                }
            }
        }
    }

    private final void o() {
        if (this.d != 0) {
            this.c = 1;
            Context v4 = this.getContext();
            String v6 = this.d.getNick();
            new Object[][2][0] = v6;
            long v6 = this.d.getTotalGold();
            String v6 = String.valueOf(v6, v7);
            new Object[][2][1] = v6;
            String v4 = v4.getString(R.string.room_lucky_bag_banner, new Object[][2]);
            Spanned v4 = Html.fromHtml(v4);
            this.a.tvLuckyTip.setText(v4);
            String v5 = this.d.getAvatar();
            h.h(this.a.userLuckyAvatar, v5, 1, 0, 0, 12, 0);
            this.a.tvLuckyTip.setSelected(1);
            TranslateAnimation v0 = this.j();
            this.startAnimation(v0);
        } else {
        }
        if (0 == 0) {
            this.c = 0;
        }
    }

    private final void p() {
        if (this.c == 0) {
            LinkedList v0 = this.getQueue();
            boolean v0 = v0.isEmpty();
            if ((v0 ^ 1) != 0) {
                LinkedList v0 = this.getQueue();
                Object v0 = v0.get(0);
                this.d = ((LuckyBagInfo) v0);
                LinkedList v0 = this.getQueue();
                v0.remove(0);
                try {
                    Context v0 = this.getContext();
                    if (v0 == 0) {
                        return;
                    }
                    if ((v0 instanceof FragmentActivity) != 0) {
                        Context v0 = this.getContext();
                        t.d(v0, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        boolean v0 = UIUtils.checkActivityValid(((FragmentActivity) v0));
                        if (v0 == 0) {
                            return;
                        }
                    }
                    this.o();
                }
                catch (Exception e) {
                    CrashReport.postCatchedException(e);
                }
            }
        }
    }

    private final void setupLuckyBagBannerView(com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p0) {
        LinkedList v0 = this.getQueue();
        v0.add(p0);
        this.p();
    }

    protected void onAttachedToWindow() {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        PublishProcessor v0 = v0.getChatRoomEventObservable();
        LuckyBagBannerView$onAttachedToWindow$1 v1 = new LuckyBagBannerView$onAttachedToWindow$1(this);
        c v2 = new c(v1);
        b v0 = v0.m(v2);
        this.f = v0;
        this.onAttachedToWindow();
    }

    protected void onDetachedFromWindow() {
        if (this.f != 0) {
            boolean v2 = this.f.isDisposed();
            if (v2 == 0) {
            } else {
            }
            if (0 != 0) {
                0.dispose();
            }
        }
        this.f = 0;
        this.clearAnimation();
        LinkedList v0 = this.getQueue();
        v0.clear();
        this.onDetachedFromWindow();
    }

    // === Inner / Anonymous Class: LuckyBagBannerView$a ===
    // Source file: SourceFile
    public final class LuckyBagBannerView$a implements android.view.animation.Animation$AnimationListener {
        final com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagBannerView a;

        LuckyBagBannerView$a(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagBannerView p0) {
            this.a = p0;
            super();
        }

        public void onAnimationEnd(android.view.animation.Animation p0) {
            LayoutWidgetLuckyBagBannerBinding p0 = LuckyBagBannerView.e(this.a);
            p0.tvLuckyTip.setSelected(0);
            this.a.setVisibility(8);
            LuckyBagBannerView.g(this.a, 0);
            LuckyBagBannerView.h(this.a, 0);
            this.a.clearAnimation();
            LuckyBagBannerView.i(this.a);
        }

        public void onAnimationRepeat(android.view.animation.Animation p0) {
            return;
        }

        public void onAnimationStart(android.view.animation.Animation p0) {
            this.a.setVisibility(0);
        }

    }
}
