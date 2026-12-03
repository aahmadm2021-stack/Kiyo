package com.kiyo.mobile.room.avroom.widget.lucky;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.databinding.LayoutLuckyGiftViewBinding;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.ChatRoomMessage;
import com.tongdaxing.xchat_core.bean.im.IMCustomAttachment;
import com.tongdaxing.xchat_core.bean.im.LuckyGiftAttachment;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.play.GiftVoiceManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import io.reactivex.disposables.b;
import io.reactivex.processors.PublishProcessor;
import java.util.Arrays;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.z;
import kotlin.v;
import mb.l;
import wa.e;

// Source file: SourceFile
public final class LuckyGiftView extends android.widget.RelativeLayout {
    private final com.tongdaxing.erban.databinding.LayoutLuckyGiftViewBinding a;
    private io.reactivex.disposables.b b;
    private final kotlin.f c;

    public LuckyGiftView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public LuckyGiftView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p0 = LayoutInflater.from(p0);
        LayoutLuckyGiftViewBinding p0 = LayoutLuckyGiftViewBinding.inflate(p0, this, 1);
        t.e(p0, "inflate(...)");
        this.a = p0;
        this.setBackgroundResource(R.drawable.bg_lucky_gift_low);
        LuckyGiftView$scaleAnim$2 p0 = new LuckyGiftView$scaleAnim$2(this);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p0);
        this.c = p0;
    }

    public LuckyGiftView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static void a(mb.l p0, Object p1) {
        LuckyGiftView.c(p0, p1);
    }

    public static final void b(com.kiyo.mobile.room.avroom.widget.lucky.LuckyGiftView p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        p0.d(p1);
    }

    private static final void c(mb.l p0, Object p1) {
        t.f(p0, "$tmp0");
        p0.invoke(p1);
    }

    private final void d(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getEvent();
            if (v0 == 52) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                ChatRoomMessage p0 = 0.getChatRoomMessage();
                if (p0 != 0) {
                    IMCustomAttachment p0 = p0.getAttachment();
                } else {
                }
                if ((0 instanceof LuckyGiftAttachment) != 0) {
                } else {
                }
                if (0 != 0) {
                    IBaseCore v0 = CoreManager.getCore(IAuthCore.class);
                    if (((IAuthCore) v0) != 0) {
                        long v4 = 0.getUid();
                        long v6 = ((IAuthCore) v0).getCurrentUid();
                        if (Double.compare(v4, v6) == 0) {
                        } else {
                        }
                        if (0 != 0) {
                        } else {
                        }
                        if (0 != 0) {
                            this.setVisibility(0);
                            this.clearAnimation();
                            this.setupLuckyGiftView(0);
                        }
                        if (v.a == 0) {
                            this.setVisibility(8);
                            this.clearAnimation();
                        }
                    }
                }
            }
        }
    }

    private final android.view.animation.ScaleAnimation getScaleAnim() {
        Object v0 = this.c.getValue();
        return ((ScaleAnimation) v0);
    }

    private final void setupLuckyGiftView(com.tongdaxing.xchat_core.bean.im.LuckyGiftAttachment p0) {
        double v0 = p0.getOutputGold();
        double v1 = p0.getProportion();
        Context v3 = this.getContext();
        Resources v3 = v3.getResources();
        String v3 = v3.getString(R.string.fee_room_coins);
        t.e(v3, "getString(...)");
        String v0 = String.valueOf(((int) v0));
        new Object[][1][0] = v0;
        Object[] v0 = Arrays.copyOf(new Object[][1], 1);
        String v0 = String.format(Locale.US, v3, v0);
        t.e(v0, "format(locale, format, *args)");
        this.a.tvLowOutputGold.setText(v0);
        Context v1 = this.getContext();
        Resources v1 = v1.getResources();
        String v1 = v1.getString(R.string.congratulations_on_getting);
        t.e(v1, "getString(...)");
        Integer v6 = Integer.valueOf(((int) v1));
        new Object[][1][0] = v6;
        Object[] v4 = Arrays.copyOf(new Object[][1], 1);
        String v1 = String.format(Locale.US, v1, v4);
        t.e(v1, "format(locale, format, *args)");
        this.a.tvLowProportion.setText(v1);
        ScaleAnimation v0 = this.getScaleAnim();
        this.startAnimation(v0);
        if (((int) v1) >= 500) {
            GiftVoiceManager.INSTANCE.playRawMusic(R.raw.lucky_gift_notice);
        }
    }

    protected void onAttachedToWindow() {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        PublishProcessor v0 = v0.getChatRoomEventObservable();
        LuckyGiftView$onAttachedToWindow$1 v1 = new LuckyGiftView$onAttachedToWindow$1(this);
        b v2 = new b(v1);
        b v0 = v0.m(v2);
        this.b = v0;
        this.onAttachedToWindow();
    }

    protected void onDetachedFromWindow() {
        this.setBackgroundResource(0);
        this.clearAnimation();
        if (this.b != 0) {
            boolean v2 = this.b.isDisposed();
            if (v2 == 0) {
            } else {
            }
            if (0 != 0) {
                0.dispose();
            }
        }
        this.b = 0;
        ScaleAnimation v0 = this.getScaleAnim();
        v0.cancel();
        this.onDetachedFromWindow();
    }

    // === Inner / Anonymous Class: LuckyGiftView$scaleAnim$2$a ===
    // Source file: SourceFile
    public final class LuckyGiftView$scaleAnim$2$a implements android.view.animation.Animation$AnimationListener {
        final com.kiyo.mobile.room.avroom.widget.lucky.LuckyGiftView a;

        LuckyGiftView$scaleAnim$2$a(com.kiyo.mobile.room.avroom.widget.lucky.LuckyGiftView p0) {
            this.a = p0;
            super();
        }

        public void onAnimationEnd(android.view.animation.Animation p0) {
            this.a.setVisibility(8);
        }

        public void onAnimationRepeat(android.view.animation.Animation p0) {
            return;
        }

        public void onAnimationStart(android.view.animation.Animation p0) {
            this.a.setVisibility(0);
        }

    }
}
