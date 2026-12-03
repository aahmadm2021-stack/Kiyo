package com.kiyo.mobile.room.avroom.widget.lucky;

import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.juxiao.androidx.international.utils.f;
import com.kiyo.mobile.R;
import com.tencent.bugly.crashreport.CrashReport;
import com.tongdaxing.erban.databinding.LayoutWidgetLuckyPoundBannerBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.bean.room.LuckyPoundBannerInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import h9.h;
import io.reactivex.disposables.b;
import io.reactivex.processors.PublishProcessor;
import java.util.LinkedList;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.v;
import mb.l;
import wa.e;

// Source file: SourceFile
public final class LuckyPoundBannerView extends android.widget.LinearLayout {
    private final kotlin.f a;
    private boolean b;
    private io.reactivex.disposables.b c;
    private com.tongdaxing.xchat_core.bean.room.LuckyPoundBannerInfo d;
    private final com.tongdaxing.erban.databinding.LayoutWidgetLuckyPoundBannerBinding e;
    private final kotlin.f f;

    public LuckyPoundBannerView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public LuckyPoundBannerView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        f p1 = g.a(LazyThreadSafetyMode.NONE, LuckyPoundBannerView$luckyPoundList$2.INSTANCE);
        this.a = p1;
        LayoutInflater p1 = LayoutInflater.from(p0);
        LayoutWidgetLuckyPoundBannerBinding p1 = LayoutWidgetLuckyPoundBannerBinding.inflate(p1, this, 1);
        t.e(p1, "inflate(...)");
        this.e = p1;
        LuckyPoundBannerView$screenWidth$2 p1 = new LuckyPoundBannerView$screenWidth$2(p0);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p1);
        this.f = p0;
        d p0 = new d(this);
        this.setOnClickListener(p0);
        this.setBackgroundResource(R.mipmap.ic_lucky_pound_banner_bg);
        this.setOrientation(0);
    }

    public LuckyPoundBannerView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static float a(com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundBannerView p0, boolean p1, float p2) {
        float p0 = LuckyPoundBannerView.j(p0, p1, p2);
        return p0;
    }

    public static void b(com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundBannerView p0, android.view.View p1) {
        LuckyPoundBannerView.d(p0, p1);
    }

    public static void c(mb.l p0, Object p1) {
        LuckyPoundBannerView.k(p0, p1);
    }

    private static final void d(com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundBannerView p0, android.view.View p1) {
        t.f(p0, "this$0");
        LuckyPoundBannerInfo p0 = p0.getLuckyPoundBannerInfo();
        if (p0 != 0) {
            long v0 = p0.getRoomUid();
            if (Double.compare(v0, 0) > 0) {
                int p1 = p0.getRoomType();
                if (p1 > 0) {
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

    public static final void e(com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundBannerView p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        p0.l(p1);
    }

    public static final void f(com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundBannerView p0, com.tongdaxing.xchat_core.bean.room.LuckyPoundBannerInfo p1) {
        p0.d = p1;
    }

    public static final void g(com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundBannerView p0, boolean p1) {
        p0.b = p1;
    }

    private final com.tongdaxing.xchat_core.bean.room.LuckyPoundBannerInfo getLuckyPoundBannerInfo() {
        return this.d;
    }

    // Signature: ()Ljava/util/LinkedList<Lcom/tongdaxing/xchat_core/bean/room/LuckyPoundBannerInfo;>;
    private final java.util.LinkedList getLuckyPoundList() {
        Object v0 = this.a.getValue();
        return ((LinkedList) v0);
    }

    private final int getScreenWidth() {
        Object v0 = this.f.getValue();
        int v0 = ((Number) v0).intValue();
        return v0;
    }

    public static final void h(com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundBannerView p0) {
        p0.o();
    }

    private final android.view.animation.TranslateAnimation i() {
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
        c v0 = new c(this, v1);
        v2.setInterpolator(v0);
        LuckyPoundBannerView$a v0 = new LuckyPoundBannerView$a(this);
        v2.setAnimationListener(v0);
        v2.setDuration(8000, v1);
        return v2;
    }

    private static final float j(com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundBannerView p0, boolean p1, float p2) {
        t.f(p0, "this$0");
        float p0 = p0.m(p2, p1);
        return p0;
    }

    private static final void k(mb.l p0, Object p1) {
        t.f(p0, "$tmp0");
        p0.invoke(p1);
    }

    private final void l(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getEvent();
            if (v0 != 99) {
                int v0 = p0.getEvent();
                if (v0 == 100) {
                } else {
                } else {
                }
                if (1 != 0) {
                } else {
                }
                if (0 != 0) {
                    LuckyPoundBannerInfo p0 = 0.getLuckyPoundBannerInfo();
                    t.e(p0, "getLuckyPoundBannerInfo(...)");
                    this.setupLuckyPoundBannerView(p0);
                }
            }
        }
    }

    private final float m(float p0, boolean p1) {
        if (p1 != 0) {
            if (Double.compare(p0, 1034147594) < 0) {
            } else {
                if (Double.compare(p0, 1061997773) < 0) {
                    this.e.tvTip.setSelected(1);
                } else {
                    if (Double.compare(((((p0 - 1034147594) * 1036831949) - 1061997773) * 1080662426), 1036831949) < 0) {
                    } else {
                        if (Double.compare((((((p0 - 1034147594) * 1036831949) - 1061997773) * 1080662426) * this.e.tvTip), 1061997773) < 0) {
                            if (this.e != 0) {
                            } else {
                            }
                            if (0 == 0) {
                            } else {
                                0.setSelected(1);
                            }
                        } else {
                        }
                    }
                    return ((((((((((p0 - 1034147594) * 1036831949) - 1061997773) * 1080662426) * this.e.tvTip) - 1036831949) * 1036831949) - 1061997773) * 1080662426) + 1057652474);
                }
            }
        }
    }

    private final void n() {
        if (this.d != 0) {
            this.b = 1;
            this.e.tvTip.setSelected(0);
            String v6 = this.d.getAvatar();
            h.h(this.e.ivAvatar, v6, 1, 0, 0, 12, 0);
            int v5 = this.d.getType();
            if (v5 == 0) {
            } else {
            }
            this.e.tvEnter.setVisibility(8);
            int v5 = this.d.getType();
            if (v5 == 0) {
            } else {
            }
            this.e.ivImage.setVisibility(0);
            int v4 = this.d.getType();
            if (v4 == 0) {
                c.i(this.e.ivImage);
                this.e.ivImage.setImageDrawable(0);
            } else {
                c.n(this.e.ivImage);
                String v4 = this.d.getUrl();
                h.n(this.e.ivImage, v4);
            }
            int v4 = this.d.getType();
            if (v4 == 0) {
                Context v4 = this.getContext();
                String v0 = this.d.getTitle();
                new Object[][1][0] = v0;
                String v0 = v4.getString(R.string.room_lucky_pound_banner_tips, new Object[][1]);
            } else {
                Context v4 = this.getContext();
                String v6 = v0.getNick();
                new Object[][2][0] = v6;
                String v0 = v0.getGiftName();
                new Object[][2][new Object[][1]] = v0;
                String v0 = v4.getString(R.string.get_gift, new Object[][2]);
            }
            Spanned v0 = Html.fromHtml(v0);
            this.e.tvTip.setText(v0);
            TranslateAnimation v0 = this.i();
            this.startAnimation(v0);
        }
        if (v.a == 0) {
            this.b = 0;
        }
    }

    private final void o() {
        if (this.b == 0) {
            LinkedList v0 = this.getLuckyPoundList();
            int v0 = v0.size();
            if (v0 > 0) {
                LinkedList v0 = this.getLuckyPoundList();
                Object v0 = v0.remove(0);
                this.d = ((LuckyPoundBannerInfo) v0);
                try {
                    Context v0 = this.getContext();
                    if (v0 == 0) {
                        return;
                    }
                    boolean v0 = UIUtils.isValidContext(v0);
                    if (v0 == 0) {
                        return;
                    }
                    this.n();
                }
                catch (Exception e) {
                    CrashReport.postCatchedException(e);
                }
            }
        }
    }

    private final void setupLuckyPoundBannerView(com.tongdaxing.xchat_core.bean.room.LuckyPoundBannerInfo p0) {
        LinkedList v0 = this.getLuckyPoundList();
        v0.add(p0);
        this.o();
    }

    protected void onAttachedToWindow() {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        PublishProcessor v0 = v0.getChatRoomEventObservable();
        LuckyPoundBannerView$onAttachedToWindow$1 v1 = new LuckyPoundBannerView$onAttachedToWindow$1(this);
        e v2 = new e(v1);
        b v0 = v0.m(v2);
        this.c = v0;
        this.onAttachedToWindow();
    }

    protected void onDetachedFromWindow() {
        if (this.c != 0) {
            boolean v2 = this.c.isDisposed();
            if (v2 == 0) {
            } else {
            }
            if (0 != 0) {
                0.dispose();
            }
        }
        this.c = 0;
        this.setBackgroundResource(0);
        LinkedList v0 = this.getLuckyPoundList();
        v0.clear();
        this.clearAnimation();
        this.d = 0;
        this.onDetachedFromWindow();
    }

    // === Inner / Anonymous Class: LuckyPoundBannerView$a ===
    // Source file: SourceFile
    public final class LuckyPoundBannerView$a implements android.view.animation.Animation$AnimationListener {
        final com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundBannerView a;

        LuckyPoundBannerView$a(com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundBannerView p0) {
            this.a = p0;
            super();
        }

        public void onAnimationEnd(android.view.animation.Animation p0) {
            LuckyPoundBannerView.f(this.a, 0);
            this.a.setVisibility(8);
            LuckyPoundBannerView.g(this.a, 0);
            this.a.clearAnimation();
            LuckyPoundBannerView.h(this.a);
        }

        public void onAnimationRepeat(android.view.animation.Animation p0) {
            return;
        }

        public void onAnimationStart(android.view.animation.Animation p0) {
            this.a.setVisibility(0);
        }

    }
}
