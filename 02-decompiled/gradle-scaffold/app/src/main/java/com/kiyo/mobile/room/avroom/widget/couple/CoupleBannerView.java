package com.kiyo.mobile.room.avroom.widget.couple;

import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.databinding.LayoutWidgetCoupleBannerBinding;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.xchat_core.bean.ChatRoomMessage;
import com.tongdaxing.xchat_core.bean.im.IMCustomAttachment;
import com.tongdaxing.xchat_core.bean.im.RoomCoupleUpMicroAttachment;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import io.reactivex.disposables.b;
import io.reactivex.processors.PublishProcessor;
import java.util.AbstractCollection;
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
public final class CoupleBannerView extends android.widget.LinearLayout {
    private io.reactivex.disposables.b a;
    private boolean b;
    private final kotlin.f c;
    private final kotlin.f d;
    private final com.tongdaxing.erban.databinding.LayoutWidgetCoupleBannerBinding e;
    private final kotlin.f f;

    public CoupleBannerView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public CoupleBannerView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        CoupleBannerView$screenWidth$2 p1 = new CoupleBannerView$screenWidth$2(p0);
        f p1 = g.a(LazyThreadSafetyMode.NONE, p1);
        this.c = p1;
        f p1 = g.a(LazyThreadSafetyMode.NONE, CoupleBannerView$coupleQueue$2.INSTANCE);
        this.d = p1;
        LayoutInflater p1 = LayoutInflater.from(p0);
        LayoutWidgetCoupleBannerBinding p1 = LayoutWidgetCoupleBannerBinding.inflate(p1, this, 1);
        t.e(p1, "inflate(...)");
        this.e = p1;
        this.setBackgroundResource(R.mipmap.ic_couple_banner_bg);
        this.setOrientation(0);
        CoupleBannerView$translateAnimation$2 p1 = new CoupleBannerView$translateAnimation$2(this, p0);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p1);
        this.f = p0;
    }

    public CoupleBannerView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static void a(mb.l p0, Object p1) {
        CoupleBannerView.g(p0, p1);
    }

    public static final int b(com.kiyo.mobile.room.avroom.widget.couple.CoupleBannerView p0) {
        int p0 = p0.getScreenWidth();
        return p0;
    }

    public static final void c(com.kiyo.mobile.room.avroom.widget.couple.CoupleBannerView p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        p0.h(p1);
    }

    public static final float d(com.kiyo.mobile.room.avroom.widget.couple.CoupleBannerView p0, float p1, boolean p2) {
        float p0 = p0.j(p1, p2);
        return p0;
    }

    public static final void e(com.kiyo.mobile.room.avroom.widget.couple.CoupleBannerView p0, boolean p1) {
        p0.b = p1;
    }

    public static final void f(com.kiyo.mobile.room.avroom.widget.couple.CoupleBannerView p0) {
        p0.k();
    }

    private static final void g(mb.l p0, Object p1) {
        t.f(p0, "$tmp0");
        p0.invoke(p1);
    }

    // Signature: ()Ljava/util/LinkedList<Lcom/tongdaxing/xchat_core/bean/im/RoomCoupleUpMicroAttachment;>;
    private final java.util.LinkedList getCoupleQueue() {
        Object v0 = this.d.getValue();
        return ((LinkedList) v0);
    }

    private final int getScreenWidth() {
        Object v0 = this.c.getValue();
        int v0 = ((Number) v0).intValue();
        return v0;
    }

    private final android.view.animation.TranslateAnimation getTranslateAnimation() {
        Object v0 = this.f.getValue();
        return ((TranslateAnimation) v0);
    }

    private final void h(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getEvent();
            if (v0 == 122) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                this.i(0);
            }
        }
    }

    private final void i(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        ChatRoomMessage p0 = p0.getChatRoomMessage();
        if (p0 != 0) {
            IMCustomAttachment p0 = p0.getAttachment();
        } else {
        }
        if ((0 instanceof RoomCoupleUpMicroAttachment) != 0) {
        } else {
        }
        if (0 != 0) {
            LinkedList v0 = this.getCoupleQueue();
            v0.add(0);
            this.k();
        }
        if (v.a == 0) {
            LogUtil.d("CoupleBannerView", "do parseRoomCoupleUpMicroEvent -- attachment is null.");
        }
    }

    private final float j(float p0, boolean p1) {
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

    private final void k() {
        if (this.b == 0) {
            LinkedList v0 = this.getCoupleQueue();
            boolean v0 = v0.isEmpty();
            if ((v0 ^ 1) != 0) {
                LinkedList v0 = this.getCoupleQueue();
                Object v0 = v0.removeFirst();
                if (((RoomCoupleUpMicroAttachment) v0) != 0) {
                    this.b = 1;
                    String v3 = ((RoomCoupleUpMicroAttachment) v0).getOwnerNick();
                    String v0 = ((RoomCoupleUpMicroAttachment) v0).getTargetNick();
                    int v4 = v3.length();
                    if (v4 > 10) {
                        t.c(v3);
                        String v3 = v3.substring(0, 10);
                        t.e(v3, "this as java.lang.String…ing(startIndex, endIndex)");
                        StringBuilder v4 = new StringBuilder();
                        v4.append(v3);
                        v4.append("...");
                        String v3 = v4.toString();
                    }
                    int v4 = v0.length();
                    if (v4 > 10) {
                        t.c(v0);
                        String v0 = v0.substring(0, 10);
                        t.e(v0, "this as java.lang.String…ing(startIndex, endIndex)");
                        StringBuilder v4 = new StringBuilder();
                        v4.append(v0);
                        v4.append("...");
                        String v0 = v4.toString();
                    }
                    Context v5 = this.getContext();
                    new Object[][2][0] = v3;
                    new Object[][2][1] = v0;
                    String v0 = v5.getString(R.string.banner_cp_up_mic, new Object[][2]);
                    Spanned v0 = Html.fromHtml(v0);
                    this.e.tvCoupleNick.setText(v0);
                    TranslateAnimation v0 = this.getTranslateAnimation();
                    this.startAnimation(v0);
                } else {
                }
                if (0 == 0) {
                    LogUtil.d("CoupleBannerView", "do startPlay -- data is invalid.");
                    LinkedList v2 = this.getCoupleQueue();
                    boolean v2 = v2.isEmpty();
                    StringBuilder v3 = new StringBuilder();
                    v3.append("do startPlay -- isPlaying : ");
                    v3.append(this.b);
                    v3.append(", coupleQueue is empty : ");
                    v3.append(v2);
                    v3.append(".");
                    String v0 = v3.toString();
                    LogUtil.d("CoupleBannerView", v0);
                }
            }
        }
    }

    protected void onAttachedToWindow() {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        PublishProcessor v0 = v0.getChatRoomEventObservable();
        CoupleBannerView$onAttachedToWindow$1 v1 = new CoupleBannerView$onAttachedToWindow$1(this);
        a v2 = new a(v1);
        b v0 = v0.m(v2);
        this.a = v0;
        this.onAttachedToWindow();
    }

    protected void onDetachedFromWindow() {
        if (this.a != 0) {
            boolean v2 = this.a.isDisposed();
            if (v2 == 0) {
            } else {
            }
            if (0 != 0) {
                0.dispose();
            }
        }
        this.a = 0;
        f.g(this.e.ivCoupleTitle);
        LinkedList v0 = this.getCoupleQueue();
        v0.clear();
        this.clearAnimation();
        this.setBackgroundResource(0);
        this.onDetachedFromWindow();
    }

    // === Inner / Anonymous Class: CoupleBannerView$translateAnimation$2$a ===
    // Source file: SourceFile
    public final class CoupleBannerView$translateAnimation$2$a implements android.view.animation.Animation$AnimationListener {
        final com.kiyo.mobile.room.avroom.widget.couple.CoupleBannerView a;

        CoupleBannerView$translateAnimation$2$a(com.kiyo.mobile.room.avroom.widget.couple.CoupleBannerView p0) {
            this.a = p0;
            super();
        }

        public void onAnimationEnd(android.view.animation.Animation p0) {
            this.a.setVisibility(8);
            CoupleBannerView.e(this.a, 0);
            this.a.clearAnimation();
            CoupleBannerView.f(this.a);
        }

        public void onAnimationRepeat(android.view.animation.Animation p0) {
            return;
        }

        public void onAnimationStart(android.view.animation.Animation p0) {
            this.a.setVisibility(0);
        }

    }
}
