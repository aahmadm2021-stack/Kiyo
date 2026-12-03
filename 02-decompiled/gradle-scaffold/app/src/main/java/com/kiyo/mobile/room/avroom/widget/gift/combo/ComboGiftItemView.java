package com.kiyo.mobile.room.avroom.widget.gift.combo;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.ScaleAnimation;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.erban.databinding.ItemComboGiftLayoutBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.bean.gift.ComboGiftVoInfo;
import h9.h;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.ranges.l;

// Source file: SourceFile
public final class ComboGiftItemView extends androidx.constraintlayout.widget.ConstraintLayout {
    private com.tongdaxing.xchat_core.bean.gift.ComboGiftVoInfo a;
    private final com.tongdaxing.erban.databinding.ItemComboGiftLayoutBinding b;
    private long c;
    private long d;
    private boolean e;
    private android.util.SparseArray f;
    private long g;
    private final Runnable h;
    private final Runnable i;
    private final kotlin.f j;
    private final kotlin.f k;
    private final kotlin.f l;

    public ComboGiftItemView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        LayoutInflater p1 = LayoutInflater.from(p0);
        ItemComboGiftLayoutBinding p1 = ItemComboGiftLayoutBinding.inflate(p1, this, 1);
        t.e(p1, "inflate(...)");
        this.b = p1;
        SparseArray p1 = new SparseArray();
        this.f = p1;
        a p1 = new a(this);
        this.h = p1;
        b p1 = new b(this);
        this.i = p1;
        f p1 = g.a(LazyThreadSafetyMode.NONE, ComboGiftItemView$scaleAnim$2.INSTANCE);
        this.j = p1;
        ComboGiftItemView$_enterAnim$2 p1 = new ComboGiftItemView$_enterAnim$2(p0, this);
        f p1 = g.a(LazyThreadSafetyMode.NONE, p1);
        this.k = p1;
        ComboGiftItemView$_exitAnim$2 p1 = new ComboGiftItemView$_exitAnim$2(p0, this);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p1);
        this.l = p0;
        ObjectAnimator p0 = this.get_enterAnim();
        p0.start();
    }

    public ComboGiftItemView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    private final android.view.animation.ScaleAnimation getScaleAnim() {
        Object v0 = this.j.getValue();
        return ((ScaleAnimation) v0);
    }

    private final android.animation.ObjectAnimator get_enterAnim() {
        Object v0 = this.k.getValue();
        return ((ObjectAnimator) v0);
    }

    private final android.animation.ObjectAnimator get_exitAnim() {
        Object v0 = this.l.getValue();
        return ((ObjectAnimator) v0);
    }

    public static void k(com.kiyo.mobile.room.avroom.widget.gift.combo.ComboGiftItemView p0) {
        ComboGiftItemView.t(p0);
    }

    public static void l(com.kiyo.mobile.room.avroom.widget.gift.combo.ComboGiftItemView p0) {
        ComboGiftItemView.v(p0);
    }

    public static final void m(com.kiyo.mobile.room.avroom.widget.gift.combo.ComboGiftItemView p0) {
        p0.r();
    }

    public static final com.tongdaxing.erban.databinding.ItemComboGiftLayoutBinding n(com.kiyo.mobile.room.avroom.widget.gift.combo.ComboGiftItemView p0) {
        return p0.b;
    }

    public static final void o(com.kiyo.mobile.room.avroom.widget.gift.combo.ComboGiftItemView p0, com.tongdaxing.xchat_core.bean.gift.ComboGiftVoInfo p1) {
        p0.a = p1;
    }

    private final void p() {
        this.removeCallbacks(this.h);
        this.e = 0;
    }

    private final void r() {
        ScaleAnimation v1 = this.getScaleAnim();
        this.b.tvGiftCombo.startAnimation(v1);
    }

    private final void s() {
        this.removeCallbacks(this.i);
        this.postDelayed(this.i, 2000, v2);
    }

    private static final void t(com.kiyo.mobile.room.avroom.widget.gift.combo.ComboGiftItemView p0) {
        t.f(p0, "this$0");
        ObjectAnimator p0 = p0.get_exitAnim();
        p0.start();
    }

    private final void u(long p0) {
        this.e = 1;
        this.postDelayed(this.h, p0, p1);
    }

    private static final void v(com.kiyo.mobile.room.avroom.widget.gift.combo.ComboGiftItemView p0) {
        t.f(p0, "this$0");
        if (Double.compare(p0.d, p0.c) < 0) {
            p0.e = 1;
            p0.d = (p0.d + 1);
            StringBuilder v5 = new StringBuilder();
            v5.append("x");
            v5.append((p0.d + 1), v1);
            String v0 = v5.toString();
            p0.b.tvGiftCombo.setText(v0);
            ScaleAnimation v1 = p0.getScaleAnim();
            p0.b.tvGiftCombo.startAnimation(v1);
            if (p0.a == 0) {
            } else {
                long v4 = System.currentTimeMillis();
                p0.a.setStartTime(v4, v5);
            }
            Object v0 = p0.f.get(((int) (p0.d + 1)));
            if (((Long) v0) == 0) {
            } else {
                long v0 = 200.longValue();
            }
            p0.u(v0, ((int) (p0.d + 1)));
            p0.removeCallbacks(p0.i);
        } else {
            p0.e = 0;
            p0.s();
        }
    }

    public final com.tongdaxing.xchat_core.bean.gift.ComboGiftVoInfo getComboGiftVoInfo() {
        return this.a;
    }

    public final void q() {
        this.b.ivAvatar.setImageDrawable(0);
        this.b.tvNick.setText("");
        this.b.tvContent.setText("");
        this.b.ivGift.setImageDrawable(0);
        this.b.ivHeadwear.setImageDrawable(0);
        this.f.clear();
        this.d = 0;
        this.a = 0;
        this.p();
        this.removeCallbacks(this.i);
    }

    public final void w() {
        ObjectAnimator v0 = this.get_enterAnim();
        v0.start();
    }

    public final void x(com.tongdaxing.xchat_core.bean.gift.ComboGiftVoInfo p0) {
        if (p0 != 0) {
            ObjectAnimator v2 = this.get_exitAnim();
            boolean v2 = v2.isRunning();
            if (v2 != 0) {
                ObjectAnimator v2 = this.get_enterAnim();
                v2.cancel();
            }
            if (this.a != 0) {
                String v2 = this.a.getComboId();
            } else {
            }
            String v4 = p0.getComboId();
            boolean v2 = t.a(0, v4);
            if (v2 != 0) {
                if (Double.compare(this.d, 0) > 0) {
                    if (this.a != 0) {
                        boolean v2 = this.a.isApiRequest();
                        if (v2 == 0) {
                        } else {
                        }
                        if (0 != 0) {
                            long v10 = p0.getComboFrequencyCount();
                            if (Double.compare((this.d + 1), v10) != 0) {
                                long v10 = p0.getComboFrequencyCount();
                                if (Double.compare(this.d, v10) >= 0) {
                                return;
                                }
                                long v8 = p0.getGiftSendTime();
                                long v10 = p0.getComboFrequencyCount();
                                this.c = v10;
                                long v10 = p0.getComboFrequencyCount();
                                long v8 = l.i((((v8 - this.g) / v10) - this.d), v13, 50, v15, 200, v17);
                                long v10 = p0.getComboFrequencyCount();
                                if (0 < ((int) (v10 - this.d))) {
                                Long v11 = Long.valueOf(v8, v9);
                                this.f.put(((int) ((this.d + ((long) 0)) + 1)), v11);
                                // loop back -> :goto_83
                                }
                                if (this.e == 0) {
                                this.u(v8, v9);
                                }
                                this.a = p0;
                                p0.setGiftAnim(ComboGiftVoInfo$GiftAnim.LOADING);
                                this.s();
                                if (this.a != 0) {
                                String v3 = this.a.getComboId();
                                }
                                long v1 = p0.getComboFrequencyCount();
                                StringBuilder v6 = new StringBuilder();
                                v6.append("ComboGiftItemView ");
                                v6.append(v3);
                                v6.append(" ");
                                v6.append(this.d, 1);
                                v6.append(" ");
                                v6.append(v1, this.a);
                                String v1 = v6.toString();
                                LogUtil.d(v1);
                                return;
                            }
                        }
                        if (this.a != 0) {
                            String v2 = this.a.getComboId();
                        } else {
                        }
                        String v8 = p0.getComboId();
                        boolean v2 = t.a(" ", v8);
                        if (v2 != 0) {
                            long v10 = p0.getComboFrequencyCount();
                            if (Double.compare(this.d, v10) >= 0) {
                                return;
                            }
                        }
                        this.p();
                        long v8 = p0.getGiftSendTime();
                        this.g = v8;
                        long v8 = p0.getComboFrequencyCount();
                        if (Double.compare(v8, 1) != 0) {
                            long v8 = p0.getComboFrequencyCount();
                            int v8 = p0.getIgnoreComboCount();
                            if (((int) v8) == v8) {
                                this.d = 1;
                                if (this.e == 0) {
                                long v5 = p0.getComboFrequencyCount();
                                this.c = v5;
                                this.u(200, v6);
                                long v5 = p0.getComboFrequencyCount();
                                this.d = v5;
                                }
                                long v5 = p0.getComboFrequencyCount();
                                this.c = v5;
                                String v9 = p0.getAvatar();
                                h.h(this.b.ivAvatar, v9, 1, 0, 0, 12, 0);
                                String v5 = p0.getNick();
                                this.b.tvNick.setText(v5);
                                String v5 = p0.getContent();
                                this.b.tvContent.setText(v5);
                                String v5 = p0.getGiftUrl();
                                h.l(this.b.ivGift, v5);
                                long v5 = p0.getComboFrequencyCount();
                                StringBuilder v8 = new StringBuilder();
                                v8.append("x");
                                v8.append(v5, v6);
                                String v5 = v8.toString();
                                this.b.tvGiftCombo.setText(v5);
                                int v5 = p0.getCurrentNum();
                                String v5 = String.valueOf(v5);
                                this.b.tvGiftNum.setText(v5);
                                String v2 = p0.getHeadwearUrl();
                                if (v2 != 0) {
                                int v2 = v2.length();
                                if (v2 == 0) {
                                } else {
                                }
                                }
                                if ("ComboGiftItemView " != 0) {
                                this.b.ivHeadwear.setImageDrawable(" ");
                                c.i(this.b.ivHeadwear);
                                } else {
                                String v3 = p0.getHeadwearUrl();
                                h.n(this.b.ivHeadwear, v3);
                                c.n(this.b.ivHeadwear);
                                }
                                long v2 = System.currentTimeMillis();
                                v1.setStartTime(v2, v3);
                                v1.setGiftAnim(ComboGiftVoInfo$GiftAnim.LOADING);
                                this.a = v1;
                                this.r();
                                this.s();
                            }
                        }
                    }
                }
            }
        }
    }

    // === Inner / Anonymous Class: ComboGiftItemView$_enterAnim$2$a ===
    // Source file: SourceFile
    public final class ComboGiftItemView$_enterAnim$2$a implements android.animation.Animator$AnimatorListener {
        final com.kiyo.mobile.room.avroom.widget.gift.combo.ComboGiftItemView a;

        public ComboGiftItemView$_enterAnim$2$a(com.kiyo.mobile.room.avroom.widget.gift.combo.ComboGiftItemView p0) {
            this.a = p0;
            super();
        }

        public void onAnimationCancel(android.animation.Animator p0) {
            t.g(p0, "animator");
        }

        public void onAnimationEnd(android.animation.Animator p0) {
            t.g(p0, "animator");
            ItemComboGiftLayoutBinding p0 = ComboGiftItemView.n(this.a);
            c.n(p0.tvGiftCombo);
            ComboGiftItemView.m(this.a);
        }

        public void onAnimationRepeat(android.animation.Animator p0) {
            t.g(p0, "animator");
        }

        public void onAnimationStart(android.animation.Animator p0) {
            t.g(p0, "animator");
        }

    }

    // === Inner / Anonymous Class: ComboGiftItemView$_exitAnim$2$a ===
    // Source file: SourceFile
    public final class ComboGiftItemView$_exitAnim$2$a implements android.animation.Animator$AnimatorListener {
        final com.kiyo.mobile.room.avroom.widget.gift.combo.ComboGiftItemView a;

        public ComboGiftItemView$_exitAnim$2$a(com.kiyo.mobile.room.avroom.widget.gift.combo.ComboGiftItemView p0) {
            this.a = p0;
            super();
        }

        public void onAnimationCancel(android.animation.Animator p0) {
            t.g(p0, "animator");
        }

        public void onAnimationEnd(android.animation.Animator p0) {
            t.g(p0, "animator");
            ViewParent p0 = this.a.getParent();
            if ((p0 instanceof ViewGroup) != 0) {
            } else {
            }
            if (0 != 0) {
                0.removeView(this.a);
            }
            ComboGiftItemView.o(this.a, 0);
        }

        public void onAnimationRepeat(android.animation.Animator p0) {
            t.g(p0, "animator");
        }

        public void onAnimationStart(android.animation.Animator p0) {
            t.g(p0, "animator");
        }

    }
}
