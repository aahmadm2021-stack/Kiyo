package com.kiyo.mobile.room.avroom.widget.enter;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.a;
import b6.a;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.databinding.LayoutWidgetComingMsgBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.RoomMemberComeInfo;
import com.tongdaxing.xchat_core.bean.user.VipDetailInfo;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.s;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.v;

// Source file: SourceFile
public final class ComingMsgView extends android.widget.FrameLayout {
    public static final com.kiyo.mobile.room.avroom.widget.enter.ComingMsgView$a j;
    static final kotlin.reflect.j[] k;
    private boolean a;
    private final com.tongdaxing.erban.libcommon.ext.n b;
    private final kotlin.f c;
    private final kotlin.f d;
    private final kotlin.f e;
    private com.tongdaxing.xchat_core.bean.RoomMemberComeInfo f;
    private final com.tongdaxing.erban.databinding.LayoutWidgetComingMsgBinding g;
    private final kotlin.f h;
    private final kotlin.f i;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(ComingMsgView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/enter/ComingMsgViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        ComingMsgView.k = new j[][1];
        ComingMsgView$a v0 = new ComingMsgView$a(0);
        ComingMsgView.j = v0;
    }

    public ComingMsgView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public ComingMsgView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        n p1 = new n();
        this.b = p1;
        ComingMsgView$imgLevelWidth$2 p1 = new ComingMsgView$imgLevelWidth$2(p0);
        f p1 = g.a(LazyThreadSafetyMode.NONE, p1);
        this.c = p1;
        ComingMsgView$imgVipWidth$2 p1 = new ComingMsgView$imgVipWidth$2(p0);
        f p1 = g.a(LazyThreadSafetyMode.NONE, p1);
        this.d = p1;
        ComingMsgView$screenWidth$2 p1 = new ComingMsgView$screenWidth$2(p0);
        f p1 = g.a(LazyThreadSafetyMode.NONE, p1);
        this.e = p1;
        LayoutInflater p1 = LayoutInflater.from(p0);
        LayoutWidgetComingMsgBinding p1 = LayoutWidgetComingMsgBinding.inflate(p1, this, 1);
        t.e(p1, "inflate(...)");
        this.g = p1;
        f p2 = g.a(LazyThreadSafetyMode.NONE, ComingMsgView$_builder$2.INSTANCE);
        this.h = p2;
        try {
            AssetManager p2 = p0.getAssets();
            Typeface p2 = Typeface.createFromAsset(p2, "enterFont/ACCIDENTAL_PRESIDENCYT.TTF");
            p1.tvLevelNum.setTypeface(p2);
        }
        catch (Exception e) {
            this.setLayoutDirection(0);
            ComingMsgView$objectAnimator$2 p2 = new ComingMsgView$objectAnimator$2(this, p0);
            f p0 = g.a(LazyThreadSafetyMode.NONE, p2);
            this.i = p0;
        }
    }

    public ComingMsgView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static final int a(com.kiyo.mobile.room.avroom.widget.enter.ComingMsgView p0) {
        int p0 = p0.getScreenWidth();
        return p0;
    }

    public static final void b(com.kiyo.mobile.room.avroom.widget.enter.ComingMsgView p0, boolean p1) {
        p0.a = p1;
    }

    private final int e(int p0) {
        if (p0 != 1) {
            if (p0 != 2) {
                if (p0 != 3) {
                    if (p0 != 4) {
                        if (p0 != 5) {
                        } else {
                        }
                        return R.mipmap.ic_noble_banner_enter_first;
                    }
                }
            }
        }
    }

    private final void f(String p0, boolean p1, android.widget.TextView p2) {
        if (p0 != 0) {
            int v0 = p0.length();
            if (v0 == 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                return;
            }
            if (p2 != 0) {
                SpannableStringBuilder v0 = this.get_builder();
                v0.append("medal_placeholder");
                SpannableStringBuilder v0 = this.get_builder();
                Context v2 = p2.getContext();
                t.e(v2, "getContext(...)");
                if (p1 != 0) {
                } else {
                }
                if (p1 != 0) {
                } else {
                }
                ImageSpan p0 = a.a.c(v2, p0, p2, 1099956224, 1099956224);
                SpannableStringBuilder p1 = this.get_builder();
                int p1 = p1.length();
                SpannableStringBuilder p2 = this.get_builder();
                int p2 = p2.length();
                v0.setSpan(p0, (p1 + -17), p2, 33);
                SpannableStringBuilder p0 = this.get_builder();
                p0.append(" ");
            }
        }
    }

    private final void g(com.tongdaxing.xchat_core.bean.user.VipDetailInfo p0, android.widget.ImageView p1) {
        if (p1 != 0) {
            if (p0 != 0) {
                int p0 = p0.getVipGrade();
            } else {
            }
            int p0 = this.e(0);
            p1.setImageResource(p0);
        }
    }

    private final int getImgLevelWidth() {
        Object v0 = this.c.getValue();
        int v0 = ((Number) v0).intValue();
        return v0;
    }

    private final int getImgVipWidth() {
        Object v0 = this.d.getValue();
        int v0 = ((Number) v0).intValue();
        return v0;
    }

    private final android.animation.ObjectAnimator getObjectAnimator() {
        Object v0 = this.i.getValue();
        t.e(v0, "getValue(...)");
        return ((ObjectAnimator) v0);
    }

    private final int getScreenWidth() {
        Object v0 = this.e.getValue();
        int v0 = ((Number) v0).intValue();
        return v0;
    }

    private final android.text.SpannableStringBuilder get_builder() {
        Object v0 = this.h.getValue();
        return ((SpannableStringBuilder) v0);
    }

    private final com.kiyo.mobile.room.avroom.widget.enter.c get_delegate() {
        Object v0 = this.b.a(this, ComingMsgView.k[0]);
        return ((c) v0);
    }

    private final void h(java.util.List p0, boolean p1, android.widget.TextView p2) {
        if (p0 != 0) {
            Iterator p0 = ((Iterable) p0).iterator();
            boolean v1 = p0.hasNext();
            if (v1 != 0) {
                Object v1 = p0.next();
                if (0 < 0) {
                    s.s();
                }
                if (0 < 3) {
                    this.f(((String) v1), p1, p2);
                }
                // loop back -> :goto_9
            }
        }
    }

    private final void set_delegate(com.kiyo.mobile.room.avroom.widget.enter.c p0) {
        this.b.b(this, ComingMsgView.k[0], p0);
    }

    private final void setupComingMsgView(com.tongdaxing.xchat_core.bean.RoomMemberComeInfo p0) {
        boolean v0 = p0.isVipState();
        if (v0 != 0) {
            SpannableStringBuilder v0 = this.get_builder();
            v0.clear();
            c.i(this.g.rlLevel);
            c.n(this.g.flVip);
            List v0 = p0.getWear();
            this.h(v0, 1, this.g.tvContent);
            VipDetailInfo v0 = p0.getVip();
            this.g(v0, this.g.ivVipBg);
        } else {
            boolean v0 = p0.isLevelState();
            if (v0 != 0) {
                SpannableStringBuilder v0 = this.get_builder();
                v0.clear();
                c.i(this.g.flVip);
                c.n(this.g.rlLevel);
                List v0 = p0.getWear();
                this.h(v0, 0, this.g.tvUserName);
            }
        }
        boolean v0 = p0.isVipState();
        if (v0 != 0) {
            VipDetailInfo v0 = p0.getVip();
            String v0 = v0.getVggUrl();
            if (v0 != 0) {
                int v0 = v0.length();
                if (v0 == 0) {
                } else {
                } else {
                }
                if (1 == 0) {
                    VipDetailInfo v0 = p0.getVip();
                    String v0 = v0.getDecryptVggUrl();
                    Object v4 = this.g.ivVipFrame.getTag();
                    boolean v0 = t.a(v0, v4);
                    if (v0 == 0) {
                        this.g.ivVipFrame.setImageDrawable(0);
                    }
                    VipDetailInfo v3 = p0.getVip();
                    String v3 = v3.getDecryptVggUrl();
                    SVGAExtKt.loadValue(this.g.ivVipFrame, v3, 1);
                } else {
                    SVGAExtKt.loadValue(this.g.ivVipFrame, v3, 0);
                }
                boolean v0 = p0.isVipState();
                if (v0 == 0) {
                    boolean v0 = p0.isLevelState();
                    if (v0 != 0) {
                        SpannableStringBuilder v0 = this.get_builder();
                        String v3 = p0.getNickName();
                        boolean v4 = p0.isVipState();
                        if (v4 != 0) {
                            List v4 = p0.getWear();
                            if (v4 != 0) {
                                int v4 = v4.size();
                            } else {
                            }
                            if (0 >= 2) {
                            } else {
                            }
                            Context v5 = this.getContext();
                            int v6 = v3.length();
                            if (v6 > 14) {
                                t.c(v3);
                                String v3 = v3.substring(0, 14);
                                t.e(v3, "this as java.lang.String…ing(startIndex, endIndex)");
                            }
                            new Object[][1][0] = v3;
                            String v1 = v5.getString(R.string.user_enter_room_banner, new Object[][1]);
                            t.e(v1, "getString(...)");
                            v0.append(v1);
                            Context v3 = this.getContext();
                            int v3 = a.getColor(v3, R.color.white);
                            ForegroundColorSpan v2 = new ForegroundColorSpan(v3);
                            int v3 = v0.length();
                            int v1 = v1.length();
                            int v1 = v0.length();
                            v0.setSpan(v2, (v3 - v1), v1, 33);
                            boolean v0 = p0.isVipState();
                            if (v0 != 0) {
                            } else {
                            }
                            SpannableStringBuilder v1 = this.get_builder();
                            this.g.tvUserName.setText(v1);
                            boolean v0 = p0.isLevelState();
                            if (v0 != 0) {
                                int v1 = p0.getVideoRoomExperLevel();
                                StringBuilder v2 = new StringBuilder();
                                v2.append("LV.");
                                v2.append(v1);
                                String v1 = v2.toString();
                                this.g.tvLevelNum.setText(v1);
                            }
                            this.f = p0;
                        }
                    }
                }
            }
        }
    }

    public final void c(com.kiyo.mobile.room.avroom.widget.enter.c p0) {
        this.set_delegate(p0);
    }

    public final void d() {
        if (this.a != 0) {
            return;
        }
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomMemberComeInfo v0 = v0.getAndRemoveFirstMemberComeInfo();
        if (v0 != 0) {
            AvRoomDataManager v2 = AvRoomDataManager.get();
            boolean v2 = v2.isNotClearScreen();
            if (v2 != 0) {
                boolean v2 = v0.isVipState();
                if (v2 != 0) {
                    this.a = 1;
                    this.setupComingMsgView(v0);
                    ObjectAnimator v2 = this.getObjectAnimator();
                    v2.start();
                }
            }
            c v2 = this.get_delegate();
            if (v2 != 0) {
                v2.i0(v0);
            }
        }
        if (v.a == 0) {
            this.a = 0;
        }
    }

    protected void onDetachedFromWindow() {
        ObjectAnimator v0 = this.getObjectAnimator();
        v0.removeAllListeners();
        ObjectAnimator v0 = this.getObjectAnimator();
        v0.cancel();
        this.f = 0;
        this.g.ivVipBg.setImageDrawable(0);
        this.g.tvUserName.setText("");
        SpannableStringBuilder v1 = this.get_builder();
        v1.clear();
        SVGAExtKt.loadValue(this.g.ivVipFrame, 0, 0);
        this.onDetachedFromWindow();
    }

    // === Inner / Anonymous Class: ComingMsgView$a ===
    // Source file: SourceFile
    public final class ComingMsgView$a {
        private ComingMsgView$a() {
            super();
        }

        public ComingMsgView$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }

    // === Inner / Anonymous Class: ComingMsgView$objectAnimator$2$a ===
    // Source file: SourceFile
    public final class ComingMsgView$objectAnimator$2$a implements android.animation.Animator$AnimatorListener {
        final com.kiyo.mobile.room.avroom.widget.enter.ComingMsgView a;

        ComingMsgView$objectAnimator$2$a(com.kiyo.mobile.room.avroom.widget.enter.ComingMsgView p0) {
            this.a = p0;
            super();
        }

        public void onAnimationCancel(android.animation.Animator p0) {
            t.f(p0, "animation");
        }

        public void onAnimationEnd(android.animation.Animator p0) {
            t.f(p0, "animation");
            this.a.setVisibility(8);
            ComingMsgView.b(this.a, 0);
            AvRoomDataManager p0 = AvRoomDataManager.get();
            int p0 = p0.getMemberComeSize();
            if (p0 > 0) {
                this.a.d();
            }
        }

        public void onAnimationRepeat(android.animation.Animator p0) {
            t.f(p0, "animation");
        }

        public void onAnimationStart(android.animation.Animator p0) {
            t.f(p0, "animation");
            this.a.setVisibility(0);
        }

    }
}
