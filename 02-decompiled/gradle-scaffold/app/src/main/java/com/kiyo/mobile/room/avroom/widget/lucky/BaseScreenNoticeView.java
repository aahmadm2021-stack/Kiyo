package com.kiyo.mobile.room.avroom.widget.lucky;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.a;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.xchat_core.bean.im.LuckyGiftAttachment;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.manager.svg.SVGAParserManager;
import io.reactivex.disposables.b;
import io.reactivex.processors.PublishProcessor;
import java.util.Collection;
import java.util.LinkedList;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.v;
import m9.a;
import mb.l;
import wa.e;

// Source file: SourceFile
public abstract class BaseScreenNoticeView extends com.opensource.svgaplayer.SVGAImageView {
    public static final com.kiyo.mobile.room.avroom.widget.lucky.BaseScreenNoticeView$b r;
    private io.reactivex.disposables.b o;
    private boolean p;
    private final kotlin.f q;

    static {
        BaseScreenNoticeView$b v0 = new BaseScreenNoticeView$b(0);
        BaseScreenNoticeView.r = v0;
    }

    public BaseScreenNoticeView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        f p0 = g.a(LazyThreadSafetyMode.NONE, BaseScreenNoticeView$giftVoInfo$2.INSTANCE);
        this.q = p0;
        BaseScreenNoticeView$a p0 = new BaseScreenNoticeView$a(this);
        this.setCallback(p0);
    }

    public static void D(mb.l p0, Object p1) {
        BaseScreenNoticeView.L(p0, p1);
    }

    public static final void E(com.kiyo.mobile.room.avroom.widget.lucky.BaseScreenNoticeView p0) {
        p0.G();
    }

    private final String F(com.tongdaxing.xchat_core.bean.im.LuckyGiftAttachment p0) {
        double v0 = p0.getProportion();
        if (Double.compare(v0, 1079574528) == 0) {
        } else {
        }
        if (0 != 0) {
        } else {
            if (Double.compare(v0, 0x406f400000000000L) == 0) {
            } else {
            }
            if (0 != 0) {
            } else {
                if (Double.compare(v0, 0x407f400000000000L) == 0) {
                } else {
                }
                if (0 != 0) {
                } else {
                    if (Double.compare(v0, 0x408f400000000000L) == 0) {
                    } else {
                    }
                    if (0 != 0) {
                    } else {
                    }
                }
            }
        }
        return 0;
    }

    private final void G() {
        this.setVisibility(8);
        this.B();
        this.clearAnimation();
    }

    private final void H(com.tongdaxing.xchat_core.bean.im.LuckyGiftAttachment p0) {
        String v0 = this.F(p0);
        if (v0 != 0) {
            int v2 = v0.length();
            if (v2 == 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                this.J();
                return;
            }
            this.setVisibility(0);
            BaseScreenNoticeView$c v1 = new BaseScreenNoticeView$c(this, p0);
            SVGAParserManager.decodeFromAssets$default(v0, v1, 0, 4, 0);
        }
    }

    private static final void L(mb.l p0, Object p1) {
        t.f(p0, "$tmp0");
        p0.invoke(p1);
    }

    public abstract void I(com.opensource.svgaplayer.SVGAVideoEntity p0, com.tongdaxing.xchat_core.bean.im.LuckyGiftAttachment p1);

    protected final void J() {
        if (this.p != 0) {
            return;
        }
        LinkedList v0 = this.getGiftVoInfo();
        boolean v0 = a.a(v0);
        if (v0 != 0) {
            this.p = 0;
            this.G();
            return;
        }
        LinkedList v0 = this.getGiftVoInfo();
        Object v0 = v0.removeFirst();
        if (((LuckyGiftAttachment) v0) != 0) {
            this.H(((LuckyGiftAttachment) v0));
        } else {
        }
        if (0 == 0) {
            this.p = 0;
            this.G();
        }
    }

    protected final boolean K() {
        return this.p;
    }

    public abstract void M(com.tongdaxing.xchat_core.manager.log.RoomEvent p0);

    protected void N(android.text.SpannableStringBuilder p0, int p1, int p2, int p3) {
        t.f(p0, "builder");
        Context v1 = this.getContext();
        int p3 = a.getColor(v1, p3);
        ForegroundColorSpan v0 = new ForegroundColorSpan(p3);
        p0.setSpan(v0, p1, p2, 33);
    }

    // Signature: ()Ljava/util/LinkedList<Lcom/tongdaxing/xchat_core/bean/im/LuckyGiftAttachment;>;
    protected final java.util.LinkedList getGiftVoInfo() {
        Object v0 = this.q.getValue();
        return ((LinkedList) v0);
    }

    protected void onAttachedToWindow() {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        PublishProcessor v0 = v0.getChatRoomEventObservable();
        BaseScreenNoticeView$onAttachedToWindow$1 v1 = new BaseScreenNoticeView$onAttachedToWindow$1(this);
        a v2 = new a(v1);
        b v0 = v0.m(v2);
        this.o = v0;
        this.onAttachedToWindow();
    }

    protected void onDetachedFromWindow() {
        this.onDetachedFromWindow();
        this.G();
        if (this.o != 0) {
            boolean v2 = this.o.isDisposed();
            if (v2 == 0) {
            } else {
            }
            if (0 != 0) {
                0.dispose();
            }
        }
        this.o = 0;
    }

    protected final void setAnim(boolean p0) {
        this.p = p0;
    }

    // === Inner / Anonymous Class: BaseScreenNoticeView$a ===
    // Source file: SourceFile
    public final class BaseScreenNoticeView$a implements com.opensource.svgaplayer.b {
        final com.kiyo.mobile.room.avroom.widget.lucky.BaseScreenNoticeView a;

        BaseScreenNoticeView$a(com.kiyo.mobile.room.avroom.widget.lucky.BaseScreenNoticeView p0) {
            this.a = p0;
            super();
        }

        public void a() {
            this.a.setAnim(0);
            LinkedList v0 = this.a.getGiftVoInfo();
            boolean v0 = v0.isEmpty();
            if ((v0 ^ 1) != 0) {
                this.a.J();
            } else {
                this.a.setVisibility(8);
                this.a.setAnim(0);
                BaseScreenNoticeView.E(this.a);
            }
        }

        public void b(int p0, double p1) {
            return;
        }

        public void c() {
            return;
        }

        public void onPause() {
            return;
        }

    }

    // === Inner / Anonymous Class: BaseScreenNoticeView$b ===
    // Source file: SourceFile
    public final class BaseScreenNoticeView$b {
        private BaseScreenNoticeView$b() {
            super();
        }

        public BaseScreenNoticeView$b(kotlin.jvm.internal.o p0) {
            super();
        }

    }

    // === Inner / Anonymous Class: BaseScreenNoticeView$c ===
    // Source file: SourceFile
    public final class BaseScreenNoticeView$c implements com.opensource.svgaplayer.SVGAParser$c {
        final com.kiyo.mobile.room.avroom.widget.lucky.BaseScreenNoticeView a;
        final com.tongdaxing.xchat_core.bean.im.LuckyGiftAttachment b;

        BaseScreenNoticeView$c(com.kiyo.mobile.room.avroom.widget.lucky.BaseScreenNoticeView p0, com.tongdaxing.xchat_core.bean.im.LuckyGiftAttachment p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public void onComplete(com.opensource.svgaplayer.SVGAVideoEntity p0) {
            t.f(p0, "videoItem");
            this.a.I(p0, this.b);
            this.a.setAnim(1);
        }

        public void onError() {
            this.a.setAnim(0);
            BaseScreenNoticeView.E(this.a);
        }

    }
}
