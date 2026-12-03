package com.kiyo.mobile.room.avroom.widget.turntable;

import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.b0;
import com.juxiao.androidx.international.utils.f;
import com.kiyo.mobile.R;
import com.tencent.bugly.crashreport.CrashReport;
import com.tongdaxing.erban.databinding.LayoutWidgetGameTurntableBannerBinding;
import com.tongdaxing.xchat_core.bean.ChatRoomMessage;
import com.tongdaxing.xchat_core.bean.im.IMCustomAttachment;
import com.tongdaxing.xchat_core.bean.im.RoomTurntableAttachment;
import com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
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
public final class TurntableBannerView extends android.widget.LinearLayout {
    private final com.tongdaxing.erban.databinding.LayoutWidgetGameTurntableBannerBinding a;
    private final kotlin.f b;
    private boolean c;
    private com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails d;
    private final kotlin.f e;
    private io.reactivex.disposables.b f;

    public TurntableBannerView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public TurntableBannerView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p1 = LayoutInflater.from(p0);
        LayoutWidgetGameTurntableBannerBinding p1 = LayoutWidgetGameTurntableBannerBinding.inflate(p1, this, 1);
        t.e(p1, "inflate(...)");
        this.a = p1;
        f p1 = g.a(LazyThreadSafetyMode.NONE, TurntableBannerView$queue$2.INSTANCE);
        this.b = p1;
        TurntableBannerView$screenWidth$2 p1 = new TurntableBannerView$screenWidth$2(p0);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p1);
        this.e = p0;
        this.setBackgroundResource(R.mipmap.bg_game_turntable_banner);
    }

    public TurntableBannerView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static float a(com.kiyo.mobile.room.avroom.widget.turntable.TurntableBannerView p0, boolean p1, float p2) {
        float p0 = TurntableBannerView.h(p0, p1, p2);
        return p0;
    }

    public static void b(mb.l p0, Object p1) {
        TurntableBannerView.i(p0, p1);
    }

    public static final void c(com.kiyo.mobile.room.avroom.widget.turntable.TurntableBannerView p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        p0.j(p1);
    }

    public static final void d(com.kiyo.mobile.room.avroom.widget.turntable.TurntableBannerView p0, boolean p1) {
        p0.c = p1;
    }

    public static final void e(com.kiyo.mobile.room.avroom.widget.turntable.TurntableBannerView p0, com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p1) {
        p0.d = p1;
    }

    public static final void f(com.kiyo.mobile.room.avroom.widget.turntable.TurntableBannerView p0) {
        p0.m();
    }

    private final android.view.animation.TranslateAnimation g() {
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
        TurntableBannerView$a v0 = new TurntableBannerView$a(this);
        v2.setAnimationListener(v0);
        v2.setDuration(8000, v1);
        return v2;
    }

    // Signature: ()Ljava/util/LinkedList<Lcom/tongdaxing/xchat_core/bean/room/turntable/TurntableDetails;>;
    private final java.util.LinkedList getQueue() {
        Object v0 = this.b.getValue();
        return ((LinkedList) v0);
    }

    private final int getScreenWidth() {
        Object v0 = this.e.getValue();
        int v0 = ((Number) v0).intValue();
        return v0;
    }

    private static final float h(com.kiyo.mobile.room.avroom.widget.turntable.TurntableBannerView p0, boolean p1, float p2) {
        t.f(p0, "this$0");
        float p0 = p0.k(p2, p1);
        return p0;
    }

    private static final void i(mb.l p0, Object p1) {
        t.f(p0, "$tmp0");
        p0.invoke(p1);
    }

    private final void j(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getEvent();
            if (v0 == 128) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                ChatRoomMessage v0 = 0.getChatRoomMessage();
                if (v0 != 0) {
                    ChatRoomMessage v0 = 0.getChatRoomMessage();
                    IMCustomAttachment v0 = v0.getAttachment();
                    if (v0 == 0) {
                    } else {
                        ChatRoomMessage p0 = 0.getChatRoomMessage();
                        IMCustomAttachment p0 = p0.getAttachment();
                        t.e(p0, "getAttachment(...)");
                        if ((p0 instanceof RoomTurntableAttachment) != 0) {
                            TurntableDetails p0 = ((RoomTurntableAttachment) p0).getTurntableDetails();
                            t.e(p0, "getTurntableDetails(...)");
                            this.setupTurntableBannerView(p0);
                        }
                    }
                }
            }
        }
    }

    private final float k(float p0, boolean p1) {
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

    private final void l() {
        if (this.d != 0) {
            this.c = 1;
            String v4 = this.d.getNick();
            new Object[][2][0] = v4;
            int v4 = this.d.getGold();
            Integer v4 = Integer.valueOf(v4);
            new Object[][2][1] = v4;
            String v2 = b0.c(R.string.turntable_win_tip2, new Object[][2]);
            Spanned v2 = Html.fromHtml(v2);
            this.a.textRoom.setText(v2);
            String v4 = this.d.getAvatar();
            h.h(this.a.imageRoomAvatar, v4, 1, 0, 0, 12, 0);
            TranslateAnimation v0 = this.g();
            this.startAnimation(v0);
        } else {
        }
        if (0 == 0) {
            this.c = 0;
        }
    }

    private final void m() {
        if (this.c == 0) {
            LinkedList v0 = this.getQueue();
            boolean v0 = v0.isEmpty();
            if ((v0 ^ 1) != 0) {
                LinkedList v0 = this.getQueue();
                Object v0 = v0.get(0);
                this.d = ((TurntableDetails) v0);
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
                    this.l();
                }
                catch (Exception e) {
                    CrashReport.postCatchedException(e);
                }
            }
        }
    }

    private final void setupTurntableBannerView(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0) {
        LinkedList v0 = this.getQueue();
        v0.add(p0);
        this.m();
    }

    protected void onAttachedToWindow() {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        PublishProcessor v0 = v0.getChatRoomEventObservable();
        TurntableBannerView$onAttachedToWindow$1 v1 = new TurntableBannerView$onAttachedToWindow$1(this);
        b v2 = new b(v1);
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

    // === Inner / Anonymous Class: TurntableBannerView$a ===
    // Source file: SourceFile
    public final class TurntableBannerView$a implements android.view.animation.Animation$AnimationListener {
        final com.kiyo.mobile.room.avroom.widget.turntable.TurntableBannerView a;

        TurntableBannerView$a(com.kiyo.mobile.room.avroom.widget.turntable.TurntableBannerView p0) {
            this.a = p0;
            super();
        }

        public void onAnimationEnd(android.view.animation.Animation p0) {
            this.a.setVisibility(8);
            TurntableBannerView.e(this.a, 0);
            TurntableBannerView.d(this.a, 0);
            this.a.clearAnimation();
            TurntableBannerView.f(this.a);
        }

        public void onAnimationRepeat(android.view.animation.Animation p0) {
            return;
        }

        public void onAnimationStart(android.view.animation.Animation p0) {
            this.a.setVisibility(0);
        }

    }
}
